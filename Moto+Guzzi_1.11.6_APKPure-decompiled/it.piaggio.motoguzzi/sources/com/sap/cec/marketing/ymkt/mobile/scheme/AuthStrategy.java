package com.sap.cec.marketing.ymkt.mobile.scheme;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public interface AuthStrategy {
    String getAuthenticationToken();

    Map<String, String> getHeaders();
}
