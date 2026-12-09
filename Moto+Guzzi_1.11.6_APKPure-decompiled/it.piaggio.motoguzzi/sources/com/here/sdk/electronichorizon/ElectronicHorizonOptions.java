package com.here.sdk.electronichorizon;

import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class ElectronicHorizonOptions {
    public List<Double> lookAheadDistancesInMeters;
    public double trailingDistanceInMeters;

    public ElectronicHorizonOptions(List<Double> list, double d) {
        this.lookAheadDistancesInMeters = list;
        this.trailingDistanceInMeters = d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ElectronicHorizonOptions)) {
            return false;
        }
        ElectronicHorizonOptions electronicHorizonOptions = (ElectronicHorizonOptions) obj;
        return Objects.equals(this.lookAheadDistancesInMeters, electronicHorizonOptions.lookAheadDistancesInMeters) && Double.compare(this.trailingDistanceInMeters, electronicHorizonOptions.trailingDistanceInMeters) == 0;
    }

    public int hashCode() {
        List<Double> list = this.lookAheadDistancesInMeters;
        return ((217 + (list != null ? list.hashCode() : 0)) * 31) + ((int) (Double.doubleToLongBits(this.trailingDistanceInMeters) ^ (Double.doubleToLongBits(this.trailingDistanceInMeters) >>> 32)));
    }
}
