package com.here.sdk.venue.routing;

import com.here.NativeBase;
import com.here.sdk.core.Color;
import com.here.sdk.mapview.MapMarker;

/* JADX INFO: loaded from: classes4.dex */
public final class IndoorRouteStyle extends NativeBase {
    private native void cacheThisInstance();

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    private static native long make();

    public native MapMarker getDestinationMarker();

    public native MapMarker getDriveMarker();

    public native MapMarker getIndoorMarkerFor(IndoorFeatures indoorFeatures, int i);

    public native Color getIndoorPolylineColor();

    public native double getIndoorPolylineWidth();

    public native Color getOutdoorPolylineColor();

    public native double getOutdoorPolylineWidth();

    public native MapMarker getStartMarker();

    public native MapMarker getWalkMarker();

    public native void setDestinationMarker(MapMarker mapMarker);

    public native void setDriveMarker(MapMarker mapMarker);

    public native void setIndoorMarkersFor(IndoorFeatures indoorFeatures, MapMarker mapMarker, MapMarker mapMarker2, MapMarker mapMarker3);

    public native void setIndoorPolylineColor(Color color);

    public native void setIndoorPolylineWidth(double d);

    public native void setOutdoorPolylineColor(Color color);

    public native void setOutdoorPolylineWidth(double d);

    public native void setStartMarker(MapMarker mapMarker);

    public native void setWalkMarker(MapMarker mapMarker);

    public IndoorRouteStyle() {
        this(make(), null);
        cacheThisInstance();
    }

    protected IndoorRouteStyle(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.venue.routing.IndoorRouteStyle.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                IndoorRouteStyle.disposeNativeHandle(j2);
            }
        });
    }
}
