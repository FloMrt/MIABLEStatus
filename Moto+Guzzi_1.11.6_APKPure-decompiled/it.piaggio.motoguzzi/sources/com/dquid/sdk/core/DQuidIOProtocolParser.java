package com.dquid.sdk.core;

import android.util.SparseArray;
import androidx.core.view.MotionEventCompat;
import com.dquid.sdk.utils.ByteUtils;
import com.dquid.sdk.utils.DQLog;
import com.google.common.base.Ascii;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import org.apache.commons.lang3.ArrayUtils;

/* JADX INFO: loaded from: classes.dex */
class DQuidIOProtocolParser {
    private static final byte ACK_SIZE = 5;
    private static final byte CHECKSUM_SIZE = 1;
    private static final byte F_ACK = 2;
    private static final byte F_CLEAR = 0;
    private static final byte F_CONTROL = 0;
    private static final byte F_DATA = 1;
    private static final byte F_ENCRYPTED = 4;
    private static final byte F_PAYLOAD = 7;
    private static final byte F_STRUCTURED = 0;
    static final byte HEADER_SIZE = 4;
    private static final byte MIN_PACKET_SIZE = 5;
    static final byte M_READ = 0;
    static final byte M_SUBSCRIBE = 1;
    static final byte M_UNSUBSCRIBE = 2;
    static final byte PAYLOAD_HEADER_SIZE = 3;
    private static final byte PAYLOAD_START = 4;
    private static final byte SOP1 = -2;
    private static final byte SOP2 = 80;
    static final byte SOP_SIZE = 2;
    private static final String TAG = "DQuidIOProtocolParser";
    private static final byte TOTLEN_SIZE = 2;
    private static final byte TOTLEN_START = 2;

    private static Vector<Byte> newPacket(byte b, short s) {
        Vector<Byte> vector = new Vector<>();
        vector.add(Byte.valueOf(SOP1));
        vector.add(Byte.valueOf((byte) (b | SOP2)));
        vector.add(Byte.valueOf((byte) (s >> 8)));
        vector.add(Byte.valueOf((byte) (s & 255)));
        return vector;
    }

    private static byte checksum(byte[] bArr) {
        byte b = 0;
        for (byte b2 : bArr) {
            b = (byte) (b + b2);
        }
        return b;
    }

