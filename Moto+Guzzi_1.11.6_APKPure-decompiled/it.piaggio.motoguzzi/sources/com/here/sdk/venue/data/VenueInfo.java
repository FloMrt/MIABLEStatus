package com.here.sdk.venue.data;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
public final class VenueInfo extends NativeBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public native int getVenueId();

    public native String getVenueIdentifier();

    public native String getVenueName();

    protected VenueInfo(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.venue.data.VenueInfo.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                VenueInfo.disposeNativeHandle(j2);
            }
        });
    }
}
