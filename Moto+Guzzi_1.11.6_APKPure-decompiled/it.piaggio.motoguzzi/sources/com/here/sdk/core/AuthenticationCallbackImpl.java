package com.here.sdk.core;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class AuthenticationCallbackImpl extends NativeBase implements AuthenticationCallback {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.core.AuthenticationCallback
    public native void onTokenReceived(AuthenticationError authenticationError, AuthenticationData authenticationData);

    protected AuthenticationCallbackImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.core.AuthenticationCallbackImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                AuthenticationCallbackImpl.disposeNativeHandle(j2);
            }
        });
    }
}
