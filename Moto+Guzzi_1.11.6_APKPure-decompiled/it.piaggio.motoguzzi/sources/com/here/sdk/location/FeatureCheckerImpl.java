package com.here.sdk.location;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class FeatureCheckerImpl extends NativeBase implements FeatureChecker {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.location.FeatureChecker
    public native void checkFeatureAuthorization(LocationFeature locationFeature, FeatureChecker.AuthorizationCallback authorizationCallback);

    protected FeatureCheckerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.location.FeatureCheckerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                FeatureCheckerImpl.disposeNativeHandle(j2);
            }
        });
    }
}
