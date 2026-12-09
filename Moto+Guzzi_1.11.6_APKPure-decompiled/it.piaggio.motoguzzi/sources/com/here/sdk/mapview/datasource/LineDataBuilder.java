package com.here.sdk.mapview.datasource;

import com.here.NativeBase;
import com.here.sdk.core.GeoPolyline;

/* JADX INFO: loaded from: classes4.dex */
public final class LineDataBuilder extends NativeBase {
    private static native long create();

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public native LineData build();

    public native LineDataBuilder withAttributes(DataAttributes dataAttributes);

    public native LineDataBuilder withGeometry(GeoPolyline geoPolyline);

    public LineDataBuilder() {
        this(create(), null);
    }

    protected LineDataBuilder(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.datasource.LineDataBuilder.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                LineDataBuilder.disposeNativeHandle(j2);
            }
        });
    }
}
