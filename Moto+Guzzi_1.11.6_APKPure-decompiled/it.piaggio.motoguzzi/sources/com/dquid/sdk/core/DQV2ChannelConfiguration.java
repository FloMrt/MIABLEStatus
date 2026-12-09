package com.dquid.sdk.core;

import com.dquid.sdk.utils.DQLog;

/* JADX INFO: loaded from: classes.dex */
class DQV2ChannelConfiguration {
    private static final String TAG = "DQV2ChannelConfiguration";
    int channelId;
    int channelType;

    boolean parseRawData(byte[] bArr) {
        return false;
    }

    DQV2ChannelConfiguration() {
    }

    DQV2ChannelConfiguration(int i, int i2) {
        this.channelId = i;
        this.channelType = i2;
    }

    DQV2ChannelConfiguration(int i, int i2, byte[] bArr) {
        this(i, i2);
        parseRawData(bArr);
    }

    byte[] getRawConfiguration() {
        return new byte[0];
    }

    static DQV2ChannelConfiguration createConfiguration(int i, int i2, byte[] bArr) {
        if (i2 != 0) {
            return null;
        }
        if (bArr != null) {
            try {
                if (bArr.length > 0) {
                    return new DQV2ChannelConfiguration(i, i2, bArr);
                }
            } catch (Exception e) {
                DQLog.e(2, TAG, e.getMessage(), new Object[0]);
                return null;
            }
        }
        return new DQV2ChannelConfiguration(i, i2);
    }
}
