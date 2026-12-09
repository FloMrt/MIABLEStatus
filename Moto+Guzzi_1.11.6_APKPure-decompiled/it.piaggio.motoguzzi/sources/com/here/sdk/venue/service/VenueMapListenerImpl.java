package com.here.sdk.venue.service;

import com.here.NativeBase;
import com.here.sdk.venue.data.VenueModel;
import com.here.sdk.venue.style.VenueStyle;

/* JADX INFO: loaded from: classes4.dex */
class VenueMapListenerImpl extends NativeBase implements VenueMapListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.venue.service.VenueMapListener
    public native void onGetVenueCompleted(String str, VenueModel venueModel, boolean z, VenueStyle venueStyle);

    protected VenueMapListenerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.venue.service.VenueMapListenerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                VenueMapListenerImpl.disposeNativeHandle(j2);
            }
        });
    }
}
