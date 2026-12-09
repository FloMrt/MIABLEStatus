package com.here.sdk.maploader.remote.connection;

/* JADX INFO: loaded from: classes4.dex */
public enum ClientCertificateRequestType {
    DONT_REQUEST_CLIENT_CERTIFICATE(0),
    REQUEST_BUT_DONT_VERIFY(1),
    REQUEST_AND_REQUIRE_AND_VERIFY(2);

    public final int value;

    ClientCertificateRequestType(int i) {
        this.value = i;
    }
}
