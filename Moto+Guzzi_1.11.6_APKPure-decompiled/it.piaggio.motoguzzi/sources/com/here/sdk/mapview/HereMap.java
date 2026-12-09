package com.here.sdk.mapview;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
public final class HereMap extends NativeBase {

    interface RenderListener {
        void onFramePrepared();

        void onRenderTargetReleased();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public native void addMapIdleListener(MapIdleListener mapIdleListener);

    public native Style getStyle();

    public native void removeMapIdleListener(MapIdleListener mapIdleListener);

    native void setRenderListener(RenderListener renderListener);

    static class RenderListenerImpl extends NativeBase implements RenderListener {
        /* JADX INFO: Access modifiers changed from: private */
        public static native void disposeNativeHandle(long j);

        @Override // com.here.sdk.mapview.HereMap.RenderListener
        public native void onFramePrepared();

        @Override // com.here.sdk.mapview.HereMap.RenderListener
        public native void onRenderTargetReleased();

        protected RenderListenerImpl(long j, Object obj) {
            super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.HereMap.RenderListenerImpl.1
                @Override // com.here.NativeBase.Disposer
                public void disposeNative(long j2) {
                    RenderListenerImpl.disposeNativeHandle(j2);
                }
            });
        }
    }

    protected HereMap(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.HereMap.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                HereMap.disposeNativeHandle(j2);
            }
        });
    }
}
