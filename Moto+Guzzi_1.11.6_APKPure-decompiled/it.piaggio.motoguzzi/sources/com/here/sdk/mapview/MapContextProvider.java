package com.here.sdk.mapview;

import com.here.NativeBase;
import com.here.sdk.core.LanguageCode;
import com.here.sdk.core.threading.Runnable;

/* JADX INFO: loaded from: classes4.dex */
final class MapContextProvider extends NativeBase {
    public static native MapContext create();

    public static native void destroy();

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public static native LanguageOptions getLanguageOptions();

    public static native ShadowQuality getShadowQuality();

    public static native void postToCallbackQueue(Runnable runnable);

    public static native void setInitEnableUserControlledRenderLoop(boolean z);

    public static native void setLanguageOptions(LanguageOptions languageOptions);

    public static native void setShadowQuality(ShadowQuality shadowQuality);

    static final class LanguageOptions {
        public LanguageCode primary = null;
        public LanguageCode secondary = null;

        LanguageOptions() {
        }
    }

    protected MapContextProvider(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.MapContextProvider.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                MapContextProvider.disposeNativeHandle(j2);
            }
        });
    }
}
