package com.dquid.sdk.core;

import com.dquid.sdk.utils.DQLog;

/* JADX INFO: loaded from: classes.dex */
class CanChannel extends DQV2Channel {
    private static final String TAG = "CanChannel";
    CanConfiguration configuration;

    CanChannel() {
        this.channelType = 0;
        this.configuration = null;
    }

    CanChannel(int i, int i2) {
        super(i, i2);
        this.channelType = 0;
        this.configuration = null;
    }

    CanChannel(int i, int i2, byte[] bArr) {
        super(i, i2, bArr);
        this.channelType = 0;
        this.configuration = null;
    }

    @Override // com.dquid.sdk.core.DQV2Channel
    boolean parseRawOptions(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return false;
        }
        int i = 0;
        while (i < bArr.length) {
            int i2 = i + 1;
            if ((bArr[i] & 255) + 1 > bArr.length) {
                DQLog.e(2, TAG, "Invalid option len parameter", new Object[0]);
                return false;
            }
            int i3 = i + 2;
            byte b = bArr[i2];
            if (b == 0) {
                int i4 = i + 3;
                if (i + 2 < bArr.length) {
                    this.configuration = new CanConfiguration(this.channelId, bArr[i3]);
                    i = i4;
                } else {
                    DQLog.w(2, TAG, "Option {} for CH_CAN channel has an invalid value!", Integer.valueOf(b));
                }
            } else {
                DQLog.w(2, TAG, "Unsupported option {} for CH_CAN channel!", Integer.valueOf(b));
            }
            i = i3;
        }
        return true;
    }
}
