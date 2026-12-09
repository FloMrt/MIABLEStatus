import Foundation

/// PMP2 "Cobo" protocol over BLE (the BT-ROUTER box), as spoken by the official Piaggio-group
/// apps. Ported from the MIT-licensed VesNavi project (github.com/nxnson-pro/vesnavi,
/// `NavCore/Sources/NavCore/Cobo.swift`), which reconstructed it byte-for-byte from iOS HCI
/// captures of the official Vespa GTS app. Attribution: Copyright (c) 2026 nxnson-pro, MIT.
///
/// Two BLE links, in order (see docs/pmp2-cobo-protocol.md in the vesnavi repo):
///  1. **Key link** — phone = central. The vehicle notifies a 7-byte challenge
///     (`05 04 00 c0 c1 c2 c3` on the GTS; the V85TT sends `06 00 00 c0 c1 c2 c3` — the
///     prefix bytes differ per model, the random challenge is always the LAST 4 bytes).
///     The phone writes the auth reply to the write char, and the vehicle notifies a 6-byte
///     **answer** that the phone must keep. The phone then closes the link and starts
///     advertising.
///  2. **Data link** — phone = GATT server with the same service. The vehicle connects,
///     subscribes to indications and writes a 3-byte answer request; the phone indicates
///     the saved answer, then runs the DQ init sequence. After init the vehicle streams
///     CAN data (`C0 80 …`). No `F0` ACKs on BLE — ATT responses/confirmations replace them.
///
/// Ground truth: the decompiled **Moto Guzzi 1.11.6 APK** (`it.piaggio.motoguzzi`). The V85TT
/// (model id `mg_v85`) is a PMP2 dashboard: Android talks to it over classic SPP (RFCOMM
/// channel 1), where the auth exchange is 16-byte frames — the reply we build below is that
/// APK format (`CoboBtClassicService.generateKey`/`ConnectedThread`, `CoboUtils.MASK`).
/// The iOS-only 23-byte GTS variant (key + 19-byte `sharedPassword` tail) is kept as
/// `gtsKeyReplyTail` for comparison with captured iOS traffic.
enum Cobo {
    static let serviceUUID = "24839AC4-8D7E-515C-AA42-267340CF2339"
    /// Key link: the vehicle notifies on it. Data link: the phone indicates on it.
    static let notifyCharUUID = "1734594A-B8E7-5B1A-B6B1-DD5243059A57"
    /// Key link: the phone writes the reply to it. Data link: the vehicle writes commands to it.
    static let writeCharUUID = "9B00ACE7-FB0B-59B0-CBE9-AAEE0A26E1A3"

    /// Key mask — **FEDE** (`46 45 44 45`), ground truth from the decompiled Moto Guzzi 1.11.6
    /// APK: `com/dquid/cobolibrary/CoboUtils.java` → `MASK = {70, 69, 68, 69}` = `46 45 44 45`
    /// (the earlier "FEDI = `46 45 44 49` for MG classic-SPP" note was a misreading: the fourth
    /// constant is 69/`0x45`, not 0x49). Vespa GTS BLE captures (vesnavi, HCI-verified) agree
    /// on FEDE, so one mask fits both transports.
    enum KeyMask {
        static let fede: [UInt8] = [0x46, 0x45, 0x44, 0x45]
        static func name(_ mask: [UInt8] = fede) -> String { "FEDE" }
    }

    /// The vehicle writes this on the data link to ask for the saved answer
    /// (`05 04 00` on the GTS; the V85TT prefix is unknown — see `isAnswerRequest`).
    static let answerRequest: [UInt8] = [0x05, 0x04, 0x00]

    /// Constant 19 bytes the **iOS Vespa GTS app** appends to the 4-byte key (`sharedPassword`
    /// ivar of the iOS `AuthenticationManager`, per vesnavi captures). NOT present in the
    /// Android APK — kept only to compare against captured iOS traffic. The reply we send is
    /// the APK format (see `keyReply`).
    static let gtsKeyReplyTail: [UInt8] = [0x03, 0x6D, 0x3B, 0x33, 0x14, 0x92, 0x85, 0xBC, 0x4A, 0xA4,
                                            0x4C, 0xC3, 0xAA, 0x75, 0x20, 0x6C, 0xC3, 0xAA, 0x75]

