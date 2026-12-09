# MIABLEStatus — Moto Guzzi V85TT MIA BLE reverse engineering (work in progress)

Goal: reverse engineer the Moto Guzzi MIA ("BT-ROUTER" box) BLE protocol from the official
Android/iOS apps and re-implement it in an own iOS app built with **xtool on Linux** (no Xcode).
Milestone 1 (scan + GATT connect + status) done; **milestone 2 (full Cobo BLE auth + PMP2 data
link) still needs to be verified**

## Paths (important for continuing agents)

| What | Path |
|---|---|
| Decompiled **Android APK 1.11.6** (`it.piaggio.motoguzzi`, jadx sources) | `./Moto+Guzzi_1.11.6_APKPure-decompiled/it.piaggio.motoguzzi/sources/` |
| Android manifest / resources | `./Moto+Guzzi_1.11.6_APKPure-decompiled/it.piaggio.motoguzzi/resources/AndroidManifest.xml` |
| Extracted iOS app bundle | `/home/flo/Téléchargements/mgapp/Payload/MotoGuzzi.app/` (binary `MotoGuzzi`, arm64 Mach-O, **FairPlay-encrypted __TEXT** — string literals/UUIDs NOT readable statically; only `__LINKEDIT` symbols are, e.g. `DQPMP2Manager`, `BTRouterCommand`, `PMP2`, `_bmia`, ObjC imports `CBCentralManager`/`CBUUID`/CoreBluetooth) |
| iOS **DQuidPMP2.framework** (PMP2/BTRouter SDK — iOS-only BLE auth, FairPlay-encrypted both slices) | `…/MotoGuzzi.app/Frameworks/DQuidPMP2.framework/DQuidPMP2` — readable symbols only: `-[AuthenticationManager calculateKey:FromSeed:]`, ivars `seed`/`key`/`sharedCode`/`sharedPassword`/`authenticationCharacteristic` (the `sharedPassword` ivar = the 19-byte tail of the auth reply, see below) |
| **This in-progress iOS app (xtool project)** | `./` |
| Connected test iPhone | `iFlo`, UDID `00008130-000E21C23601001C` (USB) — `xtool devices` |
| xtool | 1.24.0 at `/usr/local/bin/xtool`, Darwin SDK installed, auth logged in (Apple ID florian.martet@gmail.com, Team `L9G7ZZB694`) |

## Confirmed BLE facts (on-device, V85TT)

- The MIA box advertises BLE as **`BT-ROUTER`**. Connecting with CoreBluetooth exposes exactly
  one data service: **`24839AC4-8D7E-515C-AA42-267340CF2339`**, with characteristics:
  - `1734594A-B8E7-515C-AA42-267340CF2339` = FIRST char → **notify**, MIA→phone
  - `9B00ACE7-FB0B-59B0-CBE9-AAEE0A26E1A3` = SECOND char → **write + writeNoResp**, phone→MIA
- iOS cannot use classic SPP (no MFi), so the iOS app tunnels PMP2 over this BLE service.
  Android uses classic SPP — RFCOMM **channel 1** (`createRfcommSocket(1)` by reflection, per the
  decompiled APK) — with a **16-byte FEDE auth** (see below).
- After connect + notify on FIRST char, the MIA sends a **raw 7-byte auth challenge** that changes
  every reconnect, e.g. `06 00 00 9c 78 80 6c`. Prefix bytes differ per model — Vespa GTS sends
  `05 04 00 c0 c1 c2 c3` — but the random challenge is always the **last 4 bytes**.

### 1. Key link (phone = central, to the vehicle's GATT)

1. Vehicle notifies on `1734…`: **7-byte challenge** `xx yy 00 c0 c1 c2 c3` (prefix varies per
   model; `c0..c3` random each time).
