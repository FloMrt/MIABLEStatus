package it.dtales.aprilia.navigator;

import com.here.sdk.core.LanguageCode;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import timber.log.Timber;

/* JADX INFO: compiled from: LanguageCodeConverter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"isLatin", "", "Lcom/here/sdk/core/LanguageCode;", "navigator_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class LanguageCodeConverterKt {
    public static final boolean isLatin(LanguageCode languageCode) {
        Intrinsics.checkNotNullParameter(languageCode, "<this>");
        Locale locale = LanguageCodeConverter.INSTANCE.getLocale(languageCode);
        String script = locale.getScript();
        String language = locale.getLanguage();
        String[] strArr = {"en", "fr", "de", "es", "it", "pt", "nl", "da", "sv", "no", "fi", "vi"};
        if (Intrinsics.areEqual(script, "Latn") || ArraysKt.contains(strArr, language)) {
            return true;
        }
        Timber.INSTANCE.d("Language " + locale + " is non-Latn", new Object[0]);
        return false;
    }
}
