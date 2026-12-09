package com.here.sdk.routing;

import com.here.NativeBase;
import com.here.sdk.core.GeoCoordinates;
import com.here.sdk.core.LocalizedTexts;
import com.here.time.Duration;

/* JADX INFO: loaded from: classes4.dex */
public final class Maneuver extends NativeBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public native ManeuverAction getAction();

    public native GeoCoordinates getCoordinates();

    public native String getCountryCode();

    public native Duration getDuration();

    public native LocalizedTexts getExitSignTexts();

    public native LocalizedTexts getIntersectionNames();

    public native int getLengthInMeters();

    public native RoadTexts getNextRoadTexts();

    @Deprecated
    public native RoadType getNextRoadType();

    public native int getOffset();

    public native RoadTexts getRoadTexts();

    @Deprecated
    public native RoadType getRoadType();

    public native Double getRoundaboutAngleInDegrees();

    public native int getSectionIndex();

    public native Signpost getSignpost();

    public native int getSpanIndex();

    native TbtManeuverAction getTbtManeuverAction();

    public native String getText();

    public native Double getTurnAngleInDegrees();

    protected Maneuver(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.routing.Maneuver.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                Maneuver.disposeNativeHandle(j2);
            }
        });
    }
}
