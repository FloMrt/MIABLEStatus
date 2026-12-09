package com.here.sdk.routing;

/* JADX INFO: loaded from: classes4.dex */
public final class ChargingActionDetails {
    public double consumablePowerInKilowatts = 0.0d;
    public double arrivalChargeInKilowattHours = 0.0d;
    public double targetChargeInKilowattHours = 0.0d;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ChargingActionDetails)) {
            return false;
        }
        ChargingActionDetails chargingActionDetails = (ChargingActionDetails) obj;
        return Double.compare(this.consumablePowerInKilowatts, chargingActionDetails.consumablePowerInKilowatts) == 0 && Double.compare(this.arrivalChargeInKilowattHours, chargingActionDetails.arrivalChargeInKilowattHours) == 0 && Double.compare(this.targetChargeInKilowattHours, chargingActionDetails.targetChargeInKilowattHours) == 0;
    }

    public int hashCode() {
        return ((((217 + ((int) (Double.doubleToLongBits(this.consumablePowerInKilowatts) ^ (Double.doubleToLongBits(this.consumablePowerInKilowatts) >>> 32)))) * 31) + ((int) (Double.doubleToLongBits(this.arrivalChargeInKilowattHours) ^ (Double.doubleToLongBits(this.arrivalChargeInKilowattHours) >>> 32)))) * 31) + ((int) (Double.doubleToLongBits(this.targetChargeInKilowattHours) ^ (Double.doubleToLongBits(this.targetChargeInKilowattHours) >>> 32)));
    }
}
