package com.here.sdk.mapview;

import com.here.NativeBase;
import com.here.sdk.core.errors.InstantiationErrorException;

/* JADX INFO: loaded from: classes4.dex */
public final class MapImage extends NativeBase {
    private native void cacheThisInstance();

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    private static native long make(String str, long j, long j2) throws InstantiationErrorException;

    private static native long make(byte[] bArr) throws InstantiationException;

    private static native long make(byte[] bArr, int i, int i2) throws InstantiationException;

    private static native long make(byte[] bArr, ImageFormat imageFormat);

    private static native long make(byte[] bArr, ImageFormat imageFormat, long j, long j2);

    enum InstantiationErrorCode {
        UNKNOWN(1),
        UNSUPPORTED_IMAGE_FORMAT(2),
        INVALID_IMAGE_DIMENSIONS(3),
        EMPTY_FILE_PATH(4),
        EMPTY_IMAGE_DATA(5);

        final int value;

        InstantiationErrorCode(int i) {
            this.value = i;
        }
    }

    static final class InstantiationException extends Exception {
        final InstantiationErrorCode error;

        InstantiationException(InstantiationErrorCode instantiationErrorCode) {
            super(instantiationErrorCode.toString());
            this.error = instantiationErrorCode;
        }
    }

    public MapImage(byte[] bArr, ImageFormat imageFormat) {
        this(make(bArr, imageFormat), (Object) null);
        cacheThisInstance();
    }

    public MapImage(byte[] bArr, ImageFormat imageFormat, long j, long j2) {
        this(make(bArr, imageFormat, j, j2), (Object) null);
        cacheThisInstance();
    }

    MapImage(byte[] bArr) throws InstantiationException {
        this(make(bArr), (Object) null);
        cacheThisInstance();
    }

    MapImage(byte[] bArr, int i, int i2) throws InstantiationException {
        this(make(bArr, i, i2), (Object) null);
        cacheThisInstance();
    }

    public MapImage(String str, long j, long j2) throws InstantiationErrorException {
        this(make(str, j, j2), (Object) null);
        cacheThisInstance();
    }

    protected MapImage(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.MapImage.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                MapImage.disposeNativeHandle(j2);
            }
        });
    }
}
