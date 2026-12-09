package com.piaggio.bike.ui.home;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.appdoit.utils.resources.XRResourcesUtils;
import com.google.android.material.appbar.AppBarLayout;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseFragment;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.analytics.PiaggioAnalyticsKt;
import com.piaggio.bike.data.entities.HomeMenuItem;
import com.piaggio.bike.data.featureflag.NavigatorLicenseFeatureFlag;
import com.piaggio.bike.data.model.NavigatorLicense;
import com.piaggio.bike.data.vehicle.VehicleModel;
import com.piaggio.bike.database.entities.Vehicle;
import com.piaggio.bike.databinding.FragmentHomeMenuItemBinding;
import com.piaggio.bike.databinding.FragmentMenuBinding;
import com.piaggio.bike.ui.navigator.main.NavigatorLicenseViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: HomeMenuFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 .2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002-.B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0014H\u0016J\u0018\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J \u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\rH\u0002J\b\u0010 \u001a\u00020\u0014H\u0016J\u0010\u0010!\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020#H\u0002J\u0018\u0010$\u001a\u00020\u00142\u0006\u0010%\u001a\u00020&2\u0006\u0010\u001f\u001a\u00020\rH\u0002J\u0014\u0010'\u001a\u00020\u0014*\u00020(2\u0006\u0010\u001f\u001a\u00020\rH\u0002J\u0014\u0010)\u001a\u00020\u0014*\u00020(2\u0006\u0010\u001f\u001a\u00020\rH\u0002J\u0014\u0010*\u001a\u00020\u0014*\u00020(2\u0006\u0010\u001f\u001a\u00020\rH\u0002J\u0010\u0010+\u001a\u00020\u00142\u0006\u0010,\u001a\u00020\rH\u0002R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR!\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\n\u001a\u0004\b\u000e\u0010\u000fR\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/piaggio/bike/ui/home/HomeMenuFragment;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentMenuBinding;", "<init>", "()V", "navigatorLicenseViewModel", "Lcom/piaggio/bike/ui/navigator/main/NavigatorLicenseViewModel;", "getNavigatorLicenseViewModel", "()Lcom/piaggio/bike/ui/navigator/main/NavigatorLicenseViewModel;", "navigatorLicenseViewModel$delegate", "Lkotlin/Lazy;", HomeMenuFragment.ARG_MENU_ITEM_LIST, "", "Lcom/piaggio/bike/data/entities/HomeMenuItem;", "getMenuItemList", "()Ljava/util/List;", "menuItemList$delegate", "interactionListener", "Lcom/piaggio/bike/ui/home/HomeMenuFragment$InteractionListener;", "bindView", "", "onAttach", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "onDetach", "populateMenu", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "addItemView", "homeMenuItem", "bindState", "updateNavigatorPreference", "navigatorLicense", "Lcom/piaggio/bike/data/model/NavigatorLicense;", "setMenuInfo", "itemView", "Lcom/piaggio/bike/databinding/FragmentHomeMenuItemBinding;", "setTextMenu", "Landroid/widget/TextView;", "setTextColorMenu", "setIconMenu", "onMenuItemClick", "menuItem", "InteractionListener", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class HomeMenuFragment extends Hilt_HomeMenuFragment<FragmentMenuBinding> {
    private static final String ARG_MENU_ITEM_LIST = "menuItemList";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private InteractionListener interactionListener;

    /* JADX INFO: renamed from: menuItemList$delegate, reason: from kotlin metadata */
    private final Lazy menuItemList;

    /* JADX INFO: renamed from: navigatorLicenseViewModel$delegate, reason: from kotlin metadata */
    private final Lazy navigatorLicenseViewModel;

    /* JADX INFO: compiled from: HomeMenuFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/ui/home/HomeMenuFragment$InteractionListener;", "", "onMenuItemClick", "", "menuItem", "Lcom/piaggio/bike/data/entities/HomeMenuItem;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface InteractionListener {
        void onMenuItemClick(HomeMenuItem menuItem);
    }

    @JvmStatic
    public static final HomeMenuFragment newInstance(List<HomeMenuItem> list) {
        return INSTANCE.newInstance(list);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.home.HomeMenuFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: HomeMenuFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentMenuBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentMenuBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentMenuBinding;", 0);
        }

        public final FragmentMenuBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentMenuBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentMenuBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public HomeMenuFragment() {
        super(AnonymousClass1.INSTANCE);
        final HomeMenuFragment homeMenuFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.piaggio.bike.ui.home.HomeMenuFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return homeMenuFragment;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.piaggio.bike.ui.home.HomeMenuFragment$special$$inlined$viewModels$default$2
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
        this.navigatorLicenseViewModel = FragmentViewModelLazyKt.createViewModelLazy(homeMenuFragment, Reflection.getOrCreateKotlinClass(NavigatorLicenseViewModel.class), new Function0<ViewModelStore>() { // from class: com.piaggio.bike.ui.home.HomeMenuFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return FragmentViewModelLazyKt.m178viewModels$lambda1(lazy).getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.piaggio.bike.ui.home.HomeMenuFragment$special$$inlined$viewModels$default$4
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
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.piaggio.bike.ui.home.HomeMenuFragment$special$$inlined$viewModels$default$5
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
                return (hasDefaultViewModelProviderFactory == null || (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory()) == null) ? homeMenuFragment.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
            }
        });
        this.menuItemList = LazyKt.lazy(new Function0() { // from class: com.piaggio.bike.ui.home.HomeMenuFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HomeMenuFragment.menuItemList_delegate$lambda$0(this.f$0);
            }
        });
    }

    /* JADX INFO: compiled from: HomeMenuFragment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/piaggio/bike/ui/home/HomeMenuFragment$Companion;", "", "<init>", "()V", "ARG_MENU_ITEM_LIST", "", "newInstance", "Lcom/piaggio/bike/ui/home/HomeMenuFragment;", HomeMenuFragment.ARG_MENU_ITEM_LIST, "", "Lcom/piaggio/bike/data/entities/HomeMenuItem;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final HomeMenuFragment newInstance(List<HomeMenuItem> menuItemList) {
            Intrinsics.checkNotNullParameter(menuItemList, "menuItemList");
            HomeMenuFragment homeMenuFragment = new HomeMenuFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList(HomeMenuFragment.ARG_MENU_ITEM_LIST, new ArrayList<>(menuItemList));
            homeMenuFragment.setArguments(bundle);
            return homeMenuFragment;
        }
    }

    private final NavigatorLicenseViewModel getNavigatorLicenseViewModel() {
        return (NavigatorLicenseViewModel) this.navigatorLicenseViewModel.getValue();
    }

    private final List<HomeMenuItem> getMenuItemList() {
        return (List) this.menuItemList.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List menuItemList_delegate$lambda$0(HomeMenuFragment homeMenuFragment) {
        ArrayList parcelableArrayList;
        Bundle arguments = homeMenuFragment.getArguments();
        return (arguments == null || (parcelableArrayList = arguments.getParcelableArrayList(ARG_MENU_ITEM_LIST)) == null) ? CollectionsKt.emptyList() : parcelableArrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void bindView() {
        super.bindView();
        AppBarLayout root = ((FragmentMenuBinding) getViewBinding()).toolbarLayout.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        BaseFragment.spacingWithStatusBar$default(this, root, false, 0, 6, null);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        LinearLayout menuMainContainer = ((FragmentMenuBinding) getViewBinding()).menuMainContainer;
        Intrinsics.checkNotNullExpressionValue(menuMainContainer, "menuMainContainer");
        populateMenu(layoutInflaterFrom, menuMainContainer);
        FirebaseAnalytics firebaseAnalytics = getFirebaseAnalytics();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        PiaggioAnalyticsKt.setScreen(firebaseAnalytics, fragmentActivityRequireActivity, "menu");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.ui.home.Hilt_HomeMenuFragment, com.piaggio.bike.base.BaseFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (context instanceof InteractionListener) {
            this.interactionListener = (InteractionListener) context;
            return;
        }
        throw new RuntimeException(context + " must implement " + InteractionListener.class.getSimpleName());
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.interactionListener = null;
    }

    private final void populateMenu(LayoutInflater inflater, ViewGroup container) {
        container.removeAllViews();
        Iterator<HomeMenuItem> it2 = getMenuItemList().iterator();
        while (it2.hasNext()) {
            addItemView(inflater, container, it2.next());
        }
    }

    private final void addItemView(LayoutInflater inflater, ViewGroup container, HomeMenuItem homeMenuItem) {
        VehicleModel associatedVehicleModel;
        if (homeMenuItem.hasPermission(DataManager.INSTANCE.getAppStatus().getStatusId())) {
            if (homeMenuItem.getAppSection() != HomeMenuItem.AppSection.DEVICE_MANAGEMENT || (associatedVehicleModel = DataManager.INSTANCE.getAssociatedVehicleModel()) == null || associatedVehicleModel.canManageDevices()) {
                if (homeMenuItem.getAppSection() != HomeMenuItem.AppSection.NAVIGATOR_SUBSCRIPTION || NavigatorLicenseFeatureFlag.INSTANCE.getInstance().isEnabled()) {
                    if (homeMenuItem.getAppSection() == HomeMenuItem.AppSection.VEHICLE_FEATURES) {
                        VehicleModel associatedVehicleModel2 = DataManager.INSTANCE.getAssociatedVehicleModel();
                        if (associatedVehicleModel2 != null && associatedVehicleModel2.getFeatureBitmask() == 0) {
                            return;
                        }
                        Vehicle associatedVehicle = DataManager.INSTANCE.getAssociatedVehicle();
                        if ((associatedVehicle != null ? associatedVehicle.getDbs() : null) == null) {
                            return;
                        }
                        Vehicle associatedVehicle2 = DataManager.INSTANCE.getAssociatedVehicle();
                        if ((associatedVehicle2 != null ? associatedVehicle2.getRealVin() : null) == null) {
                            return;
                        }
                    }
                    FragmentHomeMenuItemBinding fragmentHomeMenuItemBindingInflate = FragmentHomeMenuItemBinding.inflate(getLayoutInflater(), container, false);
                    Intrinsics.checkNotNull(fragmentHomeMenuItemBindingInflate);
                    setMenuInfo(fragmentHomeMenuItemBindingInflate, homeMenuItem);
                    container.addView(fragmentHomeMenuItemBindingInflate.getRoot());
                }
            }
        }
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void bindState() {
        final StateFlow<NavigatorLicenseViewModel.UiState> uiState = getNavigatorLicenseViewModel().getUiState();
        FlowKt.launchIn(FlowKt.onEach(FlowKt.distinctUntilChanged(new Flow<NavigatorLicense>() { // from class: com.piaggio.bike.ui.home.HomeMenuFragment$bindState$$inlined$mapNotNull$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super NavigatorLicense> flowCollector, Continuation continuation) {
                Object objCollect = uiState.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.home.HomeMenuFragment$bindState$$inlined$mapNotNull$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.home.HomeMenuFragment$bindState$$inlined$mapNotNull$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.home.HomeMenuFragment$bindState$$inlined$mapNotNull$1$2", f = "HomeMenuFragment.kt", i = {0, 0, 0, 0, 0, 0}, l = {52}, m = "emit", n = {"value", "$completion", "value", "$this$mapNotNull_u24lambda_u246", "transformed", "$i$a$-unsafeTransform-FlowKt__TransformKt$mapNotNull$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0"}, v = 2)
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

    /* JADX INFO: renamed from: com.piaggio.bike.ui.home.HomeMenuFragment$bindState$2, reason: invalid class name */
    /* JADX INFO: compiled from: HomeMenuFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass2 extends AdaptedFunctionReference implements Function2<NavigatorLicense, Continuation<? super Unit>, Object>, SuspendFunction {
        AnonymousClass2(Object obj) {
            super(2, obj, HomeMenuFragment.class, "updateNavigatorPreference", "updateNavigatorPreference(Lcom/piaggio/bike/data/model/NavigatorLicense;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(NavigatorLicense navigatorLicense, Continuation<? super Unit> continuation) {
            return HomeMenuFragment.bindState$updateNavigatorPreference((HomeMenuFragment) this.receiver, navigatorLicense, continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object bindState$updateNavigatorPreference(HomeMenuFragment homeMenuFragment, NavigatorLicense navigatorLicense, Continuation continuation) {
        homeMenuFragment.updateNavigatorPreference(navigatorLicense);
        return Unit.INSTANCE;
    }

    private final void updateNavigatorPreference(NavigatorLicense navigatorLicense) {
        Object next;
        View view;
        View viewFindViewById;
        Iterator<T> it2 = getMenuItemList().iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (((HomeMenuItem) next).getAppSection() != HomeMenuItem.AppSection.NAVIGATOR_SUBSCRIPTION);
        HomeMenuItem homeMenuItem = (HomeMenuItem) next;
        if (homeMenuItem == null || (view = getView()) == null || (viewFindViewById = view.findViewById(homeMenuItem.getId())) == null) {
            return;
        }
        FragmentHomeMenuItemBinding fragmentHomeMenuItemBindingBind = FragmentHomeMenuItemBinding.bind(viewFindViewById);
        Intrinsics.checkNotNullExpressionValue(fragmentHomeMenuItemBindingBind, "bind(...)");
        if (navigatorLicense.isActive()) {
            if (navigatorLicense.isExpiredSoon()) {
                fragmentHomeMenuItemBindingBind.imgBadge.setImageResource(R.drawable.navigator_expire_soon_badge);
                ImageView imgBadge = fragmentHomeMenuItemBindingBind.imgBadge;
                Intrinsics.checkNotNullExpressionValue(imgBadge, "imgBadge");
                imgBadge.setVisibility(0);
                return;
            }
            ImageView imgBadge2 = fragmentHomeMenuItemBindingBind.imgBadge;
            Intrinsics.checkNotNullExpressionValue(imgBadge2, "imgBadge");
            imgBadge2.setVisibility(8);
            return;
        }
        if (navigatorLicense.isExpired()) {
            fragmentHomeMenuItemBindingBind.imgBadge.setImageResource(R.drawable.navigator_expired_badge);
            ImageView imgBadge3 = fragmentHomeMenuItemBindingBind.imgBadge;
            Intrinsics.checkNotNullExpressionValue(imgBadge3, "imgBadge");
            imgBadge3.setVisibility(0);
            return;
        }
        if (navigatorLicense.isNotFound()) {
            ImageView imgBadge4 = fragmentHomeMenuItemBindingBind.imgBadge;
            Intrinsics.checkNotNullExpressionValue(imgBadge4, "imgBadge");
            imgBadge4.setVisibility(8);
        }
    }

    private final void setMenuInfo(FragmentHomeMenuItemBinding itemView, final HomeMenuItem homeMenuItem) {
        itemView.getRoot().setId(homeMenuItem.getId());
        TextView menuItemLabel = itemView.menuItemLabel;
        Intrinsics.checkNotNullExpressionValue(menuItemLabel, "menuItemLabel");
        setTextMenu(menuItemLabel, homeMenuItem);
        TextView menuItemLabel2 = itemView.menuItemLabel;
        Intrinsics.checkNotNullExpressionValue(menuItemLabel2, "menuItemLabel");
        setTextColorMenu(menuItemLabel2, homeMenuItem);
        TextView menuItemLabel3 = itemView.menuItemLabel;
        Intrinsics.checkNotNullExpressionValue(menuItemLabel3, "menuItemLabel");
        setIconMenu(menuItemLabel3, homeMenuItem);
        ImageView menuItemChevron = itemView.menuItemChevron;
        Intrinsics.checkNotNullExpressionValue(menuItemChevron, "menuItemChevron");
        menuItemChevron.setVisibility(homeMenuItem.getShowRightArrow() ? 0 : 8);
        ImageView imgBadge = itemView.imgBadge;
        Intrinsics.checkNotNullExpressionValue(imgBadge, "imgBadge");
        imgBadge.setVisibility(homeMenuItem.getShowBadge() ? 0 : 8);
        itemView.getRoot().setClickable(true);
        itemView.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.home.HomeMenuFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.onMenuItemClick(homeMenuItem);
            }
        });
    }

    private final void setTextMenu(TextView textView, HomeMenuItem homeMenuItem) {
        XRResourcesUtils xRResourcesUtils = XRResourcesUtils.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        textView.setText(xRResourcesUtils.getStringResourceByName(contextRequireContext, homeMenuItem.getLocalizedStringKey(), homeMenuItem.getSectionName()));
    }

    private final void setTextColorMenu(TextView textView, HomeMenuItem homeMenuItem) {
        if (Intrinsics.areEqual(homeMenuItem.getSectionName(), HomeMenuItem.AppSection.LOGOUT.getSectionId())) {
            textView.setTextColor(ContextCompat.getColor(requireContext(), R.color.appColorAccent));
        }
    }

    private final void setIconMenu(TextView textView, HomeMenuItem homeMenuItem) {
        XRResourcesUtils xRResourcesUtils = XRResourcesUtils.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        textView.setCompoundDrawablesWithIntrinsicBounds(xRResourcesUtils.getDrawableResourceIdFromName(contextRequireContext, homeMenuItem.getIconName()), 0, 0, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onMenuItemClick(HomeMenuItem menuItem) {
        InteractionListener interactionListener = this.interactionListener;
        if (interactionListener != null) {
            interactionListener.onMenuItemClick(menuItem);
        }
    }
}
