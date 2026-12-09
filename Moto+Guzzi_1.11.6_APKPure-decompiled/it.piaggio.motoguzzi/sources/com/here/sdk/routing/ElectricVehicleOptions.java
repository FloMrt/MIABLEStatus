package com.here.sdk.routing;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class ElectricVehicleOptions {
    public boolean ensureReachability = false;
    public EVMobilityServiceProviderPreferences evMobilityServiceProviderPreferences = new EVMobilityServiceProviderPreferences();
    public EmpiricalConsumptionModel empiricalConsumptionModel = null;
    public PhysicalConsumptionModel physicalConsumptionModel = null;
    public BatterySpecifications batterySpecifications = null;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ElectricVehicleOptions)) {
            return false;
        }
        ElectricVehicleOptions electricVehicleOptions = (ElectricVehicleOptions) obj;
        return this.ensureReachability == electricVehicleOptions.ensureReachability && Objects.equals(this.evMobilityServiceProviderPreferences, electricVehicleOptions.evMobilityServiceProviderPreferences) && Objects.equals(this.empiricalConsumptionModel, electricVehicleOptions.empiricalConsumptionModel) && Objects.equals(this.physicalConsumptionModel, electricVehicleOptions.physicalConsumptionModel) && Objects.equals(this.batterySpecifications, electricVehicleOptions.batterySpecifications);
    }

    public int hashCode() {
        int i = (217 + (this.ensureReachability ? 79 : 97)) * 31;
        EVMobilityServiceProviderPreferences eVMobilityServiceProviderPreferences = this.evMobilityServiceProviderPreferences;
        int iHashCode = (i + (eVMobilityServiceProviderPreferences != null ? eVMobilityServiceProviderPreferences.hashCode() : 0)) * 31;
        EmpiricalConsumptionModel empiricalConsumptionModel = this.empiricalConsumptionModel;
        int iHashCode2 = (iHashCode + (empiricalConsumptionModel != null ? empiricalConsumptionModel.hashCode() : 0)) * 31;
        PhysicalConsumptionModel physicalConsumptionModel = this.physicalConsumptionModel;
        int iHashCode3 = (iHashCode2 + (physicalConsumptionModel != null ? physicalConsumptionModel.hashCode() : 0)) * 31;
        BatterySpecifications batterySpecifications = this.batterySpecifications;
        return iHashCode3 + (batterySpecifications != null ? batterySpecifications.hashCode() : 0);
    }
}
