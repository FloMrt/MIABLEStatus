import Foundation
import CoreBluetooth

// MARK: - Protocol constants (reverse engineered from it.piaggio.motoguzzi APK 1.11.6)
//
// Two BLE profiles exist in the official app:
//
// 1) PMP3 / MIA (com.hella.pmp3lib.BLE + PMP3DashboardConnector) — used by e.g. V85TT ("mg_v85"):
//      scan for advertised name prefix "PMP3" or "NOPAIR"
//      service 00001815-0000-1000-8000-00805F9B34FB
//      notify  00002A5A-0000-1000-8000-00805F9B34FB (enable ALL its descriptors + setNotify)
//      write   00002A56-0000-1000-8000-00805F9B34FB
//
// 2) legacy dquid "DQIO" box (com.dquid.sdk.core.BluetoothLEService):
//      advertised name "DQIO", service 88FE7F19-B739-4029-909B-38A74465DD7B,
//      mfg data company 0xBBBB (48059) with 16-byte pairwise-swapped serial
//      notify  85279D3F-55E7-4963-8F34-09C40F0D935A (CCCD 2902)
//      write   85279D3F-55E7-4963-8F34-09C40F0D935B (16-byte zero-padded chunks)

// 3) "Cobo" service on the BT-ROUTER box (com.dquid.cobolibrary.CoboUtils) — this is what
//    the BT-ROUTER actually exposes over BLE (confirmed on-device):
//      service 24839AC4-8D7E-515C-AA42-267340CF2339
//      FIRST characteristic  1734594A-B8E7-5B1A-B6B1-DD5243059A57 (notify, MIA→phone)
//      SECOND characteristic 9B00ACE7-FB0B-59B0-CBE9-AAEE0A26E1A3 (write, phone→MIA)
//    Framing (CoboParser): 0xC0 = single packet (payload ≤127B);
//      multi-packet: 0xC1 first, then 0xD0|seq middle, 0xE0|seq last — 128-byte chunks
nonisolated(unsafe) let coboServiceUUID = CBUUID(string: "24839AC4-8D7E-515C-AA42-267340CF2339")
nonisolated(unsafe) let coboFirstUUID   = CBUUID(string: "1734594A-B8E7-5B1A-B6B1-DD5243059A57")
nonisolated(unsafe) let coboSecondUUID  = CBUUID(string: "9B00ACE7-FB0B-59B0-CBE9-AAEE0A26E1A3")

nonisolated(unsafe) let pmp3ServiceUUID  = CBUUID(string: "00001815-0000-1000-8000-00805F9B34FB")
nonisolated(unsafe) let pmp3NotifyUUID   = CBUUID(string: "00002A5A-0000-1000-8000-00805F9B34FB")
nonisolated(unsafe) let pmp3WriteUUID    = CBUUID(string: "00002A56-0000-1000-8000-00805F9B34FB")
nonisolated(unsafe) let dquidServiceUUID = CBUUID(string: "88FE7F19-B739-4029-909B-38A74465DD7B")
nonisolated(unsafe) let dquidNotifyUUID  = CBUUID(string: "85279D3F-55E7-4963-8F34-09C40F0D935A")
nonisolated(unsafe) let dquidWriteUUID   = CBUUID(string: "85279D3F-55E7-4963-8F34-09C40F0D935B")
nonisolated(unsafe) let cccdUUID         = CBUUID(string: "00002902-0000-1000-8000-00805F9B34FB")

let miaNamePrefixes = ["PMP3", "NOPAIR", "DQIO", "PMP_", "BT-ROUTER", "BT_ROUTER"]
nonisolated(unsafe) let miaServiceUUIDs = [coboServiceUUID, pmp3ServiceUUID, dquidServiceUUID]
nonisolated(unsafe) let miaNotifyUUIDs  = [coboFirstUUID, pmp3NotifyUUID, dquidNotifyUUID]
nonisolated(unsafe) let miaWriteUUIDs   = [coboSecondUUID, pmp3WriteUUID, dquidWriteUUID]
let miaManufacturerID: UInt16 = 0xBBBB

enum ConnectionStatus: String {
    case bluetoothOff = "Bluetooth off"
    case unauthorized = "Bluetooth permission denied"
    case idle = "Idle"
    case scanning = "Scanning…"
    case connecting = "Connecting…"
    case connected = "GATT connected"
    case discovering = "Discovering services…"
    case ready = "Key link up — notify ON"
    case waitingForVehicle = "Waiting for vehicle to connect back…"
    case handshaking = "Data link — initializing…"
    case dataReady = "✅ Data link ready — vehicle data"
    case disconnected = "Disconnected"
    case failed = "Connection failed"
}

/// Cobo key-link phase (phone = central, fetching the vehicle's 6-byte answer).
enum KeyPhase: String {
    case idle = "—"
    case waitingChallenge = "waiting for 7-byte challenge"
    case replySent = "16-byte APK reply sent — waiting for the 6-byte answer"
    case haveAnswer = "answer received ✅"
}

struct DeviceInfo: Identifiable {
    let id: UUID
    var name: String
    var rssi: Int
    var serviceUUIDs: [String]
    var manufacturerHex: String
    var isCandidate: Bool
    var isConnectable: Bool?
    var serial: String?
}

struct CharInfo: Identifiable {
    let id = UUID()
    var uuid: String
    var properties: String
    var descriptors: [String]
    var isNotifying: Bool
}

struct ServiceInfo: Identifiable {
    let id = UUID()
    var uuid: String
    var chars: [CharInfo]
}

/// Sendable snapshot of a scan result.
private struct ScanSnapshot: Sendable {
    let id: UUID
    let name: String
    let rssi: Int
    let manufacturerData: Data?
    let serviceUUIDStrings: [String]
    let overflowServiceUUIDStrings: [String]
    let localName: String?
    let txPower: Int?
    let isConnectable: Bool?
}

@MainActor
final class BLEManager: NSObject, ObservableObject {
    @Published var centralState: CBManagerState = .unknown
    @Published var status: ConnectionStatus = .idle
    @Published var devices: [DeviceInfo] = []
    @Published var services: [ServiceInfo] = []
    @Published var connectedDeviceName: String?
    @Published var connectedDeviceID: UUID?
    @Published var notifyEnabled = false
    @Published var rxCount = 0
    @Published var lastPayloadHex: String = "—"
    @Published var log: [String] = []
    @Published var autoConnect = true

    private var central: CBCentralManager!
    private var peripheral: CBPeripheral?
    private var notifyChars: [CBCharacteristic] = []
    private var writeChars: [CBCharacteristic] = []
    // Cobo multi-packet reassembly state (CoboParser: 0xC0 single, 0xC1 first, 0xD0 mid, 0xE0 last; 128B chunks)
    private var multiBuf = Data()
    private var multiPayload = Data()
    private var inMulti = false
    private var packetCount = 0

    // MARK: Cobo key link (phone = central) / data link (phone = GATT server)

    private var keyFetch = CoboKeyFetch()
    /// FEDE is ground truth from the decompiled MG APK (`CocoUtils.MASK = {70, 69, 68, 69}`);
    /// the old FEDI alternation was a misreading of that constant.
    private let keyMaskName = "FEDE"
    @Published var keyPhase: KeyPhase = .waitingChallenge
    @Published var coboAnswerHex: String?
    private var coboAnswer: [UInt8]? {
        didSet { coboAnswerHex = coboAnswer.map { Hex.encode($0) } }
    }
    @Published var vehicleConnected = false   // data link: the vehicle connected to our GATT server
    @Published var serverStage = "—"
    @Published var canCount = 0
    private var serverWrites = 0
    private var lastCANLog = Date.distantPast

