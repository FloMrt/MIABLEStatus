package com.here.sdk.routing;

import com.here.sdk.core.TimeRule;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class TollFare {
    public String currency;
    public List<PaymentMethod> paymentMethods;
    public double price;
    public TimeRule timeRule;
    public List<String> transponders;

    public TollFare(String str, double d, List<PaymentMethod> list) {
        this.currency = str;
        this.price = d;
        this.paymentMethods = list;
        this.timeRule = null;
        this.transponders = new ArrayList();
    }

    public TollFare(String str, double d, List<PaymentMethod> list, TimeRule timeRule) {
        this.currency = str;
        this.price = d;
        this.paymentMethods = list;
        this.timeRule = timeRule;
        this.transponders = new ArrayList();
    }

    public TollFare(String str, double d, List<PaymentMethod> list, TimeRule timeRule, List<String> list2) {
        this.currency = str;
        this.price = d;
        this.paymentMethods = list;
        this.timeRule = timeRule;
        this.transponders = list2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TollFare)) {
            return false;
        }
        TollFare tollFare = (TollFare) obj;
        return Objects.equals(this.currency, tollFare.currency) && Double.compare(this.price, tollFare.price) == 0 && Objects.equals(this.paymentMethods, tollFare.paymentMethods) && Objects.equals(this.timeRule, tollFare.timeRule) && Objects.equals(this.transponders, tollFare.transponders);
    }

    public int hashCode() {
        String str = this.currency;
        int iHashCode = (((217 + (str != null ? str.hashCode() : 0)) * 31) + ((int) (Double.doubleToLongBits(this.price) ^ (Double.doubleToLongBits(this.price) >>> 32)))) * 31;
        List<PaymentMethod> list = this.paymentMethods;
        int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
        TimeRule timeRule = this.timeRule;
        int iHashCode3 = (iHashCode2 + (timeRule != null ? timeRule.hashCode() : 0)) * 31;
        List<String> list2 = this.transponders;
        return iHashCode3 + (list2 != null ? list2.hashCode() : 0);
    }
}
