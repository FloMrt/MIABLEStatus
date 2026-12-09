package com.here.sdk.transport;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class BusSpecifications {
    public Integer grossWeightInKilograms = null;
    public Integer heightInCentimeters = null;
    public Integer widthInCentimeters = null;
    public Integer lengthInCentimeters = null;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BusSpecifications)) {
            return false;
        }
        BusSpecifications busSpecifications = (BusSpecifications) obj;
        return Objects.equals(this.grossWeightInKilograms, busSpecifications.grossWeightInKilograms) && Objects.equals(this.heightInCentimeters, busSpecifications.heightInCentimeters) && Objects.equals(this.widthInCentimeters, busSpecifications.widthInCentimeters) && Objects.equals(this.lengthInCentimeters, busSpecifications.lengthInCentimeters);
    }

    public int hashCode() {
        Integer num = this.grossWeightInKilograms;
        int iHashCode = (217 + (num != null ? num.hashCode() : 0)) * 31;
        Integer num2 = this.heightInCentimeters;
        int iHashCode2 = (iHashCode + (num2 != null ? num2.hashCode() : 0)) * 31;
        Integer num3 = this.widthInCentimeters;
        int iHashCode3 = (iHashCode2 + (num3 != null ? num3.hashCode() : 0)) * 31;
        Integer num4 = this.lengthInCentimeters;
        return iHashCode3 + (num4 != null ? num4.hashCode() : 0);
    }
}
