package com.here.sdk.mapview;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
public final class MapLayerPriority extends NativeBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    protected MapLayerPriority(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.MapLayerPriority.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                MapLayerPriority.disposeNativeHandle(j2);
            }
        });
    }
}
