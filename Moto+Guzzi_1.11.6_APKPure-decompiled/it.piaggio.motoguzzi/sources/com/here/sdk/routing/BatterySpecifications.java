package com.here.sdk.routing;

import com.here.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class BatterySpecifications {
    public Map<Double, Double> chargingCurve;
    public Duration chargingSetupDuration;
    public List<ChargingConnectorType> connectorTypes;
    public double initialChargeInKilowattHours;
    public Double maxChargingCurrentInAmperes;
    public Double maxChargingVoltageInVolts;
    public Double maxPowerAtLowVoltageInKilowatts;
    public double minChargeAtChargingStationInKilowattHours;
    public double minChargeAtDestinationInKilowattHours;
    public Double minChargeAtFirstChargingStationInKilowattHours;
    public double targetChargeInKilowattHours;
    public double totalCapacityInKilowattHours;

    public BatterySpecifications() {
        this.totalCapacityInKilowattHours = 0.0d;
        this.initialChargeInKilowattHours = 0.0d;
        this.targetChargeInKilowattHours = 0.0d;
        this.chargingCurve = new HashMap();
        this.connectorTypes = new ArrayList();
        this.minChargeAtChargingStationInKilowattHours = 0.0d;
        this.minChargeAtFirstChargingStationInKilowattHours = null;
        this.minChargeAtDestinationInKilowattHours = 0.0d;
        this.maxChargingVoltageInVolts = null;
        this.maxChargingCurrentInAmperes = null;
        this.chargingSetupDuration = Duration.ofSeconds(0L);
        this.maxPowerAtLowVoltageInKilowatts = null;
    }

    public BatterySpecifications(double d) {
        this.totalCapacityInKilowattHours = d;
        this.initialChargeInKilowattHours = 0.0d;
        this.targetChargeInKilowattHours = 0.0d;
        this.chargingCurve = new HashMap();
        this.connectorTypes = new ArrayList();
        this.minChargeAtChargingStationInKilowattHours = 0.0d;
        this.minChargeAtFirstChargingStationInKilowattHours = null;
        this.minChargeAtDestinationInKilowattHours = 0.0d;
        this.maxChargingVoltageInVolts = null;
        this.maxChargingCurrentInAmperes = null;
        this.chargingSetupDuration = Duration.ofSeconds(0L);
        this.maxPowerAtLowVoltageInKilowatts = null;
    }

    public BatterySpecifications(double d, double d2) {
        this.totalCapacityInKilowattHours = d;
        this.initialChargeInKilowattHours = d2;
        this.targetChargeInKilowattHours = 0.0d;
        this.chargingCurve = new HashMap();
        this.connectorTypes = new ArrayList();
        this.minChargeAtChargingStationInKilowattHours = 0.0d;
        this.minChargeAtFirstChargingStationInKilowattHours = null;
        this.minChargeAtDestinationInKilowattHours = 0.0d;
        this.maxChargingVoltageInVolts = null;
        this.maxChargingCurrentInAmperes = null;
        this.chargingSetupDuration = Duration.ofSeconds(0L);
        this.maxPowerAtLowVoltageInKilowatts = null;
    }

    public BatterySpecifications(double d, double d2, double d3) {
        this.totalCapacityInKilowattHours = d;
        this.initialChargeInKilowattHours = d2;
        this.targetChargeInKilowattHours = d3;
        this.chargingCurve = new HashMap();
        this.connectorTypes = new ArrayList();
        this.minChargeAtChargingStationInKilowattHours = 0.0d;
        this.minChargeAtFirstChargingStationInKilowattHours = null;
        this.minChargeAtDestinationInKilowattHours = 0.0d;
        this.maxChargingVoltageInVolts = null;
        this.maxChargingCurrentInAmperes = null;
        this.chargingSetupDuration = Duration.ofSeconds(0L);
        this.maxPowerAtLowVoltageInKilowatts = null;
    }

    public BatterySpecifications(double d, double d2, double d3, Map<Double, Double> map) {
        this.totalCapacityInKilowattHours = d;
        this.initialChargeInKilowattHours = d2;
        this.targetChargeInKilowattHours = d3;
        this.chargingCurve = map;
        this.connectorTypes = new ArrayList();
        this.minChargeAtChargingStationInKilowattHours = 0.0d;
        this.minChargeAtFirstChargingStationInKilowattHours = null;
        this.minChargeAtDestinationInKilowattHours = 0.0d;
        this.maxChargingVoltageInVolts = null;
        this.maxChargingCurrentInAmperes = null;
        this.chargingSetupDuration = Duration.ofSeconds(0L);
        this.maxPowerAtLowVoltageInKilowatts = null;
    }

    public BatterySpecifications(double d, double d2, double d3, Map<Double, Double> map, List<ChargingConnectorType> list) {
        this.totalCapacityInKilowattHours = d;
        this.initialChargeInKilowattHours = d2;
        this.targetChargeInKilowattHours = d3;
        this.chargingCurve = map;
        this.connectorTypes = list;
        this.minChargeAtChargingStationInKilowattHours = 0.0d;
        this.minChargeAtFirstChargingStationInKilowattHours = null;
        this.minChargeAtDestinationInKilowattHours = 0.0d;
        this.maxChargingVoltageInVolts = null;
        this.maxChargingCurrentInAmperes = null;
        this.chargingSetupDuration = Duration.ofSeconds(0L);
        this.maxPowerAtLowVoltageInKilowatts = null;
    }

    public BatterySpecifications(double d, double d2, double d3, Map<Double, Double> map, List<ChargingConnectorType> list, double d4) {
        this.totalCapacityInKilowattHours = d;
        this.initialChargeInKilowattHours = d2;
        this.targetChargeInKilowattHours = d3;
        this.chargingCurve = map;
        this.connectorTypes = list;
        this.minChargeAtChargingStationInKilowattHours = d4;
        this.minChargeAtFirstChargingStationInKilowattHours = null;
        this.minChargeAtDestinationInKilowattHours = 0.0d;
        this.maxChargingVoltageInVolts = null;
        this.maxChargingCurrentInAmperes = null;
        this.chargingSetupDuration = Duration.ofSeconds(0L);
        this.maxPowerAtLowVoltageInKilowatts = null;
    }

    public BatterySpecifications(double d, double d2, double d3, Map<Double, Double> map, List<ChargingConnectorType> list, double d4, Double d5) {
        this.totalCapacityInKilowattHours = d;
        this.initialChargeInKilowattHours = d2;
        this.targetChargeInKilowattHours = d3;
        this.chargingCurve = map;
        this.connectorTypes = list;
        this.minChargeAtChargingStationInKilowattHours = d4;
        this.minChargeAtFirstChargingStationInKilowattHours = d5;
        this.minChargeAtDestinationInKilowattHours = 0.0d;
        this.maxChargingVoltageInVolts = null;
        this.maxChargingCurrentInAmperes = null;
        this.chargingSetupDuration = Duration.ofSeconds(0L);
        this.maxPowerAtLowVoltageInKilowatts = null;
    }

    public BatterySpecifications(double d, double d2, double d3, Map<Double, Double> map, List<ChargingConnectorType> list, double d4, Double d5, double d6) {
        this.totalCapacityInKilowattHours = d;
        this.initialChargeInKilowattHours = d2;
        this.targetChargeInKilowattHours = d3;
        this.chargingCurve = map;
        this.connectorTypes = list;
        this.minChargeAtChargingStationInKilowattHours = d4;
        this.minChargeAtFirstChargingStationInKilowattHours = d5;
        this.minChargeAtDestinationInKilowattHours = d6;
        this.maxChargingVoltageInVolts = null;
        this.maxChargingCurrentInAmperes = null;
        this.chargingSetupDuration = Duration.ofSeconds(0L);
        this.maxPowerAtLowVoltageInKilowatts = null;
    }

    public BatterySpecifications(double d, double d2, double d3, Map<Double, Double> map, List<ChargingConnectorType> list, double d4, Double d5, double d6, Double d7) {
        this.totalCapacityInKilowattHours = d;
        this.initialChargeInKilowattHours = d2;
        this.targetChargeInKilowattHours = d3;
        this.chargingCurve = map;
        this.connectorTypes = list;
        this.minChargeAtChargingStationInKilowattHours = d4;
        this.minChargeAtFirstChargingStationInKilowattHours = d5;
        this.minChargeAtDestinationInKilowattHours = d6;
        this.maxChargingVoltageInVolts = d7;
        this.maxChargingCurrentInAmperes = null;
        this.chargingSetupDuration = Duration.ofSeconds(0L);
        this.maxPowerAtLowVoltageInKilowatts = null;
    }

    public BatterySpecifications(double d, double d2, double d3, Map<Double, Double> map, List<ChargingConnectorType> list, double d4, Double d5, double d6, Double d7, Double d8) {
        this.totalCapacityInKilowattHours = d;
        this.initialChargeInKilowattHours = d2;
        this.targetChargeInKilowattHours = d3;
        this.chargingCurve = map;
        this.connectorTypes = list;
        this.minChargeAtChargingStationInKilowattHours = d4;
        this.minChargeAtFirstChargingStationInKilowattHours = d5;
        this.minChargeAtDestinationInKilowattHours = d6;
        this.maxChargingVoltageInVolts = d7;
        this.maxChargingCurrentInAmperes = d8;
        this.chargingSetupDuration = Duration.ofSeconds(0L);
        this.maxPowerAtLowVoltageInKilowatts = null;
    }

    public BatterySpecifications(double d, double d2, double d3, Map<Double, Double> map, List<ChargingConnectorType> list, double d4, Double d5, double d6, Double d7, Double d8, Duration duration) {
        this.totalCapacityInKilowattHours = d;
        this.initialChargeInKilowattHours = d2;
        this.targetChargeInKilowattHours = d3;
        this.chargingCurve = map;
        this.connectorTypes = list;
        this.minChargeAtChargingStationInKilowattHours = d4;
        this.minChargeAtFirstChargingStationInKilowattHours = d5;
        this.minChargeAtDestinationInKilowattHours = d6;
        this.maxChargingVoltageInVolts = d7;
        this.maxChargingCurrentInAmperes = d8;
        this.chargingSetupDuration = duration;
        this.maxPowerAtLowVoltageInKilowatts = null;
    }

    public BatterySpecifications(double d, double d2, double d3, Map<Double, Double> map, List<ChargingConnectorType> list, double d4, Double d5, double d6, Double d7, Double d8, Duration duration, Double d9) {
        this.totalCapacityInKilowattHours = d;
        this.initialChargeInKilowattHours = d2;
        this.targetChargeInKilowattHours = d3;
        this.chargingCurve = map;
        this.connectorTypes = list;
        this.minChargeAtChargingStationInKilowattHours = d4;
        this.minChargeAtFirstChargingStationInKilowattHours = d5;
        this.minChargeAtDestinationInKilowattHours = d6;
        this.maxChargingVoltageInVolts = d7;
        this.maxChargingCurrentInAmperes = d8;
        this.chargingSetupDuration = duration;
        this.maxPowerAtLowVoltageInKilowatts = d9;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BatterySpecifications)) {
            return false;
        }
        BatterySpecifications batterySpecifications = (BatterySpecifications) obj;
        return Double.compare(this.totalCapacityInKilowattHours, batterySpecifications.totalCapacityInKilowattHours) == 0 && Double.compare(this.initialChargeInKilowattHours, batterySpecifications.initialChargeInKilowattHours) == 0 && Double.compare(this.targetChargeInKilowattHours, batterySpecifications.targetChargeInKilowattHours) == 0 && Objects.equals(this.chargingCurve, batterySpecifications.chargingCurve) && Objects.equals(this.connectorTypes, batterySpecifications.connectorTypes) && Double.compare(this.minChargeAtChargingStationInKilowattHours, batterySpecifications.minChargeAtChargingStationInKilowattHours) == 0 && Objects.equals(this.minChargeAtFirstChargingStationInKilowattHours, batterySpecifications.minChargeAtFirstChargingStationInKilowattHours) && Double.compare(this.minChargeAtDestinationInKilowattHours, batterySpecifications.minChargeAtDestinationInKilowattHours) == 0 && Objects.equals(this.maxChargingVoltageInVolts, batterySpecifications.maxChargingVoltageInVolts) && Objects.equals(this.maxChargingCurrentInAmperes, batterySpecifications.maxChargingCurrentInAmperes) && Objects.equals(this.chargingSetupDuration, batterySpecifications.chargingSetupDuration) && Objects.equals(this.maxPowerAtLowVoltageInKilowatts, batterySpecifications.maxPowerAtLowVoltageInKilowatts);
    }

    public int hashCode() {
        int iDoubleToLongBits = (((((217 + ((int) (Double.doubleToLongBits(this.totalCapacityInKilowattHours) ^ (Double.doubleToLongBits(this.totalCapacityInKilowattHours) >>> 32)))) * 31) + ((int) (Double.doubleToLongBits(this.initialChargeInKilowattHours) ^ (Double.doubleToLongBits(this.initialChargeInKilowattHours) >>> 32)))) * 31) + ((int) (Double.doubleToLongBits(this.targetChargeInKilowattHours) ^ (Double.doubleToLongBits(this.targetChargeInKilowattHours) >>> 32)))) * 31;
        Map<Double, Double> map = this.chargingCurve;
        int iHashCode = (iDoubleToLongBits + (map != null ? map.hashCode() : 0)) * 31;
        List<ChargingConnectorType> list = this.connectorTypes;
        int iHashCode2 = (((iHashCode + (list != null ? list.hashCode() : 0)) * 31) + ((int) (Double.doubleToLongBits(this.minChargeAtChargingStationInKilowattHours) ^ (Double.doubleToLongBits(this.minChargeAtChargingStationInKilowattHours) >>> 32)))) * 31;
        Double d = this.minChargeAtFirstChargingStationInKilowattHours;
        int iHashCode3 = (((iHashCode2 + (d != null ? d.hashCode() : 0)) * 31) + ((int) ((Double.doubleToLongBits(this.minChargeAtDestinationInKilowattHours) >>> 32) ^ Double.doubleToLongBits(this.minChargeAtDestinationInKilowattHours)))) * 31;
        Double d2 = this.maxChargingVoltageInVolts;
        int iHashCode4 = (iHashCode3 + (d2 != null ? d2.hashCode() : 0)) * 31;
        Double d3 = this.maxChargingCurrentInAmperes;
        int iHashCode5 = (iHashCode4 + (d3 != null ? d3.hashCode() : 0)) * 31;
        Duration duration = this.chargingSetupDuration;
        int iHashCode6 = (iHashCode5 + (duration != null ? duration.hashCode() : 0)) * 31;
        Double d4 = this.maxPowerAtLowVoltageInKilowatts;
        return iHashCode6 + (d4 != null ? d4.hashCode() : 0);
    }
}
