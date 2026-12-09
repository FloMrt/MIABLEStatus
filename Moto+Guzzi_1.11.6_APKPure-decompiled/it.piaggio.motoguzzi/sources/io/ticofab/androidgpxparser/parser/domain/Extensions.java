package io.ticofab.androidgpxparser.parser.domain;

/* JADX INFO: loaded from: classes4.dex */
public class Extensions {
    private final Double mSpeed;

    private Extensions(Builder builder) {
        this.mSpeed = builder.mSpeed;
    }

    public Double getSpeed() {
        return this.mSpeed;
    }

    public static class Builder {
        private Double mSpeed;

        public Builder setSpeed(Double d) {
            this.mSpeed = d;
            return this;
        }

        public Extensions build() {
            return new Extensions(this);
        }
    }
}
