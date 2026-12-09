package com.here.sdk.venue.data;

import com.here.NativeBase;
import com.here.sdk.core.GeoBox;

/* JADX INFO: loaded from: classes4.dex */
final class LabelInfo extends NativeBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public native float getAngle();

    public native GeoBox getBoundingBox();

    protected LabelInfo(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.venue.data.LabelInfo.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                LabelInfo.disposeNativeHandle(j2);
            }
        });
    }
}
