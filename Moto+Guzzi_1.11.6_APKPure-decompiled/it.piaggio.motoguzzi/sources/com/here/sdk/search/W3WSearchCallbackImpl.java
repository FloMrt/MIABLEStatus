package com.here.sdk.search;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class W3WSearchCallbackImpl extends NativeBase implements W3WSearchCallback {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.search.W3WSearchCallback
    public native void onW3WSearchCompleted(W3WSearchError w3WSearchError, W3WSquare w3WSquare);

    protected W3WSearchCallbackImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.search.W3WSearchCallbackImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                W3WSearchCallbackImpl.disposeNativeHandle(j2);
            }
        });
    }
}
