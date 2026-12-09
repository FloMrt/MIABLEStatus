package com.here.sdk.routing;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class TollOptions {
    public List<String> transponders = new ArrayList();
    public VehicleCategory vehicleCategory = null;
    public EmissionType emissionType = null;
    public Integer co2Class = null;

    public enum VehicleCategory {
        MINIBUS(0);

        public final int value;

        VehicleCategory(int i) {
            this.value = i;
        }
    }

    public enum EmissionType {
        EURO1(0),
        EURO2(1),
        EURO3(2),
        EURO4(3),
        EURO5(4),
        EURO6(5),
        EURO_EEV(6);

        public final int value;

        EmissionType(int i) {
            this.value = i;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TollOptions)) {
            return false;
        }
        TollOptions tollOptions = (TollOptions) obj;
        return Objects.equals(this.transponders, tollOptions.transponders) && Objects.equals(this.vehicleCategory, tollOptions.vehicleCategory) && Objects.equals(this.emissionType, tollOptions.emissionType) && Objects.equals(this.co2Class, tollOptions.co2Class);
    }

    public int hashCode() {
        List<String> list = this.transponders;
        int iHashCode = (217 + (list != null ? list.hashCode() : 0)) * 31;
        VehicleCategory vehicleCategory = this.vehicleCategory;
        int iHashCode2 = (iHashCode + (vehicleCategory != null ? vehicleCategory.hashCode() : 0)) * 31;
        EmissionType emissionType = this.emissionType;
        int iHashCode3 = (iHashCode2 + (emissionType != null ? emissionType.hashCode() : 0)) * 31;
        Integer num = this.co2Class;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }
}
