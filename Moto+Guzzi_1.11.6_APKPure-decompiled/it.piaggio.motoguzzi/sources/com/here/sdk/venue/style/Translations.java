package com.here.sdk.venue.style;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
final class Translations extends NativeBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    native void addTranslation(String str, String str2, String str3);

    public native String getTranslation(String str, String str2);

    protected Translations(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.venue.style.Translations.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                Translations.disposeNativeHandle(j2);
            }
        });
    }
}
