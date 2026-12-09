package com.dquid.sdk.core;

import android.util.SparseArray;
import android.util.SparseIntArray;
import com.google.common.primitives.SignedBytes;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
class ValueUpdatedMessage extends DQV2Message {
    SparseIntArray channelForId;
    SparseArray<byte[]> dataForId;
    byte[] payload;

    ValueUpdatedMessage() {
        this.mid = (short) 48;
    }

    ValueUpdatedMessage(byte[] bArr) {
        super(bArr);
        byte[] payloadForPacket = DQV2ProtocolParser.getPayloadForPacket(bArr);
        this.payload = payloadForPacket;
        parsePayload(payloadForPacket);
    }

    private void parsePayload(byte[] bArr) {
        int i;
        int i2;
        int i3;
        if (bArr.length <= 4) {
            return;
        }
        SparseArray<byte[]> sparseArray = new SparseArray<>();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int i4 = 0;
        while (i4 + 4 < bArr.length) {
            int i5 = bArr[i4] & 255;
            int i6 = i4 + 2;
            byte b = bArr[i4 + 1];
            int i7 = b & 255;
            boolean z = (b & 128) != 0;
            boolean z2 = (b & SignedBytes.MAX_POWER_OF_TWO) != 0;
            if (z) {
                i = ((i7 << 8) | bArr[i6]) & 1023;
                i6 = i4 + 3;
            } else {
                i = b & Utf8.REPLACEMENT_BYTE;
            }
            if (z2) {
                int i8 = i6 + 1;
                int i9 = bArr[i6] << 8;
                i2 = i6 + 2;
                i3 = (bArr[i8] | i9) & 65535;
            } else {
                int i10 = i6 + 1;
                int i11 = bArr[i6] & 255;
                i2 = i10;
                i3 = i11;
            }
            i4 = i3 + i2;
            sparseArray.put(i, Arrays.copyOfRange(bArr, i2, i4));
            sparseIntArray.put(i, i5);
        }
        if (sparseArray.size() <= 0 || sparseIntArray.size() <= 0) {
            return;
        }
        this.dataForId = sparseArray;
        this.channelForId = sparseIntArray;
    }
}
