#!/usr/bin/env python3
"""Fake Moto Guzzi MIA box ("BT-ROUTER") — ground-truth capture for MIABLEStatus.

Runs on a Linux PC with BlueZ (needs python3-dbus + python3-gi). The PC advertises as
"BT-ROUTER" with the Cobo GATT service, so the OFFICIAL Moto Guzzi app on the iPhone
connects to it as to the real box — a real external peripheral, avoiding the iOS
phone-to-phone discovery problem. Then:

  Phase A (key link): on subscribe we notify a chosen 7-byte challenge (first one is a
      mask probe: with c = FF 00 00 FF the app's 4 key bytes ARE the mask itself) and
      capture its raw auth reply. Expected (decompiled MG 1.11.6 APK, ground truth):
      a 16-byte frame FF 00*5 <key> 00*5 <ck> — diffed byte-exact against the APK reply.
      A 4-byte key + 19-byte tail (23 B) would be the iOS-only layout — kept for comparison.
      We then notify a fixed 6-byte answer (A0 A1 A2 A3 A4 A5).
  Phase B (data-link mirror): the app closes the key link and advertises its own Cobo
      service; we connect back as central, write the answer request ('05 04 00',
      fallback '06 00 00'), confirm the answer replay, and drive the init dance replying
      exactly like the captured GTS vehicle — harvesting MG's 0x70/0x23/0x28 payloads.

The Cobo BLE links carry no encryption (no SMP), so a plain GATT server works.

Usage:
    python3 tools/fake-mia.py                # run the fake box
    python3 tools/fake-mia.py --no-phase-b  # key-link capture only
    python3 tools/fake-mia.py --mfg 0102AB… # add manufacturer data to the advertisement
                                           # (copy the real box's adv from the MIABLEStatus
                                           # scan log if the app won't discover the fake)

Keep the real bike out of BLE range (it connects to phones advertising this service).
iPhone not listing 'BT-ROUTER' in Settings > Bluetooth? iOS never shows a known MAC
under "Other Devices" — forget any old pairing with this PC (it may appear under the
PC's hostname, e.g. 'PetiotPC'), toggle Bluetooth off/on in Settings, and verify the
advertisement with nRF Connect. The Settings list is heavily cached; the app itself
may find the box even when Settings doesn't.
Results are printed and appended to tools/capture-result.json.
"""

import argparse
import json
import os
import sys
from datetime import datetime

import dbus
import dbus.service
from dbus.mainloop.glib import DBusGMainLoop
from gi.repository import GLib

# ---------------------------------------------------------------- protocol constants

COBO_SERVICE = "24839AC4-8D7E-515C-AA42-267340CF2339"
NOTIFY_CHAR = "1734594A-B8E7-5B1A-B6B1-DD5243059A57"   # box → phone
WRITE_CHAR = "9B00ACE7-FB0B-59B0-CBE9-AAEE0A26E1A3"    # phone → box
ADAPTER_PATH = "/org/bluez/hci0"
BLUEZ = "org.bluez"
GATT = "org.bluez.GattCharacteristic1"

# Mask-probing challenges, cycled per key-link connection (see MIABLEStatus Cobo.swift).
CHALLENGES = [
    "06 00 00 FF 00 00 FF",   # V85TT prefix, mask probe
    "06 00 00 00 00 00 00",   # zeros
    "06 00 00 12 34 56 78",   # mixed, verification
    "05 04 00 FF 00 00 FF",   # GTS prefix (diagnostic)
]
ANSWER = bytes.fromhex("A0 A1 A2 A3 A4 A5")
FEDE = bytes.fromhex("46 45 44 45")   # APK ground truth: CocoUtils.MASK = {70, 69, 68, 69}
GTS_TAIL = bytes.fromhex("03 6D 3B 33 14 92 85 BC 4A A4 4C C3 AA 75 20 6C C3 AA 75")  # iOS-only

# The GTS vehicle's captured init replies — keep the official app dancing (vesnavi capture).
VEH_0x70_REPLY = bytes.fromhex("C0 44 51 00 70 0A 00 01 01 02 01 01 03 02 00 00 1A")
VEH_0x02 = bytes.fromhex("C0 44 51 00 02 00 97")
VEH_0x11 = bytes.fromhex("C0 44 51 00 11 06 FF 02 00 FF 01 00 AD")

