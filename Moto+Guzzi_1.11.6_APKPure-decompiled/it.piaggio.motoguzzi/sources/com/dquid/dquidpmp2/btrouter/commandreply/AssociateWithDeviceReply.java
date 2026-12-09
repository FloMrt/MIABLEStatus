package com.dquid.dquidpmp2.btrouter.commandreply;

import com.dquid.dquidpmp2.btrouter.BTRouterParser;

/* JADX INFO: loaded from: classes.dex */
public class AssociateWithDeviceReply extends BTRouterCommandReply {
    private boolean mNeedRemote;

    AssociateWithDeviceReply() {
    }

    AssociateWithDeviceReply(byte[] bArr) {
        super(bArr);
        if ((BTRouterParser.getResultForPacket(bArr) & 255) == 2) {
            this.mResult = false;
            this.mNeedRemote = true;
        }
    }

    public boolean needRemote() {
        return this.mNeedRemote;
    }
}
