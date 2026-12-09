package com.here.sdk.search;

import com.here.sdk.core.LanguageCode;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class SearchOptions {
    public LanguageCode languageCode = null;
    public Integer maxItems = null;
    public boolean highDensityEncodingEnabled = false;
    public boolean distributedResults = false;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SearchOptions)) {
            return false;
        }
        SearchOptions searchOptions = (SearchOptions) obj;
        return Objects.equals(this.languageCode, searchOptions.languageCode) && Objects.equals(this.maxItems, searchOptions.maxItems) && this.highDensityEncodingEnabled == searchOptions.highDensityEncodingEnabled && this.distributedResults == searchOptions.distributedResults;
    }

    public int hashCode() {
        LanguageCode languageCode = this.languageCode;
        int iHashCode = (217 + (languageCode != null ? languageCode.hashCode() : 0)) * 31;
        Integer num = this.maxItems;
        return ((((iHashCode + (num != null ? num.hashCode() : 0)) * 31) + (this.highDensityEncodingEnabled ? 79 : 97)) * 31) + (this.distributedResults ? 79 : 97);
    }
}
