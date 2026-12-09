package com.sap.cec.marketing.ymkt.mobile.interactions.model;

import com.sap.cec.marketing.ymkt.mobile.interactions.enums.InteractionType;

/* JADX INFO: loaded from: classes4.dex */
public class AppInstalledInteraction extends BaseInteraction implements InboundInteraction {
    public AppInstalledInteraction(String str, String str2, String str3) {
        super("MOBILE_APP", str, str2, str3, String.valueOf(InteractionType.AppInstalled));
    }
}
