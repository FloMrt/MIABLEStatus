package com.here.sdk.location;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class NetworkHolderImpl extends NativeBase implements NetworkHolder {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.location.NetworkHolder
    public native long getNetwork();

    protected NetworkHolderImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.location.NetworkHolderImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                NetworkHolderImpl.disposeNativeHandle(j2);
            }
        });
    }
}
