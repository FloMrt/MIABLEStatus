package com.here.sdk.venue.service;

import com.here.NativeBase;
import com.here.sdk.venue.data.VenueModel;
import com.here.sdk.venue.style.VenueStyle;

/* JADX INFO: loaded from: classes4.dex */
class VenueListenerImpl extends NativeBase implements VenueListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.venue.service.VenueListener
    public native void onGetVenueCompleted(int i, VenueModel venueModel, boolean z, VenueStyle venueStyle);

    protected VenueListenerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.venue.service.VenueListenerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                VenueListenerImpl.disposeNativeHandle(j2);
            }
        });
    }
}
