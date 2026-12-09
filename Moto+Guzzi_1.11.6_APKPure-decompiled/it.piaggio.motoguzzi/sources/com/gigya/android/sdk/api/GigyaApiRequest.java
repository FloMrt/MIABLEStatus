package com.gigya.android.sdk.api;

import com.gigya.android.sdk.network.adapter.RestAdapter;
import java.util.HashMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes3.dex */
public class GigyaApiRequest {
    private String api;
    private HashMap<String, String> headers;
    private boolean isAnonymous = false;
    private RestAdapter.HttpMethod method;
    private TreeMap<String, Object> params;

    public GigyaApiRequest(RestAdapter.HttpMethod httpMethod, String str, TreeMap<String, Object> treeMap) {
        this.method = httpMethod;
        this.api = str;
        this.params = treeMap;
    }

    public GigyaApiRequest(RestAdapter.HttpMethod httpMethod, String str, TreeMap<String, Object> treeMap, HashMap<String, String> map) {
        this.method = httpMethod;
        this.api = str;
        this.params = treeMap;
        this.headers = map;
    }

    public RestAdapter.HttpMethod getMethod() {
        return this.method;
    }

    public boolean isAnonymous() {
        return this.isAnonymous;
    }

    public void setAnonymous(boolean z) {
        this.isAnonymous = z;
    }

    public String getTag() {
        return this.api;
    }

    public String getApi() {
        return this.api;
    }

    public TreeMap<String, Object> getParams() {
        return this.params;
    }

    public HashMap<String, String> getHeaders() {
        return this.headers;
    }
}
