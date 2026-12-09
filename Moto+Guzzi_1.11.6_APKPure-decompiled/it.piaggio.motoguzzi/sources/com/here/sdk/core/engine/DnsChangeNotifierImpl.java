package com.here.sdk.core.engine;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class DnsChangeNotifierImpl extends NativeBase implements DnsChangeNotifier {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.core.engine.DnsChangeNotifier
    public native void subscribe(DnsChangedListener dnsChangedListener);

    protected DnsChangeNotifierImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.core.engine.DnsChangeNotifierImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                DnsChangeNotifierImpl.disposeNativeHandle(j2);
            }
        });
    }
}