RESULT_FILE = os.path.join(os.path.dirname(os.path.abspath(__file__)), "capture-result.json")


def hx(b):
    return " ".join(f"{x:02X}" for x in b)


def log(msg):
    print(f"{datetime.now().strftime('%H:%M:%S.%f')[:-3]}  {msg}", flush=True)


def key_for(challenge4, mask):
    c0, c1, c2, c3 = challenge4
    return bytes([c1 ^ mask[0], (c0 ^ c1) & mask[1], (~(c3 ^ c2) & mask[2]) & 0xFF, c2 ^ mask[3]])


def apk_reply(challenge4, mask=FEDE):
    """16-byte auth reply, exact port of the APK (CoboBtClassicService): FF 00*5 key 00*5 ck.
    Checksum = Java signed-byte arithmetic: (int8(c0) + 255 + int8(c1) + int8(c2) + int8(k3)) & 0xFF."""
    c0, c1, c2, c3 = challenge4
    k0, k1, k2, k3 = key_for(challenge4, mask)
    def int8(x):
        return x - 256 if x > 127 else x
    ck = (int8(c0) + 255 + int8(c1) + int8(c2) + int8(k3)) & 0xFF
    return bytes([0xFF, 0, 0, 0, 0, 0, k0, k1, k2, k3, 0, 0, 0, 0, 0, ck])


# ---------------------------------------------------------------- BlueZ GATT server objects

class Application(dbus.service.Object):
    """Root object registered with org.bluez.GattManager1.RegisterApplication."""

    def __init__(self, bus):
        self.path = "/org/bluez/miable"
        self.objects = {}          # path -> {interface: props}
        dbus.service.Object.__init__(self, bus, self.path)

    def get_path(self):
        return dbus.ObjectPath(self.path)

    def add(self, obj):
        self.objects[obj.path] = obj.get_properties()

    @dbus.service.method("org.freedesktop.DBus.ObjectManager", out_signature="a{oa{sa{sv}}}")
    def GetManagedObjects(self):
        response = dbus.Dictionary({}, signature="oa{sa{sv}}")
        for path, interfaces in self.objects.items():
            per_if = dbus.Dictionary({}, signature="sa{sv}")
            for iface, props in interfaces.items():
                per_if[iface] = dbus.Dictionary(
                    {k: v for k, v in props.items()}, signature="sv")
            response[dbus.ObjectPath(path)] = per_if
        return response


class Service(dbus.service.Object):
    def __init__(self, bus, app, index, uuid):
        self.path = f"/org/bluez/miable/service{index:02x}"
        self.uuid = uuid
        self.characteristics = []
        dbus.service.Object.__init__(self, bus, self.path)
        app.add(self)

    def get_properties(self):
        return {
            BLUEZ + ".GattService1": {
                "UUID": dbus.String(self.uuid),
                "Primary": dbus.Boolean(True),
            }
        }

    @dbus.service.method("org.freedesktop.DBus.Properties", in_signature="s",
                         out_signature="a{sv}")
    def Get(self, interface):
        return self.get_properties()[interface]


class Hooks:
    def __init__(self):
        self.on_write = None
        self.on_start_notify = None


