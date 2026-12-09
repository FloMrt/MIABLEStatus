package com.here.sdk.mapdata;

/* JADX INFO: loaded from: classes4.dex */
public final class SegmentDataLoaderOptions {
    public boolean loadTravelDirection = false;
    public boolean loadFunctionalRoadClass = false;

    @Deprecated
    public boolean loadAllowedTransportModes = false;
    public boolean loadTransportModesAccess = false;
    public boolean loadSpeedLimits = false;
    public boolean loadBaseSpeeds = false;
    public boolean loadLocalRoadCharacteristics = false;
    public boolean loadStreetNamesAndRoadNumbers = false;
    public boolean loadRoadAttributes = false;
    public boolean loadTrafficSignals = false;
    public boolean loadRoadSigns = false;
    public boolean loadAdministrativeRules = false;
    public boolean loadRailwayCrossings = false;
    public boolean loadUrban = false;
    public boolean loadSpecialSpeedSituations = false;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SegmentDataLoaderOptions)) {
            return false;
        }
        SegmentDataLoaderOptions segmentDataLoaderOptions = (SegmentDataLoaderOptions) obj;
        return this.loadTravelDirection == segmentDataLoaderOptions.loadTravelDirection && this.loadFunctionalRoadClass == segmentDataLoaderOptions.loadFunctionalRoadClass && this.loadAllowedTransportModes == segmentDataLoaderOptions.loadAllowedTransportModes && this.loadTransportModesAccess == segmentDataLoaderOptions.loadTransportModesAccess && this.loadSpeedLimits == segmentDataLoaderOptions.loadSpeedLimits && this.loadBaseSpeeds == segmentDataLoaderOptions.loadBaseSpeeds && this.loadLocalRoadCharacteristics == segmentDataLoaderOptions.loadLocalRoadCharacteristics && this.loadStreetNamesAndRoadNumbers == segmentDataLoaderOptions.loadStreetNamesAndRoadNumbers && this.loadRoadAttributes == segmentDataLoaderOptions.loadRoadAttributes && this.loadTrafficSignals == segmentDataLoaderOptions.loadTrafficSignals && this.loadRoadSigns == segmentDataLoaderOptions.loadRoadSigns && this.loadAdministrativeRules == segmentDataLoaderOptions.loadAdministrativeRules && this.loadRailwayCrossings == segmentDataLoaderOptions.loadRailwayCrossings && this.loadUrban == segmentDataLoaderOptions.loadUrban && this.loadSpecialSpeedSituations == segmentDataLoaderOptions.loadSpecialSpeedSituations;
    }

    public int hashCode() {
        return ((((((((((((((((((((((((((((217 + (this.loadTravelDirection ? 79 : 97)) * 31) + (this.loadFunctionalRoadClass ? 79 : 97)) * 31) + (this.loadAllowedTransportModes ? 79 : 97)) * 31) + (this.loadTransportModesAccess ? 79 : 97)) * 31) + (this.loadSpeedLimits ? 79 : 97)) * 31) + (this.loadBaseSpeeds ? 79 : 97)) * 31) + (this.loadLocalRoadCharacteristics ? 79 : 97)) * 31) + (this.loadStreetNamesAndRoadNumbers ? 79 : 97)) * 31) + (this.loadRoadAttributes ? 79 : 97)) * 31) + (this.loadTrafficSignals ? 79 : 97)) * 31) + (this.loadRoadSigns ? 79 : 97)) * 31) + (this.loadAdministrativeRules ? 79 : 97)) * 31) + (this.loadRailwayCrossings ? 79 : 97)) * 31) + (this.loadUrban ? 79 : 97)) * 31) + (this.loadSpecialSpeedSituations ? 79 : 97);
    }
}
