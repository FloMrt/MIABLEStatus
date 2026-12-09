package com.here.sdk.navigation;

import com.here.NativeBase;
import com.here.sdk.core.Anchor2D;

/* JADX INFO: loaded from: classes4.dex */
public final class FixedCameraBehavior extends NativeBase implements CameraBehavior {
    private native void cacheThisInstance();

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    private static native long make();

    public native Double getCameraBearingInDegrees();

    public native double getCameraDistanceInMeters();

    public native double getCameraTiltInDegrees();

    @Override // com.here.sdk.navigation.CameraBehavior
    public native Anchor2D getNormalizedPrincipalPoint();

    public native void setCameraBearingInDegrees(Double d);

    public native void setCameraDistanceInMeters(double d);

    public native void setCameraTiltInDegrees(double d);

    @Override // com.here.sdk.navigation.CameraBehavior
    public native void setNormalizedPrincipalPoint(Anchor2D anchor2D);

    public FixedCameraBehavior() {
        this(make(), null);
        cacheThisInstance();
    }

    protected FixedCameraBehavior(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.navigation.FixedCameraBehavior.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                FixedCameraBehavior.disposeNativeHandle(j2);
            }
        });
    }
}
