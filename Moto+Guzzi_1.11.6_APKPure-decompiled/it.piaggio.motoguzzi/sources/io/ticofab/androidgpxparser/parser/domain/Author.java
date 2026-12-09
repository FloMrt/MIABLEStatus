package io.ticofab.androidgpxparser.parser.domain;

/* JADX INFO: loaded from: classes4.dex */
public class Author {
    private final Email mEmail;
    private final Link mLink;
    private final String mName;

    private Author(Builder builder) {
        this.mName = builder.mName;
        this.mEmail = builder.mEmail;
        this.mLink = builder.mLink;
    }

    public String getName() {
        return this.mName;
    }

    public Email getEmail() {
        return this.mEmail;
    }

    public Link getLink() {
        return this.mLink;
    }

    public static class Builder {
        private Email mEmail;
        private Link mLink;
        private String mName;

        public Builder setName(String str) {
            this.mName = str;
            return this;
        }

        public Builder setEmail(Email email) {
            this.mEmail = email;
            return this;
        }

        public Builder setLink(Link link) {
            this.mLink = link;
            return this;
        }

        public Author build() {
            return new Author(this);
        }
    }
}