    /// Key-link reply to the 7-byte challenge, **exact port of the Moto Guzzi APK**
    /// (`CoboBtClassicService.java`): a 16-byte frame
    /// `FF 00 00 00 00 00 [K0 K1 K2 K3] 00 00 00 00 00 ck` where the key is derived from the
    /// 4 challenge bytes `c` with the FEDE mask, and the checksum is the APK's signed-byte
    /// arithmetic: `ck = (int8(c0) + 255 + int8(c1) + int8(c2) + int8(k3)) & 0xFF`
    /// (`int8` = Java `byte` sign extension; the +255 bias applies to `c0` only).
    /// ⚠️ The APK only proves the classic-SPP layout; whether the V85TT expects this 16-B frame
    /// or the iOS 23-B layout (key + sharedPassword tail) on **BLE** is the open README question
    /// ("Open questions", item 2) — settle it with the on-bike test or the fake-MIA capture.
    static func keyReply(challenge c: [UInt8], mask: [UInt8] = KeyMask.fede) -> [UInt8] {
        let k0 = c[1] ^ mask[0]
        let k1 = (c[0] ^ c[1]) & mask[1]
        let k2 = ~((c[3] ^ c[2]) & mask[2])
        let k3 = c[2] ^ mask[3]
        let checksum = UInt8((Int(Int8(bitPattern: c[0])) + 255
                            + Int(Int8(bitPattern: c[1]))
                            + Int(Int8(bitPattern: c[2]))
                            + Int(Int8(bitPattern: k3))) & 0xFF)
        return [0xFF, 0x00, 0x00, 0x00, 0x00, 0x00, k0, k1, k2, k3,
                0x00, 0x00, 0x00, 0x00, 0x00, checksum]
    }

    /// 3-byte answer request on the data link. GTS: `05 04 00`; the V85TT challenge prefix is
    /// `06 00 00`, so accept any small-prefix `xx yy 00` — the raw bytes are logged either way.
    static func isAnswerRequest(_ b: [UInt8]) -> Bool {
        b.count == 3 && b[0] <= 0x0F && b[2] == 0x00
    }

    static let maxFrameData = 127

    /// DQ command packet (`44 51 00 cmd len payload checksum`, checksum = sum of `44`…payload
    /// mod 256; payload > 127 bytes uses a 2-byte length `len | 0x8000`), split into Cobo
    /// frames: one `C0` frame, or `C1`, `D0`…, `En` when the packet is longer than 127 bytes.
    static func frames(_ cmd: UInt8, _ payload: [UInt8] = []) -> [[UInt8]] {
        var packet: [UInt8] = [0x44, 0x51, 0x00, cmd]
        if payload.count <= 127 {
            packet.append(UInt8(payload.count))
        } else {
            let len = payload.count | 0x8000
            packet.append(UInt8(len >> 8))
            packet.append(UInt8(len & 0xFF))
        }
        packet.append(contentsOf: payload)
        let sum = packet.reduce(0) { (acc: Int, b: UInt8) in acc + Int(b) }
        packet.append(UInt8(sum & 0xFF))

        guard packet.count > maxFrameData else { return [[0xC0] + packet] }
        var out: [[UInt8]] = []
        var index = 0
        var start = 0
        while start < packet.count {
            let end = min(start + maxFrameData, packet.count)
            let header: UInt8
            if index == 0 {
                header = 0xC1
            } else if end == packet.count {
                header = 0xE0 | UInt8((index - 1) & 0x0F)
            } else {
                header = 0xD0 | UInt8((index - 1) & 0x0F)
            }
            var frame: [UInt8] = [header]
            frame.append(contentsOf: packet[start..<end])
            out.append(frame)
            start = end
            index += 1
        }
        return out
    }

