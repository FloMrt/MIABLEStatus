import SwiftUI

struct ContentView: View {
    @StateObject private var ble = BLEManager()

    var body: some View {
        NavigationStack {
            List {
                Section("Bluetooth") {
                    HStack {
                        Text("Radio")
                        Spacer()
                        Text(radioText)
                            .foregroundStyle(ble.centralState == .poweredOn ? .green : .red)
                    }
                    HStack {
                        Text("MIA link")
                        Spacer()
                        Text(ble.status.rawValue)
                            .foregroundStyle(ble.status == .dataReady ? .green : .primary)
                    }
                    HStack {
                        Text("Cobo key link")
                        Spacer()
                        Text(ble.keyPhase.rawValue)
                            .foregroundStyle(ble.keyPhase == .haveAnswer ? .green : .secondary)
                            .multilineTextAlignment(.trailing)
                    }
                    HStack {
                        Text("6-byte answer")
                        Spacer()
                        Text(ble.coboAnswerHex ?? "—")
                            .font(.system(.caption, design: .monospaced))
                            .foregroundStyle(ble.coboAnswerHex != nil ? .green : .secondary)
                    }
                    HStack {
                        Text("Data link (vehicle→phone)")
                        Spacer()
                        Text(ble.vehicleConnected ? ble.serverStage : "—")
                            .foregroundStyle(ble.vehicleConnected ? .green : .secondary)
                    }
                    HStack {
                        Text("CAN frames")
                        Spacer()
                        Text("\(ble.canCount)").foregroundStyle(.secondary)
                    }
                    Toggle("Auto-connect to first MIA", isOn: $ble.autoConnect)
                }

                Section("Ground truth: fake MIA") {
                    Toggle("Advertise as BT-ROUTER", isOn: Binding(
                        get: { ble.captureMode },
                        set: { ble.setCaptureMode($0) }))
                    row("Phase", ble.capturePhase)
                    row("Challenge sent", ble.captureChallengeHex)
                    VStack(alignment: .leading, spacing: 2) {
                        Text("App's auth reply (16 B APK / 23 B iOS)").font(.caption).foregroundStyle(.secondary)
                        Text(ble.captureReplyHex ?? "—")
                            .font(.system(.caption2, design: .monospaced))
                            .textSelection(.enabled)
                    }
                    row("Reply key", ble.captureKeyHex)
                    row("Formula", ble.captureFormulaNote)
                    VStack(alignment: .leading, spacing: 2) {
                        Text("MG 19-byte tail (sharedPassword)").font(.caption).foregroundStyle(.secondary)
                        Text(ble.captureTailHex)
                            .font(.system(.caption2, design: .monospaced))
                            .textSelection(.enabled)
                    }
                    row("Answer replayed by app", ble.captureAnswerEchoOK ? "yes ✅" : "—")
                    if let p70 = ble.capture0x70Hex {
                        VStack(alignment: .leading, spacing: 2) {
                            Text("MG 0x70 init payload").font(.caption).foregroundStyle(.secondary)
                            Text(p70).font(.system(.caption2, design: .monospaced)).textSelection(.enabled)
                        }
                    }
                    if let p23 = ble.capture0x23Hex {
                        VStack(alignment: .leading, spacing: 2) {
                            Text("MG 0x23 payload").font(.caption).foregroundStyle(.secondary)
                            Text(p23).font(.system(.caption2, design: .monospaced)).textSelection(.enabled)
                        }
                    }
                    if let p28 = ble.capture0x28Hex {
                        VStack(alignment: .leading, spacing: 2) {
                            Text("MG 0x28 V85 signal list (\(p28.count / 3) B hex)").font(.caption).foregroundStyle(.secondary)
                            Text(p28).font(.system(.caption2, design: .monospaced)).textSelection(.enabled)
                        }
                    }
                    Text("Procedure: install the official Moto Guzzi app (App Store, logged in, V85TT in garage) → toggle ON here → open the MG app's vehicle/dashboard screen — it should connect to this fake 'BT-ROUTER'. Switching apps is fine. Keep the real bike out of range.")
                        .font(.caption2).foregroundStyle(.secondary)
                }

                if ble.connectedDeviceName != nil {
                    Section("Connected device") {
                        row("Name", ble.connectedDeviceName ?? "—")
                        if let id = ble.connectedDeviceID { row("Identifier", id.uuidString) }
                        row("Notify", ble.notifyEnabled ? "enabled" : "off")
                        row("RX packets", "\(ble.rxCount)")
                        VStack(alignment: .leading, spacing: 4) {
                            Text("Last payload").font(.caption).foregroundStyle(.secondary)
                            Text(ble.lastPayloadHex)
                                .font(.system(.caption2, design: .monospaced))
                                .textSelection(.enabled)
                        }
                    }

                    Section("GATT table (\(ble.services.count) services)") {
                        ForEach(ble.services) { svc in
                            VStack(alignment: .leading, spacing: 2) {
                                Text(svc.uuid)
                                    .font(.system(.caption, design: .monospaced))
                                    .foregroundStyle(isMiaService(svc.uuid) ? .green : .primary)
                                ForEach(svc.chars) { ch in
                                    Text("  ↳ \(ch.uuid)  [\(ch.properties)]\(ch.isNotifying ? " 🔔" : "")")
                                        .font(.system(.caption2, design: .monospaced))
                                }
                            }
                        }
                    }
                }

                Section("BLE devices seen (\(ble.devices.count)) — tap to connect") {
                    ForEach(ble.devices) { dev in
                        Button { ble.connect(dev) } label: {
                            VStack(alignment: .leading, spacing: 2) {
                                HStack {
                                    Text(dev.name).font(.body)
                                    if dev.isCandidate {
                                        Text("MIA?").font(.caption2).foregroundStyle(.white)
                                            .padding(.horizontal, 5).padding(.vertical, 1)
                                            .background(.green).clipShape(.capsule)
                                    }
                                    if dev.isConnectable == false {
                                        Text("non-connectable").font(.caption2).foregroundStyle(.white)
                                            .padding(.horizontal, 5).padding(.vertical, 1)
                                            .background(.orange).clipShape(.capsule)
                                    }
                                    Spacer()
                                    Text("\(dev.rssi) dBm").font(.caption).foregroundStyle(.secondary)
                                }
                                if !dev.serviceUUIDs.isEmpty {
                                    Text("svc: \(dev.serviceUUIDs.joined(separator: ", "))")
                                        .font(.system(.caption2, design: .monospaced)).foregroundStyle(.secondary)
                                }
                                if !dev.manufacturerHex.isEmpty {
                                    Text("mfg: \(dev.manufacturerHex)\(dev.serial.map { "  serial: \($0)" } ?? "")")
                                        .font(.system(.caption2, design: .monospaced)).foregroundStyle(.secondary)
                                }
                            }
                        }
                    }
                }

                Section("Log") {
                    ForEach(ble.log, id: \.self) { line in
                        Text(line).font(.system(.caption2, design: .monospaced))
                    }
                }
            }
            .navigationTitle("MIA BLE Status")
            .toolbar {
                ToolbarItemGroup(placement: .navigationBarTrailing) {
                    Button(ble.status == .scanning ? "Stop" : "Scan") {
                        if ble.status == .scanning { ble.stopScanning() } else { ble.startScanning() }
                    }
                    Button("Disconnect") { ble.disconnect() }
                        .disabled(ble.connectedDeviceName == nil)
                }
            }
        }
    }

    private var radioText: String {
        switch ble.centralState {
        case .poweredOn: return "on"
        case .poweredOff: return "off"
        case .unauthorized: return "unauthorized — allow Bluetooth in Settings"
        case .unsupported: return "unsupported"
        default: return "unknown/resetting"
        }
    }

    private func isMiaService(_ uuid: String) -> Bool {
        let u = uuid.uppercased()
        return u == "24839AC4-8D7E-515C-AA42-267340CF2339"
            || u == "00001815-0000-1000-8000-00805F9B34FB"
            || u == "88FE7F19-B739-4029-909B-38A74465DD7B"
    }

    private func row(_ key: String, _ value: String) -> some View {
        HStack {
            Text(key)
            Spacer()
            Text(value).foregroundStyle(.secondary)
        }
    }
}
