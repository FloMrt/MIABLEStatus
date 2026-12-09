package com.here.sdk.location;

import com.here.NativeBase;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
class LocationStatusListenerImpl extends NativeBase implements LocationStatusListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.location.LocationStatusListener
    public native void onFeaturesNotAvailable(List<LocationFeature> list);

    @Override // com.here.sdk.location.LocationStatusListener
    public native void onStatusChanged(LocationEngineStatus locationEngineStatus);

    protected LocationStatusListenerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.location.LocationStatusListenerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                LocationStatusListenerImpl.disposeNativeHandle(j2);
            }
        });
    }
}
