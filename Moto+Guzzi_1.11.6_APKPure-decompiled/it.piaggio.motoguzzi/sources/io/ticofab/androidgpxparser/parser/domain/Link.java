package io.ticofab.androidgpxparser.parser.domain;

/* JADX INFO: loaded from: classes4.dex */
public class Link {
    private final String mLinkHref;
    private final String mLinkText;
    private final String mLinkType;

    private Link(Builder builder) {
        this.mLinkHref = builder.mLinkHref;
        this.mLinkText = builder.mLinkText;
        this.mLinkType = builder.mLinkType;
    }

    public String getHref() {
        return this.mLinkHref;
    }

    public String getText() {
        return this.mLinkText;
    }

    public String getType() {
        return this.mLinkType;
    }

    public static class Builder {
        private String mLinkHref;
        private String mLinkText;
        private String mLinkType;

        public Builder setLinkHref(String str) {
            this.mLinkHref = str;
            return this;
        }

        public Builder setLinkText(String str) {
            this.mLinkText = str;
            return this;
        }

        public Builder setLinkType(String str) {
            this.mLinkType = str;
            return this;
        }

        public Link build() {
            return new Link(this);
        }
    }
}
