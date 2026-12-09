package com.here.sdk.mapview;

import com.here.NativeBase;
import com.here.sdk.core.GeoCoordinates;
import com.here.sdk.mapview.datasource.DataAttributes;

/* JADX INFO: loaded from: classes4.dex */
public final class MapObjectDescriptor extends NativeBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public native GeoCoordinates getClosestPoint();

    public native DataAttributes getDataAttributes();

    public native String getLayerName();

    protected MapObjectDescriptor(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.MapObjectDescriptor.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                MapObjectDescriptor.disposeNativeHandle(j2);
            }
        });
    }
}
