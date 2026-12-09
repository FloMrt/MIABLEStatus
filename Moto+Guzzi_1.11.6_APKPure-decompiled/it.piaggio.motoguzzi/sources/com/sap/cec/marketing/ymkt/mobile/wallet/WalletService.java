package com.sap.cec.marketing.ymkt.mobile.wallet;

import android.content.Context;
import com.sap.cec.marketing.ymkt.mobile.callback.WalletCallback;
import com.sap.cec.marketing.ymkt.mobile.configuration.SAPMarketing;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class WalletService {
    public String jwt;

    public static void fetchJWT(Context context, String str, String str2, final WalletCallback walletCallback) {
        SAPMarketing.getInstance().getConfiguration().getRestClient().fetchJWT(context, str, str2, new WalletCallback() { // from class: com.sap.cec.marketing.ymkt.mobile.wallet.WalletService.1
            @Override // com.sap.cec.marketing.ymkt.mobile.callback.WalletCallback
            public void onSuccess(JSONObject jSONObject) {
                walletCallback.onSuccess(jSONObject);
            }

            @Override // com.sap.cec.marketing.ymkt.mobile.callback.WalletCallback
            public void onError(String str3) {
                walletCallback.onError(str3);
            }
        });
    }
}
