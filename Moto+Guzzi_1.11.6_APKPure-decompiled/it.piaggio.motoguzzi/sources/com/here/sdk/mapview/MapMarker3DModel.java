package com.here.sdk.mapview;

import com.here.NativeBase;
import com.here.sdk.core.Color;

/* JADX INFO: loaded from: classes4.dex */
public final class MapMarker3DModel extends NativeBase {
    private native void cacheThisInstance();

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    private static native long make(Mesh mesh);

    private static native long make(Mesh mesh, String str) throws InstantiationException;

    private static native long make(Mesh mesh, String str, Color color) throws InstantiationException;

    private static native long make(String str);

    private static native long make(String str, String str2);

    private static native long make(String str, String str2, Color color);

    public enum InstantiationErrorCode {
        MISSING_TEXTURE_COORDINATES(0);

        public final int value;

        InstantiationErrorCode(int i) {
            this.value = i;
        }
    }

    public static final class InstantiationException extends Exception {
        public final InstantiationErrorCode error;

        public InstantiationException(InstantiationErrorCode instantiationErrorCode) {
            super(instantiationErrorCode.toString());
            this.error = instantiationErrorCode;
        }
    }

    public MapMarker3DModel(String str, String str2, Color color) {
        this(make(str, str2, color), (Object) null);
        cacheThisInstance();
    }

    public MapMarker3DModel(Mesh mesh, String str, Color color) throws InstantiationException {
        this(make(mesh, str, color), (Object) null);
        cacheThisInstance();
    }

    public MapMarker3DModel(String str, String str2) {
        this(make(str, str2), (Object) null);
        cacheThisInstance();
    }

    public MapMarker3DModel(Mesh mesh, String str) throws InstantiationException {
        this(make(mesh, str), (Object) null);
        cacheThisInstance();
    }

    public MapMarker3DModel(String str) {
        this(make(str), (Object) null);
        cacheThisInstance();
    }

    public MapMarker3DModel(Mesh mesh) {
        this(make(mesh), (Object) null);
        cacheThisInstance();
    }

    protected MapMarker3DModel(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.MapMarker3DModel.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                MapMarker3DModel.disposeNativeHandle(j2);
            }
        });
    }
}
