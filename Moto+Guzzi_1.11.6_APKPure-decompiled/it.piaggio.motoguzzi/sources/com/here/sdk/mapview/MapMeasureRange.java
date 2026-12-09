package com.here.sdk.mapview;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class MapMeasureRange {
    public final MapMeasure.Kind kind;
    public final double maximumValue;
    public final double minimumValue;

    private static native MapMeasureRange create(MapMeasure.Kind kind, double d, double d2);

    public MapMeasureRange(MapMeasure.Kind kind, double d, double d2) {
        MapMeasureRange mapMeasureRangeCreate = create(kind, d, d2);
        this.kind = mapMeasureRangeCreate.kind;
        this.minimumValue = mapMeasureRangeCreate.minimumValue;
        this.maximumValue = mapMeasureRangeCreate.maximumValue;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MapMeasureRange)) {
            return false;
        }
        MapMeasureRange mapMeasureRange = (MapMeasureRange) obj;
        return Objects.equals(this.kind, mapMeasureRange.kind) && Double.compare(this.minimumValue, mapMeasureRange.minimumValue) == 0 && Double.compare(this.maximumValue, mapMeasureRange.maximumValue) == 0;
    }

    public int hashCode() {
        MapMeasure.Kind kind = this.kind;
        return ((((217 + (kind != null ? kind.hashCode() : 0)) * 31) + ((int) (Double.doubleToLongBits(this.minimumValue) ^ (Double.doubleToLongBits(this.minimumValue) >>> 32)))) * 31) + ((int) (Double.doubleToLongBits(this.maximumValue) ^ (Double.doubleToLongBits(this.maximumValue) >>> 32)));
    }
}
