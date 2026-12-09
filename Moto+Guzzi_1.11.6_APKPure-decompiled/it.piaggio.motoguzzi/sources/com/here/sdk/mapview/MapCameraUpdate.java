package com.here.sdk.mapview;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
public final class MapCameraUpdate extends NativeBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public enum InstantiationErrorCode {
        EMPTY_COMPOSITE_CAMERA_UPDATE_LIST(1);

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

    protected MapCameraUpdate(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.MapCameraUpdate.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                MapCameraUpdate.disposeNativeHandle(j2);
            }
        });
    }
}
