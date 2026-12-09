package com.piaggio.bike.ui.settings;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.preference.Preference;
import androidx.preference.PreferenceCategory;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.piaggio.bike.R;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.analytics.PiaggioAnalyticsKt;
import com.piaggio.bike.data.entities.Country;
import com.piaggio.bike.data.entities.Language;
import com.piaggio.bike.data.featureflag.NavigatorLicenseFeatureFlag;
import com.piaggio.bike.data.model.NavigatorLicense;
import com.piaggio.bike.data.vehicle.VehicleModel;
import com.piaggio.bike.ui.commons.WebViewActivity;
import com.piaggio.bike.ui.commons.dialog.MessageDialogKt;
import com.piaggio.bike.ui.navigator.main.NavigatorLicenseViewModel;
import com.piaggio.bike.ui.settings.backup.backup.BackupDataFragment;
import com.piaggio.bike.utils.extension.ActivityExtensionKt;
import com.piaggio.bike.utils.extension.TimeExtensionKt;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import timber.log.Timber;

/* JADX INFO: compiled from: SettingsFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\u001a\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010\u0013\u001a\u00020\u000bH\u0002J\u0010\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\b\u0010\u0017\u001a\u00020\u000bH\u0002J\b\u0010\u0018\u001a\u00020\u000bH\u0002J\b\u0010\u0019\u001a\u00020\u000bH\u0002J\b\u0010\u001a\u001a\u00020\u000bH\u0002J\b\u0010\u001b\u001a\u00020\u000bH\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u001c"}, d2 = {"Lcom/piaggio/bike/ui/settings/SettingsFragment;", "Lcom/piaggio/bike/base/BasePreferenceFragment;", "<init>", "()V", "navigatorLicenseViewModel", "Lcom/piaggio/bike/ui/navigator/main/NavigatorLicenseViewModel;", "getNavigatorLicenseViewModel", "()Lcom/piaggio/bike/ui/navigator/main/NavigatorLicenseViewModel;", "navigatorLicenseViewModel$delegate", "Lkotlin/Lazy;", "onCreatePreferences", "", "savedInstanceState", "Landroid/os/Bundle;", "rootKey", "", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "bindState", "updateNavigatorPreference", "navigatorLicense", "Lcom/piaggio/bike/data/model/NavigatorLicense;", "showDialogPowerSaving", "navigateToUserSettingScreen", "navigateToNotificationSettingScreen", "navigateToVehicleBackupScreen", "navigateToVehicleInfoScreen", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class SettingsFragment extends Hilt_SettingsFragment {

    /* JADX INFO: renamed from: navigatorLicenseViewModel$delegate, reason: from kotlin metadata */
    private final Lazy navigatorLicenseViewModel;

    public SettingsFragment() {
        final SettingsFragment settingsFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.piaggio.bike.ui.settings.SettingsFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return settingsFragment;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.piaggio.bike.ui.settings.SettingsFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) function0.invoke();
            }
        });
        final Function0 function1 = null;
        this.navigatorLicenseViewModel = FragmentViewModelLazyKt.createViewModelLazy(settingsFragment, Reflection.getOrCreateKotlinClass(NavigatorLicenseViewModel.class), new Function0<ViewModelStore>() { // from class: com.piaggio.bike.ui.settings.SettingsFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return FragmentViewModelLazyKt.m178viewModels$lambda1(lazy).getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.piaggio.bike.ui.settings.SettingsFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function2 = function1;
                if (function2 != null && (creationExtras = (CreationExtras) function2.invoke()) != null) {
                    return creationExtras;
                }
                ViewModelStoreOwner viewModelStoreOwnerM178viewModels$lambda1 = FragmentViewModelLazyKt.m178viewModels$lambda1(lazy);
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM178viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM178viewModels$lambda1 : null;
                return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.piaggio.bike.ui.settings.SettingsFragment$special$$inlined$viewModels$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory;
                ViewModelStoreOwner viewModelStoreOwnerM178viewModels$lambda1 = FragmentViewModelLazyKt.m178viewModels$lambda1(lazy);
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM178viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM178viewModels$lambda1 : null;
                return (hasDefaultViewModelProviderFactory == null || (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory()) == null) ? settingsFragment.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
            }
        });
    }

    private final NavigatorLicenseViewModel getNavigatorLicenseViewModel() {
        return (NavigatorLicenseViewModel) this.navigatorLicenseViewModel.getValue();
    }

    @Override // androidx.preference.PreferenceFragmentCompat
    public void onCreatePreferences(Bundle savedInstanceState, String rootKey) {
        Preference preferenceFindPreference;
        Preference preferenceFindPreference2;
        Preference preferenceFindPreference3;
        VehicleModel associatedVehicleModel;
        setPreferencesFromResource(R.xml.settings_preferences, rootKey);
        setHasOptionsMenu(true);
        Preference preferenceFindPreference4 = findPreference(getString(R.string.KEY_PREF_BACKGROUND_ENERGY_POWER_SETTINGS));
        if (preferenceFindPreference4 != null) {
            preferenceFindPreference4.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: com.piaggio.bike.ui.settings.SettingsFragment$$ExternalSyntheticLambda2
                @Override // androidx.preference.Preference.OnPreferenceClickListener
                public final boolean onPreferenceClick(Preference preference) {
                    return SettingsFragment.onCreatePreferences$lambda$0(this.f$0, preference);
                }
            });
        }
        Preference preferenceFindPreference5 = findPreference(getString(R.string.KEY_PREF_USER_PREFERENCES));
        if (preferenceFindPreference5 != null) {
            preferenceFindPreference5.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: com.piaggio.bike.ui.settings.SettingsFragment$$ExternalSyntheticLambda3
                @Override // androidx.preference.Preference.OnPreferenceClickListener
                public final boolean onPreferenceClick(Preference preference) {
                    return SettingsFragment.onCreatePreferences$lambda$1(this.f$0, preference);
                }
            });
        }
        Preference preferenceFindPreference6 = findPreference(getString(R.string.KEY_PREF_NOTIFICATIONS));
        if (preferenceFindPreference6 != null) {
            preferenceFindPreference6.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: com.piaggio.bike.ui.settings.SettingsFragment$$ExternalSyntheticLambda4
                @Override // androidx.preference.Preference.OnPreferenceClickListener
                public final boolean onPreferenceClick(Preference preference) {
                    return SettingsFragment.onCreatePreferences$lambda$2(this.f$0, preference);
                }
            });
        }
        Preference preferenceFindPreference7 = findPreference(getString(R.string.KEY_PREF_VEHICLE_BACKUP));
        if (preferenceFindPreference7 != null) {
            preferenceFindPreference7.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: com.piaggio.bike.ui.settings.SettingsFragment$$ExternalSyntheticLambda5
                @Override // androidx.preference.Preference.OnPreferenceClickListener
                public final boolean onPreferenceClick(Preference preference) {
                    return SettingsFragment.onCreatePreferences$lambda$3(this.f$0, preference);
                }
            });
        }
        Preference preferenceFindPreference8 = findPreference(getString(R.string.KEY_PREF_VEHICLE_INFO));
        if (preferenceFindPreference8 != null) {
            preferenceFindPreference8.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: com.piaggio.bike.ui.settings.SettingsFragment$$ExternalSyntheticLambda6
                @Override // androidx.preference.Preference.OnPreferenceClickListener
                public final boolean onPreferenceClick(Preference preference) {
                    return SettingsFragment.onCreatePreferences$lambda$4(this.f$0, preference);
                }
            });
        }
        PreferenceCategory preferenceCategory = new PreferenceCategory(requireContext());
        preferenceCategory.setKey(getString(R.string.KEY_PREF_CATEGORY_INFO));
        preferenceCategory.setTitle(getString(R.string.settings_info_header));
        preferenceCategory.setIconSpaceReserved(false);
        getPreferenceScreen().addPreference(preferenceCategory);
        if (!DataManager.INSTANCE.isChineseUser() && (associatedVehicleModel = DataManager.INSTANCE.getAssociatedVehicleModel()) != null && associatedVehicleModel.getHasNavigator()) {
            Preference preference = new Preference(requireContext());
            preference.setKey(getString(R.string.KEY_PREF_NAVIGATOR));
            preference.setTitle(getString(R.string.settings_info_navigator_license));
            preference.setIconSpaceReserved(false);
            preference.setVisible(false);
            preferenceCategory.addPreference(preference);
        }
        Preference preference2 = new Preference(requireContext());
        preference2.setTitle(getString(R.string.settings_info_sw_version));
        preference2.setSummary("v1.11.6 code10242124");
        preference2.setIconSpaceReserved(false);
        preferenceCategory.addPreference(preference2);
        if (DataManager.INSTANCE.getAppStatus() == DataManager.AppStatus.GUEST && (preferenceFindPreference3 = findPreference(getString(R.string.KEY_PREF_USER_PREFERENCES))) != null) {
            preferenceFindPreference3.setEnabled(false);
        }
        if ((DataManager.INSTANCE.getAppStatus() == DataManager.AppStatus.GUEST || DataManager.INSTANCE.getAppStatus() == DataManager.AppStatus.AUTHENTICATED) && (preferenceFindPreference = findPreference(getString(R.string.KEY_PREF_NOTIFICATIONS))) != null) {
            preferenceFindPreference.setEnabled(false);
        }
        Preference preferenceFindPreference9 = findPreference(getString(R.string.KEY_PREF_USER_MANUAL));
        if (preferenceFindPreference9 != null) {
            preferenceFindPreference9.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: com.piaggio.bike.ui.settings.SettingsFragment$$ExternalSyntheticLambda7
                @Override // androidx.preference.Preference.OnPreferenceClickListener
                public final boolean onPreferenceClick(Preference preference3) {
                    return SettingsFragment.onCreatePreferences$lambda$6(this.f$0, preference3);
                }
            });
        }
        DataManager.CbcUIState cbcUIStateCheckCornerByCornerUIState = DataManager.INSTANCE.checkCornerByCornerUIState();
        if (cbcUIStateCheckCornerByCornerUIState.isLapTimerEnabled() || cbcUIStateCheckCornerByCornerUIState.isCornerFeatureEnabled()) {
            Preference preferenceFindPreference10 = findPreference(getString(R.string.KEY_PREF_CBC_MANUAL));
            if (preferenceFindPreference10 != null) {
                preferenceFindPreference10.setVisible(true);
            }
            Preference preferenceFindPreference11 = findPreference(getString(R.string.KEY_PREF_CBC_MANUAL));
            if (preferenceFindPreference11 != null) {
                preferenceFindPreference11.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: com.piaggio.bike.ui.settings.SettingsFragment$$ExternalSyntheticLambda8
                    @Override // androidx.preference.Preference.OnPreferenceClickListener
                    public final boolean onPreferenceClick(Preference preference3) {
                        return SettingsFragment.onCreatePreferences$lambda$7(this.f$0, preference3);
                    }
                });
            }
        } else {
            Preference preferenceFindPreference12 = findPreference(getString(R.string.KEY_PREF_CBC_MANUAL));
            if (preferenceFindPreference12 != null) {
                preferenceFindPreference12.setVisible(false);
            }
        }
        if (DataManager.INSTANCE.getAppStatus() != DataManager.AppStatus.GUEST || (preferenceFindPreference2 = findPreference(getString(R.string.KEY_PREF_VEHICLE_BACKUP))) == null) {
            return;
        }
        preferenceFindPreference2.setEnabled(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onCreatePreferences$lambda$0(SettingsFragment settingsFragment, Preference it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        settingsFragment.showDialogPowerSaving();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onCreatePreferences$lambda$1(SettingsFragment settingsFragment, Preference it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        settingsFragment.navigateToUserSettingScreen();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onCreatePreferences$lambda$2(SettingsFragment settingsFragment, Preference it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        settingsFragment.navigateToNotificationSettingScreen();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onCreatePreferences$lambda$3(SettingsFragment settingsFragment, Preference it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        settingsFragment.navigateToVehicleBackupScreen();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onCreatePreferences$lambda$4(SettingsFragment settingsFragment, Preference it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        settingsFragment.navigateToVehicleInfoScreen();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onCreatePreferences$lambda$6(SettingsFragment settingsFragment, Preference it2) {
        String manualUrl;
        String manualUrl2;
        Intrinsics.checkNotNullParameter(it2, "it");
        DataManager dataManager = DataManager.INSTANCE;
        String language = Locale.getDefault().getLanguage();
        Intrinsics.checkNotNullExpressionValue(language, "getLanguage(...)");
        Language language2 = dataManager.getLanguage(language);
        if (language2 != null && (manualUrl2 = language2.getManualUrl()) != null) {
            Timber.INSTANCE.d("User manual " + manualUrl2, new Object[0]);
            WebViewActivity.Companion companion = WebViewActivity.INSTANCE;
            Context contextRequireContext = settingsFragment.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            companion.start(contextRequireContext, manualUrl2);
            return true;
        }
        Country country = DataManager.INSTANCE.getCountry();
        if (country == null || (manualUrl = country.getManualUrl()) == null) {
            return true;
        }
        Timber.INSTANCE.d("User manual " + manualUrl, new Object[0]);
        WebViewActivity.Companion companion2 = WebViewActivity.INSTANCE;
        Context contextRequireContext2 = settingsFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        companion2.start(contextRequireContext2, manualUrl);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onCreatePreferences$lambda$7(SettingsFragment settingsFragment, Preference it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        DataManager dataManager = DataManager.INSTANCE;
        String language = Locale.getDefault().getLanguage();
        Intrinsics.checkNotNullExpressionValue(language, "getLanguage(...)");
        Language language2 = dataManager.getLanguage(language);
        String cxcManualUrl = language2 != null ? language2.getCxcManualUrl() : null;
        if (cxcManualUrl == null) {
            WebViewActivity.Companion companion = WebViewActivity.INSTANCE;
            Context contextRequireContext = settingsFragment.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            Language language3 = DataManager.INSTANCE.getLanguage("en");
            String cxcManualUrl2 = language3 != null ? language3.getCxcManualUrl() : null;
            Intrinsics.checkNotNull(cxcManualUrl2);
            companion.start(contextRequireContext, cxcManualUrl2);
            return true;
        }
        WebViewActivity.Companion companion2 = WebViewActivity.INSTANCE;
        Context contextRequireContext2 = settingsFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        companion2.start(contextRequireContext2, cxcManualUrl);
        return true;
    }

    @Override // com.piaggio.bike.base.BasePreferenceFragment, androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(requireActivity());
        Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        PiaggioAnalyticsKt.setScreen(firebaseAnalytics, fragmentActivityRequireActivity, "settings");
        bindState();
    }

    private final void bindState() {
        final StateFlow<NavigatorLicenseViewModel.UiState> uiState = getNavigatorLicenseViewModel().getUiState();
        FlowKt.launchIn(FlowKt.onEach(FlowKt.distinctUntilChanged(new Flow<NavigatorLicense>() { // from class: com.piaggio.bike.ui.settings.SettingsFragment$bindState$$inlined$mapNotNull$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super NavigatorLicense> flowCollector, Continuation continuation) {
                Object objCollect = uiState.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.settings.SettingsFragment$bindState$$inlined$mapNotNull$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.settings.SettingsFragment$bindState$$inlined$mapNotNull$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.settings.SettingsFragment$bindState$$inlined$mapNotNull$1$2", f = "SettingsFragment.kt", i = {0, 0, 0, 0, 0, 0}, l = {52}, m = "emit", n = {"value", "$completion", "value", "$this$mapNotNull_u24lambda_u246", "transformed", "$i$a$-unsafeTransform-FlowKt__TransformKt$mapNotNull$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0"}, v = 2)
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = anonymousClass1.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        NavigatorLicense navigatorLicense = ((NavigatorLicenseViewModel.UiState) obj).getNavigatorLicense();
                        if (navigatorLicense != null) {
                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                            anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(navigatorLicense);
                            anonymousClass1.I$0 = 0;
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(navigatorLicense, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        int i2 = anonymousClass1.I$0;
                        Object obj3 = anonymousClass1.L$2;
                        Object obj4 = anonymousClass1.L$0;
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }
        }), new AnonymousClass2(this)), LifecycleOwnerKt.getLifecycleScope(this));
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.settings.SettingsFragment$bindState$2, reason: invalid class name */
    /* JADX INFO: compiled from: SettingsFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass2 extends AdaptedFunctionReference implements Function2<NavigatorLicense, Continuation<? super Unit>, Object>, SuspendFunction {
        AnonymousClass2(Object obj) {
            super(2, obj, SettingsFragment.class, "updateNavigatorPreference", "updateNavigatorPreference(Lcom/piaggio/bike/data/model/NavigatorLicense;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(NavigatorLicense navigatorLicense, Continuation<? super Unit> continuation) {
            return SettingsFragment.bindState$updateNavigatorPreference((SettingsFragment) this.receiver, navigatorLicense, continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object bindState$updateNavigatorPreference(SettingsFragment settingsFragment, NavigatorLicense navigatorLicense, Continuation continuation) {
        settingsFragment.updateNavigatorPreference(navigatorLicense);
        return Unit.INSTANCE;
    }

    private final void updateNavigatorPreference(NavigatorLicense navigatorLicense) {
        PreferenceCategory preferenceCategory;
        Preference preferenceFindPreference;
        Timber.INSTANCE.d("Navigator preference: " + navigatorLicense.getStatus() + " - " + navigatorLicense.getExp(), new Object[0]);
        if (DataManager.INSTANCE.isChineseUser() || !NavigatorLicenseFeatureFlag.INSTANCE.getInstance().isEnabled() || navigatorLicense.isNotFound() || (preferenceCategory = (PreferenceCategory) findPreference(getString(R.string.KEY_PREF_CATEGORY_INFO))) == null || (preferenceFindPreference = preferenceCategory.findPreference(getString(R.string.KEY_PREF_NAVIGATOR))) == null) {
            return;
        }
        String associatedVehicleSerial = DataManager.INSTANCE.getAssociatedVehicleSerial();
        if (navigatorLicense.isExpired()) {
            String string = getString(R.string.settings_info_navigator_license_expired);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = getString(R.string.settings_info_navigator_license_serial, associatedVehicleSerial);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            preferenceFindPreference.setSummary(string + " - " + string2);
            preferenceFindPreference.setVisible(true);
            return;
        }
        if (navigatorLicense.isActive()) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string3 = getString(R.string.settings_info_navigator_license_expires_in);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            String str = String.format(string3, Arrays.copyOf(new Object[]{TimeExtensionKt.getDateText$default(navigatorLicense.getExp(), 3, 0, 2, null)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            String string4 = getString(R.string.settings_info_navigator_license_serial, associatedVehicleSerial);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            preferenceFindPreference.setSummary(str + " - " + string4);
            preferenceFindPreference.setVisible(true);
        }
    }

    private final void showDialogPowerSaving() {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        MessageDialogKt.createMessageDialog(contextRequireContext, R.string.navigator_power_saving_whitelist_message, (Function0<Unit>) new Function0() { // from class: com.piaggio.bike.ui.settings.SettingsFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SettingsFragment.showDialogPowerSaving$lambda$0(this.f$0);
            }
        }, (Function0<Unit>) new Function0() { // from class: com.piaggio.bike.ui.settings.SettingsFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showDialogPowerSaving$lambda$0(SettingsFragment settingsFragment) {
        Intent intent = new Intent();
        intent.setAction("android.settings.IGNORE_BATTERY_OPTIMIZATION_SETTINGS");
        settingsFragment.startActivity(intent);
        return Unit.INSTANCE;
    }

    private final void navigateToUserSettingScreen() {
        FragmentActivity activity = getActivity();
        AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
        if (appCompatActivity != null) {
            ActivityExtensionKt.replaceFragmentWithAnimation$default(appCompatActivity, R.id.container, new UserSettingsFragment(), null, true, 4, null);
        }
    }

    private final void navigateToNotificationSettingScreen() {
        FragmentActivity activity = getActivity();
        AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
        if (appCompatActivity != null) {
            ActivityExtensionKt.replaceFragmentWithAnimation$default(appCompatActivity, R.id.container, new NotificationSettingsFragment(), null, true, 4, null);
        }
    }

    private final void navigateToVehicleBackupScreen() {
        FragmentActivity activity = getActivity();
        AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
        if (appCompatActivity != null) {
            ActivityExtensionKt.replaceFragmentWithAnimation$default(appCompatActivity, R.id.container, new BackupDataFragment(), null, true, 4, null);
        }
    }

    private final void navigateToVehicleInfoScreen() {
        FragmentActivity activity = getActivity();
        AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
        if (appCompatActivity != null) {
            ActivityExtensionKt.replaceFragmentWithAnimation$default(appCompatActivity, R.id.container, new VehicleInfoFragment(), null, true, 4, null);
        }
    }
}
