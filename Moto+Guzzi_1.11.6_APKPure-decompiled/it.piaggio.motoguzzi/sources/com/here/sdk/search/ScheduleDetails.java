package com.here.sdk.search;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class ScheduleDetails {
    public String duration;
    public String recurrence;
    public String start;

    public ScheduleDetails(String str, String str2, String str3) {
        this.start = str;
        this.duration = str2;
        this.recurrence = str3;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ScheduleDetails)) {
            return false;
        }
        ScheduleDetails scheduleDetails = (ScheduleDetails) obj;
        return Objects.equals(this.start, scheduleDetails.start) && Objects.equals(this.duration, scheduleDetails.duration) && Objects.equals(this.recurrence, scheduleDetails.recurrence);
    }

    public int hashCode() {
        String str = this.start;
        int iHashCode = (217 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.duration;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.recurrence;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }
}