    /// 0x70 payload of the init sequence.
    static let initPayload: [UInt8] = [0x00, 0x01, 0x01, 0x03, 0x02, 0x00, 0x00, 0x01, 0x01, 0x01, 0x04, 0x02, 0x00, 0xFF]
    /// 0x23 payload as sent by the official app.
    static let subscribePayload: [UInt8] = [0x01, 0x00]
    /// 0x28 payload (CAN signal subscription) for the **V85TT**, regenerated from the APK's own
    /// DBC (`resources/res/raw/motoguzzi_v85.dbc`, model id `mg_v85`): rate 250 ms
    /// (`subscribeToAllProperties(250)`), then all 37 signals of the 12 `BO_` frames as
    /// `[type=00][channelId=00][messageId u32 BE | littleEndian<<29][startBit][len]`. The
    /// startBit for big-endian (Motorola) signals uses the APK's normalization
    /// (`Dbc.calculateStartBit`). Format verified against
    /// `FastStructuredReqMessage.parseDataToRequest` — 299 bytes, reply packet length 46.
    static let structuredSubscribePayload: [UInt8] = Hex.decode([
        "0000FA00000000028010080000000002303C04000000000230280A000000",
        "00023037010000000002262E020000000002203301000000000220340100",
        "00000002201018000000000220080B000000000220040400000000010404",
        "040000000001040802000000000180140200000000018004040000000002",
        "001008000000000200080800000000020028080000000002601810000000",
        "000260081000000000026104040000000001001008000000000100201000",
        "00000001002E010000000001002A020000000001002F0100000000010030",
        "010000000001000404000000000601000800000000060138100000000007",
        "000008000000000700080800000000070010080000000007001808000000",
        "0007002008000000000700280800000000070030080000000007003808",
    ].joined()) ?? []

    /// Parameter the official Moto Guzzi app reads once per session with 0x27 (the vehicle
    /// answers with 0x30): `READ_SW_VERSION` (`0xFF06`), sent by
    /// `PMP2DashboardConnector.onConnection` → `pmp2.readSwVersion()`.
    static let readIDs: [[UInt8]] = [[0xFF, 0x06]]
    /// 0x27 read-request payload, e.g. `01 04 09 00 00 FE 0B 55 55 55 55 55`.
    static func readRequestPayload(_ id: [UInt8]) -> [UInt8] {
        [0x01, 0x04, 0x09, 0x00, 0x00] + id + [0x55, 0x55, 0x55, 0x55, 0x55]
    }
}

enum Hex {
    static func encode(_ b: [UInt8], separator: String = " ") -> String {
        b.map { String(format: "%02X", $0) }.joined(separator: separator)
    }

    static func decode(_ s: String) -> [UInt8]? {
        let chars = s.filter { !$0.isWhitespace }
        guard chars.count % 2 == 0 else { return nil }
        var out: [UInt8] = []
        out.reserveCapacity(chars.count / 2)
        var it = chars.makeIterator()
        while let h = it.next(), let l = it.next() {
            guard let hi = h.hexDigitValue, let lo = l.hexDigitValue else { return nil }
            out.append(UInt8(hi << 4 | lo))
        }
        return out
    }
}

/// Key link (phone = central): answer the 7-byte challenge with `Cobo.keyReply`, then keep
/// the vehicle's 6-byte answer.
final class CoboKeyFetch {
    enum Event {
        /// Write `reply` to the write char (without response); the vehicle then notifies the
        /// 6-byte answer.
        case challenge([UInt8], reply: [UInt8])
        case answer([UInt8])
        case ignored([UInt8])
    }

    private(set) var answer: [UInt8]?
    private var challenge: [UInt8]?
    private let mask: [UInt8]

    init(mask: [UInt8] = Cobo.KeyMask.fede) {
        self.mask = mask
    }

    /// A new 7-byte challenge always restarts the exchange. Detection is model-agnostic:
    /// the only pre-auth traffic on the key link is the challenge (`05 04 00 …` on the GTS,
    /// `06 00 00 …` on the V85TT — random bytes are always the last 4).
    func handle(_ b: [UInt8]) -> Event {
        if b.count == 7 {
            challenge = b
            answer = nil
            return .challenge(b, reply: Cobo.keyReply(challenge: Array(b[3...]), mask: mask))
        }
        if challenge != nil, answer == nil, b.count == 6 {
            answer = b
            return .answer(b)
        }
        return .ignored(b)
    }
}

/// Data link (phone = GATT server): answers the vehicle's writes the way the official app does.
/// No `F0` ACKs on BLE — ATT write responses and indication confirmations replace them.
final class CoboServerSession {
    enum Stage: Equatable { case waitingForRequest, initializing, ready }

    enum Event {
        case answerSent
        /// The vehicle asked for the answer but the key link didn't provide one.
        case missingAnswer
        case command(UInt8, [UInt8])
        case canData([UInt8])
        case ready
        case unhandled([UInt8])
    }

    struct Output {
        var indications: [[UInt8]] = []
        var events: [Event] = []
    }

