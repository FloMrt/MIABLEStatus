package com.piaggio.bike.ui.navigator.settings;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import androidx.preference.Preference;
import androidx.preference.PreferenceCategory;
import com.gigya.android.sdk.GigyaDefinitions;
import com.google.android.material.appbar.AppBarLayout;
import com.here.sdk.core.LanguageCode;
import com.here.sdk.navigation.VisualNavigator;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseActivity;
import com.piaggio.bike.databinding.ActivityNavigatorSettingsBinding;
import com.piaggio.bike.utils.extension.ActivityExtensionKt;
import dagger.hilt.android.AndroidEntryPoint;
import it.dtales.aprilia.navigator.LanguageCodeConverter;
import it.dtales.aprilia.navigator.NavigatorMap;
import it.dtales.aprilia.navigator.navigation.VoiceAssistant;
import it.dtales.aprilia.navigator.preferences.PersistentPreferences;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NavigatorSettingsLanguageActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0014J\b\u0010\t\u001a\u00020\u0006H\u0014¨\u0006\u000b"}, d2 = {"Lcom/piaggio/bike/ui/navigator/settings/NavigatorSettingsLanguageActivity;", "Lcom/piaggio/bike/base/BaseViewBindingActivity;", "Lcom/piaggio/bike/databinding/ActivityNavigatorSettingsBinding;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "LanguagesFragment", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class NavigatorSettingsLanguageActivity extends Hilt_NavigatorSettingsLanguageActivity<ActivityNavigatorSettingsBinding> {

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.settings.NavigatorSettingsLanguageActivity$1, reason: invalid class name */
    /* JADX INFO: compiled from: NavigatorSettingsLanguageActivity.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<LayoutInflater, ActivityNavigatorSettingsBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(1, ActivityNavigatorSettingsBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;)Lcom/piaggio/bike/databinding/ActivityNavigatorSettingsBinding;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final ActivityNavigatorSettingsBinding invoke(LayoutInflater p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ActivityNavigatorSettingsBinding.inflate(p0);
        }
    }

    public NavigatorSettingsLanguageActivity() {
        super(AnonymousClass1.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.ui.navigator.settings.Hilt_NavigatorSettingsLanguageActivity, com.piaggio.bike.base.BaseViewBindingActivity, com.piaggio.bike.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        NavigatorSettingsLanguageActivity navigatorSettingsLanguageActivity = this;
        AppBarLayout root = ((ActivityNavigatorSettingsBinding) getViewBinding()).toolbarLayout.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        BaseActivity.spacingWithStatusBar$default(navigatorSettingsLanguageActivity, root, false, 2, null);
        FrameLayout container = ((ActivityNavigatorSettingsBinding) getViewBinding()).container;
        Intrinsics.checkNotNullExpressionValue(container, "container");
        BaseActivity.spacingWithNavigationBar$default(navigatorSettingsLanguageActivity, container, false, 2, null);
        setSupportActionBar(((ActivityNavigatorSettingsBinding) getViewBinding()).toolbarLayout.toolbar);
        enableHomeAsUpNavigation(true);
        ActivityExtensionKt.replaceFragment$default(this, R.id.container, new LanguagesFragment(), null, 0, 0, 0, 0, false, 252, null);
    }

    @Override // com.piaggio.bike.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        ActivityExtensionKt.replaceFragment$default(this, R.id.container, new LanguagesFragment(), null, 0, 0, 0, 0, false, 252, null);
    }

    /* JADX INFO: compiled from: NavigatorSettingsLanguageActivity.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u0016J\b\u0010\u0015\u001a\u00020\u0011H\u0002J\u0010\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0010\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0010\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/piaggio/bike/ui/navigator/settings/NavigatorSettingsLanguageActivity$LanguagesFragment;", "Landroidx/preference/PreferenceFragmentCompat;", "<init>", "()V", "EXTRA_KEY_VOICE_ID", "", "availableLanguagesForTTS", "", "Ljava/util/Locale;", "[Ljava/util/Locale;", "voiceAssistant", "Lit/dtales/aprilia/navigator/navigation/VoiceAssistant;", "getVoiceAssistant", "()Lit/dtales/aprilia/navigator/navigation/VoiceAssistant;", "setVoiceAssistant", "(Lit/dtales/aprilia/navigator/navigation/VoiceAssistant;)V", "onCreatePreferences", "", "savedInstanceState", "Landroid/os/Bundle;", "rootKey", "populate", "setSelectedPreference", "preference", "Landroidx/preference/Preference;", "onPreferenceClicked", "saveLanguage", GigyaDefinitions.AccountProfileExtraFields.LOCALE, "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    @AndroidEntryPoint
    public static final class LanguagesFragment extends Hilt_NavigatorSettingsLanguageActivity_LanguagesFragment {
        private final String EXTRA_KEY_VOICE_ID = "voiceId";
        private Locale[] availableLanguagesForTTS = new Locale[0];
        public VoiceAssistant voiceAssistant;

        public final VoiceAssistant getVoiceAssistant() {
            VoiceAssistant voiceAssistant = this.voiceAssistant;
            if (voiceAssistant != null) {
                return voiceAssistant;
            }
            Intrinsics.throwUninitializedPropertyAccessException("voiceAssistant");
            return null;
        }

        public final void setVoiceAssistant(VoiceAssistant voiceAssistant) {
            Intrinsics.checkNotNullParameter(voiceAssistant, "<set-?>");
            this.voiceAssistant = voiceAssistant;
        }

        @Override // androidx.preference.PreferenceFragmentCompat
        public void onCreatePreferences(Bundle savedInstanceState, String rootKey) {
            VoiceAssistant.Companion companion = VoiceAssistant.INSTANCE;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            setVoiceAssistant(companion.getSharedInstance(contextRequireContext));
            setPreferencesFromResource(R.xml.navigator_settings_language_preferences, rootKey);
            setHasOptionsMenu(true);
            List<LanguageCode> availableLanguagesForManeuverNotifications = VisualNavigator.getAvailableLanguagesForManeuverNotifications();
            Intrinsics.checkNotNullExpressionValue(availableLanguagesForManeuverNotifications, "getAvailableLanguagesForManeuverNotifications(...)");
            List<LanguageCode> list = availableLanguagesForManeuverNotifications;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (LanguageCode languageCode : list) {
                LanguageCodeConverter languageCodeConverter = LanguageCodeConverter.INSTANCE;
                Intrinsics.checkNotNull(languageCode);
                arrayList.add(languageCodeConverter.getLocale(languageCode));
            }
            ArrayList arrayList2 = arrayList;
            Locale[] availableLocales = Locale.getAvailableLocales();
            Intrinsics.checkNotNullExpressionValue(availableLocales, "getAvailableLocales(...)");
            List list2 = ArraysKt.toList(availableLocales);
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : list2) {
                Locale locale = (Locale) obj;
                if (arrayList2.contains(locale) && getVoiceAssistant().isLanguageAvailable(locale)) {
                    arrayList3.add(obj);
                }
            }
            Locale[] localeArr = (Locale[]) arrayList3.toArray(new Locale[0]);
            this.availableLanguagesForTTS = localeArr;
            ArraysKt.sortWith(localeArr, new Comparator() { // from class: com.piaggio.bike.ui.navigator.settings.NavigatorSettingsLanguageActivity$LanguagesFragment$onCreatePreferences$$inlined$compareBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(((Locale) t).getDisplayName(), ((Locale) t2).getDisplayName());
                }
            });
            PreferenceCategory preferenceCategory = (PreferenceCategory) findPreference(getString(R.string.NAVI_PREF_CAT_INSTALLED_LANGUAGES));
            if (preferenceCategory != null) {
                preferenceCategory.setEnabled(false);
            }
            if (preferenceCategory != null) {
                preferenceCategory.setVisible(false);
            }
            populate();
        }

        private final void populate() {
            PreferenceCategory preferenceCategory = (PreferenceCategory) findPreference(getString(R.string.NAVI_PREF_CAT_AVAILABLE_LANGUAGES));
            if (preferenceCategory != null) {
                preferenceCategory.removeAll();
            }
            LanguageCode ttsLanguageCode = NavigatorMap.INSTANCE.getSharedInstance().getTtsLanguageCode();
            Locale[] localeArr = this.availableLanguagesForTTS;
            int length = localeArr.length;
            int i = 0;
            int i2 = 0;
            while (i < length) {
                Locale locale = localeArr[i];
                int i3 = i2 + 1;
                Preference preference = new Preference(requireContext());
                preference.setTitle(locale.getDisplayName());
                preference.setSummary("TTS");
                preference.setIconSpaceReserved(false);
                preference.getExtras().putInt(this.EXTRA_KEY_VOICE_ID, i2);
                preference.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: com.piaggio.bike.ui.navigator.settings.NavigatorSettingsLanguageActivity$LanguagesFragment$$ExternalSyntheticLambda0
                    @Override // androidx.preference.Preference.OnPreferenceClickListener
                    public final boolean onPreferenceClick(Preference preference2) {
                        return NavigatorSettingsLanguageActivity.LanguagesFragment.populate$lambda$0$0(this.f$0, preference2);
                    }
                });
                if (preferenceCategory != null) {
                    preferenceCategory.addPreference(preference);
                }
                if (ttsLanguageCode == LanguageCodeConverter.INSTANCE.getLanguageCode(locale)) {
                    setSelectedPreference(preference);
                }
                i++;
                i2 = i3;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean populate$lambda$0$0(LanguagesFragment languagesFragment, Preference it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            languagesFragment.onPreferenceClicked(it2);
            return true;
        }

        private final void setSelectedPreference(Preference preference) {
            Preference preference2;
            PreferenceCategory preferenceCategory = (PreferenceCategory) findPreference(getString(R.string.NAVI_PREF_CAT_AVAILABLE_LANGUAGES));
            int preferenceCount = preferenceCategory != null ? preferenceCategory.getPreferenceCount() : 0;
            for (int i = 0; i < preferenceCount; i++) {
                if (preferenceCategory != null && (preference2 = preferenceCategory.getPreference(i)) != null) {
                    preference2.setWidgetLayoutResource(0);
                }
            }
            preference.setWidgetLayoutResource(R.layout.fragment_navigator_settings_selected_language_indicator);
            if (preferenceCategory != null) {
                preferenceCategory.setEnabled(false);
            }
            if (preferenceCategory != null) {
                preferenceCategory.setEnabled(true);
            }
        }

        private final void onPreferenceClicked(Preference preference) {
            Locale locale = this.availableLanguagesForTTS[preference.getExtras().getInt(this.EXTRA_KEY_VOICE_ID)];
            NavigatorMap.INSTANCE.getSharedInstance().setTtsLanguageCode(LanguageCodeConverter.INSTANCE.getLanguageCode(locale));
            setSelectedPreference(preference);
            saveLanguage(locale);
        }

        private final void saveLanguage(Locale locale) {
            PersistentPreferences.INSTANCE.setNavigationLanguage(locale);
        }
    }
}
