package com.here.sdk.venue.control;

import com.here.NativeBase;
import com.here.sdk.venue.data.VenueDrawing;
import com.here.sdk.venue.data.VenueLevel;

/* JADX INFO: loaded from: classes4.dex */
class VenueLevelSelectionListenerImpl extends NativeBase implements VenueLevelSelectionListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.venue.control.VenueLevelSelectionListener
    public native void onLevelSelected(Venue venue, VenueDrawing venueDrawing, VenueLevel venueLevel, VenueLevel venueLevel2);

    protected VenueLevelSelectionListenerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.venue.control.VenueLevelSelectionListenerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                VenueLevelSelectionListenerImpl.disposeNativeHandle(j2);
            }
        });
    }
}
