package com.gigya.android.sdk.auth.models;

import com.google.gson.GsonBuilder;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class WebAuthnAssertionResponse {
    public String authenticatorDataBase64;
    public String clientDataJSONBase64;
    public String idBase64;
    public String rawIdBase64;
    public String signatureBase64;
    public Object userHandleBase64;

    public WebAuthnAssertionResponse(Object obj, String str, String str2, String str3, String str4, String str5) {
        this.userHandleBase64 = obj;
        this.clientDataJSONBase64 = str;
        this.authenticatorDataBase64 = str2;
        this.signatureBase64 = str3;
        this.idBase64 = str4;
        this.rawIdBase64 = str5;
    }

    private Map<String, Object> getResponse() {
        HashMap map = new HashMap();
        map.put("authenticatorData", this.authenticatorDataBase64);
        map.put("clientDataJSON", this.clientDataJSONBase64);
        map.put("signature", this.signatureBase64);
        map.put("userHandle", this.userHandleBase64);
        return map;
    }

    public String getAssertion() {
        HashMap map = new HashMap();
        map.put("id", this.idBase64);
        map.put("rawId", this.rawIdBase64);
        map.put("type", "public-key");
        map.put("response", getResponse());
        return new GsonBuilder().serializeNulls().create().toJson(map);
    }
}