    private static byte checksumOfCompletePacket(byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length - 1];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length - 1);
        return checksum(bArr2);
    }

    static void removeIllegalStartingBytes(GNOCCA gnocca) {
        if (gnocca == null) {
            return;
        }
        while (true) {
            boolean z = false;
            while (!gnocca.isEmpty()) {
                if (z) {
                    if ((gnocca.getByte(1) & 240) == 80) {
                        return;
                    } else {
                        gnocca.take(2);
                    }
                } else if (gnocca.getByte() == -2) {
                    z = true;
                } else {
                    gnocca.take();
                }
            }
            return;
        }
    }

    DQuidIOProtocolParser() {
    }

    Vector<Byte> getWriteMessageForMultipleIDs(Map<Short, Collection<? extends Byte>> map, Crypter crypter, boolean z) {
        if (map == null || map.size() > 65535) {
            return null;
        }
        Vector vector = new Vector();
        int size = 0;
        for (Collection<? extends Byte> collection : map.values()) {
            if (collection != null) {
                size += (collection.size() & 65535) + 3;
                if (collection.size() > 240) {
                    size += 2;
                }
            }
        }
        Vector<Byte> vectorNewPacket = newPacket((byte) ((z ? 2 : 0) | (crypter instanceof NullCrypter ? 0 : 4) | 1), (short) size);
        for (Short sh : map.keySet()) {
            short sShortValue = sh.shortValue();
            Collection<? extends Byte> collection2 = map.get(sh);
            if (collection2 == null) {
                DQLog.e(TAG, "Trying to write null data on id {}", sh);
            } else {
                vector.add(Byte.valueOf((byte) (sShortValue >> 8)));
                vector.add(Byte.valueOf((byte) (sShortValue & 255)));
                int size2 = collection2.size() & 65535;
                if (size2 > 240) {
                    vector.add((byte) 0);
                    vector.add(Byte.valueOf((byte) (size2 >> 8)));
                    vector.add(Byte.valueOf((byte) size2));
                } else {
                    vector.add(Byte.valueOf((byte) size2));
                }
                vector.addAll(collection2);
            }
        }
        byte[] bArrEncrypt = crypter.encrypt(ByteUtils.getPrimitiveArray(vector));
        if (bArrEncrypt == null) {
            return null;
        }
        vectorNewPacket.addAll(Arrays.asList(ArrayUtils.toObject(bArrEncrypt)));
        vectorNewPacket.add(Byte.valueOf(checksum(ByteUtils.getPrimitiveArray(vectorNewPacket))));
        return vectorNewPacket;
    }

    Vector<Byte> getWriteMessage(short s, Collection<? extends Byte> collection, Crypter crypter, boolean z) {
        return getWriteMessageForMultipleIDs(new HashMap<Short, Collection<? extends Byte>>(s, collection) { // from class: com.dquid.sdk.core.DQuidIOProtocolParser.1
            final /* synthetic */ Collection val$data;
            final /* synthetic */ short val$id;

            {
                this.val$id = s;
                this.val$data = collection;
                put(Short.valueOf(s), collection);
            }
        }, crypter, z);
    }

    Vector<Byte> getCommandMessage(short s, byte b, Crypter crypter, boolean z) {
        return getCommandMessageForMultipleIDs(new short[]{s}, b, crypter, z);
    }

    Vector<Byte> getCommandMessageForMultipleIDs(short[] sArr, byte b, Crypter crypter, boolean z) {
        if (sArr == null || sArr.length <= 0) {
            return null;
        }
        Vector vector = new Vector();
        Vector<Byte> vectorNewPacket = newPacket((byte) ((z ? 2 : 0) | (crypter instanceof NullCrypter ? 0 : 4)), (short) (sArr.length * 3));
        for (short s : sArr) {
            vector.add(Byte.valueOf(b));
            vector.add(Byte.valueOf((byte) (s >> 8)));
            vector.add(Byte.valueOf((byte) (s & 255)));
        }
        byte[] bArrEncrypt = crypter.encrypt(ByteUtils.getPrimitiveArray(vector));
        if (bArrEncrypt == null) {
            return null;
        }
        vectorNewPacket.addAll(Arrays.asList(ArrayUtils.toObject(bArrEncrypt)));
        vectorNewPacket.add(Byte.valueOf(checksum(ByteUtils.getPrimitiveArray(vectorNewPacket))));
        return vectorNewPacket;
    }

    private int getPayloadLen(byte[] bArr) {
        if (bArr == null || bArr.length < 4) {
            DQLog.e(TAG, "Trying to getPayloadLen() on null or invalid packet", new Object[0]);
            return 0;
        }
        return (bArr[3] & 255) | ((bArr[2] << 8) & 65535);
    }

    int getTotalPayloadLen(byte[] bArr, Crypter crypter) {
        if (bArr == null || bArr.length < 4) {
            DQLog.e(TAG, "Trying to getTotalPayloadLen() on null or invalid packet", new Object[0]);
            return 0;
        }
        int payloadLen = getPayloadLen(bArr);
        return (bArr[1] & 4) == 4 ? payloadLen + ((crypter.paddingSize() - (payloadLen % crypter.paddingSize())) % crypter.paddingSize()) : payloadLen;
    }

    int getTotalPayloadLenWithHeaderAndChecksum(byte[] bArr, Crypter crypter) {
        return getTotalPayloadLen(bArr, crypter) + 5;
    }

    boolean isPacketComplete(GNOCCA gnocca, Crypter crypter) {
        if (gnocca == null) {
            DQLog.e(TAG, "Called isPacketComplete() with a null packet", new Object[0]);
            return false;
        }
        if (gnocca.bytesCount() < 5) {
            DQLog.d(TAG, "Packet not complete since it is shorter than {} bytes", (byte) 5);
            return false;
        }
        if (gnocca.getByte() != -2) {
            DQLog.d(TAG, String.format("Not a DQuidIO packet, SOP = 0x%2x, it should be 0x%2x", Byte.valueOf(gnocca.getByte()), Byte.valueOf(SOP1)), new Object[0]);
            return false;
        }
        int i = gnocca.getByte(1) & 240;
        if (i != 80) {
            DQLog.d(TAG, String.format("Not a DQuidIO packet, SOP = 0x%2x%2x, it should be 0x%2x%2x", Byte.valueOf(gnocca.getByte()), Integer.valueOf(i), Byte.valueOf(SOP1), Byte.valueOf(SOP2)), new Object[0]);
            return false;
        }
        if (gnocca.bytesCount() < getTotalPayloadLenWithHeaderAndChecksum(gnocca.get(4), crypter)) {
            DQLog.d(TAG, String.format("Packet incomplete, len: " + gnocca.bytesCount() + ", it should be " + getTotalPayloadLenWithHeaderAndChecksum(gnocca.get(4), crypter), new Object[0]), new Object[0]);
            return false;
        }
        if (gnocca.bytesCount() > getTotalPayloadLenWithHeaderAndChecksum(gnocca.get(4), crypter)) {
            DQLog.d(TAG, String.format("Packet complete (we also received " + (gnocca.bytesCount() - getTotalPayloadLenWithHeaderAndChecksum(gnocca.get(4), crypter)) + " bytes of the next one)", new Object[0]), new Object[0]);
        }
        return true;
    }

    boolean isPacketValid(byte[] bArr) {
        if (bArr == null || bArr.length < 5) {
            DQLog.e(TAG, "Packet invalid, please consider calling isPacketComplete() before checking validity", new Object[0]);
            return false;
        }
        byte b = bArr[bArr.length - 1];
        if (checksumOfCompletePacket(bArr) == b) {
            return true;
        }
        DQLog.e(TAG, "Packet invalid, checksum mismatch! Calculated: {} Arrived: {}", Byte.valueOf(checksumOfCompletePacket(bArr)), Byte.valueOf(b));
        return false;
    }

    boolean packetRequiresAck(byte[] bArr) {
        return bArr != null && bArr.length >= 5 && (bArr[1] & 2) == 2;
    }

    byte[] getAckForPacket(byte[] bArr) {
        return new byte[]{SOP1, 82, 0, 0, SOP2};
    }

    boolean isAck(byte[] bArr) {
        return bArr != null && bArr.length == 5 && (bArr[1] & Ascii.SI) == 2;
    }

    SparseArray<List<byte[]>> parsePacket(byte[] bArr, Crypter crypter) {
        int i = 0;
        if (bArr == null || bArr.length < 5) {
            DQLog.e(TAG, "Trying to parse invalid packet, please call isPacketValid() and isPacketComplete() before parsing", new Object[0]);
            return null;
        }
        if (crypter == null) {
            DQLog.wtf(TAG, "Crypter cannot be null! Use NullCrypter() if you don't want encryption", new Object[0]);
            return null;
        }
        byte[] bArrDecrypt = crypter.decrypt(Arrays.copyOfRange(bArr, 4, bArr.length - 1));
        if (bArrDecrypt == null || bArrDecrypt.length == 0) {
            DQLog.e(TAG, "Error while decrypting payload!", new Object[0]);
            return null;
        }
        int payloadLen = getPayloadLen(bArr);
        SparseArray<List<byte[]>> sparseArray = new SparseArray<>();
        while (i < payloadLen) {
            try {
                int i2 = i + 2;
                int i3 = (bArrDecrypt[i + 1] & 255) | ((bArrDecrypt[i] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                List<byte[]> arrayList = sparseArray.get(i3);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    sparseArray.put(i3, arrayList);
                }
                int i4 = i + 3;
                int i5 = bArrDecrypt[i2] & 255;
                if (i5 == 0) {
                    i5 = ((bArrDecrypt[i4] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bArrDecrypt[i + 4] & 255);
                    i4 = i + 5;
                }
                i = i4 + i5;
                arrayList.add(Arrays.copyOfRange(bArrDecrypt, i4, i));
            } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException unused) {
            }
        }
        return sparseArray;
    }

    static Vector<Byte> staticGetCommandMessageForMultipleIDs(short[] sArr, byte b, Crypter crypter, boolean z) {
        if (sArr == null || sArr.length <= 0) {
            return null;
        }
        Vector vector = new Vector();
        Vector<Byte> vectorNewPacket = newPacket((byte) ((z ? 2 : 0) | (crypter instanceof NullCrypter ? 0 : 4)), (short) (sArr.length * 3));
        for (short s : sArr) {
            vector.add(Byte.valueOf(b));
            vector.add(Byte.valueOf((byte) (s >> 8)));
            vector.add(Byte.valueOf((byte) (s & 255)));
        }
        byte[] bArrEncrypt = crypter.encrypt(ByteUtils.getPrimitiveArray(vector));
        if (bArrEncrypt == null) {
            return null;
        }
        vectorNewPacket.addAll(Arrays.asList(ArrayUtils.toObject(bArrEncrypt)));
        vectorNewPacket.add(Byte.valueOf(checksum(ByteUtils.getPrimitiveArray(vectorNewPacket))));
        return vectorNewPacket;
    }

    static byte[] staticGetByteFromPacket(byte[] bArr, Crypter crypter) {
        if (bArr == null) {
            DQLog.e(TAG, "Called isPacketComplete() with a null packet", new Object[0]);
            return null;
        }
        if (bArr.length < 5) {
            DQLog.d(TAG, "Packet not complete since it is shorter than {} bytes", (byte) 5);
            return null;
        }
        byte b = bArr[0];
        if (b != -2) {
            DQLog.d(TAG, String.format("Not a DQuidIO packet, SOP = 0x%2x, it should be 0x%2x", Byte.valueOf(b), Byte.valueOf(SOP1)), new Object[0]);
            return null;
        }
        int i = bArr[1] & 240;
        if (i != 80) {
            DQLog.d(TAG, String.format("Not a DQuidIO packet, SOP = 0x%2x%2x, it should be 0x%2x%2x", Byte.valueOf(b), Integer.valueOf(i), Byte.valueOf(SOP1), Byte.valueOf(SOP2)), new Object[0]);
            return null;
        }
        if (bArr.length != 21) {
            DQLog.d(TAG, "wrong packet", new Object[0]);
            return null;
        }
        byte b2 = bArr[bArr.length - 1];
        if (checksumOfCompletePacket(bArr) != b2) {
            DQLog.e(TAG, "Packet invalid, checksum mismatch! Calculated: {} Arrived: {}", Byte.valueOf(checksumOfCompletePacket(bArr)), Byte.valueOf(b2));
            return null;
        }
        return crypter.decrypt(Arrays.copyOfRange(bArr, 4, bArr.length - 1));
    }
}