    private var peripheralManager: CBPeripheralManager?
    private var coboServiceAdded = false
    private var coboIndicateChar: CBMutableCharacteristic?
    private var scooterCentral: CBCentral?
    private var scooterSubscribed = false
    private var session: CoboServerSession?
    private var indicationQueue: [[UInt8]] = []
    private var awaitingVehicle = false
    private var serverWatchdog: Task<Void, Never>?
    private var stallResetTried = false
    private var stallResetting = false
    private var stallResetWatchdog: Task<Void, Never>?
    private var keyRejections = 0

    // MARK: Ground-truth capture mode ("fake MIA" — see README)
    //
    // The first on-bike test (GTS 23-byte reply) was rejected: the decompiled Moto Guzzi APK
    // is the source of truth and its reply is the 16-byte SPP frame with a checksum
    // (`Cobo.keyReply`). In this mode the app advertises as a fake "BT-ROUTER" GATT server:
    // the OFFICIAL Moto Guzzi app connects to it as central, we send a chosen 7-byte challenge
    // and capture its raw auth reply (expect the APK 16-byte `FF … key … ck` frame — anything
    // else, e.g. a key + sharedPassword tail, is iOS-only and goes to `gtsKeyReplyTail`).
    // Then we replay the data-link role reversal (we connect back to its GATT server,
    // answer request → init dance) and capture MG's 0x70/0x23/0x28 init payloads byte-exact.

    @Published var captureMode = false
    @Published var capturePhase = "off"
    @Published var captureChallengeHex = "—"
    @Published var captureReplyHex: String?
    @Published var captureKeyHex = "—"
    @Published var captureFormulaNote = "—"
    @Published var captureTailHex = "—"
    @Published var capture0x70Hex: String?
    @Published var capture0x23Hex: String?
    @Published var capture0x28Hex: String?
    @Published var captureAnswerEchoOK = false

    /// Mask-probing challenges. With c = `FF 00 00 FF` the reply's 4 key bytes equal the mask
    /// itself (m0, m1, ~m2, m3) — the first capture reads the whole formula off the official
    /// app, no guessing. Cycled per key-link connection.
    private static let captureChallenges: [[UInt8]] = [
        [0x06, 0x00, 0x00, 0xFF, 0x00, 0x00, 0xFF],   // V85TT prefix, mask probe
        [0x06, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00],   // zeros
        [0x06, 0x00, 0x00, 0x12, 0x34, 0x56, 0x78],   // mixed, verification
        [0x05, 0x04, 0x00, 0xFF, 0x00, 0x00, 0xFF],   // GTS prefix (diagnostic)
    ]
    /// Fixed 6-byte answer we send as the fake vehicle (recognizable when the app replays it).
    private static let captureAnswer: [UInt8] = [0xA0, 0xA1, 0xA2, 0xA3, 0xA4, 0xA5]
    private var captureAttempt = 0
    private var captureCurrentChallenge: [UInt8] = []
    private var captureWriteBuf: [UInt8] = []
    private var captureReplyDone = false
    private var captureAnswerSent = false
    private var captureSaw0x70 = false
    private var capturePhaseBStarted = false
    private var captureAppPeripheralID: UUID?
    private var captureQuietTimer: Task<Void, Never>?
    private var captureAnswerWatchdog: Task<Void, Never>?
    private var capturePhaseBWatchdog: Task<Void, Never>?

    override init() {
        super.init()
        central = CBCentralManager(delegate: self, queue: nil)
        // Data link (Cobo): the vehicle connects TO the phone's GATT server after the key link.
        peripheralManager = CBPeripheralManager(delegate: self, queue: nil)
    }

    // MARK: Public actions

    func startScanning() {
        guard central.state == .poweredOn else { return }
        if captureMode {
            addLog("🧪 Scanning is driven by capture mode — turn Fake-MIA off to scan manually")
            return
        }
        devices.removeAll()
        services.removeAll()
        status = .scanning
        central.scanForPeripherals(withServices: nil,
                                    options: [CBCentralManagerScanOptionAllowDuplicatesKey: true])
        addLog("Scanning started (all peripherals)")
        Task { [weak self] in
            try? await Task.sleep(for: .seconds(60))
            self?.stopScanning()
        }
    }

    func stopScanning() {
        central.stopScan()
        if status == .scanning { status = .idle }
        addLog("Scanning stopped")
    }

    private var connectTimeoutTask: Task<Void, Never>?

    func connect(_ device: DeviceInfo) {
        guard let p = central.retrievePeripherals(withIdentifiers: [device.id]).first else {
            addLog("Cannot retrieve peripheral \(device.id)")
            return
        }
        if device.isConnectable == false {
            addLog("⚠️ \(device.name) advertises NON-CONNECTABLE BLE — a GATT connect will hang/fail")
        }
        stopScanning()
        status = .connecting
        addLog("Connecting to \(device.name) [\(device.id.uuidString.prefix(8))…]")
        peripheral = p
        central.connect(p, options: nil)
        // 15 s connect timeout, like the Android app's connectTimeoutTimer
        connectTimeoutTask?.cancel()
        connectTimeoutTask = Task { [weak self] in
            try? await Task.sleep(for: .seconds(15))
            self?.handleConnectTimeout(p.identifier)
        }
    }

    private func handleConnectTimeout(_ id: UUID) {
        guard status == .connecting else { return }
        addLog("⏱ Connection timeout after 15 s — cancelling")
        if let p = central.retrievePeripherals(withIdentifiers: [id]).first {
            central.cancelPeripheralConnection(p)
        }
        status = .failed
    }

    func disconnect() {
        if let p = peripheral { central.cancelPeripheralConnection(p) }
    }

    // MARK: Helpers

    private func addLog(_ line: String) {
        let stamp = DateFormatter.localizedString(from: Date(), dateStyle: .none, timeStyle: .medium)
        log.insert("[\(stamp)] \(line)", at: 0)
        if log.count > 200 { log.removeLast() }
    }

    private static func isCandidate(_ s: ScanSnapshot) -> Bool {
        let name = (s.name.isEmpty ? (s.localName ?? "") : s.name).uppercased()
        if miaNamePrefixes.contains(where: { name.hasPrefix($0) }) { return true }
        let svcs = (s.serviceUUIDStrings + s.overflowServiceUUIDStrings).map { $0.uppercased() }
        if miaServiceUUIDs.contains(where: { svcs.contains($0.uuidString.uppercased()) }) { return true }
        if let mfg = s.manufacturerData, mfg.count >= 2,
           mfg.prefix(2).withUnsafeBytes({ $0.load(as: UInt16.self).littleEndian }) == miaManufacturerID {
            return true
        }
        return false
    }

    private static func serialFromManufacturerData(_ data: Data) -> String? {
        guard data.count >= 18 else { return nil }
        var bytes = Array(data.suffix(from: 2).prefix(16))
        for i in 0..<8 { bytes.swapAt(i, 15 - i) }
        return String(bytes: bytes, encoding: .ascii)
    }

    // MARK: Event handlers (called on MainActor)

