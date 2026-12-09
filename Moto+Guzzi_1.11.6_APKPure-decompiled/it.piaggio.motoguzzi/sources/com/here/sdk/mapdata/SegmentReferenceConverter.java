package com.here.sdk.mapdata;

import com.here.NativeBase;
import com.here.sdk.core.engine.SDKNativeEngine;
import com.here.sdk.core.errors.InstantiationErrorException;
import com.here.sdk.routing.SegmentReference;

/* JADX INFO: loaded from: classes4.dex */
public final class SegmentReferenceConverter extends NativeBase {
    private native void cacheThisInstance();

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    private static native long make(SDKNativeEngine sDKNativeEngine) throws InstantiationErrorException;

    public native DirectedOCMSegmentId getOCMSegmentId(SegmentReference segmentReference);

    public SegmentReferenceConverter(SDKNativeEngine sDKNativeEngine) throws InstantiationErrorException {
        this(make(sDKNativeEngine), null);
        cacheThisInstance();
    }

    protected SegmentReferenceConverter(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapdata.SegmentReferenceConverter.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                SegmentReferenceConverter.disposeNativeHandle(j2);
            }
        });
    }
}
