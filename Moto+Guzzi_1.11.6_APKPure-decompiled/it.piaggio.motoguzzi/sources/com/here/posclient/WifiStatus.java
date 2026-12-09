package com.here.posclient;

/* JADX INFO: loaded from: classes4.dex */
public enum WifiStatus {
    Unknown(0),
    Disabled(1),
    Disconnected(2),
    Connected(3);

    public final int value;

    WifiStatus(int i) {
        this.value = i;
    }

    static WifiStatus fromInt(int i) {
        for (WifiStatus wifiStatus : values()) {
            if (wifiStatus.value == i) {
                return wifiStatus;
            }
        }
        throw new RuntimeException("Unknown Wi-Fi status: " + i);
    }
}
