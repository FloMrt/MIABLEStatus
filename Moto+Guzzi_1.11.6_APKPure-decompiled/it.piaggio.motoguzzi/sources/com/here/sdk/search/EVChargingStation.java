package com.here.sdk.search;

import java.util.Date;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class EVChargingStation {
    public String supplierName = null;
    public String connectorTypeName = null;
    public String connectorTypeId = null;
    public String powerFeedTypeName = null;
    public String powerFeedTypeId = null;
    public Double maxPowerInKilowatts = null;
    public Integer connectorCount = null;
    public Integer availableConnectorCount = null;
    public Integer occupiedConnectorCount = null;
    public Integer outOfServiceConnectorCount = null;
    public Integer reservedConnectorCount = null;
    public Date lastUpdated = null;
    public String chargingMode = null;
    public String voltageRangeInVolts = null;
    public String currentRangeInAmperes = null;
    public Integer phaseCount = null;
    public Boolean hasFixedCable = null;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EVChargingStation)) {
            return false;
        }
        EVChargingStation eVChargingStation = (EVChargingStation) obj;
        return Objects.equals(this.supplierName, eVChargingStation.supplierName) && Objects.equals(this.connectorTypeName, eVChargingStation.connectorTypeName) && Objects.equals(this.connectorTypeId, eVChargingStation.connectorTypeId) && Objects.equals(this.powerFeedTypeName, eVChargingStation.powerFeedTypeName) && Objects.equals(this.powerFeedTypeId, eVChargingStation.powerFeedTypeId) && Objects.equals(this.maxPowerInKilowatts, eVChargingStation.maxPowerInKilowatts) && Objects.equals(this.connectorCount, eVChargingStation.connectorCount) && Objects.equals(this.availableConnectorCount, eVChargingStation.availableConnectorCount) && Objects.equals(this.occupiedConnectorCount, eVChargingStation.occupiedConnectorCount) && Objects.equals(this.outOfServiceConnectorCount, eVChargingStation.outOfServiceConnectorCount) && Objects.equals(this.reservedConnectorCount, eVChargingStation.reservedConnectorCount) && Objects.equals(this.lastUpdated, eVChargingStation.lastUpdated) && Objects.equals(this.chargingMode, eVChargingStation.chargingMode) && Objects.equals(this.voltageRangeInVolts, eVChargingStation.voltageRangeInVolts) && Objects.equals(this.currentRangeInAmperes, eVChargingStation.currentRangeInAmperes) && Objects.equals(this.phaseCount, eVChargingStation.phaseCount) && Objects.equals(this.hasFixedCable, eVChargingStation.hasFixedCable);
    }

    public int hashCode() {
        String str = this.supplierName;
        int iHashCode = (217 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.connectorTypeName;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.connectorTypeId;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.powerFeedTypeName;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.powerFeedTypeId;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        Double d = this.maxPowerInKilowatts;
        int iHashCode6 = (iHashCode5 + (d != null ? d.hashCode() : 0)) * 31;
        Integer num = this.connectorCount;
        int iHashCode7 = (iHashCode6 + (num != null ? num.hashCode() : 0)) * 31;
        Integer num2 = this.availableConnectorCount;
        int iHashCode8 = (iHashCode7 + (num2 != null ? num2.hashCode() : 0)) * 31;
        Integer num3 = this.occupiedConnectorCount;
        int iHashCode9 = (iHashCode8 + (num3 != null ? num3.hashCode() : 0)) * 31;
        Integer num4 = this.outOfServiceConnectorCount;
        int iHashCode10 = (iHashCode9 + (num4 != null ? num4.hashCode() : 0)) * 31;
        Integer num5 = this.reservedConnectorCount;
        int iHashCode11 = (iHashCode10 + (num5 != null ? num5.hashCode() : 0)) * 31;
        Date date = this.lastUpdated;
        int iHashCode12 = (iHashCode11 + (date != null ? date.hashCode() : 0)) * 31;
        String str6 = this.chargingMode;
        int iHashCode13 = (iHashCode12 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.voltageRangeInVolts;
        int iHashCode14 = (iHashCode13 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.currentRangeInAmperes;
        int iHashCode15 = (iHashCode14 + (str8 != null ? str8.hashCode() : 0)) * 31;
        Integer num6 = this.phaseCount;
        int iHashCode16 = (iHashCode15 + (num6 != null ? num6.hashCode() : 0)) * 31;
        Boolean bool = this.hasFixedCable;
        return iHashCode16 + (bool != null ? bool.hashCode() : 0);
    }
}
