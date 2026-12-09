package com.here.sdk.mapview.datasource;

import com.here.NativeBase;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class LineDataSource extends NativeBase {

    @FunctionalInterface
    public interface LineDataProcessor {
        boolean process(LineDataAccessor lineDataAccessor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public native void add(LineData lineData);

    public native void add(List<LineData> list);

    public native void destroy();

    public native void forEach(LineDataProcessor lineDataProcessor);

    public native void removeAll();

    public native void removeIf(LineDataProcessor lineDataProcessor);

    static class LineDataProcessorImpl extends NativeBase implements LineDataProcessor {
        /* JADX INFO: Access modifiers changed from: private */
        public static native void disposeNativeHandle(long j);

        @Override // com.here.sdk.mapview.datasource.LineDataSource.LineDataProcessor
        public native boolean process(LineDataAccessor lineDataAccessor);

        protected LineDataProcessorImpl(long j, Object obj) {
            super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.datasource.LineDataSource.LineDataProcessorImpl.1
                @Override // com.here.NativeBase.Disposer
                public void disposeNative(long j2) {
                    LineDataProcessorImpl.disposeNativeHandle(j2);
                }
            });
        }
    }

    protected LineDataSource(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.datasource.LineDataSource.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                LineDataSource.disposeNativeHandle(j2);
            }
        });
    }
}
