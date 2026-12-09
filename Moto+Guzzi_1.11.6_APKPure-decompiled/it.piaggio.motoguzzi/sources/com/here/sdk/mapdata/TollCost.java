package com.here.sdk.mapdata;

import com.here.sdk.routing.PaymentMethod;
import com.here.sdk.transport.VehicleProfile;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class TollCost {
    public String currency;
    public double price = 0.0d;
    public List<PaymentMethod> paymentMethods = new ArrayList();
    public boolean isPriceCalculatedPerKilometer = false;
    public List<VehicleProfile> vehicleProfiles = new ArrayList();

    public TollCost(String str) {
        this.currency = str;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TollCost)) {
            return false;
        }
        TollCost tollCost = (TollCost) obj;
        return Objects.equals(this.currency, tollCost.currency) && Double.compare(this.price, tollCost.price) == 0 && Objects.equals(this.paymentMethods, tollCost.paymentMethods) && this.isPriceCalculatedPerKilometer == tollCost.isPriceCalculatedPerKilometer && Objects.equals(this.vehicleProfiles, tollCost.vehicleProfiles);
    }

    public int hashCode() {
        String str = this.currency;
        int iHashCode = (((217 + (str != null ? str.hashCode() : 0)) * 31) + ((int) (Double.doubleToLongBits(this.price) ^ (Double.doubleToLongBits(this.price) >>> 32)))) * 31;
        List<PaymentMethod> list = this.paymentMethods;
        int iHashCode2 = (((iHashCode + (list != null ? list.hashCode() : 0)) * 31) + (this.isPriceCalculatedPerKilometer ? 79 : 97)) * 31;
        List<VehicleProfile> list2 = this.vehicleProfiles;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }
}
