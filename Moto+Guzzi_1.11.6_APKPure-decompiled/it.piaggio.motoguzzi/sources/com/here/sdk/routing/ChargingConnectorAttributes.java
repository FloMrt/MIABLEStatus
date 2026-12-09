package com.here.sdk.routing;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class ChargingConnectorAttributes {
    public ChargingConnectorType connectorType;
    public Double currentInAmperes;
    public double powerInKilowatts;
    public ChargingSupplyType supplyType;
    public Double voltageInVolts;

    public ChargingConnectorAttributes(double d, Double d2, Double d3, ChargingSupplyType chargingSupplyType, ChargingConnectorType chargingConnectorType) {
        this.powerInKilowatts = d;
        this.currentInAmperes = d2;
        this.voltageInVolts = d3;
        this.supplyType = chargingSupplyType;
        this.connectorType = chargingConnectorType;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ChargingConnectorAttributes)) {
            return false;
        }
        ChargingConnectorAttributes chargingConnectorAttributes = (ChargingConnectorAttributes) obj;
        return Double.compare(this.powerInKilowatts, chargingConnectorAttributes.powerInKilowatts) == 0 && Objects.equals(this.currentInAmperes, chargingConnectorAttributes.currentInAmperes) && Objects.equals(this.voltageInVolts, chargingConnectorAttributes.voltageInVolts) && Objects.equals(this.supplyType, chargingConnectorAttributes.supplyType) && Objects.equals(this.connectorType, chargingConnectorAttributes.connectorType);
    }

    public int hashCode() {
        int iDoubleToLongBits = (217 + ((int) (Double.doubleToLongBits(this.powerInKilowatts) ^ (Double.doubleToLongBits(this.powerInKilowatts) >>> 32)))) * 31;
        Double d = this.currentInAmperes;
        int iHashCode = (iDoubleToLongBits + (d != null ? d.hashCode() : 0)) * 31;
        Double d2 = this.voltageInVolts;
        int iHashCode2 = (iHashCode + (d2 != null ? d2.hashCode() : 0)) * 31;
        ChargingSupplyType chargingSupplyType = this.supplyType;
        int iHashCode3 = (iHashCode2 + (chargingSupplyType != null ? chargingSupplyType.hashCode() : 0)) * 31;
        ChargingConnectorType chargingConnectorType = this.connectorType;
        return iHashCode3 + (chargingConnectorType != null ? chargingConnectorType.hashCode() : 0);
    }
}
