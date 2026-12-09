package com.here.sdk.venue.data;

import com.here.NativeBase;
import com.here.sdk.core.GeoCoordinates;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class GeoShape extends NativeBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public native List<GeoCoordinates> getPath();

    public native List<Integer> getSeamIndices();

    native List<Integer> getTriangleIndices();

    protected GeoShape(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.venue.data.GeoShape.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                GeoShape.disposeNativeHandle(j2);
            }
        });
    }
}
