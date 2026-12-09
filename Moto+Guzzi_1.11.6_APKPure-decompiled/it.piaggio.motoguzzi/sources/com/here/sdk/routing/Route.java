package com.here.sdk.routing;

import com.here.NativeBase;
import com.here.sdk.core.GeoBox;
import com.here.sdk.core.GeoPolyline;
import com.here.sdk.core.LanguageCode;
import com.here.sdk.transport.TransportMode;
import com.here.time.Duration;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class Route extends NativeBase {
    private GeoPolyline cache_getGeometry;
    private List<RouteRailwayCrossing> cache_getRailwayCrossings;
    private List<RouteLabel> cache_getRouteLabels;
    private List<Section> cache_getSections;
    private boolean is_cached_getGeometry;
    private boolean is_cached_getRailwayCrossings;
    private boolean is_cached_getRouteLabels;
    private boolean is_cached_getSections;

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    private native GeoPolyline getGeometry_private();

    private native List<RouteRailwayCrossing> getRailwayCrossings_private();

    private native List<RouteLabel> getRouteLabels_private();

    private native List<Section> getSections_private();

    public native GeoBox getBoundingBox();

    public native Double getConsumptionInKilowattHours();

    public native Duration getDuration();

    public native LanguageCode getLanguage();

    public native int getLengthInMeters();

    public native OptimizationMode getOptimizationMode();

    public native TransportMode getRequestedTransportMode();

    public native RouteHandle getRouteHandle();

    public native RoutingOptions getRoutingOptions();

    public native Duration getTrafficDelay();

    protected Route(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.routing.Route.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                Route.disposeNativeHandle(j2);
            }
        });
        this.is_cached_getSections = false;
        this.is_cached_getGeometry = false;
        this.is_cached_getRailwayCrossings = false;
        this.is_cached_getRouteLabels = false;
    }

    public List<Section> getSections() {
        if (!this.is_cached_getSections) {
            this.cache_getSections = getSections_private();
            this.is_cached_getSections = true;
        }
        return this.cache_getSections;
    }

    public GeoPolyline getGeometry() {
        if (!this.is_cached_getGeometry) {
            this.cache_getGeometry = getGeometry_private();
            this.is_cached_getGeometry = true;
        }
        return this.cache_getGeometry;
    }

    public List<RouteRailwayCrossing> getRailwayCrossings() {
        if (!this.is_cached_getRailwayCrossings) {
            this.cache_getRailwayCrossings = getRailwayCrossings_private();
            this.is_cached_getRailwayCrossings = true;
        }
        return this.cache_getRailwayCrossings;
    }

    public List<RouteLabel> getRouteLabels() {
        if (!this.is_cached_getRouteLabels) {
            this.cache_getRouteLabels = getRouteLabels_private();
            this.is_cached_getRouteLabels = true;
        }
        return this.cache_getRouteLabels;
    }
}
