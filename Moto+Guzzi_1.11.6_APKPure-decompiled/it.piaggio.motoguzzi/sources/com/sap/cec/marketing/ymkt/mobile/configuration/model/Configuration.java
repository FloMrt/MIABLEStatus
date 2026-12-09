package com.sap.cec.marketing.ymkt.mobile.configuration.model;

import com.sap.cec.marketing.ymkt.mobile.client.RestClient;
import com.sap.cec.marketing.ymkt.mobile.client.TokenClient;
import com.sap.cec.marketing.ymkt.mobile.client.YmktHttpClient;
import com.sap.cec.marketing.ymkt.mobile.tracker.Trackable;

/* JADX INFO: loaded from: classes4.dex */
public class Configuration {
    private YmktHttpClient httpClient;
    private RestClient restClient;
    private SourceSystem sourceSystem;
    private TokenClient tokenClient;
    private Trackable trackable;

    public SourceSystem getSourceSystem() {
        return this.sourceSystem;
    }

    public void setSourceSystem(SourceSystem sourceSystem) {
        this.sourceSystem = sourceSystem;
    }

    public TokenClient getTokenClient() {
        return this.tokenClient;
    }

    public void setTokenClient(TokenClient tokenClient) {
        this.tokenClient = tokenClient;
    }

    public RestClient getRestClient() {
        return this.restClient;
    }

    public void setRestClient(RestClient restClient) {
        this.restClient = restClient;
    }

    public YmktHttpClient getHttpClient() {
        return this.httpClient;
    }

    public void setHttpClient(YmktHttpClient ymktHttpClient) {
        this.httpClient = ymktHttpClient;
    }

    public Trackable getTrackable() {
        return this.trackable;
    }

    public void setTrackable(Trackable trackable) {
        this.trackable = trackable;
    }

    public String toString() {
        return "Source System : " + getSourceSystem().toString();
    }
}
