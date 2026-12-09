package com.here.sdk.core.engine;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class CatalogIdentifier {
    public String hrn = "hrn:here:data::olp-here:ocm";
    public Long version = null;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CatalogIdentifier)) {
            return false;
        }
        CatalogIdentifier catalogIdentifier = (CatalogIdentifier) obj;
        return Objects.equals(this.hrn, catalogIdentifier.hrn) && Objects.equals(this.version, catalogIdentifier.version);
    }

    public int hashCode() {
        String str = this.hrn;
        int iHashCode = (217 + (str != null ? str.hashCode() : 0)) * 31;
        Long l = this.version;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }
}
