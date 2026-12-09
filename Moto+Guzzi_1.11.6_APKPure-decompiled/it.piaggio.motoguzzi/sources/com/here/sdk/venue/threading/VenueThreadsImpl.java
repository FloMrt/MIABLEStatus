package com.here.sdk.venue.threading;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class VenueThreadsImpl extends NativeBase implements VenueThreads {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.venue.threading.VenueThreads
    public native void createThread(String str, VenueRunnable venueRunnable);

    @Override // com.here.sdk.venue.threading.VenueThreads
    public native void postToMainThread(VenueRunnable venueRunnable);

    protected VenueThreadsImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.venue.threading.VenueThreadsImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                VenueThreadsImpl.disposeNativeHandle(j2);
            }
        });
    }
}
