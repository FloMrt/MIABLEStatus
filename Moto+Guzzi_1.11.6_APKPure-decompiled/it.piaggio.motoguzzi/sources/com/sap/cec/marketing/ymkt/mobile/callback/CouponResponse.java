package com.sap.cec.marketing.ymkt.mobile.callback;

import com.sap.cec.marketing.ymkt.mobile.offers.model.CouponModel;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface CouponResponse {
    void onError(String str);

    void onSuccess(List<CouponModel> list);
}
