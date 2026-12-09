package com.dquid.sdk.core;

/* JADX INFO: loaded from: classes.dex */
class GenericChannel extends DQV2Channel {
    GenericChannel() {
        this.channelType = 255;
    }

    GenericChannel(int i, int i2) {
        super(i, i2);
        this.channelType = 255;
    }

    GenericChannel(int i, int i2, byte[] bArr) {
        super(i, i2, bArr);
        this.channelType = 255;
    }
}
