package com.piaggio.bike.data.vehicle.trip;

import kotlin.Metadata;

/* JADX INFO: compiled from: Pojo.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\bq\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0013\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\u001a\u0010\u0016\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u000fR\u001a\u0010\u0019\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u000fR\u001a\u0010\u001c\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\r\"\u0004\b\u001e\u0010\u000fR\u001a\u0010\u001f\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\r\"\u0004\b!\u0010\u000fR\u001a\u0010\"\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\r\"\u0004\b$\u0010\u000fR\u001a\u0010%\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\r\"\u0004\b'\u0010\u000fR\u001a\u0010(\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\r\"\u0004\b*\u0010\u000fR\u001a\u0010+\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\r\"\u0004\b-\u0010\u000fR\u001a\u0010.\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\r\"\u0004\b0\u0010\u000fR\u001a\u00101\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\r\"\u0004\b3\u0010\u000fR\u001a\u00104\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\r\"\u0004\b6\u0010\u000fR\u001a\u00107\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\r\"\u0004\b9\u0010\u000fR\u001a\u0010:\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\r\"\u0004\b<\u0010\u000fR\u001a\u0010=\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\r\"\u0004\b?\u0010\u000fR\u001a\u0010@\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\r\"\u0004\bB\u0010\u000fR\u001a\u0010C\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010\r\"\u0004\bE\u0010\u000fR\u001a\u0010F\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010\r\"\u0004\bH\u0010\u000fR\u001a\u0010I\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010\r\"\u0004\bK\u0010\u000fR\u001a\u0010L\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010\r\"\u0004\bN\u0010\u000fR\u001a\u0010O\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010\r\"\u0004\bQ\u0010\u000fR\u001a\u0010R\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010\r\"\u0004\bT\u0010\u000fR\u001a\u0010U\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010\r\"\u0004\bW\u0010\u000fR\u001a\u0010X\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010\r\"\u0004\bZ\u0010\u000fR\u001a\u0010[\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010\r\"\u0004\b]\u0010\u000fR\u001a\u0010^\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010\r\"\u0004\b`\u0010\u000fR\u001a\u0010a\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bb\u0010\r\"\u0004\bc\u0010\u000fR\u001a\u0010d\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\be\u0010\r\"\u0004\bf\u0010\u000fR\u001a\u0010g\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bh\u0010\r\"\u0004\bi\u0010\u000fR\u001a\u0010j\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bk\u0010\r\"\u0004\bl\u0010\u000fR\u001a\u0010m\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bn\u0010\r\"\u0004\bo\u0010\u000fR\u001a\u0010p\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bq\u0010\r\"\u0004\br\u0010\u000fR\u001a\u0010s\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bt\u0010\r\"\u0004\bu\u0010\u000fR\u001a\u0010v\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bw\u0010\r\"\u0004\bx\u0010\u000fR\u001a\u0010y\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bz\u0010\r\"\u0004\b{\u0010\u000f¨\u0006|"}, d2 = {"Lcom/piaggio/bike/data/vehicle/trip/TripLiveSampling;", "", "<init>", "()V", "timestamp", "", "getTimestamp", "()J", "setTimestamp", "(J)V", "distance", "", "getDistance", "()D", "setDistance", "(D)V", "speed", "getSpeed", "setSpeed", "rpm", "getRpm", "setRpm", "gas", "getGas", "setGas", "soc", "getSoc", "setSoc", "energy", "getEnergy", "setEnergy", "energyRecovered", "getEnergyRecovered", "setEnergyRecovered", "consumption", "getConsumption", "setConsumption", "avgConsumption", "getAvgConsumption", "setAvgConsumption", "batteryCurrent", "getBatteryCurrent", "setBatteryCurrent", "batteryVoltage", "getBatteryVoltage", "setBatteryVoltage", "gear", "getGear", "setGear", "power", "getPower", "setPower", "acceleration", "getAcceleration", "setAcceleration", "traction", "getTraction", "setTraction", "tractionLevel", "getTractionLevel", "setTractionLevel", "ecuWarningLamp", "getEcuWarningLamp", "setEcuWarningLamp", "milLamp", "getMilLamp", "setMilLamp", "absLevel", "getAbsLevel", "setAbsLevel", "serviceWarning", "getServiceWarning", "setServiceWarning", "oilAlarm", "getOilAlarm", "setOilAlarm", "fuelLevel", "getFuelLevel", "setFuelLevel", "engineTemp", "getEngineTemp", "setEngineTemp", "externalTemp", "getExternalTemp", "setExternalTemp", "oilTemp", "getOilTemp", "setOilTemp", "wheelSlip", "getWheelSlip", "setWheelSlip", "brakePressureFront", "getBrakePressureFront", "setBrakePressureFront", "mode", "getMode", "setMode", "brakeLevel", "getBrakeLevel", "setBrakeLevel", "odometer", "getOdometer", "setOdometer", "limitation", "getLimitation", "setLimitation", "chargeNumber", "getChargeNumber", "setChargeNumber", "batteryTemperature", "getBatteryTemperature", "setBatteryTemperature", "tipOverSensor", "getTipOverSensor", "setTipOverSensor", "roll", "getRoll", "setRoll", "lateralAcceleration", "getLateralAcceleration", "setLateralAcceleration", "longitudinalAcceleration", "getLongitudinalAcceleration", "setLongitudinalAcceleration", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TripLiveSampling {
    private double absLevel;
    private double acceleration;
    private double avgConsumption;
    private double batteryCurrent;
    private double batteryTemperature;
    private double batteryVoltage;
    private double brakeLevel;
    private double brakePressureFront;
    private double chargeNumber;
    private double consumption;
    private double distance;
    private double ecuWarningLamp;
    private double energy;
    private double energyRecovered;
    private double engineTemp;
    private double externalTemp;
    private double fuelLevel;
    private double gas;
    private double gear;
    private double lateralAcceleration;
    private double limitation;
    private double longitudinalAcceleration;
    private double milLamp;
    private double mode;
    private double odometer;
    private double oilAlarm;
    private double oilTemp;
    private double power;
    private double roll;
    private double rpm;
    private double serviceWarning;
    private double soc;
    private double speed;
    private long timestamp;
    private double tipOverSensor;
    private double traction;
    private double tractionLevel;
    private double wheelSlip;

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final void setTimestamp(long j) {
        this.timestamp = j;
    }

    public final double getDistance() {
        return this.distance;
    }

    public final void setDistance(double d) {
        this.distance = d;
    }

    public final double getSpeed() {
        return this.speed;
    }

    public final void setSpeed(double d) {
        this.speed = d;
    }

    public final double getRpm() {
        return this.rpm;
    }

    public final void setRpm(double d) {
        this.rpm = d;
    }

    public final double getGas() {
        return this.gas;
    }

    public final void setGas(double d) {
        this.gas = d;
    }

    public final double getSoc() {
        return this.soc;
    }

    public final void setSoc(double d) {
        this.soc = d;
    }

    public final double getEnergy() {
        return this.energy;
    }

    public final void setEnergy(double d) {
        this.energy = d;
    }

    public final double getEnergyRecovered() {
        return this.energyRecovered;
    }

    public final void setEnergyRecovered(double d) {
        this.energyRecovered = d;
    }

    public final double getConsumption() {
        return this.consumption;
    }

    public final void setConsumption(double d) {
        this.consumption = d;
    }

    public final double getAvgConsumption() {
        return this.avgConsumption;
    }

    public final void setAvgConsumption(double d) {
        this.avgConsumption = d;
    }

    public final double getBatteryCurrent() {
        return this.batteryCurrent;
    }

    public final void setBatteryCurrent(double d) {
        this.batteryCurrent = d;
    }

    public final double getBatteryVoltage() {
        return this.batteryVoltage;
    }

    public final void setBatteryVoltage(double d) {
        this.batteryVoltage = d;
    }

    public final double getGear() {
        return this.gear;
    }

    public final void setGear(double d) {
        this.gear = d;
    }

    public final double getPower() {
        return this.power;
    }

    public final void setPower(double d) {
        this.power = d;
    }

    public final double getAcceleration() {
        return this.acceleration;
    }

    public final void setAcceleration(double d) {
        this.acceleration = d;
    }

    public final double getTraction() {
        return this.traction;
    }

    public final void setTraction(double d) {
        this.traction = d;
    }

    public final double getTractionLevel() {
        return this.tractionLevel;
    }

    public final void setTractionLevel(double d) {
        this.tractionLevel = d;
    }

    public final double getEcuWarningLamp() {
        return this.ecuWarningLamp;
    }

    public final void setEcuWarningLamp(double d) {
        this.ecuWarningLamp = d;
    }

    public final double getMilLamp() {
        return this.milLamp;
    }

    public final void setMilLamp(double d) {
        this.milLamp = d;
    }

    public final double getAbsLevel() {
        return this.absLevel;
    }

    public final void setAbsLevel(double d) {
        this.absLevel = d;
    }

    public final double getServiceWarning() {
        return this.serviceWarning;
    }

    public final void setServiceWarning(double d) {
        this.serviceWarning = d;
    }

    public final double getOilAlarm() {
        return this.oilAlarm;
    }

    public final void setOilAlarm(double d) {
        this.oilAlarm = d;
    }

    public final double getFuelLevel() {
        return this.fuelLevel;
    }

    public final void setFuelLevel(double d) {
        this.fuelLevel = d;
    }

    public final double getEngineTemp() {
        return this.engineTemp;
    }

    public final void setEngineTemp(double d) {
        this.engineTemp = d;
    }

    public final double getExternalTemp() {
        return this.externalTemp;
    }

    public final void setExternalTemp(double d) {
        this.externalTemp = d;
    }

    public final double getOilTemp() {
        return this.oilTemp;
    }

    public final void setOilTemp(double d) {
        this.oilTemp = d;
    }

    public final double getWheelSlip() {
        return this.wheelSlip;
    }

    public final void setWheelSlip(double d) {
        this.wheelSlip = d;
    }

    public final double getBrakePressureFront() {
        return this.brakePressureFront;
    }

    public final void setBrakePressureFront(double d) {
        this.brakePressureFront = d;
    }

    public final double getMode() {
        return this.mode;
    }

    public final void setMode(double d) {
        this.mode = d;
    }

    public final double getBrakeLevel() {
        return this.brakeLevel;
    }

    public final void setBrakeLevel(double d) {
        this.brakeLevel = d;
    }

    public final double getOdometer() {
        return this.odometer;
    }

    public final void setOdometer(double d) {
        this.odometer = d;
    }

    public final double getLimitation() {
        return this.limitation;
    }

    public final void setLimitation(double d) {
        this.limitation = d;
    }

    public final double getChargeNumber() {
        return this.chargeNumber;
    }

    public final void setChargeNumber(double d) {
        this.chargeNumber = d;
    }

    public final double getBatteryTemperature() {
        return this.batteryTemperature;
    }

    public final void setBatteryTemperature(double d) {
        this.batteryTemperature = d;
    }

    public final double getTipOverSensor() {
        return this.tipOverSensor;
    }

    public final void setTipOverSensor(double d) {
        this.tipOverSensor = d;
    }

    public final double getRoll() {
        return this.roll;
    }

    public final void setRoll(double d) {
        this.roll = d;
    }

    public final double getLateralAcceleration() {
        return this.lateralAcceleration;
    }

    public final void setLateralAcceleration(double d) {
        this.lateralAcceleration = d;
    }

    public final double getLongitudinalAcceleration() {
        return this.longitudinalAcceleration;
    }

    public final void setLongitudinalAcceleration(double d) {
        this.longitudinalAcceleration = d;
    }
}
