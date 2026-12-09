package com.here.sdk.location;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
final class LocationEncryptFile extends NativeBase {
    public static native void deleteLocation(String str);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public static native String readLocation(String str);

    public static native void writeLocation(String str, String str2);

    protected LocationEncryptFile(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.location.LocationEncryptFile.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                LocationEncryptFile.disposeNativeHandle(j2);
            }
        });
    }
}
