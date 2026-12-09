package com.here.sdk.navigation;

import com.here.sdk.core.GeoCoordinates;
import com.here.sdk.routing.SegmentReference;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class MapMatchedLocation {
    public Double bearingInDegrees;
    public GeoCoordinates coordinates;
    public SegmentReference segmentReference = new SegmentReference();
    public long segmentOffsetInCentimeters = 0;
    public double confidence = 0.0d;
    public boolean isDrivingInTheWrongWay = false;
    public Double horizontalAccuracyInMeters = null;

    public MapMatchedLocation(GeoCoordinates geoCoordinates, Double d) {
        this.coordinates = geoCoordinates;
        this.bearingInDegrees = d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MapMatchedLocation)) {
            return false;
        }
        MapMatchedLocation mapMatchedLocation = (MapMatchedLocation) obj;
        return Objects.equals(this.coordinates, mapMatchedLocation.coordinates) && Objects.equals(this.bearingInDegrees, mapMatchedLocation.bearingInDegrees) && Objects.equals(this.segmentReference, mapMatchedLocation.segmentReference) && this.segmentOffsetInCentimeters == mapMatchedLocation.segmentOffsetInCentimeters && Double.compare(this.confidence, mapMatchedLocation.confidence) == 0 && this.isDrivingInTheWrongWay == mapMatchedLocation.isDrivingInTheWrongWay && Objects.equals(this.horizontalAccuracyInMeters, mapMatchedLocation.horizontalAccuracyInMeters);
    }

    public int hashCode() {
        GeoCoordinates geoCoordinates = this.coordinates;
        int iHashCode = (217 + (geoCoordinates != null ? geoCoordinates.hashCode() : 0)) * 31;
        Double d = this.bearingInDegrees;
        int iHashCode2 = (iHashCode + (d != null ? d.hashCode() : 0)) * 31;
        SegmentReference segmentReference = this.segmentReference;
        int iHashCode3 = segmentReference != null ? segmentReference.hashCode() : 0;
        long j = this.segmentOffsetInCentimeters;
        int iDoubleToLongBits = (((((((iHashCode2 + iHashCode3) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (Double.doubleToLongBits(this.confidence) ^ (Double.doubleToLongBits(this.confidence) >>> 32)))) * 31) + (this.isDrivingInTheWrongWay ? 79 : 97)) * 31;
        Double d2 = this.horizontalAccuracyInMeters;
        return iDoubleToLongBits + (d2 != null ? d2.hashCode() : 0);
    }
}
