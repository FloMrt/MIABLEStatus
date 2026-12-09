package com.here.sdk.navigation;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class RealisticViewVectorImage {
    public String junctionViewSvgImageContent;
    public String signpostSvgImageContent;

    public RealisticViewVectorImage(String str, String str2) {
        this.junctionViewSvgImageContent = str;
        this.signpostSvgImageContent = str2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RealisticViewVectorImage)) {
            return false;
        }
        RealisticViewVectorImage realisticViewVectorImage = (RealisticViewVectorImage) obj;
        return Objects.equals(this.junctionViewSvgImageContent, realisticViewVectorImage.junctionViewSvgImageContent) && Objects.equals(this.signpostSvgImageContent, realisticViewVectorImage.signpostSvgImageContent);
    }

    public int hashCode() {
        String str = this.junctionViewSvgImageContent;
        int iHashCode = (217 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.signpostSvgImageContent;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }
}
