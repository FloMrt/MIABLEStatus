package com.here.sdk.mapview;

/* JADX INFO: loaded from: classes4.dex */
public final class RenderSize {

    public enum Unit {
        PIXELS(0),
        DENSITY_INDEPENDENT_PIXELS(1),
        METERS(2);

        public final int value;

        Unit(int i) {
            this.value = i;
        }
    }
}
