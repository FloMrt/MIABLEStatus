package com.here.sdk.maploader;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
public final class MapVersionHandle extends NativeBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public native String stringRepresentation(String str);

    protected MapVersionHandle(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.maploader.MapVersionHandle.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                MapVersionHandle.disposeNativeHandle(j2);
            }
        });
    }
}
