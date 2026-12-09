package com.here.sdk.mapdata;

import com.here.sdk.core.TimeRule;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class SegmentSpecialSpeedSituation {
    public List<TimeRule> appliesDuring;
    public SpecialSpeedType specialSpeedType;
    public double speedLimitInMetersPerSecond;

    public SegmentSpecialSpeedSituation(SpecialSpeedType specialSpeedType, double d, List<TimeRule> list) {
        this.specialSpeedType = specialSpeedType;
        this.speedLimitInMetersPerSecond = d;
        this.appliesDuring = list;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SegmentSpecialSpeedSituation)) {
            return false;
        }
        SegmentSpecialSpeedSituation segmentSpecialSpeedSituation = (SegmentSpecialSpeedSituation) obj;
        return Objects.equals(this.specialSpeedType, segmentSpecialSpeedSituation.specialSpeedType) && Double.compare(this.speedLimitInMetersPerSecond, segmentSpecialSpeedSituation.speedLimitInMetersPerSecond) == 0 && Objects.equals(this.appliesDuring, segmentSpecialSpeedSituation.appliesDuring);
    }

    public int hashCode() {
        SpecialSpeedType specialSpeedType = this.specialSpeedType;
        int iHashCode = (((217 + (specialSpeedType != null ? specialSpeedType.hashCode() : 0)) * 31) + ((int) (Double.doubleToLongBits(this.speedLimitInMetersPerSecond) ^ (Double.doubleToLongBits(this.speedLimitInMetersPerSecond) >>> 32)))) * 31;
        List<TimeRule> list = this.appliesDuring;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }
}
