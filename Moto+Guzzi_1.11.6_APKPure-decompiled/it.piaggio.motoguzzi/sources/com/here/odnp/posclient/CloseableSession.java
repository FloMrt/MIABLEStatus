package com.here.odnp.posclient;

import com.here.odnp.util.Log;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: loaded from: classes4.dex */
public abstract class CloseableSession implements ICloseableSession {
    private static final String TAG = "odnp.posclient.CloseableSession";
    private volatile boolean mOpened;
    protected final PosClientManager mPosClientManager;

    protected abstract void onClose();

    protected abstract void onOpen();

    public CloseableSession(PosClientManager posClientManager) {
        this.mPosClientManager = posClientManager;
    }

    @Override // com.here.odnp.posclient.ICloseableSession
    public boolean open() {
        Log.v(TAG, AbstractCircuitBreaker.PROPERTY_NAME, new Object[0]);
        if (this.mOpened) {
            return true;
        }
        onOpen();
        this.mOpened = true;
        return this.mOpened;
    }

    @Override // com.here.odnp.posclient.ICloseableSession
    public void close() {
        Log.v(TAG, "close", new Object[0]);
        if (this.mOpened) {
            this.mOpened = false;
            onClose();
        }
    }
}
