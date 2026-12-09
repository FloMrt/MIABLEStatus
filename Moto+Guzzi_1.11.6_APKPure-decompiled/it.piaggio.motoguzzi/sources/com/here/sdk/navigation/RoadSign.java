package com.here.sdk.navigation;

import com.here.sdk.core.LocalizedText;
import com.here.sdk.routing.TravelDirection;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class RoadSign {
    public GeneralWarningRoadSignType generalWarningType;
    public boolean isPrioritySign;
    public int offsetInMeters;
    public RoadSignCategory roadSignCategory;
    public RoadSignType roadSignType;
    public TravelDirection travelDirection;
    public List<RoadSignVehicleType> vehicleTypes;
    public WeatherType weatherType;
    public LocalizedText localizedSignValue = null;
    public LocalizedText localizedPreWarning = null;
    public LocalizedText localizedDuration = null;
    public LocalizedText localizedValidityTime = null;

    public RoadSign(int i, TravelDirection travelDirection, RoadSignType roadSignType, RoadSignCategory roadSignCategory, boolean z, GeneralWarningRoadSignType generalWarningRoadSignType, List<RoadSignVehicleType> list, WeatherType weatherType) {
        this.offsetInMeters = i;
        this.travelDirection = travelDirection;
        this.roadSignType = roadSignType;
        this.roadSignCategory = roadSignCategory;
        this.isPrioritySign = z;
        this.generalWarningType = generalWarningRoadSignType;
        this.vehicleTypes = list;
        this.weatherType = weatherType;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RoadSign)) {
            return false;
        }
        RoadSign roadSign = (RoadSign) obj;
        return this.offsetInMeters == roadSign.offsetInMeters && Objects.equals(this.travelDirection, roadSign.travelDirection) && Objects.equals(this.roadSignType, roadSign.roadSignType) && Objects.equals(this.roadSignCategory, roadSign.roadSignCategory) && this.isPrioritySign == roadSign.isPrioritySign && Objects.equals(this.generalWarningType, roadSign.generalWarningType) && Objects.equals(this.vehicleTypes, roadSign.vehicleTypes) && Objects.equals(this.weatherType, roadSign.weatherType) && Objects.equals(this.localizedSignValue, roadSign.localizedSignValue) && Objects.equals(this.localizedPreWarning, roadSign.localizedPreWarning) && Objects.equals(this.localizedDuration, roadSign.localizedDuration) && Objects.equals(this.localizedValidityTime, roadSign.localizedValidityTime);
    }

    public int hashCode() {
        int i = (217 + this.offsetInMeters) * 31;
        TravelDirection travelDirection = this.travelDirection;
        int iHashCode = (i + (travelDirection != null ? travelDirection.hashCode() : 0)) * 31;
        RoadSignType roadSignType = this.roadSignType;
        int iHashCode2 = (iHashCode + (roadSignType != null ? roadSignType.hashCode() : 0)) * 31;
        RoadSignCategory roadSignCategory = this.roadSignCategory;
        int iHashCode3 = (((iHashCode2 + (roadSignCategory != null ? roadSignCategory.hashCode() : 0)) * 31) + (this.isPrioritySign ? 79 : 97)) * 31;
        GeneralWarningRoadSignType generalWarningRoadSignType = this.generalWarningType;
        int iHashCode4 = (iHashCode3 + (generalWarningRoadSignType != null ? generalWarningRoadSignType.hashCode() : 0)) * 31;
        List<RoadSignVehicleType> list = this.vehicleTypes;
        int iHashCode5 = (iHashCode4 + (list != null ? list.hashCode() : 0)) * 31;
        WeatherType weatherType = this.weatherType;
        int iHashCode6 = (iHashCode5 + (weatherType != null ? weatherType.hashCode() : 0)) * 31;
        LocalizedText localizedText = this.localizedSignValue;
        int iHashCode7 = (iHashCode6 + (localizedText != null ? localizedText.hashCode() : 0)) * 31;
        LocalizedText localizedText2 = this.localizedPreWarning;
        int iHashCode8 = (iHashCode7 + (localizedText2 != null ? localizedText2.hashCode() : 0)) * 31;
        LocalizedText localizedText3 = this.localizedDuration;
        int iHashCode9 = (iHashCode8 + (localizedText3 != null ? localizedText3.hashCode() : 0)) * 31;
        LocalizedText localizedText4 = this.localizedValidityTime;
        return iHashCode9 + (localizedText4 != null ? localizedText4.hashCode() : 0);
    }
}