2. Phone **writes without response** on `9B00…` a **16-byte reply (APK format, what we now send)**:
   `FF 00 00 00 00 00 k0 k1 k2 k3 00 00 00 00 00 cs`
   - Key = **"FEDE" mask** (ground truth: `CoboUtils.MASK = {70, 69, 68, 69}` in the decompiled
     MG 1.11.6 APK): `k0 = c1^0x46`, `k1 = (c0^c1)&0x45`, `k2 = ~((c3^c2)&0x44)`, **`k3 = c2^0x45`**.
   - Checksum (Java signed-byte arithmetic): `cs = (int8(c0)+255+int8(c1)+int8(c2)+int8(k3)) & 0xFF`.
   - Moto Guzzi APK worked example (decompiled apk): seed `01 02 03 04` → `k3 = 03^45 = 46`, `cs = (1+255+2+3+70)&0xFF = 4B`.
   - Piaggio GTS example (vesnavi github project, iOS): challenge `06 00 00 18 d9 21 81` → c = `18 d9 21 81` → key `9F 41 FF 64`.
3. Vehicle notifies a **6-byte answer** — the phone must **save it** (it is replayed later).
   No reply from the phone within ~5 s → vehicle disconnects.

### 2. Data link (phone = GATT server / peripheral, vehicle = central — ROLE REVERSAL)

1. Right after receiving the answer, the phone **closes the key link itself** (~30 ms) and
   **starts advertising** service `24839AC4…` (CBPeripheralManager, `bluetooth-peripheral`
   background mode). ~200 ms later the **vehicle connects to the phone**, subscribes to
   indications on `1734…` (CCCD `02 00`), and writes `05 04 00` (GTS; the answer-request —
   prefix may differ per model) on `9B00…`.
2. Phone **indicates** (not notify!) the saved 6-byte answer, then the PMP2/DQ init sequence:

   | Vehicle writes (`9B00`) | Phone indicates (`1734`) |
   |---|---|
   | `05 04 00` | 6-byte answer, then `0x70` + `00 01 01 03 02 00 00 01 01 01 04 02 00 FF` |
   | `0x70` (`C0 44 51 00 70 0A …`) | `0x01` (empty) |
   | `0x02` | `0x06` (empty), then `0x10` (empty) |
   | `0x11` | `0x23` + `01 00`, then `0x28` + 299-byte CAN-signal subscription (V85TT list, `Cobo.structuredSubscribePayload`) → **ready** |
   | `C0 80 …` (CAN data, ~4×/s) | — |

3. After init: the vehicle streams `C0 80 …` CAN frames (16-bit signals big-endian, ordered as
   the `0x28` list), the phone sends `0x27` parameter reads (answered `0x30`), and dash `C6 …`
   packets for navigation. **No `F0 len 00` ACKs on BLE** (the classic link uses them) — ATT
   write responses and indication confirmations replace them.

DQ packets inside `C0` frames: `44 51 00 cmd len payload checksum` (checksum = sum from `44`
mod 256; payload >127 B uses 2-byte len `len|0x8000`, split into 128-byte `C1/D0…/En` frames).

iOS implementation requirements (all in this app): `CBPeripheralManager` +
`UIBackgroundModes: bluetooth-peripheral`; indications flow-controlled (`updateValue` returns
false → wait `peripheralManagerIsReady`); **respond to every ATT write request**; the vehicle's
writes are write *requests*; `maximumUpdateValueLength ≥ 128` for the 0x28 frame.

### Classic SPP auth (Android path — now the source of truth, APK-verified)

`CoboBtClassicService` 16-byte variant: MIA→`FF …c0 c1 c2 c3…` (seed at offsets 6–9), reply
`FF 00×5 k0 k1 k2 k3 00×5 cs` with the **FEDE mask** (`k3 = c2 ^ 0x45`) and checksum
`cs = (int8(c0)+255+int8(c1)+int8(c2)+int8(k3)) & 0xFF` — Verified against the decompiled Moto Guzzi 1.11.6 APK
(`CoboUtils.java` MASK = `{70, 69, 68, 69}` = FEDE).

## Open questions (V85TT specifics)

