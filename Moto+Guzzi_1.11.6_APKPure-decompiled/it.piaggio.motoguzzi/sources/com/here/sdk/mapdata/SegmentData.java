package com.here.sdk.mapdata;

import com.here.NativeBase;
import com.here.sdk.core.GeoPolyline;
import com.here.sdk.navigation.RoadSign;
import com.here.sdk.routing.SegmentReference;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class SegmentData extends NativeBase {
    private GeoPolyline cache_getPolyline;
    private boolean is_cached_getPolyline;

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    private native GeoPolyline getPolyline_private();

    public native int getLengthInMeters();

    public native OCMSegmentId getOcmSegmentId();

    public native List<RailwayCrossing> getRailwayCrossings();

    public native List<RoadSign> getRoadSigns();

    public native SegmentReference getSegmentReference();

    public native List<SegmentSpanData> getSpans();

    public native List<TrafficSignal> getTrafficSignals();

    protected SegmentData(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapdata.SegmentData.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                SegmentData.disposeNativeHandle(j2);
            }
        });
        this.is_cached_getPolyline = false;
    }

    public GeoPolyline getPolyline() {
        if (!this.is_cached_getPolyline) {
            this.cache_getPolyline = getPolyline_private();
            this.is_cached_getPolyline = true;
        }
        return this.cache_getPolyline;
    }
}
