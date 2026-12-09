package com.here.sdk.core.engine;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class LogAppenderImpl extends NativeBase implements LogAppender {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.core.engine.LogAppender
    public native void log(LogLevel logLevel, String str);

    protected LogAppenderImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.core.engine.LogAppenderImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                LogAppenderImpl.disposeNativeHandle(j2);
            }
        });
    }
}
