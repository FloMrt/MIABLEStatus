package com.here.sdk.mapview;

/* JADX INFO: loaded from: classes4.dex */
public enum MapError {
    OPERATION_IN_PROGRESS(1),
    INVALID_SCENE(4),
    INVALID_STATE(6),
    INVALID_RENDER_TARGET(8);

    public final int value;

    MapError(int i) {
        this.value = i;
    }
}
