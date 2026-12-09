package com.here.sdk.search;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class PlaceIdSearchCallbackExtendedImpl extends NativeBase implements PlaceIdSearchCallbackExtended {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.search.PlaceIdSearchCallbackExtended
    public native void onPlaceIdSearchExtendedCompleted(SearchError searchError, Place place, ResponseDetails responseDetails);

    protected PlaceIdSearchCallbackExtendedImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.search.PlaceIdSearchCallbackExtendedImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                PlaceIdSearchCallbackExtendedImpl.disposeNativeHandle(j2);
            }
        });
    }
}
