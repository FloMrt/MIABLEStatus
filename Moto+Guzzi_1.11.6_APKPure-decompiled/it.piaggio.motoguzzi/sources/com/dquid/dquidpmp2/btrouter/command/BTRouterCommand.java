package com.dquid.dquidpmp2.btrouter.command;

import com.dquid.dquidpmp2.utils.DQPMP2Log;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class BTRouterCommand {
    private static final String TAG = "BTRouterCommand";
    private int mCommandId;
    private byte[] mPacket;

    BTRouterCommand(int i) {
        int i2 = i & 65535;
        this.mCommandId = i2;
        this.mPacket = createPacket(i2, new ArrayList());
    }

    BTRouterCommand(int i, Collection<Integer> collection) {
        int i2 = i & 65535;
        this.mCommandId = i2;
        this.mPacket = createPacket(i2, collection);
    }

    BTRouterCommand(int i, byte[] bArr) {
        int i2 = i & 65535;
        this.mCommandId = i2;
        this.mPacket = createPacket(i2, bArr);
    }

    public int getCommandId() {
        return this.mCommandId;
    }

    public byte[] getPacket() {
        return this.mPacket;
    }

    private byte[] createPacket(int i, Collection<Integer> collection) {
        if (collection.size() > 5) {
            return null;
        }
        int i2 = 4;
        byte[] bArr = {0, 85, 85, 85, 85, 85, 85, 85, 85};
        bArr[1] = (byte) collection.size();
        bArr[2] = (byte) (i >> 8);
        bArr[3] = (byte) i;
        Iterator<Integer> it2 = collection.iterator();
        while (it2.hasNext()) {
            bArr[i2] = it2.next().byteValue();
            i2++;
        }
        if (i2 > 9) {
            return null;
        }
        return bArr;
    }

    private byte[] createPacket(int i, byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i2 = 4;
        byte[] bArr2 = {-128, -1, -1, -1};
        bArr2[1] = (byte) bArr.length;
        bArr2[2] = (byte) (i >> 8);
        bArr2[3] = (byte) i;
        byteArrayOutputStream.write(0);
        try {
            byteArrayOutputStream.write(bArr2);
            int i3 = 160;
            int i4 = 4;
            while (true) {
                int i5 = i2 - i4;
                if (i5 >= bArr.length) {
                    break;
                }
                int i6 = (8 - (i2 % 8)) % 8;
                if (i6 == 0) {
                    i3++;
                    byteArrayOutputStream.write(i3);
                    i2++;
                    i4++;
                } else {
                    int iMin = Math.min(i6, bArr.length - i5);
                    byteArrayOutputStream.write(bArr, i5, iMin);
                    i2 += iMin;
                }
            }
            for (int i7 = (8 - (i2 % 8)) % 8; i7 > 0; i7--) {
                byteArrayOutputStream.write(85);
            }
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            DQPMP2Log.error(TAG, e.getMessage(), new Object[0]);
            return null;
        }
    }
}
