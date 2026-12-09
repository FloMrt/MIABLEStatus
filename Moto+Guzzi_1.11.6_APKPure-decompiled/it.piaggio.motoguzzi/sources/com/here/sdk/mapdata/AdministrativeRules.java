package com.here.sdk.mapdata;

import com.here.sdk.core.CountryCode;
import com.here.sdk.core.TimeRule;
import com.here.sdk.core.UnitSystem;
import com.here.sdk.transport.GeneralVehicleSpeedLimits;
import com.here.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class AdministrativeRules {
    public CountryCode countryCode = CountryCode.ABW;
    public String stateCode = null;
    public DrivingSide drivingSide = null;
    public UnitSystem unitSystem = null;
    public GeneralVehicleSpeedLimits speedLimits = new GeneralVehicleSpeedLimits();
    public List<Duration> timeZoneOffsetsInMinutes = new ArrayList();
    public TimeRule daylightSavingPeriod = null;
    public boolean isUturnRestricted = false;
    public List<HeadlightsRequirement> headlightsRequirements = new ArrayList();
    public boolean isTollRequired = false;
    public boolean isTollStickerRequired = false;
    public List<TurnOnRedRegulation> turnOnRedRegulations = new ArrayList();
    public List<ParkingSideRegulation> parkingSideRegulations = new ArrayList();
    public boolean isCleanAirStickerRequired = false;
    public BloodAlcoholContentLimit bloodAlcoholContentLimit = new BloodAlcoholContentLimit();
    public List<TollSystem> tollSystems = new ArrayList();
    public PreTripPlanning preTripPlanning = new PreTripPlanning();

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AdministrativeRules)) {
            return false;
        }
        AdministrativeRules administrativeRules = (AdministrativeRules) obj;
        return Objects.equals(this.countryCode, administrativeRules.countryCode) && Objects.equals(this.stateCode, administrativeRules.stateCode) && Objects.equals(this.drivingSide, administrativeRules.drivingSide) && Objects.equals(this.unitSystem, administrativeRules.unitSystem) && Objects.equals(this.speedLimits, administrativeRules.speedLimits) && Objects.equals(this.timeZoneOffsetsInMinutes, administrativeRules.timeZoneOffsetsInMinutes) && Objects.equals(this.daylightSavingPeriod, administrativeRules.daylightSavingPeriod) && this.isUturnRestricted == administrativeRules.isUturnRestricted && Objects.equals(this.headlightsRequirements, administrativeRules.headlightsRequirements) && this.isTollRequired == administrativeRules.isTollRequired && this.isTollStickerRequired == administrativeRules.isTollStickerRequired && Objects.equals(this.turnOnRedRegulations, administrativeRules.turnOnRedRegulations) && Objects.equals(this.parkingSideRegulations, administrativeRules.parkingSideRegulations) && this.isCleanAirStickerRequired == administrativeRules.isCleanAirStickerRequired && Objects.equals(this.bloodAlcoholContentLimit, administrativeRules.bloodAlcoholContentLimit) && Objects.equals(this.tollSystems, administrativeRules.tollSystems) && Objects.equals(this.preTripPlanning, administrativeRules.preTripPlanning);
    }

    public int hashCode() {
        CountryCode countryCode = this.countryCode;
        int iHashCode = (217 + (countryCode != null ? countryCode.hashCode() : 0)) * 31;
        String str = this.stateCode;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        DrivingSide drivingSide = this.drivingSide;
        int iHashCode3 = (iHashCode2 + (drivingSide != null ? drivingSide.hashCode() : 0)) * 31;
        UnitSystem unitSystem = this.unitSystem;
        int iHashCode4 = (iHashCode3 + (unitSystem != null ? unitSystem.hashCode() : 0)) * 31;
        GeneralVehicleSpeedLimits generalVehicleSpeedLimits = this.speedLimits;
        int iHashCode5 = (iHashCode4 + (generalVehicleSpeedLimits != null ? generalVehicleSpeedLimits.hashCode() : 0)) * 31;
        List<Duration> list = this.timeZoneOffsetsInMinutes;
        int iHashCode6 = (iHashCode5 + (list != null ? list.hashCode() : 0)) * 31;
        TimeRule timeRule = this.daylightSavingPeriod;
        int iHashCode7 = (((iHashCode6 + (timeRule != null ? timeRule.hashCode() : 0)) * 31) + (this.isUturnRestricted ? 79 : 97)) * 31;
        List<HeadlightsRequirement> list2 = this.headlightsRequirements;
        int iHashCode8 = (((((iHashCode7 + (list2 != null ? list2.hashCode() : 0)) * 31) + (this.isTollRequired ? 79 : 97)) * 31) + (this.isTollStickerRequired ? 79 : 97)) * 31;
        List<TurnOnRedRegulation> list3 = this.turnOnRedRegulations;
        int iHashCode9 = (iHashCode8 + (list3 != null ? list3.hashCode() : 0)) * 31;
        List<ParkingSideRegulation> list4 = this.parkingSideRegulations;
        int iHashCode10 = (((iHashCode9 + (list4 != null ? list4.hashCode() : 0)) * 31) + (this.isCleanAirStickerRequired ? 79 : 97)) * 31;
        BloodAlcoholContentLimit bloodAlcoholContentLimit = this.bloodAlcoholContentLimit;
        int iHashCode11 = (iHashCode10 + (bloodAlcoholContentLimit != null ? bloodAlcoholContentLimit.hashCode() : 0)) * 31;
        List<TollSystem> list5 = this.tollSystems;
        int iHashCode12 = (iHashCode11 + (list5 != null ? list5.hashCode() : 0)) * 31;
        PreTripPlanning preTripPlanning = this.preTripPlanning;
        return iHashCode12 + (preTripPlanning != null ? preTripPlanning.hashCode() : 0);
    }
}
