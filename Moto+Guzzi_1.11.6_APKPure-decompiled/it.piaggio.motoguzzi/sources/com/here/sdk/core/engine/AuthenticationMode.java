package com.here.sdk.core.engine;

import com.here.NativeBase;
import com.here.sdk.core.SDKLibraryLoader;

/* JADX INFO: loaded from: classes4.dex */
public final class AuthenticationMode extends NativeBase {
    static final SDKLibraryLoader LIBRARY_LOADER = new SDKLibraryLoader("SDK");

    @FunctionalInterface
    public interface AccessTokenProvider {
        String apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public static native AuthenticationMode withExternal();

    public static native AuthenticationMode withKeySecret(String str, String str2);

    public static native AuthenticationMode withToken(String str);

    public static native AuthenticationMode withTokenProvider(AccessTokenProvider accessTokenProvider);

    public native boolean equals(Object obj);

    public native int hashCode();

    static class AccessTokenProviderImpl extends NativeBase implements AccessTokenProvider {
        /* JADX INFO: Access modifiers changed from: private */
        public static native void disposeNativeHandle(long j);

        @Override // com.here.sdk.core.engine.AuthenticationMode.AccessTokenProvider
        public native String apply();

        protected AccessTokenProviderImpl(long j, Object obj) {
            super(j, new NativeBase.Disposer() { // from class: com.here.sdk.core.engine.AuthenticationMode.AccessTokenProviderImpl.1
                @Override // com.here.NativeBase.Disposer
                public void disposeNative(long j2) {
                    AccessTokenProviderImpl.disposeNativeHandle(j2);
                }
            });
        }
    }

    protected AuthenticationMode(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.core.engine.AuthenticationMode.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                AuthenticationMode.disposeNativeHandle(j2);
            }
        });
    }
}
