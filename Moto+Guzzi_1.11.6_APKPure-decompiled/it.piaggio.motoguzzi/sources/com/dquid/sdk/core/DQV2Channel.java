package com.dquid.sdk.core;

import com.dquid.sdk.utils.DQLog;

/* JADX INFO: loaded from: classes.dex */
class DQV2Channel {
    private static final String TAG = "DQV2Channel";
    int channelId;
    int channelType;
    int endianness;

    boolean parseRawOptions(byte[] bArr) {
        return false;
    }

    DQV2Channel() {
        this.channelId = -1;
        this.channelType = 255;
        this.endianness = 0;
    }

    DQV2Channel(int i) {
        this();
        this.channelId = i;
    }

    DQV2Channel(int i, int i2) {
        this();
        this.channelId = i;
        this.endianness = i2;
    }

    DQV2Channel(int i, int i2, byte[] bArr) {
        this(i, i2);
        parseRawOptions(bArr);
    }

    static DQV2Channel createChannel(int i, int i2, int i3, byte[] bArr) {
        try {
            if (i2 == 0) {
                if (bArr != null && bArr.length > 0) {
                    return new CanChannel(i, i3, bArr);
                }
                return new CanChannel(i, i3);
            }
            if (i2 == 1) {
                return new AnalogicChannel(i);
            }
            if (i2 != 255) {
                return null;
            }
            if (bArr != null && bArr.length > 0) {
                return new GenericChannel(i, i3, bArr);
            }
            return new GenericChannel(i, i3);
        } catch (Exception e) {
            DQLog.e(2, TAG, e.getMessage(), new Object[0]);
            return null;
        }
    }
}
