package com.here.sdk.mapdata;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class PreTripPlanning {
    public boolean isWarningTriangleRequired = false;
    public boolean isFirstAidKitRequired = false;
    public boolean isSafetyVestRequired = false;
    public boolean areSpareLightBulbsRequired = false;
    public boolean isAlcoholTesterRequired = false;
    public boolean isFireExtinguisherRequired = false;
    public boolean isTowRopeRequired = false;
    public boolean areWinterTiresRequired = false;
    public String winterSeasonPeriod = null;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PreTripPlanning)) {
            return false;
        }
        PreTripPlanning preTripPlanning = (PreTripPlanning) obj;
        return this.isWarningTriangleRequired == preTripPlanning.isWarningTriangleRequired && this.isFirstAidKitRequired == preTripPlanning.isFirstAidKitRequired && this.isSafetyVestRequired == preTripPlanning.isSafetyVestRequired && this.areSpareLightBulbsRequired == preTripPlanning.areSpareLightBulbsRequired && this.isAlcoholTesterRequired == preTripPlanning.isAlcoholTesterRequired && this.isFireExtinguisherRequired == preTripPlanning.isFireExtinguisherRequired && this.isTowRopeRequired == preTripPlanning.isTowRopeRequired && this.areWinterTiresRequired == preTripPlanning.areWinterTiresRequired && Objects.equals(this.winterSeasonPeriod, preTripPlanning.winterSeasonPeriod);
    }

    public int hashCode() {
        int i = (((((((((((((((217 + (this.isWarningTriangleRequired ? 79 : 97)) * 31) + (this.isFirstAidKitRequired ? 79 : 97)) * 31) + (this.isSafetyVestRequired ? 79 : 97)) * 31) + (this.areSpareLightBulbsRequired ? 79 : 97)) * 31) + (this.isAlcoholTesterRequired ? 79 : 97)) * 31) + (this.isFireExtinguisherRequired ? 79 : 97)) * 31) + (this.isTowRopeRequired ? 79 : 97)) * 31) + (this.areWinterTiresRequired ? 79 : 97)) * 31;
        String str = this.winterSeasonPeriod;
        return i + (str != null ? str.hashCode() : 0);
    }
}
