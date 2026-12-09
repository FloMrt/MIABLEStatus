package com.here.sdk.navigation;

import com.here.NativeBase;
import com.here.sdk.core.Color;
import com.here.sdk.routing.SectionTransportMode;

/* JADX INFO: loaded from: classes4.dex */
public final class VisualNavigatorColors extends NativeBase {
    public static native VisualNavigatorColors dayColors();

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public static native VisualNavigatorColors nightColors();

    public native Color getManeuverArrowColor();

    public native RouteProgressColors getRouteProgressColors(SectionTransportMode sectionTransportMode);

    public native TrafficOnRouteColors getTrafficOnRouteColors();

    public native void setManeuverArrowColor(Color color);

    public native void setRouteProgressColors(SectionTransportMode sectionTransportMode, RouteProgressColors routeProgressColors);

    public native void setTrafficOnRouteColors(TrafficOnRouteColors trafficOnRouteColors);

    protected VisualNavigatorColors(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.navigation.VisualNavigatorColors.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                VisualNavigatorColors.disposeNativeHandle(j2);
            }
        });
    }
}
