# fake-mia.py — findings & current orientation

Working notes for the fake-MIA ground-truth capture (PC poses as the bike's
"BT-ROUTER" so the official MG app connects and reveals its auth constants).
Last updated: 2026-12-02, after a long BlueZ/iOS debugging session.

## TL;DR — where we are

- The fake box **advertising works now**: connectable ADV_IND, name "BT-ROUTER"
  in scan response, Cobo service `24839AC4-…` in the ADV data. nRF Connect on
  the iPhone sees it at −60 dBm.
- The **official MG iOS app still does not discover it**: vehicle screen search
  spins, then *"aucun véhicule trouvé"* — and with `sudo btmon` attached there
  are **zero `LE Create Connection` attempts** (no connection ever reaches
  BlueZ). The app's scan filter never accepts our advertisement.
- Working theory: the **real box's advertisement carries content ours lacks**
  (manufacturer data and/or extra/different advertised service UUIDs).
  **Next step = capture the real box's adv with the MIABLEStatus scanner and
  clone it byte-for-byte** (`--mfg`, extra UUIDs, TxPower/Flags if present).

## Bugs found & fixed in fake-mia.py (this session)

1. **Empty advertisement (the big one).** The `Advertisement` class implemented
   only `Get` on the Properties interface. BlueZ reads advertisement objects
   **exclusively via `GetAll`** (gdbus proxy cache; cf. bluez
   `test/example-advertisement`). Every property missing from the cache is
   **silently skipped** (`parse_advertisement` just `continue`s, and
   `parse_type` even returns `true` on a missing `Type`) — so BlueZ registered a
   **nameless, UUID-less broadcast** and reported success.
   btmon evidence: `Add Extended Advertising Data … Advertising data length: 0,
   Scan response length: 0`.
   Fix: `Advertisement.GetAll()` added.
2. **Non-connectable advertisement.** The adapter had `Connectable=false`
   (MGMT `connectable` off) and the per-instance connectable flag was absent
   (type defaulted to broadcast → `get_adv_flags` gave 0x0). Kernel logic:
   `connectable = (flags & MGMT_ADV_FLAG_CONNECTABLE) || mgmt_get_connectable(hdev)`
   — with both false, the PDU was non-connectable → invisible to the iOS
   Settings device list (same reason Find-My tags never show there).
   Fix: script now sets adapter `Connectable=true` at startup (kept as
   belt-and-braces; BlueZ 5.88 sets the per-instance flag once it can read
   `Type=peripheral`).
3. Docstring troubleshooting notes added.

## Verified environment & on-air state (btmon, 22:58)

- PetiotPC: Intel AX200 (`hci0`, public addr `E0:D4:E8:78:F4:5F`), BlueZ 5.88,
  kernel 7.3.6-3-cachyos, python3-dbus. BlueZ advertises via extended-advertising
  HCI commands with legacy PDUs.
- Registered advertisement: `LE Set Extended Advertising Parameters` →
  Properties `0x0013` (**Connectable, Scannable, ADV_IND**), interval
  1280 ms, TX power 7 dBm, public address, filter policy allow-any;
  ADV data = the 128-bit Cobo service UUID; scan response = "BT-ROUTER".
- GATT application registers fine (`GetManagedObjects` path): the Cobo service
  appears in the adapter UUID list / EIR.

## iOS-side observations

- iOS Settings → Bluetooth **never listed the fake** — expected and cosmetic:
  the adapter is a known dual-mode classic device ("PetiotPC", A2DP/HFP), and
  iOS never re-lists a known MAC under *Other Devices* (forget old pairings,
  toggle BT off/on). App-level CoreBluetooth scanning sees the box fine.
- nRF Connect: `BT-ROUTER`, service UUID **in the ADV data**, connectable,
  −60 dBm. MG app vehicle screen: spins → "aucun véhicule trouvé";
  btmon: nothing, i.e. the app's scan never delivers the peripheral to its
  `didDiscover` handler (or it is discarded there instantly).

