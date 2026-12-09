package com.here.sdk.maploader;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
public final class CatalogUpdateTask extends NativeBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public native void cancel();

    public native void pause();

    native void pause(boolean z);

    public native void resume();

    protected CatalogUpdateTask(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.maploader.CatalogUpdateTask.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                CatalogUpdateTask.disposeNativeHandle(j2);
            }
        });
    }
}
