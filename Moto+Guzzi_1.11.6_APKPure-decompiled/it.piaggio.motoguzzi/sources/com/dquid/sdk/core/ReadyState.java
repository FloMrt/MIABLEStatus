package com.dquid.sdk.core;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: loaded from: classes.dex */
class ReadyState extends DQV2ProtocolManagerState {
    private Handler mHandler;
    private HandlerThread mHandlerThread;

    ReadyState(DQV2ProtocolManager dQV2ProtocolManager) {
        super(dQV2ProtocolManager);
        HandlerThread handlerThread = new HandlerThread("com.dquid.sdk.core.ReadyState.mHandlerThread");
        this.mHandlerThread = handlerThread;
        handlerThread.start();
        this.mHandler = new Handler(this.mHandlerThread.getLooper());
        postToHandler(new Runnable() { // from class: com.dquid.sdk.core.ReadyState.1
            @Override // java.lang.Runnable
            public void run() {
                ReadyState.this.mProtocolManager.onProtocolConnected();
            }
        });
    }

    @Override // com.dquid.sdk.core.DQV2ProtocolManagerState
    boolean onDisconnectionOccurred() {
        boolean zQuit = this.mHandlerThread.quit();
        this.mHandler = null;
        return zQuit;
    }

    @Override // com.dquid.sdk.core.DQV2ProtocolManagerState
    boolean onValueUpdated(final ValueUpdatedMessage valueUpdatedMessage) {
        return postToHandler(new Runnable() { // from class: com.dquid.sdk.core.ReadyState.2
            @Override // java.lang.Runnable
            public void run() {
                ReadyState.this.mProtocolManager.onValueUpdated(valueUpdatedMessage);
            }
        });
    }

    @Override // com.dquid.sdk.core.DQV2ProtocolManagerState
    boolean onTimeBufferedValueUpdated(final TimeBufferedDataRequestMessage timeBufferedDataRequestMessage) {
        return postToHandler(new Runnable() { // from class: com.dquid.sdk.core.ReadyState.3
            @Override // java.lang.Runnable
            public void run() {
                ReadyState.this.mProtocolManager.onTimeBufferedValueUpdated(timeBufferedDataRequestMessage);
            }
        });
    }

    @Override // com.dquid.sdk.core.DQV2ProtocolManagerState
    boolean onFastStructuredUpdate(final FastStructuredDataMessage fastStructuredDataMessage) {
        return postToHandler(new Runnable() { // from class: com.dquid.sdk.core.ReadyState.4
            @Override // java.lang.Runnable
            public void run() {
                ReadyState.this.mProtocolManager.onFastStructuredUpdate(fastStructuredDataMessage);
            }
        });
    }

    @Override // com.dquid.sdk.core.DQV2ProtocolManagerState
    boolean sendDataMessage(final DQV2Message dQV2Message) {
        return postToHandler(new Runnable() { // from class: com.dquid.sdk.core.ReadyState.5
            @Override // java.lang.Runnable
            public void run() {
                ReadyState.this.mProtocolManager.sendMessage(dQV2Message);
            }
        });
    }

    private boolean postToHandler(Runnable runnable) {
        Handler handler = this.mHandler;
        if (handler != null) {
            return handler.post(runnable);
        }
        return false;
    }
}
