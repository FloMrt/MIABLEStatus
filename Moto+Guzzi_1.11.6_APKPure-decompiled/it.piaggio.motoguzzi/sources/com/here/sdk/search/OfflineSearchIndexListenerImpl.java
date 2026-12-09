package com.here.sdk.search;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class OfflineSearchIndexListenerImpl extends NativeBase implements OfflineSearchIndexListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.search.OfflineSearchIndexListener
    public native void onComplete(OfflineSearchIndex.Error error);

    @Override // com.here.sdk.search.OfflineSearchIndexListener
    public native void onProgress(int i);

    @Override // com.here.sdk.search.OfflineSearchIndexListener
    public native void onStarted(OfflineSearchIndex.Operation operation);

    protected OfflineSearchIndexListenerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.search.OfflineSearchIndexListenerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                OfflineSearchIndexListenerImpl.disposeNativeHandle(j2);
            }
        });
    }
}
