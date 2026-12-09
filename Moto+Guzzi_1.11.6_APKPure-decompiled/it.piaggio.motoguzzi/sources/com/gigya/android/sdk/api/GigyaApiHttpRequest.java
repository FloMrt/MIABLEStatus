package com.gigya.android.sdk.api;

import com.gigya.android.sdk.network.adapter.RestAdapter;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class GigyaApiHttpRequest {
    private String encodedParams;
    private HashMap<String, String> headers;
    private RestAdapter.HttpMethod httpMethod;
    private String url;

    GigyaApiHttpRequest(RestAdapter.HttpMethod httpMethod, String str, String str2) {
        this.httpMethod = httpMethod;
        this.url = str;
        this.encodedParams = str2;
    }

    GigyaApiHttpRequest(RestAdapter.HttpMethod httpMethod, String str, String str2, HashMap<String, String> map) {
        this.httpMethod = httpMethod;
        this.url = str;
        this.encodedParams = str2;
        this.headers = map;
    }

    public RestAdapter.HttpMethod getHttpMethod() {
        return this.httpMethod;
    }

    public String getUrl() {
        return this.url;
    }

    public String getEncodedParams() {
        return this.encodedParams;
    }

    public HashMap<String, String> getHeaders() {
        return this.headers;
    }
}