    private func handleScanResult(_ s: ScanSnapshot) {
        let candidate = Self.isCandidate(s)
        let entry = DeviceInfo(
            id: s.id,
            name: s.name.isEmpty ? (s.localName ?? "(unnamed)") : s.name,
            rssi: s.rssi,
            serviceUUIDs: s.serviceUUIDStrings + s.overflowServiceUUIDStrings,
            manufacturerHex: s.manufacturerData?.map { String(format: "%02x", $0) }.joined() ?? "",
            isCandidate: candidate,
            isConnectable: s.isConnectable,
            serial: s.manufacturerData.flatMap { Self.serialFromManufacturerData($0) }
        )
        if let idx = devices.firstIndex(where: { $0.id == entry.id }) {
            devices[idx] = entry
        } else {
            devices.append(entry)
            devices.sort { $0.isCandidate && !$1.isCandidate || ($0.isCandidate == $1.isCandidate && $0.rssi > $1.rssi) }
            addLog("BLE dev: \(entry.name) rssi=\(entry.rssi) conn=\(entry.isConnectable.map { $0 ? "yes" : "NO" } ?? "?") svcs=\(entry.serviceUUIDs.joined(separator: ",")) mfg=\(entry.manufacturerHex.prefix(32))\(entry.isCandidate ? "  <== MIA candidate" : "")")
        }
        // Capture mode Phase B: connect to the official app's GATT-server advertisement.
        if captureMode {
            if captureAnswerSent, entry.isCandidate, peripheral == nil {
                captureAppPeripheralID = entry.id
                addLog("📡 Found the app's Cobo advertisement (\(entry.name)) — connecting for the data-link mirror")
                connect(entry)
            } else if !devices.contains(where: { $0.id == entry.id }) {
                addLog("BLE dev: \(entry.name) rssi=\(entry.rssi) svcs=\(entry.serviceUUIDs.joined(separator: ","))")
            }
            return
        }
        if autoConnect, candidate, s.isConnectable != false, status == .scanning, peripheral == nil {
            connect(entry)
        }
    }

    private func handleConnected(_ id: UUID, name: String?) {
        guard let p = central.retrievePeripherals(withIdentifiers: [id]).first else { return }
        peripheral = p
        p.delegate = self
        connectTimeoutTask?.cancel()
        connectedDeviceName = name ?? p.name
        connectedDeviceID = id
        status = .discovering
        services.removeAll()
        // Fresh key-link cycle (a new challenge always restarts the exchange). Mask is FEDE
        // (APK ground truth); the GTS/iOS tail is gone — the reply is the 16-byte APK frame.
        keyFetch = CoboKeyFetch()
        keyPhase = .waitingChallenge
        inMulti = false
        multiBuf.removeAll()
        multiPayload.removeAll()
        addLog("GATT connected to \(name ?? p.name ?? "?"), discovering ALL services…")
        p.readRSSI()
        p.discoverServices(nil)
    }

    private func handleRSSI(_ id: UUID, rssi: Int, error: String?) {
        if let idx = devices.firstIndex(where: { $0.id == id }) { devices[idx].rssi = rssi }
        if let e = error { addLog("readRSSI error: \(e)") }
    }

    private func handleDisconnected(_ id: UUID, error: String?) {
        connectTimeoutTask?.cancel()
        notifyEnabled = false
        notifyChars.removeAll()
        writeChars.removeAll()
        stallResetting = false
        if captureMode {
            // Phase B central link (to the official app's GATT server) dropped, or the app
            // re-ran its key link cycle: start over. Captured values are kept.
            addLog("App data link dropped — " + (capture0x28Hex == nil
                ? "re-advertising for a fresh key-link attempt" : "capture already complete ✅"))
            if capture0x28Hex == nil {
                captureAnswerSent = false
                captureReplyDone = false
                captureWriteBuf.removeAll()
                captureAnswerEchoOK = false
                startCaptureAdvertising()
            }
            return
        }
        if awaitingVehicle {
            // We closed the key link ourselves after receiving the answer — the vehicle is
            // expected to connect to our GATT server next. Not a failure.
            status = .waitingForVehicle
            addLog("Key link closed (expected) — advertising, waiting for the vehicle to connect back")
            return
        }
        status = .disconnected
        if keyPhase == .replySent {
            // The vehicle dropped the link right after our reply: rejected (reply format?
            // transport mismatch?) or just switched on / busy (seen 28× in a row on a GTS
            // before accepting — back off and retry).
            keyRejections += 1
            let delay = min(2.0 * pow(2, Double(keyRejections - 1)), 10.0)
            addLog("⚠️ Vehicle dropped the link after our reply (\(keyRejections)×, mask \(keyMaskName)) — retrying the key link in \(Int(delay)) s")
            Task { [weak self] in
                try? await Task.sleep(for: .seconds(delay))
                self?.restartKeyLink()
            }
            return
        }
        addLog("Disconnected" + (error.map { ": \($0)" } ?? ""))
        if peripheral != nil, status != .failed {
            restartKeyLink()
        }
    }

    /// Re-run the key link against the remembered vehicle (the challenge changes every time).
    private func restartKeyLink() {
        guard let id = connectedDeviceID,
              let p = central.retrievePeripherals(withIdentifiers: [id]).first else {
            addLog("No remembered vehicle — scan to reconnect")
            status = .idle
            return
        }
        guard status != .connecting, status != .discovering else { return }
        status = .connecting
        addLog("Re-running the key link…")
        central.connect(p, options: nil)
        connectTimeoutTask?.cancel()
        connectTimeoutTask = Task { [weak self] in
            try? await Task.sleep(for: .seconds(15))
            self?.handleConnectTimeout(id)
        }
    }

    private func handleServicesDiscovered(_ id: UUID, error: String?) {
        guard let p = central.retrievePeripherals(withIdentifiers: [id]).first else { return }
        guard error == nil else { addLog("Service discovery error: \(error!)"); return }
        services = (p.services ?? []).map { svc in
            ServiceInfo(uuid: svc.uuid.uuidString, chars: [])
        }
        addLog("Found \(p.services?.count ?? 0) services: \(p.services?.map { $0.uuid.uuidString }.joined(separator: ", ") ?? "")")
        for svc in p.services ?? [] {
            addLog("  discovering chars of \(svc.uuid.uuidString)")
            p.discoverCharacteristics(nil, for: svc)
        }
    }

    private func handleCharacteristicsDiscovered(_ id: UUID, serviceUUID: String, error: String?) {
        guard let p = central.retrievePeripherals(withIdentifiers: [id]).first,
              let svc = p.services?.first(where: { $0.uuid.uuidString.uppercased() == serviceUUID.uppercased() })
        else { return }
        guard error == nil else { addLog("Char discovery error on \(serviceUUID): \(error!)"); return }
        var chars: [CharInfo] = []
        for c in svc.characteristics ?? [] {
            let props = c.properties
            var pDesc: [String] = []
            if props.contains(.broadcast) { pDesc.append("broadcast") }
            if props.contains(.read) { pDesc.append("read") }
            if props.contains(.writeWithoutResponse) { pDesc.append("writeNoResp") }
            if props.contains(.write) { pDesc.append("write") }
            if props.contains(.notify) { pDesc.append("notify") }
            if props.contains(.indicate) { pDesc.append("indicate") }
            if props.contains(.authenticatedSignedWrites) { pDesc.append("signedWrite") }
            let descs = c.descriptors?.map { $0.uuid.uuidString } ?? []
            chars.append(CharInfo(uuid: c.uuid.uuidString, properties: pDesc.joined(separator: ","), descriptors: descs, isNotifying: c.isNotifying))
            addLog("    char \(c.uuid.uuidString) props=\(pDesc.joined(separator: ",")) descs=\(descs.joined(separator: ","))")
        }
        if let idx = services.firstIndex(where: { $0.uuid.uppercased() == serviceUUID.uppercased() }) {
            services[idx].chars = chars
        }
        // Enable notifications on every characteristic that supports notify/indicate
        for c in svc.characteristics ?? [] where c.properties.contains(.notify) || c.properties.contains(.indicate) {
            notifyChars.append(c)
            p.setNotifyValue(true, for: c) // iOS writes the CCCD (2902) automatically
            addLog("  -> setNotify(true) on \(c.uuid.uuidString)\(miaNotifyUUIDs.contains(c.uuid) ? " (MIA notify char)" : "")")
        }
        for c in svc.characteristics ?? [] where c.properties.contains(.write) || c.properties.contains(.writeWithoutResponse) {
            writeChars.append(c)
            addLog("  -> write char \(c.uuid.uuidString)\(miaWriteUUIDs.contains(c.uuid) ? " (MIA write char)" : "")")
        }
    }

