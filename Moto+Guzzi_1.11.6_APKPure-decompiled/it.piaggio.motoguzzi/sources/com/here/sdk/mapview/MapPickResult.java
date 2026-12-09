package com.here.sdk.mapview;

import com.here.NativeBase;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class MapPickResult extends NativeBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public native List<MapObjectDescriptor> getCustomLayerObjectDescriptors();

    public native PickMapContentResult getMapContent();

    public native PickMapItemsResult getMapItems();

    protected MapPickResult(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.MapPickResult.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                MapPickResult.disposeNativeHandle(j2);
            }
        });
    }
}
