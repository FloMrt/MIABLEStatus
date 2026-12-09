package com.here.odnp.wifi;

/* JADX INFO: loaded from: classes4.dex */
public class WifiFilter {
    public static IWifiFilter create() {
        return new WifiFilterTimestamp();
    }
}
