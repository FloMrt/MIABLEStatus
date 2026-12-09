package com.here.sdk.mapview.datasource;

import com.here.NativeBase;
import com.here.sdk.core.GeoPolygon;

/* JADX INFO: loaded from: classes4.dex */
public final class PolygonDataAccessor extends NativeBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public native DataAttributesAccessor getAttributes();

    public native GeoPolygon getGeometry();

    public native void setAttributes(DataAttributes dataAttributes);

    public native void setGeometry(GeoPolygon geoPolygon);

    protected PolygonDataAccessor(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.datasource.PolygonDataAccessor.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                PolygonDataAccessor.disposeNativeHandle(j2);
            }
        });
    }
}
