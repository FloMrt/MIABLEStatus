package com.here.sdk.navigation;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class RealisticViewWarningOptions {
    public AspectRatio aspectRatio = AspectRatio.ASPECT_RATIO_3_X_4;
    public boolean darkTheme = false;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RealisticViewWarningOptions)) {
            return false;
        }
        RealisticViewWarningOptions realisticViewWarningOptions = (RealisticViewWarningOptions) obj;
        return Objects.equals(this.aspectRatio, realisticViewWarningOptions.aspectRatio) && this.darkTheme == realisticViewWarningOptions.darkTheme;
    }

    public int hashCode() {
        AspectRatio aspectRatio = this.aspectRatio;
        return ((217 + (aspectRatio != null ? aspectRatio.hashCode() : 0)) * 31) + (this.darkTheme ? 79 : 97);
    }
}
