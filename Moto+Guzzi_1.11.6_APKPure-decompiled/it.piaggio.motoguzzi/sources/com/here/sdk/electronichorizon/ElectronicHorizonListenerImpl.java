package com.here.sdk.electronichorizon;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class ElectronicHorizonListenerImpl extends NativeBase implements ElectronicHorizonListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.electronichorizon.ElectronicHorizonListener
    public native void onElectronicHorizonUpdated(ElectronicHorizonUpdate electronicHorizonUpdate);

    protected ElectronicHorizonListenerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.electronichorizon.ElectronicHorizonListenerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                ElectronicHorizonListenerImpl.disposeNativeHandle(j2);
            }
        });
    }
}
