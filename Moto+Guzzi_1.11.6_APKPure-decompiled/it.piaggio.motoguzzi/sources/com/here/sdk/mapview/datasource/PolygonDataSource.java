package com.here.sdk.mapview.datasource;

import com.here.NativeBase;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class PolygonDataSource extends NativeBase {

    @FunctionalInterface
    public interface PolygonDataProcessor {
        boolean process(PolygonDataAccessor polygonDataAccessor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public native void add(PolygonData polygonData);

    public native void add(List<PolygonData> list);

    public native void destroy();

    public native void forEach(PolygonDataProcessor polygonDataProcessor);

    public native void removeAll();

    public native void removeIf(PolygonDataProcessor polygonDataProcessor);

    static class PolygonDataProcessorImpl extends NativeBase implements PolygonDataProcessor {
        /* JADX INFO: Access modifiers changed from: private */
        public static native void disposeNativeHandle(long j);

        @Override // com.here.sdk.mapview.datasource.PolygonDataSource.PolygonDataProcessor
        public native boolean process(PolygonDataAccessor polygonDataAccessor);

        protected PolygonDataProcessorImpl(long j, Object obj) {
            super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.datasource.PolygonDataSource.PolygonDataProcessorImpl.1
                @Override // com.here.NativeBase.Disposer
                public void disposeNative(long j2) {
                    PolygonDataProcessorImpl.disposeNativeHandle(j2);
                }
            });
        }
    }

    protected PolygonDataSource(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.datasource.PolygonDataSource.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                PolygonDataSource.disposeNativeHandle(j2);
            }
        });
    }
}
