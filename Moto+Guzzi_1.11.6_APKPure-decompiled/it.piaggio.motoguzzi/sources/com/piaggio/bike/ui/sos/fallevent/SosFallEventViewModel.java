package com.piaggio.bike.ui.sos.fallevent;

import androidx.lifecycle.ViewModelKt;
import com.facebook.internal.ServerProtocol;
import com.piaggio.bike.base.BaseViewModel;
import com.piaggio.bike.base.IndicatorState;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.sos.SosManager;
import com.piaggio.bike.data.sos.SosNotificationManager;
import com.piaggio.bike.data.sos.exception.ReportFallException;
import com.piaggio.bike.data.sos.model.SosSendingEventState;
import com.piaggio.bike.data.vehicle.VehicleModel;
import com.piaggio.bike.ui.sos.model.SosConnection;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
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

/* JADX INFO: compiled from: SosFallEventViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0003\u001f !B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0016\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u001b\u001a\u00020\u001eH\u0002J\u000e\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/piaggio/bike/ui/sos/fallevent/SosFallEventViewModel;", "Lcom/piaggio/bike/base/BaseViewModel;", "sosManager", "Lcom/piaggio/bike/data/sos/SosManager;", "sosNotificationManager", "Lcom/piaggio/bike/data/sos/SosNotificationManager;", "<init>", "(Lcom/piaggio/bike/data/sos/SosManager;Lcom/piaggio/bike/data/sos/SosNotificationManager;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/piaggio/bike/ui/sos/fallevent/SosFallEventViewModel$UiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "_uiDestination", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/piaggio/bike/ui/sos/fallevent/SosFallEventViewModel$UiDestination;", "uiDestination", "Lkotlinx/coroutines/flow/SharedFlow;", "getUiDestination", "()Lkotlinx/coroutines/flow/SharedFlow;", "_action", "Lcom/piaggio/bike/ui/sos/fallevent/SosFallEventViewModel$UiAction;", "handleCancelTimerAction", "Lkotlinx/coroutines/flow/Flow;", "", "action", "Lcom/piaggio/bike/ui/sos/fallevent/SosFallEventViewModel$UiAction$CancelTimer;", "handleSendAlertAction", "Lcom/piaggio/bike/ui/sos/fallevent/SosFallEventViewModel$UiAction$SendAlert;", "UiState", "UiAction", "UiDestination", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SosFallEventViewModel extends BaseViewModel {
    private final MutableSharedFlow<UiAction> _action;
    private final MutableSharedFlow<UiDestination> _uiDestination;
    private final MutableStateFlow<UiState> _uiState;
    private final SosManager sosManager;
    private final SosNotificationManager sosNotificationManager;
    private final SharedFlow<UiDestination> uiDestination;
    private final StateFlow<UiState> uiState;

    @Inject
    public SosFallEventViewModel(SosManager sosManager, SosNotificationManager sosNotificationManager) {
        Intrinsics.checkNotNullParameter(sosManager, "sosManager");
        Intrinsics.checkNotNullParameter(sosNotificationManager, "sosNotificationManager");
        this.sosManager = sosManager;
        this.sosNotificationManager = sosNotificationManager;
        MutableStateFlow<UiState> MutableStateFlow = StateFlowKt.MutableStateFlow(new UiState(false, null, 0, 7, null));
        this._uiState = MutableStateFlow;
        this.uiState = FlowKt.asStateFlow(MutableStateFlow);
        MutableSharedFlow<UiDestination> MutableSharedFlow = SharedFlowKt.MutableSharedFlow(1, 1, BufferOverflow.DROP_OLDEST);
        this._uiDestination = MutableSharedFlow;
        this.uiDestination = FlowKt.asSharedFlow(MutableSharedFlow);
        MutableSharedFlow<UiAction> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 1, BufferOverflow.DROP_OLDEST, 1, null);
        this._action = mutableSharedFlowMutableSharedFlow$default;
        final Flow flowFilterNotNull = FlowKt.filterNotNull(sosManager.getConnectionObserver());
        SosFallEventViewModel sosFallEventViewModel = this;
        FlowKt.launchIn(FlowKt.onEach(new Flow<List<? extends SosConnection>>() { // from class: com.piaggio.bike.ui.sos.fallevent.SosFallEventViewModel$special$$inlined$map$1

            /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.fallevent.SosFallEventViewModel$special$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.fallevent.SosFallEventViewModel$special$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.sos.fallevent.SosFallEventViewModel$special$$inlined$map$1$2", f = "SosFallEventViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        ArrayList arrayList = new ArrayList();
                        for (T t : (List) obj) {
                            if (((SosConnection) t).isAccepted()) {
                                arrayList.add(t);
                            }
                        }
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(arrayList, anonymousClass1) == coroutine_suspended) {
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
                Object objCollect = flowFilterNotNull.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, new AnonymousClass2(null)), ViewModelKt.getViewModelScope(sosFallEventViewModel));
        FlowKt.launchIn(FlowKt.onEach(sosManager.getSosSendingEventObserver(), new AnonymousClass3(null)), ViewModelKt.getViewModelScope(sosFallEventViewModel));
        final MutableSharedFlow<UiAction> mutableSharedFlow = mutableSharedFlowMutableSharedFlow$default;
        FlowKt.launchIn(FlowKt.transformLatest(new Flow<Object>() { // from class: com.piaggio.bike.ui.sos.fallevent.SosFallEventViewModel$special$$inlined$filterIsInstance$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Object> flowCollector, Continuation continuation) {
                Object objCollect = mutableSharedFlow.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.fallevent.SosFallEventViewModel$special$$inlined$filterIsInstance$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.fallevent.SosFallEventViewModel$special$$inlined$filterIsInstance$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.sos.fallevent.SosFallEventViewModel$special$$inlined$filterIsInstance$1$2", f = "SosFallEventViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof SosFallEventViewModel.UiAction.CancelTimer) {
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
        }, new SosFallEventViewModel$special$$inlined$flatMapLatest$1(null, this)), ViewModelKt.getViewModelScope(sosFallEventViewModel));
        final MutableSharedFlow<UiAction> mutableSharedFlow2 = mutableSharedFlowMutableSharedFlow$default;
        FlowKt.launchIn(FlowKt.transformLatest(new Flow<Object>() { // from class: com.piaggio.bike.ui.sos.fallevent.SosFallEventViewModel$special$$inlined$filterIsInstance$2
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Object> flowCollector, Continuation continuation) {
                Object objCollect = mutableSharedFlow2.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.fallevent.SosFallEventViewModel$special$$inlined$filterIsInstance$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.fallevent.SosFallEventViewModel$special$$inlined$filterIsInstance$2$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.sos.fallevent.SosFallEventViewModel$special$$inlined$filterIsInstance$2$2", f = "SosFallEventViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof SosFallEventViewModel.UiAction.SendAlert) {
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
        }, new SosFallEventViewModel$special$$inlined$flatMapLatest$2(null, this)), ViewModelKt.getViewModelScope(sosFallEventViewModel));
    }

    public final StateFlow<UiState> getUiState() {
        return this.uiState;
    }

    public final SharedFlow<UiDestination> getUiDestination() {
        return this.uiDestination;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.fallevent.SosFallEventViewModel$2, reason: invalid class name */
    /* JADX INFO: compiled from: SosFallEventViewModel.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "contacts", "", "Lcom/piaggio/bike/ui/sos/model/SosConnection;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.sos.fallevent.SosFallEventViewModel$2", f = "SosFallEventViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<List<? extends SosConnection>, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = SosFallEventViewModel.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(List<? extends SosConnection> list, Continuation<? super Unit> continuation) {
            return invoke2((List<SosConnection>) list, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(List<SosConnection> list, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(list, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            List list = (List) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                MutableStateFlow mutableStateFlow = SosFallEventViewModel.this._uiState;
                do {
                    value = mutableStateFlow.getValue();
                } while (!mutableStateFlow.compareAndSet(value, UiState.copy$default((UiState) value, false, list, 0, 5, null)));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.fallevent.SosFallEventViewModel$3, reason: invalid class name */
    /* JADX INFO: compiled from: SosFallEventViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", ServerProtocol.DIALOG_PARAM_STATE, "Lcom/piaggio/bike/data/sos/model/SosSendingEventState;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.sos.fallevent.SosFallEventViewModel$3", f = "SosFallEventViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass3 extends SuspendLambda implements Function2<SosSendingEventState, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = SosFallEventViewModel.this.new AnonymousClass3(continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SosSendingEventState sosSendingEventState, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(sosSendingEventState, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            Object value2;
            SosSendingEventState.Countdown countdown;
            List<SosConnection> contacts;
            Object next;
            SosSendingEventState sosSendingEventState = (SosSendingEventState) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (sosSendingEventState instanceof SosSendingEventState.Countdown) {
                MutableStateFlow mutableStateFlow = SosFallEventViewModel.this._uiState;
                do {
                    value2 = mutableStateFlow.getValue();
                    countdown = (SosSendingEventState.Countdown) sosSendingEventState;
                } while (!mutableStateFlow.compareAndSet(value2, UiState.copy$default((UiState) value2, false, null, countdown.getRemainingSeconds(), 3, null)));
                if (countdown.getRemainingSeconds() == 0) {
                    VehicleModel associatedVehicleModel = DataManager.INSTANCE.getAssociatedVehicleModel();
                    if ((associatedVehicleModel != null ? Intrinsics.areEqual(associatedVehicleModel.getHasPrimaryContact(), Boxing.boxBoolean(true)) : false) && (contacts = ((UiState) SosFallEventViewModel.this._uiState.getValue()).getContacts()) != null) {
                        Iterator<T> it2 = contacts.iterator();
                        do {
                            if (!it2.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it2.next();
                        } while (!Intrinsics.areEqual(((SosConnection) next).getPrimaryContact(), Boxing.boxBoolean(true)));
                        SosConnection sosConnection = (SosConnection) next;
                        if (sosConnection != null) {
                            SosFallEventViewModel sosFallEventViewModel = SosFallEventViewModel.this;
                            DataManager dataManager = DataManager.INSTANCE;
                            String recipientPhone = sosConnection.getRecipientPhone();
                            if (recipientPhone == null) {
                                recipientPhone = "";
                            }
                            Result<Unit> resultM954callEmergencyContactCmtIpJM = dataManager.m954callEmergencyContactCmtIpJM(recipientPhone);
                            if (resultM954callEmergencyContactCmtIpJM != null) {
                                Object value3 = resultM954callEmergencyContactCmtIpJM.getValue();
                                if (Result.m1380isSuccessimpl(value3)) {
                                }
                                Throwable thM1376exceptionOrNullimpl = Result.m1376exceptionOrNullimpl(value3);
                                if (thM1376exceptionOrNullimpl != null) {
                                    sosFallEventViewModel.get_indicatorEvent().tryEmit(new IndicatorState.Error(thM1376exceptionOrNullimpl));
                                }
                                Result.m1372boximpl(value3);
                            }
                        }
                    }
                }
                Unit unit = Unit.INSTANCE;
            } else if (sosSendingEventState instanceof SosSendingEventState.Error) {
                SosSendingEventState.Error error = (SosSendingEventState.Error) sosSendingEventState;
                if (error.getError() instanceof ReportFallException) {
                    MutableStateFlow mutableStateFlow2 = SosFallEventViewModel.this._uiState;
                    do {
                        value = mutableStateFlow2.getValue();
                    } while (!mutableStateFlow2.compareAndSet(value, UiState.copy$default((UiState) value, true, null, 0, 6, null)));
                    Unit unit2 = Unit.INSTANCE;
                } else {
                    Boxing.boxBoolean(SosFallEventViewModel.this.get_indicatorEvent().tryEmit(new IndicatorState.Error(error.getError())));
                }
            } else if (sosSendingEventState instanceof SosSendingEventState.Sending) {
                Boxing.boxBoolean(SosFallEventViewModel.this.get_indicatorEvent().tryEmit(IndicatorState.Loading.INSTANCE));
            } else if (sosSendingEventState instanceof SosSendingEventState.Sent) {
                SosFallEventViewModel.this.sosNotificationManager.showSosSendingEventNotification(true);
                Boxing.boxBoolean(SosFallEventViewModel.this._uiDestination.tryEmit(UiDestination.SentEvent.INSTANCE));
            } else if (sosSendingEventState instanceof SosSendingEventState.Cancelled) {
                Boxing.boxBoolean(SosFallEventViewModel.this._uiDestination.tryEmit(UiDestination.Back.INSTANCE));
            } else {
                Unit unit3 = Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.fallevent.SosFallEventViewModel$handleCancelTimerAction$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SosFallEventViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.sos.fallevent.SosFallEventViewModel$handleCancelTimerAction$2", f = "SosFallEventViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C05192 extends SuspendLambda implements Function2<FlowCollector<? super Unit>, Continuation<? super Unit>, Object> {
        int label;

        C05192(Continuation<? super C05192> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SosFallEventViewModel.this.new C05192(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super Unit> flowCollector, Continuation<? super Unit> continuation) {
            return ((C05192) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                SosFallEventViewModel.this.sosManager.cancelSendingEvent();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Flow<Unit> handleCancelTimerAction(UiAction.CancelTimer action) {
        return FlowKt.flow(new C05192(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Flow<Unit> handleSendAlertAction(UiAction.SendAlert action) {
        return FlowKt.flowOn(this.sosManager.sendSosEvent(), Dispatchers.getIO());
    }

    public final void action(UiAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this._action.tryEmit(action);
    }

    /* JADX INFO: compiled from: SosFallEventViewModel.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J/\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\bHÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/piaggio/bike/ui/sos/fallevent/SosFallEventViewModel$UiState;", "", "triggerSOSFallWorker", "", "contacts", "", "Lcom/piaggio/bike/ui/sos/model/SosConnection;", "remainingTime", "", "<init>", "(ZLjava/util/List;I)V", "getTriggerSOSFallWorker", "()Z", "getContacts", "()Ljava/util/List;", "getRemainingTime", "()I", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UiState {
        private final List<SosConnection> contacts;
        private final int remainingTime;
        private final boolean triggerSOSFallWorker;

        public UiState() {
            this(false, null, 0, 7, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ UiState copy$default(UiState uiState, boolean z, List list, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z = uiState.triggerSOSFallWorker;
            }
            if ((i2 & 2) != 0) {
                list = uiState.contacts;
            }
            if ((i2 & 4) != 0) {
                i = uiState.remainingTime;
            }
            return uiState.copy(z, list, i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getTriggerSOSFallWorker() {
            return this.triggerSOSFallWorker;
        }

        public final List<SosConnection> component2() {
            return this.contacts;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getRemainingTime() {
            return this.remainingTime;
        }

        public final UiState copy(boolean triggerSOSFallWorker, List<SosConnection> contacts, int remainingTime) {
            return new UiState(triggerSOSFallWorker, contacts, remainingTime);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UiState)) {
                return false;
            }
            UiState uiState = (UiState) other;
            return this.triggerSOSFallWorker == uiState.triggerSOSFallWorker && Intrinsics.areEqual(this.contacts, uiState.contacts) && this.remainingTime == uiState.remainingTime;
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.triggerSOSFallWorker) * 31;
            List<SosConnection> list = this.contacts;
            return ((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + Integer.hashCode(this.remainingTime);
        }

        public String toString() {
            return "UiState(triggerSOSFallWorker=" + this.triggerSOSFallWorker + ", contacts=" + this.contacts + ", remainingTime=" + this.remainingTime + Constants.CLOSER;
        }

        public UiState(boolean z, List<SosConnection> list, int i) {
            this.triggerSOSFallWorker = z;
            this.contacts = list;
            this.remainingTime = i;
        }

        public /* synthetic */ UiState(boolean z, List list, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? null : list, (i2 & 4) != 0 ? 30 : i);
        }

        public final boolean getTriggerSOSFallWorker() {
            return this.triggerSOSFallWorker;
        }

        public final List<SosConnection> getContacts() {
            return this.contacts;
        }

        public final int getRemainingTime() {
            return this.remainingTime;
        }
    }

    /* JADX INFO: compiled from: SosFallEventViewModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/ui/sos/fallevent/SosFallEventViewModel$UiAction;", "", "<init>", "()V", "CancelTimer", "SendAlert", "Lcom/piaggio/bike/ui/sos/fallevent/SosFallEventViewModel$UiAction$CancelTimer;", "Lcom/piaggio/bike/ui/sos/fallevent/SosFallEventViewModel$UiAction$SendAlert;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class UiAction {
        public /* synthetic */ UiAction(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: SosFallEventViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/sos/fallevent/SosFallEventViewModel$UiAction$CancelTimer;", "Lcom/piaggio/bike/ui/sos/fallevent/SosFallEventViewModel$UiAction;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class CancelTimer extends UiAction {
            public static final CancelTimer INSTANCE = new CancelTimer();

            private CancelTimer() {
                super(null);
            }
        }

        private UiAction() {
        }

        /* JADX INFO: compiled from: SosFallEventViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/sos/fallevent/SosFallEventViewModel$UiAction$SendAlert;", "Lcom/piaggio/bike/ui/sos/fallevent/SosFallEventViewModel$UiAction;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class SendAlert extends UiAction {
            public static final SendAlert INSTANCE = new SendAlert();

            private SendAlert() {
                super(null);
            }
        }
    }

    /* JADX INFO: compiled from: SosFallEventViewModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/ui/sos/fallevent/SosFallEventViewModel$UiDestination;", "", "<init>", "()V", "SentEvent", "Back", "Lcom/piaggio/bike/ui/sos/fallevent/SosFallEventViewModel$UiDestination$Back;", "Lcom/piaggio/bike/ui/sos/fallevent/SosFallEventViewModel$UiDestination$SentEvent;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class UiDestination {
        public /* synthetic */ UiDestination(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: SosFallEventViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/sos/fallevent/SosFallEventViewModel$UiDestination$SentEvent;", "Lcom/piaggio/bike/ui/sos/fallevent/SosFallEventViewModel$UiDestination;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class SentEvent extends UiDestination {
            public static final SentEvent INSTANCE = new SentEvent();

            private SentEvent() {
                super(null);
            }
        }

        private UiDestination() {
        }

        /* JADX INFO: compiled from: SosFallEventViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/sos/fallevent/SosFallEventViewModel$UiDestination$Back;", "Lcom/piaggio/bike/ui/sos/fallevent/SosFallEventViewModel$UiDestination;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Back extends UiDestination {
            public static final Back INSTANCE = new Back();

            private Back() {
                super(null);
            }
        }
    }
}
