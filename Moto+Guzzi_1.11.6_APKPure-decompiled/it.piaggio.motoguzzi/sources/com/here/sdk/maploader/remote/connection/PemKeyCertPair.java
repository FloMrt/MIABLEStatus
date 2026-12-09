package com.here.sdk.maploader.remote.connection;

/* JADX INFO: loaded from: classes4.dex */
public final class PemKeyCertPair {
    public String certChain;
    public String privateKey;

    public PemKeyCertPair(String str, String str2) {
        this.privateKey = str;
        this.certChain = str2;
    }
}
