package com.here.sdk.venue.service;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class ConfigImpl extends NativeBase implements Config {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.venue.service.Config
    public native String getPrivateDir();

    @Override // com.here.sdk.venue.service.Config
    public native String getPublicDir();

    @Override // com.here.sdk.venue.service.Config
    public native void initialiseRenderer();

    protected ConfigImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.venue.service.ConfigImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                ConfigImpl.disposeNativeHandle(j2);
            }
        });
    }
}
