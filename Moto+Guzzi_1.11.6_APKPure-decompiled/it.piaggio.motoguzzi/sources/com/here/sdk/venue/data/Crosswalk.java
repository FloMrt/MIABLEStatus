package com.here.sdk.venue.data;

import com.here.NativeBase;
import com.here.sdk.venue.style.VenueGeometryStyle;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class Crosswalk extends NativeBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public native ClassificationStyle getClassificationStyle();

    public native String getIdentifier();

    public native VenueLevel getLevel();

    native int getNestingDepth();

    native Shapes getShape();

    native List<GeoShape> getShapes();

    native VenueGeometryStyle getStyle();

    native String getStyleName();

    native void setCustomStyle(VenueGeometryStyle venueGeometryStyle);

    public enum ClassificationStyle {
        UNDEFINED(0),
        OTHER(1),
        ZEBRA(2),
        SOLID(3),
        DASHED(4);

        public final int value;

        ClassificationStyle(int i) {
            this.value = i;
        }
    }

    protected Crosswalk(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.venue.data.Crosswalk.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                Crosswalk.disposeNativeHandle(j2);
            }
        });
    }
}
