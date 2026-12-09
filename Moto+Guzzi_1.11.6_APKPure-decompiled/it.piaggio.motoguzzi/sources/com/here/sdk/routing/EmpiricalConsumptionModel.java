package com.here.sdk.routing;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class EmpiricalConsumptionModel {
    public double ascentConsumptionInWattHoursPerMeter = 0.0d;
    public double descentRecoveryInWattHoursPerMeter = 0.0d;
    public Map<Integer, Double> freeFlowSpeedTable = new HashMap();
    public Map<Integer, Double> trafficSpeedTable = new HashMap();
    public double auxiliaryConsumptionInWattHoursPerSecond = 0.0d;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EmpiricalConsumptionModel)) {
            return false;
        }
        EmpiricalConsumptionModel empiricalConsumptionModel = (EmpiricalConsumptionModel) obj;
        return Double.compare(this.ascentConsumptionInWattHoursPerMeter, empiricalConsumptionModel.ascentConsumptionInWattHoursPerMeter) == 0 && Double.compare(this.descentRecoveryInWattHoursPerMeter, empiricalConsumptionModel.descentRecoveryInWattHoursPerMeter) == 0 && Objects.equals(this.freeFlowSpeedTable, empiricalConsumptionModel.freeFlowSpeedTable) && Objects.equals(this.trafficSpeedTable, empiricalConsumptionModel.trafficSpeedTable) && Double.compare(this.auxiliaryConsumptionInWattHoursPerSecond, empiricalConsumptionModel.auxiliaryConsumptionInWattHoursPerSecond) == 0;
    }

    public int hashCode() {
        int iDoubleToLongBits = (((217 + ((int) (Double.doubleToLongBits(this.ascentConsumptionInWattHoursPerMeter) ^ (Double.doubleToLongBits(this.ascentConsumptionInWattHoursPerMeter) >>> 32)))) * 31) + ((int) (Double.doubleToLongBits(this.descentRecoveryInWattHoursPerMeter) ^ (Double.doubleToLongBits(this.descentRecoveryInWattHoursPerMeter) >>> 32)))) * 31;
        Map<Integer, Double> map = this.freeFlowSpeedTable;
        int iHashCode = (iDoubleToLongBits + (map != null ? map.hashCode() : 0)) * 31;
        Map<Integer, Double> map2 = this.trafficSpeedTable;
        return ((iHashCode + (map2 != null ? map2.hashCode() : 0)) * 31) + ((int) (Double.doubleToLongBits(this.auxiliaryConsumptionInWattHoursPerSecond) ^ (Double.doubleToLongBits(this.auxiliaryConsumptionInWattHoursPerSecond) >>> 32)));
    }
}
