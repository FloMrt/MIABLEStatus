package com.here.sdk.mapview;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class MapMeasure {
    public final Kind kind;
    public final double value;

    private static native MapMeasure create(Kind kind, double d);

    public enum Kind {
        DISTANCE_IN_METERS(0),
        ZOOM_LEVEL(1),
        SCALE(2);

        public final int value;

        Kind(int i) {
            this.value = i;
        }
    }

    public MapMeasure(Kind kind, double d) {
        MapMeasure mapMeasureCreate = create(kind, d);
        this.kind = mapMeasureCreate.kind;
        this.value = mapMeasureCreate.value;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MapMeasure)) {
            return false;
        }
        MapMeasure mapMeasure = (MapMeasure) obj;
        return Objects.equals(this.kind, mapMeasure.kind) && Double.compare(this.value, mapMeasure.value) == 0;
    }

    public int hashCode() {
        Kind kind = this.kind;
        return ((217 + (kind != null ? kind.hashCode() : 0)) * 31) + ((int) (Double.doubleToLongBits(this.value) ^ (Double.doubleToLongBits(this.value) >>> 32)));
    }
}
