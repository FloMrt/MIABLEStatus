package com.here.sdk.venue.service;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class VenueServiceListenerImpl extends NativeBase implements VenueServiceListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.venue.service.VenueServiceListener
    public native void onInitializationCompleted(VenueServiceInitStatus venueServiceInitStatus);

    @Override // com.here.sdk.venue.service.VenueServiceListener
    public native void onVenueServiceStopped();

    protected VenueServiceListenerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.venue.service.VenueServiceListenerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                VenueServiceListenerImpl.disposeNativeHandle(j2);
            }
        });
    }
}
