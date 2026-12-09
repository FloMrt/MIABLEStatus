package com.here.sdk.core;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class ExternalID {
    public String source = "";
    public String id = "";

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ExternalID)) {
            return false;
        }
        ExternalID externalID = (ExternalID) obj;
        return Objects.equals(this.source, externalID.source) && Objects.equals(this.id, externalID.id);
    }

    public int hashCode() {
        String str = this.source;
        int iHashCode = (217 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.id;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }
}
