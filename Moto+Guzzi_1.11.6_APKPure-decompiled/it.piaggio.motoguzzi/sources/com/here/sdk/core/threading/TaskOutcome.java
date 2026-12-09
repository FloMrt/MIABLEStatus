package com.here.sdk.core.threading;

/* JADX INFO: loaded from: classes4.dex */
public enum TaskOutcome {
    COMPLETED(0),
    CANCELLED(1);

    public final int value;

    TaskOutcome(int i) {
        this.value = i;
    }
}
