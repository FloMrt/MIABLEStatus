package com.here.sdk.venue.style;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
final class NavName extends NativeBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    native String getName();

    native boolean isTranslatable();

    protected NavName(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.venue.style.NavName.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                NavName.disposeNativeHandle(j2);
            }
        });
    }
}
