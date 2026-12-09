package com.here.sdk.mapview.datasource;

import com.here.NativeBase;
import com.here.sdk.core.GeoPolyline;

/* JADX INFO: loaded from: classes4.dex */
public final class LineDataAccessor extends NativeBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public native DataAttributesAccessor getAttributes();

    public native GeoPolyline getGeometry();

    public native void setAttributes(DataAttributes dataAttributes);

    public native void setGeometry(GeoPolyline geoPolyline);

    protected LineDataAccessor(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.datasource.LineDataAccessor.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                LineDataAccessor.disposeNativeHandle(j2);
            }
        });
    }
}
