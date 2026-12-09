package com.here.sdk.core;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
public final class Angle extends NativeBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public static native Angle fromDegrees(double d);

    public static native Angle fromRadians(double d);

    public native double getDegrees();

    public native double getRadians();

    protected Angle(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.core.Angle.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                Angle.disposeNativeHandle(j2);
            }
        });
    }
}
