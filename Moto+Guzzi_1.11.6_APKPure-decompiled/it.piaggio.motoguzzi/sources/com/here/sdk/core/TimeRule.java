package com.here.sdk.core;

import com.here.NativeBase;
import java.util.Date;

/* JADX INFO: loaded from: classes4.dex */
public final class TimeRule extends NativeBase {
    static final SDKLibraryLoader LIBRARY_LOADER = new SDKLibraryLoader("SDK");

    private native void cacheThisInstance();

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    private static native long make(String str, int i, String str2);

    public native boolean appliesTo(Date date);

    public native boolean equals(Object obj);

    public native String getDstSpec();

    public native String getTimeRuleString();

    public native int getTimeZoneOffsetSeconds();

    public native int hashCode();

    public TimeRule(String str, int i, String str2) {
        this(make(str, i, str2), null);
        cacheThisInstance();
    }

    protected TimeRule(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.core.TimeRule.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                TimeRule.disposeNativeHandle(j2);
            }
        });
    }
}
