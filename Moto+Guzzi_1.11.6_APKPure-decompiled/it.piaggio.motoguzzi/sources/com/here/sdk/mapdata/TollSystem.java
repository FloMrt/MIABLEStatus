package com.here.sdk.mapdata;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class TollSystem {
    public String systemName;
    public List<TollCost> tollCosts = new ArrayList();

    public TollSystem(String str) {
        this.systemName = str;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TollSystem)) {
            return false;
        }
        TollSystem tollSystem = (TollSystem) obj;
        return Objects.equals(this.systemName, tollSystem.systemName) && Objects.equals(this.tollCosts, tollSystem.tollCosts);
    }

    public int hashCode() {
        String str = this.systemName;
        int iHashCode = (217 + (str != null ? str.hashCode() : 0)) * 31;
        List<TollCost> list = this.tollCosts;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }
}
