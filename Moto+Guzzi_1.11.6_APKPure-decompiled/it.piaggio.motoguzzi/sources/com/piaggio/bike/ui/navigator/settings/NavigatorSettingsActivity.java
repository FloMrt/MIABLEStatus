package com.piaggio.bike.ui.navigator.settings;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.preference.Preference;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.material.appbar.AppBarLayout;
import com.here.sdk.core.errors.InstantiationErrorException;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseActivity;
import com.piaggio.bike.data.model.NavigatorLicense;
import com.piaggio.bike.databinding.ActivityNavigatorSettingsBinding;
import com.piaggio.bike.ui.commons.WebViewActivity;
import com.piaggio.bike.ui.navigator.detail.NavigatorLicenseDetailActivity;
import com.piaggio.bike.ui.navigator.main.NavigatorLicenseViewModel;
import com.piaggio.bike.ui.navigator.settings.mapDownload.NavigatorMapDownloadActivity;
import com.piaggio.bike.utils.extension.StringExtensionKt;
import com.piaggio.bike.utils.extension.TimeExtensionKt;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.Arrays;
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
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: NavigatorSettingsActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\t\nB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0014¨\u0006\u000b"}, d2 = {"Lcom/piaggio/bike/ui/navigator/settings/NavigatorSettingsActivity;", "Lcom/piaggio/bike/base/BaseViewBindingActivity;", "Lcom/piaggio/bike/databinding/ActivityNavigatorSettingsBinding;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "NavigatorSettingFragment", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class NavigatorSettingsActivity extends Hilt_NavigatorSettingsActivity<ActivityNavigatorSettingsBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String EXTRA_NAVIGATOR_LICENSE = "EXTRA_NAVIGATOR_LICENSE";

    @JvmStatic
    public static final Intent newIntent(Context context, NavigatorLicense navigatorLicense) {
        return INSTANCE.newIntent(context, navigatorLicense);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.settings.NavigatorSettingsActivity$1, reason: invalid class name */
    /* JADX INFO: compiled from: NavigatorSettingsActivity.kt */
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

    public NavigatorSettingsActivity() {
        super(AnonymousClass1.INSTANCE);
    }

    /* JADX INFO: compiled from: NavigatorSettingsActivity.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/piaggio/bike/ui/navigator/settings/NavigatorSettingsActivity$Companion;", "", "<init>", "()V", NavigatorSettingsActivity.EXTRA_NAVIGATOR_LICENSE, "", "newIntent", "Landroid/content/Intent;", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "navigatorLicense", "Lcom/piaggio/bike/data/model/NavigatorLicense;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final Intent newIntent(Context context, NavigatorLicense navigatorLicense) {
            Intent intent = new Intent(context, (Class<?>) NavigatorSettingsActivity.class);
            intent.putExtra(NavigatorSettingsActivity.EXTRA_NAVIGATOR_LICENSE, navigatorLicense);
            return intent;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.ui.navigator.settings.Hilt_NavigatorSettingsActivity, com.piaggio.bike.base.BaseViewBindingActivity, com.piaggio.bike.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        NavigatorSettingsActivity navigatorSettingsActivity = this;
        AppBarLayout root = ((ActivityNavigatorSettingsBinding) getViewBinding()).toolbarLayout.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        BaseActivity.spacingWithStatusBar$default(navigatorSettingsActivity, root, false, 2, null);
        FrameLayout container = ((ActivityNavigatorSettingsBinding) getViewBinding()).container;
        Intrinsics.checkNotNullExpressionValue(container, "container");
        BaseActivity.spacingWithNavigationBar$default(navigatorSettingsActivity, container, false, 2, null);
        setSupportActionBar(((ActivityNavigatorSettingsBinding) getViewBinding()).toolbarLayout.toolbar);
        enableHomeAsUpNavigation(true);
        NavigatorLicense navigatorLicense = (NavigatorLicense) getIntent().getParcelableExtra(EXTRA_NAVIGATOR_LICENSE);
        if (navigatorLicense != null) {
            if (navigatorLicense.isNotFound()) {
                NavigatorLicenseDetailActivity.INSTANCE.start(this);
            }
            getSupportFragmentManager().beginTransaction().replace(R.id.container, NavigatorSettingFragment.INSTANCE.newInstance()).commit();
        }
    }

    /* JADX INFO: compiled from: NavigatorSettingsActivity.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u0016J\u001a\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\b\u0010\u0017\u001a\u00020\u0010H\u0002J\u0010\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u001aH\u0002R\u0019\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/piaggio/bike/ui/navigator/settings/NavigatorSettingsActivity$NavigatorSettingFragment;", "Lcom/piaggio/bike/base/BasePreferenceFragment;", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "getTAG", "()Ljava/lang/String;", "navigatorLicenseViewModel", "Lcom/piaggio/bike/ui/navigator/main/NavigatorLicenseViewModel;", "getNavigatorLicenseViewModel", "()Lcom/piaggio/bike/ui/navigator/main/NavigatorLicenseViewModel;", "navigatorLicenseViewModel$delegate", "Lkotlin/Lazy;", "onCreatePreferences", "", "savedInstanceState", "Landroid/os/Bundle;", "rootKey", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "bindState", "showNavigatorLicenseInfo", "navigatorLicense", "Lcom/piaggio/bike/data/model/NavigatorLicense;", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    @AndroidEntryPoint
    public static final class NavigatorSettingFragment extends Hilt_NavigatorSettingsActivity_NavigatorSettingFragment {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String TAG = NavigatorSettingFragment.class.getSimpleName();

        /* JADX INFO: renamed from: navigatorLicenseViewModel$delegate, reason: from kotlin metadata */
        private final Lazy navigatorLicenseViewModel;

        @JvmStatic
        public static final NavigatorSettingFragment newInstance() {
            return INSTANCE.newInstance();
        }

        public NavigatorSettingFragment() {
            final NavigatorSettingFragment navigatorSettingFragment = this;
            final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.piaggio.bike.ui.navigator.settings.NavigatorSettingsActivity$NavigatorSettingFragment$special$$inlined$viewModels$default$1
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final Fragment invoke() {
                    return navigatorSettingFragment;
                }
            };
            final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.piaggio.bike.ui.navigator.settings.NavigatorSettingsActivity$NavigatorSettingFragment$special$$inlined$viewModels$default$2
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
            this.navigatorLicenseViewModel = FragmentViewModelLazyKt.createViewModelLazy(navigatorSettingFragment, Reflection.getOrCreateKotlinClass(NavigatorLicenseViewModel.class), new Function0<ViewModelStore>() { // from class: com.piaggio.bike.ui.navigator.settings.NavigatorSettingsActivity$NavigatorSettingFragment$special$$inlined$viewModels$default$3
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final ViewModelStore invoke() {
                    return FragmentViewModelLazyKt.m178viewModels$lambda1(lazy).getViewModelStore();
                }
            }, new Function0<CreationExtras>() { // from class: com.piaggio.bike.ui.navigator.settings.NavigatorSettingsActivity$NavigatorSettingFragment$special$$inlined$viewModels$default$4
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
            }, new Function0<ViewModelProvider.Factory>() { // from class: com.piaggio.bike.ui.navigator.settings.NavigatorSettingsActivity$NavigatorSettingFragment$special$$inlined$viewModels$default$5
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
                    return (hasDefaultViewModelProviderFactory == null || (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory()) == null) ? navigatorSettingFragment.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
                }
            });
        }

        public final String getTAG() {
            return this.TAG;
        }

        /* JADX INFO: compiled from: NavigatorSettingsActivity.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/piaggio/bike/ui/navigator/settings/NavigatorSettingsActivity$NavigatorSettingFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/piaggio/bike/ui/navigator/settings/NavigatorSettingsActivity$NavigatorSettingFragment;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            @JvmStatic
            public final NavigatorSettingFragment newInstance() {
                return new NavigatorSettingFragment();
            }
        }

        private final NavigatorLicenseViewModel getNavigatorLicenseViewModel() {
            return (NavigatorLicenseViewModel) this.navigatorLicenseViewModel.getValue();
        }

        @Override // androidx.preference.PreferenceFragmentCompat
        public void onCreatePreferences(Bundle savedInstanceState, String rootKey) {
            setPreferencesFromResource(R.xml.navigator_settings_preferences, rootKey);
            setHasOptionsMenu(true);
        }

        @Override // com.piaggio.bike.base.BasePreferenceFragment, androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
        public void onViewCreated(View view, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(view, "view");
            super.onViewCreated(view, savedInstanceState);
            final Preference preferenceFindPreference = findPreference(getString(R.string.NAVI_PREF_SUBSCRIPTION));
            if (preferenceFindPreference != null) {
                preferenceFindPreference.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: com.piaggio.bike.ui.navigator.settings.NavigatorSettingsActivity$NavigatorSettingFragment$$ExternalSyntheticLambda0
                    @Override // androidx.preference.Preference.OnPreferenceClickListener
                    public final boolean onPreferenceClick(Preference preference) {
                        return NavigatorSettingsActivity.NavigatorSettingFragment.onViewCreated$lambda$0$0(preferenceFindPreference, preference);
                    }
                });
            }
            Preference preferenceFindPreference2 = findPreference(getString(R.string.NAVI_PREF_VOICE_SETTINGS));
            if (preferenceFindPreference2 != null) {
                preferenceFindPreference2.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: com.piaggio.bike.ui.navigator.settings.NavigatorSettingsActivity$NavigatorSettingFragment$$ExternalSyntheticLambda1
                    @Override // androidx.preference.Preference.OnPreferenceClickListener
                    public final boolean onPreferenceClick(Preference preference) {
                        return NavigatorSettingsActivity.NavigatorSettingFragment.onViewCreated$lambda$1(this.f$0, preference);
                    }
                });
            }
            Preference preferenceFindPreference3 = findPreference(getString(R.string.NAVI_PREF_MAP_DOWNLOAD));
            if (preferenceFindPreference3 != null) {
                preferenceFindPreference3.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: com.piaggio.bike.ui.navigator.settings.NavigatorSettingsActivity$NavigatorSettingFragment$$ExternalSyntheticLambda2
                    @Override // androidx.preference.Preference.OnPreferenceClickListener
                    public final boolean onPreferenceClick(Preference preference) {
                        return NavigatorSettingsActivity.NavigatorSettingFragment.onViewCreated$lambda$2(this.f$0, preference);
                    }
                });
            }
            try {
                Preference preferenceFindPreference4 = findPreference(getString(R.string.NAVI_PREF_HERE_SDK_PRIVACY));
                if (preferenceFindPreference4 != null) {
                    preferenceFindPreference4.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: com.piaggio.bike.ui.navigator.settings.NavigatorSettingsActivity$NavigatorSettingFragment$$ExternalSyntheticLambda3
                        @Override // androidx.preference.Preference.OnPreferenceClickListener
                        public final boolean onPreferenceClick(Preference preference) {
                            return NavigatorSettingsActivity.NavigatorSettingFragment.onViewCreated$lambda$3(this.f$0, preference);
                        }
                    });
                }
                bindState();
            } catch (InstantiationErrorException e) {
                throw new RuntimeException("Initialization failed: " + e.getMessage());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean onViewCreated$lambda$0$0(Preference preference, Preference it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            NavigatorLicenseDetailActivity.INSTANCE.start(preference.getContext());
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean onViewCreated$lambda$1(NavigatorSettingFragment navigatorSettingFragment, Preference it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            navigatorSettingFragment.startActivity(new Intent(navigatorSettingFragment.requireContext(), (Class<?>) NavigatorSettingsLanguageActivity.class));
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean onViewCreated$lambda$2(NavigatorSettingFragment navigatorSettingFragment, Preference it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            navigatorSettingFragment.startActivity(new Intent(navigatorSettingFragment.requireContext(), (Class<?>) NavigatorMapDownloadActivity.class));
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean onViewCreated$lambda$3(NavigatorSettingFragment navigatorSettingFragment, Preference it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            Context context = navigatorSettingFragment.getContext();
            if (context == null) {
                return true;
            }
            WebViewActivity.Companion companion = WebViewActivity.INSTANCE;
            String string = navigatorSettingFragment.getString(R.string.NAVI_PREF_HERE_SDK_PRIVACY_URL);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            companion.start(context, string);
            return true;
        }

        private final void bindState() {
            final StateFlow<NavigatorLicenseViewModel.UiState> uiState = getNavigatorLicenseViewModel().getUiState();
            FlowKt.launchIn(FlowKt.onEach(FlowKt.distinctUntilChanged(new Flow<NavigatorLicense>() { // from class: com.piaggio.bike.ui.navigator.settings.NavigatorSettingsActivity$NavigatorSettingFragment$bindState$$inlined$mapNotNull$1
                @Override // kotlinx.coroutines.flow.Flow
                public Object collect(FlowCollector<? super NavigatorLicense> flowCollector, Continuation continuation) {
                    Object objCollect = uiState.collect(new AnonymousClass2(flowCollector), continuation);
                    return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.settings.NavigatorSettingsActivity$NavigatorSettingFragment$bindState$$inlined$mapNotNull$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: Emitters.kt */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                public static final class AnonymousClass2<T> implements FlowCollector {
                    final /* synthetic */ FlowCollector $this_unsafeFlow;

                    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.settings.NavigatorSettingsActivity$NavigatorSettingFragment$bindState$$inlined$mapNotNull$1$2$1, reason: invalid class name */
                    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.settings.NavigatorSettingsActivity$NavigatorSettingFragment$bindState$$inlined$mapNotNull$1$2", f = "NavigatorSettingsActivity.kt", i = {0, 0, 0, 0, 0, 0}, l = {52}, m = "emit", n = {"value", "$completion", "value", "$this$mapNotNull_u24lambda_u246", "transformed", "$i$a$-unsafeTransform-FlowKt__TransformKt$mapNotNull$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0"}, v = 2)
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
            }), new NavigatorSettingsActivity$NavigatorSettingFragment$bindState$2(this)), LifecycleOwnerKt.getLifecycleScope(this));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ Object bindState$showNavigatorLicenseInfo(NavigatorSettingFragment navigatorSettingFragment, NavigatorLicense navigatorLicense, Continuation continuation) {
            navigatorSettingFragment.showNavigatorLicenseInfo(navigatorLicense);
            return Unit.INSTANCE;
        }

        private final void showNavigatorLicenseInfo(NavigatorLicense navigatorLicense) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (!navigatorLicense.isNotFound()) {
                if (navigatorLicense.isExpired()) {
                    SpannableStringBuilder spannableStringBuilderAppend = spannableStringBuilder.append((CharSequence) getString(R.string.navigator_label_expired));
                    Intrinsics.checkNotNullExpressionValue(spannableStringBuilderAppend, "append(...)");
                    Context contextRequireContext = requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    StringExtensionKt.setColorSpan(spannableStringBuilderAppend, contextRequireContext, R.color.text_color_preference_expired, 0, spannableStringBuilder.length());
                } else if (navigatorLicense.isActive()) {
                    if (navigatorLicense.isExpiredSoon()) {
                        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                        String string = getString(R.string.navigator_label_expiration_days);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(navigatorLicense.getRemainingDayToExpired())}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        SpannableStringBuilder spannableStringBuilderAppend2 = spannableStringBuilder.append((CharSequence) str);
                        Intrinsics.checkNotNullExpressionValue(spannableStringBuilderAppend2, "append(...)");
                        Context contextRequireContext2 = requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                        StringExtensionKt.setColorSpan(spannableStringBuilderAppend2, contextRequireContext2, R.color.text_color_preference_expire_in_30_days, 0, spannableStringBuilder.length());
                    } else {
                        String dateText$default = TimeExtensionKt.getDateText$default(navigatorLicense.getExp(), 3, 0, 2, null);
                        if (dateText$default == null) {
                            dateText$default = "";
                        }
                        SpannableStringBuilder spannableStringBuilderAppend3 = spannableStringBuilder.append((CharSequence) dateText$default);
                        Intrinsics.checkNotNullExpressionValue(spannableStringBuilderAppend3, "append(...)");
                        Context contextRequireContext3 = requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
                        StringExtensionKt.setColorSpan(spannableStringBuilderAppend3, contextRequireContext3, R.color.text_color_preference_active, 0, spannableStringBuilder.length());
                    }
                }
            }
            Preference preferenceFindPreference = findPreference(getString(R.string.NAVI_PREF_SUBSCRIPTION));
            if (preferenceFindPreference != null) {
                preferenceFindPreference.setSummary(spannableStringBuilder);
            }
        }
    }
}
