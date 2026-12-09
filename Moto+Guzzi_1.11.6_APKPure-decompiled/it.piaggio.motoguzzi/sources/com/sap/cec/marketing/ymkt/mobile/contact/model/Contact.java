package com.sap.cec.marketing.ymkt.mobile.contact.model;

/* JADX INFO: loaded from: classes4.dex */
public class Contact {
    private String ContactID;
    private String ContactOrigin;
    private boolean IsConsumer;
    private String OriginDataLastChgUTCDateTime;

    public String getContactID() {
        return this.ContactID;
    }

    public Contact setContactID(String str) {
        this.ContactID = str;
        return this;
    }

    public String getContactOrigin() {
        return this.ContactOrigin;
    }

    public Contact setContactOrigin(String str) {
        this.ContactOrigin = str;
        return this;
    }

    public String getOriginDataLastChgUTCDateTime() {
        return this.OriginDataLastChgUTCDateTime;
    }

    public Contact setOriginDataLastChgUTCDateTime(String str) {
        this.OriginDataLastChgUTCDateTime = str;
        return this;
    }

    public boolean isConsumer() {
        return this.IsConsumer;
    }

    public Contact setConsumer(boolean z) {
        this.IsConsumer = z;
        return this;
    }
}
