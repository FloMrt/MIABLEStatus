package com.here.sdk.navigation;

import com.here.NativeBase;
import com.here.sdk.core.Location;

/* JADX INFO: loaded from: classes4.dex */
class InterpolatedLocationListenerImpl extends NativeBase implements InterpolatedLocationListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.navigation.InterpolatedLocationListener
    public native void onInterpolatedLocationUpdated(Location location);

    protected InterpolatedLocationListenerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.navigation.InterpolatedLocationListenerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                InterpolatedLocationListenerImpl.disposeNativeHandle(j2);
            }
        });
    }
}
