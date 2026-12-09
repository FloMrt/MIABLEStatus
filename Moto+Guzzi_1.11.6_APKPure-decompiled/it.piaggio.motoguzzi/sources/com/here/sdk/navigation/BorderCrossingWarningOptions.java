package com.here.sdk.navigation;

/* JADX INFO: loaded from: classes4.dex */
public final class BorderCrossingWarningOptions {
    public boolean filterOutStateBorderWarnings = true;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof BorderCrossingWarningOptions) && this.filterOutStateBorderWarnings == ((BorderCrossingWarningOptions) obj).filterOutStateBorderWarnings;
    }

    public int hashCode() {
        return 217 + (this.filterOutStateBorderWarnings ? 79 : 97);
    }
}
