package com.google.android.gms.internal.p000authapi;

import android.os.Build;
import com.here.posclient.PositionEstimate;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@20.2.0 */
/* JADX INFO: loaded from: classes3.dex */
public final class zbbc {
    public static final int zba;

    static {
        zba = Build.VERSION.SDK_INT >= 31 ? PositionEstimate.Value.GNSS_TIME : 0;
    }
}
