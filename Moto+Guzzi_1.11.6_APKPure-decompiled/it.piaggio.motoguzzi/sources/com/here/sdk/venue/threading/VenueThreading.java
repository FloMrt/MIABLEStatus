package com.here.sdk.venue.threading;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
final class VenueThreading extends NativeBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public static native VenueThreads getFactory();

    public static native void setFactory(VenueThreads venueThreads);

    protected VenueThreading(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.venue.threading.VenueThreading.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                VenueThreading.disposeNativeHandle(j2);
            }
        });
    }
}
