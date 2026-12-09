package com.here.sdk.core.engine;

import com.here.NativeBase;
import com.here.sdk.core.NetworkEndpoint;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
class DnsChangedListenerImpl extends NativeBase implements DnsChangedListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.core.engine.DnsChangedListener
    public native void onDnsList(List<NetworkEndpoint> list);

    protected DnsChangedListenerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.core.engine.DnsChangedListenerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                DnsChangedListenerImpl.disposeNativeHandle(j2);
            }
        });
    }
}
