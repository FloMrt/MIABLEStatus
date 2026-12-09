package com.sap.cec.marketing.ymkt.mobile.scheme;

import android.util.Log;
import com.sap.cec.marketing.ymkt.mobile.configuration.model.Configuration;
import com.sap.cec.marketing.ymkt.mobile.responsehandler.ResponseHandler;
import com.sap.cec.marketing.ymkt.mobile.util.Misc;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class CSRFAuthenticationStrategy implements AuthStrategy {
    private Configuration configuration;
    private ResponseHandler responseHandler;

    public CSRFAuthenticationStrategy(Configuration configuration) {
        this.configuration = configuration;
    }

    @Override // com.sap.cec.marketing.ymkt.mobile.scheme.AuthStrategy
    public String getAuthenticationToken() {
        String str = new String();
        ResponseHandler responseHandlerFetchCSRFToken = this.configuration.getTokenClient().fetchCSRFToken(this.configuration);
        this.responseHandler = responseHandlerFetchCSRFToken;
        if (responseHandlerFetchCSRFToken.getResponseStatus() == 200) {
            String str2 = this.responseHandler.getResponseHeaders().get("x-csrf-token");
            Log.d("CSRFToken", "CSRF Token Retrieval Successful");
            return str2;
        }
        Log.d("CSRFToken", "CSRF Token Retrieval Failed");
        return str;
    }

    public String getCookie() {
        if (this.responseHandler.getResponseStatus() == 200) {
            return this.responseHandler.getResponseHeaders().get("set-cookie");
        }
        return null;
    }

    @Override // com.sap.cec.marketing.ymkt.mobile.scheme.AuthStrategy
    public Map<String, String> getHeaders() {
        HashMap map = new HashMap();
        map.put("Accept", "application/json");
        map.put("Content-Type", "application/json");
        map.put("x-csrf-token", getAuthenticationToken());
        map.put("Authorization", "Basic " + Misc.getAuthenticationToken(this.configuration.getSourceSystem().getAuth().getUsername(), this.configuration.getSourceSystem().getAuth().getPassword()));
        map.put("Cookie", getCookie());
        Misc.addHeaders(map, this.configuration);
        return map;
    }
}
