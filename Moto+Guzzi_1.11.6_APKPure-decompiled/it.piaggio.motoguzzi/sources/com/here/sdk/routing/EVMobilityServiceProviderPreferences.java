package com.here.sdk.routing;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class EVMobilityServiceProviderPreferences {
    public List<String> high = new ArrayList();
    public List<String> medium = new ArrayList();
    public List<String> low = new ArrayList();

    @Deprecated
    public List<String> exclude = new ArrayList();

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EVMobilityServiceProviderPreferences)) {
            return false;
        }
        EVMobilityServiceProviderPreferences eVMobilityServiceProviderPreferences = (EVMobilityServiceProviderPreferences) obj;
        return Objects.equals(this.high, eVMobilityServiceProviderPreferences.high) && Objects.equals(this.medium, eVMobilityServiceProviderPreferences.medium) && Objects.equals(this.low, eVMobilityServiceProviderPreferences.low) && Objects.equals(this.exclude, eVMobilityServiceProviderPreferences.exclude);
    }

    public int hashCode() {
        List<String> list = this.high;
        int iHashCode = (217 + (list != null ? list.hashCode() : 0)) * 31;
        List<String> list2 = this.medium;
        int iHashCode2 = (iHashCode + (list2 != null ? list2.hashCode() : 0)) * 31;
        List<String> list3 = this.low;
        int iHashCode3 = (iHashCode2 + (list3 != null ? list3.hashCode() : 0)) * 31;
        List<String> list4 = this.exclude;
        return iHashCode3 + (list4 != null ? list4.hashCode() : 0);
    }
}
