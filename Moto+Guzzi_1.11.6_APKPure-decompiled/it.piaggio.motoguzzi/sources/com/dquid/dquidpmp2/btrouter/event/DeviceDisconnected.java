package com.dquid.dquidpmp2.btrouter.event;

/* JADX INFO: loaded from: classes.dex */
public class DeviceDisconnected extends BTRouterEvent {
    private static final int DRIVER_DATA_POSITION = 5;
    private static final int PHONE_DATA_POSITION = 7;
    private static final int PROFILE_DATA_POSITION = 6;
    private static final int ROLE_DATA_POSITION = 4;
    private static final int TABLEROW_DATA_POSITION = 3;
    private int mDriver;
    private int mPhone;
    private int mProfile;
    private int mRole;
    private int mTableRow;

    DeviceDisconnected() {
    }

    DeviceDisconnected(byte[] bArr) {
        super(bArr);
        parseData(bArr);
    }

    public int getTableRow() {
        return this.mTableRow;
    }

    public int getRole() {
        return this.mRole;
    }

    public int getDriver() {
        return this.mDriver;
    }

    public int getProfile() {
        return this.mProfile;
    }

    public int getPhone() {
        return this.mPhone;
    }

    private void parseData(byte[] bArr) {
        if (bArr.length != 8) {
            return;
        }
        this.mTableRow = bArr[3] & 255;
        this.mRole = bArr[4] & 255;
        this.mDriver = bArr[5] & 255;
        this.mProfile = bArr[6] & 255;
        this.mPhone = bArr[7] & 255;
    }
}