    private func handleNotificationState(_ id: UUID, charUUID: String, isNotifying: Bool, error: String?) {
        if let error { addLog("Notify error on \(charUUID): \(error)"); return }
        // Capture mode Phase B: we subscribed to the app's data link → send the answer request.
        if captureMode {
            if isNotifying, charUUID.uppercased() == Cobo.notifyCharUUID.uppercased() {
                beginCapturePhaseBHandshake()
            }
            return
        }
        if miaNotifyUUIDs.contains(where: { $0.uuidString.uppercased() == charUUID.uppercased() }) {
            notifyEnabled = isNotifying
            status = isNotifying ? .ready : .connected
        }
        addLog("isNotifying=\(isNotifying) for \(charUUID)")
    }

    private func handleValueUpdate(_ charUUID: String, _ data: Data) {
        rxCount += 1
        lastPayloadHex = data.map { String(format: "%02x", $0) }.joined(separator: " ")
        if rxCount <= 8 || rxCount % 25 == 0 {
            addLog("RX #\(rxCount) (\(data.count)B) \(charUUID.prefix(8))…: \(lastPayloadHex.prefix(120))")
        }
        deframe(data)
    }

    // MARK: Cobo key link → data link (protocol ported from vesnavi, see Cobo.swift)

    private func hex(_ d: [UInt8]) -> String { Hex.encode(d) }

    /// Raw (unframed) notify from the key link: the 7-byte challenge, then the 6-byte answer.
    private func handleKeyLinkData(_ data: Data) {
        let b = [UInt8](data)
        switch keyFetch.handle(b) {
        case .challenge(let challenge, let reply):
            stallResetting = false
            keyRejections = 0
            addLog("🔑 Challenge \(hex(challenge)) → 16-byte APK reply: key \(hex(Array(reply[6...9]))) (\(keyMaskName) mask), ck \(String(format: "%02X", reply[15]))")
            writeRaw(Data(reply))
            keyPhase = .replySent
        case .answer(let a):
            keyPhase = .haveAnswer
            coboAnswer = a
            addLog("🔑 6-byte answer \(hex(a)) — auth accepted ✅")
            beginServerPhase()
        case .ignored(let b):
            addLog("(key link, ignored) \(hex(b))")
        }
    }

    /// Mirrors the official app: advertise the Cobo service, then close the key link ourselves;
    /// the vehicle reconnects to the iPhone's GATT server within a fraction of a second.
    private func beginServerPhase() {
        guard let pm = peripheralManager, pm.state == .poweredOn, coboServiceAdded else {
            addLog("⚠️ iPhone GATT server not ready — closing the link, will retry")
            if let p = peripheral { central.cancelPeripheralConnection(p) }
            return
        }
        awaitingVehicle = true
        status = .waitingForVehicle
        if !pm.isAdvertising {
            pm.startAdvertising([CBAdvertisementDataServiceUUIDsKey: [CBUUID(string: Cobo.serviceUUID)]])
        }
        addLog("📡 Advertising the Cobo service and closing the key link (like the official app)")
        if let p = peripheral { central.cancelPeripheralConnection(p) }
        serverWatchdog?.cancel()
        serverWatchdog = Task { [weak self] in
            // The official app also re-runs the key link ~10 s after a vehicle that never connects back.
            try? await Task.sleep(for: .seconds(10))
            guard let self, !Task.isCancelled, self.awaitingVehicle else { return }
            self.addLog("⚠️ Vehicle didn't connect back within 10 s — restarting the key link")
            self.endServerLink(reconnect: true)
        }
    }

    /// Publish the Cobo service on the phone's GATT server (needed for the data link).
    private func addCoboServiceIfNeeded() {
        guard let pm = peripheralManager, pm.state == .poweredOn, !coboServiceAdded else { return }
        let write = CBMutableCharacteristic(type: CBUUID(string: Cobo.writeCharUUID),
                                            properties: [.write, .writeWithoutResponse],
                                            value: nil, permissions: [.writeable])
        let indicate = CBMutableCharacteristic(type: CBUUID(string: Cobo.notifyCharUUID),
                                               properties: [.notify, .indicate],
                                               value: nil, permissions: [.readable])
        let service = CBMutableService(type: CBUUID(string: Cobo.serviceUUID), primary: true)
        service.characteristics = [write, indicate]
        pm.add(service)
        coboIndicateChar = indicate
    }

    private func endServerLink(reconnect: Bool) {
        serverWatchdog?.cancel()
        serverWatchdog = nil
        stallResetWatchdog?.cancel()
        stallResetWatchdog = nil
        session = nil
        scooterCentral = nil
        scooterSubscribed = false
        vehicleConnected = false
        serverStage = "—"
        indicationQueue.removeAll()
        if let pm = peripheralManager, pm.isAdvertising { pm.stopAdvertising() }
        awaitingVehicle = false
        // A dropped data link invalidates the old answer — start over from the key link.
        coboAnswer = nil
        if reconnect { restartKeyLink() }
    }

    // MARK: Ground-truth capture mode ("fake MIA")

    /// Toggle the fake-BT-ROUTER GATT server the official MG app can authenticate against.
    func setCaptureMode(_ on: Bool) {
        captureMode = on
        if on {
            stopScanning()
            addCoboServiceIfNeeded()
            startCaptureAdvertising()
            addLog("🧪 Fake-MIA mode ON — procedure: install the OFFICIAL Moto Guzzi app (App Store, logged in, your V85TT in the garage), open its vehicle/dashboard screen — it should find this fake 'BT-ROUTER' and connect. Switching apps is fine (both background modes are set). Stay away from the real bike.")
        } else {
            captureQuietTimer?.cancel()
            captureAnswerWatchdog?.cancel()
            capturePhaseBWatchdog?.cancel()
            central.stopScan()
            if let pm = peripheralManager, pm.isAdvertising { pm.stopAdvertising() }
            if peripheral != nil { disconnect() }
            if let id = connectedDeviceID, id == captureAppPeripheralID {
                connectedDeviceID = nil
                connectedDeviceName = nil
            }
            capturePhase = "off"
            addLog("🧪 Fake-MIA mode OFF")
        }
    }

    private func startCaptureAdvertising() {
        guard let pm = peripheralManager, pm.state == .poweredOn else {
            addLog("⚠️ Peripheral manager not ready — Bluetooth on?")
            return
        }
        addCoboServiceIfNeeded()
        guard coboServiceAdded else { return }
        if !pm.isAdvertising {
            // The real box advertises the name "BT-ROUTER" (plus the service UUID; the official
            // app's auto-reconnect from background implies a service-UUID scan filter, so the
            // advertisement is discoverable even while this app is in the background).
            pm.startAdvertising([CBAdvertisementDataLocalNameKey: "BT-ROUTER",
                                 CBAdvertisementDataServiceUUIDsKey: [CBUUID(string: Cobo.serviceUUID)]])
        }
        capturePhase = "advertising as BT-ROUTER"
        addLog("🧪 Advertising as fake 'BT-ROUTER' — open the official MG app's vehicle screen")
    }

    /// The official app subscribed to our fake notify char (key link): send the next challenge.
    private func handleCaptureSubscribe() {
        if let pm = peripheralManager, pm.isAdvertising { pm.stopAdvertising() }   // one central at a time, like the real box
        scooterCentral = coboCentralSlot
        scooterSubscribed = true
        captureWriteBuf.removeAll()
        captureReplyDone = false
        captureAnswerSent = false
        captureCurrentChallenge = Self.captureChallenges[captureAttempt % Self.captureChallenges.count]
        captureAttempt += 1
        captureChallengeHex = Hex.encode(captureCurrentChallenge)
        capturePhase = "challenge sent — waiting for the app's reply"
        addLog("🧪 Official app subscribed (key link) — sending challenge #\(captureAttempt): \(captureChallengeHex)")
        enqueueIndication(captureCurrentChallenge)
    }

