package com.here.sdk.mapview;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class MapSceneConfigurationChangeListenerImpl extends NativeBase implements MapSceneConfigurationChangeListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.mapview.MapSceneConfigurationChangeListener
    public native void onMapSceneConfigurationChanged(String str);

    @Override // com.here.sdk.mapview.MapSceneConfigurationChangeListener
    public native void onMapSceneConfigurationRequested(String str);

    protected MapSceneConfigurationChangeListenerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.MapSceneConfigurationChangeListenerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                MapSceneConfigurationChangeListenerImpl.disposeNativeHandle(j2);
            }
        });
    }
}
