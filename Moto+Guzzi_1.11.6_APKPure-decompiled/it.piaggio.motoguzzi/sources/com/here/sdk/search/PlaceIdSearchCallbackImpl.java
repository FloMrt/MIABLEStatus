package com.here.sdk.search;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class PlaceIdSearchCallbackImpl extends NativeBase implements PlaceIdSearchCallback {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.search.PlaceIdSearchCallback
    public native void onPlaceIdSearchCompleted(SearchError searchError, Place place);

    protected PlaceIdSearchCallbackImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.search.PlaceIdSearchCallbackImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                PlaceIdSearchCallbackImpl.disposeNativeHandle(j2);
            }
        });
    }
}
