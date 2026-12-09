package com.here.sdk.search;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class EVChargingPoolDetails {
    public Boolean evChargingOnSite = null;
    public String evNetwork = null;
    public String ownerInformation = null;
    public Boolean reservable = null;
    public Long totalNumberOfStations = null;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EVChargingPoolDetails)) {
            return false;
        }
        EVChargingPoolDetails eVChargingPoolDetails = (EVChargingPoolDetails) obj;
        return Objects.equals(this.evChargingOnSite, eVChargingPoolDetails.evChargingOnSite) && Objects.equals(this.evNetwork, eVChargingPoolDetails.evNetwork) && Objects.equals(this.ownerInformation, eVChargingPoolDetails.ownerInformation) && Objects.equals(this.reservable, eVChargingPoolDetails.reservable) && Objects.equals(this.totalNumberOfStations, eVChargingPoolDetails.totalNumberOfStations);
    }

    public int hashCode() {
        Boolean bool = this.evChargingOnSite;
        int iHashCode = (217 + (bool != null ? bool.hashCode() : 0)) * 31;
        String str = this.evNetwork;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.ownerInformation;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Boolean bool2 = this.reservable;
        int iHashCode4 = (iHashCode3 + (bool2 != null ? bool2.hashCode() : 0)) * 31;
        Long l = this.totalNumberOfStations;
        return iHashCode4 + (l != null ? l.hashCode() : 0);
    }
}
