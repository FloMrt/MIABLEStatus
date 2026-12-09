package com.gigya.android.sdk.network;

import com.gigya.android.sdk.api.GigyaApiResponse;
import com.google.gson.Gson;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class GigyaError extends GigyaResponseModel {
    private String data;
    private String localizedMessage;

    public static class Codes {
        public static final int ERROR_ACCOUNT_PENDING_REGISTRATION = 206001;
        public static final int ERROR_ACCOUNT_PENDING_VERIFICATION = 206002;
        public static final int ERROR_INVALID_JWT = 400006;
        public static final int ERROR_LOGIN_IDENTIFIER_EXISTS = 403043;
        public static final int ERROR_NETWORK = 500026;
        public static final int ERROR_PENDING_PASSWORD_CHANGE = 403100;
        public static final int ERROR_PENDING_TWO_FACTOR_REGISTRATION = 403102;
        public static final int ERROR_PENDING_TWO_FACTOR_VERIFICATION = 403101;
        public static final int ERROR_REQUEST_HAS_EXPIRED = 403002;
        public static final int SUCCESS_ERROR_ACCOUNT_LINKED = 200009;
    }

    public GigyaError(int i, String str) {
        this.errorCode = i;
        this.localizedMessage = str;
        this.callId = null;
    }

    public GigyaError(int i, String str, String str2) {
        this.errorCode = i;
        this.localizedMessage = str;
        this.callId = str2;
    }

    public GigyaError(String str, int i, String str2, String str3) {
        this.data = str;
        this.errorCode = i;
        this.localizedMessage = str2;
        this.callId = str3;
    }

    public static GigyaError generalError() {
        return new GigyaError(400, "General error", "");
    }

    public static GigyaError errorFrom(String str) {
        return new GigyaError(400, str, "");
    }

    public static GigyaError unauthorizedUser() {
        return new GigyaError(403005, "Unauthorized user", "");
    }

    public static GigyaError cancelledOperation() {
        return new GigyaError(200001, "Operation canceled", "");
    }

    public static GigyaError cancelledOperationWith(String str) {
        return new GigyaError(200001, str, "");
    }

    public static GigyaError fromResponse(GigyaApiResponse gigyaApiResponse) {
        return new GigyaError(gigyaApiResponse.asJson(), gigyaApiResponse.getErrorCode(), gigyaApiResponse.getErrorDetails(), gigyaApiResponse.getCallId());
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    public static GigyaError errorFrom(Map<String, Object> map) {
        int iIntValue;
        JSONObject jSONObject = new JSONObject(map);
        Object obj = map.get("errorCode");
        if (obj == null) {
            iIntValue = 400;
        } else if (obj instanceof String) {
            iIntValue = Integer.parseInt((String) obj);
        } else if (obj instanceof Integer) {
            iIntValue = ((Integer) obj).intValue();
        } else {
            iIntValue = 400;
        }
        return new GigyaError(jSONObject.toString(), iIntValue, (String) map.get("errorMessage"), null);
    }

    public String toString() {
        return "<< Gigya error: code: " + this.errorCode + ", message: " + this.localizedMessage + ", callId: " + this.callId;
    }

    @Override // com.gigya.android.sdk.network.GigyaResponseModel
    public int getErrorCode() {
        return this.errorCode;
    }

    public String getLocalizedMessage() {
        return this.localizedMessage;
    }

    @Override // com.gigya.android.sdk.network.GigyaResponseModel
    public String getCallId() {
        return this.callId;
    }

    public String getData() {
        String str = this.data;
        return str != null ? str : new Gson().toJson(this);
    }
}
