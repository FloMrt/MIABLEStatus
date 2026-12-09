package com.here.odnp.posclient.consent;

import android.util.Log;
import com.here.odnp.posclient.CloseableSession;
import com.here.odnp.posclient.PosClientManager;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ConsentSession extends CloseableSession implements IConsentSession {
    private static final String TAG = "odnp.posclient.consent.ConsentSession";

    public ConsentSession(PosClientManager posClientManager) {
        super(posClientManager);
    }

    @Override // com.here.odnp.posclient.CloseableSession
    protected void onOpen() {
        this.mPosClientManager.addConsentSession(this);
    }

    @Override // com.here.odnp.posclient.CloseableSession
    protected void onClose() {
        if (this.mPosClientManager.removeConsentSession(this)) {
            return;
        }
        Log.w(TAG, "ConsentSession.onClose: session not in set.");
    }
}
