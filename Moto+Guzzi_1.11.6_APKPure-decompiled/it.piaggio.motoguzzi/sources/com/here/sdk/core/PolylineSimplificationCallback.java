package com.here.sdk.core;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@FunctionalInterface
public interface PolylineSimplificationCallback {
    void onPolylineSimplified(PolylineSimplificationError polylineSimplificationError, List<GeoCoordinates> list);
}
