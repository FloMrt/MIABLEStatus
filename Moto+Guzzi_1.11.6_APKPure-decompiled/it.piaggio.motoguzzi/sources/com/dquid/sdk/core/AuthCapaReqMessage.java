package com.dquid.sdk.core;

/* JADX INFO: loaded from: classes.dex */
class AuthCapaReqMessage extends DQV2Message {
    private static final String TAG = "AuthCapaReqMessage";

    AuthCapaReqMessage() {
        this.mid = (short) 1;
    }

    AuthCapaReqMessage(byte[] bArr) {
        super(bArr);
    }
}
