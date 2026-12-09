package com.piaggio.bike.ui.home;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.viewbinding.ViewBinding;
import com.piaggio.bike.R;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.featureflag.NavigatorLicenseFeatureFlag;
import com.piaggio.bike.data.model.NavigatorLicense;
import com.piaggio.bike.data.vehicle.VehicleModel;
import com.piaggio.bike.database.AppDatabase;
import com.piaggio.bike.database.dao.ReminderWithVehicleDao;
import com.piaggio.bike.database.entities.Reminder;
import com.piaggio.bike.database.entities.ReminderWithVehicle;
import com.piaggio.bike.database.entities.User;
import com.piaggio.bike.database.entities.Vehicle;
import com.piaggio.bike.database.livedata.ReminderViewModel;
import com.piaggio.bike.databinding.FragmentHomeWidgetRemindersBinding;
import com.piaggio.bike.databinding.FragmentReminderListItemBinding;
import com.piaggio.bike.ui.navigator.detail.NavigatorLicenseDetailActivity;
import com.piaggio.bike.ui.navigator.main.NavigatorLicenseViewModel;
import com.piaggio.bike.ui.reminder.ReminderActivity;
import com.piaggio.bike.ui.reminder.adapters.Item;
import com.piaggio.bike.ui.reminder.detail.ReminderDetailActivity;
import com.piaggio.bike.utils.extension.LayoutInflateExtensionsKt;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.List;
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
import kotlin.math.MathKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: HomeReminderFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001c2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0014H\u0016J\b\u0010\u0016\u001a\u00020\u0014H\u0002J\u0010\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0010\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u0012H\u0002R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/piaggio/bike/ui/home/HomeReminderFragment;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentHomeWidgetRemindersBinding;", "<init>", "()V", "navigatorLicenseViewModel", "Lcom/piaggio/bike/ui/navigator/main/NavigatorLicenseViewModel;", "getNavigatorLicenseViewModel", "()Lcom/piaggio/bike/ui/navigator/main/NavigatorLicenseViewModel;", "navigatorLicenseViewModel$delegate", "Lkotlin/Lazy;", "reminderViewModel", "Lcom/piaggio/bike/database/livedata/ReminderViewModel;", "getReminderViewModel", "()Lcom/piaggio/bike/database/livedata/ReminderViewModel;", "reminderViewModel$delegate", "reminders", "", "Lcom/piaggio/bike/database/entities/ReminderWithVehicle;", "bindView", "", "bindState", "setupReminder", "setupReminderItems", "container", "Landroid/view/ViewGroup;", "onClickReminder", "item", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class HomeReminderFragment extends Hilt_HomeReminderFragment<FragmentHomeWidgetRemindersBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: navigatorLicenseViewModel$delegate, reason: from kotlin metadata */
    private final Lazy navigatorLicenseViewModel;

    /* JADX INFO: renamed from: reminderViewModel$delegate, reason: from kotlin metadata */
    private final Lazy reminderViewModel;
    private final List<ReminderWithVehicle> reminders;

    @JvmStatic
    public static final HomeReminderFragment newInstance() {
        return INSTANCE.newInstance();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ FragmentHomeWidgetRemindersBinding access$getViewBinding(HomeReminderFragment homeReminderFragment) {
        return (FragmentHomeWidgetRemindersBinding) homeReminderFragment.getViewBinding();
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.home.HomeReminderFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: HomeReminderFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentHomeWidgetRemindersBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentHomeWidgetRemindersBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentHomeWidgetRemindersBinding;", 0);
        }

        public final FragmentHomeWidgetRemindersBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentHomeWidgetRemindersBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentHomeWidgetRemindersBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public HomeReminderFragment() {
        super(AnonymousClass1.INSTANCE);
        final HomeReminderFragment homeReminderFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.piaggio.bike.ui.home.HomeReminderFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return homeReminderFragment;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.piaggio.bike.ui.home.HomeReminderFragment$special$$inlined$viewModels$default$2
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
        this.navigatorLicenseViewModel = FragmentViewModelLazyKt.createViewModelLazy(homeReminderFragment, Reflection.getOrCreateKotlinClass(NavigatorLicenseViewModel.class), new Function0<ViewModelStore>() { // from class: com.piaggio.bike.ui.home.HomeReminderFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return FragmentViewModelLazyKt.m178viewModels$lambda1(lazy).getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.piaggio.bike.ui.home.HomeReminderFragment$special$$inlined$viewModels$default$4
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
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.piaggio.bike.ui.home.HomeReminderFragment$special$$inlined$viewModels$default$5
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
                return (hasDefaultViewModelProviderFactory == null || (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory()) == null) ? homeReminderFragment.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
            }
        });
        final Function0<Fragment> function2 = new Function0<Fragment>() { // from class: com.piaggio.bike.ui.home.HomeReminderFragment$special$$inlined$viewModels$default$6
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return homeReminderFragment;
            }
        };
        final Lazy lazy2 = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.piaggio.bike.ui.home.HomeReminderFragment$special$$inlined$viewModels$default$7
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) function2.invoke();
            }
        });
        this.reminderViewModel = FragmentViewModelLazyKt.createViewModelLazy(homeReminderFragment, Reflection.getOrCreateKotlinClass(ReminderViewModel.class), new Function0<ViewModelStore>() { // from class: com.piaggio.bike.ui.home.HomeReminderFragment$special$$inlined$viewModels$default$8
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return FragmentViewModelLazyKt.m178viewModels$lambda1(lazy2).getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.piaggio.bike.ui.home.HomeReminderFragment$special$$inlined$viewModels$default$9
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function3 = function1;
                if (function3 != null && (creationExtras = (CreationExtras) function3.invoke()) != null) {
                    return creationExtras;
                }
                ViewModelStoreOwner viewModelStoreOwnerM178viewModels$lambda1 = FragmentViewModelLazyKt.m178viewModels$lambda1(lazy2);
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM178viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM178viewModels$lambda1 : null;
                return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.piaggio.bike.ui.home.HomeReminderFragment$special$$inlined$viewModels$default$10
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory;
                ViewModelStoreOwner viewModelStoreOwnerM178viewModels$lambda1 = FragmentViewModelLazyKt.m178viewModels$lambda1(lazy2);
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM178viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM178viewModels$lambda1 : null;
                return (hasDefaultViewModelProviderFactory == null || (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory()) == null) ? homeReminderFragment.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
            }
        });
        this.reminders = new ArrayList();
    }

    private final NavigatorLicenseViewModel getNavigatorLicenseViewModel() {
        return (NavigatorLicenseViewModel) this.navigatorLicenseViewModel.getValue();
    }

    private final ReminderViewModel getReminderViewModel() {
        return (ReminderViewModel) this.reminderViewModel.getValue();
    }

    /* JADX INFO: compiled from: HomeReminderFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/piaggio/bike/ui/home/HomeReminderFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/piaggio/bike/ui/home/HomeReminderFragment;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final HomeReminderFragment newInstance() {
            return new HomeReminderFragment();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void bindView() {
        ((FragmentHomeWidgetRemindersBinding) getViewBinding()).reminderAllArrow.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.home.HomeReminderFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HomeReminderFragment.bindView$lambda$0(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindView$lambda$0(HomeReminderFragment homeReminderFragment, View view) {
        ReminderActivity.Companion companion = ReminderActivity.INSTANCE;
        Context contextRequireContext = homeReminderFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        companion.start(contextRequireContext);
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void bindState() {
        super.bindState();
        if (DataManager.INSTANCE.isChineseUser() || !NavigatorLicenseFeatureFlag.INSTANCE.getInstance().isEnabled()) {
            setupReminder();
        } else {
            final StateFlow<NavigatorLicenseViewModel.UiState> uiState = getNavigatorLicenseViewModel().getUiState();
            FlowKt.launchIn(FlowKt.onEach(FlowKt.distinctUntilChanged(new Flow<NavigatorLicense>() { // from class: com.piaggio.bike.ui.home.HomeReminderFragment$bindState$$inlined$mapNotNull$1

                /* JADX INFO: renamed from: com.piaggio.bike.ui.home.HomeReminderFragment$bindState$$inlined$mapNotNull$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: Emitters.kt */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                public static final class AnonymousClass2<T> implements FlowCollector {
                    final /* synthetic */ FlowCollector $this_unsafeFlow;

                    /* JADX INFO: renamed from: com.piaggio.bike.ui.home.HomeReminderFragment$bindState$$inlined$mapNotNull$1$2$1, reason: invalid class name */
                    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                    @DebugMetadata(c = "com.piaggio.bike.ui.home.HomeReminderFragment$bindState$$inlined$mapNotNull$1$2", f = "HomeReminderFragment.kt", i = {0, 0, 0, 0, 0, 0}, l = {52}, m = "emit", n = {"value", "$completion", "value", "$this$mapNotNull_u24lambda_u246", "transformed", "$i$a$-unsafeTransform-FlowKt__TransformKt$mapNotNull$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0"}, v = 2)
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

                @Override // kotlinx.coroutines.flow.Flow
                public Object collect(FlowCollector<? super NavigatorLicense> flowCollector, Continuation continuation) {
                    Object objCollect = uiState.collect(new AnonymousClass2(flowCollector), continuation);
                    return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                }
            }), new AnonymousClass2(null)), LifecycleOwnerKt.getLifecycleScope(this));
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.home.HomeReminderFragment$bindState$2, reason: invalid class name */
    /* JADX INFO: compiled from: HomeReminderFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/piaggio/bike/data/model/NavigatorLicense;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.home.HomeReminderFragment$bindState$2", f = "HomeReminderFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<NavigatorLicense, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HomeReminderFragment.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(NavigatorLicense navigatorLicense, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(navigatorLicense, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                HomeReminderFragment.this.setupReminder();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setupReminder() {
        ReminderViewModel reminderViewModel = getReminderViewModel();
        ReminderWithVehicleDao reminderWithVehicleDaoReminderWithVehicle = AppDatabase.INSTANCE.getINSTANCE().reminderWithVehicle();
        User currentUser = DataManager.INSTANCE.getCurrentUser();
        final Flow<List<ReminderWithVehicle>> remindersFlow = reminderViewModel.getRemindersFlow(reminderWithVehicleDaoReminderWithVehicle, currentUser != null ? currentUser.getId() : null);
        FlowKt.launchIn(FlowKt.onEach(FlowKt.distinctUntilChanged(new Flow<List<? extends ReminderWithVehicle>>() { // from class: com.piaggio.bike.ui.home.HomeReminderFragment$setupReminder$$inlined$mapNotNull$1

            /* JADX INFO: renamed from: com.piaggio.bike.ui.home.HomeReminderFragment$setupReminder$$inlined$mapNotNull$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.home.HomeReminderFragment$setupReminder$$inlined$mapNotNull$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.home.HomeReminderFragment$setupReminder$$inlined$mapNotNull$1$2", f = "HomeReminderFragment.kt", i = {0, 0, 0, 0, 0, 0}, l = {52}, m = "emit", n = {"value", "$completion", "value", "$this$mapNotNull_u24lambda_u246", "transformed", "$i$a$-unsafeTransform-FlowKt__TransformKt$mapNotNull$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0"}, v = 2)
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
                        List list = (List) obj;
                        if (list != null) {
                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                            anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(list);
                            anonymousClass1.I$0 = 0;
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(list, anonymousClass1) == coroutine_suspended) {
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
            public Object collect(FlowCollector<? super List<? extends ReminderWithVehicle>> flowCollector, Continuation continuation) {
                Object objCollect = remindersFlow.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }), new C04802(null)), LifecycleOwnerKt.getLifecycleScope(this));
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.home.HomeReminderFragment$setupReminder$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HomeReminderFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "data", "", "Lcom/piaggio/bike/database/entities/ReminderWithVehicle;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.home.HomeReminderFragment$setupReminder$2", f = "HomeReminderFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C04802 extends SuspendLambda implements Function2<List<? extends ReminderWithVehicle>, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        C04802(Continuation<? super C04802> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04802 c04802 = HomeReminderFragment.this.new C04802(continuation);
            c04802.L$0 = obj;
            return c04802;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(List<? extends ReminderWithVehicle> list, Continuation<? super Unit> continuation) {
            return invoke2((List<ReminderWithVehicle>) list, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(List<ReminderWithVehicle> list, Continuation<? super Unit> continuation) {
            return ((C04802) create(list, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List list = (List) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            TextView tvEmptyReminder = HomeReminderFragment.access$getViewBinding(HomeReminderFragment.this).tvEmptyReminder;
            Intrinsics.checkNotNullExpressionValue(tvEmptyReminder, "tvEmptyReminder");
            tvEmptyReminder.setVisibility(list.isEmpty() ? 0 : 8);
            if (!Intrinsics.areEqual(list, HomeReminderFragment.this.reminders)) {
                HomeReminderFragment.this.reminders.clear();
                HomeReminderFragment.this.reminders.addAll(list);
                HomeReminderFragment homeReminderFragment = HomeReminderFragment.this;
                LinearLayout remindersContainer = HomeReminderFragment.access$getViewBinding(homeReminderFragment).remindersContainer;
                Intrinsics.checkNotNullExpressionValue(remindersContainer, "remindersContainer");
                homeReminderFragment.setupReminderItems(remindersContainer);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setupReminderItems(ViewGroup container) {
        container.removeAllViews();
        int i = 0;
        for (final ReminderWithVehicle reminderWithVehicle : this.reminders) {
            if (!reminderWithVehicle.getReminder().getDone()) {
                Item item = new Item(reminderWithVehicle.getReminder(), reminderWithVehicle.getVehicleName());
                ViewBinding viewBindingInflate = LayoutInflateExtensionsKt.inflate(container, HomeReminderFragment$setupReminderItems$itemBinding$1.INSTANCE);
                FragmentReminderListItemBinding fragmentReminderListItemBinding = (FragmentReminderListItemBinding) viewBindingInflate;
                fragmentReminderListItemBinding.reminderIcon.setImageResource(item.getIconResId());
                TextView textView = fragmentReminderListItemBinding.reminderTitle;
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                textView.setText(item.getItemTitle(contextRequireContext));
                TextView textView2 = fragmentReminderListItemBinding.reminderDescription;
                Context contextRequireContext2 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                textView2.setText(item.getItemDescription(contextRequireContext2));
                ImageView imageView = fragmentReminderListItemBinding.reminderStatusIcon;
                Context contextRequireContext3 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
                imageView.setColorFilter(item.getItemStatusIconColor(contextRequireContext3), PorterDuff.Mode.SRC_IN);
                ImageView reminderStatusIcon = fragmentReminderListItemBinding.reminderStatusIcon;
                Intrinsics.checkNotNullExpressionValue(reminderStatusIcon, "reminderStatusIcon");
                reminderStatusIcon.setVisibility(item.getItemStatusIconVisible() ? 0 : 8);
                fragmentReminderListItemBinding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.home.HomeReminderFragment$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f$0.onClickReminder(reminderWithVehicle);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(viewBindingInflate, "apply(...)");
                container.addView(fragmentReminderListItemBinding.getRoot());
                i++;
                if (i == 4) {
                    break;
                }
            }
        }
        if (i < 4) {
            Vehicle associatedVehicle = DataManager.INSTANCE.getAssociatedVehicle();
            VehicleModel associatedVehicleModel = DataManager.INSTANCE.getAssociatedVehicleModel();
            if (associatedVehicle == null || associatedVehicleModel == null || !associatedVehicleModel.getTotalMileageFromOdometer()) {
                return;
            }
            Double kilometersToNextService = DataManager.INSTANCE.getVehicleDataManager().getKilometersToNextService(associatedVehicle, associatedVehicleModel);
            double dDistanceFromMetricToCurrentUnit = DataManager.INSTANCE.getVehicleDataManager().distanceFromMetricToCurrentUnit(kilometersToNextService != null ? kilometersToNextService.doubleValue() : 0.0d);
            ViewBinding viewBindingInflate2 = LayoutInflateExtensionsKt.inflate(container, HomeReminderFragment$setupReminderItems$itemBinding$3.INSTANCE);
            Intrinsics.checkNotNullExpressionValue(viewBindingInflate2, "inflate(...)");
            FragmentReminderListItemBinding fragmentReminderListItemBinding2 = (FragmentReminderListItemBinding) viewBindingInflate2;
            fragmentReminderListItemBinding2.reminderIcon.setImageResource(R.drawable.ic_maintenance);
            fragmentReminderListItemBinding2.reminderTitle.setText(getString(R.string.reminder_service_title));
            TextView textView3 = fragmentReminderListItemBinding2.reminderDescription;
            String name = associatedVehicle.getName();
            if (name == null) {
                name = "";
            }
            textView3.setText(name);
            if (dDistanceFromMetricToCurrentUnit > 0.0d) {
                fragmentReminderListItemBinding2.reminderDueDescription.setText("-" + MathKt.roundToInt(dDistanceFromMetricToCurrentUnit) + " " + DataManager.INSTANCE.getVehicleDataManager().getDistanceUnit().getSymbol());
                fragmentReminderListItemBinding2.reminderStatusIcon.setVisibility(8);
            } else {
                fragmentReminderListItemBinding2.reminderDueDescription.setText("0 " + DataManager.INSTANCE.getVehicleDataManager().getDistanceUnit().getSymbol());
                fragmentReminderListItemBinding2.reminderStatusIcon.setVisibility(0);
                fragmentReminderListItemBinding2.reminderStatusIcon.setColorFilter(ContextCompat.getColor(requireContext(), R.color.reminer_item_status_expired), PorterDuff.Mode.SRC_IN);
            }
            fragmentReminderListItemBinding2.reminderArrowIcon.setVisibility(8);
            fragmentReminderListItemBinding2.getRoot().setClickable(false);
            container.addView(fragmentReminderListItemBinding2.getRoot());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onClickReminder(ReminderWithVehicle item) {
        if (item.getReminder().getType() == Reminder.Type.NAVIGATOR_LICENSE) {
            NavigatorLicenseDetailActivity.INSTANCE.start(getContext());
            return;
        }
        ReminderDetailActivity.Companion companion = ReminderDetailActivity.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        companion.start(contextRequireContext, item.getReminder());
    }
}
