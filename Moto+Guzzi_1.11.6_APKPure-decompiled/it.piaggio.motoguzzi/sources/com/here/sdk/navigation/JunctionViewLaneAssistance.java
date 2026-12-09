package com.here.sdk.navigation;

import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class JunctionViewLaneAssistance {
    public List<Lane> lanesForNextJunction;

    public JunctionViewLaneAssistance(List<Lane> list) {
        this.lanesForNextJunction = list;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof JunctionViewLaneAssistance) {
            return Objects.equals(this.lanesForNextJunction, ((JunctionViewLaneAssistance) obj).lanesForNextJunction);
        }
        return false;
    }

    public int hashCode() {
        List<Lane> list = this.lanesForNextJunction;
        return 217 + (list != null ? list.hashCode() : 0);
    }
}
