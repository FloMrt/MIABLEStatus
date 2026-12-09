package com.here.sdk.mapview;

/* JADX INFO: loaded from: classes4.dex */
public final class MaterialReflectivity {
    public double ambientFactor = 0.0d;
    public double diffuseFactor = 1.0d;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MaterialReflectivity)) {
            return false;
        }
        MaterialReflectivity materialReflectivity = (MaterialReflectivity) obj;
        return Double.compare(this.ambientFactor, materialReflectivity.ambientFactor) == 0 && Double.compare(this.diffuseFactor, materialReflectivity.diffuseFactor) == 0;
    }

    public int hashCode() {
        return ((217 + ((int) (Double.doubleToLongBits(this.ambientFactor) ^ (Double.doubleToLongBits(this.ambientFactor) >>> 32)))) * 31) + ((int) (Double.doubleToLongBits(this.diffuseFactor) ^ (Double.doubleToLongBits(this.diffuseFactor) >>> 32)));
    }
}
