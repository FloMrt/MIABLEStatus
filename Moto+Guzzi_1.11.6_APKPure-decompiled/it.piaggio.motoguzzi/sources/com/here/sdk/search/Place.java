package com.here.sdk.search;

import com.here.NativeBase;
import com.here.sdk.core.GeoBox;
import com.here.sdk.core.GeoCoordinates;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class Place extends NativeBase {
    public static native Place deserialize(String str) throws PlaceSerializationException;

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public native List<GeoCoordinates> getAccessPoints();

    public native Address getAddress();

    public native AreaType getAreaType();

    public native GeoBox getBoundingBox();

    public native Details getDetails();

    public native Integer getDistanceInMeters();

    public native GeoCoordinates getGeoCoordinates();

    public native String getId();

    public native PlaceType getPlaceType();

    public native String getPoliticalView();

    public native String getTitle();

    public native boolean isCoordinatesInterpolated();

    public native String serializeCompact();

    native void updateEvPlace(EVChargingLocationInternal eVChargingLocationInternal);

    protected Place(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.search.Place.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                Place.disposeNativeHandle(j2);
            }
        });
    }
}
