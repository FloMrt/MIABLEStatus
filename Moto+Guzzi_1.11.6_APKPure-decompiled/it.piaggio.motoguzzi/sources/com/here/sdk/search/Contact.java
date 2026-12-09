package com.here.sdk.search;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class Contact {
    public List<EmailAddress> emails;
    public List<LandlinePhone> landlinePhones;
    public List<MobilePhone> mobilePhones;
    public List<WebsiteAddress> websites;

    public Contact() {
        this.landlinePhones = new ArrayList();
        this.mobilePhones = new ArrayList();
        this.emails = new ArrayList();
        this.websites = new ArrayList();
    }

    public Contact(List<LandlinePhone> list, List<MobilePhone> list2, List<EmailAddress> list3, List<WebsiteAddress> list4) {
        this.landlinePhones = list;
        this.mobilePhones = list2;
        this.emails = list3;
        this.websites = list4;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Contact)) {
            return false;
        }
        Contact contact = (Contact) obj;
        return Objects.equals(this.landlinePhones, contact.landlinePhones) && Objects.equals(this.mobilePhones, contact.mobilePhones) && Objects.equals(this.emails, contact.emails) && Objects.equals(this.websites, contact.websites);
    }

    public int hashCode() {
        List<LandlinePhone> list = this.landlinePhones;
        int iHashCode = (217 + (list != null ? list.hashCode() : 0)) * 31;
        List<MobilePhone> list2 = this.mobilePhones;
        int iHashCode2 = (iHashCode + (list2 != null ? list2.hashCode() : 0)) * 31;
        List<EmailAddress> list3 = this.emails;
        int iHashCode3 = (iHashCode2 + (list3 != null ? list3.hashCode() : 0)) * 31;
        List<WebsiteAddress> list4 = this.websites;
        return iHashCode3 + (list4 != null ? list4.hashCode() : 0);
    }
}