class Characteristic(dbus.service.Object):
    def __init__(self, bus, app, service, index, uuid, flags):
        self.path = f"{service.path}/char{index:02x}"
        self.uuid = uuid
        self.flags = flags
        self.service_path = service.path
        self.value = []
        self.subscribed = False
        service.characteristics.append(self)
        dbus.service.Object.__init__(self, bus, self.path)
        app.add(self)
        self.hooks = Hooks()      # wired by the controller

    def get_properties(self):
        return {
            GATT: {
                "Service": dbus.ObjectPath(self.service_path),
                "UUID": dbus.String(self.uuid),
                "Flags": dbus.Array(self.flags, signature="s"),
                "Value": dbus.ByteArray(self.value),
            }
        }

    def push(self, data: bytes):
        """Send a notification to subscribed centrals."""
        self.value = list(data)
        self.PropertiesChanged(GATT, {"Value": dbus.ByteArray(data)}, [])
        log(f"  TX → {hx(data)}")

    @dbus.service.method("org.freedesktop.DBus.Properties", in_signature="s",
                         out_signature="a{sv}")
    def Get(self, interface):
        return self.get_properties()[interface]

    @dbus.service.method("org.freedesktop.DBus.Properties", in_signature="ssv", out_signature="")
    def Set(self, interface, prop, value):
        pass

    @dbus.service.method(GATT, in_signature="a{sv}", out_signature="ay")
    def ReadValue(self, options):
        return dbus.ByteArray(self.value)

    @dbus.service.method(GATT, in_signature="aya{sv}", out_signature="")
    def WriteValue(self, value, options):
        data = bytes(value)
        peer = str(options.get("device", "?")).split("/")[-1]
        typ = str(options.get("type", "?"))
        if self.hooks.on_write:
            self.hooks.on_write(data, peer, typ)

    @dbus.service.method(GATT, in_signature="", out_signature="")
    def StartNotify(self):
        self.subscribed = True
        if self.hooks.on_start_notify:
            self.hooks.on_start_notify()

    @dbus.service.method(GATT, in_signature="", out_signature="")
    def StopNotify(self):
        self.subscribed = False

    @dbus.service.signal("org.freedesktop.DBus.Properties", signature="sa{sv}as")
    def PropertiesChanged(self, interface, changed, invalidated):
        pass


class Advertisement(dbus.service.Object):
    def __init__(self, bus, index, local_name, service_uuids, manufacturer_hex=None):
        self.path = f"/org/bluez/miable/advertisement{index}"
        self.local_name = local_name
        self.service_uuids = service_uuids
        self.manufacturer_hex = manufacturer_hex
        dbus.service.Object.__init__(self, bus, self.path)

    def get_properties(self):
        props = {
            BLUEZ + ".LEAdvertisement1": {
                "Type": dbus.String("peripheral"),
                "ServiceUUIDs": dbus.Array(self.service_uuids, signature="s"),
                "LocalName": dbus.String(self.local_name),
                "IncludeTxPower": dbus.Boolean(True),
            }
        }
        if self.manufacturer_hex:
            raw = bytes.fromhex(self.manufacturer_hex)
            company = dbus.UInt16(int.from_bytes(raw[:2], "little"))
            props[BLUEZ + ".LEAdvertisement1"]["ManufacturerData"] = dbus.Dictionary(
                {company: dbus.ByteArray(raw[2:])}, signature="qv")
        return props

    @dbus.service.method("org.freedesktop.DBus.Properties", in_signature="s",
                         out_signature="a{sv}")
    def Get(self, interface):
        return self.get_properties()[interface]

    @dbus.service.method("org.freedesktop.DBus.Properties", in_signature="ssv", out_signature="")
    def Set(self, interface, prop, value):
        pass

    @dbus.service.method("org.freedesktop.DBus.Properties", in_signature="s",
                         out_signature="a{sv}")
    def GetAll(self, interface):
        # BlueZ reads advertisement objects through GetAll (see its gdbus client
        # and test/example-advertisement). Without this method the property
        # cache comes back empty and BlueZ silently registers the ad as a
        # nameless/UUID-less broadcast: on air, but invisible to iOS.
        return self.get_properties().get(interface, {})

    @dbus.service.method(BLUEZ + ".LEAdvertisement1", in_signature="", out_signature="")
    def Release(self):
        log("Advertisement released")


# ---------------------------------------------------------------- controller

