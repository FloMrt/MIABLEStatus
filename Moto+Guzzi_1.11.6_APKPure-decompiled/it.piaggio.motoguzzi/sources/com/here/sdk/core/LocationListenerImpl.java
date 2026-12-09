package com.here.sdk.core;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class LocationListenerImpl extends NativeBase implements LocationListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.core.LocationListener
    public native void onLocationUpdated(Location location);

    protected LocationListenerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.core.LocationListenerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                LocationListenerImpl.disposeNativeHandle(j2);
            }
        });
    }
}
