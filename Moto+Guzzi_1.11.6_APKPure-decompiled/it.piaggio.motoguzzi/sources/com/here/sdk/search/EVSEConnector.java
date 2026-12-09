package com.here.sdk.search;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class EVSEConnector {
    public String id = null;
    public String cpoId = null;
    public String typeId = null;
    public Double maxPowerInKilowatts = null;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EVSEConnector)) {
            return false;
        }
        EVSEConnector eVSEConnector = (EVSEConnector) obj;
        return Objects.equals(this.id, eVSEConnector.id) && Objects.equals(this.cpoId, eVSEConnector.cpoId) && Objects.equals(this.typeId, eVSEConnector.typeId) && Objects.equals(this.maxPowerInKilowatts, eVSEConnector.maxPowerInKilowatts);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (217 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.cpoId;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.typeId;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        Double d = this.maxPowerInKilowatts;
        return iHashCode3 + (d != null ? d.hashCode() : 0);
    }
}
