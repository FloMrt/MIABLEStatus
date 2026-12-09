package com.here.services.location.internal;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class Positioning {
    public static IPositioning open(Context context) {
        return PositioningClient.open(context);
    }

    private Positioning() {
    }
}
