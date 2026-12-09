package com.here.sdk.search;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class WebSource {
    public String href;
    public String supplierId;

    public WebSource(String str, String str2) {
        this.href = str;
        this.supplierId = str2;
    }

    public WebSource() {
        this.href = "";
        this.supplierId = "";
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof WebSource)) {
            return false;
        }
        WebSource webSource = (WebSource) obj;
        return Objects.equals(this.href, webSource.href) && Objects.equals(this.supplierId, webSource.supplierId);
    }

    public int hashCode() {
        String str = this.href;
        int iHashCode = (217 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.supplierId;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }
}