1. **🔴 OPEN — which auth-reply layout does the V85TT expect on BLE?** The Android APK settles
   the classic-SPP path (16 B, `FF 00×5 key 00×5 ck`, FEDE) but contains **no BLE key-link code**
   (only the GATT-server half, `CoboBleService`, which does no auth; `CoboUtils` 7/6/3 message
   lengths confirm the 7-B challenge / 6-B answer only). The two formats are mutually exclusive —
   wrong length or wrong key offset fails regardless of mask:
   - **Scenario A** — the box expects the APK 16-B frame → we now send it; auth should pass.
   - **Scenario B** — the box expects the iOS 23-B layout (4-B key at offset 0 + 19-B
     `sharedPassword` tail) with the **Moto Guzzi** tail, which may differ from the Vespa GTS
     one we tried → the 16-B reply gets dropped, and only a capture reveals the right tail.
   **How to settle it** (either one is enough):
   - *On-bike test* with the current APK-format reply: answer → Scenario A; immediate drop
     after our 16-B write → Scenario B (or a transport-level issue — check the log signature).
   - *Fake-MIA capture (Phase A)*: the official MG app's reply **is** the expected layout — 16 B
     APK-style confirms A; 23 B key+tail confirms B and harvests the MG tail (→ `Cobo.gtsKeyReplyTail`).
   - *OTA sniffing*: shows the reply the real box accepts, unfiltered.
2. ~~**The `0x28` signal list**~~ **Resolved from the APK**: regenerated from
   `resources/res/raw/motoguzzi_v85.dbc` (12 `BO_` frames, 37 signals, rate 250 ms) — see
   `Cobo.structuredSubscribePayload` (299 B). The capture mode's data-link mirror can still
   diff the MG app's own 0x28 for confirmation.
3. **Answer-request prefix** on the V85TT: probably `06 00 00` (same as its challenge) — detection
   is intentionally flexible (`xx yy 00`, raw bytes always logged).
4. ~~**`0x27` read IDs**~~ **Resolved from the APK**: the MG app only sends `READ_SW_VERSION`
   (`FF 06`) per session (`PMP2DashboardConnector.onConnection`); `readIDs` updated accordingly.

## Other BLE profiles found in the Android APK (for other models / legacy)

| Profile | Advertised name | Service | Notify char | Write char | Source |
|---|---|---|---|---|---|
| **Cobo / BT-ROUTER (V85TT, confirmed)** | `BT-ROUTER` | `24839AC4-8D7E-515C-AA42-267340CF2339` | `1734594A-B8E7-515C-AA42-267340CF2339` (on-device) | `9B00ACE7-…-AAEE0A26E1A3` | `com/dquid/cobolibrary/CoboUtils.java` + vesnavi |
| PMP3 (Hella MIA, e.g. some models) | `PMP3*` / `NOPAIR*` | `00001815-…-00805F9B34FB` | `00002A5A-…` | `00002A56-…` | `com/hella/pmp3lib/BLE.java:146-148`, `PMP3DashboardConnector.onScanResult` |
| dquid legacy "DQIO" box | `DQIO` (+16-char serial classic), mfg `0xBBBB` w/ pairwise-swapped 16B serial | `88FE7F19-B739-4029-909B-38A74465DD7B` | `85279D3F-…-09C40F0D935A` | `85279D3F-…-09C40F0D935B` (16 B zero-padded) | `com/dquid/sdk/core/BluetoothLEService.java:43-46` |

Note: the APK's `FIRST_CHARACTERISTIC_UUD` constant (`CoboUtils.java:11`) is
`1734594A-B8E7-5B1A-B6B1-DD5243059A57`, which differs from the notify characteristic observed
on-device on the V85TT (`1734594A-B8E7-515C-AA42-267340CF2339`); the service and write
characteristics match in both.

## This app (build & run)

```
xtool dev build                                            # → xtool/MIABLEStatus.app
xtool dev run --usb --udid 00008130-000E21C23601001C       # sign + install + verify on iFlo
```

- `xtool.yml`: `bundleID: dev.flo.miablestatus`, custom `infoPath: MIABLEStatus-Info.plist`
  (`NSBluetoothAlwaysUsageDescription` + `UIBackgroundModes: bluetooth-central, bluetooth-peripheral`)
