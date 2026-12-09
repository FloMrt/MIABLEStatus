package com.piaggio.bike.ui.navigator.detail;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.material.button.MaterialButton;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseFragment;
import com.piaggio.bike.base.IndicatorState;
import com.piaggio.bike.data.model.NavigatorLicense;
import com.piaggio.bike.databinding.FragmentNavigatorLicenseDetailBinding;
import com.piaggio.bike.ui.navigator.main.NavigatorLicenseViewModel;
import com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseActivity;
import com.piaggio.bike.utils.extension.ViewExtensionKt;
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
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: NavigatorLicenseDetailFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001a2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0011\u001a\u00020\fH\u0016J\b\u0010\u0012\u001a\u00020\fH\u0016J\u0010\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0015H\u0014J\u0012\u0010\u0016\u001a\u00020\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0002J\u0010\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\u001b"}, d2 = {"Lcom/piaggio/bike/ui/navigator/detail/NavigatorLicenseDetailFragment;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentNavigatorLicenseDetailBinding;", "<init>", "()V", "viewModel", "Lcom/piaggio/bike/ui/navigator/main/NavigatorLicenseViewModel;", "getViewModel", "()Lcom/piaggio/bike/ui/navigator/main/NavigatorLicenseViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "onFragmentCreated", "", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "bindView", "bindState", "onErrorState", "error", "Lcom/piaggio/bike/base/IndicatorState$Error;", "showNavigatorLicenseInfo", "navigatorLicense", "Lcom/piaggio/bike/data/model/NavigatorLicense;", "showCurrentCycle", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class NavigatorLicenseDetailFragment extends Hilt_NavigatorLicenseDetailFragment<FragmentNavigatorLicenseDetailBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    @JvmStatic
    public static final NavigatorLicenseDetailFragment newInstance() {
        return INSTANCE.newInstance();
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.detail.NavigatorLicenseDetailFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: NavigatorLicenseDetailFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentNavigatorLicenseDetailBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentNavigatorLicenseDetailBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentNavigatorLicenseDetailBinding;", 0);
        }

        public final FragmentNavigatorLicenseDetailBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentNavigatorLicenseDetailBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentNavigatorLicenseDetailBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public NavigatorLicenseDetailFragment() {
        super(AnonymousClass1.INSTANCE);
        final NavigatorLicenseDetailFragment navigatorLicenseDetailFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.piaggio.bike.ui.navigator.detail.NavigatorLicenseDetailFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return navigatorLicenseDetailFragment;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.piaggio.bike.ui.navigator.detail.NavigatorLicenseDetailFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.createViewModelLazy(navigatorLicenseDetailFragment, Reflection.getOrCreateKotlinClass(NavigatorLicenseViewModel.class), new Function0<ViewModelStore>() { // from class: com.piaggio.bike.ui.navigator.detail.NavigatorLicenseDetailFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return FragmentViewModelLazyKt.m178viewModels$lambda1(lazy).getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.piaggio.bike.ui.navigator.detail.NavigatorLicenseDetailFragment$special$$inlined$viewModels$default$4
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
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.piaggio.bike.ui.navigator.detail.NavigatorLicenseDetailFragment$special$$inlined$viewModels$default$5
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
                return (hasDefaultViewModelProviderFactory == null || (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory()) == null) ? navigatorLicenseDetailFragment.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
            }
        });
    }

    /* JADX INFO: compiled from: NavigatorLicenseDetailFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/piaggio/bike/ui/navigator/detail/NavigatorLicenseDetailFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/piaggio/bike/ui/navigator/detail/NavigatorLicenseDetailFragment;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final NavigatorLicenseDetailFragment newInstance() {
            return new NavigatorLicenseDetailFragment();
        }
    }

    private final NavigatorLicenseViewModel getViewModel() {
        return (NavigatorLicenseViewModel) this.viewModel.getValue();
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void onFragmentCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onFragmentCreated(view, savedInstanceState);
        bindIndicatorEvent(getViewModel());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void bindView() {
        ((FragmentNavigatorLicenseDetailBinding) getViewBinding()).btnExtendSubscription.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.navigator.detail.NavigatorLicenseDetailFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NavigatorLicenseDetailFragment.bindView$lambda$0(this.f$0, view);
            }
        });
        showWaitDialog();
        getViewModel().action(new NavigatorLicenseViewModel.UiAction.GetNavigatorLicense(getString(R.string.brand), true));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindView$lambda$0(NavigatorLicenseDetailFragment navigatorLicenseDetailFragment, View view) {
        navigatorLicenseDetailFragment.startActivity(NavigatorPurchaseActivity.INSTANCE.createIntent(navigatorLicenseDetailFragment.getContext()));
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void bindState() {
        final StateFlow<NavigatorLicenseViewModel.UiState> uiState = getViewModel().getUiState();
        FlowKt.launchIn(FlowKt.onEach(new Flow<NavigatorLicense>() { // from class: com.piaggio.bike.ui.navigator.detail.NavigatorLicenseDetailFragment$bindState$$inlined$map$1

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.detail.NavigatorLicenseDetailFragment$bindState$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.detail.NavigatorLicenseDetailFragment$bindState$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.detail.NavigatorLicenseDetailFragment$bindState$$inlined$map$1$2", f = "NavigatorLicenseDetailFragment.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        NavigatorLicense navigatorLicense = ((NavigatorLicenseViewModel.UiState) obj).getNavigatorLicense();
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(navigatorLicense, anonymousClass1) == coroutine_suspended) {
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
            public Object collect(FlowCollector<? super NavigatorLicense> flowCollector, Continuation continuation) {
                Object objCollect = uiState.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, new AnonymousClass2(null)), LifecycleOwnerKt.getLifecycleScope(this));
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.detail.NavigatorLicenseDetailFragment$bindState$2, reason: invalid class name */
    /* JADX INFO: compiled from: NavigatorLicenseDetailFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/piaggio/bike/data/model/NavigatorLicense;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.detail.NavigatorLicenseDetailFragment$bindState$2", f = "NavigatorLicenseDetailFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<NavigatorLicense, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = NavigatorLicenseDetailFragment.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(NavigatorLicense navigatorLicense, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(navigatorLicense, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            NavigatorLicense navigatorLicense = (NavigatorLicense) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            BaseFragment.dismissWaitDialog$default(NavigatorLicenseDetailFragment.this, 0L, 1, null);
            NavigatorLicenseDetailFragment.this.showNavigatorLicenseInfo(navigatorLicense);
            return Unit.INSTANCE;
        }
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    protected void onErrorState(IndicatorState.Error error) {
        Intrinsics.checkNotNullParameter(error, "error");
        super.onErrorState(error);
        Throwable throwable = error.getThrowable();
        String message = throwable != null ? throwable.getMessage() : null;
        if (message == null || message.length() == 0) {
            return;
        }
        Throwable throwable2 = error.getThrowable();
        showErrorDialog(throwable2 != null ? throwable2.getMessage() : null, new Function0() { // from class: com.piaggio.bike.ui.navigator.detail.NavigatorLicenseDetailFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NavigatorLicenseDetailFragment.onErrorState$lambda$0(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onErrorState$lambda$0(NavigatorLicenseDetailFragment navigatorLicenseDetailFragment) {
        navigatorLicenseDetailFragment.requireActivity().getOnBackPressedDispatcher().onBackPressed();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void showNavigatorLicenseInfo(NavigatorLicense navigatorLicense) {
        if (navigatorLicense == null || navigatorLicense.isNotFound()) {
            TextView tvCurrentCycle = ((FragmentNavigatorLicenseDetailBinding) getViewBinding()).tvCurrentCycle;
            Intrinsics.checkNotNullExpressionValue(tvCurrentCycle, "tvCurrentCycle");
            ViewExtensionKt.hide(tvCurrentCycle);
            CardView cvExpireDays = ((FragmentNavigatorLicenseDetailBinding) getViewBinding()).cvExpireDays;
            Intrinsics.checkNotNullExpressionValue(cvExpireDays, "cvExpireDays");
            ViewExtensionKt.hide(cvExpireDays);
            ((FragmentNavigatorLicenseDetailBinding) getViewBinding()).tvPlanDetail.setText(R.string.navigator_license_detail_plan_detail_free_trial);
            MaterialButton btnExtendSubscription = ((FragmentNavigatorLicenseDetailBinding) getViewBinding()).btnExtendSubscription;
            Intrinsics.checkNotNullExpressionValue(btnExtendSubscription, "btnExtendSubscription");
            ViewExtensionKt.enable(btnExtendSubscription);
            ((FragmentNavigatorLicenseDetailBinding) getViewBinding()).btnExtendSubscription.setText(R.string.navigator_license_purchase_button_free_trial);
            TextView tvDisclaimer = ((FragmentNavigatorLicenseDetailBinding) getViewBinding()).tvDisclaimer;
            Intrinsics.checkNotNullExpressionValue(tvDisclaimer, "tvDisclaimer");
            ViewExtensionKt.hide(tvDisclaimer);
            TextView tvWarningExpired = ((FragmentNavigatorLicenseDetailBinding) getViewBinding()).tvWarningExpired;
            Intrinsics.checkNotNullExpressionValue(tvWarningExpired, "tvWarningExpired");
            ViewExtensionKt.hide(tvWarningExpired);
            return;
        }
        if (navigatorLicense.isExpired()) {
            showCurrentCycle(navigatorLicense);
            ((FragmentNavigatorLicenseDetailBinding) getViewBinding()).tvExpirationDays.setText(getString(R.string.navigator_label_expired));
            ((FragmentNavigatorLicenseDetailBinding) getViewBinding()).tvExpirationDays.setActivated(false);
            CardView cvExpireDays2 = ((FragmentNavigatorLicenseDetailBinding) getViewBinding()).cvExpireDays;
            Intrinsics.checkNotNullExpressionValue(cvExpireDays2, "cvExpireDays");
            ViewExtensionKt.show(cvExpireDays2);
            ((FragmentNavigatorLicenseDetailBinding) getViewBinding()).tvPlanDetail.setText(R.string.navigator_license_detail_plan_detail_extension);
            MaterialButton btnExtendSubscription2 = ((FragmentNavigatorLicenseDetailBinding) getViewBinding()).btnExtendSubscription;
            Intrinsics.checkNotNullExpressionValue(btnExtendSubscription2, "btnExtendSubscription");
            ViewExtensionKt.enable(btnExtendSubscription2);
            ((FragmentNavigatorLicenseDetailBinding) getViewBinding()).btnExtendSubscription.setText(R.string.navigator_license_detail_button_extend_subscription);
            TextView tvDisclaimer2 = ((FragmentNavigatorLicenseDetailBinding) getViewBinding()).tvDisclaimer;
            Intrinsics.checkNotNullExpressionValue(tvDisclaimer2, "tvDisclaimer");
            ViewExtensionKt.hide(tvDisclaimer2);
            TextView tvWarningExpired2 = ((FragmentNavigatorLicenseDetailBinding) getViewBinding()).tvWarningExpired;
            Intrinsics.checkNotNullExpressionValue(tvWarningExpired2, "tvWarningExpired");
            ViewExtensionKt.hide(tvWarningExpired2);
            return;
        }
        if (navigatorLicense.isActive()) {
            showCurrentCycle(navigatorLicense);
            if (navigatorLicense.isExpiredSoon()) {
                CardView cvExpireDays3 = ((FragmentNavigatorLicenseDetailBinding) getViewBinding()).cvExpireDays;
                Intrinsics.checkNotNullExpressionValue(cvExpireDays3, "cvExpireDays");
                ViewExtensionKt.show(cvExpireDays3);
                TextView textView = ((FragmentNavigatorLicenseDetailBinding) getViewBinding()).tvExpirationDays;
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String string = getString(R.string.navigator_label_expiration_days);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(navigatorLicense.getRemainingDayToExpired())}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                textView.setText(str);
                ((FragmentNavigatorLicenseDetailBinding) getViewBinding()).tvExpirationDays.setActivated(true);
                ((FragmentNavigatorLicenseDetailBinding) getViewBinding()).tvPlanDetail.setText(R.string.navigator_license_detail_plan_detail_extension);
                MaterialButton btnExtendSubscription3 = ((FragmentNavigatorLicenseDetailBinding) getViewBinding()).btnExtendSubscription;
                Intrinsics.checkNotNullExpressionValue(btnExtendSubscription3, "btnExtendSubscription");
                ViewExtensionKt.enable(btnExtendSubscription3);
                ((FragmentNavigatorLicenseDetailBinding) getViewBinding()).btnExtendSubscription.setText(R.string.navigator_license_detail_button_extend_subscription);
                TextView tvDisclaimer3 = ((FragmentNavigatorLicenseDetailBinding) getViewBinding()).tvDisclaimer;
                Intrinsics.checkNotNullExpressionValue(tvDisclaimer3, "tvDisclaimer");
                ViewExtensionKt.hide(tvDisclaimer3);
                TextView tvWarningExpired3 = ((FragmentNavigatorLicenseDetailBinding) getViewBinding()).tvWarningExpired;
                Intrinsics.checkNotNullExpressionValue(tvWarningExpired3, "tvWarningExpired");
                ViewExtensionKt.show(tvWarningExpired3);
                return;
            }
            CardView cvExpireDays4 = ((FragmentNavigatorLicenseDetailBinding) getViewBinding()).cvExpireDays;
            Intrinsics.checkNotNullExpressionValue(cvExpireDays4, "cvExpireDays");
            ViewExtensionKt.hide(cvExpireDays4);
            ((FragmentNavigatorLicenseDetailBinding) getViewBinding()).tvPlanDetail.setText(R.string.navigator_license_detail_plan_detail_extension);
            boolean zIsExtendable = navigatorLicense.isExtendable();
            ((FragmentNavigatorLicenseDetailBinding) getViewBinding()).btnExtendSubscription.setEnabled(zIsExtendable);
            ((FragmentNavigatorLicenseDetailBinding) getViewBinding()).btnExtendSubscription.setText(R.string.navigator_license_detail_button_extend_subscription);
            TextView tvDisclaimer4 = ((FragmentNavigatorLicenseDetailBinding) getViewBinding()).tvDisclaimer;
            Intrinsics.checkNotNullExpressionValue(tvDisclaimer4, "tvDisclaimer");
            tvDisclaimer4.setVisibility(zIsExtendable ? 8 : 0);
            TextView tvWarningExpired4 = ((FragmentNavigatorLicenseDetailBinding) getViewBinding()).tvWarningExpired;
            Intrinsics.checkNotNullExpressionValue(tvWarningExpired4, "tvWarningExpired");
            ViewExtensionKt.hide(tvWarningExpired4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showCurrentCycle(NavigatorLicense navigatorLicense) {
        NavigatorLicense.Companion.getDateText$default(NavigatorLicense.INSTANCE, navigatorLicense.getTs(), 3, 0, 4, null);
        String dateText$default = NavigatorLicense.Companion.getDateText$default(NavigatorLicense.INSTANCE, navigatorLicense.getExp(), 3, 0, 4, null);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = getString(R.string.navigator_license_detail_current_cycle);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{String.valueOf(dateText$default)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        ((FragmentNavigatorLicenseDetailBinding) getViewBinding()).tvCurrentCycle.setText(str);
        TextView tvCurrentCycle = ((FragmentNavigatorLicenseDetailBinding) getViewBinding()).tvCurrentCycle;
        Intrinsics.checkNotNullExpressionValue(tvCurrentCycle, "tvCurrentCycle");
        ViewExtensionKt.show(tvCurrentCycle);
    }
}
