package com.here.sdk.venue.style;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
final class IconInfo extends NativeBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public native Icon getIcon();

    public native String getName();

    public native String getUrl();

    protected IconInfo(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.venue.style.IconInfo.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                IconInfo.disposeNativeHandle(j2);
            }
        });
    }
}
