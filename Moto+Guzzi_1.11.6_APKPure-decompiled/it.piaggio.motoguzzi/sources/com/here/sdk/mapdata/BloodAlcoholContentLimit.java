package com.here.sdk.mapdata;

/* JADX INFO: loaded from: classes4.dex */
public final class BloodAlcoholContentLimit {
    public int noviceDriverLimitInPartsPerMillion = 0;
    public int standardDriverLimitInPartsPerMillion = 0;
    public int commercialDriverLimitInPartsPerMillion = 0;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BloodAlcoholContentLimit)) {
            return false;
        }
        BloodAlcoholContentLimit bloodAlcoholContentLimit = (BloodAlcoholContentLimit) obj;
        return this.noviceDriverLimitInPartsPerMillion == bloodAlcoholContentLimit.noviceDriverLimitInPartsPerMillion && this.standardDriverLimitInPartsPerMillion == bloodAlcoholContentLimit.standardDriverLimitInPartsPerMillion && this.commercialDriverLimitInPartsPerMillion == bloodAlcoholContentLimit.commercialDriverLimitInPartsPerMillion;
    }

    public int hashCode() {
        return ((((217 + this.noviceDriverLimitInPartsPerMillion) * 31) + this.standardDriverLimitInPartsPerMillion) * 31) + this.commercialDriverLimitInPartsPerMillion;
    }
}
