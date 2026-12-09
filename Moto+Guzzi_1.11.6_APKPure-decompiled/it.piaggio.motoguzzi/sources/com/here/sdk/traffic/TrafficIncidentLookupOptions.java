package com.here.sdk.traffic;

import com.here.sdk.core.LanguageCode;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class TrafficIncidentLookupOptions {
    public LanguageCode languageCode = null;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof TrafficIncidentLookupOptions) {
            return Objects.equals(this.languageCode, ((TrafficIncidentLookupOptions) obj).languageCode);
        }
        return false;
    }

    public int hashCode() {
        LanguageCode languageCode = this.languageCode;
        return 217 + (languageCode != null ? languageCode.hashCode() : 0);
    }
}
