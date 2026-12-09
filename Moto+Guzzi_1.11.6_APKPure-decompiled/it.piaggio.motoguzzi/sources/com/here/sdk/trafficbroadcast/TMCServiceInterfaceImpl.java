package com.here.sdk.trafficbroadcast;

import com.here.NativeBase;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
class TMCServiceInterfaceImpl extends NativeBase implements TMCServiceInterface {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.trafficbroadcast.TMCServiceInterface
    public native List<RDSEncryptionKey> getRDSEncryptionKeys(RDSEncryptionKeysRequest rDSEncryptionKeysRequest);

    @Override // com.here.sdk.trafficbroadcast.TMCServiceInterface
    public native List<Short> getTMCPreferredSids(TMCPreferredSidsRequest tMCPreferredSidsRequest);

    @Override // com.here.sdk.trafficbroadcast.TMCServiceInterface
    public native void requestTMCService(TMCServiceRequest tMCServiceRequest);

    protected TMCServiceInterfaceImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.trafficbroadcast.TMCServiceInterfaceImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                TMCServiceInterfaceImpl.disposeNativeHandle(j2);
            }
        });
    }
}
