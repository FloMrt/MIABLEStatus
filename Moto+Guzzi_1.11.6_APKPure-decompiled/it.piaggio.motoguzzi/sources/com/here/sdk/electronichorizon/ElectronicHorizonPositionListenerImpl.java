package com.here.sdk.electronichorizon;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class ElectronicHorizonPositionListenerImpl extends NativeBase implements ElectronicHorizonPositionListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.electronichorizon.ElectronicHorizonPositionListener
    public native void onElectronicHorizonPositionUpdated(ElectronicHorizonErrorCode electronicHorizonErrorCode, ElectronicHorizonPathPosition electronicHorizonPathPosition);

    protected ElectronicHorizonPositionListenerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.electronichorizon.ElectronicHorizonPositionListenerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                ElectronicHorizonPositionListenerImpl.disposeNativeHandle(j2);
            }
        });
    }
}
