package com.piaggio.bike.ui.navigator.main;

import androidx.lifecycle.ViewModelKt;
import com.piaggio.bike.base.BaseViewModel;
import com.piaggio.bike.base.IndicatorState;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.events.NavigatorVehicleConnect;
import com.piaggio.bike.data.featureflag.NavigatorLicenseFeatureFlag;
import com.piaggio.bike.data.manager.NavigatorLicenseManager;
import com.piaggio.bike.data.model.NavigatorLicense;
import com.piaggio.bike.data.remote.entity.exception.NavigatorLicenseNotFoundException;
import com.piaggio.bike.database.entities.User;
import com.piaggio.bike.database.entities.Vehicle;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import javax.inject.Inject;
import kotlin.Metadata;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.greenrobot.eventbus.EventBus;
import timber.log.Timber;

/* JADX INFO: compiled from: NavigatorLicenseViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0003$%&B\u001b\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\b\u0010\u001d\u001a\u00020\u001eH\u0002J\u0016\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u00192\u0006\u0010\u001b\u001a\u00020!H\u0002J\u0016\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00110\u00192\u0006\u0010\u001b\u001a\u00020#H\u0002J\u000e\u0010\u001b\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/piaggio/bike/ui/navigator/main/NavigatorLicenseViewModel;", "Lcom/piaggio/bike/base/BaseViewModel;", "navigatorLicenseManager", "Lcom/piaggio/bike/data/manager/NavigatorLicenseManager;", "ioDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "<init>", "(Lcom/piaggio/bike/data/manager/NavigatorLicenseManager;Lkotlinx/coroutines/CoroutineDispatcher;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/piaggio/bike/ui/navigator/main/NavigatorLicenseViewModel$UiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "_uiDestination", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/piaggio/bike/ui/navigator/main/NavigatorLicenseViewModel$UiDestination;", "uiDestination", "Lkotlinx/coroutines/flow/SharedFlow;", "getUiDestination", "()Lkotlinx/coroutines/flow/SharedFlow;", "actionSharedFlow", "Lcom/piaggio/bike/ui/navigator/main/NavigatorLicenseViewModel$UiAction;", "handleClickNavigatorSettingAction", "Lkotlinx/coroutines/flow/Flow;", "Lcom/piaggio/bike/ui/navigator/main/NavigatorLicenseViewModel$UiDestination$NavigatorSetting;", "action", "Lcom/piaggio/bike/ui/navigator/main/NavigatorLicenseViewModel$UiAction$ClickNavigatorSetting;", "observeNavigatorLicense", "", "handleGetNavigatorLicenseAction", "Lcom/piaggio/bike/data/model/NavigatorLicense;", "Lcom/piaggio/bike/ui/navigator/main/NavigatorLicenseViewModel$UiAction$GetNavigatorLicense;", "handleGetNavigatorLicenseActionAndRedirect", "Lcom/piaggio/bike/ui/navigator/main/NavigatorLicenseViewModel$UiAction$GetNavigatorLicenseAndRedirect;", "UiState", "UiAction", "UiDestination", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NavigatorLicenseViewModel extends BaseViewModel {
    private final MutableSharedFlow<UiDestination> _uiDestination;
    private final MutableStateFlow<UiState> _uiState;
    private final MutableSharedFlow<UiAction> actionSharedFlow;
    private final CoroutineDispatcher ioDispatcher;
    private final NavigatorLicenseManager navigatorLicenseManager;
    private final SharedFlow<UiDestination> uiDestination;
    private final StateFlow<UiState> uiState;

    /* JADX WARN: Multi-variable type inference failed */
    @Inject
    public NavigatorLicenseViewModel(NavigatorLicenseManager navigatorLicenseManager, CoroutineDispatcher ioDispatcher) {
        Intrinsics.checkNotNullParameter(navigatorLicenseManager, "navigatorLicenseManager");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        this.navigatorLicenseManager = navigatorLicenseManager;
        this.ioDispatcher = ioDispatcher;
        MutableStateFlow<UiState> MutableStateFlow = StateFlowKt.MutableStateFlow(new UiState(null, 1, 0 == true ? 1 : 0));
        this._uiState = MutableStateFlow;
        this.uiState = FlowKt.asStateFlow(MutableStateFlow);
        MutableSharedFlow<UiDestination> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 1, BufferOverflow.DROP_OLDEST, 1, null);
        this._uiDestination = mutableSharedFlowMutableSharedFlow$default;
        this.uiDestination = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default);
        MutableSharedFlow<UiAction> mutableSharedFlowMutableSharedFlow$default2 = SharedFlowKt.MutableSharedFlow$default(0, 1, BufferOverflow.DROP_OLDEST, 1, null);
        this.actionSharedFlow = mutableSharedFlowMutableSharedFlow$default2;
        observeNavigatorLicense();
        final MutableSharedFlow<UiAction> mutableSharedFlow = mutableSharedFlowMutableSharedFlow$default2;
        NavigatorLicenseViewModel navigatorLicenseViewModel = this;
        FlowKt.launchIn(FlowKt.transformLatest(new Flow<Object>() { // from class: com.piaggio.bike.ui.navigator.main.NavigatorLicenseViewModel$special$$inlined$filterIsInstance$1

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.NavigatorLicenseViewModel$special$$inlined$filterIsInstance$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.NavigatorLicenseViewModel$special$$inlined$filterIsInstance$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.main.NavigatorLicenseViewModel$special$$inlined$filterIsInstance$1$2", f = "NavigatorLicenseViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof NavigatorLicenseViewModel.UiAction.GetNavigatorLicense) {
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
                Object objCollect = mutableSharedFlow.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, new NavigatorLicenseViewModel$special$$inlined$flatMapLatest$1(null, this)), ViewModelKt.getViewModelScope(navigatorLicenseViewModel));
        final MutableSharedFlow<UiAction> mutableSharedFlow2 = mutableSharedFlowMutableSharedFlow$default2;
        FlowKt.launchIn(FlowKt.onEach(FlowKt.transformLatest(new Flow<Object>() { // from class: com.piaggio.bike.ui.navigator.main.NavigatorLicenseViewModel$special$$inlined$filterIsInstance$2

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.NavigatorLicenseViewModel$special$$inlined$filterIsInstance$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.NavigatorLicenseViewModel$special$$inlined$filterIsInstance$2$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.main.NavigatorLicenseViewModel$special$$inlined$filterIsInstance$2$2", f = "NavigatorLicenseViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof NavigatorLicenseViewModel.UiAction.GetNavigatorLicenseAndRedirect) {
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
                Object objCollect = mutableSharedFlow2.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, new NavigatorLicenseViewModel$special$$inlined$flatMapLatest$2(null, this)), new AnonymousClass3(mutableSharedFlowMutableSharedFlow$default)), ViewModelKt.getViewModelScope(navigatorLicenseViewModel));
        final MutableSharedFlow<UiAction> mutableSharedFlow3 = mutableSharedFlowMutableSharedFlow$default2;
        FlowKt.launchIn(FlowKt.onEach(FlowKt.transformLatest(new Flow<Object>() { // from class: com.piaggio.bike.ui.navigator.main.NavigatorLicenseViewModel$special$$inlined$filterIsInstance$3

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.NavigatorLicenseViewModel$special$$inlined$filterIsInstance$3$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.NavigatorLicenseViewModel$special$$inlined$filterIsInstance$3$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.main.NavigatorLicenseViewModel$special$$inlined$filterIsInstance$3$2", f = "NavigatorLicenseViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof NavigatorLicenseViewModel.UiAction.ClickNavigatorSetting) {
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
                Object objCollect = mutableSharedFlow3.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, new NavigatorLicenseViewModel$special$$inlined$flatMapLatest$3(null, this)), new AnonymousClass5(mutableSharedFlowMutableSharedFlow$default)), ViewModelKt.getViewModelScope(navigatorLicenseViewModel));
    }

    public final StateFlow<UiState> getUiState() {
        return this.uiState;
    }

    public final SharedFlow<UiDestination> getUiDestination() {
        return this.uiDestination;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.NavigatorLicenseViewModel$3, reason: invalid class name */
    /* JADX INFO: compiled from: NavigatorLicenseViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass3 extends AdaptedFunctionReference implements Function2<UiDestination, Continuation<? super Unit>, Object>, SuspendFunction {
        AnonymousClass3(Object obj) {
            super(2, obj, MutableSharedFlow.class, "tryEmit", "tryEmit(Ljava/lang/Object;)Z", 12);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(UiDestination uiDestination, Continuation<? super Unit> continuation) {
            return NavigatorLicenseViewModel._init_$tryEmit((MutableSharedFlow) this.receiver, uiDestination, continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object _init_$tryEmit(MutableSharedFlow mutableSharedFlow, UiDestination uiDestination, Continuation continuation) {
        mutableSharedFlow.tryEmit(uiDestination);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.NavigatorLicenseViewModel$5, reason: invalid class name */
    /* JADX INFO: compiled from: NavigatorLicenseViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass5 extends AdaptedFunctionReference implements Function2<UiDestination, Continuation<? super Unit>, Object>, SuspendFunction {
        AnonymousClass5(Object obj) {
            super(2, obj, MutableSharedFlow.class, "tryEmit", "tryEmit(Ljava/lang/Object;)Z", 12);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(UiDestination uiDestination, Continuation<? super Unit> continuation) {
            return NavigatorLicenseViewModel._init_$tryEmit$0((MutableSharedFlow) this.receiver, uiDestination, continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object _init_$tryEmit$0(MutableSharedFlow mutableSharedFlow, UiDestination uiDestination, Continuation continuation) {
        mutableSharedFlow.tryEmit(uiDestination);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Flow<UiDestination.NavigatorSetting> handleClickNavigatorSettingAction(UiAction.ClickNavigatorSetting action) {
        final Flow flowFlowOf = FlowKt.flowOf(this._uiState.getValue().getNavigatorLicense());
        return new Flow<UiDestination.NavigatorSetting>() { // from class: com.piaggio.bike.ui.navigator.main.NavigatorLicenseViewModel$handleClickNavigatorSettingAction$$inlined$map$1

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.NavigatorLicenseViewModel$handleClickNavigatorSettingAction$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.NavigatorLicenseViewModel$handleClickNavigatorSettingAction$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.main.NavigatorLicenseViewModel$handleClickNavigatorSettingAction$$inlined$map$1$2", f = "NavigatorLicenseViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        NavigatorLicenseViewModel.UiDestination.NavigatorSetting navigatorSetting = new NavigatorLicenseViewModel.UiDestination.NavigatorSetting((NavigatorLicense) obj);
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(navigatorSetting, anonymousClass1) == coroutine_suspended) {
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
            public Object collect(FlowCollector<? super NavigatorLicenseViewModel.UiDestination.NavigatorSetting> flowCollector, Continuation continuation) {
                Object objCollect = flowFlowOf.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
    }

    private final void observeNavigatorLicense() {
        String vid = NavigatorLicenseFeatureFlag.INSTANCE.getInstance().getVid();
        if (vid == null) {
            return;
        }
        FlowKt.launchIn(FlowKt.onEach(this.navigatorLicenseManager.getNavigatorLicenseObserver(vid), new AnonymousClass1(null)), ViewModelKt.getViewModelScope(this));
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.NavigatorLicenseViewModel$observeNavigatorLicense$1, reason: invalid class name */
    /* JADX INFO: compiled from: NavigatorLicenseViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "navigatorLicense", "Lcom/piaggio/bike/data/model/NavigatorLicense;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.main.NavigatorLicenseViewModel$observeNavigatorLicense$1", f = "NavigatorLicenseViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<NavigatorLicense, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = NavigatorLicenseViewModel.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(NavigatorLicense navigatorLicense, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(navigatorLicense, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            NavigatorLicense navigatorLicense = (NavigatorLicense) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                NavigatorLicenseViewModel.this._uiState.setValue(((UiState) NavigatorLicenseViewModel.this._uiState.getValue()).copy(navigatorLicense));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Flow<NavigatorLicense> handleGetNavigatorLicenseAction(UiAction.GetNavigatorLicense action) {
        String id;
        if (!NavigatorLicenseFeatureFlag.INSTANCE.getInstance().isEnabled()) {
            return FlowKt.emptyFlow();
        }
        User currentUser = DataManager.INSTANCE.getCurrentUser();
        if (currentUser == null || (id = currentUser.getId()) == null) {
            return FlowKt.emptyFlow();
        }
        String vid = NavigatorLicenseFeatureFlag.INSTANCE.getInstance().getVid();
        if (vid == null) {
            return FlowKt.emptyFlow();
        }
        boolean zBooleanValue = ((Boolean) BuildersKt.runBlocking(Dispatchers.getIO(), new NavigatorLicenseViewModel$handleGetNavigatorLicenseAction$hasPendingLicense$1(this, vid, id, null))).booleanValue();
        if (!NavigatorLicenseFeatureFlag.INSTANCE.getInstance().isDashboardSupported() && !action.getForceToFetchLicense() && !zBooleanValue) {
            return FlowKt.emptyFlow();
        }
        return transformLoading(FlowKt.flowOn(FlowKt.transformLatest(FlowKt.filterNotNull(FlowKt.flowOf(action.getBrand())), new NavigatorLicenseViewModel$handleGetNavigatorLicenseAction$$inlined$flatMapLatest$1(null, this, vid, id)), this.ioDispatcher), new C05053(null));
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.NavigatorLicenseViewModel$handleGetNavigatorLicenseAction$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NavigatorLicenseViewModel.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/piaggio/bike/data/model/NavigatorLicense;", "throwable", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.main.NavigatorLicenseViewModel$handleGetNavigatorLicenseAction$3", f = "NavigatorLicenseViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C05053 extends SuspendLambda implements Function3<FlowCollector<? super NavigatorLicense>, Throwable, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        C05053(Continuation<? super C05053> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector<? super NavigatorLicense> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            C05053 c05053 = NavigatorLicenseViewModel.this.new C05053(continuation);
            c05053.L$0 = th;
            return c05053.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Throwable th = (Throwable) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Timber.INSTANCE.e(th);
            if (!(th instanceof NavigatorLicenseNotFoundException)) {
                Boxing.boxBoolean(NavigatorLicenseViewModel.this.get_indicatorEvent().tryEmit(new IndicatorState.Error(th)));
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Flow<UiDestination> handleGetNavigatorLicenseActionAndRedirect(UiAction.GetNavigatorLicenseAndRedirect action) {
        String id;
        String brand;
        Timber.INSTANCE.d("[ST] Handle get license and redirect", new Object[0]);
        User currentUser = DataManager.INSTANCE.getCurrentUser();
        if (currentUser == null || (id = currentUser.getId()) == null) {
            return FlowKt.emptyFlow();
        }
        String vid = NavigatorLicenseFeatureFlag.INSTANCE.getInstance().getVid();
        if (vid != null && (brand = action.getBrand()) != null) {
            final Flow<NavigatorLicense> navigatorLicense = this.navigatorLicenseManager.getNavigatorLicense(vid, id, brand);
            return transformLoading(FlowKt.flowOn(FlowKt.filterNotNull(new Flow<UiDestination.NavigatorLicenseDetail>() { // from class: com.piaggio.bike.ui.navigator.main.NavigatorLicenseViewModel$handleGetNavigatorLicenseActionAndRedirect$$inlined$map$1
                @Override // kotlinx.coroutines.flow.Flow
                public Object collect(FlowCollector<? super NavigatorLicenseViewModel.UiDestination.NavigatorLicenseDetail> flowCollector, Continuation continuation) {
                    Object objCollect = navigatorLicense.collect(new AnonymousClass2(flowCollector), continuation);
                    return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.NavigatorLicenseViewModel$handleGetNavigatorLicenseActionAndRedirect$$inlined$map$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: Emitters.kt */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                public static final class AnonymousClass2<T> implements FlowCollector {
                    final /* synthetic */ FlowCollector $this_unsafeFlow;

                    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.NavigatorLicenseViewModel$handleGetNavigatorLicenseActionAndRedirect$$inlined$map$1$2$1, reason: invalid class name */
                    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.main.NavigatorLicenseViewModel$handleGetNavigatorLicenseActionAndRedirect$$inlined$map$1$2", f = "NavigatorLicenseViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        NavigatorLicenseViewModel.UiDestination.NavigatorLicenseDetail navigatorLicenseDetail;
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
                            NavigatorLicense navigatorLicense = (NavigatorLicense) obj;
                            if (navigatorLicense.isNotFound() || navigatorLicense.isExpired()) {
                                Timber.INSTANCE.d("[ST] Need to go to license", new Object[0]);
                                navigatorLicenseDetail = NavigatorLicenseViewModel.UiDestination.NavigatorLicenseDetail.INSTANCE;
                            } else {
                                Timber.INSTANCE.d("[ST] Have a valid license", new Object[0]);
                                if (navigatorLicense.isActive() && DataManager.INSTANCE.getAppStatus() == DataManager.AppStatus.VEHICLE_CONNECTED) {
                                    Timber.INSTANCE.d("[ST] Turn on speed limit tracking", new Object[0]);
                                    Timber.INSTANCE.d("[ST] associated vehicle: " + DataManager.INSTANCE.getAssociatedVehicleModel(), new Object[0]);
                                    Vehicle associatedVehicle = DataManager.INSTANCE.getAssociatedVehicle();
                                    if (associatedVehicle != null ? Intrinsics.areEqual(associatedVehicle.getHasNavigator(), Boxing.boxBoolean(true)) : false) {
                                        EventBus.getDefault().post(NavigatorVehicleConnect.INSTANCE);
                                    }
                                }
                                navigatorLicenseDetail = null;
                            }
                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                            anonymousClass1.I$0 = 0;
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(navigatorLicenseDetail, anonymousClass1) == coroutine_suspended) {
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
            }), this.ioDispatcher), new C05063(null));
        }
        return FlowKt.emptyFlow();
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.NavigatorLicenseViewModel$handleGetNavigatorLicenseActionAndRedirect$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NavigatorLicenseViewModel.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/piaggio/bike/ui/navigator/main/NavigatorLicenseViewModel$UiDestination$NavigatorLicenseDetail;", "throwable", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.main.NavigatorLicenseViewModel$handleGetNavigatorLicenseActionAndRedirect$3", f = "NavigatorLicenseViewModel.kt", i = {0, 0}, l = {158}, m = "invokeSuspend", n = {"$this$transformLoading", "throwable"}, nl = {160}, s = {"L$0", "L$1"}, v = 2)
    static final class C05063 extends SuspendLambda implements Function3<FlowCollector<? super UiDestination.NavigatorLicenseDetail>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        C05063(Continuation<? super C05063> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector<? super UiDestination.NavigatorLicenseDetail> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            C05063 c05063 = NavigatorLicenseViewModel.this.new C05063(continuation);
            c05063.L$0 = flowCollector;
            c05063.L$1 = th;
            return c05063.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Throwable th = (Throwable) this.L$1;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Timber.INSTANCE.e(th);
                if (!(th instanceof NavigatorLicenseNotFoundException)) {
                    Boxing.boxBoolean(NavigatorLicenseViewModel.this.get_indicatorEvent().tryEmit(new IndicatorState.Error(th)));
                } else {
                    Timber.INSTANCE.d("Need to go to license", new Object[0]);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(th);
                    this.label = 1;
                    if (flowCollector.emit(UiDestination.NavigatorLicenseDetail.INSTANCE, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public final void action(UiAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.actionSharedFlow.tryEmit(action);
    }

    /* JADX INFO: compiled from: NavigatorLicenseViewModel.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/piaggio/bike/ui/navigator/main/NavigatorLicenseViewModel$UiState;", "", "navigatorLicense", "Lcom/piaggio/bike/data/model/NavigatorLicense;", "<init>", "(Lcom/piaggio/bike/data/model/NavigatorLicense;)V", "getNavigatorLicense", "()Lcom/piaggio/bike/data/model/NavigatorLicense;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UiState {
        private final NavigatorLicense navigatorLicense;

        /* JADX WARN: Multi-variable type inference failed */
        public UiState() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ UiState copy$default(UiState uiState, NavigatorLicense navigatorLicense, int i, Object obj) {
            if ((i & 1) != 0) {
                navigatorLicense = uiState.navigatorLicense;
            }
            return uiState.copy(navigatorLicense);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final NavigatorLicense getNavigatorLicense() {
            return this.navigatorLicense;
        }

        public final UiState copy(NavigatorLicense navigatorLicense) {
            return new UiState(navigatorLicense);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UiState) && Intrinsics.areEqual(this.navigatorLicense, ((UiState) other).navigatorLicense);
        }

        public int hashCode() {
            NavigatorLicense navigatorLicense = this.navigatorLicense;
            if (navigatorLicense == null) {
                return 0;
            }
            return navigatorLicense.hashCode();
        }

        public String toString() {
            return "UiState(navigatorLicense=" + this.navigatorLicense + Constants.CLOSER;
        }

        public UiState(NavigatorLicense navigatorLicense) {
            this.navigatorLicense = navigatorLicense;
        }

        public /* synthetic */ UiState(NavigatorLicense navigatorLicense, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : navigatorLicense);
        }

        public final NavigatorLicense getNavigatorLicense() {
            return this.navigatorLicense;
        }
    }

    /* JADX INFO: compiled from: NavigatorLicenseViewModel.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/piaggio/bike/ui/navigator/main/NavigatorLicenseViewModel$UiAction;", "", "<init>", "()V", "GetNavigatorLicense", "GetNavigatorLicenseAndRedirect", "ClickNavigatorSetting", "Lcom/piaggio/bike/ui/navigator/main/NavigatorLicenseViewModel$UiAction$ClickNavigatorSetting;", "Lcom/piaggio/bike/ui/navigator/main/NavigatorLicenseViewModel$UiAction$GetNavigatorLicense;", "Lcom/piaggio/bike/ui/navigator/main/NavigatorLicenseViewModel$UiAction$GetNavigatorLicenseAndRedirect;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class UiAction {
        public /* synthetic */ UiAction(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: NavigatorLicenseViewModel.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/piaggio/bike/ui/navigator/main/NavigatorLicenseViewModel$UiAction$GetNavigatorLicense;", "Lcom/piaggio/bike/ui/navigator/main/NavigatorLicenseViewModel$UiAction;", "brand", "", "forceToFetchLicense", "", "<init>", "(Ljava/lang/String;Z)V", "getBrand", "()Ljava/lang/String;", "getForceToFetchLicense", "()Z", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class GetNavigatorLicense extends UiAction {
            private final String brand;
            private final boolean forceToFetchLicense;

            public GetNavigatorLicense(String str, boolean z) {
                super(null);
                this.brand = str;
                this.forceToFetchLicense = z;
            }

            public /* synthetic */ GetNavigatorLicense(String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i & 2) != 0 ? false : z);
            }

            public final String getBrand() {
                return this.brand;
            }

            public final boolean getForceToFetchLicense() {
                return this.forceToFetchLicense;
            }
        }

        private UiAction() {
        }

        /* JADX INFO: compiled from: NavigatorLicenseViewModel.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/ui/navigator/main/NavigatorLicenseViewModel$UiAction$GetNavigatorLicenseAndRedirect;", "Lcom/piaggio/bike/ui/navigator/main/NavigatorLicenseViewModel$UiAction;", "brand", "", "<init>", "(Ljava/lang/String;)V", "getBrand", "()Ljava/lang/String;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class GetNavigatorLicenseAndRedirect extends UiAction {
            private final String brand;

            public GetNavigatorLicenseAndRedirect(String str) {
                super(null);
                this.brand = str;
            }

            public final String getBrand() {
                return this.brand;
            }
        }

        /* JADX INFO: compiled from: NavigatorLicenseViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/navigator/main/NavigatorLicenseViewModel$UiAction$ClickNavigatorSetting;", "Lcom/piaggio/bike/ui/navigator/main/NavigatorLicenseViewModel$UiAction;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class ClickNavigatorSetting extends UiAction {
            public static final ClickNavigatorSetting INSTANCE = new ClickNavigatorSetting();

            private ClickNavigatorSetting() {
                super(null);
            }
        }
    }

    /* JADX INFO: compiled from: NavigatorLicenseViewModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/ui/navigator/main/NavigatorLicenseViewModel$UiDestination;", "", "<init>", "()V", "NavigatorSetting", "NavigatorLicenseDetail", "Lcom/piaggio/bike/ui/navigator/main/NavigatorLicenseViewModel$UiDestination$NavigatorLicenseDetail;", "Lcom/piaggio/bike/ui/navigator/main/NavigatorLicenseViewModel$UiDestination$NavigatorSetting;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class UiDestination {
        public /* synthetic */ UiDestination(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: NavigatorLicenseViewModel.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/ui/navigator/main/NavigatorLicenseViewModel$UiDestination$NavigatorSetting;", "Lcom/piaggio/bike/ui/navigator/main/NavigatorLicenseViewModel$UiDestination;", "navigatorLicense", "Lcom/piaggio/bike/data/model/NavigatorLicense;", "<init>", "(Lcom/piaggio/bike/data/model/NavigatorLicense;)V", "getNavigatorLicense", "()Lcom/piaggio/bike/data/model/NavigatorLicense;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class NavigatorSetting extends UiDestination {
            private final NavigatorLicense navigatorLicense;

            public NavigatorSetting(NavigatorLicense navigatorLicense) {
                super(null);
                this.navigatorLicense = navigatorLicense;
            }

            public final NavigatorLicense getNavigatorLicense() {
                return this.navigatorLicense;
            }
        }

        private UiDestination() {
        }

        /* JADX INFO: compiled from: NavigatorLicenseViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/navigator/main/NavigatorLicenseViewModel$UiDestination$NavigatorLicenseDetail;", "Lcom/piaggio/bike/ui/navigator/main/NavigatorLicenseViewModel$UiDestination;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class NavigatorLicenseDetail extends UiDestination {
            public static final NavigatorLicenseDetail INSTANCE = new NavigatorLicenseDetail();

            private NavigatorLicenseDetail() {
                super(null);
            }
        }
    }
}
