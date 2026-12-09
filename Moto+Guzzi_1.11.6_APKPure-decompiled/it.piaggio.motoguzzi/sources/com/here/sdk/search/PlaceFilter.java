package com.here.sdk.search;

import com.here.sdk.core.CurrentType;
import com.here.sdk.transport.FuelType;
import com.here.sdk.transport.TruckClass;
import com.here.sdk.transport.TruckFuelType;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class PlaceFilter {
    public List<FuelType> fuelTypes = new ArrayList();
    public List<TruckFuelType> truckFuelTypes = new ArrayList();
    public TruckClass truckClass = null;
    public Ev ev = new Ev();

    public static final class Ev {
        public List<String> supplierNames = new ArrayList();
        public List<String> connectorTypeIDs = new ArrayList();
        public Double minPowerInKilowatts = null;
        public List<String> eMobilityServiceProviderPartnerIDs = new ArrayList();
        public CurrentType currentType = null;

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Ev)) {
                return false;
            }
            Ev ev = (Ev) obj;
            return Objects.equals(this.supplierNames, ev.supplierNames) && Objects.equals(this.connectorTypeIDs, ev.connectorTypeIDs) && Objects.equals(this.minPowerInKilowatts, ev.minPowerInKilowatts) && Objects.equals(this.eMobilityServiceProviderPartnerIDs, ev.eMobilityServiceProviderPartnerIDs) && Objects.equals(this.currentType, ev.currentType);
        }

        public int hashCode() {
            List<String> list = this.supplierNames;
            int iHashCode = (217 + (list != null ? list.hashCode() : 0)) * 31;
            List<String> list2 = this.connectorTypeIDs;
            int iHashCode2 = (iHashCode + (list2 != null ? list2.hashCode() : 0)) * 31;
            Double d = this.minPowerInKilowatts;
            int iHashCode3 = (iHashCode2 + (d != null ? d.hashCode() : 0)) * 31;
            List<String> list3 = this.eMobilityServiceProviderPartnerIDs;
            int iHashCode4 = (iHashCode3 + (list3 != null ? list3.hashCode() : 0)) * 31;
            CurrentType currentType = this.currentType;
            return iHashCode4 + (currentType != null ? currentType.hashCode() : 0);
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PlaceFilter)) {
            return false;
        }
        PlaceFilter placeFilter = (PlaceFilter) obj;
        return Objects.equals(this.fuelTypes, placeFilter.fuelTypes) && Objects.equals(this.truckFuelTypes, placeFilter.truckFuelTypes) && Objects.equals(this.truckClass, placeFilter.truckClass) && Objects.equals(this.ev, placeFilter.ev);
    }

    public int hashCode() {
        List<FuelType> list = this.fuelTypes;
        int iHashCode = (217 + (list != null ? list.hashCode() : 0)) * 31;
        List<TruckFuelType> list2 = this.truckFuelTypes;
        int iHashCode2 = (iHashCode + (list2 != null ? list2.hashCode() : 0)) * 31;
        TruckClass truckClass = this.truckClass;
        int iHashCode3 = (iHashCode2 + (truckClass != null ? truckClass.hashCode() : 0)) * 31;
        Ev ev = this.ev;
        return iHashCode3 + (ev != null ? ev.hashCode() : 0);
    }
}
