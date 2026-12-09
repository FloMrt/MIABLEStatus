package com.piaggio.bike.ui.vehicle.features.purchase.process;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.os.BundleKt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentKt;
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
import com.android.billingclient.api.Purchase;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.internal.ServerProtocol;
import com.google.android.material.button.MaterialButton;
import com.piaggio.bike.R;
import com.piaggio.bike.core.extension.ViewExt__ViewExtKt;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.model.AdvancedFeature;
import com.piaggio.bike.data.vehicle.IDashboardConnector;
import com.piaggio.bike.databinding.FragmentFeaturePurchaseProcessBinding;
import com.piaggio.bike.ui.commons.DialogSettings;
import com.piaggio.bike.ui.commons.DialogsKt;
import com.piaggio.bike.ui.vehicle.features.VehicleFeaturesActivity;
import com.piaggio.bike.utils.InAppPurchaser;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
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

/* JADX INFO: compiled from: FeaturePurchaseProcessFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 #2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001#B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0010H\u0016J\b\u0010\u0012\u001a\u00020\u0010H\u0016J\b\u0010\u0013\u001a\u00020\u0010H\u0002J.\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u001aH\u0002J\u0016\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001dH\u0082@¢\u0006\u0002\u0010\u001eJ\u0016\u0010\u001f\u001a\u00020\u00102\u0006\u0010 \u001a\u00020!H\u0082@¢\u0006\u0002\u0010\"R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/purchase/process/FeaturePurchaseProcessFragment;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentFeaturePurchaseProcessBinding;", "<init>", "()V", "viewModel", "Lcom/piaggio/bike/ui/vehicle/features/purchase/process/FeaturePurchaseProcessViewModel;", "getViewModel", "()Lcom/piaggio/bike/ui/vehicle/features/purchase/process/FeaturePurchaseProcessViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "inAppPurchaser", "Lcom/piaggio/bike/utils/InAppPurchaser;", "rotateAnim", "Landroid/view/animation/Animation;", "bindView", "", "bindState", "onDestroyView", "setUpInAppBilling", "showIapErrorDialog", "billingErrorCode", "", "positiveButton", "", "positiveCallback", "Lkotlin/Function0;", "renderUI", ServerProtocol.DIALOG_PARAM_STATE, "Lcom/piaggio/bike/ui/vehicle/features/purchase/process/FeaturePurchaseProcessContract$State;", "(Lcom/piaggio/bike/ui/vehicle/features/purchase/process/FeaturePurchaseProcessContract$State;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "consumeProduct", "feature", "Lcom/piaggio/bike/data/model/AdvancedFeature;", "(Lcom/piaggio/bike/data/model/AdvancedFeature;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class FeaturePurchaseProcessFragment extends Hilt_FeaturePurchaseProcessFragment<FragmentFeaturePurchaseProcessBinding> {
    private static final String ARG_FEATURE = "arg_feature";
    private static final String ARG_PACKAGE_NAME = "arg_package_name";
    private static final String ARG_PURCHASE_TOKEN = "arg_purchase_token";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String PROCESS_RESULT = "process_result";
    public static final String PROCESS_RESULT_PURCHASE_ON = "process_result_purchase_on";
    public static final String PROCESS_RESULT_STATUS = "process_result_status";
    private InAppPurchaser inAppPurchaser;
    private Animation rotateAnim;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    /* JADX INFO: compiled from: FeaturePurchaseProcessFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FeaturePurchaseProcessContract.State.ProcessState.values().length];
            try {
                iArr[FeaturePurchaseProcessContract.State.ProcessState.idle.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FeaturePurchaseProcessContract.State.ProcessState.purchasing.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FeaturePurchaseProcessContract.State.ProcessState.purchaseSuccess.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FeaturePurchaseProcessContract.State.ProcessState.purchaseFail.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[FeaturePurchaseProcessContract.State.ProcessState.unlocking.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[FeaturePurchaseProcessContract.State.ProcessState.unlockSuccess.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[FeaturePurchaseProcessContract.State.ProcessState.unlockFail.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.purchase.process.FeaturePurchaseProcessFragment$consumeProduct$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FeaturePurchaseProcessFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.purchase.process.FeaturePurchaseProcessFragment", f = "FeaturePurchaseProcessFragment.kt", i = {0, 0, 0}, l = {301}, m = "consumeProduct", n = {"feature", "purchaser", "$i$a$-let-FeaturePurchaseProcessFragment$consumeProduct$2"}, nl = {302}, s = {"L$0", "L$1", "I$0"}, v = 2)
    static final class C05681 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C05681(Continuation<? super C05681> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FeaturePurchaseProcessFragment.this.consumeProduct(null, this);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.purchase.process.FeaturePurchaseProcessFragment$renderUI$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FeaturePurchaseProcessFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.purchase.process.FeaturePurchaseProcessFragment", f = "FeaturePurchaseProcessFragment.kt", i = {0, 1}, l = {210, 233}, m = "renderUI", n = {ServerProtocol.DIALOG_PARAM_STATE, ServerProtocol.DIALOG_PARAM_STATE}, nl = {297, 234}, s = {"L$0", "L$0"}, v = 2)
    static final class C05691 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C05691(Continuation<? super C05691> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FeaturePurchaseProcessFragment.this.renderUI(null, this);
        }
    }

    @JvmStatic
    public static final FeaturePurchaseProcessFragment newInstance(AdvancedFeature advancedFeature, String str, String str2) {
        return INSTANCE.newInstance(advancedFeature, str, str2);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.purchase.process.FeaturePurchaseProcessFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: FeaturePurchaseProcessFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentFeaturePurchaseProcessBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentFeaturePurchaseProcessBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentFeaturePurchaseProcessBinding;", 0);
        }

        public final FragmentFeaturePurchaseProcessBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentFeaturePurchaseProcessBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentFeaturePurchaseProcessBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public FeaturePurchaseProcessFragment() {
        super(AnonymousClass1.INSTANCE);
        final FeaturePurchaseProcessFragment featurePurchaseProcessFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.piaggio.bike.ui.vehicle.features.purchase.process.FeaturePurchaseProcessFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return featurePurchaseProcessFragment;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.piaggio.bike.ui.vehicle.features.purchase.process.FeaturePurchaseProcessFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.createViewModelLazy(featurePurchaseProcessFragment, Reflection.getOrCreateKotlinClass(FeaturePurchaseProcessViewModel.class), new Function0<ViewModelStore>() { // from class: com.piaggio.bike.ui.vehicle.features.purchase.process.FeaturePurchaseProcessFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return FragmentViewModelLazyKt.m178viewModels$lambda1(lazy).getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.piaggio.bike.ui.vehicle.features.purchase.process.FeaturePurchaseProcessFragment$special$$inlined$viewModels$default$4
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
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.piaggio.bike.ui.vehicle.features.purchase.process.FeaturePurchaseProcessFragment$special$$inlined$viewModels$default$5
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
                return (hasDefaultViewModelProviderFactory == null || (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory()) == null) ? featurePurchaseProcessFragment.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FeaturePurchaseProcessViewModel getViewModel() {
        return (FeaturePurchaseProcessViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: compiled from: FeaturePurchaseProcessFragment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/purchase/process/FeaturePurchaseProcessFragment$Companion;", "", "<init>", "()V", "PROCESS_RESULT", "", "PROCESS_RESULT_STATUS", "PROCESS_RESULT_PURCHASE_ON", "ARG_FEATURE", "ARG_PURCHASE_TOKEN", "ARG_PACKAGE_NAME", "newInstance", "Lcom/piaggio/bike/ui/vehicle/features/purchase/process/FeaturePurchaseProcessFragment;", "feature", "Lcom/piaggio/bike/data/model/AdvancedFeature;", SDKConstants.PARAM_PURCHASE_TOKEN, "packageName", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final FeaturePurchaseProcessFragment newInstance(AdvancedFeature feature, String purchaseToken, String packageName) {
            Intrinsics.checkNotNullParameter(feature, "feature");
            Intrinsics.checkNotNullParameter(purchaseToken, "purchaseToken");
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            FeaturePurchaseProcessFragment featurePurchaseProcessFragment = new FeaturePurchaseProcessFragment();
            featurePurchaseProcessFragment.setArguments(BundleKt.bundleOf(TuplesKt.to(FeaturePurchaseProcessFragment.ARG_FEATURE, feature), TuplesKt.to(FeaturePurchaseProcessFragment.ARG_PURCHASE_TOKEN, purchaseToken), TuplesKt.to(FeaturePurchaseProcessFragment.ARG_PACKAGE_NAME, packageName)));
            return featurePurchaseProcessFragment;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void bindView() {
        super.bindView();
        FragmentActivity activity = getActivity();
        VehicleFeaturesActivity vehicleFeaturesActivity = activity instanceof VehicleFeaturesActivity ? (VehicleFeaturesActivity) activity : null;
        if (vehicleFeaturesActivity != null) {
            vehicleFeaturesActivity.showToolbar(false);
        }
        setUpInAppBilling();
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(requireContext(), R.anim.rotate);
        animationLoadAnimation.setInterpolator(new LinearInterpolator());
        animationLoadAnimation.setRepeatCount(-1);
        animationLoadAnimation.setDuration(1400L);
        Intrinsics.checkNotNullExpressionValue(animationLoadAnimation, "apply(...)");
        this.rotateAnim = animationLoadAnimation;
        FeaturePurchaseProcessViewModel viewModel = getViewModel();
        Bundle arguments = getArguments();
        AdvancedFeature advancedFeature = arguments != null ? (AdvancedFeature) arguments.getParcelable(ARG_FEATURE) : null;
        Intrinsics.checkNotNull(advancedFeature);
        Bundle arguments2 = getArguments();
        String string = arguments2 != null ? arguments2.getString(ARG_PURCHASE_TOKEN, "") : null;
        Intrinsics.checkNotNull(string);
        Bundle arguments3 = getArguments();
        String string2 = arguments3 != null ? arguments3.getString(ARG_PACKAGE_NAME, "") : null;
        Intrinsics.checkNotNull(string2);
        viewModel.sendEvent(new FeaturePurchaseProcessContract.Event.SetupAdvancedFeature(advancedFeature, string, string2));
        MaterialButton btnAction = ((FragmentFeaturePurchaseProcessBinding) getViewBinding()).btnAction;
        Intrinsics.checkNotNullExpressionValue(btnAction, "btnAction");
        ViewExt__ViewExtKt.singleClick$default(btnAction, false, new Function1() { // from class: com.piaggio.bike.ui.vehicle.features.purchase.process.FeaturePurchaseProcessFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FeaturePurchaseProcessFragment.bindView$lambda$1(this.f$0, (View) obj);
            }
        }, 1, null);
        TextView btnSubAction = ((FragmentFeaturePurchaseProcessBinding) getViewBinding()).btnSubAction;
        Intrinsics.checkNotNullExpressionValue(btnSubAction, "btnSubAction");
        ViewExt__ViewExtKt.singleClick$default(btnSubAction, false, new Function1() { // from class: com.piaggio.bike.ui.vehicle.features.purchase.process.FeaturePurchaseProcessFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FeaturePurchaseProcessFragment.bindView$lambda$2(this.f$0, (View) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindView$lambda$1(FeaturePurchaseProcessFragment featurePurchaseProcessFragment, View it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        if (featurePurchaseProcessFragment.getViewModel().getState().getValue().getProcessState() == FeaturePurchaseProcessContract.State.ProcessState.unlockFail) {
            featurePurchaseProcessFragment.getViewModel().sendEvent(FeaturePurchaseProcessContract.Event.RetryActivation.INSTANCE);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindView$lambda$2(FeaturePurchaseProcessFragment featurePurchaseProcessFragment, View it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        featurePurchaseProcessFragment.requireActivity().getOnBackPressedDispatcher().onBackPressed();
        return Unit.INSTANCE;
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void bindState() {
        super.bindState();
        StateFlow<FeaturePurchaseProcessContract.State> state = getViewModel().getState();
        Lifecycle.State state2 = Lifecycle.State.RESUMED;
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        FlowKt.launchIn(FlowKt.onEach(FlowExtKt.flowWithLifecycle(state, viewLifecycleOwner.getLifecycle(), state2), new FeaturePurchaseProcessFragment$bindState$$inlined$collectInFragment$default$1(null, this)), LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner));
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        FragmentKt.setFragmentResult(this, PROCESS_RESULT, BundleKt.bundleOf(TuplesKt.to(PROCESS_RESULT_STATUS, Integer.valueOf(getViewModel().getState().getValue().getFeature().getState())), TuplesKt.to(PROCESS_RESULT_PURCHASE_ON, getViewModel().getState().getValue().getFeature().getPurchaseOn())));
        super.onDestroyView();
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.purchase.process.FeaturePurchaseProcessFragment$setUpInAppBilling$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FeaturePurchaseProcessFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.purchase.process.FeaturePurchaseProcessFragment$setUpInAppBilling$1", f = "FeaturePurchaseProcessFragment.kt", i = {}, l = {113}, m = "invokeSuspend", n = {}, nl = {114}, s = {}, v = 2)
    static final class C05701 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C05701(Continuation<? super C05701> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FeaturePurchaseProcessFragment.this.new C05701(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05701) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FeaturePurchaseProcessFragment featurePurchaseProcessFragment = FeaturePurchaseProcessFragment.this;
                FragmentActivity fragmentActivityRequireActivity = FeaturePurchaseProcessFragment.this.requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                featurePurchaseProcessFragment.inAppPurchaser = new InAppPurchaser(fragmentActivityRequireActivity, null, null, null, null, 30, null);
                InAppPurchaser inAppPurchaser = FeaturePurchaseProcessFragment.this.inAppPurchaser;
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
            final FeaturePurchaseProcessFragment featurePurchaseProcessFragment2 = FeaturePurchaseProcessFragment.this;
            Throwable thM1376exceptionOrNullimpl = Result.m1376exceptionOrNullimpl(value);
            if (thM1376exceptionOrNullimpl != null) {
                if (thM1376exceptionOrNullimpl instanceof InAppPurchaser.BillingServiceDisconnectedException) {
                    Context contextRequireContext = featurePurchaseProcessFragment2.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    DialogsKt.showToast$default(contextRequireContext, "Can't connect to Billing service ", 0, 2, (Object) null);
                } else if (thM1376exceptionOrNullimpl instanceof InAppPurchaser.BillingSetupFailedException) {
                    featurePurchaseProcessFragment2.showIapErrorDialog(2, featurePurchaseProcessFragment2.getString(R.string.retry), new Function0() { // from class: com.piaggio.bike.ui.vehicle.features.purchase.process.FeaturePurchaseProcessFragment$setUpInAppBilling$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FeaturePurchaseProcessFragment.C05701.invokeSuspend$lambda$0$0(featurePurchaseProcessFragment2);
                        }
                    });
                }
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0$0(FeaturePurchaseProcessFragment featurePurchaseProcessFragment) {
            featurePurchaseProcessFragment.setUpInAppBilling();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setUpInAppBilling() {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C05701(null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void showIapErrorDialog$default(FeaturePurchaseProcessFragment featurePurchaseProcessFragment, int i, String str, Function0 function0, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        if ((i2 & 4) != 0) {
            function0 = null;
        }
        featurePurchaseProcessFragment.showIapErrorDialog(i, str, function0);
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
        dialogSettings.setNegativeButtonCallback(new Function0() { // from class: com.piaggio.bike.ui.vehicle.features.purchase.process.FeaturePurchaseProcessFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FeaturePurchaseProcessFragment.showIapErrorDialog$lambda$0$0(this.f$0);
            }
        });
        dialogSettings.setShowIcon(true);
        dialogSettings.setTitleColor(Integer.valueOf(ContextCompat.getColor(requireContext(), android.R.color.black)));
        dialogSettings.setMessageColor(Integer.valueOf(ContextCompat.getColor(requireContext(), android.R.color.black)));
        showCustomDialog(dialogSettings);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showIapErrorDialog$lambda$0$0(FeaturePurchaseProcessFragment featurePurchaseProcessFragment) {
        featurePurchaseProcessFragment.requireActivity().getOnBackPressedDispatcher().onBackPressed();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0288, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(5000, r0) == r1) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x031e, code lost:
    
        if (consumeProduct(r10, r0) == r1) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0320, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object renderUI(FeaturePurchaseProcessContract.State state, Continuation<? super Unit> continuation) {
        C05691 c05691;
        if (continuation instanceof C05691) {
            c05691 = (C05691) continuation;
            if ((c05691.label & Integer.MIN_VALUE) != 0) {
                c05691.label -= Integer.MIN_VALUE;
            } else {
                c05691 = new C05691(continuation);
            }
        } else {
            c05691 = new C05691(continuation);
        }
        Object obj = c05691.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c05691.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Animation animation = null;
            switch (WhenMappings.$EnumSwitchMapping$0[state.getProcessState().ordinal()]) {
                case 1:
                    ((FragmentFeaturePurchaseProcessBinding) getViewBinding()).tvContent.setVisibility(8);
                    ((FragmentFeaturePurchaseProcessBinding) getViewBinding()).tvPurchaseSuccessful.setVisibility(8);
                    ((FragmentFeaturePurchaseProcessBinding) getViewBinding()).tvAdvise.setVisibility(8);
                    ((FragmentFeaturePurchaseProcessBinding) getViewBinding()).btnSubAction.setVisibility(8);
                    ((FragmentFeaturePurchaseProcessBinding) getViewBinding()).btnAction.setVisibility(8);
                    ((FragmentFeaturePurchaseProcessBinding) getViewBinding()).ivIcon.setVisibility(8);
                    break;
                case 2:
                    ((FragmentFeaturePurchaseProcessBinding) getViewBinding()).ivIcon.setImageDrawable(ContextCompat.getDrawable(requireContext(), R.drawable.img_loader));
                    ((FragmentFeaturePurchaseProcessBinding) getViewBinding()).ivIcon.setVisibility(0);
                    ImageView imageView = ((FragmentFeaturePurchaseProcessBinding) getViewBinding()).ivIcon;
                    Animation animation2 = this.rotateAnim;
                    if (animation2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rotateAnim");
                    } else {
                        animation = animation2;
                    }
                    imageView.startAnimation(animation);
                    ((FragmentFeaturePurchaseProcessBinding) getViewBinding()).tvContent.setText(getString(R.string.feature_unlock_purchase_verify));
                    ((FragmentFeaturePurchaseProcessBinding) getViewBinding()).tvContent.setVisibility(0);
                    ((FragmentFeaturePurchaseProcessBinding) getViewBinding()).tvPurchaseSuccessful.setVisibility(8);
                    ((FragmentFeaturePurchaseProcessBinding) getViewBinding()).btnSubAction.setVisibility(8);
                    ((FragmentFeaturePurchaseProcessBinding) getViewBinding()).btnAction.setVisibility(8);
                    break;
                case 3:
                    ((FragmentFeaturePurchaseProcessBinding) getViewBinding()).ivIcon.setImageDrawable(ContextCompat.getDrawable(requireContext(), R.drawable.ic_done_white));
                    ((FragmentFeaturePurchaseProcessBinding) getViewBinding()).ivIcon.setVisibility(0);
                    ((FragmentFeaturePurchaseProcessBinding) getViewBinding()).ivIcon.clearAnimation();
                    ((FragmentFeaturePurchaseProcessBinding) getViewBinding()).tvContent.setText(getString(R.string.feature_unlock_purchase_success));
                    ((FragmentFeaturePurchaseProcessBinding) getViewBinding()).tvContent.setVisibility(0);
                    ((FragmentFeaturePurchaseProcessBinding) getViewBinding()).tvPurchaseSuccessful.setVisibility(0);
                    ((FragmentFeaturePurchaseProcessBinding) getViewBinding()).tvAdvise.setVisibility(8);
                    ((FragmentFeaturePurchaseProcessBinding) getViewBinding()).btnSubAction.setVisibility(8);
                    ((FragmentFeaturePurchaseProcessBinding) getViewBinding()).btnAction.setVisibility(8);
                    AdvancedFeature feature = state.getFeature();
                    c05691.L$0 = SpillingKt.nullOutSpilledVariable(state);
                    c05691.label = 1;
                    break;
                case 4:
                    ((FragmentFeaturePurchaseProcessBinding) getViewBinding()).ivIcon.setImageDrawable(ContextCompat.getDrawable(requireContext(), R.drawable.ic_dealer_info));
                    ((FragmentFeaturePurchaseProcessBinding) getViewBinding()).ivIcon.setVisibility(0);
                    ((FragmentFeaturePurchaseProcessBinding) getViewBinding()).ivIcon.clearAnimation();
                    ((FragmentFeaturePurchaseProcessBinding) getViewBinding()).tvContent.setText(getString(R.string.feature_unlock_purchase_fail));
                    ((FragmentFeaturePurchaseProcessBinding) getViewBinding()).tvContent.setVisibility(0);
                    ((FragmentFeaturePurchaseProcessBinding) getViewBinding()).tvPurchaseSuccessful.setVisibility(8);
                    ((FragmentFeaturePurchaseProcessBinding) getViewBinding()).tvAdvise.setVisibility(8);
                    ((FragmentFeaturePurchaseProcessBinding) getViewBinding()).btnAction.setVisibility(8);
                    ((FragmentFeaturePurchaseProcessBinding) getViewBinding()).btnAction.setText(getString(R.string.feature_purchase_restore_title_button));
                    ((FragmentFeaturePurchaseProcessBinding) getViewBinding()).btnSubAction.setVisibility(8);
                    c05691.L$0 = SpillingKt.nullOutSpilledVariable(state);
                    c05691.label = 2;
                    break;
                case 5:
                    ((FragmentFeaturePurchaseProcessBinding) getViewBinding()).ivIcon.setImageDrawable(ContextCompat.getDrawable(requireContext(), R.drawable.img_loader));
                    ((FragmentFeaturePurchaseProcessBinding) getViewBinding()).ivIcon.setVisibility(0);
                    ImageView imageView2 = ((FragmentFeaturePurchaseProcessBinding) getViewBinding()).ivIcon;
                    Animation animation3 = this.rotateAnim;
                    if (animation3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rotateAnim");
                    } else {
                        animation = animation3;
                    }
                    imageView2.startAnimation(animation);
                    ((FragmentFeaturePurchaseProcessBinding) getViewBinding()).tvContent.setText(getString(R.string.feature_unlock_unlocking, state.getFeature().getName()));
                    ((FragmentFeaturePurchaseProcessBinding) getViewBinding()).tvContent.setVisibility(0);
                    ((FragmentFeaturePurchaseProcessBinding) getViewBinding()).tvPurchaseSuccessful.setVisibility(8);
                    ((FragmentFeaturePurchaseProcessBinding) getViewBinding()).tvAdvise.setVisibility(0);
                    ((FragmentFeaturePurchaseProcessBinding) getViewBinding()).btnAction.setVisibility(8);
                    ((FragmentFeaturePurchaseProcessBinding) getViewBinding()).btnSubAction.setVisibility(8);
                    break;
                case 6:
                    DialogSettings dialogSettings = new DialogSettings();
                    dialogSettings.setType(DialogSettings.Type.INFO);
                    String string = getString(R.string.dialog_title_success);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    dialogSettings.setTitle(string);
                    String string2 = getString(R.string.feature_unlock_unlocked_message, state.getFeature().getName());
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    dialogSettings.setMessage(string2);
                    String string3 = getString(R.string.common_ok);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    dialogSettings.setPositiveButtonLabel(string3);
                    dialogSettings.setPositiveButtonCallback(new Function0() { // from class: com.piaggio.bike.ui.vehicle.features.purchase.process.FeaturePurchaseProcessFragment$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FeaturePurchaseProcessFragment.renderUI$lambda$0$0(this.f$0);
                        }
                    });
                    showCustomDialog(dialogSettings);
                    break;
                case 7:
                    ((FragmentFeaturePurchaseProcessBinding) getViewBinding()).ivIcon.setImageDrawable(ContextCompat.getDrawable(requireContext(), R.drawable.ic_dealer_info));
                    ((FragmentFeaturePurchaseProcessBinding) getViewBinding()).ivIcon.clearAnimation();
                    ((FragmentFeaturePurchaseProcessBinding) getViewBinding()).ivIcon.setVisibility(0);
                    ((FragmentFeaturePurchaseProcessBinding) getViewBinding()).tvContent.setText(getString(R.string.feature_unlock_failed) + " " + state.getErrorCode());
                    ((FragmentFeaturePurchaseProcessBinding) getViewBinding()).tvContent.setVisibility(0);
                    ((FragmentFeaturePurchaseProcessBinding) getViewBinding()).tvPurchaseSuccessful.setVisibility(8);
                    ((FragmentFeaturePurchaseProcessBinding) getViewBinding()).tvAdvise.setVisibility(0);
                    IDashboardConnector dashboardConnector = DataManager.INSTANCE.getDashboardConnector();
                    if (dashboardConnector != null && dashboardConnector.isConnected()) {
                        ((FragmentFeaturePurchaseProcessBinding) getViewBinding()).btnAction.setText(getString(R.string.common_try_again));
                        ((FragmentFeaturePurchaseProcessBinding) getViewBinding()).btnAction.setVisibility(0);
                    } else {
                        ((FragmentFeaturePurchaseProcessBinding) getViewBinding()).btnAction.setVisibility(8);
                    }
                    ((FragmentFeaturePurchaseProcessBinding) getViewBinding()).btnSubAction.setVisibility(0);
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        } else {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            requireActivity().getOnBackPressedDispatcher().onBackPressed();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit renderUI$lambda$0$0(FeaturePurchaseProcessFragment featurePurchaseProcessFragment) {
        featurePurchaseProcessFragment.requireActivity().getOnBackPressedDispatcher().onBackPressed();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object consumeProduct(AdvancedFeature advancedFeature, Continuation<? super Unit> continuation) {
        C05681 c05681;
        AdvancedFeature advancedFeature2;
        InAppPurchaser inAppPurchaser;
        if (continuation instanceof C05681) {
            c05681 = (C05681) continuation;
            if ((c05681.label & Integer.MIN_VALUE) != 0) {
                c05681.label -= Integer.MIN_VALUE;
            } else {
                c05681 = new C05681(continuation);
            }
        } else {
            c05681 = new C05681(continuation);
        }
        Object obj = c05681.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c05681.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            InAppPurchaser inAppPurchaser2 = this.inAppPurchaser;
            if (inAppPurchaser2 != null) {
                c05681.L$0 = advancedFeature;
                c05681.L$1 = inAppPurchaser2;
                c05681.I$0 = 0;
                c05681.label = 1;
                Object objQueryIncompletePurchase = inAppPurchaser2.queryIncompletePurchase(c05681);
                if (objQueryIncompletePurchase == coroutine_suspended) {
                    return coroutine_suspended;
                }
                advancedFeature2 = advancedFeature;
                inAppPurchaser = inAppPurchaser2;
                obj = objQueryIncompletePurchase;
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        int i2 = c05681.I$0;
        InAppPurchaser inAppPurchaser3 = (InAppPurchaser) c05681.L$1;
        AdvancedFeature advancedFeature3 = (AdvancedFeature) c05681.L$0;
        ResultKt.throwOnFailure(obj);
        inAppPurchaser = inAppPurchaser3;
        advancedFeature2 = advancedFeature3;
        List list = (List) obj;
        Object obj2 = null;
        if (list != null) {
            for (Object obj3 : list) {
                if (((Purchase) obj3).getProducts().contains(advancedFeature2.getId())) {
                    obj2 = obj3;
                    break;
                }
            }
            obj2 = (Purchase) obj2;
        }
        Purchase purchase = obj2;
        if (purchase != 0) {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new FeaturePurchaseProcessFragment$consumeProduct$2$1(inAppPurchaser, purchase, this, advancedFeature2, null), 3, null);
            return Unit.INSTANCE;
        }
        getViewModel().sendEvent(FeaturePurchaseProcessContract.Event.ConsumeProductSuccess.INSTANCE);
        return Unit.INSTANCE;
    }
}
