package com.dquid.sdk.core;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: loaded from: classes.dex */
class UnauthState extends DQV2ProtocolManagerState {
    private static final int TIMEOUT_WAIT_FOR_AUTH_CAPA_REP = 4000;
    private Handler mHandler;
    private HandlerThread mHandlerThread;
    private Runnable mWaitingForAuthCapaRepTimeout;

    UnauthState(DQV2ProtocolManager dQV2ProtocolManager) {
        super(dQV2ProtocolManager);
        this.mWaitingForAuthCapaRepTimeout = new Runnable() { // from class: com.dquid.sdk.core.UnauthState.1
            @Override // java.lang.Runnable
            public void run() {
                UnauthState.this.mProtocolManager.onTimeoutWaitingForAuthCapaRep();
            }
        };
        this.mProtocolManager.sendMessage(new AuthCapaReqMessage());
        waitForAuthCapaRep();
    }

    @Override // com.dquid.sdk.core.DQV2ProtocolManagerState
    boolean onAuthCapaRepReceived(AuthCapaRepMessage authCapaRepMessage) {
        this.mHandler.removeCallbacks(this.mWaitingForAuthCapaRepTimeout);
        this.mHandlerThread.quit();
        this.mHandler = null;
        this.mHandlerThread = null;
        this.mProtocolManager.sendMessage(new AuthOkMessage());
        this.mProtocolManager.setState(new UnconfiguredState(this.mProtocolManager));
        return true;
    }

    private boolean waitForAuthCapaRep() {
        HandlerThread handlerThread = new HandlerThread("com.dquid.sdk.core.UnauthState.mHandlerThread");
        this.mHandlerThread = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(this.mHandlerThread.getLooper());
        this.mHandler = handler;
        return handler.postDelayed(this.mWaitingForAuthCapaRepTimeout, 4000L);
    }
}
