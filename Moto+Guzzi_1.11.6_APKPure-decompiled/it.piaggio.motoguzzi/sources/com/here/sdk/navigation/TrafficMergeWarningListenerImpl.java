package com.here.sdk.navigation;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class TrafficMergeWarningListenerImpl extends NativeBase implements TrafficMergeWarningListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.navigation.TrafficMergeWarningListener
    public native void onTrafficMergeWarningUpdated(TrafficMergeWarning trafficMergeWarning);

    protected TrafficMergeWarningListenerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.navigation.TrafficMergeWarningListenerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                TrafficMergeWarningListenerImpl.disposeNativeHandle(j2);
            }
        });
    }
}
