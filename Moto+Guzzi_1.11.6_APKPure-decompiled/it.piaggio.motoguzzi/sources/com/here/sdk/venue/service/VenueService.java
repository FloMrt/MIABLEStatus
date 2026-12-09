package com.here.sdk.venue.service;

import com.here.NativeBase;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class VenueService extends NativeBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public native void add(VenueListener venueListener);

    public native void add(VenueMapListener venueMapListener);

    public native void add(VenueServiceListener venueServiceListener);

    public native void addVenueToLoad(int i);

    public native void addVenueToLoad(String str);

    public native VenueServiceInitStatus getInitStatus();

    public native String getLanguage();

    public native List<String> getLanguages();

    public native boolean isInitialized();

    public native void loadOptionalFeatures(List<VenueOptionalFeature> list);

    public native void loadTopologies();

    public native void remove(VenueListener venueListener);

    public native void remove(VenueMapListener venueMapListener);

    public native void remove(VenueServiceListener venueServiceListener);

    public native void setHrn(String str);

    public native void setLabeltextPreference(List<String> list);

    public native void setLanguage(String str);

    public native void stop();

    public enum VenueOptionalFeature {
        ROAD_SURFACE_MARKING(0),
        CROSSWALK(1);

        public final int value;

        VenueOptionalFeature(int i) {
            this.value = i;
        }
    }

    protected VenueService(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.venue.service.VenueService.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                VenueService.disposeNativeHandle(j2);
            }
        });
    }
}