    private(set) var stage: Stage = .waitingForRequest
    /// 0x27 reads not answered yet (front = the one in flight).
    private(set) var pendingReads: [[UInt8]] = Cobo.readIDs
    /// Attempts for the 0x27 read in flight (give up after 3 — the GTS-specific IDs may not
    /// exist on other models).
    private var readAttempts = 0
    /// Times `retryStalledInit()` re-sent the current init step.
    private(set) var initRetries = 0
    static let maxInitRetries = 2
    /// Ready without the vehicle finishing the init (`proceedWithoutInit`): no engine data.
    private(set) var initSkipped = false
    private let answer: [UInt8]?
    /// What the phone indicated for the vehicle's last init request — re-sent if it goes quiet.
    private var lastInitStep: [[UInt8]] = []

    init(answer: [UInt8]?) {
        self.answer = answer
    }

    func handleWrite(_ b: [UInt8]) -> Output {
        var out = Output()
        if Cobo.isAnswerRequest(b) {
            guard let answer else {
                out.events.append(.missingAnswer)
                return out
            }
            out.indications.append(answer)
            out.indications += Cobo.frames(0x70, Cobo.initPayload)
            out.events.append(.answerSent)
            stage = .initializing
            startInitStep(out.indications)
        } else if b.count >= 6, b[0] == 0xC0, b[1] == 0x44, b[2] == 0x51 {
            let cmd = b[4]
            out.events.append(.command(cmd, Array(b.dropFirst(6).prefix(Int(b[5])))))
            switch cmd {
            case 0x70 where stage == .initializing:
                out.indications += Cobo.frames(0x01)
                startInitStep(out.indications)
            case 0x02 where stage == .initializing || initSkipped:
                out.indications += Cobo.frames(0x06)
                out.indications += Cobo.frames(0x10)
                if stage == .initializing { startInitStep(out.indications) }
            case 0x30:
                // Answer to our 0x27 read: drop it and ask for the next parameter straight away.
                if let first = pendingReads.first, b.count >= 8, Self.contains(Array(b[6...]), first) {
                    pendingReads.removeFirst()
                    readAttempts = 0
                    out.indications += readRequestFrames()
                }
            case 0x11 where stage == .initializing || initSkipped:
                // Only once: a re-sent init step can make the vehicle repeat its answer.
                out.indications += Cobo.frames(0x23, Cobo.subscribePayload)
                out.indications += Cobo.frames(0x28, Cobo.structuredSubscribePayload)
                if initSkipped {
                    // Late finish after `proceedWithoutInit`: engine data and the 0x27 reads after all.
                    initSkipped = false
                    pendingReads = Cobo.readIDs
                    readAttempts = 0
                } else {
                    stage = .ready
                    out.events.append(.ready)
                }
            default:
                break
            }
        } else if b.count >= 2, b[0] == 0xC0, b[1] == 0x80 {
            out.events.append(.canData(b))
        } else {
            out.events.append(.unhandled(b))
        }
        return out
    }

    /// The init step the vehicle hasn't answered, to indicate again (at most `maxInitRetries`
    /// times per step), or nothing. Seen on the GTS: it answered 0x70 but never sent 0x02
    /// after our 0x01, and held the silent link for ~40 s.
    func retryStalledInit() -> [[UInt8]] {
        guard stage == .initializing, initRetries < Self.maxInitRetries, !lastInitStep.isEmpty else { return [] }
        initRetries += 1
        return lastInitStep
    }

    /// The vehicle stopped answering the init but kept the link open. Go on without the
    /// 0x23/0x28 subscription (no engine data); a late 0x02 / 0x11 still completes the init.
    @discardableResult
    func proceedWithoutInit() -> Bool {
        guard stage == .initializing else { return false }
        stage = .ready
        initSkipped = true
        pendingReads = []
        return true
    }

    private func startInitStep(_ indications: [[UInt8]]) {
        lastInitStep = indications
        initRetries = 0
    }

    /// 0x27 frames for the next unanswered read, or nothing once all were answered
    /// (or the attempts ran out).
    func readRequestFrames() -> [[UInt8]] {
        guard stage == .ready, pendingReads.first != nil, readAttempts < 3 else { return [] }
        readAttempts += 1
        return Cobo.frames(0x27, Cobo.readRequestPayload(pendingReads[0]))
    }

    private static func contains(_ haystack: [UInt8], _ needle: [UInt8]) -> Bool {
        guard haystack.count >= needle.count else { return false }
        return (0...(haystack.count - needle.count)).contains { Array(haystack[$0..<($0 + needle.count)]) == needle }
    }
}
