package com.here.sdk.routing;

import com.here.sdk.core.GeoBox;
import com.here.sdk.core.GeoCorridor;
import com.here.sdk.core.GeoPolygon;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class AvoidBoundingBoxAreaOptions {
    public GeoBox avoidBoundingBoxArea;
    public List<GeoBox> boundingBoxExceptionAreas = new ArrayList();
    public List<GeoPolygon> polygonExceptionAreas = new ArrayList();
    public List<GeoCorridor> corridorExceptionAreas = new ArrayList();

    public AvoidBoundingBoxAreaOptions(GeoBox geoBox) {
        this.avoidBoundingBoxArea = geoBox;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AvoidBoundingBoxAreaOptions)) {
            return false;
        }
        AvoidBoundingBoxAreaOptions avoidBoundingBoxAreaOptions = (AvoidBoundingBoxAreaOptions) obj;
        return Objects.equals(this.avoidBoundingBoxArea, avoidBoundingBoxAreaOptions.avoidBoundingBoxArea) && Objects.equals(this.boundingBoxExceptionAreas, avoidBoundingBoxAreaOptions.boundingBoxExceptionAreas) && Objects.equals(this.polygonExceptionAreas, avoidBoundingBoxAreaOptions.polygonExceptionAreas) && Objects.equals(this.corridorExceptionAreas, avoidBoundingBoxAreaOptions.corridorExceptionAreas);
    }

    public int hashCode() {
        GeoBox geoBox = this.avoidBoundingBoxArea;
        int iHashCode = (217 + (geoBox != null ? geoBox.hashCode() : 0)) * 31;
        List<GeoBox> list = this.boundingBoxExceptionAreas;
        int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
        List<GeoPolygon> list2 = this.polygonExceptionAreas;
        int iHashCode3 = (iHashCode2 + (list2 != null ? list2.hashCode() : 0)) * 31;
        List<GeoCorridor> list3 = this.corridorExceptionAreas;
        return iHashCode3 + (list3 != null ? list3.hashCode() : 0);
    }
}
