package com.here.sdk.search;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class PlaceFoodType {
    public String id;
    public String name = null;
    public boolean primary = false;

    public PlaceFoodType(String str) {
        this.id = str;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PlaceFoodType)) {
            return false;
        }
        PlaceFoodType placeFoodType = (PlaceFoodType) obj;
        return Objects.equals(this.id, placeFoodType.id) && Objects.equals(this.name, placeFoodType.name) && this.primary == placeFoodType.primary;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (217 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.name;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.primary ? 79 : 97);
    }
}
