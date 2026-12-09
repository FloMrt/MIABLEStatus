package com.here.sdk.mapdata;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class PhysicalAttributes {
    public boolean isDirtRoad = false;
    public boolean isTunnel = false;
    public boolean isBridge = false;
    public boolean isPrivate = false;

    @Deprecated
    public boolean isDividedRoad = false;
    public boolean isRoundabout = false;
    public boolean isMultiplyDigitized = false;
    public RoadDivider divider = null;
    public boolean isBoatFerry = false;
    public boolean isRailFerry = false;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PhysicalAttributes)) {
            return false;
        }
        PhysicalAttributes physicalAttributes = (PhysicalAttributes) obj;
        return this.isDirtRoad == physicalAttributes.isDirtRoad && this.isTunnel == physicalAttributes.isTunnel && this.isBridge == physicalAttributes.isBridge && this.isPrivate == physicalAttributes.isPrivate && this.isDividedRoad == physicalAttributes.isDividedRoad && this.isRoundabout == physicalAttributes.isRoundabout && this.isMultiplyDigitized == physicalAttributes.isMultiplyDigitized && Objects.equals(this.divider, physicalAttributes.divider) && this.isBoatFerry == physicalAttributes.isBoatFerry && this.isRailFerry == physicalAttributes.isRailFerry;
    }

    public int hashCode() {
        int i = (((((((((((((217 + (this.isDirtRoad ? 79 : 97)) * 31) + (this.isTunnel ? 79 : 97)) * 31) + (this.isBridge ? 79 : 97)) * 31) + (this.isPrivate ? 79 : 97)) * 31) + (this.isDividedRoad ? 79 : 97)) * 31) + (this.isRoundabout ? 79 : 97)) * 31) + (this.isMultiplyDigitized ? 79 : 97)) * 31;
        RoadDivider roadDivider = this.divider;
        return ((((i + (roadDivider != null ? roadDivider.hashCode() : 0)) * 31) + (this.isBoatFerry ? 79 : 97)) * 31) + (this.isRailFerry ? 79 : 97);
    }
}
