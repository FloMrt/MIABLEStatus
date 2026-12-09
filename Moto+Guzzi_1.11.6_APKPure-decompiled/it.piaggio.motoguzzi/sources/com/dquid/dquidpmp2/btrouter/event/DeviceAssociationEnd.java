package com.dquid.dquidpmp2.btrouter.event;

/* JADX INFO: loaded from: classes.dex */
public class DeviceAssociationEnd extends BTRouterEvent {
    private static final int RESULT_DATA_POSITION = 3;
    private static final int TABLEROW_DATA_POSITION = 4;
    private boolean mResult;
    private int mTableRow;

    DeviceAssociationEnd() {
    }

    DeviceAssociationEnd(byte[] bArr) {
        super(bArr);
        parseData(bArr);
    }

    public boolean isSuccess() {
        return this.mResult;
    }

    public int getTableRow() {
        return this.mTableRow;
    }

    private void parseData(byte[] bArr) {
        if (bArr.length != 8) {
            return;
        }
        this.mTableRow = bArr[4] & 255;
        this.mResult = (bArr[3] & 255) == 0;
    }
}
