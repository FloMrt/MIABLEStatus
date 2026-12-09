package com.here.sdk.mapview.datasource;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
public final class LineData extends NativeBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    protected LineData(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.datasource.LineData.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                LineData.disposeNativeHandle(j2);
            }
        });
    }
}
