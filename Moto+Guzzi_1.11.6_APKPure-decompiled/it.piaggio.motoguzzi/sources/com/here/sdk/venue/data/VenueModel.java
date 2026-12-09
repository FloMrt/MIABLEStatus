package com.here.sdk.venue.data;

import com.here.NativeBase;
import com.here.sdk.core.GeoBox;
import com.here.sdk.core.GeoCoordinates;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class VenueModel extends NativeBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    native void applyDisplaySettings();

    public native List<VenueGeometry> filterGeometry(String str, VenueGeometryFilterType venueGeometryFilterType);

    public native GeoBox getBoundingBox();

    public native GeoCoordinates getCenter();

    native VenueDisplayType getDisplayType();

    public native VenueDrawing getDrawing(int i);

    public native VenueDrawing getDrawing(String str);

    public native List<VenueDrawing> getDrawings();

    public native Map<String, List<VenueGeometry>> getGeometriesByIconNames();

    public native List<VenueGeometry> getGeometriesByName();

    public native int getId();

    public native String getIdentifier();

    public native String getLanguage();

    public native Map<String, Property> getProperties();

    native List<String> getStringOverrideUrls();

    native List<String> getThemeMapOverrideUrls();

    native Map<String, List<String>> getThemeOverrideUrlMap();

    public native List<VenueTopology> getTopologies();

    native void setDrawing(VenueDrawing venueDrawing);

    protected VenueModel(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.venue.data.VenueModel.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                VenueModel.disposeNativeHandle(j2);
            }
        });
    }
}
