package com.here.sdk.mapview.datasource;

import com.here.NativeBase;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class PointDataSource extends NativeBase {

    @FunctionalInterface
    public interface PointDataProcessor {
        boolean process(PointDataAccessor pointDataAccessor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public native void add(PointData pointData);

    public native void add(List<PointData> list);

    public native void destroy();

    public native void forEach(PointDataProcessor pointDataProcessor);

    public native void removeAll();

    public native void removeIf(PointDataProcessor pointDataProcessor);

    static class PointDataProcessorImpl extends NativeBase implements PointDataProcessor {
        /* JADX INFO: Access modifiers changed from: private */
        public static native void disposeNativeHandle(long j);

        @Override // com.here.sdk.mapview.datasource.PointDataSource.PointDataProcessor
        public native boolean process(PointDataAccessor pointDataAccessor);

        protected PointDataProcessorImpl(long j, Object obj) {
            super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.datasource.PointDataSource.PointDataProcessorImpl.1
                @Override // com.here.NativeBase.Disposer
                public void disposeNative(long j2) {
                    PointDataProcessorImpl.disposeNativeHandle(j2);
                }
            });
        }
    }

    protected PointDataSource(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.datasource.PointDataSource.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                PointDataSource.disposeNativeHandle(j2);
            }
        });
    }
}
