package com.piaggio.bike.ui.navigator.widget;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.here.posclient.PositionEstimate;
import com.piaggio.bike.PiaggioApplication;
import com.piaggio.bike.R;
import com.piaggio.bike.data.featureflag.NavigatorFeatureFlag;
import com.piaggio.bike.data.model.NavigatorLicense;
import com.piaggio.bike.databinding.FragmentNavigatorWidgetBinding;
import com.piaggio.bike.ui.navigator.OpenMode;
import com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectViewModel;
import com.piaggio.bike.ui.navigator.main.NavigatorActivity;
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
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: NavigatorWidgetFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\fH\u0016J\u0010\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/piaggio/bike/ui/navigator/widget/NavigatorWidgetFragment;", "Lcom/piaggio/bike/ui/navigator/common/NavigatorLicenseRedirectFragment;", "Lcom/piaggio/bike/databinding/FragmentNavigatorWidgetBinding;", "<init>", "()V", "navigatorWidgetViewModel", "Lcom/piaggio/bike/ui/navigator/widget/NavigatorWidgetViewModel;", "getNavigatorWidgetViewModel", "()Lcom/piaggio/bike/ui/navigator/widget/NavigatorWidgetViewModel;", "navigatorWidgetViewModel$delegate", "Lkotlin/Lazy;", "bindView", "", "bindState", "updateNavigatorWidget", "navigatorLicense", "Lcom/piaggio/bike/data/model/NavigatorLicense;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class NavigatorWidgetFragment extends Hilt_NavigatorWidgetFragment<FragmentNavigatorWidgetBinding> {

    /* JADX INFO: renamed from: navigatorWidgetViewModel$delegate, reason: from kotlin metadata */
    private final Lazy navigatorWidgetViewModel;

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.widget.NavigatorWidgetFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: NavigatorWidgetFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentNavigatorWidgetBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentNavigatorWidgetBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentNavigatorWidgetBinding;", 0);
        }

        public final FragmentNavigatorWidgetBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentNavigatorWidgetBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentNavigatorWidgetBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public NavigatorWidgetFragment() {
        super(AnonymousClass1.INSTANCE);
        final NavigatorWidgetFragment navigatorWidgetFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.piaggio.bike.ui.navigator.widget.NavigatorWidgetFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return navigatorWidgetFragment;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.piaggio.bike.ui.navigator.widget.NavigatorWidgetFragment$special$$inlined$viewModels$default$2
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
        this.navigatorWidgetViewModel = FragmentViewModelLazyKt.createViewModelLazy(navigatorWidgetFragment, Reflection.getOrCreateKotlinClass(NavigatorWidgetViewModel.class), new Function0<ViewModelStore>() { // from class: com.piaggio.bike.ui.navigator.widget.NavigatorWidgetFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return FragmentViewModelLazyKt.m178viewModels$lambda1(lazy).getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.piaggio.bike.ui.navigator.widget.NavigatorWidgetFragment$special$$inlined$viewModels$default$4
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
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.piaggio.bike.ui.navigator.widget.NavigatorWidgetFragment$special$$inlined$viewModels$default$5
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
                return (hasDefaultViewModelProviderFactory == null || (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory()) == null) ? navigatorWidgetFragment.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
            }
        });
    }

    private final NavigatorWidgetViewModel getNavigatorWidgetViewModel() {
        return (NavigatorWidgetViewModel) this.navigatorWidgetViewModel.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectFragment, com.piaggio.bike.base.BaseViewBindingFragment
    public void bindView() {
        ((FragmentNavigatorWidgetBinding) getViewBinding()).imageView.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.navigator.widget.NavigatorWidgetFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NavigatorWidgetFragment.bindView$lambda$0(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindView$lambda$0(NavigatorWidgetFragment navigatorWidgetFragment, View view) {
        String string = navigatorWidgetFragment.requireContext().getString(R.string.brand);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (NavigatorFeatureFlag.INSTANCE.isEnabled()) {
            NavigatorActivity.INSTANCE.start(PiaggioApplication.INSTANCE.getInstance(), OpenMode.Normal.INSTANCE, PositionEstimate.Value.GNSS_QUALITY);
        } else {
            navigatorWidgetFragment.getNavigatorLicenseRedirectViewModel().action(new NavigatorLicenseRedirectViewModel.UiAction.ClickNavigatorWidget(string));
        }
    }

    @Override // com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectFragment, com.piaggio.bike.base.BaseViewBindingFragment
    public void bindState() {
        super.bindState();
        final StateFlow<NavigatorWidgetViewModel.UiState> uiState = getNavigatorWidgetViewModel().getUiState();
        FlowKt.launchIn(FlowKt.onEach(FlowKt.distinctUntilChanged(new Flow<NavigatorLicense>() { // from class: com.piaggio.bike.ui.navigator.widget.NavigatorWidgetFragment$bindState$$inlined$mapNotNull$1

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.widget.NavigatorWidgetFragment$bindState$$inlined$mapNotNull$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.widget.NavigatorWidgetFragment$bindState$$inlined$mapNotNull$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.widget.NavigatorWidgetFragment$bindState$$inlined$mapNotNull$1$2", f = "NavigatorWidgetFragment.kt", i = {0, 0, 0, 0, 0, 0}, l = {52}, m = "emit", n = {"value", "$completion", "value", "$this$mapNotNull_u24lambda_u246", "transformed", "$i$a$-unsafeTransform-FlowKt__TransformKt$mapNotNull$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0"}, v = 2)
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
                        NavigatorLicense navigatorLicense = ((NavigatorWidgetViewModel.UiState) obj).getNavigatorLicense();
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

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super NavigatorLicense> flowCollector, Continuation continuation) {
                Object objCollect = uiState.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }), new AnonymousClass2(this)), LifecycleOwnerKt.getLifecycleScope(this));
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.widget.NavigatorWidgetFragment$bindState$2, reason: invalid class name */
    /* JADX INFO: compiled from: NavigatorWidgetFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass2 extends AdaptedFunctionReference implements Function2<NavigatorLicense, Continuation<? super Unit>, Object>, SuspendFunction {
        AnonymousClass2(Object obj) {
            super(2, obj, NavigatorWidgetFragment.class, "updateNavigatorWidget", "updateNavigatorWidget(Lcom/piaggio/bike/data/model/NavigatorLicense;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(NavigatorLicense navigatorLicense, Continuation<? super Unit> continuation) {
            return NavigatorWidgetFragment.bindState$updateNavigatorWidget((NavigatorWidgetFragment) this.receiver, navigatorLicense, continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object bindState$updateNavigatorWidget(NavigatorWidgetFragment navigatorWidgetFragment, NavigatorLicense navigatorLicense, Continuation continuation) {
        navigatorWidgetFragment.updateNavigatorWidget(navigatorLicense);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void updateNavigatorWidget(NavigatorLicense navigatorLicense) {
        if (navigatorLicense.isNotFound()) {
            ((FragmentNavigatorWidgetBinding) getViewBinding()).tvExpirationDays.setVisibility(8);
            return;
        }
        if (navigatorLicense.isExpired()) {
            ((FragmentNavigatorWidgetBinding) getViewBinding()).tvExpirationDays.setText(R.string.navigator_label_expired);
            ((FragmentNavigatorWidgetBinding) getViewBinding()).tvExpirationDays.setActivated(false);
            ((FragmentNavigatorWidgetBinding) getViewBinding()).tvExpirationDays.setVisibility(0);
        } else {
            if (navigatorLicense.isExpiredSoon()) {
                TextView textView = ((FragmentNavigatorWidgetBinding) getViewBinding()).tvExpirationDays;
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String string = getString(R.string.navigator_label_expiration_days);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(navigatorLicense.getRemainingDayToExpired())}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                textView.setText(str);
                ((FragmentNavigatorWidgetBinding) getViewBinding()).tvExpirationDays.setActivated(true);
                ((FragmentNavigatorWidgetBinding) getViewBinding()).tvExpirationDays.setVisibility(0);
                return;
            }
            ((FragmentNavigatorWidgetBinding) getViewBinding()).tvExpirationDays.setVisibility(8);
        }
    }
}
