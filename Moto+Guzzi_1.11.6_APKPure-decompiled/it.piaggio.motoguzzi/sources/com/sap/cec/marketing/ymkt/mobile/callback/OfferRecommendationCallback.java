package com.sap.cec.marketing.ymkt.mobile.callback;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public interface OfferRecommendationCallback {
    void onError(String str);

    void onSuccess(JSONObject jSONObject);
}
