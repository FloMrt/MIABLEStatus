package com.here.sdk.mapview;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
public final class MapLayer extends NativeBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public native void destroy();

    public native void setEnabled(boolean z);

    public native void setPriority(MapLayerPriority mapLayerPriority);

    public native void setStyle(Style style);

    protected MapLayer(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.MapLayer.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                MapLayer.disposeNativeHandle(j2);
            }
        });
    }
}
