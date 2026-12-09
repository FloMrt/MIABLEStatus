package com.here.sdk.core.engine;

import com.here.NativeBase;
import com.here.sdk.core.SDKLibraryLoader;

/* JADX INFO: loaded from: classes4.dex */
public final class LogControl extends NativeBase {
    static final SDKLibraryLoader LIBRARY_LOADER = new SDKLibraryLoader("SDK");

    public static native void disableLoggingToConsole();

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public static native void enableLoggingToConsole(LogLevel logLevel);

    public static native void removeAppender();

    public static native void setAppender(LogLevel logLevel, LogAppender logAppender);

    public static native void setAppender(LogLevel logLevel, String str) throws InvalidPathException;

    public static final class InvalidPathException extends Exception {
        public final String error;

        public InvalidPathException(String str) {
            super(str.toString());
            this.error = str;
        }
    }

    protected LogControl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.core.engine.LogControl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                LogControl.disposeNativeHandle(j2);
            }
        });
    }
}
