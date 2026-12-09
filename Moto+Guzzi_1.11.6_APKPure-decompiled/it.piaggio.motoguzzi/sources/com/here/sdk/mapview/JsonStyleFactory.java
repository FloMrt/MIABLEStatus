package com.here.sdk.mapview;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
public final class JsonStyleFactory extends NativeBase {
    public static native Style createFromString(String str) throws InstantiationException;

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public enum InstantiationErrorCode {
        MALFORMED_JSON_CONTENT(1),
        INVALID_JSON_STYLE_SYNTAX(2);

        public final int value;

        InstantiationErrorCode(int i) {
            this.value = i;
        }
    }

    public static final class InstantiationException extends Exception {
        public final InstantiationErrorDetails error;

        public InstantiationException(InstantiationErrorDetails instantiationErrorDetails) {
            super(instantiationErrorDetails.toString());
            this.error = instantiationErrorDetails;
        }
    }

    public static final class InstantiationErrorDetails {
        public InstantiationErrorCode errorCode;
        public String errorDescription;

        public InstantiationErrorDetails(InstantiationErrorCode instantiationErrorCode, String str) {
            this.errorCode = instantiationErrorCode;
            this.errorDescription = str;
        }
    }

    protected JsonStyleFactory(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.JsonStyleFactory.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                JsonStyleFactory.disposeNativeHandle(j2);
            }
        });
    }
}
