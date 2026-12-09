package com.here.sdk.core;

import com.sap.cec.marketing.ymkt.mobile.util.Constants;

/* JADX INFO: loaded from: classes4.dex */
public final class Color {
    private final float falpha;
    private final float fblue;
    private final float fgreen;
    private final float fred;

    public static Color valueOf(float f, float f2, float f3) {
        return new Color(f, f2, f3, 1.0f);
    }

    public static Color valueOf(float f, float f2, float f3, float f4) {
        return new Color(f, f2, f3, f4);
    }

    public static Color valueOf(int i) {
        return valueOf(((i >> 16) & 255) / 255.0f, ((i >> 8) & 255) / 255.0f, (i & 255) / 255.0f, ((i >> 24) & 255) / 255.0f);
    }

    public float red() {
        return this.fred;
    }

    public float green() {
        return this.fgreen;
    }

    public float blue() {
        return this.fblue;
    }

    public float alpha() {
        return this.falpha;
    }

    public int toArgb() {
        return ((int) ((blue() * 255.0f) + 0.5f)) | (((int) ((alpha() * 255.0f) + 0.5f)) << 24) | (((int) ((red() * 255.0f) + 0.5f)) << 16) | (((int) ((green() * 255.0f) + 0.5f)) << 8);
    }

    public String toString() {
        return "Color(" + red() + ", " + green() + ", " + blue() + ", " + alpha() + Constants.CLOSER;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Color)) {
            return false;
        }
        Color color = (Color) obj;
        return Float.compare(this.fred, color.fred) == 0 && Float.compare(this.fgreen, color.fgreen) == 0 && Float.compare(this.fblue, color.fblue) == 0 && Float.compare(this.falpha, color.falpha) == 0;
    }

    public int hashCode() {
        return toArgb();
    }

    public Color(float f, float f2, float f3, float f4) {
        this.fred = f;
        this.fgreen = f2;
        this.fblue = f3;
        this.falpha = f4;
    }
}
