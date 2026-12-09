package com.here.sdk.search;

import com.here.sdk.core.GeoBox;
import com.here.sdk.core.GeoCircle;
import com.here.sdk.core.GeoCoordinates;
import com.here.sdk.core.GeoCorridor;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class CategoryQuery {
    public Area area;
    public List<PlaceCategory> categories;
    public List<PlaceCategory> excludeCategories;
    public List<PlaceChain> excludeChains;
    public List<PlaceFoodType> excludeFoodTypes;
    public String filter;
    public List<PlaceChain> includeChains;
    public List<PlaceFoodType> includeFoodTypes;
    public PlaceFilter placeFilter;

    private static native CategoryQuery make(PlaceCategory placeCategory, Area area);

    private static native CategoryQuery make(PlaceCategory placeCategory, String str, Area area);

    private static native CategoryQuery make(List<PlaceCategory> list, Area area);

    private static native CategoryQuery make(List<PlaceCategory> list, String str, Area area);

    public static final class Area {
        public final GeoCoordinates areaCenter;
        public final GeoBox boxArea;
        public final GeoCircle circleArea;
        public final GeoCorridor corridorArea;

        private static native Area make(GeoCoordinates geoCoordinates);

        private static native Area make(GeoCoordinates geoCoordinates, GeoBox geoBox);

        private static native Area make(GeoCoordinates geoCoordinates, GeoCircle geoCircle);

        private static native Area make(GeoCorridor geoCorridor, GeoCoordinates geoCoordinates);

        public Area(GeoCoordinates geoCoordinates) {
            Area areaMake = make(geoCoordinates);
            this.areaCenter = areaMake.areaCenter;
            this.boxArea = areaMake.boxArea;
            this.circleArea = areaMake.circleArea;
            this.corridorArea = areaMake.corridorArea;
        }

        public Area(GeoCoordinates geoCoordinates, GeoBox geoBox) {
            Area areaMake = make(geoCoordinates, geoBox);
            this.areaCenter = areaMake.areaCenter;
            this.boxArea = areaMake.boxArea;
            this.circleArea = areaMake.circleArea;
            this.corridorArea = areaMake.corridorArea;
        }

        public Area(GeoCoordinates geoCoordinates, GeoCircle geoCircle) {
            Area areaMake = make(geoCoordinates, geoCircle);
            this.areaCenter = areaMake.areaCenter;
            this.boxArea = areaMake.boxArea;
            this.circleArea = areaMake.circleArea;
            this.corridorArea = areaMake.corridorArea;
        }

        public Area(GeoCorridor geoCorridor, GeoCoordinates geoCoordinates) {
            Area areaMake = make(geoCorridor, geoCoordinates);
            this.areaCenter = areaMake.areaCenter;
            this.boxArea = areaMake.boxArea;
            this.circleArea = areaMake.circleArea;
            this.corridorArea = areaMake.corridorArea;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Area)) {
                return false;
            }
            Area area = (Area) obj;
            return Objects.equals(this.areaCenter, area.areaCenter) && Objects.equals(this.boxArea, area.boxArea) && Objects.equals(this.circleArea, area.circleArea) && Objects.equals(this.corridorArea, area.corridorArea);
        }

        public int hashCode() {
            GeoCoordinates geoCoordinates = this.areaCenter;
            int iHashCode = (217 + (geoCoordinates != null ? geoCoordinates.hashCode() : 0)) * 31;
            GeoBox geoBox = this.boxArea;
            int iHashCode2 = (iHashCode + (geoBox != null ? geoBox.hashCode() : 0)) * 31;
            GeoCircle geoCircle = this.circleArea;
            int iHashCode3 = (iHashCode2 + (geoCircle != null ? geoCircle.hashCode() : 0)) * 31;
            GeoCorridor geoCorridor = this.corridorArea;
            return iHashCode3 + (geoCorridor != null ? geoCorridor.hashCode() : 0);
        }
    }

    public CategoryQuery(PlaceCategory placeCategory, Area area) {
        CategoryQuery categoryQueryMake = make(placeCategory, area);
        this.categories = categoryQueryMake.categories;
        this.excludeCategories = categoryQueryMake.excludeCategories;
        this.includeChains = categoryQueryMake.includeChains;
        this.excludeChains = categoryQueryMake.excludeChains;
        this.includeFoodTypes = categoryQueryMake.includeFoodTypes;
        this.excludeFoodTypes = categoryQueryMake.excludeFoodTypes;
        this.filter = categoryQueryMake.filter;
        this.placeFilter = categoryQueryMake.placeFilter;
        this.area = categoryQueryMake.area;
    }

    public CategoryQuery(List<PlaceCategory> list, Area area) {
        CategoryQuery categoryQueryMake = make(list, area);
        this.categories = categoryQueryMake.categories;
        this.excludeCategories = categoryQueryMake.excludeCategories;
        this.includeChains = categoryQueryMake.includeChains;
        this.excludeChains = categoryQueryMake.excludeChains;
        this.includeFoodTypes = categoryQueryMake.includeFoodTypes;
        this.excludeFoodTypes = categoryQueryMake.excludeFoodTypes;
        this.filter = categoryQueryMake.filter;
        this.placeFilter = categoryQueryMake.placeFilter;
        this.area = categoryQueryMake.area;
    }

    public CategoryQuery(PlaceCategory placeCategory, String str, Area area) {
        CategoryQuery categoryQueryMake = make(placeCategory, str, area);
        this.categories = categoryQueryMake.categories;
        this.excludeCategories = categoryQueryMake.excludeCategories;
        this.includeChains = categoryQueryMake.includeChains;
        this.excludeChains = categoryQueryMake.excludeChains;
        this.includeFoodTypes = categoryQueryMake.includeFoodTypes;
        this.excludeFoodTypes = categoryQueryMake.excludeFoodTypes;
        this.filter = categoryQueryMake.filter;
        this.placeFilter = categoryQueryMake.placeFilter;
        this.area = categoryQueryMake.area;
    }

    public CategoryQuery(List<PlaceCategory> list, String str, Area area) {
        CategoryQuery categoryQueryMake = make(list, str, area);
        this.categories = categoryQueryMake.categories;
        this.excludeCategories = categoryQueryMake.excludeCategories;
        this.includeChains = categoryQueryMake.includeChains;
        this.excludeChains = categoryQueryMake.excludeChains;
        this.includeFoodTypes = categoryQueryMake.includeFoodTypes;
        this.excludeFoodTypes = categoryQueryMake.excludeFoodTypes;
        this.filter = categoryQueryMake.filter;
        this.placeFilter = categoryQueryMake.placeFilter;
        this.area = categoryQueryMake.area;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CategoryQuery)) {
            return false;
        }
        CategoryQuery categoryQuery = (CategoryQuery) obj;
        return Objects.equals(this.categories, categoryQuery.categories) && Objects.equals(this.excludeCategories, categoryQuery.excludeCategories) && Objects.equals(this.includeChains, categoryQuery.includeChains) && Objects.equals(this.excludeChains, categoryQuery.excludeChains) && Objects.equals(this.includeFoodTypes, categoryQuery.includeFoodTypes) && Objects.equals(this.excludeFoodTypes, categoryQuery.excludeFoodTypes) && Objects.equals(this.filter, categoryQuery.filter) && Objects.equals(this.placeFilter, categoryQuery.placeFilter) && Objects.equals(this.area, categoryQuery.area);
    }

    public int hashCode() {
        List<PlaceCategory> list = this.categories;
        int iHashCode = (217 + (list != null ? list.hashCode() : 0)) * 31;
        List<PlaceCategory> list2 = this.excludeCategories;
        int iHashCode2 = (iHashCode + (list2 != null ? list2.hashCode() : 0)) * 31;
        List<PlaceChain> list3 = this.includeChains;
        int iHashCode3 = (iHashCode2 + (list3 != null ? list3.hashCode() : 0)) * 31;
        List<PlaceChain> list4 = this.excludeChains;
        int iHashCode4 = (iHashCode3 + (list4 != null ? list4.hashCode() : 0)) * 31;
        List<PlaceFoodType> list5 = this.includeFoodTypes;
        int iHashCode5 = (iHashCode4 + (list5 != null ? list5.hashCode() : 0)) * 31;
        List<PlaceFoodType> list6 = this.excludeFoodTypes;
        int iHashCode6 = (iHashCode5 + (list6 != null ? list6.hashCode() : 0)) * 31;
        String str = this.filter;
        int iHashCode7 = (iHashCode6 + (str != null ? str.hashCode() : 0)) * 31;
        PlaceFilter placeFilter = this.placeFilter;
        int iHashCode8 = (iHashCode7 + (placeFilter != null ? placeFilter.hashCode() : 0)) * 31;
        Area area = this.area;
        return iHashCode8 + (area != null ? area.hashCode() : 0);
    }
}
