package com.dquid.sdk.core;

import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
class SupportedChRepMessage extends DQV2Message {
    HashMap<Integer, DQV2Channel> supportedChannels;

    SupportedChRepMessage() {
        this.mid = (short) 17;
        this.supportedChannels = new HashMap<>();
    }

    SupportedChRepMessage(byte[] bArr) {
        this();
        parsePayload(DQV2ProtocolParser.getPayloadForPacket(bArr));
    }

    private void parsePayload(byte[] bArr) {
        int i = 0;
        while (i + 3 <= bArr.length) {
            int i2 = bArr[i] & 255;
            int i3 = i + 2;
            int i4 = bArr[i + 1] & 255;
            int i5 = i + 3;
            int i6 = (bArr[i3] & 255) + i5;
            DQV2Channel dQV2ChannelCreateChannel = DQV2Channel.createChannel(i4, i2, 0, Arrays.copyOfRange(bArr, i5, i6));
            if (dQV2ChannelCreateChannel != null) {
                this.supportedChannels.put(new Integer(i4), dQV2ChannelCreateChannel);
            }
            i = i6;
        }
    }
}
