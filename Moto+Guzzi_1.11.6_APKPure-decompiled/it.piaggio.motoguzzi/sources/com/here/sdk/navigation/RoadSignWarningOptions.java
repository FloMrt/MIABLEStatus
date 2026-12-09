package com.here.sdk.navigation;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class RoadSignWarningOptions {
    public List<RoadSignType> typesFilter = new ArrayList();
    public List<RoadSignCategory> categoriesFilter = new ArrayList();
    public List<GeneralWarningRoadSignType> generalWarningTypesFilter = new ArrayList();
    public List<RoadSignVehicleType> vehicleTypesFilter = new ArrayList();

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RoadSignWarningOptions)) {
            return false;
        }
        RoadSignWarningOptions roadSignWarningOptions = (RoadSignWarningOptions) obj;
        return Objects.equals(this.typesFilter, roadSignWarningOptions.typesFilter) && Objects.equals(this.categoriesFilter, roadSignWarningOptions.categoriesFilter) && Objects.equals(this.generalWarningTypesFilter, roadSignWarningOptions.generalWarningTypesFilter) && Objects.equals(this.vehicleTypesFilter, roadSignWarningOptions.vehicleTypesFilter);
    }

    public int hashCode() {
        List<RoadSignType> list = this.typesFilter;
        int iHashCode = (217 + (list != null ? list.hashCode() : 0)) * 31;
        List<RoadSignCategory> list2 = this.categoriesFilter;
        int iHashCode2 = (iHashCode + (list2 != null ? list2.hashCode() : 0)) * 31;
        List<GeneralWarningRoadSignType> list3 = this.generalWarningTypesFilter;
        int iHashCode3 = (iHashCode2 + (list3 != null ? list3.hashCode() : 0)) * 31;
        List<RoadSignVehicleType> list4 = this.vehicleTypesFilter;
        return iHashCode3 + (list4 != null ? list4.hashCode() : 0);
    }
}
