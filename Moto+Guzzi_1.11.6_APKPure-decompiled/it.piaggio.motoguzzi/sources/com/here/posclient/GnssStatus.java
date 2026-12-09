package com.here.posclient;

/* JADX INFO: loaded from: classes4.dex */
public enum GnssStatus {
    Unknown(0),
    Disabled(1),
    Acquiring(2),
    Active(3);

    private final int mCode;

    GnssStatus(int i) {
        this.mCode = i;
    }

    public int toInt() {
        return this.mCode;
    }
}
