package com.here.sdk.venue.style;

import com.here.NativeBase;
import com.here.sdk.core.Color;

/* JADX INFO: loaded from: classes4.dex */
public final class VenueGeometryStyle extends NativeBase {
    private native void cacheThisInstance();

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    private static native long make(Color color, Color color2, float f);

    public native String getLabelStyleName();

    public native Color getMainColor();

    public native Color getOutlineColor();

    public native float getOutlineWidth();

    native Float getZMin();

    public VenueGeometryStyle(Color color, Color color2, float f) {
        this(make(color, color2, f), null);
        cacheThisInstance();
    }

    protected VenueGeometryStyle(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.venue.style.VenueGeometryStyle.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                VenueGeometryStyle.disposeNativeHandle(j2);
            }
        });
    }
}
