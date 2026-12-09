package com.gigya.android.sdk.auth;

/* JADX INFO: loaded from: classes3.dex */
public class FidoApiService {

    public enum FidoApiServiceCodes {
        REQUEST_CODE_INVALID(-1),
        REQUEST_CODE_REGISTER(1),
        REQUEST_CODE_SIGN(2);

        private final int code;

        FidoApiServiceCodes(int i) {
            this.code = i;
        }

        public int code() {
            return this.code;
        }
    }
}
