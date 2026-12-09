package com.piaggio.bike.ui.vehicle.features.catalog;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.FlowExtKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import com.facebook.internal.ServerProtocol;
import com.hella.pmp3lib.BLE;
import com.piaggio.bike.R;
import com.piaggio.bike.core.adapter.AdapterBuilderKt;
import com.piaggio.bike.core.adapter.RowView;
import com.piaggio.bike.core.adapter.TemplateAdapter;
import com.piaggio.bike.core.extension.ViewExt__ViewExtKt;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.model.AdvancedFeature;
import com.piaggio.bike.data.model.request.CheckDashboardStatusRequest;
import com.piaggio.bike.database.entities.Vehicle;
import com.piaggio.bike.databinding.FragmentFeatureCatalogBinding;
import com.piaggio.bike.databinding.ItemAdvancedFeatureBinding;
import com.piaggio.bike.ui.commons.DialogSettings;
import com.piaggio.bike.ui.commons.DialogsKt;
import com.piaggio.bike.ui.vehicle.features.VehicleFeaturesActivity;
import com.piaggio.bike.ui.vehicle.features.purchase.detail.FeaturePurchaseDetailFragment;
import com.piaggio.bike.utils.InAppPurchaser;
import com.piaggio.bike.utils.extension.ActivityExtensionKt;
import com.piaggio.bike.utils.extension.LayoutInflateExtensionsKt;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import timber.log.Timber;

