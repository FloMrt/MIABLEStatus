package com.sap.cec.marketing.ymkt.mobile.callback;

import com.sap.cec.marketing.ymkt.mobile.offers.model.OfferContent;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface OfferCallback {
    void onError(String str);

    void onSuccess(List<OfferContent> list);
}
