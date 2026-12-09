package com.sap.cec.marketing.ymkt.mobile.responsehandler;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class ResponseHandler {
    private String responseBody = new String("");
    private Map<String, String> responseHeaders = new HashMap();
    private int responseStatus;

    public Map<String, String> getResponseHeaders() {
        return this.responseHeaders;
    }

    public void setResponseHeaders(Map<String, String> map) {
        this.responseHeaders = map;
    }

    public int getResponseStatus() {
        return this.responseStatus;
    }

    public void setResponseStatus(int i) {
        this.responseStatus = i;
    }

    public String getResponseBody() {
        return this.responseBody;
    }

    public void setResponseBody(String str) {
        this.responseBody = str;
    }

    public String toString() {
        int responseStatus = getResponseStatus();
        getResponseHeaders();
        return "Response Status :" + responseStatus + "\n, ResponseHeaders : " + getResponseHeaders().toString() + "\nResponseBody :" + getResponseBody();
    }
}
