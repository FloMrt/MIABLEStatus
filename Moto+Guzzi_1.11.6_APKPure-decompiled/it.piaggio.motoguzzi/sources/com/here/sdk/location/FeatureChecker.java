package com.here.sdk.location;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
interface FeatureChecker {

    @FunctionalInterface
    public interface AuthorizationCallback {
        void apply(LocationFeature locationFeature, boolean z, int i);
    }

    void checkFeatureAuthorization(LocationFeature locationFeature, AuthorizationCallback authorizationCallback);

    public static class AuthorizationCallbackImpl extends NativeBase implements AuthorizationCallback {
        /* JADX INFO: Access modifiers changed from: private */
        public static native void disposeNativeHandle(long j);

        @Override // com.here.sdk.location.FeatureChecker.AuthorizationCallback
        public native void apply(LocationFeature locationFeature, boolean z, int i);

        protected AuthorizationCallbackImpl(long j, Object obj) {
            super(j, new NativeBase.Disposer() { // from class: com.here.sdk.location.FeatureChecker.AuthorizationCallbackImpl.1
                @Override // com.here.NativeBase.Disposer
                public void disposeNative(long j2) {
                    AuthorizationCallbackImpl.disposeNativeHandle(j2);
                }
            });
        }
    }
}
