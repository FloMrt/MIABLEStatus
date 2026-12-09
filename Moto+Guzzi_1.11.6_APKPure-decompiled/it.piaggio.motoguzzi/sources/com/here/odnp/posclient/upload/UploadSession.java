package com.here.odnp.posclient.upload;

import android.util.Log;
import com.here.odnp.posclient.CloseableSession;
import com.here.odnp.posclient.PosClientManager;

/* JADX INFO: loaded from: classes4.dex */
public abstract class UploadSession extends CloseableSession implements IUploadSession {
    private static final String TAG = "odnp.posclient.upload.UploadSession";

    public UploadSession(PosClientManager posClientManager) {
        super(posClientManager);
    }

    @Override // com.here.odnp.posclient.CloseableSession
    protected void onOpen() {
        this.mPosClientManager.addUploadSession(this);
    }

    @Override // com.here.odnp.posclient.CloseableSession
    protected void onClose() {
        if (this.mPosClientManager.removeUploadSession(this)) {
            return;
        }
        Log.w(TAG, "UploadSession.onClose: session not in set.");
    }
}
