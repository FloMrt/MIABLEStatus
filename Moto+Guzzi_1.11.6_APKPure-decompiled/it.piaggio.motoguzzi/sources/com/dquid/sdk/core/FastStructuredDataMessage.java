package com.dquid.sdk.core;

/* JADX INFO: loaded from: classes.dex */
class FastStructuredDataMessage extends DQV2Message {
    byte[] payload;

    FastStructuredDataMessage() {
    }

    FastStructuredDataMessage(byte[] bArr) {
        this.mid = (short) 50;
        this.payload = bArr;
    }
}