## What the MG app's discovery looks like (static analysis)

- **Android APK 1.11.6** (jadx): key link is **classic SPP only**.
  `CoboDiscoverer` iterates `getBondedDevices()` and matches
  `name == "BT-ROUTER"` → Android requires a prior bond (hence the manual's
  Settings pairing, PIN 0000). `CoboBleService` is the app as BLE GATT *server*
  (data link, role reversal). No Android BLE scan for the box exists.
- **iOS DQuidPMP2.framework** (code FairPlay-encrypted; symbol table readable):
  `AuthenticationManager.startDiscovery` → `CBCentralManager` scan with
  `CBCentralManagerScanOptionAllowDuplicatesKey`;
  `didDiscoverPeripheral:advertisementData:RSSI:` references exactly **one**
  advertisement constant: `CBAdvertisementDataServiceUUIDsKey`. No
  LocalName/ManufacturerData constants, no `retrieve…` symbols. Caveat: legacy
  `@"kCBAdvData…"` **string literals cannot be ruled out** (they live in the
  encrypted `__TEXT`).
- Consequence: an iOS app **cannot query bond state** via CoreBluetooth, so
  discovery cannot be bond-gated → the app must reject our advertisement on
  its **content**: either its OS-level `scanForPeripherals(withServices:)`
  filter uses a UUID (set) ≠ what we advertise, or `didDiscover` checks
  additional adv keys (e.g. manufacturer data) via literals.
- **Vesnavi HCI-capture doc** (Vespa GTS, same Cobo stack): the official app
  pairs **classic first** (iOS Settings → "BT ROUTER", PIN 0000) and keeps an
  HFP link open during the whole BLE session; both BLE links carry no SMP
  (unencrypted). Replicate that later at handshake time if needed.

## Orientation — next steps, in order

1. **PRIME — capture the real box's advertisement.** MIABLEStatus app
   (capture mode OFF = pure scanner, MG app killed), bike ignition on, scan
   ~30 s. Read the BT-ROUTER row: `svc:` UUIDs, `mfg:` company id + payload
   hex (and the serial line if present). Bike away, ignition off.
2. **Clone it on the PC**: `python3 tools/fake-mia.py --mfg <hex>` for the
   manufacturer data; if the real adv carries extra service UUIDs / TxPower /
   Flags AD, extend the script accordingly (ServiceUUIDs, `Includes`
   tx-power, raw `Data` property) and re-run.
3. **Retry the MG app** (kill & reopen, vehicle screen, btmon attached).
   Success signature: btmon `LE Create Connection` + fake-mia log
   `[attempt 1] official app subscribed — sending challenge …`.
4. If discovery still fails after cloning: background-scan test (vehicle screen
   → Home, wait ~2 min, watch btmon for a system-initiated connect); then
   consider classic-pairing the fake (adapter alias "BT-ROUTER", discoverable
   on, agent with PIN 0000 — mirrors the official flow), and finally the OTA
   sniffer route (nRF52840 dongle — README option 3).

## Cheatsheet

```
# run the fake box (only ONE instance! check: pgrep -af fake-mia.py)
python3 tools/fake-mia.py [--no-phase-b] [--mfg <hex>]

# on-air sanity (must be ActiveInstances=y 1 and Connectable=b true)
busctl get-property org.bluez /org/bluez/hci0 org.bluez.LEAdvertisingManager1 ActiveInstances
busctl get-property org.bluez /org/bluez/hci0 org.bluez.Adapter1 Connectable

# radio-level truth on registration (params must say Connectable/ADV_IND,
# data lengths must be NON-zero, enable must succeed)
sudo btmon

# console mirror if agent-started (tee)
tail -f /tmp/fake-mia.log
```

iOS verification: nRF Connect (name / svc UUID in ADV / connectable / RSSI).
Do not trust the Settings → Bluetooth list (cached, known-MAC quirks).
