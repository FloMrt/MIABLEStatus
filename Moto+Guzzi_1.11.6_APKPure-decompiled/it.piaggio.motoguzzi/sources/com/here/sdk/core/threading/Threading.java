package com.here.sdk.core.threading;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
public final class Threading extends NativeBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public static native PlatformThreading getPlatformThreading();

    public static native void setPlatformThreading(PlatformThreading platformThreading);

    protected Threading(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.core.threading.Threading.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                Threading.disposeNativeHandle(j2);
            }
        });
    }
}
