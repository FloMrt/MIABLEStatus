package com.here.sdk.mapview;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
public final class MapLayerMapMeasureDependentStorageLevels extends NativeBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public static native MapLayerMapMeasureDependentStorageLevels withStorageLevelOffset(int i);

    protected MapLayerMapMeasureDependentStorageLevels(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.MapLayerMapMeasureDependentStorageLevels.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                MapLayerMapMeasureDependentStorageLevels.disposeNativeHandle(j2);
            }
        });
    }
}
