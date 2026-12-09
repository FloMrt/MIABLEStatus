package com.dquid.dquidpmp2.btrouter;

import android.os.Handler;
import android.os.HandlerThread;
import com.dquid.dquidpmp2.btrouter.commandreply.BTRouterCommandReply;
import com.dquid.dquidpmp2.btrouter.event.BTRouterEvent;
import com.dquid.dquidpmp2.interfaces.BTRouterParserListener;
import com.dquid.dquidpmp2.utils.DQPMP2Log;
import com.dquid.sdk.core.GNOCCA;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.io.ByteArrayOutputStream;
import java.util.Arrays;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public class BTRouterParser {
    private static final String TAG = "BTRouterParser";
    private BTRouterParserListener mListener;
    private Handler mListenerHandler;
    private HandlerThread mListenerHandlerThread;
    private final Object mLock = new Object();
    private ExecutorService mParserExecutor;
    private GNOCCA mRxBuffer;

    public BTRouterParser(BTRouterParserListener bTRouterParserListener) {
        this.mListener = bTRouterParserListener;
        HandlerThread handlerThread = new HandlerThread("com.dquid.dquidpmp2.btrouter.BTRouterParser.mListenerHandlerThread");
        this.mListenerHandlerThread = handlerThread;
        handlerThread.start();
        this.mListenerHandler = new Handler(this.mListenerHandlerThread.getLooper());
        this.mParserExecutor = Executors.newFixedThreadPool(20);
        this.mRxBuffer = new GNOCCA();
    }

    public static int getCommandIdForPacket(byte[] bArr) {
        int i;
        byte b;
        if ((bArr[0] & 128) > 0) {
            i = bArr[2] << 8;
            b = bArr[3];
        } else {
            i = bArr[1] << 8;
            b = bArr[2];
        }
        return (b | i) & 65535;
    }

    public static int getResultForPacket(byte[] bArr) {
        return bArr[3];
    }

    public static byte[] getClearDataFromMultipacket(byte[] bArr) {
        int i = (bArr[1] & 255) - 4;
        int i2 = i / 7;
        int i3 = i % 7;
        int i4 = i3 != 0 ? i2 + 2 : i2 + 1;
        if (bArr.length != i4 * 8) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(bArr, 4, 4);
        for (int i5 = 1; i5 < i4; i5++) {
            if (i5 == i4 - 1) {
                byteArrayOutputStream.write(bArr, (i5 * 8) + 1, 7 - ((7 - i3) % 7));
            } else {
                byteArrayOutputStream.write(bArr, (i5 * 8) + 1, 7);
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    public void destroy() {
        this.mListenerHandlerThread.quit();
        this.mParserExecutor.shutdown();
    }

    public void appendData(byte[] bArr) {
        synchronized (this.mLock) {
            this.mRxBuffer.put(bArr);
            while (true) {
                final byte[] bArrNextPacketInBuffer = nextPacketInBuffer(this.mRxBuffer);
                if (bArrNextPacketInBuffer != null) {
                    this.mParserExecutor.submit(new Runnable() { // from class: com.dquid.dquidpmp2.btrouter.BTRouterParser.1
                        @Override // java.lang.Runnable
                        public void run() {
                            BTRouterParser.this.parsePacket(bArrNextPacketInBuffer);
                        }
                    });
                }
            }
        }
    }

    private byte[] nextPacketInBuffer(GNOCCA gnocca) {
        int i = 0;
        while (i < gnocca.bytesCount() && (((gnocca.getByte(i) & 255) != 1 && (gnocca.getByte(i) & 255) != 2) || gnocca.bytesCount() < 9)) {
            i++;
        }
        if (i > 0) {
            gnocca.take(i);
        }
        if (gnocca.bytesCount() < 9) {
            return null;
        }
        int i2 = gnocca.getByte(0) & 255;
        byte b = gnocca.getByte(1);
        if (i2 != 1 && i2 != 2) {
            return null;
        }
        if ((b & 128) != 128) {
            return gnocca.take(9);
        }
        if ((b & 32) != 0) {
            return null;
        }
        int i3 = (((((b & Ascii.SI) << 8) | gnocca.getByte(2)) & 65535) - 4) & 65535;
        int i4 = (i3 / 7) & 255;
        if (i3 % 7 != 0) {
            i4++;
        }
        int i5 = (((i4 + 1) * 8) + 1) & 65535;
        if (i5 <= gnocca.bytesCount()) {
            return gnocca.take(i5);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void parsePacket(byte[] bArr) {
        int i = bArr[0] & 255;
        byte b = bArr[1];
        if (i == 1 && (b & SignedBytes.MAX_POWER_OF_TWO) == 64) {
            final BTRouterCommandReply bTRouterCommandReplyCreateReplyFromPacket = BTRouterCommandReply.createReplyFromPacket(Arrays.copyOfRange(bArr, 1, bArr.length));
            if (bTRouterCommandReplyCreateReplyFromPacket == null) {
                return;
            }
            postToListener(new Runnable() { // from class: com.dquid.dquidpmp2.btrouter.BTRouterParser.2
                @Override // java.lang.Runnable
                public void run() {
                    BTRouterParser.this.mListener.onCommandReplyReceived(bTRouterCommandReplyCreateReplyFromPacket);
                }
            });
            return;
        }
        if (i == 2 && (b & SignedBytes.MAX_POWER_OF_TWO) == 0) {
            final BTRouterEvent bTRouterEventCreateEventFromPacket = BTRouterEvent.createEventFromPacket(Arrays.copyOfRange(bArr, 1, bArr.length));
            if (bTRouterEventCreateEventFromPacket == null) {
                return;
            }
            postToListener(new Runnable() { // from class: com.dquid.dquidpmp2.btrouter.BTRouterParser.3
                @Override // java.lang.Runnable
                public void run() {
                    BTRouterParser.this.mListener.onEventReceived(bTRouterEventCreateEventFromPacket);
                }
            });
            return;
        }
        DQPMP2Log.wtf(TAG, "What kind of packet is it????", new Object[0]);
    }

    private boolean postToListener(Runnable runnable) {
        Handler handler = this.mListenerHandler;
        if (handler == null || this.mListener == null) {
            return false;
        }
        return handler.post(runnable);
    }
}
