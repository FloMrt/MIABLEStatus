package com.here.sdk.core.engine;

import com.here.NativeBase;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
class LocaleFactoryImpl extends NativeBase implements LocaleFactory {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.core.engine.LocaleFactory
    public native Locale getLocaleByBcp47(String str);

    protected LocaleFactoryImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.core.engine.LocaleFactoryImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                LocaleFactoryImpl.disposeNativeHandle(j2);
            }
        });
    }
}
