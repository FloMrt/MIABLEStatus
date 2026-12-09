package com.dquid.sdk.core;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: loaded from: classes.dex */
class DQV2PacketAssembler {
    private DQV2PacketAssemblerListener mListener;
    private Handler mListenerHandler;
    private HandlerThread mListenerHandlerThread;
    private int mMaximumSegmentSize;

    DQV2PacketAssembler(DQV2PacketAssemblerListener dQV2PacketAssemblerListener, int i) {
        this.mListener = dQV2PacketAssemblerListener;
        this.mMaximumSegmentSize = i;
        HandlerThread handlerThread = new HandlerThread("com.dquid.sdk.core.DQV2PacketAssembler.mListenerHandlerThread");
        this.mListenerHandlerThread = handlerThread;
        handlerThread.start();
        this.mListenerHandler = new Handler(this.mListenerHandlerThread.getLooper());
    }

    void destroy() {
        this.mListenerHandlerThread.quit();
        this.mListenerHandler = null;
    }

    void setMaximumSegmentSize(int i) {
        this.mMaximumSegmentSize = i;
    }

    boolean enqueueIncomingPacket(final byte[] bArr, int i, int i2) {
        this.mListenerHandler.post(new Runnable() { // from class: com.dquid.sdk.core.DQV2PacketAssembler.1
            @Override // java.lang.Runnable
            public void run() {
                DQV2PacketAssembler.this.mListener.onIncomingMessageAvailable(DQV2Message.createMessageFromPacket(bArr));
            }
        });
        return true;
    }

    boolean enqueueOutgoingMessage(final DQV2Message dQV2Message, boolean z) {
        this.mListenerHandler.post(new Runnable() { // from class: com.dquid.sdk.core.DQV2PacketAssembler.2
            @Override // java.lang.Runnable
            public void run() {
                DQV2PacketAssembler.this.mListener.onOutgoingPacketAvailable(DQV2ProtocolParser.createPacket(dQV2Message.getRawPayload(), dQV2Message.mid));
            }
        });
        return true;
    }
}