    /// A write from the official app on our fake write char — expected: the APK 16-byte auth
    /// reply (`FF 00*5 [key] 00*5 ck`). The legacy iOS layout (4-byte key + tail, 23 B) is
    /// still analysed if it shows up.
    private func handleCaptureWrite(_ bytes: [UInt8]) {
        addLog("RX⇠ (\(bytes.count) B) \(Hex.encode(bytes))")
        guard !captureReplyDone else { return }
        captureWriteBuf += bytes
        if captureWriteBuf.count == 16, captureWriteBuf[0] == 0xFF {
            finishCaptureReply()
            return
        }
        if captureWriteBuf.count >= 23 {
            finishCaptureReply()
            return
        }
        // If the app's reply is shorter (different protocol version?), complete after
        // 400 ms of write-quiet so we still capture whatever it sent.
        captureQuietTimer?.cancel()
        captureQuietTimer = Task { [weak self] in
            try? await Task.sleep(for: .milliseconds(400))
            guard let self, self.captureMode, !self.captureReplyDone, !self.captureWriteBuf.isEmpty else { return }
            self.addLog("ℹ️ The app's reply is neither 16 B (APK) nor ≥ 23 B — capturing what arrived (\(self.captureWriteBuf.count) B)")
            self.finishCaptureReply()
        }
    }

    private func finishCaptureReply() {
        captureReplyDone = true
        captureQuietTimer?.cancel()
        let reply = captureWriteBuf
        let c = Array(captureCurrentChallenge.dropFirst(3))   // random challenge = last 4 bytes
        captureReplyHex = Hex.encode(reply)
        guard reply.count >= 4 else {
            addLog("⚠️ Reply too short to contain a key — see raw log; toggling capture off/on restarts")
            return
        }
        // APK format first (`CoboBtClassicService.ConnectedThread`): a 16-byte frame
        // `FF 00*5 [key] 00*5 ck` — the key sits at offsets 6..9, the checksum at 15.
        if reply.count == 16, reply[0] == 0xFF {
            let key = Array(reply[6...9])
            captureKeyHex = Hex.encode(key)
            let expected = Cobo.keyReply(challenge: c)
            captureFormulaNote = reply == expected ? "matches the APK 16-byte reply (FEDE + checksum) ✅" : "16-byte frame, but differs from the APK reply — see log"
            captureTailHex = Hex.encode(Array(reply[10...14]))
            addLog("🎯 CAPTURED the official app's auth reply (16 B, APK format) to challenge \(Hex.encode(captureCurrentChallenge))")
            addLog("   key  \(captureKeyHex) — \(captureFormulaNote)")
            addLog("   ck   \(String(format: "%02X", reply[15]))   padding \(captureTailHex)")
            capturePhase = "reply captured — sending our 6-B answer"
            Task { [weak self] in
                try? await Task.sleep(for: .milliseconds(150))
                self?.sendCaptureAnswer()
            }
            return
        }
        // Anything else (e.g. the iOS 4-byte key + sharedPassword tail) — keep the legacy
        // GTS analysis so a captured iOS reply still documents itself.
        let key = Array(reply.prefix(4))
        captureKeyHex = Hex.encode(key)
        let expected = Cobo.keyReply(challenge: c)
        if key == Array(expected[6...9]) {
            captureFormulaNote = "key matches FEDE ✅ (non-APK reply layout)"
        } else if c == [0xFF, 0x00, 0x00, 0xFF] {
            // Mask probe: the key bytes ARE the mask (m0, m1, ~m2, m3).
            captureFormulaNote = String(format: "mask = %02X %02X %02X %02X (APK FEDE = 46 45 44 45)",
                                       key[0], key[1], ~key[2] & 0xFF, key[3])
        } else {
            captureFormulaNote = "differs from FEDE — see log"
        }
        addLog("🎯 CAPTURED the official app's auth reply (\(reply.count) B, NOT the APK 16-byte layout) to challenge \(Hex.encode(captureCurrentChallenge))")
        addLog("   key  \(captureKeyHex) — \(captureFormulaNote)")
        if reply.count >= 23 {
            let tail = Array(reply.dropFirst(4).prefix(19))
            captureTailHex = Hex.encode(tail)
            addLog("   tail \(captureTailHex)  ← iOS-style sharedPassword — compare with Cobo.gtsKeyReplyTail")
            if reply.count > 23 {
                addLog("   (extra bytes beyond 23: \(Hex.encode(Array(reply.dropFirst(23)))))")
            }
        } else {
            addLog("   ⚠️ reply shorter than 23 B — first 4 bytes treated as key")
        }
        capturePhase = "reply captured — sending our 6-B answer"
        Task { [weak self] in
            try? await Task.sleep(for: .milliseconds(150))
            self?.sendCaptureAnswer()
        }
    }

    private func sendCaptureAnswer() {
        guard captureMode, captureReplyDone, !captureAnswerSent else { return }
        captureAnswerSent = true
        let answer = Self.captureAnswer
        enqueueIndication(answer)
        addLog("🧪 Sent our chosen 6-B answer \(Hex.encode(answer)) — the app should now close the key link and advertise its Cobo service")
        capturePhase = "answer sent — waiting for the app to close the key link"
        captureAnswerWatchdog?.cancel()
        captureAnswerWatchdog = Task { [weak self] in
            try? await Task.sleep(for: .seconds(5))
            guard let self, self.captureMode, self.captureAnswerSent, self.scooterSubscribed else { return }
            self.addLog("⚠️ The app hasn't closed the key link 5 s after our answer — unexpected; share this log")
        }
    }

    /// The official app closed the key link (expected after our answer) or left early.
    private func handleCaptureUnsubscribe() {
        scooterSubscribed = false
        captureAnswerWatchdog?.cancel()
        guard captureAnswerSent else {
            addLog("🧪 The app left the key link without a reply — re-advertising (next challenge ready)")
            startCaptureAdvertising()
            return
        }
        addLog("🧪 The app closed the key link (expected) — scanning for its Cobo advertisement in 1.5 s (data-link mirror)")
        capturePhase = "waiting to scan for the app's GATT server"
        Task { [weak self] in
            try? await Task.sleep(for: .seconds(1.5))
            self?.startCapturePhaseB()
        }
    }

    /// Phase B: connect back to the official app's GATT server (the data-link role reversal)
    /// and drive the init dance as the fake vehicle, capturing MG's init payloads.
    private func startCapturePhaseB() {
        guard captureMode, captureAnswerSent, capture0x28Hex == nil else { return }
        capturePhaseBStarted = false
        captureSaw0x70 = false
        status = .scanning
        central.scanForPeripherals(withServices: [CBUUID(string: Cobo.serviceUUID)], options: nil)
        capturePhase = "scanning for the app's advertisement"
        addLog("📡 Scanning for the official app's Cobo advertisement…")
        capturePhaseBWatchdog?.cancel()
        capturePhaseBWatchdog = Task { [weak self] in
            try? await Task.sleep(for: .seconds(12))
            guard let self, self.captureMode, self.capturePhase == "scanning for the app's advertisement" else { return }
            self.stopScanning()
            self.addLog("⚠️ The app's advertisement wasn't found within 12 s (same-device discovery can be limited) — the KEY-LINK CAPTURE above is already valid; re-advertising for a fresh key link")
            self.captureAnswerSent = false
            self.captureReplyDone = false
            self.captureWriteBuf.removeAll()
            self.startCaptureAdvertising()
        }
    }

