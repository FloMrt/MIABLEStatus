package com.here.sdk.navigation;

import com.here.sdk.routing.PaymentMethod;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class TollBooth {
    public List<PaymentMethod> paymentMethods;
    public List<TollCollectionMethod> tollCollectionMethods;

    public TollBooth(List<TollCollectionMethod> list, List<PaymentMethod> list2) {
        this.tollCollectionMethods = list;
        this.paymentMethods = list2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TollBooth)) {
            return false;
        }
        TollBooth tollBooth = (TollBooth) obj;
        return Objects.equals(this.tollCollectionMethods, tollBooth.tollCollectionMethods) && Objects.equals(this.paymentMethods, tollBooth.paymentMethods);
    }

    public int hashCode() {
        List<TollCollectionMethod> list = this.tollCollectionMethods;
        int iHashCode = (217 + (list != null ? list.hashCode() : 0)) * 31;
        List<PaymentMethod> list2 = this.paymentMethods;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }
}
