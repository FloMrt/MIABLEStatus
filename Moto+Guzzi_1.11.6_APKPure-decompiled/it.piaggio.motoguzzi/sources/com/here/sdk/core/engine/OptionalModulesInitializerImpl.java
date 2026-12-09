package com.here.sdk.core.engine;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class OptionalModulesInitializerImpl extends NativeBase implements OptionalModulesInitializer {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.core.engine.OptionalModulesInitializer
    public native boolean initOptionalModules(SDKNativeEngine sDKNativeEngine);

    protected OptionalModulesInitializerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.core.engine.OptionalModulesInitializerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                OptionalModulesInitializerImpl.disposeNativeHandle(j2);
            }
        });
    }
}
