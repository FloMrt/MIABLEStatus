package com.here.sdk.mapview;

import com.here.NativeBase;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class PickMapItemsResult extends NativeBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public native List<MapMarkerCluster.Grouping> getClusteredMarkers();

    public native List<MapMarker> getMarkers();

    public native List<MapMarker3D> getMarkers3d();

    public native List<MapPolygon> getPolygons();

    public native List<MapPolyline> getPolylines();

    protected PickMapItemsResult(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.PickMapItemsResult.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                PickMapItemsResult.disposeNativeHandle(j2);
            }
        });
    }
}
