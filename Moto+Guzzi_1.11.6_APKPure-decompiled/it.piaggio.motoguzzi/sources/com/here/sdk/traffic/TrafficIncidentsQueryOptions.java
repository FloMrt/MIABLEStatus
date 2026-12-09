package com.here.sdk.traffic;

import com.here.sdk.core.LanguageCode;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class TrafficIncidentsQueryOptions {
    public List<TrafficIncidentType> typeFilter = new ArrayList();
    public List<TrafficIncidentImpact> impactFilter = new ArrayList();
    public Date earliestStartTime = null;
    public Date latestEndTime = null;
    public LanguageCode languageCode = null;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TrafficIncidentsQueryOptions)) {
            return false;
        }
        TrafficIncidentsQueryOptions trafficIncidentsQueryOptions = (TrafficIncidentsQueryOptions) obj;
        return Objects.equals(this.typeFilter, trafficIncidentsQueryOptions.typeFilter) && Objects.equals(this.impactFilter, trafficIncidentsQueryOptions.impactFilter) && Objects.equals(this.earliestStartTime, trafficIncidentsQueryOptions.earliestStartTime) && Objects.equals(this.latestEndTime, trafficIncidentsQueryOptions.latestEndTime) && Objects.equals(this.languageCode, trafficIncidentsQueryOptions.languageCode);
    }

    public int hashCode() {
        List<TrafficIncidentType> list = this.typeFilter;
        int iHashCode = (217 + (list != null ? list.hashCode() : 0)) * 31;
        List<TrafficIncidentImpact> list2 = this.impactFilter;
        int iHashCode2 = (iHashCode + (list2 != null ? list2.hashCode() : 0)) * 31;
        Date date = this.earliestStartTime;
        int iHashCode3 = (iHashCode2 + (date != null ? date.hashCode() : 0)) * 31;
        Date date2 = this.latestEndTime;
        int iHashCode4 = (iHashCode3 + (date2 != null ? date2.hashCode() : 0)) * 31;
        LanguageCode languageCode = this.languageCode;
        return iHashCode4 + (languageCode != null ? languageCode.hashCode() : 0);
    }
}
