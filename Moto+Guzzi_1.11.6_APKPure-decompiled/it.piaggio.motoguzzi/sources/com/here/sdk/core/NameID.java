package com.here.sdk.core;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class NameID {
    public String name = null;
    public String id = null;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof NameID)) {
            return false;
        }
        NameID nameID = (NameID) obj;
        return Objects.equals(this.name, nameID.name) && Objects.equals(this.id, nameID.id);
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (217 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.id;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }
}
