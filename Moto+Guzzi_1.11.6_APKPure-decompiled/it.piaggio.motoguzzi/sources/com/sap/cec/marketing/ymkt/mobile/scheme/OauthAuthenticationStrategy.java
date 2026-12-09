package com.sap.cec.marketing.ymkt.mobile.scheme;

import com.sap.cec.marketing.ymkt.mobile.configuration.model.Configuration;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class OauthAuthenticationStrategy implements AuthStrategy {
    private String clientId;
    private String clientSecret;
    private Configuration configuration;
    private String[] scopes;

    @Override // com.sap.cec.marketing.ymkt.mobile.scheme.AuthStrategy
    public String getAuthenticationToken() {
        return null;
    }

    @Override // com.sap.cec.marketing.ymkt.mobile.scheme.AuthStrategy
    public Map<String, String> getHeaders() {
        return null;
    }

    public OauthAuthenticationStrategy(Configuration configuration) {
        this.configuration = configuration;
    }

    public String getClientId() {
        return this.clientId;
    }

    public void setClientId(String str) {
        this.clientId = str;
    }

    public String getClientSecret() {
        return this.clientSecret;
    }

    public void setClientSecret(String str) {
        this.clientSecret = str;
    }

    public String[] getScopes() {
        return this.scopes;
    }

    public void setScopes(String[] strArr) {
        this.scopes = strArr;
    }
}
