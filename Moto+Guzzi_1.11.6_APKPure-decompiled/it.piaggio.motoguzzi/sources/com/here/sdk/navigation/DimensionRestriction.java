package com.here.sdk.navigation;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class DimensionRestriction {
    public DimensionRestrictionType type;
    public int valueInCentimeters;

    public DimensionRestriction(int i, DimensionRestrictionType dimensionRestrictionType) {
        this.valueInCentimeters = i;
        this.type = dimensionRestrictionType;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DimensionRestriction)) {
            return false;
        }
        DimensionRestriction dimensionRestriction = (DimensionRestriction) obj;
        return this.valueInCentimeters == dimensionRestriction.valueInCentimeters && Objects.equals(this.type, dimensionRestriction.type);
    }

    public int hashCode() {
        int i = (217 + this.valueInCentimeters) * 31;
        DimensionRestrictionType dimensionRestrictionType = this.type;
        return i + (dimensionRestrictionType != null ? dimensionRestrictionType.hashCode() : 0);
    }
}
