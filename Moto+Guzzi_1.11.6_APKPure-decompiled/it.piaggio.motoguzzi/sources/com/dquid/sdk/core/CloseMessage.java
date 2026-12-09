package com.dquid.sdk.core;

/* JADX INFO: loaded from: classes.dex */
class CloseMessage extends DQV2Message {
    CloseMessage() {
        this.mid = (short) 113;
    }

    CloseMessage(byte[] bArr) {
        super(bArr);
    }
}
