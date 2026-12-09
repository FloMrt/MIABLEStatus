package com.here.sdk.mapview;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
public final class Mesh extends NativeBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    protected Mesh(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.Mesh.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                Mesh.disposeNativeHandle(j2);
            }
        });
    }
}
