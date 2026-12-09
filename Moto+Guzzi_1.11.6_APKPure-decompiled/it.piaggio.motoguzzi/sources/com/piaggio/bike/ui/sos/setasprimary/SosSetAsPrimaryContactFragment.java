package com.piaggio.bike.ui.sos.setasprimary;

import android.os.Bundle;
import android.text.Editable;
import android.util.Patterns;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.os.BundleKt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.FlowExtKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.piaggio.bike.R;
import com.piaggio.bike.core.extension.ViewExt;
import com.piaggio.bike.core.extension.ViewExt__ViewExtKt;
import com.piaggio.bike.databinding.FragmentSosSetAsPrimaryContactBinding;
import com.piaggio.bike.ui.sos.SosContactActivity;
import com.piaggio.bike.ui.sos.model.SosConnection;
import com.piaggio.bike.utils.extension.ActivityExtensionKt;
import dagger.hilt.android.AndroidEntryPoint;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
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
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: SosSetAsPrimaryContactFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000  2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u001a\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\b\u0010\u0016\u001a\u00020\u0010H\u0016J\b\u0010\u0017\u001a\u00020\u0010H\u0016J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0017J\u0010\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\fH\u0002J\b\u0010\u001e\u001a\u00020\u0010H\u0002J\b\u0010\u001f\u001a\u00020\u0010H\u0016R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006!"}, d2 = {"Lcom/piaggio/bike/ui/sos/setasprimary/SosSetAsPrimaryContactFragment;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentSosSetAsPrimaryContactBinding;", "<init>", "()V", "viewModel", "Lcom/piaggio/bike/ui/sos/setasprimary/SosSetAsPrimaryContactViewModel;", "getViewModel", "()Lcom/piaggio/bike/ui/sos/setasprimary/SosSetAsPrimaryContactViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "primaryContact", "Lcom/piaggio/bike/ui/sos/model/SosConnection;", "getPrimaryContact", "()Lcom/piaggio/bike/ui/sos/model/SosConnection;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onFragmentCreated", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "bindView", "bindState", "onOptionsItemSelected", "", "item", "Landroid/view/MenuItem;", "showConnectionInfo", "connection", "onRequiredFieldsChanged", "onBackPressedFragment", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class SosSetAsPrimaryContactFragment extends Hilt_SosSetAsPrimaryContactFragment<FragmentSosSetAsPrimaryContactBinding> {
    private static final String ARG_CONTACT = "arg_contact";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    @JvmStatic
    public static final SosSetAsPrimaryContactFragment newInstance(SosConnection sosConnection) {
        return INSTANCE.newInstance(sosConnection);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ FragmentSosSetAsPrimaryContactBinding access$getViewBinding(SosSetAsPrimaryContactFragment sosSetAsPrimaryContactFragment) {
        return (FragmentSosSetAsPrimaryContactBinding) sosSetAsPrimaryContactFragment.getViewBinding();
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.setasprimary.SosSetAsPrimaryContactFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: SosSetAsPrimaryContactFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentSosSetAsPrimaryContactBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentSosSetAsPrimaryContactBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentSosSetAsPrimaryContactBinding;", 0);
        }

        public final FragmentSosSetAsPrimaryContactBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentSosSetAsPrimaryContactBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentSosSetAsPrimaryContactBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public SosSetAsPrimaryContactFragment() {
        super(AnonymousClass1.INSTANCE);
        final SosSetAsPrimaryContactFragment sosSetAsPrimaryContactFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.piaggio.bike.ui.sos.setasprimary.SosSetAsPrimaryContactFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return sosSetAsPrimaryContactFragment;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.piaggio.bike.ui.sos.setasprimary.SosSetAsPrimaryContactFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.createViewModelLazy(sosSetAsPrimaryContactFragment, Reflection.getOrCreateKotlinClass(SosSetAsPrimaryContactViewModel.class), new Function0<ViewModelStore>() { // from class: com.piaggio.bike.ui.sos.setasprimary.SosSetAsPrimaryContactFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return FragmentViewModelLazyKt.m178viewModels$lambda1(lazy).getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.piaggio.bike.ui.sos.setasprimary.SosSetAsPrimaryContactFragment$special$$inlined$viewModels$default$4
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
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.piaggio.bike.ui.sos.setasprimary.SosSetAsPrimaryContactFragment$special$$inlined$viewModels$default$5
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
                return (hasDefaultViewModelProviderFactory == null || (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory()) == null) ? sosSetAsPrimaryContactFragment.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
            }
        });
    }

    /* JADX INFO: compiled from: SosSetAsPrimaryContactFragment.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/piaggio/bike/ui/sos/setasprimary/SosSetAsPrimaryContactFragment$Companion;", "", "<init>", "()V", "ARG_CONTACT", "", "newInstance", "Lcom/piaggio/bike/ui/sos/setasprimary/SosSetAsPrimaryContactFragment;", "contact", "Lcom/piaggio/bike/ui/sos/model/SosConnection;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final SosSetAsPrimaryContactFragment newInstance(SosConnection contact) {
            SosSetAsPrimaryContactFragment sosSetAsPrimaryContactFragment = new SosSetAsPrimaryContactFragment();
            sosSetAsPrimaryContactFragment.setArguments(BundleKt.bundleOf(TuplesKt.to(SosSetAsPrimaryContactFragment.ARG_CONTACT, contact)));
            return sosSetAsPrimaryContactFragment;
        }
    }

    private final SosSetAsPrimaryContactViewModel getViewModel() {
        return (SosSetAsPrimaryContactViewModel) this.viewModel.getValue();
    }

    private final SosConnection getPrimaryContact() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return (SosConnection) arguments.getParcelable(ARG_CONTACT);
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setShouldOverrideOnBackPressed(true);
        setHasOptionsMenu(true);
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void onFragmentCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onFragmentCreated(view, savedInstanceState);
        bindIndicatorEvent(getViewModel());
        getViewModel().onArgumentReceived(getPrimaryContact());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void bindView() {
        MaterialButton btnSave = ((FragmentSosSetAsPrimaryContactBinding) getViewBinding()).btnSave;
        Intrinsics.checkNotNullExpressionValue(btnSave, "btnSave");
        ViewExt__ViewExtKt.singleClick$default(btnSave, false, new Function1() { // from class: com.piaggio.bike.ui.sos.setasprimary.SosSetAsPrimaryContactFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SosSetAsPrimaryContactFragment.bindView$lambda$0(this.f$0, (View) obj);
            }
        }, 1, null);
        TextInputEditText etPhoneNumber = ((FragmentSosSetAsPrimaryContactBinding) getViewBinding()).etPhoneNumber;
        Intrinsics.checkNotNullExpressionValue(etPhoneNumber, "etPhoneNumber");
        Flow flowOnEach = FlowKt.onEach(FlowKt.debounce(ViewExt.textChanges(etPhoneNumber), 250L), new C05292(null));
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        FlowKt.launchIn(FlowExtKt.flowWithLifecycle(flowOnEach, lifecycle, Lifecycle.State.CREATED), LifecycleOwnerKt.getLifecycleScope(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit bindView$lambda$0(SosSetAsPrimaryContactFragment sosSetAsPrimaryContactFragment, View it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        sosSetAsPrimaryContactFragment.getViewModel().action(new SosSetAsPrimaryContactViewModel.UiAction.SetAsPrimaryContact(String.valueOf(((FragmentSosSetAsPrimaryContactBinding) sosSetAsPrimaryContactFragment.getViewBinding()).etPhoneNumber.getText())));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.setasprimary.SosSetAsPrimaryContactFragment$bindView$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SosSetAsPrimaryContactFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.sos.setasprimary.SosSetAsPrimaryContactFragment$bindView$2", f = "SosSetAsPrimaryContactFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C05292 extends SuspendLambda implements Function2<CharSequence, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        C05292(Continuation<? super C05292> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C05292 c05292 = SosSetAsPrimaryContactFragment.this.new C05292(continuation);
            c05292.L$0 = obj;
            return c05292;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CharSequence charSequence, Continuation<? super Unit> continuation) {
            return ((C05292) create(charSequence, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CharSequence charSequence = (CharSequence) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String string = StringsKt.trim((CharSequence) String.valueOf(charSequence)).toString();
            if (string.length() > 0 && !Patterns.PHONE.matcher(string).matches()) {
                SosSetAsPrimaryContactFragment.access$getViewBinding(SosSetAsPrimaryContactFragment.this).layoutPhoneNumber.setError(SosSetAsPrimaryContactFragment.this.requireContext().getString(R.string.sos_add_contact_error_invalid_phone));
            } else {
                SosSetAsPrimaryContactFragment.access$getViewBinding(SosSetAsPrimaryContactFragment.this).layoutPhoneNumber.setError(null);
            }
            SosSetAsPrimaryContactFragment.this.onRequiredFieldsChanged();
            return Unit.INSTANCE;
        }
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void bindState() {
        final StateFlow<SosSetAsPrimaryContactViewModel.UiState> uiState = getViewModel().getUiState();
        SosSetAsPrimaryContactFragment sosSetAsPrimaryContactFragment = this;
        FlowKt.launchIn(FlowKt.onEach(FlowKt.distinctUntilChanged(new Flow<SosConnection>() { // from class: com.piaggio.bike.ui.sos.setasprimary.SosSetAsPrimaryContactFragment$bindState$$inlined$mapNotNull$1

            /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.setasprimary.SosSetAsPrimaryContactFragment$bindState$$inlined$mapNotNull$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.setasprimary.SosSetAsPrimaryContactFragment$bindState$$inlined$mapNotNull$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.sos.setasprimary.SosSetAsPrimaryContactFragment$bindState$$inlined$mapNotNull$1$2", f = "SosSetAsPrimaryContactFragment.kt", i = {0, 0, 0, 0, 0, 0}, l = {52}, m = "emit", n = {"value", "$completion", "value", "$this$mapNotNull_u24lambda_u246", "transformed", "$i$a$-unsafeTransform-FlowKt__TransformKt$mapNotNull$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0"}, v = 2)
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
                        SosConnection contact = ((SosSetAsPrimaryContactViewModel.UiState) obj).getContact();
                        if (contact != null) {
                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                            anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(contact);
                            anonymousClass1.I$0 = 0;
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(contact, anonymousClass1) == coroutine_suspended) {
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
            public Object collect(FlowCollector<? super SosConnection> flowCollector, Continuation continuation) {
                Object objCollect = uiState.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }), new AnonymousClass2(this)), LifecycleOwnerKt.getLifecycleScope(sosSetAsPrimaryContactFragment));
        final SharedFlow<SosSetAsPrimaryContactViewModel.UiDestination> uiDestination = getViewModel().getUiDestination();
        FlowKt.launchIn(FlowKt.onEach(new Flow<Object>() { // from class: com.piaggio.bike.ui.sos.setasprimary.SosSetAsPrimaryContactFragment$bindState$$inlined$filterIsInstance$1

            /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.setasprimary.SosSetAsPrimaryContactFragment$bindState$$inlined$filterIsInstance$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.setasprimary.SosSetAsPrimaryContactFragment$bindState$$inlined$filterIsInstance$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.sos.setasprimary.SosSetAsPrimaryContactFragment$bindState$$inlined$filterIsInstance$1$2", f = "SosSetAsPrimaryContactFragment.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof SosSetAsPrimaryContactViewModel.UiDestination.Back) {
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
        }, new AnonymousClass3(null)), LifecycleOwnerKt.getLifecycleScope(sosSetAsPrimaryContactFragment));
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.setasprimary.SosSetAsPrimaryContactFragment$bindState$2, reason: invalid class name */
    /* JADX INFO: compiled from: SosSetAsPrimaryContactFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass2 extends AdaptedFunctionReference implements Function2<SosConnection, Continuation<? super Unit>, Object>, SuspendFunction {
        AnonymousClass2(Object obj) {
            super(2, obj, SosSetAsPrimaryContactFragment.class, "showConnectionInfo", "showConnectionInfo(Lcom/piaggio/bike/ui/sos/model/SosConnection;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SosConnection sosConnection, Continuation<? super Unit> continuation) {
            return SosSetAsPrimaryContactFragment.bindState$showConnectionInfo((SosSetAsPrimaryContactFragment) this.receiver, sosConnection, continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object bindState$showConnectionInfo(SosSetAsPrimaryContactFragment sosSetAsPrimaryContactFragment, SosConnection sosConnection, Continuation continuation) {
        sosSetAsPrimaryContactFragment.showConnectionInfo(sosConnection);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.setasprimary.SosSetAsPrimaryContactFragment$bindState$3, reason: invalid class name */
    /* JADX INFO: compiled from: SosSetAsPrimaryContactFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/piaggio/bike/ui/sos/setasprimary/SosSetAsPrimaryContactViewModel$UiDestination$Back;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.sos.setasprimary.SosSetAsPrimaryContactFragment$bindState$3", f = "SosSetAsPrimaryContactFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass3 extends SuspendLambda implements Function2<SosSetAsPrimaryContactViewModel.UiDestination.Back, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SosSetAsPrimaryContactFragment.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SosSetAsPrimaryContactViewModel.UiDestination.Back back, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(back, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SosSetAsPrimaryContactFragment.this.requireActivity().getOnBackPressedDispatcher().onBackPressed();
            return Unit.INSTANCE;
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Deprecated(message = "Deprecated in Java")
    public boolean onOptionsItemSelected(MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() == 16908332) {
            requireActivity().getOnBackPressedDispatcher().onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showConnectionInfo(SosConnection connection) {
        ((FragmentSosSetAsPrimaryContactBinding) getViewBinding()).tvName.setText(connection.getRecipientName());
        ((FragmentSosSetAsPrimaryContactBinding) getViewBinding()).tvEmail.setText(connection.getRecipientEmail());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onRequiredFieldsChanged() {
        Editable text = ((FragmentSosSetAsPrimaryContactBinding) getViewBinding()).etPhoneNumber.getText();
        String strValueOf = String.valueOf(text != null ? StringsKt.trim(text) : null);
        ((FragmentSosSetAsPrimaryContactBinding) getViewBinding()).btnSave.setEnabled(strValueOf.length() > 0 && Patterns.PHONE.matcher(strValueOf).matches());
    }

    @Override // com.piaggio.bike.base.BaseFragment
    public void onBackPressedFragment() {
        FragmentActivity activity = getActivity();
        SosContactActivity sosContactActivity = activity instanceof SosContactActivity ? (SosContactActivity) activity : null;
        if (sosContactActivity != null) {
            ActivityExtensionKt.popFragment(sosContactActivity, R.id.sos_mainContainer, SosSetAsPrimaryContactFragment.class);
        }
    }
}
