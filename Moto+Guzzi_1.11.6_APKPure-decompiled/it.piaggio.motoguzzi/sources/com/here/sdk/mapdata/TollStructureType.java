package com.here.sdk.mapdata;

/* JADX INFO: loaded from: classes4.dex */
public enum TollStructureType {
    FIXED_FEE(0),
    OBTAIN_TICKET(1),
    PAY_PER_TICKET(2),
    ELECTRONIC(3);

    public final int value;

    TollStructureType(int i) {
        this.value = i;
    }
}
