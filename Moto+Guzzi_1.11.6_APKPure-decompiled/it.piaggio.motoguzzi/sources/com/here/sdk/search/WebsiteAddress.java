package com.here.sdk.search;

import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class WebsiteAddress {
    public String address;
    public List<PlaceCategory> categories;

    public WebsiteAddress(String str, List<PlaceCategory> list) {
        this.address = str;
        this.categories = list;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof WebsiteAddress)) {
            return false;
        }
        WebsiteAddress websiteAddress = (WebsiteAddress) obj;
        return Objects.equals(this.address, websiteAddress.address) && Objects.equals(this.categories, websiteAddress.categories);
    }

    public int hashCode() {
        String str = this.address;
        int iHashCode = (217 + (str != null ? str.hashCode() : 0)) * 31;
        List<PlaceCategory> list = this.categories;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }
}
