package com.here.sdk.venue.style;

import com.here.NativeBase;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class Theme extends NativeBase {
    private native void cacheThisInstance();

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    private static native long make(Map<String, VenueGeometryStyle> map, Map<String, IconInfo> map2, Map<String, VenueLabelStyle> map3);

    native IconInfo getIcon(String str);

    native List<String> getIconNames();

    native VenueLabelStyle getLabelStyle(String str);

    native List<String> getLabelStyleNames();

    native VenueGeometryStyle getStyle(String str);

    native List<String> getStyleNames();

    Theme(Map<String, VenueGeometryStyle> map, Map<String, IconInfo> map2, Map<String, VenueLabelStyle> map3) {
        this(make(map, map2, map3), null);
        cacheThisInstance();
    }

    protected Theme(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.venue.style.Theme.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                Theme.disposeNativeHandle(j2);
            }
        });
    }
}
