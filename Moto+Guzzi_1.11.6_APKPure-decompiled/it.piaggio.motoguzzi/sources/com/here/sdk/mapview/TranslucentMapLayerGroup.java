package com.here.sdk.mapview;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
public final class TranslucentMapLayerGroup extends NativeBase {
    private native void cacheThisInstance();

    private static native long create(String str, HereMap hereMap) throws InstantiationException;

    private static native long create(String str, HereMap hereMap, MapLayerPriority mapLayerPriority) throws InstantiationException;

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public native void destroy();

    public native void setPriority(MapLayerPriority mapLayerPriority);

    public enum ErrorCode {
        INVALID_PARAMETER(1);

        public final int value;

        ErrorCode(int i) {
            this.value = i;
        }
    }

    public static final class InstantiationException extends Exception {
        public final ErrorDetails error;

        public InstantiationException(ErrorDetails errorDetails) {
            super(errorDetails.toString());
            this.error = errorDetails;
        }
    }

    public static final class ErrorDetails {
        public ErrorCode errorCode;
        public String errorDescription;

        public ErrorDetails(ErrorCode errorCode, String str) {
            this.errorCode = errorCode;
            this.errorDescription = str;
        }
    }

    public TranslucentMapLayerGroup(String str, HereMap hereMap) throws InstantiationException {
        this(create(str, hereMap), (Object) null);
        cacheThisInstance();
    }

    public TranslucentMapLayerGroup(String str, HereMap hereMap, MapLayerPriority mapLayerPriority) throws InstantiationException {
        this(create(str, hereMap, mapLayerPriority), (Object) null);
        cacheThisInstance();
    }

    protected TranslucentMapLayerGroup(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.TranslucentMapLayerGroup.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                TranslucentMapLayerGroup.disposeNativeHandle(j2);
            }
        });
    }
}
