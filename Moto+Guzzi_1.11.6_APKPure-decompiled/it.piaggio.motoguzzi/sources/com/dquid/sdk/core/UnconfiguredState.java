package com.dquid.sdk.core;

import android.os.Handler;
import android.os.HandlerThread;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
class UnconfiguredState extends DQV2ProtocolManagerState {
    private static final int TIMEOUT_WAIT_FOR_SUPPORTED_CH_REP = 4000;
    private Handler mHandler;
    private HandlerThread mHandlerThread;
    private Runnable mWaitForSupportedChRepTimeout;

    UnconfiguredState(DQV2ProtocolManager dQV2ProtocolManager) {
        super(dQV2ProtocolManager);
        this.mWaitForSupportedChRepTimeout = new Runnable() { // from class: com.dquid.sdk.core.UnconfiguredState.1
            @Override // java.lang.Runnable
            public void run() {
                UnconfiguredState.this.mProtocolManager.onTimeoutWaitingForSupportedChRep();
            }
        };
        this.mProtocolManager.sendMessage(new SupportedChReqMessage());
        waitForSupportedChRep();
    }

    @Override // com.dquid.sdk.core.DQV2ProtocolManagerState
    boolean onSupportedChRepReceived(SupportedChRepMessage supportedChRepMessage) {
        this.mHandler.removeCallbacks(this.mWaitForSupportedChRepTimeout);
        this.mHandlerThread.quit();
        this.mHandler = null;
        this.mHandlerThread = null;
        HashMap<Integer, DQV2Channel> map = new HashMap<>();
        for (DQV2Channel dQV2Channel : supportedChRepMessage.supportedChannels.values()) {
            if (this.mProtocolManager.getSupportedChannels().contains(Integer.valueOf(dQV2Channel.channelType))) {
                map.put(new Integer(dQV2Channel.channelId), dQV2Channel);
            }
        }
        if (map.size() != 0) {
            this.mProtocolManager.availableChannels = map;
            this.mProtocolManager.setState(new ReadyState(this.mProtocolManager));
            return true;
        }
        this.mProtocolManager.sendMessage(new CloseMessage());
        this.mProtocolManager.setState(new IdleState(this.mProtocolManager));
        return false;
    }

    private boolean waitForSupportedChRep() {
        HandlerThread handlerThread = new HandlerThread("com.dquid.sdk.core.UnconfiguredState.mHandlerThread");
        this.mHandlerThread = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(this.mHandlerThread.getLooper());
        this.mHandler = handler;
        return handler.postDelayed(this.mWaitForSupportedChRepTimeout, 4000L);
    }
}