- Sources:
  - `Cobo.swift` — protocol layer ported from vesnavi (MIT, attribution in file): UUIDs, FEDE
    `keyReply` + 19-byte tail, DQ packet framing (`frames()`), `initPayload`/`subscribePayload`/
    `structuredSubscribePayload` (GTS list)/`0x27` reads, `CoboKeyFetch` (challenge→reply→answer
    state machine, model-agnostic detection), `CoboServerSession` (answer request → init dance →
    CAN data, stall retry/proceedWithoutInit logic)
  - `BLEManager.swift` — CoreBluetooth central (scanner, GATT table, key link: 16-B APK-format
    reply written without response, 6-B answer saved) **+ peripheral role**: advertises the Cobo service after
    the answer, handles the vehicle's connection, ATT write responses, flow-controlled
    indications, init watchdog (2 s quiet → resend ×2 → key-link stall reset → proceed without
    engine data), CAN frame logging (throttled), 10 s answer-request watchdog, rejection backoff
    2→4→8→10 s — **+ fake-MIA capture mode** (advertise as `BT-ROUTER`, scripted challenges incl.
    a mask probe, capture the official app's reply/tail, data-link mirror harvesting MG's
    `0x70`/`0x23`/`0x28`)
  - `ContentView.swift` — status UI (radio, key link, 6-byte answer, data link stage, CAN count,
    GATT table, device list, log)
  - `MIABLEStatusApp.swift` — `@main`
- Swift 6 strict concurrency: central-side delegates pass Sendable snapshots into
  `Task { @MainActor … }`; peripheral-side delegates use synchronous `MainActor.assumeIsolated`
  (CBPeripheralManager runs on the main queue), ATT responses sent in the nonisolated delegate
  body, the vehicle's `CBCentral` crosses via a `nonisolated(unsafe)` slot.
- Protocol layer verified against the reference: `Cobo.swift` compiled on the host Swift toolchain
  and checked byte-for-byte against vesnavi's captured vectors — key formula 7/7 (incl. the
  vesnavi GTS example challenge `18 d9 21 81` → `9F 41 FF 64`), all DQ frames (0x70/0x01/0x06/0x10/0x23/0x27
  checksums), 0x28 frames `C1/D0/D1/E2` 128/128/128/34 B (vesnavi's 407-B GTS vector — this app's
  299-B V85TT payload frames as `C1/D0/E1` 128/128/53), session dance r1–r7.


### Ground-truth capture — two ways (in order of practicality)

1. **Linux fake-MIA (BEST — works around the iOS phone↔phone discovery problem).**
   `tools/fake-mia.py` on a PC with BlueZ (PetiotPC: Intel AX200 ✓, `python3-dbus` ✓): the PC
   advertises as a real external "BT-ROUTER" GATT server — the official MG app connects to it
   exactly like to the real box. Phase A captures the 16-B APK reply (mask-probe challenge
   first, diffed against `Cobo.keyReply`), Phase B mirrors the data link and harvests MG's
   0x70/0x23/0x28. Run:
   `python3 tools/fake-mia.py` (options: `--no-phase-b`, `--mfg <hex>` to clone the real box's
   manufacturer data into the advertisement if the app won't discover the fake — iOS cannot
   advertise manufacturer data, BlueZ can). Results → `tools/capture-result.json`. Keep the bike
   out of BLE range. The iPhone capture mode (same logic, in-app) stays available for a
   second iOS device.
2. **True bike-direct: OTA sniffing (needs a dongle).** The Cobo links are unencrypted (no
   SMP), so a passive BLE sniffer sees the whole official-app↔bike exchange: challenge, 16-B
   reply, 6-B answer, init payloads, CAN. Hardware: nRF52840 Dongle (~10 €,
   Nordic Sniffer firmware + Wireshark, best), a BBC micro:bit (btlejack), or an ESP32
   (esp32-bt-sniffer). This is the same method that produced the vesnavi protocol doc.
