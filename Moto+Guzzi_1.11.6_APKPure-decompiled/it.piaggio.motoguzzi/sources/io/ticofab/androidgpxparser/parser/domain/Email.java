package io.ticofab.androidgpxparser.parser.domain;

/* JADX INFO: loaded from: classes4.dex */
public class Email {
    private String mDomain;
    private String mId;

    private Email(Builder builder) {
        this.mId = builder.mId;
        this.mDomain = builder.mDomain;
    }

    public String getId() {
        return this.mId;
    }

    public String getDomain() {
        return this.mDomain;
    }

    public static class Builder {
        private String mDomain;
        private String mId;

        public Builder setId(String str) {
            this.mId = str;
            return this;
        }

        public Builder setDomain(String str) {
            this.mDomain = str;
            return this;
        }

        public Email build() {
            return new Email(this);
        }
    }
}
