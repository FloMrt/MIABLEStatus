package com.here.sdk.search;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class Evse {
    public String id = null;
    public String cpoId = null;
    public String cpoEvseEmi3Id = null;
    public EVSEStatus status = null;
    public Date lastUpdated = null;
    public List<EVSEConnector> connectors = new ArrayList();

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Evse)) {
            return false;
        }
        Evse evse = (Evse) obj;
        return Objects.equals(this.id, evse.id) && Objects.equals(this.cpoId, evse.cpoId) && Objects.equals(this.cpoEvseEmi3Id, evse.cpoEvseEmi3Id) && Objects.equals(this.status, evse.status) && Objects.equals(this.lastUpdated, evse.lastUpdated) && Objects.equals(this.connectors, evse.connectors);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (217 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.cpoId;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.cpoEvseEmi3Id;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        EVSEStatus eVSEStatus = this.status;
        int iHashCode4 = (iHashCode3 + (eVSEStatus != null ? eVSEStatus.hashCode() : 0)) * 31;
        Date date = this.lastUpdated;
        int iHashCode5 = (iHashCode4 + (date != null ? date.hashCode() : 0)) * 31;
        List<EVSEConnector> list = this.connectors;
        return iHashCode5 + (list != null ? list.hashCode() : 0);
    }
}