    private func beginCapturePhaseBHandshake() {
        guard capturePhaseBStarted == false else { return }
        capturePhaseBStarted = true
        capturePhase = "connected to the app (data link)"
        addLog("🧪 Subscribed to the app's data link — sending the answer request '05 04 00' in 0.5 s")
        Task { [weak self] in
            try? await Task.sleep(for: .milliseconds(500))
            guard let self, self.captureMode else { return }
            self.writeRaw(Data([0x05, 0x04, 0x00]))
            try? await Task.sleep(for: .seconds(3))
            guard self.captureMode, self.captureSaw0x70 == false else { return }
            self.addLog("🧪 No 0x70 indication after '05 04 00' — trying the V85-style request '06 00 00'")
            self.writeRaw(Data([0x06, 0x00, 0x00]))
        }
    }

    /// Unframed notification/indication from the app on the data link (the 6-byte answer echo).
    private func handleCaptureRaw(_ data: Data) {
        let b = [UInt8](data)
        if b.count == 6, b == Self.captureAnswer {
            captureAnswerEchoOK = true
            addLog("🎯 The app replayed our 6-B answer as its first indication — answer-replay confirmed")
        }
    }

    /// Reassembled DQ packet from the app (data link) — capture MG's init payloads and keep the
    /// dance going by replying exactly like the captured GTS vehicle.
    private func captureDQPacket(_ p: [UInt8]) {
        guard p.count >= 5, p[0] == 0x44, p[1] == 0x51, p[2] == 0x00 else { return }
        let cmd = p[3]
        var len = Int(p[4])
        var bodyStart = 5
        if len > 127, p.count >= 6 {
            len = ((len & 0x7F) << 8) | Int(p[5])
            bodyStart = 6
        }
        let body = Array(p[bodyStart ..< min(bodyStart + len, p.count)])
        switch cmd {
        case 0x70:
            captureSaw0x70 = true
            if capture0x70Hex == nil { capture0x70Hex = Hex.encode(body) }
            addLog("🎯 CAPTURED MG 0x70 init payload (\(body.count) B): \(capture0x70Hex!)")
            // The GTS vehicle's captured 0x70 reply — keeps the app dancing.
            Task { [weak self] in
                try? await Task.sleep(for: .milliseconds(250))
                self?.writeRaw(Data([0xC0, 0x44, 0x51, 0x00, 0x70, 0x0A, 0x00, 0x01, 0x01, 0x02, 0x01, 0x01, 0x03, 0x02, 0x00, 0x00, 0x1A]))
            }
        case 0x01:
            addLog("App → 0x01 — replying as the vehicle with 0x02")
            Task { [weak self] in
                try? await Task.sleep(for: .milliseconds(250))
                self?.writeRaw(Data([0xC0, 0x44, 0x51, 0x00, 0x02, 0x00, 0x97]))
            }
        case 0x06:
            addLog("App → 0x06")
        case 0x10:
            addLog("App → 0x10 — replying as the vehicle with 0x11")
            Task { [weak self] in
                try? await Task.sleep(for: .milliseconds(250))
                self?.writeRaw(Data([0xC0, 0x44, 0x51, 0x00, 0x11, 0x06, 0xFF, 0x02, 0x00, 0xFF, 0x01, 0x00, 0xAD]))
            }
        case 0x23:
            capture0x23Hex = Hex.encode(body)
            addLog("🎯 CAPTURED MG 0x23 payload (\(body.count) B): \(capture0x23Hex!)")
        case 0x28:
            capture0x28Hex = Hex.encode(body)
            capturePhase = "done ✅ — MG auth + init constants captured"
            addLog("🎯🎯 CAPTURED MG 0x28 CAN-signal subscription (\(body.count) B) — the V85TT signal list")
            addLog("🎯 CAPTURE COMPLETE — key \(captureKeyHex) (\(captureFormulaNote)) · tail \(captureTailHex)")
            addLog("Next: compare with Cobo.keyReply / Cobo.structuredSubscribePayload (and optionally 0x70/0x23 payloads), rebuild, re-test on the bike.")
        case 0x27:
            addLog("App → 0x27 read request (ignored by the fake vehicle)")
        default:
            addLog("App → DQ cmd 0x\(String(format: "%02X", cmd)) payload \(Hex.encode(body))")
        }
    }

    private func enqueueIndication(_ bytes: [UInt8]) {
        indicationQueue.append(bytes)
        pumpIndications()
    }

    /// Indications are flow-controlled: when `updateValue` returns false, wait for
    /// `peripheralManagerIsReady(toUpdateSubscribers:)` and continue from there.
    private func pumpIndications() {
        guard scooterSubscribed, let pm = peripheralManager, let ch = coboIndicateChar, let c = scooterCentral else { return }
        while let next = indicationQueue.first {
            guard pm.updateValue(Data(next), for: ch, onSubscribedCentrals: [c]) else { return }
            indicationQueue.removeFirst()
            addLog("TX⇢ \(hex(Array(next.prefix(60))))\(next.count > 60 ? "…" : "")")
        }
    }

    private func handleServerEvent(_ e: CoboServerSession.Event) {
        switch e {
        case .answerSent:
            status = .handshaking
            serverStage = "init"
            addLog("🔑 Vehicle asked for the answer → indicated it + 0x70 init")
        case .missingAnswer:
            addLog("⚠️ Vehicle asked for the answer but we have none — restarting")
            endServerLink(reconnect: true)
        case .command(let cmd, let payload):
            addLog("Vehicle → DQ cmd 0x\(String(format: "%02X", cmd)) [\(hex(payload))]")
        case .canData(let b):
            canCount += 1
            if Date().timeIntervalSince(lastCANLog) > 5 {
                lastCANLog = Date()
                addLog("CAN frame #\(canCount) (\(b.count)B): \(hex(Array(b.prefix(40))))… (logged every 5 s)")
            }
        case .ready:
            status = .dataReady
            serverStage = session?.initSkipped == true ? "ready (no engine data)" : "ready"
            if session?.initSkipped != true { stallResetTried = false }
            addLog("✅ PMP2 init complete — vehicle data flowing")
            // The official app starts the 0x27 reads ~2 s after init, retrying every ~10 s.
            Task { [weak self] in
                try? await Task.sleep(for: .seconds(2))
                await self?.sendPendingReads()
            }
        case .unhandled(let b):
            addLog("(unhandled write) \(hex(b))")
        }
    }

    /// 0x27 parameter reads (GTS-specific IDs — attempts are capped in CoboServerSession).
    private func sendPendingReads() async {
        for _ in 0..<8 {
            guard let session, session.stage == .ready else { return }
            let frames = session.readRequestFrames()
            guard !frames.isEmpty else { return }
            addLog("TX⇢ 0x27 read (attempt) — \(hex(Array(frames[0].prefix(30))))…")
            for f in frames { enqueueIndication(f) }
            try? await Task.sleep(for: .seconds(10))
        }
    }

    /// Every 2 s without a write from the vehicle during init: indicate the unanswered step
    /// again (`CoboServerSession.retryStalledInit`), then open a fresh key link so the vehicle
    /// drops the stalled data link (seen on the GTS — iOS can't drop it from the server side),
    /// and finally keep the link without engine data (`proceedWithoutInit`).
    private func watchInit() async {
        var seen = serverWrites
        var quietSeconds = 0
        while !Task.isCancelled {
            try? await Task.sleep(for: .seconds(2))
            guard !Task.isCancelled, let session, session.stage != .ready else { return }
            if serverWrites != seen {
                seen = serverWrites
                quietSeconds = 0
                continue
            }
            quietSeconds += 2
            let again = session.retryStalledInit()
            guard again.isEmpty else {
                addLog("↻ No answer from the vehicle after 2 s — resending the init step (\(session.initRetries)/\(CoboServerSession.maxInitRetries))")
                for f in again { enqueueIndication(f) }
                continue
            }
            if session.stage == .waitingForRequest, quietSeconds < 8 { continue }
            if session.stage == .initializing, !stallResetTried, connectedDeviceID != nil {
                resetStalledDataLink()
                return
            }
            if session.proceedWithoutInit() {
                addLog("⚠️ Vehicle stalled during init but keeps the link — continuing without engine data")
                handleServerEvent(.ready)
            } else {
                addLog("⚠️ Vehicle stalled during init — cycle the ignition and reconnect")
            }
            return
        }
    }

