package com.here.sdk.routing;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class TextUsageOptions {
    public LocalizedTextPreference streetName = LocalizedTextPreference.USE_ALWAYS;
    public LocalizedTextPreference roadNumber = LocalizedTextPreference.USE_ALWAYS;
    public LocalizedTextPreference signpostDirection = LocalizedTextPreference.USE_ALWAYS;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TextUsageOptions)) {
            return false;
        }
        TextUsageOptions textUsageOptions = (TextUsageOptions) obj;
        return Objects.equals(this.streetName, textUsageOptions.streetName) && Objects.equals(this.roadNumber, textUsageOptions.roadNumber) && Objects.equals(this.signpostDirection, textUsageOptions.signpostDirection);
    }

    public int hashCode() {
        LocalizedTextPreference localizedTextPreference = this.streetName;
        int iHashCode = (217 + (localizedTextPreference != null ? localizedTextPreference.hashCode() : 0)) * 31;
        LocalizedTextPreference localizedTextPreference2 = this.roadNumber;
        int iHashCode2 = (iHashCode + (localizedTextPreference2 != null ? localizedTextPreference2.hashCode() : 0)) * 31;
        LocalizedTextPreference localizedTextPreference3 = this.signpostDirection;
        return iHashCode2 + (localizedTextPreference3 != null ? localizedTextPreference3.hashCode() : 0);
    }
}
