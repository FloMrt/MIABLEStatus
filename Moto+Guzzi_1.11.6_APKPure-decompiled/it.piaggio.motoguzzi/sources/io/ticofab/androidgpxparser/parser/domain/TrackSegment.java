package io.ticofab.androidgpxparser.parser.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class TrackSegment {
    private final List<TrackPoint> mTrackPoints;

    private TrackSegment(Builder builder) {
        this.mTrackPoints = Collections.unmodifiableList(new ArrayList(builder.mTrackPoints));
    }

    public List<TrackPoint> getTrackPoints() {
        return this.mTrackPoints;
    }

    public static class Builder {
        private List<TrackPoint> mTrackPoints;

        public Builder setTrackPoints(List<TrackPoint> list) {
            this.mTrackPoints = list;
            return this;
        }

        public TrackSegment build() {
            return new TrackSegment(this);
        }
    }
}
