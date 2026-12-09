package com.here.sdk.venue.control;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class VenueLoadErrorCallbackImpl extends NativeBase implements VenueLoadErrorCallback {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.venue.control.VenueLoadErrorCallback
    public native void onVenueLoadError(VenueErrorCode venueErrorCode);

    protected VenueLoadErrorCallbackImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.venue.control.VenueLoadErrorCallbackImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                VenueLoadErrorCallbackImpl.disposeNativeHandle(j2);
            }
        });
    }
}