/* JADX INFO: compiled from: FeatureCatalogFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\b\u0007\u0018\u0000 &2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001&B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0012H\u0016J\b\u0010\u0014\u001a\u00020\u0012H\u0016J\u0016\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0017H\u0082@¢\u0006\u0002\u0010\u0018J\b\u0010\u0019\u001a\u00020\u0012H\u0002J.\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010 H\u0002J\u001c\u0010!\u001a\u00020\u00122\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001e0#H\u0082@¢\u0006\u0002\u0010$J\b\u0010%\u001a\u00020\u0012H\u0002R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eX\u0082.¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/catalog/FeatureCatalogFragment;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentFeatureCatalogBinding;", "<init>", "()V", "viewModel", "Lcom/piaggio/bike/ui/vehicle/features/catalog/FeatureCatalogViewModel;", "getViewModel", "()Lcom/piaggio/bike/ui/vehicle/features/catalog/FeatureCatalogViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "inAppPurchaser", "Lcom/piaggio/bike/utils/InAppPurchaser;", "adapter", "Lcom/piaggio/bike/core/adapter/TemplateAdapter;", "Lcom/piaggio/bike/data/model/AdvancedFeature;", "Lcom/piaggio/bike/databinding/ItemAdvancedFeatureBinding;", "bindView", "", "onDestroyView", "bindState", "handleUIState", ServerProtocol.DIALOG_PARAM_STATE, "Lcom/piaggio/bike/ui/vehicle/features/catalog/FeatureCatalogContract$State;", "(Lcom/piaggio/bike/ui/vehicle/features/catalog/FeatureCatalogContract$State;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setUpInAppBilling", "showIapErrorDialog", "billingErrorCode", "", "positiveButton", "", "positiveCallback", "Lkotlin/Function0;", "fetchProducts", "productIds", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendVehicleInfo", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class FeatureCatalogFragment extends Hilt_FeatureCatalogFragment<FragmentFeatureCatalogBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private TemplateAdapter<AdvancedFeature, ItemAdvancedFeatureBinding> adapter;
    private InAppPurchaser inAppPurchaser;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.catalog.FeatureCatalogFragment$fetchProducts$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FeatureCatalogFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.catalog.FeatureCatalogFragment", f = "FeatureCatalogFragment.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {161}, m = "fetchProducts", n = {"productIds", "$this$mapNotNull$iv", "$this$mapNotNullTo$iv$iv", "destination$iv$iv", "$this$forEach$iv$iv$iv", "element$iv$iv$iv", "element$iv$iv", "sku", "$i$f$mapNotNull", "$i$f$mapNotNullTo", "$i$f$forEach", "$i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv", "$i$a$-mapNotNull-FeatureCatalogFragment$fetchProducts$productDetailsList$1"}, nl = {207}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$6", "L$7", "L$8", "I$0", "I$1", "I$2", "I$3", "I$4"}, v = 2)
    static final class C05351 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;
        /* synthetic */ Object result;

        C05351(Continuation<? super C05351> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FeatureCatalogFragment.this.fetchProducts(null, this);
        }
    }

    @JvmStatic
    public static final FeatureCatalogFragment newInstance() {
        return INSTANCE.newInstance();
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.catalog.FeatureCatalogFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: FeatureCatalogFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentFeatureCatalogBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentFeatureCatalogBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentFeatureCatalogBinding;", 0);
        }

        public final FragmentFeatureCatalogBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentFeatureCatalogBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentFeatureCatalogBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public FeatureCatalogFragment() {
        super(AnonymousClass1.INSTANCE);
        final FeatureCatalogFragment featureCatalogFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.piaggio.bike.ui.vehicle.features.catalog.FeatureCatalogFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return featureCatalogFragment;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.piaggio.bike.ui.vehicle.features.catalog.FeatureCatalogFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.createViewModelLazy(featureCatalogFragment, Reflection.getOrCreateKotlinClass(FeatureCatalogViewModel.class), new Function0<ViewModelStore>() { // from class: com.piaggio.bike.ui.vehicle.features.catalog.FeatureCatalogFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return FragmentViewModelLazyKt.m178viewModels$lambda1(lazy).getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.piaggio.bike.ui.vehicle.features.catalog.FeatureCatalogFragment$special$$inlined$viewModels$default$4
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
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.piaggio.bike.ui.vehicle.features.catalog.FeatureCatalogFragment$special$$inlined$viewModels$default$5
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
                return (hasDefaultViewModelProviderFactory == null || (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory()) == null) ? featureCatalogFragment.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
            }
        });
    }

    private final FeatureCatalogViewModel getViewModel() {
        return (FeatureCatalogViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: compiled from: FeatureCatalogFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/catalog/FeatureCatalogFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/piaggio/bike/ui/vehicle/features/catalog/FeatureCatalogFragment;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final FeatureCatalogFragment newInstance() {
            return new FeatureCatalogFragment();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void bindView() {
        super.bindView();
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.piaggio.bike.ui.vehicle.features.VehicleFeaturesActivity");
        ((VehicleFeaturesActivity) activity).showToolbar(true);
        setUpInAppBilling();
        TemplateAdapter<AdvancedFeature, ItemAdvancedFeatureBinding> templateAdapter = null;
        this.adapter = AdapterBuilderKt.adapterOf$default(new Function1() { // from class: com.piaggio.bike.ui.vehicle.features.catalog.FeatureCatalogFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FeatureCatalogFragment.bindView$lambda$0((ViewGroup) obj);
            }
        }, new Function2() { // from class: com.piaggio.bike.ui.vehicle.features.catalog.FeatureCatalogFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return FeatureCatalogFragment.bindView$lambda$1(this.f$0, (RowView) obj, (TemplateAdapter) obj2);
            }
        }, null, 4, null);
        ((FragmentFeatureCatalogBinding) getViewBinding()).recyclerView.addItemDecoration(new DividerItemDecoration(getContext(), 1));
        RecyclerView recyclerView = ((FragmentFeatureCatalogBinding) getViewBinding()).recyclerView;
        TemplateAdapter<AdvancedFeature, ItemAdvancedFeatureBinding> templateAdapter2 = this.adapter;
        if (templateAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            templateAdapter = templateAdapter2;
        }
        recyclerView.setAdapter(templateAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ItemAdvancedFeatureBinding bindView$lambda$0(ViewGroup adapterOf) {
        Intrinsics.checkNotNullParameter(adapterOf, "$this$adapterOf");
        ViewBinding viewBindingInflate = LayoutInflateExtensionsKt.inflate(adapterOf, FeatureCatalogFragment$bindView$1$1.INSTANCE);
        Intrinsics.checkNotNullExpressionValue(viewBindingInflate, "inflate(...)");
        return (ItemAdvancedFeatureBinding) viewBindingInflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindView$lambda$1(final FeatureCatalogFragment featureCatalogFragment, RowView rowView, TemplateAdapter templateAdapter) {
        Intrinsics.checkNotNullParameter(rowView, "rowView");
        Intrinsics.checkNotNullParameter(templateAdapter, "<unused var>");
        Pair row = rowView.getRow();
        ItemAdvancedFeatureBinding itemAdvancedFeatureBinding = (ItemAdvancedFeatureBinding) row.component1();
        final AdvancedFeature advancedFeature = (AdvancedFeature) row.component2();
        itemAdvancedFeatureBinding.tvName.setText(advancedFeature.getName());
        ConstraintLayout root = itemAdvancedFeatureBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        ViewExt__ViewExtKt.singleClick$default(root, false, new Function1() { // from class: com.piaggio.bike.ui.vehicle.features.catalog.FeatureCatalogFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FeatureCatalogFragment.bindView$lambda$1$0(this.f$0, advancedFeature, (View) obj);
            }
        }, 1, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindView$lambda$1$0(FeatureCatalogFragment featureCatalogFragment, AdvancedFeature advancedFeature, View it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        FragmentActivity activity = featureCatalogFragment.getActivity();
        AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
        if (appCompatActivity != null) {
            ActivityExtensionKt.replaceFragmentWithAnimation$default(appCompatActivity, R.id.container, FeaturePurchaseDetailFragment.INSTANCE.newInstance(advancedFeature), null, true, 4, null);
        }
        return Unit.INSTANCE;
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        InAppPurchaser inAppPurchaser = this.inAppPurchaser;
        if (inAppPurchaser != null) {
            inAppPurchaser.release();
        }
        super.onDestroyView();
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void bindState() {
        super.bindState();
        StateFlow<FeatureCatalogContract.State> state = getViewModel().getState();
        Lifecycle.State state2 = Lifecycle.State.RESUMED;
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        FlowKt.launchIn(FlowKt.onEach(FlowExtKt.flowWithLifecycle(state, viewLifecycleOwner.getLifecycle(), state2), new FeatureCatalogFragment$bindState$$inlined$collectInFragment$default$1(null, this)), LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object handleUIState(FeatureCatalogContract.State state, Continuation<? super Unit> continuation) {
        if (!state.getAdvancedFeatures().isEmpty()) {
            TemplateAdapter<AdvancedFeature, ItemAdvancedFeatureBinding> templateAdapter = this.adapter;
            if (templateAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                templateAdapter = null;
            }
            templateAdapter.submitList(state.getAdvancedFeatures());
        } else if (!state.getProductIds().isEmpty()) {
            Object objFetchProducts = fetchProducts(state.getProductIds(), continuation);
            return objFetchProducts == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objFetchProducts : Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.catalog.FeatureCatalogFragment$setUpInAppBilling$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FeatureCatalogFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.catalog.FeatureCatalogFragment$setUpInAppBilling$1", f = "FeatureCatalogFragment.kt", i = {}, l = {BLE.Interfaces.BLEOperationCallback.EVENT_ID_TRIP_DATA_30}, m = "invokeSuspend", n = {}, nl = {104}, s = {}, v = 2)
    static final class C05361 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C05361(Continuation<? super C05361> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FeatureCatalogFragment.this.new C05361(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05361) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FeatureCatalogFragment featureCatalogFragment = FeatureCatalogFragment.this;
                FragmentActivity fragmentActivityRequireActivity = FeatureCatalogFragment.this.requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                featureCatalogFragment.inAppPurchaser = new InAppPurchaser(fragmentActivityRequireActivity, null, null, null, null, 30, null);
                InAppPurchaser inAppPurchaser = FeatureCatalogFragment.this.inAppPurchaser;
                Intrinsics.checkNotNull(inAppPurchaser);
                this.label = 1;
                obj = FlowKt.first(inAppPurchaser.initialize(), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Object value = ((Result) obj).getValue();
            FeatureCatalogFragment featureCatalogFragment2 = FeatureCatalogFragment.this;
            if (Result.m1380isSuccessimpl(value)) {
                ((Boolean) value).booleanValue();
                featureCatalogFragment2.sendVehicleInfo();
            }
            final FeatureCatalogFragment featureCatalogFragment3 = FeatureCatalogFragment.this;
            Throwable thM1376exceptionOrNullimpl = Result.m1376exceptionOrNullimpl(value);
            if (thM1376exceptionOrNullimpl != null) {
                if (thM1376exceptionOrNullimpl instanceof InAppPurchaser.BillingServiceDisconnectedException) {
                    Context contextRequireContext = featureCatalogFragment3.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    DialogsKt.showToast$default(contextRequireContext, "Can't connect to Billing service ", 0, 2, (Object) null);
                } else if (thM1376exceptionOrNullimpl instanceof InAppPurchaser.BillingSetupFailedException) {
                    featureCatalogFragment3.showIapErrorDialog(2, featureCatalogFragment3.getString(R.string.retry), new Function0() { // from class: com.piaggio.bike.ui.vehicle.features.catalog.FeatureCatalogFragment$setUpInAppBilling$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FeatureCatalogFragment.C05361.invokeSuspend$lambda$1$0(featureCatalogFragment3);
                        }
                    });
                }
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1$0(FeatureCatalogFragment featureCatalogFragment) {
            featureCatalogFragment.setUpInAppBilling();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setUpInAppBilling() {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C05361(null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void showIapErrorDialog$default(FeatureCatalogFragment featureCatalogFragment, int i, String str, Function0 function0, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        if ((i2 & 4) != 0) {
            function0 = null;
        }
        featureCatalogFragment.showIapErrorDialog(i, str, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showIapErrorDialog(int billingErrorCode, String positiveButton, Function0<Unit> positiveCallback) {
        DialogSettings dialogSettings = new DialogSettings();
        dialogSettings.setType(DialogSettings.Type.ERROR);
        String string = getString(R.string.dialog_title_error);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        dialogSettings.setTitle(string);
        InAppPurchaser.Companion companion = InAppPurchaser.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        dialogSettings.setMessage(companion.parseBillingErrorCodeToMessage(billingErrorCode, contextRequireContext));
        if (positiveButton != null) {
            dialogSettings.setPositiveButtonLabel(positiveButton);
        }
        dialogSettings.setBoldPositiveButton(true);
        dialogSettings.setPositiveButtonCallback(positiveCallback);
        dialogSettings.setNegativeButtonLabel(getString(R.string.cancel));
        dialogSettings.setNegativeButtonCallback(new Function0() { // from class: com.piaggio.bike.ui.vehicle.features.catalog.FeatureCatalogFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FeatureCatalogFragment.showIapErrorDialog$lambda$0$0(this.f$0);
            }
        });
        dialogSettings.setShowIcon(true);
        dialogSettings.setTitleColor(Integer.valueOf(ContextCompat.getColor(requireContext(), android.R.color.black)));
        dialogSettings.setMessageColor(Integer.valueOf(ContextCompat.getColor(requireContext(), android.R.color.black)));
        showCustomDialog(dialogSettings);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showIapErrorDialog$lambda$0$0(FeatureCatalogFragment featureCatalogFragment) {
        featureCatalogFragment.requireActivity().getOnBackPressedDispatcher().onBackPressed();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0084  */
    /* JADX WARN: Code duplicated, block: B:19:0x008f  */
    /* JADX WARN: Code duplicated, block: B:21:0x00d3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:24:0x00db  */
    /* JADX WARN: Code duplicated, block: B:26:0x00df  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x00d4 -> B:23:0x00d6). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x00db -> B:25:0x00dd). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object fetchProducts(java.util.List<java.lang.String> r17, kotlin.coroutines.Continuation<? super kotlin.Unit> r18) {
        /*
            Method dump skipped, instruction units count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.piaggio.bike.ui.vehicle.features.catalog.FeatureCatalogFragment.fetchProducts(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendVehicleInfo() {
        String realVin;
        Integer idModelV;
        Integer dbs;
        String modelId;
        Vehicle associatedVehicle = DataManager.INSTANCE.getAssociatedVehicle();
        String str = "";
        if (associatedVehicle == null || (realVin = associatedVehicle.getRealVin()) == null) {
            realVin = "";
        }
        if (associatedVehicle != null && (modelId = associatedVehicle.getModelId()) != null) {
            str = modelId;
        }
        int iIntValue = -1;
        Triple triple = new Triple(realVin, str, Integer.valueOf((associatedVehicle == null || (dbs = associatedVehicle.getDbs()) == null) ? -1 : dbs.intValue()));
        String str2 = (String) triple.component1();
        String str3 = (String) triple.component2();
        int iIntValue2 = ((Number) triple.component3()).intValue();
        List listListOf = null;
        Integer veicfg2 = associatedVehicle != null ? associatedVehicle.getVeicfg2() : null;
        Timber.INSTANCE.d("[DEBUG FU] FCFrag send vehicle info submodel " + veicfg2, new Object[0]);
        Timber.INSTANCE.d("[DEBUG FU] FCFrag send vehicle info vin " + (associatedVehicle != null ? associatedVehicle.getRealVin() : null), new Object[0]);
        if (associatedVehicle != null && (idModelV = associatedVehicle.getIdModelV()) != null) {
            iIntValue = idModelV.intValue();
        }
        Integer gpsPresent = associatedVehicle != null ? associatedVehicle.getGpsPresent() : null;
        if (gpsPresent != null && gpsPresent.intValue() == 1) {
            listListOf = CollectionsKt.listOf(CheckDashboardStatusRequest.GPS);
        }
        getViewModel().sendEvent(new FeatureCatalogContract.Event.CheckDashboardStatus(str2, str3, veicfg2, iIntValue2, listListOf, Integer.valueOf(iIntValue)));
    }
}
