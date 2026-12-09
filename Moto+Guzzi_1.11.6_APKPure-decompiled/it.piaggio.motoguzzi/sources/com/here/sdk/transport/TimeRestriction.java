package com.here.sdk.transport;

import com.here.sdk.core.TimeRule;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class TimeRestriction {
    public Category category = Category.PROHIBITED;
    public List<TransportType> applicability = new ArrayList();
    public TimeRule timeRule = null;

    public enum Category {
        PROHIBITED(0),
        SEASONAL(1);

        public final int value;

        Category(int i) {
            this.value = i;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TimeRestriction)) {
            return false;
        }
        TimeRestriction timeRestriction = (TimeRestriction) obj;
        return Objects.equals(this.category, timeRestriction.category) && Objects.equals(this.applicability, timeRestriction.applicability) && Objects.equals(this.timeRule, timeRestriction.timeRule);
    }

    public int hashCode() {
        Category category = this.category;
        int iHashCode = (217 + (category != null ? category.hashCode() : 0)) * 31;
        List<TransportType> list = this.applicability;
        int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
        TimeRule timeRule = this.timeRule;
        return iHashCode2 + (timeRule != null ? timeRule.hashCode() : 0);
    }
}
