package com.here.sdk.venue.data;

import com.here.NativeBase;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class EntityInfo extends NativeBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public native String getIdentifier();

    public native Map<String, Property> getProperties();

    public native List<String> getSpaces();

    protected EntityInfo(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.venue.data.EntityInfo.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                EntityInfo.disposeNativeHandle(j2);
            }
        });
    }
}
