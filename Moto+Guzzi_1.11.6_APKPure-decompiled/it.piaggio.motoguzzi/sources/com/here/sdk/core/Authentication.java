package com.here.sdk.core;

import com.here.NativeBase;
import com.here.sdk.core.engine.SDKNativeEngine;
import com.here.sdk.core.threading.PlatformThreading;

/* JADX INFO: loaded from: classes4.dex */
public final class Authentication extends NativeBase {
    public static native AuthenticationData authenticate(SDKNativeEngine sDKNativeEngine) throws AuthenticationException;

    public static native void authenticate(SDKNativeEngine sDKNativeEngine, AuthenticationCallback authenticationCallback);

    static native void authenticate(SDKNativeEngine sDKNativeEngine, AuthenticationCallback authenticationCallback, PlatformThreading platformThreading);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    protected Authentication(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.core.Authentication.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                Authentication.disposeNativeHandle(j2);
            }
        });
    }
}