    /// Seen on the GTS: a data link stalled after our 0x01 recovers when the phone opens a key
    /// link next to it — the vehicle sends no challenge, drops both links ~5 s later, and the
    /// next full cycle completes the init. iOS can't drop the vehicle's data link from the
    /// server side, so this is how the app starts over (once per init).
    private func resetStalledDataLink() {
        addLog("↻ Init stalled — opening a key link so the vehicle drops the stalled data link")
        stallResetTried = true
        stallResetting = true
        endServerLink(reconnect: false)
        restartKeyLink()
        stallResetWatchdog?.cancel()
        stallResetWatchdog = Task { [weak self] in
            try? await Task.sleep(for: .seconds(15))
            guard let self, !Task.isCancelled, self.stallResetting else { return }
            // The vehicle kept the key link open without a challenge: close it, the reconnect
            // logic starts a fresh cycle.
            self.addLog("⚠️ Vehicle still silent after 15 s — closing the key link and retrying")
            if let p = self.peripheral { self.central.cancelPeripheralConnection(p) }
        }
    }

    /// Write raw bytes on the MIA write char (SECOND char 9B00ACE7… preferred).
    /// The official app answers the challenge with a write command (no response); fall back to
    /// a write request when the ATT MTU is too small.
    private func writeRaw(_ data: Data) {
        guard let p = peripheral else { addLog("TX failed: no peripheral"); return }
        let char = writeChars.first(where: { $0.uuid.uuidString.uppercased() == Cobo.writeCharUUID.uppercased() }) ?? writeChars.first
        guard let char else { addLog("TX failed: no write characteristic"); return }
        let noResp = char.properties.contains(.writeWithoutResponse)
            && p.maximumWriteValueLength(for: .withoutResponse) >= data.count
        let type: CBCharacteristicWriteType = noResp ? .withoutResponse : (char.properties.contains(.write) ? .withResponse : .withoutResponse)
        if !noResp, data.count > 20 {
            addLog("ℹ️ write-without-response too small (\(p.maximumWriteValueLength(for: .withoutResponse))B) — using write with response")
        }
        p.writeValue(data, for: char, type: type)
        addLog("TX (\(data.count)B, \(type == .withResponse ? "withResponse" : "noResponse")) on \(char.uuid.uuidString.prefix(8))…: \(data.map { String(format: "%02x", $0) }.joined(separator: " "))")
    }

    /// Reassemble Cobo-framed packets (see CoboParser.createPacketForData / nextPacketInBuffer).
    private func deframe(_ data: Data) {
        guard !data.isEmpty else { return }
        let b0 = data[0]
        if !inMulti {
            if b0 == 0xC0, data.count - 1 <= 127 {          // single packet
                emitPacket(data.dropFirst())
            } else if b0 == 0xC1 {                            // first multi-packet chunk
                inMulti = true
                multiBuf = data
                multiPayload = Data()
                consumeMultiChunks()
            } else {
                addLog("RX raw \(data.count)B: \(data.map { String(format: "%02x", $0) }.joined(separator: " "))")
                if captureMode { handleCaptureRaw(data) } else { handleKeyLinkData(data) }
            }
        } else {
            multiBuf.append(data)
            consumeMultiChunks()
        }
    }

    private func consumeMultiChunks() {
        while inMulti, multiBuf.count >= 128 {
            let chunk = multiBuf.prefix(128)
            multiBuf = Data(multiBuf.dropFirst(128))
            let hdr = chunk[0]
            multiPayload.append(chunk.dropFirst())
            if hdr & 0xE0 == 0xE0 {                           // last chunk
                inMulti = false
                emitPacket(multiPayload)
                multiPayload = Data()
            }
        }
    }

    private func emitPacket(_ payload: Data) {
        packetCount += 1
        let hex = payload.map { String(format: "%02x", $0) }.joined(separator: " ")
        let ascii = String(bytes: payload.map { ($0 >= 0x20 && $0 <= 0x7E) ? $0 : UInt8(0x2E) }, encoding: .ascii) ?? ""
        addLog("📦 PKT #\(packetCount) (\(payload.count)B): \(hex.prefix(160))\(payload.count > 80 ? "…" : "")")
        if !ascii.isEmpty { addLog("    ascii: \(ascii.prefix(120))") }
        // Capture mode: reassembled DQ packets from the official app → harvest the init payloads.
        if captureMode, captureAnswerSent, payload.count >= 5,
           payload[0] == 0x44, payload[1] == 0x51, payload[2] == 0x00 {
            captureDQPacket([UInt8](payload))
        }
    }
}

// MARK: - CBCentralManagerDelegate

extension BLEManager: CBCentralManagerDelegate {
    nonisolated func centralManagerDidUpdateState(_ central: CBCentralManager) {
        let state = central.state
        Task { @MainActor in
            self.centralState = state
            switch state {
            case .poweredOn: if self.status == .bluetoothOff || self.status == .idle { self.status = .idle }
            case .poweredOff: self.status = .bluetoothOff
            case .unauthorized: self.status = .unauthorized
            default: break
            }
            self.addLog("Central state: \(state.rawValue)")
        }
    }

    nonisolated func centralManager(_ central: CBCentralManager,
                                    didDiscover peripheral: CBPeripheral,
                                    advertisementData: [String: Any],
                                    rssi RSSI: NSNumber) {
        let snapshot = ScanSnapshot(
            id: peripheral.identifier,
            name: peripheral.name ?? "",
            rssi: RSSI.intValue,
            manufacturerData: advertisementData[CBAdvertisementDataManufacturerDataKey] as? Data,
            serviceUUIDStrings: (advertisementData[CBAdvertisementDataServiceUUIDsKey] as? [CBUUID])?.map { $0.uuidString } ?? [],
            overflowServiceUUIDStrings: (advertisementData[CBAdvertisementDataOverflowServiceUUIDsKey] as? [CBUUID])?.map { $0.uuidString } ?? [],
            localName: advertisementData[CBAdvertisementDataLocalNameKey] as? String,
            txPower: (advertisementData[CBAdvertisementDataTxPowerLevelKey] as? NSNumber)?.intValue,
            isConnectable: advertisementData["kCBAdvDataIsConnectable"] as? Bool
        )
        Task { @MainActor in self.handleScanResult(snapshot) }
    }

    nonisolated func centralManager(_ central: CBCentralManager, didConnect peripheral: CBPeripheral) {
        let id = peripheral.identifier
        let name = peripheral.name
        Task { @MainActor in self.handleConnected(id, name: name) }
    }

    nonisolated func centralManager(_ central: CBCentralManager, didFailToConnect peripheral: CBPeripheral, error: Error?) {
        let msg = error?.localizedDescription ?? "unknown"
        Task { @MainActor in
            self.connectTimeoutTask?.cancel()
            self.status = .failed
            self.addLog("FAILED to connect: \(msg)")
        }
    }

    nonisolated func centralManager(_ central: CBCentralManager, didDisconnectPeripheral peripheral: CBPeripheral, error: Error?) {
        let id = peripheral.identifier
        let msg = error?.localizedDescription
        Task { @MainActor in self.handleDisconnected(id, error: msg) }
    }
}

// MARK: - CBPeripheralDelegate

extension BLEManager: CBPeripheralDelegate {
    nonisolated func peripheral(_ peripheral: CBPeripheral, didReadRSSI RSSI: NSNumber, error: Error?) {
        let id = peripheral.identifier
        let rssi = RSSI.intValue
        let msg = error?.localizedDescription
        Task { @MainActor in self.handleRSSI(id, rssi: rssi, error: msg) }
    }

