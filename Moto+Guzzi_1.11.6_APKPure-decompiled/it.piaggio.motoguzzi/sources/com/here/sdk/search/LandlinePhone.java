package com.here.sdk.search;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class LandlinePhone {
    public List<PlaceCategory> categories;
    public String phoneNumber;

    public LandlinePhone() {
        this.phoneNumber = "";
        this.categories = new ArrayList();
    }

    public LandlinePhone(String str, List<PlaceCategory> list) {
        this.phoneNumber = str;
        this.categories = list;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LandlinePhone)) {
            return false;
        }
        LandlinePhone landlinePhone = (LandlinePhone) obj;
        return Objects.equals(this.phoneNumber, landlinePhone.phoneNumber) && Objects.equals(this.categories, landlinePhone.categories);
    }

    public int hashCode() {
        String str = this.phoneNumber;
        int iHashCode = (217 + (str != null ? str.hashCode() : 0)) * 31;
        List<PlaceCategory> list = this.categories;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }
}
