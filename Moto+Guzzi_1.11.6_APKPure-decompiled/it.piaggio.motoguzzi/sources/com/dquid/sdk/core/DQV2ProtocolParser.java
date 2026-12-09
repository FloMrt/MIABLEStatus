package com.dquid.sdk.core;

import android.os.Handler;
import android.os.HandlerThread;
import com.dquid.sdk.utils.ByteUtils;
import com.dquid.sdk.utils.DQLog;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
class DQV2ProtocolParser {
    private static final String TAG = "DQV2ProtocolParser";
    private DQV2ProtocolParserListener mListener;
    private Handler mListenerHandler;
    private HandlerThread mListenerHandlerThread;
    private final Object mLock = new Object();
    private Handler mParserHandler;
    private HandlerThread mParserHandlerThread;
    private GNOCCA mRxBuffer;
    private ExecutorService mThreadPoolExecutor;

    DQV2ProtocolParser(DQV2ProtocolParserListener dQV2ProtocolParserListener) {
        this.mListener = dQV2ProtocolParserListener;
        HandlerThread handlerThread = new HandlerThread("com.dquid.sdk.core.DQV2ProtocolParser.mListenerHandlerThread");
        this.mListenerHandlerThread = handlerThread;
        handlerThread.start();
        this.mListenerHandler = new Handler(this.mListenerHandlerThread.getLooper());
        HandlerThread handlerThread2 = new HandlerThread("com.dquid.sdk.core.DQV2ProtocolParser.mParserHandlerThread");
        this.mParserHandlerThread = handlerThread2;
        handlerThread2.start();
        this.mParserHandler = new Handler(this.mParserHandlerThread.getLooper());
        this.mThreadPoolExecutor = Executors.newFixedThreadPool(20);
        this.mRxBuffer = new GNOCCA();
    }

    void destroy() {
        this.mListenerHandlerThread.quit();
        this.mListenerHandler = null;
        this.mParserHandlerThread.quit();
        this.mParserHandler = null;
        this.mThreadPoolExecutor.shutdown();
    }

    static boolean isChecksumOkForPacket(byte[] bArr) {
        return getChecksumForPacket(ByteUtils.getFirstBytes(bArr, bArr.length - 1)) == (bArr[bArr.length - 1] & 255);
    }

    static int getChecksumForPacket(byte[] bArr) {
        int i = 0;
        for (byte b : bArr) {
            i += b & 255;
        }
        return i & 255;
    }

    static boolean packetRequiresAck(byte[] bArr) {
        return (bArr[2] & 128) == 128;
    }

    static boolean packetIsFragmented(byte[] bArr) {
        return (bArr[2] & SignedBytes.MAX_POWER_OF_TWO) == 64;
    }

    static boolean packetIsFastStructured(byte[] bArr) {
        return (bArr[0] & 255) == 128;
    }

    static int getSequenceNumberForPacket(byte[] bArr) {
        if (packetRequiresAck(bArr) || packetIsFragmented(bArr)) {
            return bArr[3] & 255;
        }
        return -1;
    }

    static int getSessionIdForPacket(byte[] bArr) {
        return bArr[2] & Ascii.SI;
    }

    static int getMessageIdForPacket(byte[] bArr) {
        byte b = bArr[2];
        int i = bArr[DQV2Defines.getMidIdx(b)] & 255;
        if (DQV2Defines.haveMidExt(i)) {
            i = (i << 8) + (bArr[DQV2Defines.getMidExtIdx(b, i)] & 255);
        }
        return 65535 & i;
    }

    static byte[] getPayloadForPacket(byte[] bArr) {
        if (bArr != null && bArr.length > 6) {
            byte b = bArr[2];
            int iHeaderLenght = DQV2Defines.headerLenght(b, bArr[DQV2Defines.getMidIdx(b)]);
            if (iHeaderLenght >= 5) {
                try {
                    return Arrays.copyOfRange(bArr, iHeaderLenght, bArr.length - 1);
                } catch (Exception e) {
                    DQLog.e(2, TAG, e.getMessage(), new Object[0]);
                }
            }
        }
        return null;
    }

