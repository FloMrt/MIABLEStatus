package com.here.sdk.core.engine;

import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
class AndroidLocaleFactory implements LocaleFactory {
    AndroidLocaleFactory() {
    }

    @Override // com.here.sdk.core.engine.LocaleFactory
    public Locale getLocaleByBcp47(String str) {
        Locale localeForLanguageTag = Locale.forLanguageTag(str);
        if (localeForLanguageTag.toLanguageTag().equals("und")) {
            return null;
        }
        return localeForLanguageTag;
    }
}
