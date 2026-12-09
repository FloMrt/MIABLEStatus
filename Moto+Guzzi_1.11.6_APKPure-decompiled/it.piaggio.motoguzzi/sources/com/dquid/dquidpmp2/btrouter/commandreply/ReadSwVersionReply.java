package com.dquid.dquidpmp2.btrouter.commandreply;

import org.apache.olingo.odata2.api.edm.Edm;

/* JADX INFO: loaded from: classes.dex */
public class ReadSwVersionReply extends BTRouterCommandReply {
    private static final int APP_SW_VERSION_POSITION = 4;
    private static final int LOADER_SW_VERSION_POSITION = 5;
    private String mApplicationSwVersion;
    private String mLoaderSwVersion;

    ReadSwVersionReply() {
    }

    ReadSwVersionReply(byte[] bArr) {
        super(bArr);
        parseData(bArr);
    }

    public String getApplicationSwVersion() {
        return this.mApplicationSwVersion;
    }

    public String getLoaderSwVersion() {
        return this.mLoaderSwVersion;
    }

    private void parseData(byte[] bArr) {
        if (bArr.length != 8) {
            return;
        }
        this.mApplicationSwVersion = getStringVersionFromHex(bArr[4]);
        this.mLoaderSwVersion = getStringVersionFromHex(bArr[5]);
    }

    private String getStringVersionFromHex(byte b) {
        String str = String.format("%02X", Byte.valueOf(b));
        return str.substring(0, 1) + Edm.DELIMITER + str.substring(1, str.length());
    }
}
