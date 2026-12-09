package com.here.sdk.core;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class CustomMetadataValueImpl extends NativeBase implements CustomMetadataValue {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.core.CustomMetadataValue
    public native String getTag();

    protected CustomMetadataValueImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.core.CustomMetadataValueImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                CustomMetadataValueImpl.disposeNativeHandle(j2);
            }
        });
    }
}
