package com.here.sdk.navigation;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class NavigableLocationListenerImpl extends NativeBase implements NavigableLocationListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.navigation.NavigableLocationListener
    public native void onNavigableLocationUpdated(NavigableLocation navigableLocation);

    protected NavigableLocationListenerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.navigation.NavigableLocationListenerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                NavigableLocationListenerImpl.disposeNativeHandle(j2);
            }
        });
    }
}
