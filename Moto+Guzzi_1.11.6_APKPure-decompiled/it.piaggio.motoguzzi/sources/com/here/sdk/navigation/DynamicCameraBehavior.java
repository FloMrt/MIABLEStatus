package com.here.sdk.navigation;

import com.here.NativeBase;
import com.here.sdk.core.Anchor2D;

/* JADX INFO: loaded from: classes4.dex */
public final class DynamicCameraBehavior extends NativeBase implements CameraBehavior {
    private native void cacheThisInstance();

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    private static native long make();

    @Override // com.here.sdk.navigation.CameraBehavior
    public native Anchor2D getNormalizedPrincipalPoint();

    @Override // com.here.sdk.navigation.CameraBehavior
    public native void setNormalizedPrincipalPoint(Anchor2D anchor2D);

    public DynamicCameraBehavior() {
        this(make(), null);
        cacheThisInstance();
    }

    protected DynamicCameraBehavior(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.navigation.DynamicCameraBehavior.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                DynamicCameraBehavior.disposeNativeHandle(j2);
            }
        });
    }
}
