package com.sap.cec.marketing.ymkt.mobile.tracker.model;

import android.content.Context;
import com.sap.cec.marketing.ymkt.mobile.callback.InteractionCallback;
import com.sap.cec.marketing.ymkt.mobile.configuration.SAPMarketing;
import com.sap.cec.marketing.ymkt.mobile.configuration.model.Configuration;
import com.sap.cec.marketing.ymkt.mobile.interactions.enums.InteractionType;

/* JADX INFO: loaded from: classes4.dex */
public class OfferViewed extends BaseTracker {
    private Configuration configuration = SAPMarketing.getInstance().getConfiguration();
    private Context context;

    public OfferViewed(Context context) {
        this.context = context;
    }

    @Override // com.sap.cec.marketing.ymkt.mobile.tracker.model.BaseTracker
    public void execute(InteractionCallback interactionCallback) {
        this.configuration.getTrackable().execute(this.context, interactionCallback);
    }

    @Override // com.sap.cec.marketing.ymkt.mobile.tracker.model.BaseTracker
    public void execute() {
        execute(null);
    }

    public void setTrackingURL(String str) {
        int iIndexOf;
        if (this.configuration.getSourceSystem().getTracker().getScheme().equalsIgnoreCase("DIRECT")) {
            this.configuration.getTrackable().setUrl(str.concat("?type=" + InteractionType.OfferClicked));
        } else {
            if (!this.configuration.getSourceSystem().getTracker().getScheme().equalsIgnoreCase("MIDDLEWARE") || (iIndexOf = str.indexOf("/sap")) == -1) {
                return;
            }
            this.configuration.getTrackable().setUrl(this.configuration.getSourceSystem().getTracker().getUrl().concat(str.substring(iIndexOf, str.length())).concat("?type=" + InteractionType.OfferClicked));
        }
    }
}
