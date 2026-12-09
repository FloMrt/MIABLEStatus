package com.here.sdk.core;

import java.util.Locale;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class LocalizedText {
    public Locale locale;
    public String text;

    public LocalizedText(String str, Locale locale) {
        this.text = str;
        this.locale = locale;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LocalizedText)) {
            return false;
        }
        LocalizedText localizedText = (LocalizedText) obj;
        return Objects.equals(this.text, localizedText.text) && Objects.equals(this.locale, localizedText.locale);
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (217 + (str != null ? str.hashCode() : 0)) * 31;
        Locale locale = this.locale;
        return iHashCode + (locale != null ? locale.hashCode() : 0);
    }
}
