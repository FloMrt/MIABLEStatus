package com.here.sdk.electronichorizon;

import com.here.NativeBase;
import com.here.sdk.core.engine.SDKNativeEngine;
import com.here.sdk.core.errors.InstantiationErrorException;
import com.here.sdk.mapdata.OCMSegmentId;
import com.here.sdk.mapdata.SegmentDataLoaderOptions;

/* JADX INFO: loaded from: classes4.dex */
public final class ElectronicHorizonDataLoader extends NativeBase {
    private native void cacheThisInstance();

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    private static native long make(SDKNativeEngine sDKNativeEngine, SegmentDataLoaderOptions segmentDataLoaderOptions, int i) throws InstantiationErrorException;

    public native ElectronicHorizonDataLoaderResult getSegment(OCMSegmentId oCMSegmentId);

    public native void loadData(ElectronicHorizonUpdate electronicHorizonUpdate);

    public ElectronicHorizonDataLoader(SDKNativeEngine sDKNativeEngine, SegmentDataLoaderOptions segmentDataLoaderOptions, int i) throws InstantiationErrorException {
        this(make(sDKNativeEngine, segmentDataLoaderOptions, i), null);
        cacheThisInstance();
    }

    protected ElectronicHorizonDataLoader(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.electronichorizon.ElectronicHorizonDataLoader.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                ElectronicHorizonDataLoader.disposeNativeHandle(j2);
            }
        });
    }
}
