package com.piaggio.bike.ui.sos.contact;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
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
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.material.card.MaterialCardView;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseFragment;
import com.piaggio.bike.base.BaseViewBindingFragment;
import com.piaggio.bike.base.IndicatorState;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.vehicle.VehicleModel;
import com.piaggio.bike.databinding.FragmentSosContactBinding;
import com.piaggio.bike.ui.commons.DialogSettings;
import com.piaggio.bike.ui.sos.SosContactActivity;
import com.piaggio.bike.ui.sos.exception.AddMyselfException;
import com.piaggio.bike.ui.sos.exception.TooManyConnectionException;
import com.piaggio.bike.ui.sos.model.SosConnection;
import com.piaggio.bike.ui.sos.setasprimary.SosSetAsPrimaryContactFragment;
import com.piaggio.bike.ui.sos.view.SosAddContactView;
import com.piaggio.bike.ui.sos.view.SosContactsView;
import com.piaggio.bike.utils.extension.ActivityExtensionKt;
import com.piaggio.bike.utils.extension.ContextExtensionKt;
import com.piaggio.bike.utils.extension.ViewExtensionKt;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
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
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: SosContactFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 '2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001'B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0011\u001a\u00020\fH\u0016J\b\u0010\u0012\u001a\u00020\fH\u0016J\b\u0010\u0013\u001a\u00020\fH\u0002J\b\u0010\u0014\u001a\u00020\fH\u0002J\u0018\u0010\u0015\u001a\u00020\f2\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017H\u0002J$\u0010\u0019\u001a\u00020\f2\u001a\u0010\u001a\u001a\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017\u0012\u0004\u0012\u00020\u001c0\u001bH\u0002J\u0018\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0010\u0010!\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u0018H\u0002J\u0010\u0010\"\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u0018H\u0002J\u0010\u0010#\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0010\u0010$\u001a\u00020\f2\u0006\u0010%\u001a\u00020&H\u0014R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006("}, d2 = {"Lcom/piaggio/bike/ui/sos/contact/SosContactFragment;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentSosContactBinding;", "<init>", "()V", "viewModel", "Lcom/piaggio/bike/ui/sos/contact/SosContactViewModel;", "getViewModel", "()Lcom/piaggio/bike/ui/sos/contact/SosContactViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "onFragmentCreated", "", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "bindView", "bindState", "checkAddContactAvailability", "addAddContactView", "showContacts", "contacts", "", "Lcom/piaggio/bike/ui/sos/model/SosConnection;", "updateAddContactView", "pair", "Lkotlin/Pair;", "", "showContactOptions", "contact", "position", "", "showConfirmSetAsPrimaryDialog", "showConfirmRemoveAsPrimaryDialog", "showConfirmDeleteDialog", "onErrorState", "error", "Lcom/piaggio/bike/base/IndicatorState$Error;", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class SosContactFragment extends Hilt_SosContactFragment<FragmentSosContactBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    @JvmStatic
    public static final SosContactFragment newInstance() {
        return INSTANCE.newInstance();
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.contact.SosContactFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: SosContactFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentSosContactBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentSosContactBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentSosContactBinding;", 0);
        }

        public final FragmentSosContactBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentSosContactBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentSosContactBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ FragmentSosContactBinding access$getViewBinding(SosContactFragment sosContactFragment) {
        return (FragmentSosContactBinding) sosContactFragment.getViewBinding();
    }

    public SosContactFragment() {
        super(AnonymousClass1.INSTANCE);
        final SosContactFragment sosContactFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.piaggio.bike.ui.sos.contact.SosContactFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return sosContactFragment;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.piaggio.bike.ui.sos.contact.SosContactFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.createViewModelLazy(sosContactFragment, Reflection.getOrCreateKotlinClass(SosContactViewModel.class), new Function0<ViewModelStore>() { // from class: com.piaggio.bike.ui.sos.contact.SosContactFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return FragmentViewModelLazyKt.m178viewModels$lambda1(lazy).getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.piaggio.bike.ui.sos.contact.SosContactFragment$special$$inlined$viewModels$default$4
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
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.piaggio.bike.ui.sos.contact.SosContactFragment$special$$inlined$viewModels$default$5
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
                return (hasDefaultViewModelProviderFactory == null || (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory()) == null) ? sosContactFragment.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
            }
        });
    }

    /* JADX INFO: compiled from: SosContactFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/piaggio/bike/ui/sos/contact/SosContactFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/piaggio/bike/ui/sos/contact/SosContactFragment;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final SosContactFragment newInstance() {
            return new SosContactFragment();
        }
    }

    private final SosContactViewModel getViewModel() {
        return (SosContactViewModel) this.viewModel.getValue();
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void onFragmentCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onFragmentCreated(view, savedInstanceState);
        bindIndicatorEvent(getViewModel());
        getViewModel().action(new SosContactViewModel.UiAction.GetContacts(true));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void bindView() {
        ((FragmentSosContactBinding) getViewBinding()).contactView.addCallback(new SosContactsView.Delegate() { // from class: com.piaggio.bike.ui.sos.contact.SosContactFragment.bindView.1
            @Override // com.piaggio.bike.ui.sos.view.SosContactsView.Delegate
            public void onClickOptionListener(SosConnection connection, int position) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                SosContactFragment.this.showContactOptions(connection, position);
            }
        });
        checkAddContactAvailability();
        addAddContactView();
        SwipeRefreshLayout swipeRefreshLayout = ((FragmentSosContactBinding) getViewBinding()).swipeRefreshLayout;
        swipeRefreshLayout.setColorSchemeColors(ContextCompat.getColor(swipeRefreshLayout.getContext(), R.color.appColorPrimary));
        swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: com.piaggio.bike.ui.sos.contact.SosContactFragment$$ExternalSyntheticLambda7
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                SosContactFragment.bindView$lambda$0$0(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindView$lambda$0$0(SosContactFragment sosContactFragment) {
        sosContactFragment.getViewModel().action(new SosContactViewModel.UiAction.GetContacts(false));
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void bindState() {
        final StateFlow<SosContactViewModel.UiState> uiState = getViewModel().getUiState();
        SosContactFragment sosContactFragment = this;
        FlowKt.launchIn(FlowKt.onEach(new Flow<List<? extends SosConnection>>() { // from class: com.piaggio.bike.ui.sos.contact.SosContactFragment$bindState$$inlined$map$1

            /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.contact.SosContactFragment$bindState$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.contact.SosContactFragment$bindState$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.sos.contact.SosContactFragment$bindState$$inlined$map$1$2", f = "SosContactFragment.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        List<SosConnection> contacts = ((SosContactViewModel.UiState) obj).getContacts();
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(contacts, anonymousClass1) == coroutine_suspended) {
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
            public Object collect(FlowCollector<? super List<? extends SosConnection>> flowCollector, Continuation continuation) {
                Object objCollect = uiState.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, new AnonymousClass2(this)), LifecycleOwnerKt.getLifecycleScope(sosContactFragment));
        final StateFlow<SosContactViewModel.UiState> uiState2 = getViewModel().getUiState();
        FlowKt.launchIn(FlowKt.onEach(FlowKt.distinctUntilChanged(new Flow<Pair<? extends List<? extends SosConnection>, ? extends Boolean>>() { // from class: com.piaggio.bike.ui.sos.contact.SosContactFragment$bindState$$inlined$map$2

            /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.contact.SosContactFragment$bindState$$inlined$map$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.contact.SosContactFragment$bindState$$inlined$map$2$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.sos.contact.SosContactFragment$bindState$$inlined$map$2$2", f = "SosContactFragment.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        SosContactViewModel.UiState uiState = (SosContactViewModel.UiState) obj;
                        Pair pair = new Pair(uiState.getContacts(), Boxing.boxBoolean(uiState.isAddingContact()));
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
            public Object collect(FlowCollector<? super Pair<? extends List<? extends SosConnection>, ? extends Boolean>> flowCollector, Continuation continuation) {
                Object objCollect = uiState2.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, new Function2() { // from class: com.piaggio.bike.ui.sos.contact.SosContactFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(SosContactFragment.bindState$lambda$2((Pair) obj, (Pair) obj2));
            }
        }), new AnonymousClass5(this)), LifecycleOwnerKt.getLifecycleScope(sosContactFragment));
        final StateFlow<SosContactViewModel.UiState> uiState3 = getViewModel().getUiState();
        FlowKt.launchIn(FlowKt.onEach(new Flow<Boolean>() { // from class: com.piaggio.bike.ui.sos.contact.SosContactFragment$bindState$$inlined$map$3

            /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.contact.SosContactFragment$bindState$$inlined$map$3$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.contact.SosContactFragment$bindState$$inlined$map$3$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.sos.contact.SosContactFragment$bindState$$inlined$map$3$2", f = "SosContactFragment.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        Boolean boolBoxBoolean = Boxing.boxBoolean(((SosContactViewModel.UiState) obj).isPullToRefreshingContacts());
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(boolBoxBoolean, anonymousClass1) == coroutine_suspended) {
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
            public Object collect(FlowCollector<? super Boolean> flowCollector, Continuation continuation) {
                Object objCollect = uiState3.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, new AnonymousClass7(null)), LifecycleOwnerKt.getLifecycleScope(sosContactFragment));
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.contact.SosContactFragment$bindState$2, reason: invalid class name */
    /* JADX INFO: compiled from: SosContactFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass2 extends AdaptedFunctionReference implements Function2<List<? extends SosConnection>, Continuation<? super Unit>, Object>, SuspendFunction {
        AnonymousClass2(Object obj) {
            super(2, obj, SosContactFragment.class, "showContacts", "showContacts(Ljava/util/List;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(List<? extends SosConnection> list, Continuation<? super Unit> continuation) {
            return invoke2((List<SosConnection>) list, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(List<SosConnection> list, Continuation<? super Unit> continuation) {
            return SosContactFragment.bindState$showContacts((SosContactFragment) this.receiver, list, continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object bindState$showContacts(SosContactFragment sosContactFragment, List list, Continuation continuation) {
        sosContactFragment.showContacts(list);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean bindState$lambda$2(Pair old, Pair pair) {
        Intrinsics.checkNotNullParameter(old, "old");
        Intrinsics.checkNotNullParameter(pair, "new");
        return Intrinsics.areEqual(old.getFirst(), pair.getFirst()) && ((Boolean) old.getSecond()).booleanValue() == ((Boolean) pair.getSecond()).booleanValue();
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.contact.SosContactFragment$bindState$5, reason: invalid class name */
    /* JADX INFO: compiled from: SosContactFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass5 extends AdaptedFunctionReference implements Function2<Pair<? extends List<? extends SosConnection>, ? extends Boolean>, Continuation<? super Unit>, Object>, SuspendFunction {
        AnonymousClass5(Object obj) {
            super(2, obj, SosContactFragment.class, "updateAddContactView", "updateAddContactView(Lkotlin/Pair;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Pair<? extends List<? extends SosConnection>, ? extends Boolean> pair, Continuation<? super Unit> continuation) {
            return invoke2((Pair<? extends List<SosConnection>, Boolean>) pair, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Pair<? extends List<SosConnection>, Boolean> pair, Continuation<? super Unit> continuation) {
            return SosContactFragment.bindState$updateAddContactView((SosContactFragment) this.receiver, pair, continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object bindState$updateAddContactView(SosContactFragment sosContactFragment, Pair pair, Continuation continuation) {
        sosContactFragment.updateAddContactView(pair);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.contact.SosContactFragment$bindState$7, reason: invalid class name */
    /* JADX INFO: compiled from: SosContactFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.sos.contact.SosContactFragment$bindState$7", f = "SosContactFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass7 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
        /* synthetic */ boolean Z$0;
        int label;

        AnonymousClass7(Continuation<? super AnonymousClass7> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass7 anonymousClass7 = SosContactFragment.this.new AnonymousClass7(continuation);
            anonymousClass7.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass7;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
            return invoke(bool.booleanValue(), continuation);
        }

        public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
            return ((AnonymousClass7) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SosContactFragment.access$getViewBinding(SosContactFragment.this).swipeRefreshLayout.setRefreshing(z);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void checkAddContactAvailability() {
        VehicleModel associatedVehicleModel = DataManager.INSTANCE.getAssociatedVehicleModel();
        if (associatedVehicleModel != null ? Intrinsics.areEqual((Object) associatedVehicleModel.getFallDetection(), (Object) true) : false) {
            LinearLayoutCompat llContainer = ((FragmentSosContactBinding) getViewBinding()).llContainer;
            Intrinsics.checkNotNullExpressionValue(llContainer, "llContainer");
            ViewExtensionKt.show(llContainer);
            TextView tvContactDisabled = ((FragmentSosContactBinding) getViewBinding()).tvContactDisabled;
            Intrinsics.checkNotNullExpressionValue(tvContactDisabled, "tvContactDisabled");
            ViewExtensionKt.hide(tvContactDisabled);
            ((FragmentSosContactBinding) getViewBinding()).swipeRefreshLayout.setEnabled(true);
            return;
        }
        LinearLayoutCompat llContainer2 = ((FragmentSosContactBinding) getViewBinding()).llContainer;
        Intrinsics.checkNotNullExpressionValue(llContainer2, "llContainer");
        ViewExtensionKt.hide(llContainer2);
        TextView tvContactDisabled2 = ((FragmentSosContactBinding) getViewBinding()).tvContactDisabled;
        Intrinsics.checkNotNullExpressionValue(tvContactDisabled2, "tvContactDisabled");
        ViewExtensionKt.show(tvContactDisabled2);
        ((FragmentSosContactBinding) getViewBinding()).swipeRefreshLayout.setEnabled(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void addAddContactView() {
        VehicleModel associatedVehicleModel = DataManager.INSTANCE.getAssociatedVehicleModel();
        if (associatedVehicleModel != null ? Intrinsics.areEqual((Object) associatedVehicleModel.getHasPrimaryContact(), (Object) true) : false) {
            MaterialCardView root = ((FragmentSosContactBinding) getViewBinding()).viewRs440Message.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            ViewExtensionKt.show(root);
        } else {
            TextView tvContactMessage = ((FragmentSosContactBinding) getViewBinding()).tvContactMessage;
            Intrinsics.checkNotNullExpressionValue(tvContactMessage, "tvContactMessage");
            ViewExtensionKt.show(tvContactMessage);
        }
        SosAddContactView sosAddContactView = ((FragmentSosContactBinding) getViewBinding()).addContactView;
        Intrinsics.checkNotNull(sosAddContactView);
        ViewExtensionKt.show(sosAddContactView);
        sosAddContactView.setOnClickAddContactListener(new Function0() { // from class: com.piaggio.bike.ui.sos.contact.SosContactFragment$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SosContactFragment.addAddContactView$lambda$0$0(this.f$0);
            }
        });
        sosAddContactView.setOnClickSendRequestListener(new Function5() { // from class: com.piaggio.bike.ui.sos.contact.SosContactFragment$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function5
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                return SosContactFragment.addAddContactView$lambda$0$1(this.f$0, (String) obj, (String) obj2, (String) obj3, (String) obj4, (Boolean) obj5);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addAddContactView$lambda$0$0(SosContactFragment sosContactFragment) {
        sosContactFragment.getViewModel().action(SosContactViewModel.UiAction.ChangeToAddContactState.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addAddContactView$lambda$0$1(SosContactFragment sosContactFragment, String fullName, String email, String str, String str2, Boolean bool) {
        Intrinsics.checkNotNullParameter(fullName, "fullName");
        Intrinsics.checkNotNullParameter(email, "email");
        sosContactFragment.getViewModel().action(new SosContactViewModel.UiAction.AddContact(fullName, email, str, str2, bool));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showContacts(List<SosConnection> contacts) {
        ((FragmentSosContactBinding) getViewBinding()).contactView.showContacts(contacts);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void updateAddContactView(Pair<? extends List<SosConnection>, Boolean> pair) {
        int size;
        List<SosConnection> first = pair.getFirst();
        if (first != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : first) {
                if (!Intrinsics.areEqual(((SosConnection) obj).getStatus(), SosConnection.Status.Declined.INSTANCE)) {
                    arrayList.add(obj);
                }
            }
            size = arrayList.size();
        } else {
            size = 0;
        }
        List<SosConnection> first2 = pair.getFirst();
        Object obj2 = null;
        if (first2 != null) {
            for (Object obj3 : first2) {
                if (Intrinsics.areEqual((Object) ((SosConnection) obj3).getPrimaryContact(), (Object) true)) {
                    obj2 = obj3;
                    break;
                }
            }
            obj2 = (SosConnection) obj2;
        }
        ((FragmentSosContactBinding) getViewBinding()).addContactView.updateView(size, pair.getSecond().booleanValue(), obj2 != null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showContactOptions(final SosConnection contact, final int position) {
        SosContactOptionDialog.INSTANCE.newInstance(Boolean.valueOf(Intrinsics.areEqual((Object) contact.getPrimaryContact(), (Object) true)), new Function1() { // from class: com.piaggio.bike.ui.sos.contact.SosContactFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SosContactFragment.showContactOptions$lambda$0(this.f$0, contact, position, (SosContactOptionDialog.Option) obj);
            }
        }).show(getParentFragmentManager(), (String) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showContactOptions$lambda$0(SosContactFragment sosContactFragment, SosConnection sosConnection, int i, SosContactOptionDialog.Option option) {
        Intrinsics.checkNotNullParameter(option, "option");
        if (Intrinsics.areEqual(option, SosContactOptionDialog.Option.SetAsPrimary.INSTANCE)) {
            sosContactFragment.showConfirmSetAsPrimaryDialog(sosConnection);
        } else if (Intrinsics.areEqual(option, SosContactOptionDialog.Option.RemoveAsPrimary.INSTANCE)) {
            sosContactFragment.showConfirmRemoveAsPrimaryDialog(sosConnection);
        } else {
            if (!Intrinsics.areEqual(option, SosContactOptionDialog.Option.DeleteContact.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            sosContactFragment.showConfirmDeleteDialog(i);
        }
        return Unit.INSTANCE;
    }

    private final void showConfirmSetAsPrimaryDialog(final SosConnection contact) {
        DialogSettings dialogSettings = new DialogSettings();
        dialogSettings.setType(DialogSettings.Type.INFO);
        String string = getString(R.string.sos_set_as_primary_contacts_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        dialogSettings.setTitle(string);
        String string2 = getString(R.string.sos_set_as_primary_contacts_message);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        dialogSettings.setMessage(string2);
        Context context = getContext();
        dialogSettings.setIconColor(context != null ? Integer.valueOf(context.getColor(R.color.alert_error)) : null);
        Context context2 = getContext();
        dialogSettings.setTitleColor(context2 != null ? Integer.valueOf(context2.getColor(R.color.alert_error)) : null);
        Context context3 = getContext();
        dialogSettings.setMessageColor(context3 != null ? Integer.valueOf(context3.getColor(R.color.black)) : null);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        dialogSettings.setNegativeButtonColor(Integer.valueOf(ContextExtensionKt.getColorCompat(contextRequireContext, R.color.black)));
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        dialogSettings.setPositiveButtonColor(Integer.valueOf(ContextExtensionKt.getColorCompat(contextRequireContext2, R.color.black)));
        dialogSettings.setBoldPositiveButton(true);
        dialogSettings.setNegativeButtonLabel(getString(R.string.cancel));
        String string3 = getString(R.string.sos_button_continue);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        dialogSettings.setPositiveButtonLabel(string3);
        dialogSettings.setPositiveButtonCallback(new Function0() { // from class: com.piaggio.bike.ui.sos.contact.SosContactFragment$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SosContactFragment.showConfirmSetAsPrimaryDialog$lambda$0$0(contact, this);
            }
        });
        showCustomDialog(dialogSettings);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showConfirmSetAsPrimaryDialog$lambda$0$0(SosConnection sosConnection, SosContactFragment sosContactFragment) {
        SosSetAsPrimaryContactFragment sosSetAsPrimaryContactFragmentNewInstance = SosSetAsPrimaryContactFragment.INSTANCE.newInstance(sosConnection);
        FragmentActivity activity = sosContactFragment.getActivity();
        SosContactActivity sosContactActivity = activity instanceof SosContactActivity ? (SosContactActivity) activity : null;
        if (sosContactActivity != null) {
            ActivityExtensionKt.replaceFragmentWithAnimation$default(sosContactActivity, R.id.sos_mainContainer, sosSetAsPrimaryContactFragmentNewInstance, null, true, 4, null);
        }
        return Unit.INSTANCE;
    }

    private final void showConfirmRemoveAsPrimaryDialog(final SosConnection contact) {
        DialogSettings dialogSettings = new DialogSettings();
        dialogSettings.setType(DialogSettings.Type.INFO);
        String string = getString(R.string.sos_remove_as_primary_contacts_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        dialogSettings.setTitle(string);
        String string2 = getString(R.string.sos_remove_as_primary_contacts_message);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        dialogSettings.setMessage(string2);
        dialogSettings.setShowIcon(false);
        Context context = getContext();
        dialogSettings.setTitleColor(context != null ? Integer.valueOf(context.getColor(android.R.color.black)) : null);
        Context context2 = getContext();
        dialogSettings.setMessageColor(context2 != null ? Integer.valueOf(context2.getColor(android.R.color.black)) : null);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        dialogSettings.setNegativeButtonColor(Integer.valueOf(ContextExtensionKt.getColorCompat(contextRequireContext, R.color.black)));
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        dialogSettings.setPositiveButtonColor(Integer.valueOf(ContextExtensionKt.getColorCompat(contextRequireContext2, R.color.alert_error)));
        dialogSettings.setBoldPositiveButton(true);
        dialogSettings.setNegativeButtonLabel(getString(R.string.cancel));
        String string3 = getString(R.string.sos_button_remove);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        dialogSettings.setPositiveButtonLabel(string3);
        dialogSettings.setPositiveButtonCallback(new Function0() { // from class: com.piaggio.bike.ui.sos.contact.SosContactFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SosContactFragment.showConfirmRemoveAsPrimaryDialog$lambda$0$0(contact, this);
            }
        });
        showCustomDialog(dialogSettings);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showConfirmRemoveAsPrimaryDialog$lambda$0$0(SosConnection sosConnection, SosContactFragment sosContactFragment) {
        sosContactFragment.getViewModel().action(new SosContactViewModel.UiAction.TogglePrimaryContact(sosConnection));
        return Unit.INSTANCE;
    }

    private final void showConfirmDeleteDialog(final int position) {
        DialogSettings dialogSettings = new DialogSettings();
        dialogSettings.setType(DialogSettings.Type.INFO);
        String string = getString(R.string.sos_confirm_delete_contact_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        dialogSettings.setTitle(string);
        String string2 = getString(R.string.sos_confirm_delete_contact_message);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        dialogSettings.setMessage(string2);
        dialogSettings.setShowIcon(false);
        Context context = getContext();
        dialogSettings.setTitleColor(context != null ? Integer.valueOf(context.getColor(android.R.color.black)) : null);
        Context context2 = getContext();
        dialogSettings.setMessageColor(context2 != null ? Integer.valueOf(context2.getColor(android.R.color.black)) : null);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        dialogSettings.setNegativeButtonColor(Integer.valueOf(ContextExtensionKt.getColorCompat(contextRequireContext, R.color.black)));
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        dialogSettings.setPositiveButtonColor(Integer.valueOf(ContextExtensionKt.getColorCompat(contextRequireContext2, R.color.alert_error)));
        dialogSettings.setBoldPositiveButton(true);
        dialogSettings.setNegativeButtonLabel(getString(R.string.cancel));
        String string3 = getString(R.string.sos_button_delete);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        dialogSettings.setPositiveButtonLabel(string3);
        dialogSettings.setPositiveButtonCallback(new Function0() { // from class: com.piaggio.bike.ui.sos.contact.SosContactFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SosContactFragment.showConfirmDeleteDialog$lambda$0$0(position, this);
            }
        });
        showCustomDialog(dialogSettings);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showConfirmDeleteDialog$lambda$0$0(int i, SosContactFragment sosContactFragment) {
        sosContactFragment.getViewModel().action(new SosContactViewModel.UiAction.DeleteContact(i));
        return Unit.INSTANCE;
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    protected void onErrorState(IndicatorState.Error error) {
        Intrinsics.checkNotNullParameter(error, "error");
        BaseFragment.dismissWaitDialog$default(this, 0L, 1, null);
        Throwable throwable = error.getThrowable();
        if (throwable instanceof TooManyConnectionException) {
            SosContactFragment sosContactFragment = this;
            Context context = getContext();
            BaseViewBindingFragment.showErrorDialog$default(sosContactFragment, context != null ? context.getString(R.string.sos_add_contact_error_too_many_connection) : null, (Function0) null, 2, (Object) null);
        } else {
            if (throwable instanceof AddMyselfException) {
                SosContactFragment sosContactFragment2 = this;
                Context context2 = getContext();
                BaseViewBindingFragment.showErrorDialog$default(sosContactFragment2, context2 != null ? context2.getString(R.string.sos_add_contact_error_add_myself) : null, (Function0) null, 2, (Object) null);
                return;
            }
            super.onErrorState(error);
        }
    }
}
