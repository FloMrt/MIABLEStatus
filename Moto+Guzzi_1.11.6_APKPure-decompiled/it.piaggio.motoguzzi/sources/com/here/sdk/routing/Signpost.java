package com.here.sdk.routing;

import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class Signpost {
    public List<SignpostLabel> labels;

    public Signpost(List<SignpostLabel> list) {
        this.labels = list;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Signpost) {
            return Objects.equals(this.labels, ((Signpost) obj).labels);
        }
        return false;
    }

    public int hashCode() {
        List<SignpostLabel> list = this.labels;
        return 217 + (list != null ? list.hashCode() : 0);
    }
}