    static byte[] createPacket(byte[] bArr, int i) {
        int length = bArr.length;
        if (bArr != null && length <= 2032) {
            if (length > 127) {
                int i2 = length | 32768;
                byte[] bArr2 = {68, 81, 0, (byte) (i & 255), (byte) (((65280 & i2) >> 8) & 255), (byte) (i2 & 255)};
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byteArrayOutputStream.write(bArr2);
                    byteArrayOutputStream.write(bArr);
                    byteArrayOutputStream.write(getChecksumForPacket(byteArrayOutputStream.toByteArray()));
                    return byteArrayOutputStream.toByteArray();
                } catch (IOException e) {
                    DQLog.e(2, TAG, e.getMessage(), new Object[0]);
                    return null;
                }
            }
            byte[] bArr3 = {68, 81, 0, (byte) (i & 255), (byte) (bArr.length & 255)};
            try {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                byteArrayOutputStream2.write(bArr3);
                byteArrayOutputStream2.write(bArr);
                byteArrayOutputStream2.write(getChecksumForPacket(byteArrayOutputStream2.toByteArray()));
                return byteArrayOutputStream2.toByteArray();
            } catch (IOException e2) {
                DQLog.e(2, TAG, e2.getMessage(), new Object[0]);
            }
        }
        return null;
    }

    void appendData(byte[] bArr) {
        synchronized (this.mLock) {
            this.mRxBuffer.put(bArr);
            while (true) {
                final byte[] bArrNextPacketInBuffer = nextPacketInBuffer(this.mRxBuffer);
                if (bArrNextPacketInBuffer != null) {
                    this.mThreadPoolExecutor.submit(new Runnable() { // from class: com.dquid.sdk.core.DQV2ProtocolParser.1
                        @Override // java.lang.Runnable
                        public void run() {
                            DQV2ProtocolParser.this.parsePacket(bArrNextPacketInBuffer);
                        }
                    });
                }
            }
        }
    }

    private byte[] nextPacketInBuffer(GNOCCA gnocca) {
        int fastStructuredDataLength;
        int i;
        int i2 = 0;
        while (i2 < gnocca.bytesCount() && (((gnocca.getByte(i2) & 255) != 68 || i2 + 1 != gnocca.bytesCount()) && (gnocca.getByte(i2) & 255) != 128 && ((gnocca.getByte(i2) & 255) != 68 || (i = i2 + 1) >= gnocca.bytesCount() || (gnocca.getByte(i) & 255) != 81))) {
            i2++;
        }
        if (i2 > 0) {
            gnocca.take(i2);
        }
        if (gnocca.bytesCount() <= 0) {
            return null;
        }
        if ((gnocca.getByte(0) & 255) == 68 && gnocca.bytesCount() > 1 && (gnocca.getByte(1) & 255) == 81) {
            if (gnocca.bytesCount() > 5) {
                int i3 = gnocca.getByte(2) & 255;
                int i4 = DQV2Defines.haveSeqN(i3) ? 6 : 5;
                if (i4 >= gnocca.bytesCount()) {
                    return null;
                }
                int i5 = gnocca.getByte(DQV2Defines.getMidIdx(i3)) & 255;
                if (DQV2Defines.haveMidExt(i5)) {
                    i4++;
                }
                if (DQV2Defines.haveLenExt(i3)) {
                    i4++;
                }
                if (i4 >= gnocca.bytesCount()) {
                    return null;
                }
                int i6 = gnocca.getByte(DQV2Defines.getLenIdx(i3, i5)) & 255;
                if (DQV2Defines.haveLenExt(i3)) {
                    i6 = (i6 << 8) + (gnocca.getByte(DQV2Defines.getLenExtIdx(i3, i5)) & 255);
                }
                int i7 = i4 + i6 + 1;
                if (i7 <= gnocca.bytesCount()) {
                    return gnocca.take(i7);
                }
                return null;
            }
        }
        if ((gnocca.getByte(0) & 255) != 128 || (fastStructuredDataLength = this.mListener.getFastStructuredDataLength()) > gnocca.bytesCount()) {
            return null;
        }
        try {
            return gnocca.take(fastStructuredDataLength);
        } catch (IllegalStateException unused) {
            gnocca.setEmpty();
            return null;
        }
    }

    void parsePacket(final byte[] bArr) {
        if (bArr != null) {
            final int sequenceNumberForPacket = -1;
            byte sessionIdForPacket = 0;
            if (packetIsFastStructured(bArr)) {
                final byte b = (byte) 0;
                postToListener(new Runnable() { // from class: com.dquid.sdk.core.DQV2ProtocolParser.2
                    @Override // java.lang.Runnable
                    public void run() {
                        DQV2ProtocolParser.this.mListener.onPacketReceived(bArr, sequenceNumberForPacket, b);
                    }
                });
            }
            boolean zPacketRequiresAck = packetRequiresAck(bArr);
            if (!isChecksumOkForPacket(bArr)) {
                final byte b2 = (byte) 0;
                postToListener(new Runnable() { // from class: com.dquid.sdk.core.DQV2ProtocolParser.3
                    @Override // java.lang.Runnable
                    public void run() {
                        DQV2ProtocolParser.this.mListener.onCorruptedPacketReceived(sequenceNumberForPacket, b2);
                    }
                });
                return;
            }
            if (zPacketRequiresAck) {
                sequenceNumberForPacket = getSequenceNumberForPacket(bArr);
                sessionIdForPacket = (byte) getSessionIdForPacket(bArr);
                final byte b3 = sessionIdForPacket;
                postToListener(new Runnable() { // from class: com.dquid.sdk.core.DQV2ProtocolParser.4
                    @Override // java.lang.Runnable
                    public void run() {
                        DQV2ProtocolParser.this.mListener.onAckRequestedForPacket(sequenceNumberForPacket, b3);
                    }
                });
            }
            final byte b4 = sessionIdForPacket;
            postToListener(new Runnable() { // from class: com.dquid.sdk.core.DQV2ProtocolParser.5
                @Override // java.lang.Runnable
                public void run() {
                    DQV2ProtocolParser.this.mListener.onPacketReceived(bArr, sequenceNumberForPacket, b4);
                }
            });
        }
    }

    private void postToListener(Runnable runnable) {
        Handler handler = this.mListenerHandler;
        if (handler == null || this.mListener == null) {
            return;
        }
        handler.post(runnable);
    }
}
