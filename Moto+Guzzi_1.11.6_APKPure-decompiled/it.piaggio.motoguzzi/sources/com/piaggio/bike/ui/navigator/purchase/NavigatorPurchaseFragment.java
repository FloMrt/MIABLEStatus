package com.piaggio.bike.ui.navigator.purchase;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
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
import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.Purchase;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.piaggio.bike.BuildConfig;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseFragment;
import com.piaggio.bike.base.IndicatorState;
import com.piaggio.bike.data.model.NavigatorLicense;
import com.piaggio.bike.data.model.NavigatorLicenseKt;
import com.piaggio.bike.data.remote.entity.exception.NavigatorNotSupportedException;
import com.piaggio.bike.databinding.FragmentNavigatorPurchaseBinding;
import com.piaggio.bike.ui.commons.DialogSettings;
import com.piaggio.bike.ui.commons.DialogsKt;
import com.piaggio.bike.utils.InAppPurchaser;
import com.piaggio.bike.utils.extension.StringExtensionKt;
import com.piaggio.bike.utils.extension.ViewExtensionKt;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;
import timber.log.Timber;

/* JADX INFO: compiled from: NavigatorPurchaseFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 72\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00017B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u001a\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0014\u001a\u00020\u000eH\u0016J\b\u0010\u0015\u001a\u00020\u000eH\u0016J\b\u0010\u0016\u001a\u00020\u000eH\u0016J\u0010\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0019H\u0014J\b\u0010\u001a\u001a\u00020\u000eH\u0002J\u000e\u0010\u001b\u001a\u00020\u000eH\u0082@¢\u0006\u0002\u0010\u001cJ\u0012\u0010\u001d\u001a\u00020\u000e2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0002J\u001e\u0010 \u001a\u00020\u000e2\u0014\u0010!\u001a\u0010\u0012\u0004\u0012\u00020#\u0012\u0006\u0012\u0004\u0018\u00010$0\"H\u0002J\u0012\u0010%\u001a\u00020\u000e2\b\u0010&\u001a\u0004\u0018\u00010$H\u0002J\u0012\u0010'\u001a\u00020\u000e2\b\u0010&\u001a\u0004\u0018\u00010$H\u0002J\u001a\u0010(\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020*2\b\u0010&\u001a\u0004\u0018\u00010$H\u0002J\u0010\u0010+\u001a\u00020\u000e2\u0006\u0010,\u001a\u00020-H\u0002J\u0010\u0010.\u001a\u00020\u000e2\u0006\u0010,\u001a\u00020/H\u0002J.\u00100\u001a\u00020\u000e2\u0006\u00101\u001a\u0002022\n\b\u0002\u00103\u001a\u0004\u0018\u0001042\u0010\b\u0002\u00105\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u000106H\u0002R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseFragment;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentNavigatorPurchaseBinding;", "<init>", "()V", "viewModel", "Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel;", "getViewModel", "()Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "inAppPurchaser", "Lcom/piaggio/bike/utils/InAppPurchaser;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onFragmentCreated", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "onDestroy", "bindView", "bindState", "onErrorState", "error", "Lcom/piaggio/bike/base/IndicatorState$Error;", "setupIAP", "setupPurchases", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showPendingTransactionScreen", "incompletePurchase", "Lcom/android/billingclient/api/Purchase;", "updateScreenState", "pair", "Lkotlin/Pair;", "Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$ScreenState;", "Lcom/piaggio/bike/data/model/NavigatorLicense;", "showLayoutIdle", "navigatorLicense", "showLayoutPurchaseCompleted", "showProductDetail", "productDetails", "Lcom/android/billingclient/api/ProductDetails;", "showCreateLicenseConfirmDialog", "destination", "Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$UiDestination$CreateLicenseConfirmDialog;", "showRenewLicenseConfirmDialog", "Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$UiDestination$RenewLicenseConfirmDialog;", "showIapErrorDialog", "billingErrorCode", "", "positiveButton", "", "positiveCallback", "Lkotlin/Function0;", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class NavigatorPurchaseFragment extends Hilt_NavigatorPurchaseFragment<FragmentNavigatorPurchaseBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private InAppPurchaser inAppPurchaser;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment$setupPurchases$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NavigatorPurchaseFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment", f = "NavigatorPurchaseFragment.kt", i = {0, 1, 1}, l = {239, 240}, m = "setupPurchases", n = {"sku", "sku", "productDetails"}, nl = {240, 241}, s = {"L$0", "L$0", "L$1"}, v = 2)
    static final class C05101 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C05101(Continuation<? super C05101> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NavigatorPurchaseFragment.this.setupPurchases(this);
        }
    }

    @JvmStatic
    public static final NavigatorPurchaseFragment newInstance() {
        return INSTANCE.newInstance();
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: NavigatorPurchaseFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentNavigatorPurchaseBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentNavigatorPurchaseBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentNavigatorPurchaseBinding;", 0);
        }

        public final FragmentNavigatorPurchaseBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentNavigatorPurchaseBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentNavigatorPurchaseBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public NavigatorPurchaseFragment() {
        super(AnonymousClass1.INSTANCE);
        final NavigatorPurchaseFragment navigatorPurchaseFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return navigatorPurchaseFragment;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.createViewModelLazy(navigatorPurchaseFragment, Reflection.getOrCreateKotlinClass(NavigatorPurchaseViewModel.class), new Function0<ViewModelStore>() { // from class: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return FragmentViewModelLazyKt.m178viewModels$lambda1(lazy).getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment$special$$inlined$viewModels$default$4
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
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment$special$$inlined$viewModels$default$5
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
                return (hasDefaultViewModelProviderFactory == null || (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory()) == null) ? navigatorPurchaseFragment.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
            }
        });
    }

    /* JADX INFO: compiled from: NavigatorPurchaseFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseFragment;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final NavigatorPurchaseFragment newInstance() {
            return new NavigatorPurchaseFragment();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NavigatorPurchaseViewModel getViewModel() {
        return (NavigatorPurchaseViewModel) this.viewModel.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        String string = requireContext().getString(R.string.brand);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        getViewModel().action(new NavigatorPurchaseViewModel.UiAction.GetNavigatorLicense(string));
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void onFragmentCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onFragmentCreated(view, savedInstanceState);
        bindIndicatorEvent(getViewModel());
        setupIAP();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        InAppPurchaser inAppPurchaser = this.inAppPurchaser;
        if (inAppPurchaser != null) {
            inAppPurchaser.release();
        }
        super.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void bindView() {
        ((FragmentNavigatorPurchaseBinding) getViewBinding()).btnPayment.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NavigatorPurchaseFragment.bindView$lambda$0(this.f$0, view);
            }
        });
        ((FragmentNavigatorPurchaseBinding) getViewBinding()).btnCancel.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NavigatorPurchaseFragment.bindView$lambda$1(this.f$0, view);
            }
        });
        ((FragmentNavigatorPurchaseBinding) getViewBinding()).btnDone.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NavigatorPurchaseFragment.bindView$lambda$2(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindView$lambda$0(NavigatorPurchaseFragment navigatorPurchaseFragment, View view) {
        String string = navigatorPurchaseFragment.requireContext().getString(R.string.brand);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String packageName = navigatorPurchaseFragment.requireContext().getPackageName();
        NavigatorPurchaseViewModel viewModel = navigatorPurchaseFragment.getViewModel();
        Intrinsics.checkNotNull(packageName);
        viewModel.action(new NavigatorPurchaseViewModel.UiAction.ClickPayment(string, packageName));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindView$lambda$1(NavigatorPurchaseFragment navigatorPurchaseFragment, View view) {
        navigatorPurchaseFragment.requireActivity().getOnBackPressedDispatcher().onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindView$lambda$2(NavigatorPurchaseFragment navigatorPurchaseFragment, View view) {
        navigatorPurchaseFragment.requireActivity().getOnBackPressedDispatcher().onBackPressed();
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void bindState() {
        final StateFlow<NavigatorPurchaseViewModel.UiState> uiState = getViewModel().getUiState();
        NavigatorPurchaseFragment navigatorPurchaseFragment = this;
        FlowKt.launchIn(FlowKt.onEach(FlowKt.distinctUntilChanged(new Flow<Purchase>() { // from class: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment$bindState$$inlined$map$1

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment$bindState$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment$bindState$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment$bindState$$inlined$map$1$2", f = "NavigatorPurchaseFragment.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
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
                        Purchase incompletePurchase = ((NavigatorPurchaseViewModel.UiState) obj).getIncompletePurchase();
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(incompletePurchase, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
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

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Purchase> flowCollector, Continuation continuation) {
                Object objCollect = uiState.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }), new AnonymousClass2(null)), LifecycleOwnerKt.getLifecycleScope(navigatorPurchaseFragment));
        final StateFlow<NavigatorPurchaseViewModel.UiState> uiState2 = getViewModel().getUiState();
        FlowKt.launchIn(FlowKt.onEach(new Flow<Pair<? extends NavigatorPurchaseViewModel.ScreenState, ? extends NavigatorLicense>>() { // from class: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment$bindState$$inlined$map$2

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment$bindState$$inlined$map$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment$bindState$$inlined$map$2$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment$bindState$$inlined$map$2$2", f = "NavigatorPurchaseFragment.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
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
                        NavigatorPurchaseViewModel.UiState uiState = (NavigatorPurchaseViewModel.UiState) obj;
                        Pair pair = new Pair(uiState.getScreenState(), uiState.getNavigatorLicense());
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(pair, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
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

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Pair<? extends NavigatorPurchaseViewModel.ScreenState, ? extends NavigatorLicense>> flowCollector, Continuation continuation) {
                Object objCollect = uiState2.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, new AnonymousClass4(this)), LifecycleOwnerKt.getLifecycleScope(navigatorPurchaseFragment));
        final StateFlow<NavigatorPurchaseViewModel.UiState> uiState3 = getViewModel().getUiState();
        final Flow<Pair<? extends ProductDetails, ? extends NavigatorLicense>> flow = new Flow<Pair<? extends ProductDetails, ? extends NavigatorLicense>>() { // from class: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment$bindState$$inlined$map$3
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Pair<? extends ProductDetails, ? extends NavigatorLicense>> flowCollector, Continuation continuation) {
                Object objCollect = uiState3.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment$bindState$$inlined$map$3$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment$bindState$$inlined$map$3$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment$bindState$$inlined$map$3$2", f = "NavigatorPurchaseFragment.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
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
                        NavigatorPurchaseViewModel.UiState uiState = (NavigatorPurchaseViewModel.UiState) obj;
                        Pair pair = new Pair(uiState.getProductDetails(), uiState.getNavigatorLicense());
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(pair, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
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
        };
        FlowKt.launchIn(FlowKt.onEach(FlowKt.distinctUntilChanged(new Flow<Pair<? extends ProductDetails, ? extends NavigatorLicense>>() { // from class: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment$bindState$$inlined$filter$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Pair<? extends ProductDetails, ? extends NavigatorLicense>> flowCollector, Continuation continuation) {
                Object objCollect = flow.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment$bindState$$inlined$filter$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment$bindState$$inlined$filter$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment$bindState$$inlined$filter$1$2", f = "NavigatorPurchaseFragment.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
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
                        if (((Pair) obj).getFirst() != null) {
                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                            anonymousClass1.I$0 = 0;
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(obj, anonymousClass1) == coroutine_suspended) {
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
        }, new Function2() { // from class: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(NavigatorPurchaseFragment.bindState$lambda$4((Pair) obj, (Pair) obj2));
            }
        }), new AnonymousClass8(null)), LifecycleOwnerKt.getLifecycleScope(navigatorPurchaseFragment));
        final SharedFlow<NavigatorPurchaseViewModel.UiDestination> uiDestination = getViewModel().getUiDestination();
        FlowKt.launchIn(FlowKt.onEach(new Flow<Object>() { // from class: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment$bindState$$inlined$filterIsInstance$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Object> flowCollector, Continuation continuation) {
                Object objCollect = uiDestination.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment$bindState$$inlined$filterIsInstance$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment$bindState$$inlined$filterIsInstance$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment$bindState$$inlined$filterIsInstance$1$2", f = "NavigatorPurchaseFragment.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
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
                        if (obj instanceof NavigatorPurchaseViewModel.UiDestination.CreateLicenseConfirmDialog) {
                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                            anonymousClass1.I$0 = 0;
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(obj, anonymousClass1) == coroutine_suspended) {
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
        }, new AnonymousClass9(this)), LifecycleOwnerKt.getLifecycleScope(navigatorPurchaseFragment));
        final SharedFlow<NavigatorPurchaseViewModel.UiDestination> uiDestination2 = getViewModel().getUiDestination();
        FlowKt.launchIn(FlowKt.onEach(new Flow<Object>() { // from class: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment$bindState$$inlined$filterIsInstance$2
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Object> flowCollector, Continuation continuation) {
                Object objCollect = uiDestination2.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment$bindState$$inlined$filterIsInstance$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment$bindState$$inlined$filterIsInstance$2$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment$bindState$$inlined$filterIsInstance$2$2", f = "NavigatorPurchaseFragment.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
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
                        if (obj instanceof NavigatorPurchaseViewModel.UiDestination.RenewLicenseConfirmDialog) {
                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                            anonymousClass1.I$0 = 0;
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(obj, anonymousClass1) == coroutine_suspended) {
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
        }, new AnonymousClass10(this)), LifecycleOwnerKt.getLifecycleScope(navigatorPurchaseFragment));
        final SharedFlow<NavigatorPurchaseViewModel.UiDestination> uiDestination3 = getViewModel().getUiDestination();
        FlowKt.launchIn(new Flow<Object>() { // from class: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment$bindState$$inlined$filterIsInstance$3
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Object> flowCollector, Continuation continuation) {
                Object objCollect = uiDestination3.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment$bindState$$inlined$filterIsInstance$3$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment$bindState$$inlined$filterIsInstance$3$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment$bindState$$inlined$filterIsInstance$3$2", f = "NavigatorPurchaseFragment.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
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
                        if (obj instanceof NavigatorPurchaseViewModel.UiDestination.CreateLicenseSuccessfullyToast) {
                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                            anonymousClass1.I$0 = 0;
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(obj, anonymousClass1) == coroutine_suspended) {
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
        }, LifecycleOwnerKt.getLifecycleScope(navigatorPurchaseFragment));
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment$bindState$2, reason: invalid class name */
    /* JADX INFO: compiled from: NavigatorPurchaseFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", FirebaseAnalytics.Event.PURCHASE, "Lcom/android/billingclient/api/Purchase;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment$bindState$2", f = "NavigatorPurchaseFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<Purchase, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = NavigatorPurchaseFragment.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Purchase purchase, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(purchase, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Purchase purchase = (Purchase) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (purchase != null) {
                NavigatorPurchaseFragment.this.showPendingTransactionScreen(purchase);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment$bindState$4, reason: invalid class name */
    /* JADX INFO: compiled from: NavigatorPurchaseFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass4 extends AdaptedFunctionReference implements Function2<Pair<? extends NavigatorPurchaseViewModel.ScreenState, ? extends NavigatorLicense>, Continuation<? super Unit>, Object>, SuspendFunction {
        AnonymousClass4(Object obj) {
            super(2, obj, NavigatorPurchaseFragment.class, "updateScreenState", "updateScreenState(Lkotlin/Pair;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Pair<? extends NavigatorPurchaseViewModel.ScreenState, ? extends NavigatorLicense> pair, Continuation<? super Unit> continuation) {
            return invoke2((Pair<? extends NavigatorPurchaseViewModel.ScreenState, NavigatorLicense>) pair, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Pair<? extends NavigatorPurchaseViewModel.ScreenState, NavigatorLicense> pair, Continuation<? super Unit> continuation) {
            return NavigatorPurchaseFragment.bindState$updateScreenState((NavigatorPurchaseFragment) this.receiver, pair, continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object bindState$updateScreenState(NavigatorPurchaseFragment navigatorPurchaseFragment, Pair pair, Continuation continuation) {
        navigatorPurchaseFragment.updateScreenState(pair);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean bindState$lambda$4(Pair old, Pair pair) {
        Intrinsics.checkNotNullParameter(old, "old");
        Intrinsics.checkNotNullParameter(pair, "new");
        return Intrinsics.areEqual(old.getFirst(), pair.getFirst()) && Intrinsics.areEqual(old.getSecond(), pair.getSecond());
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment$bindState$8, reason: invalid class name */
    /* JADX INFO: compiled from: NavigatorPurchaseFragment.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0016\u0010\u0002\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003H\n"}, d2 = {"<anonymous>", "", "pair", "Lkotlin/Pair;", "Lcom/android/billingclient/api/ProductDetails;", "Lcom/piaggio/bike/data/model/NavigatorLicense;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment$bindState$8", f = "NavigatorPurchaseFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass8 extends SuspendLambda implements Function2<Pair<? extends ProductDetails, ? extends NavigatorLicense>, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass8(Continuation<? super AnonymousClass8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass8 anonymousClass8 = NavigatorPurchaseFragment.this.new AnonymousClass8(continuation);
            anonymousClass8.L$0 = obj;
            return anonymousClass8;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Pair<? extends ProductDetails, ? extends NavigatorLicense> pair, Continuation<? super Unit> continuation) {
            return invoke2((Pair<ProductDetails, NavigatorLicense>) pair, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Pair<ProductDetails, NavigatorLicense> pair, Continuation<? super Unit> continuation) {
            return ((AnonymousClass8) create(pair, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Pair pair = (Pair) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            NavigatorPurchaseFragment navigatorPurchaseFragment = NavigatorPurchaseFragment.this;
            Object first = pair.getFirst();
            Intrinsics.checkNotNull(first);
            navigatorPurchaseFragment.showProductDetail((ProductDetails) first, (NavigatorLicense) pair.getSecond());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment$bindState$9, reason: invalid class name */
    /* JADX INFO: compiled from: NavigatorPurchaseFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass9 extends AdaptedFunctionReference implements Function2<NavigatorPurchaseViewModel.UiDestination.CreateLicenseConfirmDialog, Continuation<? super Unit>, Object>, SuspendFunction {
        AnonymousClass9(Object obj) {
            super(2, obj, NavigatorPurchaseFragment.class, "showCreateLicenseConfirmDialog", "showCreateLicenseConfirmDialog(Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$UiDestination$CreateLicenseConfirmDialog;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(NavigatorPurchaseViewModel.UiDestination.CreateLicenseConfirmDialog createLicenseConfirmDialog, Continuation<? super Unit> continuation) {
            return NavigatorPurchaseFragment.bindState$showCreateLicenseConfirmDialog((NavigatorPurchaseFragment) this.receiver, createLicenseConfirmDialog, continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object bindState$showCreateLicenseConfirmDialog(NavigatorPurchaseFragment navigatorPurchaseFragment, NavigatorPurchaseViewModel.UiDestination.CreateLicenseConfirmDialog createLicenseConfirmDialog, Continuation continuation) {
        navigatorPurchaseFragment.showCreateLicenseConfirmDialog(createLicenseConfirmDialog);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment$bindState$10, reason: invalid class name */
    /* JADX INFO: compiled from: NavigatorPurchaseFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass10 extends AdaptedFunctionReference implements Function2<NavigatorPurchaseViewModel.UiDestination.RenewLicenseConfirmDialog, Continuation<? super Unit>, Object>, SuspendFunction {
        AnonymousClass10(Object obj) {
            super(2, obj, NavigatorPurchaseFragment.class, "showRenewLicenseConfirmDialog", "showRenewLicenseConfirmDialog(Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$UiDestination$RenewLicenseConfirmDialog;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(NavigatorPurchaseViewModel.UiDestination.RenewLicenseConfirmDialog renewLicenseConfirmDialog, Continuation<? super Unit> continuation) {
            return NavigatorPurchaseFragment.bindState$showRenewLicenseConfirmDialog((NavigatorPurchaseFragment) this.receiver, renewLicenseConfirmDialog, continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object bindState$showRenewLicenseConfirmDialog(NavigatorPurchaseFragment navigatorPurchaseFragment, NavigatorPurchaseViewModel.UiDestination.RenewLicenseConfirmDialog renewLicenseConfirmDialog, Continuation continuation) {
        navigatorPurchaseFragment.showRenewLicenseConfirmDialog(renewLicenseConfirmDialog);
        return Unit.INSTANCE;
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    protected void onErrorState(IndicatorState.Error error) {
        Intrinsics.checkNotNullParameter(error, "error");
        Throwable throwable = error.getThrowable();
        if (throwable instanceof NavigatorPurchaseViewModel.RenewNavigatorLicenseFailedException) {
            showIapErrorDialog$default(this, 6, getString(R.string.common_ok), null, 4, null);
            return;
        }
        if (throwable instanceof NavigatorPurchaseViewModel.EmptyProductException) {
            showIapErrorDialog(4, getString(R.string.retry), new Function0() { // from class: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return NavigatorPurchaseFragment.onErrorState$lambda$0(this.f$0);
                }
            });
            return;
        }
        if (throwable instanceof NavigatorNotSupportedException) {
            String string = getString(R.string.navigator_license_status_unsupported_vehicle_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = getString(R.string.navigator_license_status_unsupported_vehicle_message);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            showErrorDialog(string, string2, new Function0() { // from class: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return NavigatorPurchaseFragment.onErrorState$lambda$1(this.f$0);
                }
            });
            return;
        }
        super.onErrorState(error);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onErrorState$lambda$0(NavigatorPurchaseFragment navigatorPurchaseFragment) {
        navigatorPurchaseFragment.setupIAP();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onErrorState$lambda$1(NavigatorPurchaseFragment navigatorPurchaseFragment) {
        navigatorPurchaseFragment.requireActivity().getOnBackPressedDispatcher().onBackPressed();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment$setupIAP$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NavigatorPurchaseFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment$setupIAP$1", f = "NavigatorPurchaseFragment.kt", i = {1}, l = {207, 230}, m = "invokeSuspend", n = {"result"}, nl = {209, 231}, s = {"L$0"}, v = 2)
    static final class C05091 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        C05091(Continuation<? super C05091> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NavigatorPurchaseFragment.this.new C05091(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05091) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:20:0x007b  */
        /* JADX WARN: Code duplicated, block: B:22:0x0087  */
        /* JADX WARN: Code duplicated, block: B:24:0x008b  */
        /* JADX WARN: Code duplicated, block: B:25:0x00a6  */
        /* JADX WARN: Code duplicated, block: B:27:0x00aa  */
        /* JADX WARN: Code duplicated, block: B:30:0x00bb  */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0072, code lost:
        
            if (r12 == r0) goto L33;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x00cf, code lost:
        
            if (r11.this$0.setupPurchases(r11) == r0) goto L33;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Result result;
            Flow<Result<Boolean>> flowInitialize;
            Object value;
            final NavigatorPurchaseFragment navigatorPurchaseFragment;
            Throwable thM1376exceptionOrNullimpl;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                NavigatorPurchaseFragment navigatorPurchaseFragment2 = NavigatorPurchaseFragment.this;
                FragmentActivity fragmentActivityRequireActivity = NavigatorPurchaseFragment.this.requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                FragmentActivity fragmentActivity = fragmentActivityRequireActivity;
                final NavigatorPurchaseFragment navigatorPurchaseFragment3 = NavigatorPurchaseFragment.this;
                Function2 function2 = new Function2() { // from class: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment$setupIAP$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return NavigatorPurchaseFragment.C05091.invokeSuspend$lambda$0(navigatorPurchaseFragment3, (Purchase) obj2, ((Boolean) obj3).booleanValue());
                    }
                };
                final NavigatorPurchaseFragment navigatorPurchaseFragment4 = NavigatorPurchaseFragment.this;
                Function0 function0 = new Function0() { // from class: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment$setupIAP$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return NavigatorPurchaseFragment.C05091.invokeSuspend$lambda$1(navigatorPurchaseFragment4);
                    }
                };
                final NavigatorPurchaseFragment navigatorPurchaseFragment5 = NavigatorPurchaseFragment.this;
                Function1 function1 = new Function1() { // from class: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment$setupIAP$1$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return NavigatorPurchaseFragment.C05091.invokeSuspend$lambda$2(navigatorPurchaseFragment5, ((Integer) obj2).intValue());
                    }
                };
                final NavigatorPurchaseFragment navigatorPurchaseFragment6 = NavigatorPurchaseFragment.this;
                navigatorPurchaseFragment2.inAppPurchaser = new InAppPurchaser(fragmentActivity, function2, function0, function1, new Function0() { // from class: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment$setupIAP$1$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return NavigatorPurchaseFragment.C05091.invokeSuspend$lambda$3(navigatorPurchaseFragment6);
                    }
                });
                InAppPurchaser inAppPurchaser = NavigatorPurchaseFragment.this.inAppPurchaser;
                if (inAppPurchaser == null || (flowInitialize = inAppPurchaser.initialize()) == null) {
                    result = null;
                    if (result != null) {
                        value = result.getValue();
                        navigatorPurchaseFragment = NavigatorPurchaseFragment.this;
                        thM1376exceptionOrNullimpl = Result.m1376exceptionOrNullimpl(value);
                        if (thM1376exceptionOrNullimpl != null) {
                            if (thM1376exceptionOrNullimpl instanceof InAppPurchaser.BillingServiceDisconnectedException) {
                                Context contextRequireContext = navigatorPurchaseFragment.requireContext();
                                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                                DialogsKt.showToast$default(contextRequireContext, "Can't connect to Billing service ", 0, 2, (Object) null);
                                navigatorPurchaseFragment.requireActivity().getOnBackPressedDispatcher().onBackPressed();
                            } else if (thM1376exceptionOrNullimpl instanceof InAppPurchaser.BillingSetupFailedException) {
                                navigatorPurchaseFragment.showIapErrorDialog(2, navigatorPurchaseFragment.getString(R.string.retry), new Function0() { // from class: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment$setupIAP$1$$ExternalSyntheticLambda4
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return NavigatorPurchaseFragment.C05091.invokeSuspend$lambda$4$0(navigatorPurchaseFragment);
                                    }
                                });
                            }
                            return Unit.INSTANCE;
                        }
                        Result.m1372boximpl(value);
                    }
                    this.L$0 = SpillingKt.nullOutSpilledVariable(result);
                    this.label = 2;
                } else {
                    this.label = 1;
                    obj = FlowKt.first(flowInitialize, this);
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            result = (Result) obj;
            if (result != null) {
                value = result.getValue();
                navigatorPurchaseFragment = NavigatorPurchaseFragment.this;
                thM1376exceptionOrNullimpl = Result.m1376exceptionOrNullimpl(value);
                if (thM1376exceptionOrNullimpl != null) {
                    if (thM1376exceptionOrNullimpl instanceof InAppPurchaser.BillingServiceDisconnectedException) {
                        Context contextRequireContext2 = navigatorPurchaseFragment.requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                        DialogsKt.showToast$default(contextRequireContext2, "Can't connect to Billing service ", 0, 2, (Object) null);
                        navigatorPurchaseFragment.requireActivity().getOnBackPressedDispatcher().onBackPressed();
                    } else if (thM1376exceptionOrNullimpl instanceof InAppPurchaser.BillingSetupFailedException) {
                        navigatorPurchaseFragment.showIapErrorDialog(2, navigatorPurchaseFragment.getString(R.string.retry), new Function0() { // from class: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment$setupIAP$1$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return NavigatorPurchaseFragment.C05091.invokeSuspend$lambda$4$0(navigatorPurchaseFragment);
                            }
                        });
                    }
                    return Unit.INSTANCE;
                }
                Result.m1372boximpl(value);
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable(result);
            this.label = 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(NavigatorPurchaseFragment navigatorPurchaseFragment, Purchase purchase, boolean z) {
            String string = navigatorPurchaseFragment.requireContext().getString(R.string.brand);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String packageName = navigatorPurchaseFragment.requireContext().getPackageName();
            if (!z) {
                navigatorPurchaseFragment.getViewModel().action(new NavigatorPurchaseViewModel.UiAction.PurchaseFailed(purchase));
            } else {
                navigatorPurchaseFragment.getViewModel().action(new NavigatorPurchaseViewModel.UiAction.PurchaseCompleted(purchase, string, packageName));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(NavigatorPurchaseFragment navigatorPurchaseFragment) {
            Context contextRequireContext = navigatorPurchaseFragment.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            DialogsKt.showToast$default(contextRequireContext, R.string.cancel, 0, 2, (Object) null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$2(NavigatorPurchaseFragment navigatorPurchaseFragment, int i) {
            NavigatorPurchaseFragment.showIapErrorDialog$default(navigatorPurchaseFragment, i, navigatorPurchaseFragment.getString(R.string.common_ok), null, 4, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$3(NavigatorPurchaseFragment navigatorPurchaseFragment) throws InterruptedException {
            BuildersKt.runBlocking(Dispatchers.getIO(), new NavigatorPurchaseFragment$setupIAP$1$4$1(navigatorPurchaseFragment, null));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$4$0(NavigatorPurchaseFragment navigatorPurchaseFragment) {
            navigatorPurchaseFragment.setupIAP();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setupIAP() {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C05091(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x006a  */
    /* JADX WARN: Code duplicated, block: B:29:0x007b  */
    /* JADX WARN: Code duplicated, block: B:31:0x0080  */
    /* JADX WARN: Code duplicated, block: B:34:0x009a  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:? A[LOOP:0: B:35:0x00a0->B:45:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object setupPurchases(Continuation<? super Unit> continuation) {
        C05101 c05101;
        String str;
        ProductDetails productDetails;
        InAppPurchaser inAppPurchaser;
        ProductDetails productDetails2;
        List list;
        Object objQueryIncompletePurchase;
        if (continuation instanceof C05101) {
            c05101 = (C05101) continuation;
            if ((c05101.label & Integer.MIN_VALUE) != 0) {
                c05101.label -= Integer.MIN_VALUE;
            } else {
                c05101 = new C05101(continuation);
            }
        } else {
            c05101 = new C05101(continuation);
        }
        Object objQueryProduct = c05101.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c05101.label;
        Purchase purchase = null;
        Object obj = null;
        if (i == 0) {
            ResultKt.throwOnFailure(objQueryProduct);
            InAppPurchaser inAppPurchaser2 = this.inAppPurchaser;
            if (inAppPurchaser2 == null) {
                str = BuildConfig.SKU;
                productDetails = null;
                inAppPurchaser = this.inAppPurchaser;
                if (inAppPurchaser != null) {
                    c05101.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    c05101.L$1 = productDetails;
                    c05101.label = 2;
                    objQueryIncompletePurchase = inAppPurchaser.queryIncompletePurchase(c05101);
                    if (objQueryIncompletePurchase != coroutine_suspended) {
                        productDetails2 = productDetails;
                        objQueryProduct = objQueryIncompletePurchase;
                        list = (List) objQueryProduct;
                    }
                } else {
                    productDetails2 = productDetails;
                    list = null;
                }
                Timber.INSTANCE.d("[BL] incomplete purchases: " + list, new Object[0]);
                if (list != null) {
                    for (Object obj2 : list) {
                        if (((Purchase) obj2).getProducts().contains(BuildConfig.SKU)) {
                            obj = obj2;
                            break;
                        }
                    }
                    purchase = (Purchase) obj;
                }
                getViewModel().action(new NavigatorPurchaseViewModel.UiAction.SetProductDetail(productDetails2, purchase));
                return Unit.INSTANCE;
            }
            c05101.L$0 = SpillingKt.nullOutSpilledVariable(BuildConfig.SKU);
            c05101.label = 1;
            objQueryProduct = inAppPurchaser2.queryProduct(BuildConfig.SKU, "inapp", c05101);
            if (objQueryProduct != coroutine_suspended) {
                str = BuildConfig.SKU;
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            str = (String) c05101.L$0;
            ResultKt.throwOnFailure(objQueryProduct);
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            productDetails2 = (ProductDetails) c05101.L$1;
            ResultKt.throwOnFailure(objQueryProduct);
        }
        list = (List) objQueryProduct;
        Timber.INSTANCE.d("[BL] incomplete purchases: " + list, new Object[0]);
        if (list != null) {
            while (r8.hasNext()) {
                if (((Purchase) obj2).getProducts().contains(BuildConfig.SKU)) {
                    obj = obj2;
                    break;
                }
            }
            purchase = (Purchase) obj;
        }
        getViewModel().action(new NavigatorPurchaseViewModel.UiAction.SetProductDetail(productDetails2, purchase));
        return Unit.INSTANCE;
        productDetails = (ProductDetails) objQueryProduct;
        inAppPurchaser = this.inAppPurchaser;
        if (inAppPurchaser != null) {
            c05101.L$0 = SpillingKt.nullOutSpilledVariable(str);
            c05101.L$1 = productDetails;
            c05101.label = 2;
            objQueryIncompletePurchase = inAppPurchaser.queryIncompletePurchase(c05101);
            if (objQueryIncompletePurchase != coroutine_suspended) {
                productDetails2 = productDetails;
                objQueryProduct = objQueryIncompletePurchase;
                list = (List) objQueryProduct;
            }
            return coroutine_suspended;
        }
        productDetails2 = productDetails;
        list = null;
        Timber.INSTANCE.d("[BL] incomplete purchases: " + list, new Object[0]);
        if (list != null) {
            while (r8.hasNext()) {
                if (((Purchase) obj2).getProducts().contains(BuildConfig.SKU)) {
                    obj = obj2;
                    break;
                }
            }
            purchase = (Purchase) obj;
        }
        getViewModel().action(new NavigatorPurchaseViewModel.UiAction.SetProductDetail(productDetails2, purchase));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void showPendingTransactionScreen(Purchase incompletePurchase) {
        ((FragmentNavigatorPurchaseBinding) getViewBinding()).btnPayment.setEnabled(incompletePurchase == null);
        ((FragmentNavigatorPurchaseBinding) getViewBinding()).btnPayment.setText(getString(R.string.feature_purchase_restore_title_button));
        TextView tvProcessingTransaction = ((FragmentNavigatorPurchaseBinding) getViewBinding()).tvProcessingTransaction;
        Intrinsics.checkNotNullExpressionValue(tvProcessingTransaction, "tvProcessingTransaction");
        tvProcessingTransaction.setVisibility(incompletePurchase == null ? 8 : 0);
        if (incompletePurchase != null) {
            String string = requireContext().getString(R.string.brand);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String packageName = requireContext().getPackageName();
            NavigatorPurchaseViewModel viewModel = getViewModel();
            Intrinsics.checkNotNull(packageName);
            viewModel.action(new NavigatorPurchaseViewModel.UiAction.ClickPayment(string, packageName));
        }
    }

    private final void updateScreenState(Pair<? extends NavigatorPurchaseViewModel.ScreenState, NavigatorLicense> pair) {
        NavigatorPurchaseViewModel.ScreenState first = pair.getFirst();
        NavigatorLicense second = pair.getSecond();
        if (first instanceof NavigatorPurchaseViewModel.ScreenState.Idle) {
            showLayoutIdle(second);
            return;
        }
        if (first instanceof NavigatorPurchaseViewModel.ScreenState.SuccessfulPayment) {
            InAppPurchaser inAppPurchaser = this.inAppPurchaser;
            if (inAppPurchaser != null) {
                inAppPurchaser.consumeProduct(((NavigatorPurchaseViewModel.ScreenState.SuccessfulPayment) first).getPurchase());
            }
            showLayoutPurchaseCompleted(second);
            return;
        }
        if (!(first instanceof NavigatorPurchaseViewModel.ScreenState.PendingRenewLicense)) {
            throw new NoWhenBranchMatchedException();
        }
        showLayoutPurchaseCompleted(second);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showLayoutIdle(NavigatorLicense navigatorLicense) {
        String str;
        if (navigatorLicense == null || navigatorLicense.isNotFound()) {
            TextView textViewCurrentCycle = ((FragmentNavigatorPurchaseBinding) getViewBinding()).textViewCurrentCycle;
            Intrinsics.checkNotNullExpressionValue(textViewCurrentCycle, "textViewCurrentCycle");
            ViewExtensionKt.hide(textViewCurrentCycle);
            ((FragmentNavigatorPurchaseBinding) getViewBinding()).tvTitleSubscription.setText(R.string.navigator_license_purchase_title_free_trial);
            ((FragmentNavigatorPurchaseBinding) getViewBinding()).tvPurchaseDetailTitle.setText(R.string.navigator_license_purchase_title_2_free_trial);
            ((FragmentNavigatorPurchaseBinding) getViewBinding()).tvPlanDuration.setText(R.string.navigator_license_purchase_plan_duration_free_trial);
            ((FragmentNavigatorPurchaseBinding) getViewBinding()).tvPlanDetail.setText(R.string.navigator_license_purchase_plan_detail_free_trial);
            ((FragmentNavigatorPurchaseBinding) getViewBinding()).tvExpirationTimeTitle.setText(R.string.navigator_license_purchase_new_cycle_free_trial);
            ((FragmentNavigatorPurchaseBinding) getViewBinding()).tvExpirationTime.setText(NavigatorLicense.INSTANCE.getExtendExpireDate(navigatorLicense != null ? navigatorLicense.getExp() : null, false));
            ((FragmentNavigatorPurchaseBinding) getViewBinding()).btnPayment.setText(R.string.navigator_license_purchase_button_free_trial);
            TextView tvProcessingTransaction = ((FragmentNavigatorPurchaseBinding) getViewBinding()).tvProcessingTransaction;
            Intrinsics.checkNotNullExpressionValue(tvProcessingTransaction, "tvProcessingTransaction");
            tvProcessingTransaction.setVisibility(8);
            ((FragmentNavigatorPurchaseBinding) getViewBinding()).btnPayment.setEnabled(true);
            return;
        }
        if (navigatorLicense.isExpired()) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = getString(R.string.navigator_license_purchase_current_cycle);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            str = String.format(string, Arrays.copyOf(new Object[]{getString(R.string.navigator_label_expired)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        } else {
            String dateText$default = NavigatorLicense.Companion.getDateText$default(NavigatorLicense.INSTANCE, navigatorLicense.getTs(), 3, 0, 4, null);
            String dateText$default2 = NavigatorLicense.Companion.getDateText$default(NavigatorLicense.INSTANCE, navigatorLicense.getExp(), 3, 0, 4, null);
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String string2 = getString(R.string.navigator_license_purchase_current_cycle);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            str = String.format(string2, Arrays.copyOf(new Object[]{dateText$default + " - " + dateText$default2}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        }
        ((FragmentNavigatorPurchaseBinding) getViewBinding()).textViewCurrentCycle.setText(str);
        TextView textViewCurrentCycle2 = ((FragmentNavigatorPurchaseBinding) getViewBinding()).textViewCurrentCycle;
        Intrinsics.checkNotNullExpressionValue(textViewCurrentCycle2, "textViewCurrentCycle");
        ViewExtensionKt.show(textViewCurrentCycle2);
        ((FragmentNavigatorPurchaseBinding) getViewBinding()).tvTitleSubscription.setText(R.string.navigator_license_purchase_title_extension);
        ((FragmentNavigatorPurchaseBinding) getViewBinding()).tvPurchaseDetailTitle.setText(R.string.navigator_license_purchase_title_2_extension);
        ((FragmentNavigatorPurchaseBinding) getViewBinding()).tvPlanDuration.setText(R.string.navigator_license_purchase_plan_duration_extension);
        ((FragmentNavigatorPurchaseBinding) getViewBinding()).tvPlanDetail.setText(R.string.navigator_license_purchase_plan_detail_extension);
        ((FragmentNavigatorPurchaseBinding) getViewBinding()).tvExpirationTimeTitle.setText(R.string.navigator_license_purchase_new_cycle_extension);
        ((FragmentNavigatorPurchaseBinding) getViewBinding()).tvExpirationTime.setText(NavigatorLicense.INSTANCE.getExtendExpireDate(navigatorLicense.getExp(), navigatorLicense.isExpired()));
        ((FragmentNavigatorPurchaseBinding) getViewBinding()).btnPayment.setText(R.string.navigator_license_purchase_button_payment);
        ((FragmentNavigatorPurchaseBinding) getViewBinding()).btnPayment.setEnabled(true);
        TextView tvProcessingTransaction2 = ((FragmentNavigatorPurchaseBinding) getViewBinding()).tvProcessingTransaction;
        Intrinsics.checkNotNullExpressionValue(tvProcessingTransaction2, "tvProcessingTransaction");
        tvProcessingTransaction2.setVisibility(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showLayoutPurchaseCompleted(NavigatorLicense navigatorLicense) {
        BaseFragment.dismissWaitDialog$default(this, 0L, 1, null);
        if (navigatorLicense == null) {
            return;
        }
        LinearLayout lnHeaderPurchase = ((FragmentNavigatorPurchaseBinding) getViewBinding()).lnHeaderPurchase;
        Intrinsics.checkNotNullExpressionValue(lnHeaderPurchase, "lnHeaderPurchase");
        lnHeaderPurchase.setVisibility(8);
        LinearLayout lnBottomPurchase = ((FragmentNavigatorPurchaseBinding) getViewBinding()).lnBottomPurchase;
        Intrinsics.checkNotNullExpressionValue(lnBottomPurchase, "lnBottomPurchase");
        lnBottomPurchase.setVisibility(8);
        LinearLayout lnHeaderPurchaseCompleted = ((FragmentNavigatorPurchaseBinding) getViewBinding()).lnHeaderPurchaseCompleted;
        Intrinsics.checkNotNullExpressionValue(lnHeaderPurchaseCompleted, "lnHeaderPurchaseCompleted");
        lnHeaderPurchaseCompleted.setVisibility(0);
        FrameLayout frameLayout = ((FragmentNavigatorPurchaseBinding) getViewBinding()).imgCheck;
        Intrinsics.checkNotNull(frameLayout);
        frameLayout.setVisibility(0);
        frameLayout.setAnimation(AnimationUtils.loadAnimation(frameLayout.getContext(), R.anim.navigator_purchase_zoom_out_with_fade));
        ((FragmentNavigatorPurchaseBinding) getViewBinding()).tvTitle.setAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.navigator_purchase_slide_in_from_left_with_fade));
        ((FragmentNavigatorPurchaseBinding) getViewBinding()).tvMessage.setAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.navigator_purchase_slide_in_from_left_with_fade));
        CardView cardView = ((FragmentNavigatorPurchaseBinding) getViewBinding()).cvContent;
        Intrinsics.checkNotNull(cardView);
        cardView.setVisibility(0);
        cardView.setAnimation(AnimationUtils.loadAnimation(cardView.getContext(), R.anim.navigator_purchase_slide_in_from_bottom_with_fade));
        TextView tvPrice = ((FragmentNavigatorPurchaseBinding) getViewBinding()).tvPrice;
        Intrinsics.checkNotNullExpressionValue(tvPrice, "tvPrice");
        tvPrice.setVisibility(8);
        TextView textView = ((FragmentNavigatorPurchaseBinding) getViewBinding()).btnDone;
        Intrinsics.checkNotNull(textView);
        textView.setVisibility(0);
        textView.setAnimation(AnimationUtils.loadAnimation(textView.getContext(), R.anim.navigator_purchase_slide_in_from_bottom_with_fade));
        ((FragmentNavigatorPurchaseBinding) getViewBinding()).tvExpirationTime.setText(NavigatorLicense.Companion.getDateText$default(NavigatorLicense.INSTANCE, navigatorLicense.getExp(), 3, 0, 4, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void showProductDetail(ProductDetails productDetails, NavigatorLicense navigatorLicense) {
        ((FragmentNavigatorPurchaseBinding) getViewBinding()).tvSubsName.setText(productDetails.getName());
        if (NavigatorLicenseKt.isAvailable(navigatorLicense)) {
            TextView textView = ((FragmentNavigatorPurchaseBinding) getViewBinding()).tvPrice;
            ProductDetails.OneTimePurchaseOfferDetails oneTimePurchaseOfferDetails = productDetails.getOneTimePurchaseOfferDetails();
            textView.setText(oneTimePurchaseOfferDetails != null ? oneTimePurchaseOfferDetails.getFormattedPrice() : null);
        } else {
            TextView textView2 = ((FragmentNavigatorPurchaseBinding) getViewBinding()).tvPrice;
            ProductDetails.OneTimePurchaseOfferDetails oneTimePurchaseOfferDetails2 = productDetails.getOneTimePurchaseOfferDetails();
            textView2.setText(StringExtensionKt.toCurrency(0.0d, oneTimePurchaseOfferDetails2 != null ? oneTimePurchaseOfferDetails2.getPriceCurrencyCode() : null));
        }
    }

    private final void showCreateLicenseConfirmDialog(NavigatorPurchaseViewModel.UiDestination.CreateLicenseConfirmDialog destination) {
        final String string = requireContext().getString(R.string.brand);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        DialogSettings dialogSettings = new DialogSettings();
        dialogSettings.setType(DialogSettings.Type.INFO);
        String string2 = getString(R.string.navigator_create_license_confirm_dialog_title);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        dialogSettings.setTitle(string2);
        String string3 = getString(R.string.navigator_create_license_confirm_dialog_message, string);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        dialogSettings.setMessage(string3);
        dialogSettings.setShowIcon(false);
        dialogSettings.setTitleColor(Integer.valueOf(requireContext().getColor(android.R.color.black)));
        dialogSettings.setMessageColor(Integer.valueOf(requireContext().getColor(android.R.color.black)));
        dialogSettings.setBoldPositiveButton(true);
        dialogSettings.setNegativeButtonLabel(getString(R.string.cancel));
        String string4 = getString(R.string.navigator_create_license_confirm_dialog_positive_button);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        dialogSettings.setPositiveButtonLabel(string4);
        dialogSettings.setPositiveButtonCallback(new Function0() { // from class: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NavigatorPurchaseFragment.showCreateLicenseConfirmDialog$lambda$0$0(string, this);
            }
        });
        showCustomDialog(dialogSettings);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showCreateLicenseConfirmDialog$lambda$0$0(String str, NavigatorPurchaseFragment navigatorPurchaseFragment) {
        navigatorPurchaseFragment.getViewModel().action(new NavigatorPurchaseViewModel.UiAction.CreateLicense(str));
        return Unit.INSTANCE;
    }

    private final void showRenewLicenseConfirmDialog(final NavigatorPurchaseViewModel.UiDestination.RenewLicenseConfirmDialog destination) {
        DialogSettings dialogSettings = new DialogSettings();
        dialogSettings.setType(DialogSettings.Type.INFO);
        String string = getString(R.string.navigator_renew_license_confirm_dialog_title_extension);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        dialogSettings.setTitle(string);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string2 = getString(R.string.navigator_renew_license_confirm_dialog_message_extension);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        ProductDetails.OneTimePurchaseOfferDetails oneTimePurchaseOfferDetails = destination.getProductDetails().getOneTimePurchaseOfferDetails();
        String str = String.format(string2, Arrays.copyOf(new Object[]{oneTimePurchaseOfferDetails != null ? oneTimePurchaseOfferDetails.getFormattedPrice() : null}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        dialogSettings.setMessage(str);
        dialogSettings.setShowIcon(false);
        dialogSettings.setTitleColor(Integer.valueOf(requireContext().getColor(android.R.color.black)));
        dialogSettings.setMessageColor(Integer.valueOf(requireContext().getColor(android.R.color.black)));
        dialogSettings.setBoldPositiveButton(true);
        dialogSettings.setNegativeButtonLabel(getString(R.string.cancel));
        String string3 = getString(R.string.navigator_renew_license_confirm_dialog_positive_button);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        dialogSettings.setPositiveButtonLabel(string3);
        dialogSettings.setPositiveButtonCallback(new Function0() { // from class: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NavigatorPurchaseFragment.showRenewLicenseConfirmDialog$lambda$0$0(this.f$0, destination);
            }
        });
        showCustomDialog(dialogSettings);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showRenewLicenseConfirmDialog$lambda$0$0(NavigatorPurchaseFragment navigatorPurchaseFragment, NavigatorPurchaseViewModel.UiDestination.RenewLicenseConfirmDialog renewLicenseConfirmDialog) {
        InAppPurchaser inAppPurchaser = navigatorPurchaseFragment.inAppPurchaser;
        if (inAppPurchaser != null) {
            inAppPurchaser.showBillingDialog(renewLicenseConfirmDialog.getProductDetails());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void showIapErrorDialog$default(NavigatorPurchaseFragment navigatorPurchaseFragment, int i, String str, Function0 function0, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        if ((i2 & 4) != 0) {
            function0 = null;
        }
        navigatorPurchaseFragment.showIapErrorDialog(i, str, function0);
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
        dialogSettings.setNegativeButtonCallback(new Function0() { // from class: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NavigatorPurchaseFragment.showIapErrorDialog$lambda$0$0(this.f$0);
            }
        });
        dialogSettings.setShowIcon(true);
        dialogSettings.setTitleColor(Integer.valueOf(ContextCompat.getColor(requireContext(), android.R.color.black)));
        dialogSettings.setMessageColor(Integer.valueOf(ContextCompat.getColor(requireContext(), android.R.color.black)));
        showCustomDialog(dialogSettings);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showIapErrorDialog$lambda$0$0(NavigatorPurchaseFragment navigatorPurchaseFragment) {
        navigatorPurchaseFragment.requireActivity().getOnBackPressedDispatcher().onBackPressed();
        return Unit.INSTANCE;
    }
}
