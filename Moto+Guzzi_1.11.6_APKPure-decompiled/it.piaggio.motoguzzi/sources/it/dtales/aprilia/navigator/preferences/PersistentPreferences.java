package it.dtales.aprilia.navigator.preferences;

import android.content.Context;
import android.content.SharedPreferences;
import com.appdoit.utils.preferences.BasePreferenceManager;
import com.gigya.android.sdk.GigyaDefinitions;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: PersistentPreferences.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u00020\bX\u0096.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR(\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u00128F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u00188F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lit/dtales/aprilia/navigator/preferences/PersistentPreferences;", "Lcom/appdoit/utils/preferences/BasePreferenceManager;", "<init>", "()V", PersistentPreferences.KEY_NAVIGATION_LANGUAGE, "", PersistentPreferences.KEY_SHOWN_HERE_PRIVACY, GigyaDefinitions.AccountIncludes.PREFERENCES, "Landroid/content/SharedPreferences;", "getPreferences", "()Landroid/content/SharedPreferences;", "setPreferences", "(Landroid/content/SharedPreferences;)V", "init", "", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "value", "Ljava/util/Locale;", "navigationLanguage", "getNavigationLanguage", "()Ljava/util/Locale;", "setNavigationLanguage", "(Ljava/util/Locale;)V", "", "hasShownHerePrivacy", "getHasShownHerePrivacy", "()Z", "setHasShownHerePrivacy", "(Z)V", "navigator_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PersistentPreferences extends BasePreferenceManager {
    public static final PersistentPreferences INSTANCE = new PersistentPreferences();
    private static final String KEY_NAVIGATION_LANGUAGE = "KEY_NAVIGATION_LANGUAGE";
    private static final String KEY_SHOWN_HERE_PRIVACY = "KEY_SHOWN_HERE_PRIVACY";
    public static SharedPreferences preferences;

    private PersistentPreferences() {
    }

    @Override // com.appdoit.utils.preferences.BasePreferenceManager
    public SharedPreferences getPreferences() {
        SharedPreferences sharedPreferences = preferences;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        Intrinsics.throwUninitializedPropertyAccessException(GigyaDefinitions.AccountIncludes.PREFERENCES);
        return null;
    }

    public void setPreferences(SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<set-?>");
        preferences = sharedPreferences;
    }

    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences(context.getPackageName() + "_preferences", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        setPreferences(sharedPreferences);
    }

    public final Locale getNavigationLanguage() {
        String stringPreference = getStringPreference(KEY_NAVIGATION_LANGUAGE);
        if (stringPreference == null) {
            return null;
        }
        List listSplit$default = StringsKt.split$default((CharSequence) stringPreference, new String[]{"_"}, false, 0, 6, (Object) null);
        return new Locale((String) CollectionsKt.first(listSplit$default), (String) CollectionsKt.last(listSplit$default));
    }

    public final void setNavigationLanguage(Locale locale) {
        if (locale == null) {
            setStringPreference(KEY_NAVIGATION_LANGUAGE, null);
            return;
        }
        setStringPreference(KEY_NAVIGATION_LANGUAGE, locale.getLanguage() + "_" + locale.getCountry());
    }

    public final boolean getHasShownHerePrivacy() {
        return getBooleanPreference(KEY_SHOWN_HERE_PRIVACY, false);
    }

    public final void setHasShownHerePrivacy(boolean z) {
        setBooleanPreference(KEY_SHOWN_HERE_PRIVACY, z);
    }
}
