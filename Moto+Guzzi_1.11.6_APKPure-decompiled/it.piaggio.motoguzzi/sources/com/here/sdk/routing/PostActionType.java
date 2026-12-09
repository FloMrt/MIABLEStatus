package com.here.sdk.routing;

/* JADX INFO: loaded from: classes4.dex */
public enum PostActionType {
    CHARGING_SETUP(0),
    CHARGING(1),
    DEBOARD(2),
    WAIT(3);

    public final int value;

    PostActionType(int i) {
        this.value = i;
    }
}