    nonisolated func peripheral(_ peripheral: CBPeripheral, didDiscoverServices error: Error?) {
        let id = peripheral.identifier
        let msg = error?.localizedDescription
        Task { @MainActor in self.handleServicesDiscovered(id, error: msg) }
    }

    nonisolated func peripheral(_ peripheral: CBPeripheral, didDiscoverCharacteristicsFor service: CBService, error: Error?) {
        let id = peripheral.identifier
        let serviceUUID = service.uuid.uuidString
        let msg = error?.localizedDescription
        Task { @MainActor in self.handleCharacteristicsDiscovered(id, serviceUUID: serviceUUID, error: msg) }
    }

    nonisolated func peripheral(_ peripheral: CBPeripheral, didUpdateNotificationStateFor characteristic: CBCharacteristic, error: Error?) {
        let id = peripheral.identifier
        let charUUID = characteristic.uuid.uuidString
        let notifying = characteristic.isNotifying
        let msg = error?.localizedDescription
        Task { @MainActor in self.handleNotificationState(id, charUUID: charUUID, isNotifying: notifying, error: msg) }
    }

    nonisolated func peripheral(_ peripheral: CBPeripheral, didUpdateValueFor characteristic: CBCharacteristic, error: Error?) {
        let charUUID = characteristic.uuid.uuidString
        let data = characteristic.value ?? Data()
        Task { @MainActor in self.handleValueUpdate(charUUID, data) }
    }

    nonisolated func peripheral(_ peripheral: CBPeripheral, didWriteValueFor characteristic: CBCharacteristic, error: Error?) {
        let charUUID = characteristic.uuid.uuidString
        let msg = error?.localizedDescription
        Task { @MainActor in self.addLog("Write \(charUUID.prefix(8))… \(msg == nil ? "OK" : "err: \(msg!)")") }
    }

    nonisolated func peripheral(_ peripheral: CBPeripheral, didWriteValueFor descriptor: CBDescriptor, error: Error?) {
        let uuid = descriptor.uuid.uuidString
        let msg = error?.localizedDescription
        Task { @MainActor in self.addLog("Write descriptor \(uuid.prefix(8))… \(msg == nil ? "OK" : "err: \(msg!)")") }
    }
}

// MARK: - CBPeripheralManagerDelegate (Cobo data link, iPhone = GATT server)
//
// CBPeripheralManager runs on the main queue (queue: nil), so the delegate callbacks are
// already on the MainActor. Swift 6 strict concurrency won't let non-Sendable CoreBluetooth
// objects cross into `MainActor.assumeIsolated`, so ATT responses are sent right in the
// nonisolated delegate body, only Sendable data crosses over, and the vehicle's CBCentral
// reference is passed through an unsafe slot (same pattern as the CoreBluetooth globals above).

nonisolated(unsafe) private var coboCentralSlot: CBCentral?

extension BLEManager: CBPeripheralManagerDelegate {
    nonisolated func peripheralManagerDidUpdateState(_ peripheral: CBPeripheralManager) {
        let s = peripheral.state
        MainActor.assumeIsolated {
            if s == .poweredOn {
                addCoboServiceIfNeeded()
            } else {
                coboServiceAdded = false
            }
            addLog("Peripheral-manager state: \(s.rawValue)")
        }
    }

    nonisolated func peripheralManager(_ peripheral: CBPeripheralManager, didAdd service: CBService, error: Error?) {
        let msg = error?.localizedDescription
        MainActor.assumeIsolated {
            if let msg {
                coboServiceAdded = false
                addLog("⚠️ Couldn't register the Cobo service on the iPhone: \(msg)")
            } else {
                addLog("Cobo service registered (server mode ready)")
            }
        }
    }

    nonisolated func peripheralManagerDidStartAdvertising(_ peripheral: CBPeripheralManager, error: Error?) {
        let msg = error?.localizedDescription
        MainActor.assumeIsolated {
            addLog(msg.map { "⚠️ Advertising error: \($0)" } ?? "Advertising the Cobo service")
        }
    }

    nonisolated func peripheralManager(_ peripheral: CBPeripheralManager, central: CBCentral,
                                       didSubscribeTo characteristic: CBCharacteristic) {
        let maxLen = central.maximumUpdateValueLength
        let isCobo = characteristic.uuid == CBUUID(string: Cobo.notifyCharUUID)
        if isCobo { coboCentralSlot = central }
        MainActor.assumeIsolated {
            guard isCobo else { return }
            if captureMode {
                handleCaptureSubscribe()
                return
            }
            stallResetting = false
            serverWatchdog?.cancel()
            serverWatchdog = nil
            awaitingVehicle = false
            if let pm = peripheralManager, pm.isAdvertising { pm.stopAdvertising() }
            scooterCentral = coboCentralSlot
            scooterSubscribed = true
            vehicleConnected = true
            if session == nil { session = CoboServerSession(answer: coboAnswer) }
            if status != .dataReady { status = .handshaking }
            serverStage = "waiting for request"
            addLog("🛵 Vehicle connected to the iPhone (data link) — max packet \(maxLen) bytes")
            if maxLen < 128 {
                addLog("⚠️ Max packet < 128 bytes — the 0x28 frame (128 B) won't fit")
            }
            pumpIndications()
            serverWatchdog = Task { [weak self] in await self?.watchInit() }
        }
    }

    nonisolated func peripheralManager(_ peripheral: CBPeripheralManager, central: CBCentral,
                                       didUnsubscribeFrom characteristic: CBCharacteristic) {
        let isCobo = characteristic.uuid == CBUUID(string: Cobo.notifyCharUUID)
        MainActor.assumeIsolated {
            guard isCobo else { return }
            if captureMode {
                handleCaptureUnsubscribe()
                return
            }
            addLog("Vehicle dropped the data link — starting again from the key link")
            endServerLink(reconnect: true)
        }
    }

    nonisolated func peripheralManager(_ peripheral: CBPeripheralManager, didReceiveWrite requests: [CBATTRequest]) {
        let writeID = CBUUID(string: Cobo.writeCharUUID)
        // Sendable view of the writes (the raw bytes); the CBCentral rides the unsafe slot.
        let writes: [[UInt8]] = requests.filter { $0.characteristic.uuid == writeID }.map { [UInt8]($0.value ?? Data()) }
        if let first = requests.first(where: { $0.characteristic.uuid == writeID }) {
            coboCentralSlot = first.central
        }
        MainActor.assumeIsolated {
            if captureMode {
                for bytes in writes { handleCaptureWrite(bytes) }
            } else {
                for bytes in writes {
                    serverWrites += 1
                    if session == nil { session = CoboServerSession(answer: coboAnswer) }
                    if scooterCentral == nil { scooterCentral = coboCentralSlot }
                    guard let session else { continue }
                    let out = session.handleWrite(bytes)
                    let isCAN = out.events.contains { if case .canData = $0 { return true } else { return false } }
                    if !isCAN {
                        addLog("RX⇠ \(Hex.encode(bytes))")
                    }
                    for e in out.events { handleServerEvent(e) }
                    for i in out.indications { enqueueIndication(i) }
                }
            }
        }
        // Every write request must be answered once, or the vehicle's ATT transaction times out.
        for r in requests { peripheral.respond(to: r, withResult: .success) }
    }

    nonisolated func peripheralManager(_ peripheral: CBPeripheralManager, didReceiveRead request: CBATTRequest) {
        request.value = Data()
        peripheral.respond(to: request, withResult: .success)
    }

    nonisolated func peripheralManagerIsReady(toUpdateSubscribers peripheral: CBPeripheralManager) {
        MainActor.assumeIsolated { pumpIndications() }
    }
}
