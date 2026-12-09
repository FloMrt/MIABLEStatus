package com.here.sdk.search;

import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class OpeningHours {
    public List<PlaceCategory> categories;
    public boolean isOpen;
    public List<ScheduleDetails> scheduleDetailsList;
    public List<String> text;

    public OpeningHours(List<String> list, boolean z, List<ScheduleDetails> list2, List<PlaceCategory> list3) {
        this.text = list;
        this.isOpen = z;
        this.scheduleDetailsList = list2;
        this.categories = list3;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OpeningHours)) {
            return false;
        }
        OpeningHours openingHours = (OpeningHours) obj;
        return Objects.equals(this.text, openingHours.text) && this.isOpen == openingHours.isOpen && Objects.equals(this.scheduleDetailsList, openingHours.scheduleDetailsList) && Objects.equals(this.categories, openingHours.categories);
    }

    public int hashCode() {
        List<String> list = this.text;
        int iHashCode = (((217 + (list != null ? list.hashCode() : 0)) * 31) + (this.isOpen ? 79 : 97)) * 31;
        List<ScheduleDetails> list2 = this.scheduleDetailsList;
        int iHashCode2 = (iHashCode + (list2 != null ? list2.hashCode() : 0)) * 31;
        List<PlaceCategory> list3 = this.categories;
        return iHashCode2 + (list3 != null ? list3.hashCode() : 0);
    }
}
