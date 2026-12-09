package com.here.sdk.venue.control;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class VenueLifecycleListenerImpl extends NativeBase implements VenueLifecycleListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.venue.control.VenueLifecycleListener
    public native void onVenueAdded(Venue venue);

    @Override // com.here.sdk.venue.control.VenueLifecycleListener
    public native void onVenueRemoved(int i);

    protected VenueLifecycleListenerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.venue.control.VenueLifecycleListenerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                VenueLifecycleListenerImpl.disposeNativeHandle(j2);
            }
        });
    }
}
