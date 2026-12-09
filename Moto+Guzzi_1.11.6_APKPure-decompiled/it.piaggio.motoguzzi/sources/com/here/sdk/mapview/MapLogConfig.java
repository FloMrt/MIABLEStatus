package com.here.sdk.mapview;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
final class MapLogConfig extends NativeBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public static native boolean extraLoggingEnabled();

    protected MapLogConfig(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.MapLogConfig.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                MapLogConfig.disposeNativeHandle(j2);
            }
        });
    }
}
