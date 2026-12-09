package com.here.sdk.venue.control;

import com.here.NativeBase;
import com.here.sdk.venue.data.VenueInfo;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
class VenueInfoListListenerImpl extends NativeBase implements VenueInfoListListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.venue.control.VenueInfoListListener
    public native void onVenueInfoListLoad(List<VenueInfo> list);

    protected VenueInfoListListenerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.venue.control.VenueInfoListListenerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                VenueInfoListListenerImpl.disposeNativeHandle(j2);
            }
        });
    }
}
