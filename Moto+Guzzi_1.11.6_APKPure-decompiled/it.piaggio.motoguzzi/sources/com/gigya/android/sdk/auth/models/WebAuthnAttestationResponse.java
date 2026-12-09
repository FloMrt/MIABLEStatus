package com.gigya.android.sdk.auth.models;

import com.google.gson.Gson;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class WebAuthnAttestationResponse {
    public String attestationObjectBase64;
    public String clientDataJSONBase64;
    private final Gson gson = new Gson();
    public String idBase64;
    public String rawIdBase64;

    public WebAuthnAttestationResponse(String str, String str2, String str3, String str4) {
        this.clientDataJSONBase64 = str;
        this.attestationObjectBase64 = str2;
        this.idBase64 = str3;
        this.rawIdBase64 = str4;
    }

    public Map<String, String> getResponse() {
        HashMap map = new HashMap();
        map.put("attestationObject", this.attestationObjectBase64);
        map.put("clientDataJSON", this.clientDataJSONBase64);
        return map;
    }

    public String getAttestation() {
        HashMap map = new HashMap();
        map.put("id", this.idBase64);
        map.put("rawId", this.rawIdBase64);
        map.put("type", "public-key");
        map.put("response", getResponse());
        return this.gson.toJson(map);
    }
}
