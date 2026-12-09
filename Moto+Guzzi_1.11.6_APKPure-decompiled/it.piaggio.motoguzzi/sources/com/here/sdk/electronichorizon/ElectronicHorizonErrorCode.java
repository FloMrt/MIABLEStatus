package com.here.sdk.electronichorizon;

/* JADX INFO: loaded from: classes4.dex */
public enum ElectronicHorizonErrorCode {
    NONE(0),
    UNKNOWN(1),
    DATA_NOT_READY(2),
    SEGMENT_NOT_FOUND_IN_CACHE(3),
    SEGMENT_NOT_READY(4),
    PATH_NOT_FOUND(5),
    INVALID_SEGMENT_DATA(6);

    public final int value;

    ElectronicHorizonErrorCode(int i) {
        this.value = i;
    }
}
