package com.here.sdk.venue.style;

import com.here.NativeBase;
import com.here.sdk.venue.data.Shapes;
import com.here.sdk.venue.data.VenueGeometry;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class VenueStyle extends NativeBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    native void addThemeOverride(Theme theme);

    native LabelName findLabelName(VenueGeometry venueGeometry);

    native IconInfo getIcon(String str);

    public native VenueLabelStyle getLabelStyle(String str);

    native List<String> getLanguages();

    public native VenueGeometryStyle getStyle(String str);

    native String getStyleNameForShape(Shapes shapes);

    protected VenueStyle(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.venue.style.VenueStyle.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                VenueStyle.disposeNativeHandle(j2);
            }
        });
    }
}
