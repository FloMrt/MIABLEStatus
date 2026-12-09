package com.piaggio.bike.ui.vehicle.features.cornerbycorner.all_ride_data;

import androidx.core.app.NotificationCompat;
import androidx.lifecycle.ViewModelKt;
import com.facebook.internal.ServerProtocol;
import com.facebook.share.internal.ShareInternalUtility;
import com.piaggio.bike.base.BaseViewModel;
import com.piaggio.bike.data.manager.CornerByCornerManager;
import com.piaggio.bike.data.model.TelemetryFile;
import com.yalantis.ucrop.UCrop;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.apache.commons.codec.binary.BaseNCodec;
import org.apache.commons.jexl2.parser.ParserConstants;

/* JADX INFO: compiled from: CircuitAllRideDataViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\bJ\u0016\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\bH\u0082@¢\u0006\u0002\u0010\u001eJ\u000e\u0010\u001f\u001a\u00020\u000eH\u0082@¢\u0006\u0002\u0010 J\u0016\u0010!\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020#H\u0082@¢\u0006\u0002\u0010$R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u001cX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/all_ride_data/CircuitAllRideDataViewModel;", "Lcom/piaggio/bike/base/BaseViewModel;", "cornerManager", "Lcom/piaggio/bike/data/manager/CornerByCornerManager;", "<init>", "(Lcom/piaggio/bike/data/manager/CornerByCornerManager;)V", NotificationCompat.CATEGORY_EVENT, "Lkotlinx/coroutines/flow/SharedFlow;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/all_ride_data/CircuitAllRideDataContract$Event;", "getEvent", "()Lkotlinx/coroutines/flow/SharedFlow;", "_event", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "sendEvent", "", ServerProtocol.DIALOG_PARAM_STATE, "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/all_ride_data/CircuitAllRideDataContract$State;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "sideEffect", "Lkotlinx/coroutines/flow/Flow;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/all_ride_data/CircuitAllRideDataContract$SideEffect;", "getSideEffect", "()Lkotlinx/coroutines/flow/Flow;", "_sideEffect", "Lkotlinx/coroutines/channels/Channel;", "handleEvent", "(Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/all_ride_data/CircuitAllRideDataContract$Event;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchAllTelemetryFiles", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteCircuitTelemetryFile", ShareInternalUtility.STAGING_PARAM, "Lcom/piaggio/bike/data/model/TelemetryFile;", "(Lcom/piaggio/bike/data/model/TelemetryFile;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CircuitAllRideDataViewModel extends BaseViewModel {
    private final MutableSharedFlow<CircuitAllRideDataContract.Event> _event;
    private final Channel<CircuitAllRideDataContract.SideEffect> _sideEffect;
    private final MutableStateFlow<CircuitAllRideDataContract.State> _state;
    private final CornerByCornerManager cornerManager;

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.cornerbycorner.all_ride_data.CircuitAllRideDataViewModel$deleteCircuitTelemetryFile$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CircuitAllRideDataViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.cornerbycorner.all_ride_data.CircuitAllRideDataViewModel", f = "CircuitAllRideDataViewModel.kt", i = {0, 1, 1, 1, 2, 2, 2}, l = {BaseNCodec.MIME_CHUNK_SIZE, 90, UCrop.RESULT_ERROR}, m = "deleteCircuitTelemetryFile", n = {ShareInternalUtility.STAGING_PARAM, ShareInternalUtility.STAGING_PARAM, "isSuccessful", "$i$a$-onSuccess-CircuitAllRideDataViewModel$deleteCircuitTelemetryFile$3", ShareInternalUtility.STAGING_PARAM, "it", "$i$a$-onFailure-CircuitAllRideDataViewModel$deleteCircuitTelemetryFile$4"}, nl = {77, 92, 97}, s = {"L$0", "L$0", "Z$0", "I$0", "L$0", "L$2", "I$0"}, v = 2)
    static final class C05411 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C05411(Continuation<? super C05411> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CircuitAllRideDataViewModel.this.deleteCircuitTelemetryFile(null, this);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.cornerbycorner.all_ride_data.CircuitAllRideDataViewModel$fetchAllTelemetryFiles$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CircuitAllRideDataViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.cornerbycorner.all_ride_data.CircuitAllRideDataViewModel", f = "CircuitAllRideDataViewModel.kt", i = {}, l = {61}, m = "fetchAllTelemetryFiles", n = {}, nl = {ParserConstants.STRING_LITERAL}, s = {}, v = 2)
    static final class C05421 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C05421(Continuation<? super C05421> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CircuitAllRideDataViewModel.this.fetchAllTelemetryFiles(this);
        }
    }

    @Inject
    public CircuitAllRideDataViewModel(CornerByCornerManager cornerManager) {
        Intrinsics.checkNotNullParameter(cornerManager, "cornerManager");
        this.cornerManager = cornerManager;
        this._event = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this._state = StateFlowKt.MutableStateFlow(CircuitAllRideDataContract.State.INSTANCE.idle());
        this._sideEffect = ChannelKt.Channel$default(0, null, null, 7, null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new AnonymousClass1(null), 2, null);
    }

    public final SharedFlow<CircuitAllRideDataContract.Event> getEvent() {
        return FlowKt.asSharedFlow(this._event);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.cornerbycorner.all_ride_data.CircuitAllRideDataViewModel$sendEvent$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CircuitAllRideDataViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.cornerbycorner.all_ride_data.CircuitAllRideDataViewModel$sendEvent$1", f = "CircuitAllRideDataViewModel.kt", i = {}, l = {31}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class C05431 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CircuitAllRideDataContract.Event $event;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05431(CircuitAllRideDataContract.Event event, Continuation<? super C05431> continuation) {
            super(2, continuation);
            this.$event = event;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CircuitAllRideDataViewModel.this.new C05431(this.$event, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05431) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (CircuitAllRideDataViewModel.this._event.emit(this.$event, this) == coroutine_suspended) {
                    return coroutine_suspended;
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

    public final void sendEvent(CircuitAllRideDataContract.Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C05431(event, null), 2, null);
    }

    public final StateFlow<CircuitAllRideDataContract.State> getState() {
        return FlowKt.asStateFlow(this._state);
    }

    public final Flow<CircuitAllRideDataContract.SideEffect> getSideEffect() {
        return FlowKt.receiveAsFlow(this._sideEffect);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.cornerbycorner.all_ride_data.CircuitAllRideDataViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: CircuitAllRideDataViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.cornerbycorner.all_ride_data.CircuitAllRideDataViewModel$1", f = "CircuitAllRideDataViewModel.kt", i = {}, l = {45}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CircuitAllRideDataViewModel.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SharedFlow<CircuitAllRideDataContract.Event> event = CircuitAllRideDataViewModel.this.getEvent();
                final CircuitAllRideDataViewModel circuitAllRideDataViewModel = CircuitAllRideDataViewModel.this;
                this.label = 1;
                if (event.collect(new FlowCollector() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.all_ride_data.CircuitAllRideDataViewModel.1.1
                    public final Object emit(CircuitAllRideDataContract.Event event2, Continuation<? super Unit> continuation) {
                        Object objHandleEvent = circuitAllRideDataViewModel.handleEvent(event2, continuation);
                        return objHandleEvent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objHandleEvent : Unit.INSTANCE;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((CircuitAllRideDataContract.Event) obj2, (Continuation<? super Unit>) continuation);
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object handleEvent(CircuitAllRideDataContract.Event event, Continuation<? super Unit> continuation) {
        if (event instanceof CircuitAllRideDataContract.Event.FetchAllTelemetryFiles) {
            Object objFetchAllTelemetryFiles = fetchAllTelemetryFiles(continuation);
            return objFetchAllTelemetryFiles == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objFetchAllTelemetryFiles : Unit.INSTANCE;
        }
        if (!(event instanceof CircuitAllRideDataContract.Event.DeleteCircuitTelemetryFile)) {
            throw new NoWhenBranchMatchedException();
        }
        Object objDeleteCircuitTelemetryFile = deleteCircuitTelemetryFile(((CircuitAllRideDataContract.Event.DeleteCircuitTelemetryFile) event).getFile(), continuation);
        return objDeleteCircuitTelemetryFile == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDeleteCircuitTelemetryFile : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object fetchAllTelemetryFiles(Continuation<? super Unit> continuation) {
        C05421 c05421;
        Object objM965fetchCircuitTelemetryFilesgIAlus$default;
        if (continuation instanceof C05421) {
            c05421 = (C05421) continuation;
            if ((c05421.label & Integer.MIN_VALUE) != 0) {
                c05421.label -= Integer.MIN_VALUE;
            } else {
                c05421 = new C05421(continuation);
            }
        } else {
            c05421 = new C05421(continuation);
        }
        Object obj = c05421.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c05421.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MutableStateFlow<CircuitAllRideDataContract.State> mutableStateFlow = this._state;
            while (!mutableStateFlow.compareAndSet(mutableStateFlow.getValue(), CircuitAllRideDataContract.State.copy$default(this._state.getValue(), true, null, 2, null))) {
            }
            CornerByCornerManager cornerByCornerManager = this.cornerManager;
            c05421.label = 1;
            objM965fetchCircuitTelemetryFilesgIAlus$default = CornerByCornerManager.m965fetchCircuitTelemetryFilesgIAlus$default(cornerByCornerManager, null, c05421, 1, null);
            if (objM965fetchCircuitTelemetryFilesgIAlus$default == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objM965fetchCircuitTelemetryFilesgIAlus$default = ((Result) obj).getValue();
        }
        if (Result.m1380isSuccessimpl(objM965fetchCircuitTelemetryFilesgIAlus$default)) {
            List list = (List) objM965fetchCircuitTelemetryFilesgIAlus$default;
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                ((TelemetryFile) it2.next()).setSelected(false);
            }
            List listSortedWith = CollectionsKt.sortedWith(list, new Comparator() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.all_ride_data.CircuitAllRideDataViewModel$fetchAllTelemetryFiles$lambda$1$$inlined$sortedByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Long.valueOf(((TelemetryFile) t2).getDate()), Long.valueOf(((TelemetryFile) t).getDate()));
                }
            });
            MutableStateFlow<CircuitAllRideDataContract.State> mutableStateFlow2 = this._state;
            while (!mutableStateFlow2.compareAndSet(mutableStateFlow2.getValue(), CircuitAllRideDataContract.State.copy$default(this._state.getValue(), false, listSortedWith, 1, null))) {
            }
            MutableStateFlow<CircuitAllRideDataContract.State> mutableStateFlow3 = this._state;
            while (!mutableStateFlow3.compareAndSet(mutableStateFlow3.getValue(), CircuitAllRideDataContract.State.copy$default(this._state.getValue(), false, null, 2, null))) {
            }
        }
        if (Result.m1376exceptionOrNullimpl(objM965fetchCircuitTelemetryFilesgIAlus$default) != null) {
            MutableStateFlow<CircuitAllRideDataContract.State> mutableStateFlow4 = this._state;
            while (!mutableStateFlow4.compareAndSet(mutableStateFlow4.getValue(), CircuitAllRideDataContract.State.copy$default(this._state.getValue(), false, null, 2, null))) {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:49:0x012e  */
    /* JADX WARN: Code duplicated, block: B:58:? A[LOOP:0: B:50:0x0130->B:58:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0163, code lost:
    
        if (r11.send(r4, r0) == r1) goto L54;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object deleteCircuitTelemetryFile(TelemetryFile telemetryFile, Continuation<? super Unit> continuation) {
        C05411 c05411;
        Object objMo966deleteCircuitTelemetryFilegIAlus;
        TelemetryFile telemetryFile2;
        Object obj;
        TelemetryFile telemetryFile3;
        Throwable thM1376exceptionOrNullimpl;
        MutableStateFlow<CircuitAllRideDataContract.State> mutableStateFlow;
        if (continuation instanceof C05411) {
            c05411 = (C05411) continuation;
            if ((c05411.label & Integer.MIN_VALUE) != 0) {
                c05411.label -= Integer.MIN_VALUE;
            } else {
                c05411 = new C05411(continuation);
            }
        } else {
            c05411 = new C05411(continuation);
        }
        Object obj2 = c05411.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c05411.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj2);
            MutableStateFlow<CircuitAllRideDataContract.State> mutableStateFlow2 = this._state;
            while (!mutableStateFlow2.compareAndSet(mutableStateFlow2.getValue(), CircuitAllRideDataContract.State.copy$default(this._state.getValue(), true, null, 2, null))) {
            }
            CornerByCornerManager cornerByCornerManager = this.cornerManager;
            c05411.L$0 = telemetryFile;
            c05411.label = 1;
            objMo966deleteCircuitTelemetryFilegIAlus = cornerByCornerManager.mo966deleteCircuitTelemetryFilegIAlus(telemetryFile, c05411);
            if (objMo966deleteCircuitTelemetryFilegIAlus != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            telemetryFile = (TelemetryFile) c05411.L$0;
            ResultKt.throwOnFailure(obj2);
            objMo966deleteCircuitTelemetryFilegIAlus = ((Result) obj2).getValue();
        } else if (i == 2) {
            int i2 = c05411.I$0;
            boolean z = c05411.Z$0;
            obj = c05411.L$1;
            telemetryFile3 = (TelemetryFile) c05411.L$0;
            ResultKt.throwOnFailure(obj2);
            telemetryFile2 = telemetryFile3;
            thM1376exceptionOrNullimpl = Result.m1376exceptionOrNullimpl(obj);
            if (thM1376exceptionOrNullimpl != null) {
                mutableStateFlow = this._state;
                while (!mutableStateFlow.compareAndSet(mutableStateFlow.getValue(), CircuitAllRideDataContract.State.copy$default(this._state.getValue(), false, null, 2, null))) {
                }
                Channel<CircuitAllRideDataContract.SideEffect> channel = this._sideEffect;
                CircuitAllRideDataContract.SideEffect.ErrorToast errorToast = CircuitAllRideDataContract.SideEffect.ErrorToast.INSTANCE;
                c05411.L$0 = SpillingKt.nullOutSpilledVariable(telemetryFile2);
                c05411.L$1 = obj;
                c05411.L$2 = SpillingKt.nullOutSpilledVariable(thM1376exceptionOrNullimpl);
                c05411.I$0 = 0;
                c05411.label = 3;
            }
        } else {
            if (i != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i3 = c05411.I$0;
            Object obj3 = c05411.L$1;
            ResultKt.throwOnFailure(obj2);
        }
        return Unit.INSTANCE;
        Object obj4 = objMo966deleteCircuitTelemetryFilegIAlus;
        telemetryFile2 = telemetryFile;
        obj = obj4;
        if (Result.m1380isSuccessimpl(obj)) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            if (zBooleanValue) {
                List<TelemetryFile> telemetryFiles = getState().getValue().getTelemetryFiles();
                ArrayList arrayList = new ArrayList();
                for (Object obj5 : telemetryFiles) {
                    if (!Intrinsics.areEqual(telemetryFile2, (TelemetryFile) obj5)) {
                        arrayList.add(obj5);
                    }
                }
                ArrayList arrayList2 = arrayList;
                MutableStateFlow<CircuitAllRideDataContract.State> mutableStateFlow3 = this._state;
                while (!mutableStateFlow3.compareAndSet(mutableStateFlow3.getValue(), this._state.getValue().copy(false, arrayList2))) {
                }
            } else {
                MutableStateFlow<CircuitAllRideDataContract.State> mutableStateFlow4 = this._state;
                while (!mutableStateFlow4.compareAndSet(mutableStateFlow4.getValue(), CircuitAllRideDataContract.State.copy$default(this._state.getValue(), false, null, 2, null))) {
                }
                Channel<CircuitAllRideDataContract.SideEffect> channel2 = this._sideEffect;
                CircuitAllRideDataContract.SideEffect.ErrorToast errorToast2 = CircuitAllRideDataContract.SideEffect.ErrorToast.INSTANCE;
                c05411.L$0 = SpillingKt.nullOutSpilledVariable(telemetryFile2);
                c05411.L$1 = obj;
                c05411.Z$0 = zBooleanValue;
                c05411.I$0 = 0;
                c05411.label = 2;
                if (channel2.send(errorToast2, c05411) != coroutine_suspended) {
                    telemetryFile3 = telemetryFile2;
                    telemetryFile2 = telemetryFile3;
                }
            }
            return coroutine_suspended;
        }
        thM1376exceptionOrNullimpl = Result.m1376exceptionOrNullimpl(obj);
        if (thM1376exceptionOrNullimpl != null) {
            mutableStateFlow = this._state;
            while (!mutableStateFlow.compareAndSet(mutableStateFlow.getValue(), CircuitAllRideDataContract.State.copy$default(this._state.getValue(), false, null, 2, null))) {
            }
            Channel<CircuitAllRideDataContract.SideEffect> channel3 = this._sideEffect;
            CircuitAllRideDataContract.SideEffect.ErrorToast errorToast3 = CircuitAllRideDataContract.SideEffect.ErrorToast.INSTANCE;
            c05411.L$0 = SpillingKt.nullOutSpilledVariable(telemetryFile2);
            c05411.L$1 = obj;
            c05411.L$2 = SpillingKt.nullOutSpilledVariable(thM1376exceptionOrNullimpl);
            c05411.I$0 = 0;
            c05411.label = 3;
        }
        return Unit.INSTANCE;
    }
}
