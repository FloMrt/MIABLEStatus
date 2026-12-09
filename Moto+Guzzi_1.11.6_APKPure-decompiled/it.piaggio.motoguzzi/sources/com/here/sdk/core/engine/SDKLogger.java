package com.here.sdk.core.engine;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
public final class SDKLogger extends NativeBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public static native void error(String str, String str2);

    public static native void fatal(String str, String str2);

    public static native void info(String str, String str2);

    public static native void log(LogLevel logLevel, String str, String str2);

    public static native void warn(String str, String str2);

    protected SDKLogger(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.core.engine.SDKLogger.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                SDKLogger.disposeNativeHandle(j2);
            }
        });
    }
}
