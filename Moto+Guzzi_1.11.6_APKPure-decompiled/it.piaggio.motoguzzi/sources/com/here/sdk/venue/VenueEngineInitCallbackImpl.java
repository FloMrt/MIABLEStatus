package com.here.sdk.venue;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class VenueEngineInitCallbackImpl extends NativeBase implements VenueEngineInitCallback {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.venue.VenueEngineInitCallback
    public native void onVenueEngineInit();

    protected VenueEngineInitCallbackImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.venue.VenueEngineInitCallbackImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                VenueEngineInitCallbackImpl.disposeNativeHandle(j2);
            }
        });
    }
}
