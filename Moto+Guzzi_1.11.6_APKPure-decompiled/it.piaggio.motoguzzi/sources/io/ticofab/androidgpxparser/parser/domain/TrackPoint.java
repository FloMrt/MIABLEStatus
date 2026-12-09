package io.ticofab.androidgpxparser.parser.domain;

/* JADX INFO: loaded from: classes4.dex */
public class TrackPoint extends Point {
    private TrackPoint(Builder builder) {
        super(builder);
    }

    public static class Builder extends Point.Builder {
        @Override // io.ticofab.androidgpxparser.parser.domain.Point.Builder
        public TrackPoint build() {
            return new TrackPoint(this);
        }
    }
}
