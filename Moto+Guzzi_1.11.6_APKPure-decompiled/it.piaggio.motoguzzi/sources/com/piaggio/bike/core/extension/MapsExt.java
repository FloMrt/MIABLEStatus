package com.piaggio.bike.core.extension;

import android.content.Context;
import android.graphics.Bitmap;
import kotlin.Metadata;

/* JADX INFO: compiled from: CXCMapsExt.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"com/piaggio/bike/core/extension/MapsExt__CXCMapsExtKt"}, k = 4, mv = {2, 3, 0}, xi = 48)
public final class MapsExt {
    public static final Bitmap createCXCDebugMarkerIcon(Context context, String str, Double d, double d2, boolean z) {
        return MapsExt__CXCMapsExtKt.createCXCDebugMarkerIcon(context, str, d, d2, z);
    }

    public static final Bitmap createCXCFlagMarkerIcon(Context context) {
        return MapsExt__CXCMapsExtKt.createCXCFlagMarkerIcon(context);
    }

    public static final Bitmap createCXCTextMarkerIcon(Context context, String str, boolean z) {
        return MapsExt__CXCMapsExtKt.createCXCTextMarkerIcon(context, str, z);
    }
}