class FakeMia:
    def __init__(self, bus, args):
        self.bus = bus
        self.args = args
        self.challenge_index = 0
        self.current_challenge = None
        self.write_buf = b""
        self.reply_done = False
        self.answer_sent = False
        self.saw_0x70 = False
        self.capture = {}
        self.adv = None
        self.char_notify = None
        self.char_write = None
        self.client_buf = b""
        self.client_in_multi = False
        self.client_multi_payload = b""
        self.remote_char_write = None   # object path of the app's write char
        self.remote_char_notify = None
        self.attempt = 0

        self.app = Application(bus)
        service = Service(bus, self.app, 0, COBO_SERVICE)
        self.char_notify = Characteristic(bus, self.app, service, 0, NOTIFY_CHAR,
                                          ["read", "notify"])
        self.char_write = Characteristic(bus, self.app, service, 1, WRITE_CHAR,
                                          ["write", "write-without-response"])
        self.char_notify.hooks.on_start_notify = self.on_subscribed
        self.char_write.hooks.on_write = self.on_app_write

        self.adv = Advertisement(bus, 0, "BT-ROUTER", [COBO_SERVICE], args.mfg)

    # -- BlueZ registration -----------------------------------------------------

    def register(self):
        adapter = self.bus.get_object(BLUEZ, ADAPTER_PATH)
        props = dbus.Interface(adapter, "org.freedesktop.DBus.Properties")
        if not props.Get(BLUEZ + ".Adapter1", "Powered"):
            props.Set(BLUEZ + ".Adapter1", "Powered", dbus.Boolean(1))
            log("Adapter powered on")
        # The advertisement must be connectable or iOS won't list it (and the app
        # can't connect). BlueZ 5.88 + recent kernels mark peripheral-type ads
        # connectable on their own, but older stacks follow this adapter flag.
        try:
            if not props.Get(BLUEZ + ".Adapter1", "Connectable"):
                props.Set(BLUEZ + ".Adapter1", "Connectable", dbus.Boolean(1))
                log("Adapter set connectable")
        except dbus.DBusException:
            pass   # adapter has no Connectable property — nothing to do

        adv_mgr = dbus.Interface(adapter, BLUEZ + ".LEAdvertisingManager1")
        adv_mgr.RegisterAdvertisement(self.adv.path, {},
                                      reply_handler=lambda: log("Advertising as 'BT-ROUTER' "
                                                                "(service 24839AC4…)"),
                                      error_handler=self.die)
        gatt_mgr = dbus.Interface(adapter, BLUEZ + ".GattManager1")
        gatt_mgr.RegisterApplication(self.app.get_path(), {},
                                     reply_handler=lambda: log("Cobo GATT service registered"),
                                     error_handler=self.die)

    def die(self, e):
        log(f"FATAL: BlueZ registration failed: {e}")
        sys.exit(1)

    def stop_advertising(self):
        try:
            adapter = self.bus.get_object(BLUEZ, ADAPTER_PATH)
            adv_mgr = dbus.Interface(adapter, BLUEZ + ".LEAdvertisingManager1")
            adv_mgr.UnregisterAdvertisement(self.adv.path)
        except dbus.DBusException as e:
            log(f"(unregister advertisement: {e})")

    # -- Phase A: key link --------------------------------------------------------

    def on_subscribed(self):
        """The official app subscribed to our notify char: send the next challenge."""
        self.write_buf = b""
        self.reply_done = False
        self.answer_sent = False
        self.current_challenge = bytes.fromhex(CHALLENGES[self.challenge_index % len(CHALLENGES)])
        self.challenge_index += 1
        self.attempt += 1
        log(f"[attempt {self.attempt}] official app subscribed — sending challenge: "
            f"{hx(self.current_challenge)}")
        GLib.timeout_add(80, lambda: self.char_notify.push(self.current_challenge))
        self.stop_advertising()   # one central at a time, like the real box

    def on_app_write(self, data: bytes, peer: str, typ: str):
        log(f"  RX ← ({len(data)} B, {typ}) {hx(data)}  [peer {peer}]")
        if self.reply_done or self.answer_sent:
            return
        self.write_buf += data
        if len(self.write_buf) == 16 and self.write_buf[0] == 0xFF:
            self.finish_reply()          # APK 16-byte frame
        elif len(self.write_buf) >= 23:
            self.finish_reply()          # legacy iOS layout (key + tail)
        else:
            # Anything shorter — capture after a quiet period.
            GLib.timeout_add(400, self.quiet_finish)

    def quiet_finish(self):
        if not self.reply_done and self.write_buf:
            log(f"ℹ️ reply is neither 16 B (APK) nor ≥ 23 B — capturing what arrived ({len(self.write_buf)} B)")
            self.finish_reply()
        return False

    def finish_reply(self):
        self.reply_done = True
        reply = self.write_buf
        c = self.current_challenge[3:]
        self.capture["challenge"] = hx(self.current_challenge)
        self.capture["reply_hex"] = hx(reply)
        log("🎯 CAPTURED the official app's auth reply "
            f"({len(reply)} B) to challenge {hx(self.current_challenge)}")
        if len(reply) == 16 and reply[0] == 0xFF:
            # APK layout: key at 6..9, checksum at 15.
            key = reply[6:10]
            self.capture["key_hex"] = hx(key)
            expected = apk_reply(c)
            note = ("matches the APK 16-byte reply (FEDE + checksum) ✅" if reply == expected
                    else f"16-B frame but differs from the APK reply ({hx(expected)})")
            self.capture["formula"] = note
            log(f"   key  {hx(key)} — {note}")
            self.capture["tail_hex"] = hx(reply[10:15])
            log(f"   ck   {reply[15]:02X}   padding {hx(reply[10:15])}")
            self.save()
            GLib.timeout_add(150, self.send_answer)
            return False
        if len(reply) >= 4:
            key = reply[:4]
            self.capture["key_hex"] = hx(key)
            note = ""
            if key == key_for(c, FEDE):
                note = "key matches FEDE ✅ (non-APK reply layout)"
            elif c == bytes.fromhex("FF 00 00 FF"):
                note = (f"mask probe → mask = "
                        f"{hx(bytes([key[0], key[1], (~key[2]) & 0xFF, key[3]]))}  "
                        f"(APK FEDE = 46 45 44 45)")
            else:
                note = f"differs from FEDE ({hx(key_for(c, FEDE))})"
            self.capture["formula"] = note
            log(f"   key  {hx(key)} — {note}")
        if len(reply) >= 23:
            tail = reply[4:23]
            self.capture["tail_hex"] = hx(tail)
            same = ("SAME as the Vespa GTS tail (iOS layout)" if tail == GTS_TAIL
                    else "DIFFERS from the GTS tail")
            log(f"   tail {hx(tail)}  ← sharedPassword — {same}")
            if reply[23:]:
                log(f"   (extra bytes beyond 23: {hx(reply[23:])})")
            self.save()
        GLib.timeout_add(150, self.send_answer)
        return False

    def send_answer(self):
        if self.answer_sent:
            return False
        self.answer_sent = True
        self.char_notify.push(ANSWER)
        log("Sent our chosen 6-byte answer — the app should now close the link and "
            "advertise its Cobo service")
        if self.args.no_phase_b:
            log("Phase B disabled — re-advertising for another key-link attempt")
            GLib.timeout_add(3000, self.readvertise)
            return False
        GLib.timeout_add(1500, self.start_phase_b)
        return False

    def readvertise(self):
        if self.capture.get("signals_0x28"):
            return False
        self.write_buf = b""
        self.reply_done = False
        self.answer_sent = False
        self.saw_0x70 = False
        self.remote_char_write = None
        self.remote_char_notify = None
        adapter = self.bus.get_object(BLUEZ, ADAPTER_PATH)
        adv_mgr = dbus.Interface(adapter, BLUEZ + ".LEAdvertisingManager1")
        try:
            adv_mgr.RegisterAdvertisement(
                self.adv.path, {},
                reply_handler=lambda: log("Re-advertising as 'BT-ROUTER'"),
                error_handler=lambda e: log(f"advertise error: {e}"))
        except dbus.DBusException as e:
            log(f"advertise error: {e}")
        return False

    # -- Phase B: data-link mirror (BlueZ as central) -----------------------------

    def start_phase_b(self):
        if self.args.no_phase_b or self.capture.get("signals_0x28"):
            return False
        self.client_buf = b""
        self.client_in_multi = False
        self.client_multi_payload = b""
        log("Scanning for the official app's Cobo advertisement…")
        adapter = self.bus.get_object(BLUEZ, ADAPTER_PATH)
        adapter_iface = dbus.Interface(adapter, BLUEZ + ".Adapter1")
        try:
            adapter_iface.SetDiscoveryFilter({
                "UUIDs": dbus.Array([COBO_SERVICE], signature="s"),
                "Transport": dbus.String("le"),
            })
            adapter_iface.StartDiscovery()
        except dbus.DBusException as e:
            log(f"⚠️ discovery failed: {e}")
            GLib.timeout_add(2000, self.readvertise)
            return False
        GLib.timeout_add(12000, self.phase_b_timeout)
        return False

    def phase_b_timeout(self):
        if self.capture.get("signals_0x28") or self.remote_char_write:
            return False
        log("⚠️ app advertisement not found within 12 s — re-advertising for a fresh key link "
            "(the key-link capture above is already valid)")
        try:
            dbus.Interface(self.bus.get_object(BLUEZ, ADAPTER_PATH),
                           BLUEZ + ".Adapter1").StopDiscovery()
        except dbus.DBusException:
            pass
        self.readvertise()
        return False

    def on_interfaces_added(self, path, interfaces):
        dev = interfaces.get(BLUEZ + ".Device1")
        if (dev and COBO_SERVICE in [str(u).upper() for u in dev.get("UUIDs", [])]
                and not self.remote_char_write):
            log(f"📡 found the app's advertisement at {path} — connecting (data-link mirror)")
            try:
                dbus.Interface(self.bus.get_object(BLUEZ, path),
                               BLUEZ + ".Device1").Connect(
                                   reply_handler=lambda: log("connected to the app's GATT server"),
                                   error_handler=lambda e: log(f"connect error: {e}"))
            except dbus.DBusException as e:
                log(f"connect error: {e}")
            return
        svc = interfaces.get(BLUEZ + ".GattService1")
        if svc and str(svc.get("UUID", "")).upper() == COBO_SERVICE:
            log(f"app GATT service discovered: {path}")
            return
        ch = interfaces.get(GATT)
        if ch:
            uuid = str(ch.get("UUID", "")).upper()
            if uuid == NOTIFY_CHAR:
                self.remote_char_notify = path
                log(f"app notify/indicate char: {path}")
                try:
                    dbus.Interface(self.bus.get_object(BLUEZ, path), GATT).StartNotify()
                    log("subscribed to the app's data link — sending '05 04 00' in 0.5 s")
                    GLib.timeout_add(500, lambda: self.remote_write(bytes.fromhex("05 04 00")))
                    GLib.timeout_add(3500, self.alt_answer_request)
                except dbus.DBusException as e:
                    log(f"StartNotify error: {e}")
            elif uuid == WRITE_CHAR:
                self.remote_char_write = path
                log(f"app write char: {path}")

    def alt_answer_request(self):
        if not self.saw_0x70 and not self.capture.get("signals_0x28"):
            log("no 0x70 after '05 04 00' — trying the V85-style request '06 00 00'")
            self.remote_write(bytes.fromhex("06 00 00"))
        return False

    def remote_write(self, data: bytes):
        if not self.remote_char_write:
            log(f"cannot write {hx(data)} — app write char unknown yet")
            return False
        try:
            dbus.Interface(self.bus.get_object(BLUEZ, self.remote_char_write), GATT).WriteValue(
                dbus.ByteArray(data), {"type": dbus.String("request")})
            log(f"  TX → {hx(data)}")
        except dbus.DBusException as e:
            log(f"write error: {e}")
        return False

    def on_remote_properties_changed(self, interface, changed, invalidated, path):
        if interface != GATT or path != self.remote_char_notify:
            return
        data = bytes(changed.get("Value", b""))
        if not data:
            return
        if not self.client_in_multi:
            if data[0] == 0xC0:
                self.on_remote_packet(data[1:])
            elif data[0] == 0xC1:
                self.client_in_multi = True
                self.client_multi_payload = b""
                self.client_buf = data
                self.consume_client_multi()
            else:
                self.on_remote_raw(data)
        else:
            self.client_buf += data
            self.consume_client_multi()

    def consume_client_multi(self):
        while self.client_in_multi and len(self.client_buf) >= 128:
            chunk = self.client_buf[:128]
            self.client_buf = self.client_buf[128:]
            self.client_multi_payload += chunk[1:]
            if chunk[0] & 0xE0 == 0xE0:
                self.client_in_multi = False
                payload = self.client_multi_payload
                self.client_multi_payload = b""
                self.on_remote_packet(payload)

    def on_remote_raw(self, data: bytes):
        if data == ANSWER:
            log("🎯 the app replayed our 6-byte answer — answer-replay confirmed")
        else:
            log(f"  RX ← unframed {hx(data)}")

    def on_remote_packet(self, p: bytes):
        if len(p) < 5 or p[:3] != bytes.fromhex("44 51 00"):
            log(f"  RX ← packet {hx(p[:40])}…")
            return
        cmd = p[3]
        length = p[4]
        start = 5
        if length > 127 and len(p) >= 6:
            length = ((length & 0x7F) << 8) | p[5]
            start = 6
        body = p[start:start + length]
        if cmd == 0x70:
            self.saw_0x70 = True
            self.capture["init_0x70"] = hx(body)
            log(f"🎯 CAPTURED MG 0x70 init payload ({len(body)} B): {hx(body)}")
            self.save()
            GLib.timeout_add(250, lambda: self.remote_write(VEH_0x70_REPLY))
        elif cmd == 0x01:
            log("app → 0x01 — replying as the vehicle with 0x02")
            GLib.timeout_add(250, lambda: self.remote_write(VEH_0x02))
        elif cmd == 0x06:
            log("app → 0x06")
        elif cmd == 0x10:
            log("app → 0x10 — replying as the vehicle with 0x11")
            GLib.timeout_add(250, lambda: self.remote_write(VEH_0x11))
        elif cmd == 0x23:
            self.capture["subscribe_0x23"] = hx(body)
            log(f"🎯 CAPTURED MG 0x23 payload ({len(body)} B): {hx(body)}")
            self.save()
        elif cmd == 0x28:
            self.capture["signals_0x28"] = hx(body)
            log(f"🎯🎯 CAPTURED MG 0x28 V85 CAN-signal subscription ({len(body)} B)!")
            self.finish()
        elif cmd == 0x27:
            log("app → 0x27 read request (ignored by the fake vehicle)")
        else:
            log(f"app → DQ cmd 0x{cmd:02X} ({len(body)} B) {hx(body[:40])}")

    def finish(self):
        self.save()
        log("=" * 78)
        log("CAPTURE COMPLETE — results:")
        log(f"  challenge : {self.capture.get('challenge')}")
        log(f"  reply     : {self.capture.get('reply_hex')}")
        log(f"  key       : {self.capture.get('key_hex')}  ({self.capture.get('formula')})")
        log(f"  TAIL      : {self.capture.get('tail_hex')}  ← APK: padding/checksum; iOS: sharedPassword")
        log(f"  0x70 init : {self.capture.get('init_0x70')}")
        log(f"  0x23      : {self.capture.get('subscribe_0x23')}")
        log(f"  0x28 list : {str(self.capture.get('signals_0x28', ''))[:120]}…")
        log(f"(full data saved to {RESULT_FILE})")
        log("Next: stop this tool (Ctrl-C), put the constants into Cobo.swift, rebuild, "
            "test on the bike.")
        log("=" * 78)

    def save(self):
        try:
            with open(RESULT_FILE, "w") as f:
                json.dump(self.capture, f, indent=2)
        except OSError as e:
            log(f"(could not save results: {e})")


