package com.here.sdk.mapview;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class RenderTargetUpdatedListenerImpl extends NativeBase implements RenderTargetUpdatedListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.mapview.RenderTargetUpdatedListener
    public native void onRenderTargetAttached();

    @Override // com.here.sdk.mapview.RenderTargetUpdatedListener
    public native void onRenderTargetUpdated();

    protected RenderTargetUpdatedListenerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.RenderTargetUpdatedListenerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                RenderTargetUpdatedListenerImpl.disposeNativeHandle(j2);
            }
        });
    }
}
