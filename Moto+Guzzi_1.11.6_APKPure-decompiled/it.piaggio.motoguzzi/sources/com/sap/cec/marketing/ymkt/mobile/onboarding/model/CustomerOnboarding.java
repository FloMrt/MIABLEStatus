package com.sap.cec.marketing.ymkt.mobile.onboarding.model;

import com.sap.cec.marketing.ymkt.mobile.additionalid.model.AdditionalId;
import com.sap.cec.marketing.ymkt.mobile.contact.model.Contact;
import com.sap.cec.marketing.ymkt.mobile.interactions.model.BaseInteraction;
import com.sap.cec.marketing.ymkt.mobile.marketingpermission.model.MarketingPermission;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class CustomerOnboarding {
    private Contact Contact;
    private List<AdditionalId> additionalIds;
    private BaseInteraction appInstalledInteraction;
    private HashMap<String, String> contactAttributes;
    private List<MarketingPermission> marketingPermissions;

    public Contact getContact() {
        return this.Contact;
    }

    public void setContact(Contact contact) {
        this.Contact = contact;
    }

    public BaseInteraction getAppInstalledInteraction() {
        return this.appInstalledInteraction;
    }

    public void setAppInstalledInteraction(BaseInteraction baseInteraction) {
        this.appInstalledInteraction = baseInteraction;
    }

    public HashMap<String, String> getContactAttributes() {
        return this.contactAttributes;
    }

    public void setContactAttributes(HashMap<String, String> map) {
        this.contactAttributes = map;
    }

    public List<MarketingPermission> getMarketingPermissions() {
        return this.marketingPermissions;
    }

    public void setMarketingPermissions(List<MarketingPermission> list) {
        this.marketingPermissions = list;
    }

    public List<AdditionalId> getAdditionalIds() {
        return this.additionalIds;
    }

    public void setAdditionalIds(List<AdditionalId> list) {
        this.additionalIds = list;
    }
}
