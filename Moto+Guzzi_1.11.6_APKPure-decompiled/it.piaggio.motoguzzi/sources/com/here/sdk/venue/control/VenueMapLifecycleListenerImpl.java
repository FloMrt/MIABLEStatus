package com.here.sdk.venue.control;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class VenueMapLifecycleListenerImpl extends NativeBase implements VenueMapLifecycleListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.venue.control.VenueMapLifecycleListener
    public native void onVenueAdded(Venue venue);

    @Override // com.here.sdk.venue.control.VenueMapLifecycleListener
    public native void onVenueRemoved(String str);

    protected VenueMapLifecycleListenerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.venue.control.VenueMapLifecycleListenerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                VenueMapLifecycleListenerImpl.disposeNativeHandle(j2);
            }
        });
    }
}
