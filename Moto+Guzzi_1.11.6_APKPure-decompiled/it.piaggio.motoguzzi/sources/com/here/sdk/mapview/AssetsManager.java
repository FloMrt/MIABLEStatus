package com.here.sdk.mapview;

import com.here.NativeBase;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class AssetsManager extends NativeBase {
    private native void cacheThisInstance();

    private static native long create(MapContext mapContext);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public native void registerFont(String str, String str2);

    public native void registerFontWithFallback(String str, String str2, List<String> list);

    public AssetsManager(MapContext mapContext) {
        this(create(mapContext), null);
        cacheThisInstance();
    }

    protected AssetsManager(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.AssetsManager.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                AssetsManager.disposeNativeHandle(j2);
            }
        });
    }
}
