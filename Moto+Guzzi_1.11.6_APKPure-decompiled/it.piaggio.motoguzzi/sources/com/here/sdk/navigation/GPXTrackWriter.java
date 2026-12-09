package com.here.sdk.navigation;

import com.here.NativeBase;
import com.here.sdk.core.Location;
import com.here.sdk.core.LocationListener;

/* JADX INFO: loaded from: classes4.dex */
public final class GPXTrackWriter extends NativeBase implements LocationListener {
    private native void cacheThisInstance();

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    private static native long make();

    private static native long make(GPXTrack gPXTrack);

    public native GPXTrack getTrack();

    @Override // com.here.sdk.core.LocationListener
    public native void onLocationUpdated(Location location);

    public GPXTrackWriter() {
        this(make(), null);
        cacheThisInstance();
    }

    public GPXTrackWriter(GPXTrack gPXTrack) {
        this(make(gPXTrack), null);
        cacheThisInstance();
    }

    protected GPXTrackWriter(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.navigation.GPXTrackWriter.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                GPXTrackWriter.disposeNativeHandle(j2);
            }
        });
    }
}
