package com.here.sdk.search;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class SupplierReference {
    public String id;
    public String supplier;

    public SupplierReference(String str, String str2) {
        this.supplier = str;
        this.id = str2;
    }

    public SupplierReference() {
        this.supplier = "";
        this.id = "";
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SupplierReference)) {
            return false;
        }
        SupplierReference supplierReference = (SupplierReference) obj;
        return Objects.equals(this.supplier, supplierReference.supplier) && Objects.equals(this.id, supplierReference.id);
    }

    public int hashCode() {
        String str = this.supplier;
        int iHashCode = (217 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.id;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }
}
