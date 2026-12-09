package com.here.posclient.analytics;

/* JADX INFO: loaded from: classes4.dex */
public enum Tracker {
    Positioning(1),
    ActiveStorage(4);

    public final long mValue;

    Tracker(int i) {
        this.mValue = i;
    }
}
