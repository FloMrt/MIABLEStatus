package com.piaggio.bike.ui.navigator.common;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.viewbinding.ViewBinding;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseFragment;
import com.piaggio.bike.base.BaseViewBindingFragment;
import com.piaggio.bike.base.IndicatorState;
import com.piaggio.bike.data.model.Dealer;
import com.piaggio.bike.data.preferences.PersistentPreferences;
import com.piaggio.bike.data.remote.entity.exception.NavigatorNotSupportedException;
import com.piaggio.bike.ui.commons.DialogSettings;
import com.piaggio.bike.ui.navigator.OpenMode;
import com.piaggio.bike.ui.navigator.detail.NavigatorLicenseDetailActivity;
import com.piaggio.bike.ui.navigator.main.NavigatorActivity;
import com.piaggio.bike.ui.sos.model.SosEvent;
import com.piaggio.bike.utils.extension.ContextExtensionKt;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;

/* JADX INFO: compiled from: NavigatorLicenseRedirectFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B)\u0012 \u0010\u0004\u001a\u001c\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0012H\u0016J\b\u0010\u0018\u001a\u00020\u0012H\u0016J\u0010\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u001bH\u0014J\u0010\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0010\u0010\u001f\u001a\u00020\u00122\u0006\u0010 \u001a\u00020!H\u0002J\u0010\u0010\"\u001a\u00020\u00122\u0006\u0010 \u001a\u00020#H\u0002J\u0010\u0010$\u001a\u00020\u00122\u0006\u0010 \u001a\u00020#H\u0002R\u001b\u0010\u000b\u001a\u00020\f8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000e¨\u0006%"}, d2 = {"Lcom/piaggio/bike/ui/navigator/common/NavigatorLicenseRedirectFragment;", "VB", "Landroidx/viewbinding/ViewBinding;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "_binding", "Lkotlin/Function3;", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "", "<init>", "(Lkotlin/jvm/functions/Function3;)V", "navigatorLicenseRedirectViewModel", "Lcom/piaggio/bike/ui/navigator/common/NavigatorLicenseRedirectViewModel;", "getNavigatorLicenseRedirectViewModel", "()Lcom/piaggio/bike/ui/navigator/common/NavigatorLicenseRedirectViewModel;", "navigatorLicenseRedirectViewModel$delegate", "Lkotlin/Lazy;", "onFragmentCreated", "", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "bindView", "bindState", "onErrorState", "error", "Lcom/piaggio/bike/base/IndicatorState$Error;", "navigateToNavigatorLicenseDetailScreen", "uiDestination", "Lcom/piaggio/bike/ui/navigator/common/NavigatorLicenseRedirectViewModel$UiDestination$NavigatorLicenseDetail;", "navigateToNavigatorScreen", "destination", "Lcom/piaggio/bike/ui/navigator/common/NavigatorLicenseRedirectViewModel$UiDestination$NavigatorScreen;", "showNavigatorLicenseWarningDialog", "Lcom/piaggio/bike/ui/navigator/common/NavigatorLicenseRedirectViewModel$UiDestination$WarningDialog;", "postponeExtendNavigationLicense", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class NavigatorLicenseRedirectFragment<VB extends ViewBinding> extends BaseViewBindingFragment<VB> {

    /* JADX INFO: renamed from: navigatorLicenseRedirectViewModel$delegate, reason: from kotlin metadata */
    private final Lazy navigatorLicenseRedirectViewModel;

    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void bindView() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigatorLicenseRedirectFragment(Function3<? super LayoutInflater, ? super ViewGroup, ? super Boolean, ? extends VB> _binding) {
        super(_binding);
        Intrinsics.checkNotNullParameter(_binding, "_binding");
        final NavigatorLicenseRedirectFragment<VB> navigatorLicenseRedirectFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return navigatorLicenseRedirectFragment;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectFragment$special$$inlined$viewModels$default$2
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
        this.navigatorLicenseRedirectViewModel = FragmentViewModelLazyKt.createViewModelLazy(navigatorLicenseRedirectFragment, Reflection.getOrCreateKotlinClass(NavigatorLicenseRedirectViewModel.class), new Function0<ViewModelStore>() { // from class: com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return FragmentViewModelLazyKt.m178viewModels$lambda1(lazy).getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectFragment$special$$inlined$viewModels$default$4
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
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectFragment$special$$inlined$viewModels$default$5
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
                return (hasDefaultViewModelProviderFactory == null || (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory()) == null) ? navigatorLicenseRedirectFragment.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final NavigatorLicenseRedirectViewModel getNavigatorLicenseRedirectViewModel() {
        return (NavigatorLicenseRedirectViewModel) this.navigatorLicenseRedirectViewModel.getValue();
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void onFragmentCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        bindView();
        bindState();
        bindIndicatorEvent(getNavigatorLicenseRedirectViewModel());
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void bindState() {
        final SharedFlow<NavigatorLicenseRedirectViewModel.UiDestination> uiDestination = getNavigatorLicenseRedirectViewModel().getUiDestination();
        NavigatorLicenseRedirectFragment<VB> navigatorLicenseRedirectFragment = this;
        FlowKt.launchIn(FlowKt.onEach(new Flow<Object>() { // from class: com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectFragment$bindState$$inlined$filterIsInstance$1

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectFragment$bindState$$inlined$filterIsInstance$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectFragment$bindState$$inlined$filterIsInstance$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectFragment$bindState$$inlined$filterIsInstance$1$2", f = "NavigatorLicenseRedirectFragment.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof NavigatorLicenseRedirectViewModel.UiDestination.NavigatorLicenseDetail) {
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

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Object> flowCollector, Continuation continuation) {
                Object objCollect = uiDestination.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, new AnonymousClass1(this)), LifecycleOwnerKt.getLifecycleScope(navigatorLicenseRedirectFragment));
        final SharedFlow<NavigatorLicenseRedirectViewModel.UiDestination> uiDestination2 = getNavigatorLicenseRedirectViewModel().getUiDestination();
        FlowKt.launchIn(FlowKt.onEach(new Flow<Object>() { // from class: com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectFragment$bindState$$inlined$filterIsInstance$2

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectFragment$bindState$$inlined$filterIsInstance$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectFragment$bindState$$inlined$filterIsInstance$2$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectFragment$bindState$$inlined$filterIsInstance$2$2", f = "NavigatorLicenseRedirectFragment.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof NavigatorLicenseRedirectViewModel.UiDestination.NavigatorScreen) {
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

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Object> flowCollector, Continuation continuation) {
                Object objCollect = uiDestination2.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, new AnonymousClass2(this)), LifecycleOwnerKt.getLifecycleScope(navigatorLicenseRedirectFragment));
        final SharedFlow<NavigatorLicenseRedirectViewModel.UiDestination> uiDestination3 = getNavigatorLicenseRedirectViewModel().getUiDestination();
        FlowKt.launchIn(FlowKt.onEach(new Flow<Object>() { // from class: com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectFragment$bindState$$inlined$filterIsInstance$3

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectFragment$bindState$$inlined$filterIsInstance$3$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectFragment$bindState$$inlined$filterIsInstance$3$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectFragment$bindState$$inlined$filterIsInstance$3$2", f = "NavigatorLicenseRedirectFragment.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof NavigatorLicenseRedirectViewModel.UiDestination.WarningDialog) {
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

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Object> flowCollector, Continuation continuation) {
                Object objCollect = uiDestination3.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, new AnonymousClass3(this)), LifecycleOwnerKt.getLifecycleScope(navigatorLicenseRedirectFragment));
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectFragment$bindState$1, reason: invalid class name */
    /* JADX INFO: compiled from: NavigatorLicenseRedirectFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends AdaptedFunctionReference implements Function2<NavigatorLicenseRedirectViewModel.UiDestination.NavigatorLicenseDetail, Continuation<? super Unit>, Object>, SuspendFunction {
        AnonymousClass1(Object obj) {
            super(2, obj, NavigatorLicenseRedirectFragment.class, "navigateToNavigatorLicenseDetailScreen", "navigateToNavigatorLicenseDetailScreen(Lcom/piaggio/bike/ui/navigator/common/NavigatorLicenseRedirectViewModel$UiDestination$NavigatorLicenseDetail;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(NavigatorLicenseRedirectViewModel.UiDestination.NavigatorLicenseDetail navigatorLicenseDetail, Continuation<? super Unit> continuation) {
            return NavigatorLicenseRedirectFragment.bindState$navigateToNavigatorLicenseDetailScreen((NavigatorLicenseRedirectFragment) this.receiver, navigatorLicenseDetail, continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object bindState$navigateToNavigatorLicenseDetailScreen(NavigatorLicenseRedirectFragment navigatorLicenseRedirectFragment, NavigatorLicenseRedirectViewModel.UiDestination.NavigatorLicenseDetail navigatorLicenseDetail, Continuation continuation) {
        navigatorLicenseRedirectFragment.navigateToNavigatorLicenseDetailScreen(navigatorLicenseDetail);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectFragment$bindState$2, reason: invalid class name */
    /* JADX INFO: compiled from: NavigatorLicenseRedirectFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass2 extends AdaptedFunctionReference implements Function2<NavigatorLicenseRedirectViewModel.UiDestination.NavigatorScreen, Continuation<? super Unit>, Object>, SuspendFunction {
        AnonymousClass2(Object obj) {
            super(2, obj, NavigatorLicenseRedirectFragment.class, "navigateToNavigatorScreen", "navigateToNavigatorScreen(Lcom/piaggio/bike/ui/navigator/common/NavigatorLicenseRedirectViewModel$UiDestination$NavigatorScreen;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(NavigatorLicenseRedirectViewModel.UiDestination.NavigatorScreen navigatorScreen, Continuation<? super Unit> continuation) {
            return NavigatorLicenseRedirectFragment.bindState$navigateToNavigatorScreen((NavigatorLicenseRedirectFragment) this.receiver, navigatorScreen, continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object bindState$navigateToNavigatorScreen(NavigatorLicenseRedirectFragment navigatorLicenseRedirectFragment, NavigatorLicenseRedirectViewModel.UiDestination.NavigatorScreen navigatorScreen, Continuation continuation) {
        navigatorLicenseRedirectFragment.navigateToNavigatorScreen(navigatorScreen);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectFragment$bindState$3, reason: invalid class name */
    /* JADX INFO: compiled from: NavigatorLicenseRedirectFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass3 extends AdaptedFunctionReference implements Function2<NavigatorLicenseRedirectViewModel.UiDestination.WarningDialog, Continuation<? super Unit>, Object>, SuspendFunction {
        AnonymousClass3(Object obj) {
            super(2, obj, NavigatorLicenseRedirectFragment.class, "showNavigatorLicenseWarningDialog", "showNavigatorLicenseWarningDialog(Lcom/piaggio/bike/ui/navigator/common/NavigatorLicenseRedirectViewModel$UiDestination$WarningDialog;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(NavigatorLicenseRedirectViewModel.UiDestination.WarningDialog warningDialog, Continuation<? super Unit> continuation) {
            return NavigatorLicenseRedirectFragment.bindState$showNavigatorLicenseWarningDialog((NavigatorLicenseRedirectFragment) this.receiver, warningDialog, continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object bindState$showNavigatorLicenseWarningDialog(NavigatorLicenseRedirectFragment navigatorLicenseRedirectFragment, NavigatorLicenseRedirectViewModel.UiDestination.WarningDialog warningDialog, Continuation continuation) {
        navigatorLicenseRedirectFragment.showNavigatorLicenseWarningDialog(warningDialog);
        return Unit.INSTANCE;
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    protected void onErrorState(IndicatorState.Error error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (error.getThrowable() instanceof NavigatorNotSupportedException) {
            BaseFragment.dismissWaitDialog$default(this, 0L, 1, null);
            String string = getString(R.string.navigator_license_status_unsupported_vehicle_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = getString(R.string.navigator_license_status_unsupported_vehicle_message);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            BaseViewBindingFragment.showErrorDialog$default(this, string, string2, null, 4, null);
            return;
        }
        super.onErrorState(error);
    }

    private final void navigateToNavigatorLicenseDetailScreen(NavigatorLicenseRedirectViewModel.UiDestination.NavigatorLicenseDetail uiDestination) {
        NavigatorLicenseDetailActivity.INSTANCE.start(getContext());
    }

    private final void navigateToNavigatorScreen(NavigatorLicenseRedirectViewModel.UiDestination.NavigatorScreen destination) {
        OpenMode.Normal fromCurrentLocationToLocation;
        Dealer.Properties properties;
        Dealer dealer = destination.getDealer();
        if (((dealer == null || (properties = dealer.getProperties()) == null) ? null : Double.valueOf(properties.getLatitude())) != null) {
            fromCurrentLocationToLocation = new OpenMode.FromCurrentLocationToLocation(destination.getDealer().getProperties().getLatitude(), destination.getDealer().getProperties().getLongitude(), destination.getDealer().getProperties().getAddress());
        } else {
            SosEvent sosEvent = destination.getSosEvent();
            if ((sosEvent != null ? Double.valueOf(sosEvent.getLatitude()) : null) != null) {
                double latitude = destination.getSosEvent().getLatitude();
                double longitude = destination.getSosEvent().getLongitude();
                String string = getString(R.string.sos_fall_title);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                fromCurrentLocationToLocation = new OpenMode.FromCurrentLocationToLocation(latitude, longitude, string);
            } else {
                fromCurrentLocationToLocation = OpenMode.Normal.INSTANCE;
            }
        }
        OpenMode openMode = fromCurrentLocationToLocation;
        NavigatorActivity.Companion companion = NavigatorActivity.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        NavigatorActivity.Companion.start$default(companion, contextRequireContext, openMode, 0, 4, null);
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [T, com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectFragment$$ExternalSyntheticLambda0] */
    private final void showNavigatorLicenseWarningDialog(final NavigatorLicenseRedirectViewModel.UiDestination.WarningDialog destination) {
        String string;
        String string2;
        String string3;
        String string4;
        if (destination.getNavigatorLicense().isNotFound()) {
            return;
        }
        if (!destination.getNavigatorLicense().isExpired() && PersistentPreferences.INSTANCE.isPostponeShowingLicenseWarningDialog()) {
            postponeExtendNavigationLicense(destination);
            return;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (destination.getNavigatorLicense().isExpired()) {
            string = getString(R.string.dialog_navigator_expired_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            string2 = getString(R.string.dialog_navigator_expired_msg);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            string3 = getString(R.string.dialog_navigator_expired_positive_button);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            string4 = getString(R.string.dialog_navigator_expired_negative_button);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        } else {
            String string5 = getString(R.string.dialog_navigator_expire_in_30_days_title);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string6 = getString(R.string.dialog_navigator_expire_in_30_days_msg);
            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
            String str = String.format(string6, Arrays.copyOf(new Object[]{Integer.valueOf(destination.getNavigatorLicense().getRemainingDayToExpired())}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            String string7 = getString(R.string.dialog_navigator_expire_in_30_days_positive_button);
            Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
            String string8 = getString(R.string.dialog_navigator_expire_in_30_days_negative_button);
            Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
            objectRef.element = new Function0() { // from class: com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectFragment$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return NavigatorLicenseRedirectFragment.showNavigatorLicenseWarningDialog$lambda$0(this.f$0, destination);
                }
            };
            string = string5;
            string2 = str;
            string3 = string7;
            string4 = string8;
        }
        DialogSettings dialogSettings = new DialogSettings();
        dialogSettings.setType(DialogSettings.Type.INFO);
        dialogSettings.setTitle(string);
        dialogSettings.setMessage(string2);
        dialogSettings.setVerticalButton(true);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        dialogSettings.setIconColor(Integer.valueOf(ContextExtensionKt.getColorCompat(contextRequireContext, R.color.black)));
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        dialogSettings.setTitleColor(Integer.valueOf(ContextExtensionKt.getColorCompat(contextRequireContext2, R.color.text_dark_blue)));
        Context contextRequireContext3 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
        dialogSettings.setMessageColor(Integer.valueOf(ContextExtensionKt.getColorCompat(contextRequireContext3, R.color.text_dark_blue)));
        Context contextRequireContext4 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "requireContext(...)");
        dialogSettings.setPositiveButtonColor(Integer.valueOf(ContextExtensionKt.getColorCompat(contextRequireContext4, R.color.text_dark_blue)));
        Context contextRequireContext5 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext5, "requireContext(...)");
        dialogSettings.setNegativeButtonColor(Integer.valueOf(ContextExtensionKt.getColorCompat(contextRequireContext5, R.color.text_dark_blue)));
        dialogSettings.setBoldNegativeButton(false);
        dialogSettings.setPositiveButtonLabel(string3);
        dialogSettings.setPositiveButtonCallback(new Function0() { // from class: com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NavigatorLicenseRedirectFragment.showNavigatorLicenseWarningDialog$lambda$1$0(this.f$0);
            }
        });
        dialogSettings.setNegativeButtonLabel(string4);
        dialogSettings.setNegativeButtonCallback(new Function0() { // from class: com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NavigatorLicenseRedirectFragment.showNavigatorLicenseWarningDialog$lambda$1$1(objectRef);
            }
        });
        showCustomDialog(dialogSettings);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showNavigatorLicenseWarningDialog$lambda$0(NavigatorLicenseRedirectFragment navigatorLicenseRedirectFragment, NavigatorLicenseRedirectViewModel.UiDestination.WarningDialog warningDialog) {
        navigatorLicenseRedirectFragment.postponeExtendNavigationLicense(warningDialog);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showNavigatorLicenseWarningDialog$lambda$1$0(NavigatorLicenseRedirectFragment navigatorLicenseRedirectFragment) {
        NavigatorLicenseDetailActivity.INSTANCE.start(navigatorLicenseRedirectFragment.getContext());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showNavigatorLicenseWarningDialog$lambda$1$1(Ref.ObjectRef objectRef) {
        Function0 function0 = (Function0) objectRef.element;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    private final void postponeExtendNavigationLicense(NavigatorLicenseRedirectViewModel.UiDestination.WarningDialog destination) {
        OpenMode.Normal fromCurrentLocationToLocation;
        Dealer.Properties properties;
        Dealer dealer = destination.getDealer();
        if (((dealer == null || (properties = dealer.getProperties()) == null) ? null : Double.valueOf(properties.getLatitude())) != null) {
            fromCurrentLocationToLocation = new OpenMode.FromCurrentLocationToLocation(destination.getDealer().getProperties().getLatitude(), destination.getDealer().getProperties().getLongitude(), destination.getDealer().getProperties().getAddress());
        } else {
            SosEvent sosEvent = destination.getSosEvent();
            if ((sosEvent != null ? Double.valueOf(sosEvent.getLatitude()) : null) != null) {
                double latitude = destination.getSosEvent().getLatitude();
                double longitude = destination.getSosEvent().getLongitude();
                String string = getString(R.string.sos_fall_title);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                fromCurrentLocationToLocation = new OpenMode.FromCurrentLocationToLocation(latitude, longitude, string);
            } else {
                fromCurrentLocationToLocation = OpenMode.Normal.INSTANCE;
            }
        }
        OpenMode openMode = fromCurrentLocationToLocation;
        PersistentPreferences.INSTANCE.setPostponeShowingLicenseWarningDialog(true);
        NavigatorActivity.Companion companion = NavigatorActivity.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        NavigatorActivity.Companion.start$default(companion, contextRequireContext, openMode, 0, 4, null);
    }
}
