package com.here.sdk.search;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
public final class IndexRange extends NativeBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public native int getEnd();

    public native int getStart();

    protected IndexRange(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.search.IndexRange.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                IndexRange.disposeNativeHandle(j2);
            }
        });
    }
}
