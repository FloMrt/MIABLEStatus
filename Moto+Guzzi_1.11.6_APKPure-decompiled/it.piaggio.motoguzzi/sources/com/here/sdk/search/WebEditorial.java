package com.here.sdk.search;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class WebEditorial {
    public String description;
    public String language;
    public WebSource source;

    public WebEditorial(String str, String str2, WebSource webSource) {
        this.description = str;
        this.language = str2;
        this.source = webSource;
    }

    public WebEditorial() {
        this.description = "";
        this.language = "";
        this.source = new WebSource();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof WebEditorial)) {
            return false;
        }
        WebEditorial webEditorial = (WebEditorial) obj;
        return Objects.equals(this.description, webEditorial.description) && Objects.equals(this.language, webEditorial.language) && Objects.equals(this.source, webEditorial.source);
    }

    public int hashCode() {
        String str = this.description;
        int iHashCode = (217 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.language;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        WebSource webSource = this.source;
        return iHashCode2 + (webSource != null ? webSource.hashCode() : 0);
    }
}
