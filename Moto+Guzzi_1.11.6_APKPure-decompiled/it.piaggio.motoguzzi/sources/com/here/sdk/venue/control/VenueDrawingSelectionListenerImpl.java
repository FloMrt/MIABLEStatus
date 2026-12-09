package com.here.sdk.venue.control;

import com.here.NativeBase;
import com.here.sdk.venue.data.VenueDrawing;

/* JADX INFO: loaded from: classes4.dex */
class VenueDrawingSelectionListenerImpl extends NativeBase implements VenueDrawingSelectionListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.venue.control.VenueDrawingSelectionListener
    public native void onDrawingSelected(Venue venue, VenueDrawing venueDrawing, VenueDrawing venueDrawing2);

    protected VenueDrawingSelectionListenerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.venue.control.VenueDrawingSelectionListenerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                VenueDrawingSelectionListenerImpl.disposeNativeHandle(j2);
            }
        });
    }
}
