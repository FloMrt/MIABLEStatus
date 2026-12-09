package com.here.posclient;

/* JADX INFO: loaded from: classes4.dex */
public enum ConsentState {
    Unknown(0),
    Denied(1),
    Granted(2);

    public final int stateCode;

    ConsentState(int i) {
        this.stateCode = i;
    }

    public static ConsentState fromInt(int i) {
        if (i == 1) {
            return Denied;
        }
        if (i == 2) {
            return Granted;
        }
        return Unknown;
    }
}
