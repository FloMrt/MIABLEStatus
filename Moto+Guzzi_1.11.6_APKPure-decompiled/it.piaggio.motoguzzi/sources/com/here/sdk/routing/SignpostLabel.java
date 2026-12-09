package com.here.sdk.routing;

import com.here.sdk.core.LocalizedText;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class SignpostLabel {
    public LocalizedText localizedText = null;
    public LocalizedRoadNumber localizedRoadNumber = null;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SignpostLabel)) {
            return false;
        }
        SignpostLabel signpostLabel = (SignpostLabel) obj;
        return Objects.equals(this.localizedText, signpostLabel.localizedText) && Objects.equals(this.localizedRoadNumber, signpostLabel.localizedRoadNumber);
    }

    public int hashCode() {
        LocalizedText localizedText = this.localizedText;
        int iHashCode = (217 + (localizedText != null ? localizedText.hashCode() : 0)) * 31;
        LocalizedRoadNumber localizedRoadNumber = this.localizedRoadNumber;
        return iHashCode + (localizedRoadNumber != null ? localizedRoadNumber.hashCode() : 0);
    }
}
