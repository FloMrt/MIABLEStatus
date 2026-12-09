package com.here.sdk.venue.control;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class VenueSelectionListenerImpl extends NativeBase implements VenueSelectionListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.venue.control.VenueSelectionListener
    public native void onSelectedVenueChanged(Venue venue, Venue venue2);

    protected VenueSelectionListenerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.venue.control.VenueSelectionListenerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                VenueSelectionListenerImpl.disposeNativeHandle(j2);
            }
        });
    }
}
