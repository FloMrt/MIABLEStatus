package com.piaggio.bike.ui.sos.receivedevent;

import androidx.core.app.NotificationCompat;
import androidx.lifecycle.ViewModelKt;
import com.piaggio.bike.base.BaseViewModel;
import com.piaggio.bike.data.featureflag.NavigatorLicenseFeatureFlag;
import com.piaggio.bike.data.manager.NavigatorLicenseManager;
import com.piaggio.bike.data.model.NavigatorLicense;
import com.piaggio.bike.data.sos.SosManager;
import com.piaggio.bike.data.sos.model.SosNotificationType;
import com.piaggio.bike.ui.sos.model.SosConnection;
import com.piaggio.bike.ui.sos.model.SosEvent;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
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

/* JADX INFO: compiled from: SosReceivedEventViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0003%&'B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0016\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00110\u00192\u0006\u0010\u001b\u001a\u00020\u001eH\u0002J\u001a\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"2\b\u0010#\u001a\u0004\u0018\u00010$J\u000e\u0010\u001b\u001a\u00020 2\u0006\u0010\u001b\u001a\u00020\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/piaggio/bike/ui/sos/receivedevent/SosReceivedEventViewModel;", "Lcom/piaggio/bike/base/BaseViewModel;", "sosManager", "Lcom/piaggio/bike/data/sos/SosManager;", "navigatorLicenseManager", "Lcom/piaggio/bike/data/manager/NavigatorLicenseManager;", "<init>", "(Lcom/piaggio/bike/data/sos/SosManager;Lcom/piaggio/bike/data/manager/NavigatorLicenseManager;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/piaggio/bike/ui/sos/receivedevent/SosReceivedEventViewModel$UiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "_uiDestination", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/piaggio/bike/ui/sos/receivedevent/SosReceivedEventViewModel$UiDestination;", "uiDestination", "Lkotlinx/coroutines/flow/SharedFlow;", "getUiDestination", "()Lkotlinx/coroutines/flow/SharedFlow;", "_action", "Lcom/piaggio/bike/ui/sos/receivedevent/SosReceivedEventViewModel$UiAction;", "handleGetConnectionAction", "Lkotlinx/coroutines/flow/Flow;", "Lcom/piaggio/bike/ui/sos/model/SosConnection;", "action", "Lcom/piaggio/bike/ui/sos/receivedevent/SosReceivedEventViewModel$UiAction$GetConnection;", "handleIgnoreEmergencyEventAction", "Lcom/piaggio/bike/ui/sos/receivedevent/SosReceivedEventViewModel$UiAction$IgnoreEmergencyEvent;", "onArgumentReceived", "", "sosEvent", "Lcom/piaggio/bike/ui/sos/model/SosEvent;", "sosNotificationType", "", "UiState", "UiAction", "UiDestination", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SosReceivedEventViewModel extends BaseViewModel {
    private final MutableSharedFlow<UiAction> _action;
    private final MutableSharedFlow<UiDestination> _uiDestination;
    private final MutableStateFlow<UiState> _uiState;
    private final NavigatorLicenseManager navigatorLicenseManager;
    private final SosManager sosManager;
    private final SharedFlow<UiDestination> uiDestination;
    private final StateFlow<UiState> uiState;

    @Inject
    public SosReceivedEventViewModel(SosManager sosManager, NavigatorLicenseManager navigatorLicenseManager) {
        Intrinsics.checkNotNullParameter(sosManager, "sosManager");
        Intrinsics.checkNotNullParameter(navigatorLicenseManager, "navigatorLicenseManager");
        this.sosManager = sosManager;
        this.navigatorLicenseManager = navigatorLicenseManager;
        MutableStateFlow<UiState> MutableStateFlow = StateFlowKt.MutableStateFlow(new UiState(null, null, null, false, 15, null));
        this._uiState = MutableStateFlow;
        this.uiState = FlowKt.asStateFlow(MutableStateFlow);
        MutableSharedFlow<UiDestination> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 1, BufferOverflow.DROP_OLDEST, 1, null);
        this._uiDestination = mutableSharedFlowMutableSharedFlow$default;
        this.uiDestination = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default);
        MutableSharedFlow<UiAction> mutableSharedFlowMutableSharedFlow$default2 = SharedFlowKt.MutableSharedFlow$default(0, 1, BufferOverflow.DROP_OLDEST, 1, null);
        this._action = mutableSharedFlowMutableSharedFlow$default2;
        String vid = NavigatorLicenseFeatureFlag.INSTANCE.getInstance().getVid();
        if (vid != null) {
            FlowKt.launchIn(FlowKt.onEach(navigatorLicenseManager.getNavigatorLicenseObserver(vid), new SosReceivedEventViewModel$1$1(this, null)), ViewModelKt.getViewModelScope(this));
        }
        final MutableSharedFlow<UiAction> mutableSharedFlow = mutableSharedFlowMutableSharedFlow$default2;
        SosReceivedEventViewModel sosReceivedEventViewModel = this;
        FlowKt.launchIn(FlowKt.onEach(FlowKt.transformLatest(new Flow<Object>() { // from class: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventViewModel$special$$inlined$filterIsInstance$1

            /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventViewModel$special$$inlined$filterIsInstance$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventViewModel$special$$inlined$filterIsInstance$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventViewModel$special$$inlined$filterIsInstance$1$2", f = "SosReceivedEventViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof SosReceivedEventViewModel.UiAction.GetConnection) {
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
        }, new SosReceivedEventViewModel$special$$inlined$flatMapLatest$1(null, this)), new AnonymousClass3(null)), ViewModelKt.getViewModelScope(sosReceivedEventViewModel));
        final MutableSharedFlow<UiAction> mutableSharedFlow2 = mutableSharedFlowMutableSharedFlow$default2;
        FlowKt.launchIn(FlowKt.onEach(FlowKt.transformLatest(new Flow<Object>() { // from class: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventViewModel$special$$inlined$filterIsInstance$2

            /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventViewModel$special$$inlined$filterIsInstance$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventViewModel$special$$inlined$filterIsInstance$2$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventViewModel$special$$inlined$filterIsInstance$2$2", f = "SosReceivedEventViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof SosReceivedEventViewModel.UiAction.IgnoreEmergencyEvent) {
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
        }, new SosReceivedEventViewModel$special$$inlined$flatMapLatest$2(null, this)), new AnonymousClass5(mutableSharedFlowMutableSharedFlow$default)), ViewModelKt.getViewModelScope(sosReceivedEventViewModel));
        final MutableSharedFlow<UiAction> mutableSharedFlow3 = mutableSharedFlowMutableSharedFlow$default2;
        FlowKt.launchIn(FlowKt.onEach(new Flow<Object>() { // from class: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventViewModel$special$$inlined$filterIsInstance$3

            /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventViewModel$special$$inlined$filterIsInstance$3$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventViewModel$special$$inlined$filterIsInstance$3$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventViewModel$special$$inlined$filterIsInstance$3$2", f = "SosReceivedEventViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof SosReceivedEventViewModel.UiAction.OnMapReady) {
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
        }, new AnonymousClass6(null)), ViewModelKt.getViewModelScope(sosReceivedEventViewModel));
    }

    public final StateFlow<UiState> getUiState() {
        return this.uiState;
    }

    public final SharedFlow<UiDestination> getUiDestination() {
        return this.uiDestination;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventViewModel$3, reason: invalid class name */
    /* JADX INFO: compiled from: SosReceivedEventViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "connection", "Lcom/piaggio/bike/ui/sos/model/SosConnection;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventViewModel$3", f = "SosReceivedEventViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass3 extends SuspendLambda implements Function2<SosConnection, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = SosReceivedEventViewModel.this.new AnonymousClass3(continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SosConnection sosConnection, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(sosConnection, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            SosConnection sosConnection = (SosConnection) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                MutableStateFlow mutableStateFlow = SosReceivedEventViewModel.this._uiState;
                do {
                    value = mutableStateFlow.getValue();
                } while (!mutableStateFlow.compareAndSet(value, UiState.copy$default((UiState) value, null, sosConnection, null, false, 13, null)));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventViewModel$5, reason: invalid class name */
    /* JADX INFO: compiled from: SosReceivedEventViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass5 extends AdaptedFunctionReference implements Function2<UiDestination, Continuation<? super Unit>, Object>, SuspendFunction {
        AnonymousClass5(Object obj) {
            super(2, obj, MutableSharedFlow.class, "tryEmit", "tryEmit(Ljava/lang/Object;)Z", 12);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(UiDestination uiDestination, Continuation<? super Unit> continuation) {
            return SosReceivedEventViewModel._init_$tryEmit((MutableSharedFlow) this.receiver, uiDestination, continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object _init_$tryEmit(MutableSharedFlow mutableSharedFlow, UiDestination uiDestination, Continuation continuation) {
        mutableSharedFlow.tryEmit(uiDestination);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventViewModel$6, reason: invalid class name */
    /* JADX INFO: compiled from: SosReceivedEventViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/piaggio/bike/ui/sos/receivedevent/SosReceivedEventViewModel$UiAction$OnMapReady;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventViewModel$6", f = "SosReceivedEventViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass6 extends SuspendLambda implements Function2<UiAction.OnMapReady, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass6(Continuation<? super AnonymousClass6> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SosReceivedEventViewModel.this.new AnonymousClass6(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(UiAction.OnMapReady onMapReady, Continuation<? super Unit> continuation) {
            return ((AnonymousClass6) create(onMapReady, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                MutableStateFlow mutableStateFlow = SosReceivedEventViewModel.this._uiState;
                do {
                    value = mutableStateFlow.getValue();
                } while (!mutableStateFlow.compareAndSet(value, UiState.copy$default((UiState) value, null, null, null, true, 7, null)));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Flow<SosConnection> handleGetConnectionAction(UiAction.GetConnection action) {
        SosReceivedEventViewModel sosReceivedEventViewModel = this;
        final Flow flowFilterNotNull = FlowKt.filterNotNull(FlowKt.flowOf(this._uiState.getValue().getSosEvent()));
        return BaseViewModel.transformLoading$default(sosReceivedEventViewModel, FlowKt.flowOn(new Flow<SosConnection>() { // from class: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventViewModel$handleGetConnectionAction$$inlined$map$1

            /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventViewModel$handleGetConnectionAction$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventViewModel$handleGetConnectionAction$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventViewModel$handleGetConnectionAction$$inlined$map$1$2", f = "SosReceivedEventViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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

                /* JADX WARN: Code duplicated, block: B:7:0x0018  */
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
                        SosEvent sosEvent = (SosEvent) obj;
                        SosConnection sosConnection = new SosConnection("id", sosEvent.getSenderName(), sosEvent.getSenderEmailAddress(), null, null, null, null, SosConnection.Status.Accepted.INSTANCE, null);
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(sosConnection, anonymousClass1) == coroutine_suspended) {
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
            public Object collect(FlowCollector<? super SosConnection> flowCollector, Continuation continuation) {
                Object objCollect = flowFilterNotNull.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, Dispatchers.getIO()), null, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Flow<UiDestination> handleIgnoreEmergencyEventAction(UiAction.IgnoreEmergencyEvent action) {
        SosEvent sosEvent = this._uiState.getValue().getSosEvent();
        final Flow flowTransformLatest = FlowKt.transformLatest(FlowKt.filterNotNull(FlowKt.flowOf(sosEvent != null ? sosEvent.getSenderEmailAddress() : null)), new SosReceivedEventViewModel$handleIgnoreEmergencyEventAction$$inlined$flatMapLatest$1(null, this));
        return new Flow<UiDestination.Back>() { // from class: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventViewModel$handleIgnoreEmergencyEventAction$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super SosReceivedEventViewModel.UiDestination.Back> flowCollector, Continuation continuation) {
                Object objCollect = flowTransformLatest.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventViewModel$handleIgnoreEmergencyEventAction$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventViewModel$handleIgnoreEmergencyEventAction$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventViewModel$handleIgnoreEmergencyEventAction$$inlined$map$1$2", f = "SosReceivedEventViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        SosReceivedEventViewModel.UiDestination.Back back = SosReceivedEventViewModel.UiDestination.Back.INSTANCE;
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(back, anonymousClass1) == coroutine_suspended) {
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
    }

    public final void onArgumentReceived(SosEvent sosEvent, String sosNotificationType) {
        SosEvent sosEvent2;
        if (sosEvent == null) {
            return;
        }
        MutableStateFlow<UiState> mutableStateFlow = this._uiState;
        while (true) {
            UiState value = mutableStateFlow.getValue();
            sosEvent2 = sosEvent;
            if (mutableStateFlow.compareAndSet(value, UiState.copy$default(value, sosEvent2, null, null, false, 14, null))) {
                break;
            } else {
                sosEvent = sosEvent2;
            }
        }
        action(UiAction.GetConnection.INSTANCE);
        if (!Intrinsics.areEqual(sosNotificationType, SosNotificationType.SOS_REPORT_SAFE)) {
            this.sosManager.onReceiveSosEvent(sosEvent2);
        }
        FlowKt.launchIn(FlowKt.onEach(FlowKt.distinctUntilChanged(FlowKt.filterNotNull(this.sosManager.getSosReceivingEventObserver(sosEvent2.getId()))), new AnonymousClass2(null)), ViewModelKt.getViewModelScope(this));
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventViewModel$onArgumentReceived$2, reason: invalid class name */
    /* JADX INFO: compiled from: SosReceivedEventViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", NotificationCompat.CATEGORY_EVENT, "Lcom/piaggio/bike/ui/sos/model/SosEvent;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventViewModel$onArgumentReceived$2", f = "SosReceivedEventViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<SosEvent, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = SosReceivedEventViewModel.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SosEvent sosEvent, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(sosEvent, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            SosEvent sosEvent = (SosEvent) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                MutableStateFlow mutableStateFlow = SosReceivedEventViewModel.this._uiState;
                do {
                    value = mutableStateFlow.getValue();
                } while (!mutableStateFlow.compareAndSet(value, UiState.copy$default((UiState) value, sosEvent, null, null, false, 14, null)));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void action(UiAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this._action.tryEmit(action);
    }

    /* JADX INFO: compiled from: SosReceivedEventViewModel.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\tHÆ\u0003J7\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010\u0018\u001a\u00020\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/piaggio/bike/ui/sos/receivedevent/SosReceivedEventViewModel$UiState;", "", "sosEvent", "Lcom/piaggio/bike/ui/sos/model/SosEvent;", "connection", "Lcom/piaggio/bike/ui/sos/model/SosConnection;", "navigatorLicense", "Lcom/piaggio/bike/data/model/NavigatorLicense;", "isMapReady", "", "<init>", "(Lcom/piaggio/bike/ui/sos/model/SosEvent;Lcom/piaggio/bike/ui/sos/model/SosConnection;Lcom/piaggio/bike/data/model/NavigatorLicense;Z)V", "getSosEvent", "()Lcom/piaggio/bike/ui/sos/model/SosEvent;", "getConnection", "()Lcom/piaggio/bike/ui/sos/model/SosConnection;", "getNavigatorLicense", "()Lcom/piaggio/bike/data/model/NavigatorLicense;", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UiState {
        private final SosConnection connection;
        private final boolean isMapReady;
        private final NavigatorLicense navigatorLicense;
        private final SosEvent sosEvent;

        public UiState() {
            this(null, null, null, false, 15, null);
        }

        public static /* synthetic */ UiState copy$default(UiState uiState, SosEvent sosEvent, SosConnection sosConnection, NavigatorLicense navigatorLicense, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                sosEvent = uiState.sosEvent;
            }
            if ((i & 2) != 0) {
                sosConnection = uiState.connection;
            }
            if ((i & 4) != 0) {
                navigatorLicense = uiState.navigatorLicense;
            }
            if ((i & 8) != 0) {
                z = uiState.isMapReady;
            }
            return uiState.copy(sosEvent, sosConnection, navigatorLicense, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final SosEvent getSosEvent() {
            return this.sosEvent;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final SosConnection getConnection() {
            return this.connection;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final NavigatorLicense getNavigatorLicense() {
            return this.navigatorLicense;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getIsMapReady() {
            return this.isMapReady;
        }

        public final UiState copy(SosEvent sosEvent, SosConnection connection, NavigatorLicense navigatorLicense, boolean isMapReady) {
            return new UiState(sosEvent, connection, navigatorLicense, isMapReady);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UiState)) {
                return false;
            }
            UiState uiState = (UiState) other;
            return Intrinsics.areEqual(this.sosEvent, uiState.sosEvent) && Intrinsics.areEqual(this.connection, uiState.connection) && Intrinsics.areEqual(this.navigatorLicense, uiState.navigatorLicense) && this.isMapReady == uiState.isMapReady;
        }

        public int hashCode() {
            SosEvent sosEvent = this.sosEvent;
            int iHashCode = (sosEvent == null ? 0 : sosEvent.hashCode()) * 31;
            SosConnection sosConnection = this.connection;
            int iHashCode2 = (iHashCode + (sosConnection == null ? 0 : sosConnection.hashCode())) * 31;
            NavigatorLicense navigatorLicense = this.navigatorLicense;
            return ((iHashCode2 + (navigatorLicense != null ? navigatorLicense.hashCode() : 0)) * 31) + Boolean.hashCode(this.isMapReady);
        }

        public String toString() {
            return "UiState(sosEvent=" + this.sosEvent + ", connection=" + this.connection + ", navigatorLicense=" + this.navigatorLicense + ", isMapReady=" + this.isMapReady + Constants.CLOSER;
        }

        public UiState(SosEvent sosEvent, SosConnection sosConnection, NavigatorLicense navigatorLicense, boolean z) {
            this.sosEvent = sosEvent;
            this.connection = sosConnection;
            this.navigatorLicense = navigatorLicense;
            this.isMapReady = z;
        }

        public /* synthetic */ UiState(SosEvent sosEvent, SosConnection sosConnection, NavigatorLicense navigatorLicense, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : sosEvent, (i & 2) != 0 ? null : sosConnection, (i & 4) != 0 ? null : navigatorLicense, (i & 8) != 0 ? false : z);
        }

        public final SosEvent getSosEvent() {
            return this.sosEvent;
        }

        public final SosConnection getConnection() {
            return this.connection;
        }

        public final NavigatorLicense getNavigatorLicense() {
            return this.navigatorLicense;
        }

        public final boolean isMapReady() {
            return this.isMapReady;
        }
    }

    /* JADX INFO: compiled from: SosReceivedEventViewModel.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/piaggio/bike/ui/sos/receivedevent/SosReceivedEventViewModel$UiAction;", "", "<init>", "()V", "IgnoreEmergencyEvent", "GetConnection", "OnMapReady", "Lcom/piaggio/bike/ui/sos/receivedevent/SosReceivedEventViewModel$UiAction$GetConnection;", "Lcom/piaggio/bike/ui/sos/receivedevent/SosReceivedEventViewModel$UiAction$IgnoreEmergencyEvent;", "Lcom/piaggio/bike/ui/sos/receivedevent/SosReceivedEventViewModel$UiAction$OnMapReady;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class UiAction {
        public /* synthetic */ UiAction(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: SosReceivedEventViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/sos/receivedevent/SosReceivedEventViewModel$UiAction$IgnoreEmergencyEvent;", "Lcom/piaggio/bike/ui/sos/receivedevent/SosReceivedEventViewModel$UiAction;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class IgnoreEmergencyEvent extends UiAction {
            public static final IgnoreEmergencyEvent INSTANCE = new IgnoreEmergencyEvent();

            private IgnoreEmergencyEvent() {
                super(null);
            }
        }

        private UiAction() {
        }

        /* JADX INFO: compiled from: SosReceivedEventViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/sos/receivedevent/SosReceivedEventViewModel$UiAction$GetConnection;", "Lcom/piaggio/bike/ui/sos/receivedevent/SosReceivedEventViewModel$UiAction;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class GetConnection extends UiAction {
            public static final GetConnection INSTANCE = new GetConnection();

            private GetConnection() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: SosReceivedEventViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/sos/receivedevent/SosReceivedEventViewModel$UiAction$OnMapReady;", "Lcom/piaggio/bike/ui/sos/receivedevent/SosReceivedEventViewModel$UiAction;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class OnMapReady extends UiAction {
            public static final OnMapReady INSTANCE = new OnMapReady();

            private OnMapReady() {
                super(null);
            }
        }
    }

    /* JADX INFO: compiled from: SosReceivedEventViewModel.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/piaggio/bike/ui/sos/receivedevent/SosReceivedEventViewModel$UiDestination;", "", "<init>", "()V", "Back", "Lcom/piaggio/bike/ui/sos/receivedevent/SosReceivedEventViewModel$UiDestination$Back;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class UiDestination {
        public /* synthetic */ UiDestination(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: SosReceivedEventViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/sos/receivedevent/SosReceivedEventViewModel$UiDestination$Back;", "Lcom/piaggio/bike/ui/sos/receivedevent/SosReceivedEventViewModel$UiDestination;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Back extends UiDestination {
            public static final Back INSTANCE = new Back();

            private Back() {
                super(null);
            }
        }

        private UiDestination() {
        }
    }
}
