package com.here.sdk.core.engine;

import com.here.NativeBase;
import com.here.sdk.core.SDKLibraryLoader;

/* JADX INFO: loaded from: classes4.dex */
public final class SDKBuildInformation extends NativeBase {
    static final SDKLibraryLoader LIBRARY_LOADER = new SDKLibraryLoader("SDK");

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public static native SDKVersion sdkVersion();

    protected SDKBuildInformation(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.core.engine.SDKBuildInformation.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                SDKBuildInformation.disposeNativeHandle(j2);
            }
        });
    }
}
