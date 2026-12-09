package io.ticofab.androidgpxparser.parser.domain;

/* JADX INFO: loaded from: classes4.dex */
public class RoutePoint extends Point {
    private RoutePoint(Builder builder) {
        super(builder);
    }

    public static class Builder extends Point.Builder {
        @Override // io.ticofab.androidgpxparser.parser.domain.Point.Builder
        public RoutePoint build() {
            return new RoutePoint(this);
        }
    }
}
