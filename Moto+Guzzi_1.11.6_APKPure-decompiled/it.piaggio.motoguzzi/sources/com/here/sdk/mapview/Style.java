package com.here.sdk.mapview;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
public final class Style extends NativeBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public native void update(Style style);

    protected Style(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.Style.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                Style.disposeNativeHandle(j2);
            }
        });
    }
}
