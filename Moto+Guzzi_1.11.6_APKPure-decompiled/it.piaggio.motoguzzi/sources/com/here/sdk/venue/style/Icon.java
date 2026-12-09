package com.here.sdk.venue.style;

import com.here.NativeBase;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class Icon extends NativeBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    native List<IconGeometry> getGeometry();

    native float getHeight();

    public native String getSvg();

    public native String getSvgPath();

    native float getWidth();

    protected Icon(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.venue.style.Icon.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                Icon.disposeNativeHandle(j2);
            }
        });
    }
}
