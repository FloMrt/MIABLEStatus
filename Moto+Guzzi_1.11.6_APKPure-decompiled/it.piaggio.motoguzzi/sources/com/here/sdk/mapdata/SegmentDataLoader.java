package com.here.sdk.mapdata;

import com.here.NativeBase;
import com.here.sdk.core.GeoCoordinates;
import com.here.sdk.core.engine.SDKNativeEngine;
import com.here.sdk.core.errors.InstantiationErrorException;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class SegmentDataLoader extends NativeBase {
    private native void cacheThisInstance();

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    private static native long make() throws InstantiationErrorException;

    private static native long make(SDKNativeEngine sDKNativeEngine) throws InstantiationErrorException;

    public native List<OCMSegmentId> getSegmentsAroundCoordinates(GeoCoordinates geoCoordinates, double d) throws MapDataLoaderException;

    public native SegmentData loadData(OCMSegmentId oCMSegmentId, SegmentDataLoaderOptions segmentDataLoaderOptions) throws MapDataLoaderException;

    public native SegmentData loadDirectedSegmentData(DirectedOCMSegmentId directedOCMSegmentId, SegmentDataLoaderOptions segmentDataLoaderOptions) throws MapDataLoaderException;

    public SegmentDataLoader() throws InstantiationErrorException {
        this(make(), null);
        cacheThisInstance();
    }

    public SegmentDataLoader(SDKNativeEngine sDKNativeEngine) throws InstantiationErrorException {
        this(make(sDKNativeEngine), null);
        cacheThisInstance();
    }

    protected SegmentDataLoader(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapdata.SegmentDataLoader.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                SegmentDataLoader.disposeNativeHandle(j2);
            }
        });
    }
}