# ---------------------------------------------------------------- main

def main():
    parser = argparse.ArgumentParser(description="Fake Moto Guzzi MIA box (ground-truth capture)")
    parser.add_argument("--mfg", help="manufacturer data hex for the advertisement "
                                      "(first 2 bytes = little-endian company id)")
    parser.add_argument("--no-phase-b", action="store_true",
                        help="key-link capture only (no data-link mirror)")
    args = parser.parse_args()

    DBusGMainLoop(set_as_default=True)
    bus = dbus.SystemBus()
    mia = FakeMia(bus, args)
    mia.register()

    bus.add_signal_receiver(mia.on_interfaces_added,
                            signal_name="InterfacesAdded",
                            dbus_interface="org.freedesktop.DBus.ObjectManager")
    bus.add_signal_receiver(mia.on_remote_properties_changed,
                            signal_name="PropertiesChanged",
                            dbus_interface="org.freedesktop.DBus.Properties",
                            path_keyword="path")

    log("Fake MIA ready — open the official Moto Guzzi app's vehicle/dashboard screen "
        "on the iPhone; it should connect to this fake 'BT-ROUTER'. Ctrl-C to stop.")
    try:
        GLib.MainLoop().run()
    except KeyboardInterrupt:
        log("stopping")
        mia.stop_advertising()


if __name__ == "__main__":
    main()
