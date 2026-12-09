package com.here.sdk.transport;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class CarSpecifications {
    public Integer grossWeightInKilograms = null;
    public Integer heightInCentimeters = null;
    public Integer widthInCentimeters = null;
    public Integer lengthInCentimeters = null;
    public Integer axleCount = null;
    public Integer trailerCount = null;
    public Integer trailerAxleCount = null;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CarSpecifications)) {
            return false;
        }
        CarSpecifications carSpecifications = (CarSpecifications) obj;
        return Objects.equals(this.grossWeightInKilograms, carSpecifications.grossWeightInKilograms) && Objects.equals(this.heightInCentimeters, carSpecifications.heightInCentimeters) && Objects.equals(this.widthInCentimeters, carSpecifications.widthInCentimeters) && Objects.equals(this.lengthInCentimeters, carSpecifications.lengthInCentimeters) && Objects.equals(this.axleCount, carSpecifications.axleCount) && Objects.equals(this.trailerCount, carSpecifications.trailerCount) && Objects.equals(this.trailerAxleCount, carSpecifications.trailerAxleCount);
    }

    public int hashCode() {
        Integer num = this.grossWeightInKilograms;
        int iHashCode = (217 + (num != null ? num.hashCode() : 0)) * 31;
        Integer num2 = this.heightInCentimeters;
        int iHashCode2 = (iHashCode + (num2 != null ? num2.hashCode() : 0)) * 31;
        Integer num3 = this.widthInCentimeters;
        int iHashCode3 = (iHashCode2 + (num3 != null ? num3.hashCode() : 0)) * 31;
        Integer num4 = this.lengthInCentimeters;
        int iHashCode4 = (iHashCode3 + (num4 != null ? num4.hashCode() : 0)) * 31;
        Integer num5 = this.axleCount;
        int iHashCode5 = (iHashCode4 + (num5 != null ? num5.hashCode() : 0)) * 31;
        Integer num6 = this.trailerCount;
        int iHashCode6 = (iHashCode5 + (num6 != null ? num6.hashCode() : 0)) * 31;
        Integer num7 = this.trailerAxleCount;
        return iHashCode6 + (num7 != null ? num7.hashCode() : 0);
    }
}
