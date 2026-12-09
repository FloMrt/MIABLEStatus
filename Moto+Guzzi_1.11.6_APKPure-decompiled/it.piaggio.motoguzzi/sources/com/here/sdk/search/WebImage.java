package com.here.sdk.search;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class WebImage {
    public WebSource source;

    private static native WebImage make(WebSource webSource);

    public WebImage(WebSource webSource) {
        this.source = make(webSource).source;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof WebImage) {
            return Objects.equals(this.source, ((WebImage) obj).source);
        }
        return false;
    }

    public int hashCode() {
        WebSource webSource = this.source;
        return 217 + (webSource != null ? webSource.hashCode() : 0);
    }
}
