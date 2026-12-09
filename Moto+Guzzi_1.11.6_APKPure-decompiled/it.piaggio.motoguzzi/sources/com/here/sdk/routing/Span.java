package com.here.sdk.routing;

import com.here.NativeBase;
import com.here.sdk.core.GeoPolyline;
import com.here.sdk.core.LocalizedTexts;
import com.here.time.Duration;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class Span extends NativeBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public native Duration getBaseDuration();

    public native List<AccessAttributes> getCarAttributes();

    public native Double getConsumptionInKilowattHours();

    public native String getCountryCode();

    public native Duration getDuration();

    public native DynamicSpeedInfo getDynamicSpeedInfo();

    public native FunctionalRoadClass getFunctionalRoadClass();

    public native GeoPolyline getGeometry();

    public native int getLengthInMeters();

    public native List<Integer> getNoThroughRestrictionsIndexes();

    public native List<Integer> getNoticeIndexes();

    native RouteRailwayCrossingType getRailwayCrossingType();

    public native LocalizedRoadNumbers getRoadNumbers();

    public native List<AccessAttributes> getScooterAttributes();

    public native int getSectionPolylineOffset();

    public native SegmentReference getSegmentReference();

    public native String getShieldText(LocalizedRoadNumber localizedRoadNumber);

    public native Double getSpeedLimitInMetersPerSecond();

    public native String getStateCode();

    public native List<StreetAttributes> getStreetAttributes();

    public native LocalizedTexts getStreetNames();

    public native List<Integer> getTrafficIncidentIndexes();

    public native List<AccessAttributes> getTruckAttributes();

    public native List<WalkAttributes> getWalkAttributes();

    protected Span(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.routing.Span.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                Span.disposeNativeHandle(j2);
            }
        });
    }
}
