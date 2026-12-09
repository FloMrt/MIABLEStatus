package com.here.sdk.core;

import com.here.NativeBase;
import com.here.sdk.core.errors.InstantiationErrorException;
import com.here.sdk.core.threading.TaskHandle;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class PolylineSimplifier extends NativeBase {
    private native void cacheThisInstance();

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    private static native long make() throws InstantiationErrorException;

    public native TaskHandle simplify(List<GeoCoordinates> list, Options options, PolylineSimplificationCallback polylineSimplificationCallback);

    public static final class Options {
        public static final long SIMPLIFICATION_IN_METERS_14_ZOOM_LEVEL = 10;
        public long maxPoints;
        public long simplificationToleranceInMeters;

        public Options() {
            this.maxPoints = 0L;
            this.simplificationToleranceInMeters = 10L;
        }

        public Options(long j, long j2) {
            this.maxPoints = j;
            this.simplificationToleranceInMeters = j2;
        }
    }

    public PolylineSimplifier() throws InstantiationErrorException {
        this(make(), null);
        cacheThisInstance();
    }

    protected PolylineSimplifier(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.core.PolylineSimplifier.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                PolylineSimplifier.disposeNativeHandle(j2);
            }
        });
    }
}
