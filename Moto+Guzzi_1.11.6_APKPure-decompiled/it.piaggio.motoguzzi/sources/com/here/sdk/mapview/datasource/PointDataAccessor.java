package com.here.sdk.mapview.datasource;

import com.here.NativeBase;
import com.here.sdk.core.GeoCoordinates;

/* JADX INFO: loaded from: classes4.dex */
public final class PointDataAccessor extends NativeBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public native DataAttributesAccessor getAttributes();

    public native GeoCoordinates getCoordinates();

    public native void setAttributes(DataAttributes dataAttributes);

    public native void setCoordinates(GeoCoordinates geoCoordinates);

    protected PointDataAccessor(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.datasource.PointDataAccessor.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                PointDataAccessor.disposeNativeHandle(j2);
            }
        });
    }
}
