package com.here.sdk.navigation;

import com.here.NativeBase;
import com.here.sdk.core.Anchor2D;

/* JADX INFO: loaded from: classes4.dex */
class CameraBehaviorImpl extends NativeBase implements CameraBehavior {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.navigation.CameraBehavior
    public native Anchor2D getNormalizedPrincipalPoint();

    @Override // com.here.sdk.navigation.CameraBehavior
    public native void setNormalizedPrincipalPoint(Anchor2D anchor2D);

    protected CameraBehaviorImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.navigation.CameraBehaviorImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                CameraBehaviorImpl.disposeNativeHandle(j2);
            }
        });
    }
}
