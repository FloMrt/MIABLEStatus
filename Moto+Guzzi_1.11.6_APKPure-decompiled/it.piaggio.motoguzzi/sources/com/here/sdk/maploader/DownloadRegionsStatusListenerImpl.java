package com.here.sdk.maploader;

import com.here.NativeBase;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
class DownloadRegionsStatusListenerImpl extends NativeBase implements DownloadRegionsStatusListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.maploader.DownloadRegionsStatusListener
    public native void onDownloadRegionsComplete(MapLoaderError mapLoaderError, List<RegionId> list);

    @Override // com.here.sdk.maploader.DownloadRegionsStatusListener
    public native void onPause(MapLoaderError mapLoaderError);

    @Override // com.here.sdk.maploader.DownloadRegionsStatusListener
    public native void onProgress(RegionId regionId, int i);

    @Override // com.here.sdk.maploader.DownloadRegionsStatusListener
    public native void onResume();

    protected DownloadRegionsStatusListenerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.maploader.DownloadRegionsStatusListenerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                DownloadRegionsStatusListenerImpl.disposeNativeHandle(j2);
            }
        });
    }
}
