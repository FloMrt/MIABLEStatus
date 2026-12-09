package com.here.sdk.mapview;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class MapMeasureDependentRenderSize {
    public final MapMeasure.Kind measureKind;
    public final RenderSize.Unit sizeUnit;
    public final Map<Double, Double> sizes;

    private static native MapMeasureDependentRenderSize make(MapMeasure.Kind kind, RenderSize.Unit unit, Map<Double, Double> map) throws InstantiationException;

    private static native MapMeasureDependentRenderSize make(RenderSize.Unit unit, double d) throws InstantiationException;

    public enum InstantiationErrorCode {
        EMPTY_SIZES(1),
        NEGATIVE_MAP_MEASURE(2),
        NEGATIVE_SIZE(3);

        public final int value;

        InstantiationErrorCode(int i) {
            this.value = i;
        }
    }

    public static final class InstantiationException extends Exception {
        public final InstantiationErrorCode error;

        public InstantiationException(InstantiationErrorCode instantiationErrorCode) {
            super(instantiationErrorCode.toString());
            this.error = instantiationErrorCode;
        }
    }

    public MapMeasureDependentRenderSize(MapMeasure.Kind kind, RenderSize.Unit unit, Map<Double, Double> map) throws InstantiationException {
        MapMeasureDependentRenderSize mapMeasureDependentRenderSizeMake = make(kind, unit, map);
        this.measureKind = mapMeasureDependentRenderSizeMake.measureKind;
        this.sizeUnit = mapMeasureDependentRenderSizeMake.sizeUnit;
        this.sizes = mapMeasureDependentRenderSizeMake.sizes;
    }

    public MapMeasureDependentRenderSize(RenderSize.Unit unit, double d) throws InstantiationException {
        MapMeasureDependentRenderSize mapMeasureDependentRenderSizeMake = make(unit, d);
        this.measureKind = mapMeasureDependentRenderSizeMake.measureKind;
        this.sizeUnit = mapMeasureDependentRenderSizeMake.sizeUnit;
        this.sizes = mapMeasureDependentRenderSizeMake.sizes;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MapMeasureDependentRenderSize)) {
            return false;
        }
        MapMeasureDependentRenderSize mapMeasureDependentRenderSize = (MapMeasureDependentRenderSize) obj;
        return Objects.equals(this.measureKind, mapMeasureDependentRenderSize.measureKind) && Objects.equals(this.sizeUnit, mapMeasureDependentRenderSize.sizeUnit) && Objects.equals(this.sizes, mapMeasureDependentRenderSize.sizes);
    }

    public int hashCode() {
        MapMeasure.Kind kind = this.measureKind;
        int iHashCode = (217 + (kind != null ? kind.hashCode() : 0)) * 31;
        RenderSize.Unit unit = this.sizeUnit;
        int iHashCode2 = (iHashCode + (unit != null ? unit.hashCode() : 0)) * 31;
        Map<Double, Double> map = this.sizes;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }
}
