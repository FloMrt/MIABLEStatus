package com.here.sdk.routing;

import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class Toll {
    public String countryCode;
    public List<TollFare> fares;
    public List<String> tollSystems;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Toll)) {
            return false;
        }
        Toll toll = (Toll) obj;
        return Objects.equals(this.countryCode, toll.countryCode) && Objects.equals(this.tollSystems, toll.tollSystems) && Objects.equals(this.fares, toll.fares);
    }

    public int hashCode() {
        String str = this.countryCode;
        int iHashCode = (217 + (str != null ? str.hashCode() : 0)) * 31;
        List<String> list = this.tollSystems;
        int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
        List<TollFare> list2 = this.fares;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }
}
