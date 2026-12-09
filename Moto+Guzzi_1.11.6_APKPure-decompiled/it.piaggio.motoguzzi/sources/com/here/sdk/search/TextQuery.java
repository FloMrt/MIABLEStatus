package com.here.sdk.search;

import com.here.sdk.core.CountryCode;
import com.here.sdk.core.GeoBox;
import com.here.sdk.core.GeoCircle;
import com.here.sdk.core.GeoCoordinates;
import com.here.sdk.core.GeoCorridor;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class TextQuery {
    public Area area;
    public PlaceFilter placeFilter;
    public String query;

    private static native TextQuery make(String str, Area area);

    public static final class Area {
        public final GeoCoordinates areaCenter;
        public final GeoBox boxArea;
        public final GeoCircle circleArea;
        public final GeoCorridor corridorArea;
        public final List<CountryCode> countries;

        private static native Area make(GeoBox geoBox);

        private static native Area make(GeoCircle geoCircle);

        private static native Area make(GeoCoordinates geoCoordinates);

        private static native Area make(GeoCorridor geoCorridor, GeoCoordinates geoCoordinates);

        private static native Area make(List<CountryCode> list, GeoCoordinates geoCoordinates);

        public Area(GeoCoordinates geoCoordinates) {
            Area areaMake = make(geoCoordinates);
            this.areaCenter = areaMake.areaCenter;
            this.boxArea = areaMake.boxArea;
            this.circleArea = areaMake.circleArea;
            this.corridorArea = areaMake.corridorArea;
            this.countries = areaMake.countries;
        }

        public Area(GeoBox geoBox) {
            Area areaMake = make(geoBox);
            this.areaCenter = areaMake.areaCenter;
            this.boxArea = areaMake.boxArea;
            this.circleArea = areaMake.circleArea;
            this.corridorArea = areaMake.corridorArea;
            this.countries = areaMake.countries;
        }

        public Area(GeoCircle geoCircle) {
            Area areaMake = make(geoCircle);
            this.areaCenter = areaMake.areaCenter;
            this.boxArea = areaMake.boxArea;
            this.circleArea = areaMake.circleArea;
            this.corridorArea = areaMake.corridorArea;
            this.countries = areaMake.countries;
        }

        public Area(GeoCorridor geoCorridor, GeoCoordinates geoCoordinates) {
            Area areaMake = make(geoCorridor, geoCoordinates);
            this.areaCenter = areaMake.areaCenter;
            this.boxArea = areaMake.boxArea;
            this.circleArea = areaMake.circleArea;
            this.corridorArea = areaMake.corridorArea;
            this.countries = areaMake.countries;
        }

        public Area(List<CountryCode> list, GeoCoordinates geoCoordinates) {
            Area areaMake = make(list, geoCoordinates);
            this.areaCenter = areaMake.areaCenter;
            this.boxArea = areaMake.boxArea;
            this.circleArea = areaMake.circleArea;
            this.corridorArea = areaMake.corridorArea;
            this.countries = areaMake.countries;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Area)) {
                return false;
            }
            Area area = (Area) obj;
            return Objects.equals(this.areaCenter, area.areaCenter) && Objects.equals(this.boxArea, area.boxArea) && Objects.equals(this.circleArea, area.circleArea) && Objects.equals(this.corridorArea, area.corridorArea) && Objects.equals(this.countries, area.countries);
        }

        public int hashCode() {
            GeoCoordinates geoCoordinates = this.areaCenter;
            int iHashCode = (217 + (geoCoordinates != null ? geoCoordinates.hashCode() : 0)) * 31;
            GeoBox geoBox = this.boxArea;
            int iHashCode2 = (iHashCode + (geoBox != null ? geoBox.hashCode() : 0)) * 31;
            GeoCircle geoCircle = this.circleArea;
            int iHashCode3 = (iHashCode2 + (geoCircle != null ? geoCircle.hashCode() : 0)) * 31;
            GeoCorridor geoCorridor = this.corridorArea;
            int iHashCode4 = (iHashCode3 + (geoCorridor != null ? geoCorridor.hashCode() : 0)) * 31;
            List<CountryCode> list = this.countries;
            return iHashCode4 + (list != null ? list.hashCode() : 0);
        }
    }

    public TextQuery(String str, Area area) {
        TextQuery textQueryMake = make(str, area);
        this.query = textQueryMake.query;
        this.area = textQueryMake.area;
        this.placeFilter = textQueryMake.placeFilter;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TextQuery)) {
            return false;
        }
        TextQuery textQuery = (TextQuery) obj;
        return Objects.equals(this.query, textQuery.query) && Objects.equals(this.area, textQuery.area) && Objects.equals(this.placeFilter, textQuery.placeFilter);
    }

    public int hashCode() {
        String str = this.query;
        int iHashCode = (217 + (str != null ? str.hashCode() : 0)) * 31;
        Area area = this.area;
        int iHashCode2 = (iHashCode + (area != null ? area.hashCode() : 0)) * 31;
        PlaceFilter placeFilter = this.placeFilter;
        return iHashCode2 + (placeFilter != null ? placeFilter.hashCode() : 0);
    }
}
