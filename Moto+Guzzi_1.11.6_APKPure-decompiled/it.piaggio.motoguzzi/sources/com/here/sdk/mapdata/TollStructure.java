package com.here.sdk.mapdata;

import com.here.sdk.routing.PaymentMethod;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class TollStructure {
    public List<PaymentMethod> paymentMethods;
    public List<TollStructureType> structureTypes;

    public TollStructure(List<TollStructureType> list, List<PaymentMethod> list2) {
        this.structureTypes = list;
        this.paymentMethods = list2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TollStructure)) {
            return false;
        }
        TollStructure tollStructure = (TollStructure) obj;
        return Objects.equals(this.structureTypes, tollStructure.structureTypes) && Objects.equals(this.paymentMethods, tollStructure.paymentMethods);
    }

    public int hashCode() {
        List<TollStructureType> list = this.structureTypes;
        int iHashCode = (217 + (list != null ? list.hashCode() : 0)) * 31;
        List<PaymentMethod> list2 = this.paymentMethods;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }
}
