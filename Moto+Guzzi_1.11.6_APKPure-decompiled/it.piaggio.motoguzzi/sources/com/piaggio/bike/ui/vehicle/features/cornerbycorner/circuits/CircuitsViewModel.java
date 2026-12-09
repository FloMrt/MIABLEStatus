package com.piaggio.bike.ui.vehicle.features.cornerbycorner.circuits;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.ViewModelKt;
import com.facebook.internal.ServerProtocol;
import com.google.android.gms.actions.SearchIntents;
import com.piaggio.bike.base.BaseViewModel;
import com.piaggio.bike.data.manager.CornerByCornerManager;
import com.piaggio.bike.data.model.Circuit;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import javax.inject.Inject;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
import timber.log.Timber;

/* JADX INFO: compiled from: CircuitsViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\bJ\u0016\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\bH\u0082@¢\u0006\u0002\u0010\u001eJ\u000e\u0010\u001f\u001a\u00020\u000eH\u0082@¢\u0006\u0002\u0010 J\u0018\u0010!\u001a\u00020\u000e2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0082@¢\u0006\u0002\u0010$J\u0016\u0010%\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020#H\u0082@¢\u0006\u0002\u0010$R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u001cX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/circuits/CircuitsViewModel;", "Lcom/piaggio/bike/base/BaseViewModel;", "cornerByCornerManager", "Lcom/piaggio/bike/data/manager/CornerByCornerManager;", "<init>", "(Lcom/piaggio/bike/data/manager/CornerByCornerManager;)V", NotificationCompat.CATEGORY_EVENT, "Lkotlinx/coroutines/flow/SharedFlow;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/circuits/CircuitsContract$Event;", "getEvent", "()Lkotlinx/coroutines/flow/SharedFlow;", "_event", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "sendEvent", "", ServerProtocol.DIALOG_PARAM_STATE, "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/circuits/CircuitsContract$State;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "sideEffect", "Lkotlinx/coroutines/flow/Flow;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/circuits/CircuitsContract$SideEffect;", "getSideEffect", "()Lkotlinx/coroutines/flow/Flow;", "_sideEffect", "Lkotlinx/coroutines/channels/Channel;", "handleEvent", "(Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/circuits/CircuitsContract$Event;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllLocalCircuits", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchCircuits", SearchIntents.EXTRA_QUERY, "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchCircuitDetail", "circuitId", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CircuitsViewModel extends BaseViewModel {
    private final MutableSharedFlow<CircuitsContract.Event> _event;
    private final Channel<CircuitsContract.SideEffect> _sideEffect;
    private final MutableStateFlow<CircuitsContract.State> _state;
    private final CornerByCornerManager cornerByCornerManager;

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.cornerbycorner.circuits.CircuitsViewModel$fetchCircuitDetail$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CircuitsViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.cornerbycorner.circuits.CircuitsViewModel", f = "CircuitsViewModel.kt", i = {0, 0, 1, 1, 1, 1, 1}, l = {92, 99}, m = "fetchCircuitDetail", n = {"circuitId", "circuit", "circuitId", "circuit", "result", "updatedCircuits", "$i$a$-onSuccess-CircuitsViewModel$fetchCircuitDetail$3"}, nl = {93, 100}, s = {"L$0", "L$1", "L$0", "L$1", "L$3", "L$4", "I$0"}, v = 2)
    static final class C05441 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C05441(Continuation<? super C05441> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CircuitsViewModel.this.fetchCircuitDetail(null, this);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.cornerbycorner.circuits.CircuitsViewModel$fetchCircuits$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CircuitsViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.cornerbycorner.circuits.CircuitsViewModel", f = "CircuitsViewModel.kt", i = {0}, l = {78}, m = "fetchCircuits", n = {SearchIntents.EXTRA_QUERY}, nl = {79}, s = {"L$0"}, v = 2)
    static final class C05451 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C05451(Continuation<? super C05451> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CircuitsViewModel.this.fetchCircuits(null, this);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.cornerbycorner.circuits.CircuitsViewModel$getAllLocalCircuits$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CircuitsViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.cornerbycorner.circuits.CircuitsViewModel", f = "CircuitsViewModel.kt", i = {}, l = {ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT}, m = "getAllLocalCircuits", n = {}, nl = {ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT}, s = {}, v = 2)
    static final class C05461 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C05461(Continuation<? super C05461> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CircuitsViewModel.this.getAllLocalCircuits(this);
        }
    }

    @Inject
    public CircuitsViewModel(CornerByCornerManager cornerByCornerManager) {
        Intrinsics.checkNotNullParameter(cornerByCornerManager, "cornerByCornerManager");
        this.cornerByCornerManager = cornerByCornerManager;
        this._event = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this._state = StateFlowKt.MutableStateFlow(CircuitsContract.State.INSTANCE.idle());
        this._sideEffect = ChannelKt.Channel$default(0, null, null, 7, null);
        CircuitsViewModel circuitsViewModel = this;
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(circuitsViewModel), Dispatchers.getIO(), null, new AnonymousClass1(null), 2, null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(circuitsViewModel), Dispatchers.getIO(), null, new AnonymousClass2(null), 2, null);
    }

    public final SharedFlow<CircuitsContract.Event> getEvent() {
        return FlowKt.asSharedFlow(this._event);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.cornerbycorner.circuits.CircuitsViewModel$sendEvent$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CircuitsViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.cornerbycorner.circuits.CircuitsViewModel$sendEvent$1", f = "CircuitsViewModel.kt", i = {}, l = {31}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class C05471 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CircuitsContract.Event $event;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05471(CircuitsContract.Event event, Continuation<? super C05471> continuation) {
            super(2, continuation);
            this.$event = event;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CircuitsViewModel.this.new C05471(this.$event, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05471) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (CircuitsViewModel.this._event.emit(this.$event, this) == coroutine_suspended) {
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

    public final void sendEvent(CircuitsContract.Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C05471(event, null), 2, null);
    }

    public final StateFlow<CircuitsContract.State> getState() {
        return FlowKt.asStateFlow(this._state);
    }

    public final Flow<CircuitsContract.SideEffect> getSideEffect() {
        return FlowKt.receiveAsFlow(this._sideEffect);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.cornerbycorner.circuits.CircuitsViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: CircuitsViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.cornerbycorner.circuits.CircuitsViewModel$1", f = "CircuitsViewModel.kt", i = {}, l = {45}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CircuitsViewModel.this.new AnonymousClass1(continuation);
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
                SharedFlow<CircuitsContract.Event> event = CircuitsViewModel.this.getEvent();
                final CircuitsViewModel circuitsViewModel = CircuitsViewModel.this;
                this.label = 1;
                if (event.collect(new FlowCollector() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.circuits.CircuitsViewModel.1.1
                    public final Object emit(CircuitsContract.Event event2, Continuation<? super Unit> continuation) {
                        Object objHandleEvent = circuitsViewModel.handleEvent(event2, continuation);
                        return objHandleEvent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objHandleEvent : Unit.INSTANCE;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((CircuitsContract.Event) obj2, (Continuation<? super Unit>) continuation);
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

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.cornerbycorner.circuits.CircuitsViewModel$2, reason: invalid class name */
    /* JADX INFO: compiled from: CircuitsViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.cornerbycorner.circuits.CircuitsViewModel$2", f = "CircuitsViewModel.kt", i = {}, l = {53}, m = "invokeSuspend", n = {}, nl = {54}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CircuitsViewModel.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (CircuitsViewModel.this.getAllLocalCircuits(this) == coroutine_suspended) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public final Object handleEvent(CircuitsContract.Event event, Continuation<? super Unit> continuation) {
        if (event instanceof CircuitsContract.Event.LoadCircuits) {
            Object objFetchCircuits = fetchCircuits(((CircuitsContract.Event.LoadCircuits) event).getQuery(), continuation);
            return objFetchCircuits == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objFetchCircuits : Unit.INSTANCE;
        }
        if (!(event instanceof CircuitsContract.Event.FetchCircuitDetail)) {
            throw new NoWhenBranchMatchedException();
        }
        Object objFetchCircuitDetail = fetchCircuitDetail(((CircuitsContract.Event.FetchCircuitDetail) event).getCircuitId(), continuation);
        return objFetchCircuitDetail == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objFetchCircuitDetail : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object getAllLocalCircuits(Continuation<? super Unit> continuation) {
        C05461 c05461;
        Object objMo975getLocalCircuitsByCountrygIAlus;
        if (continuation instanceof C05461) {
            c05461 = (C05461) continuation;
            if ((c05461.label & Integer.MIN_VALUE) != 0) {
                c05461.label -= Integer.MIN_VALUE;
            } else {
                c05461 = new C05461(continuation);
            }
        } else {
            c05461 = new C05461(continuation);
        }
        Object obj = c05461.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c05461.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CornerByCornerManager cornerByCornerManager = this.cornerByCornerManager;
            c05461.label = 1;
            objMo975getLocalCircuitsByCountrygIAlus = cornerByCornerManager.mo975getLocalCircuitsByCountrygIAlus("", c05461);
            if (objMo975getLocalCircuitsByCountrygIAlus == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objMo975getLocalCircuitsByCountrygIAlus = ((Result) obj).getValue();
        }
        if (Result.m1380isSuccessimpl(objMo975getLocalCircuitsByCountrygIAlus)) {
            List list = (List) objMo975getLocalCircuitsByCountrygIAlus;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add((Circuit) ((Pair) it2.next()).getFirst());
            }
            ArrayList arrayList2 = arrayList;
            MutableStateFlow<CircuitsContract.State> mutableStateFlow = this._state;
            while (!mutableStateFlow.compareAndSet(mutableStateFlow.getValue(), this._state.getValue().copy(false, arrayList2))) {
            }
        }
        Throwable thM1376exceptionOrNullimpl = Result.m1376exceptionOrNullimpl(objMo975getLocalCircuitsByCountrygIAlus);
        if (thM1376exceptionOrNullimpl != null) {
            Timber.INSTANCE.e(thM1376exceptionOrNullimpl);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object fetchCircuits(String str, Continuation<? super Unit> continuation) {
        C05451 c05451;
        Object objMo969fetchCircuitsByCountrygIAlus;
        if (continuation instanceof C05451) {
            c05451 = (C05451) continuation;
            if ((c05451.label & Integer.MIN_VALUE) != 0) {
                c05451.label -= Integer.MIN_VALUE;
            } else {
                c05451 = new C05451(continuation);
            }
        } else {
            c05451 = new C05451(continuation);
        }
        Object obj = c05451.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c05451.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MutableStateFlow<CircuitsContract.State> mutableStateFlow = this._state;
            while (!mutableStateFlow.compareAndSet(mutableStateFlow.getValue(), CircuitsContract.State.copy$default(this._state.getValue(), true, null, 2, null))) {
            }
            CornerByCornerManager cornerByCornerManager = this.cornerByCornerManager;
            c05451.L$0 = SpillingKt.nullOutSpilledVariable(str);
            c05451.label = 1;
            objMo969fetchCircuitsByCountrygIAlus = cornerByCornerManager.mo969fetchCircuitsByCountrygIAlus(str, c05451);
            if (objMo969fetchCircuitsByCountrygIAlus == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objMo969fetchCircuitsByCountrygIAlus = ((Result) obj).getValue();
        }
        if (Result.m1380isSuccessimpl(objMo969fetchCircuitsByCountrygIAlus)) {
            List<Circuit> list = (List) objMo969fetchCircuitsByCountrygIAlus;
            MutableStateFlow<CircuitsContract.State> mutableStateFlow2 = this._state;
            while (!mutableStateFlow2.compareAndSet(mutableStateFlow2.getValue(), this._state.getValue().copy(false, list))) {
            }
        }
        if (Result.m1376exceptionOrNullimpl(objMo969fetchCircuitsByCountrygIAlus) != null) {
            MutableStateFlow<CircuitsContract.State> mutableStateFlow3 = this._state;
            while (!mutableStateFlow3.compareAndSet(mutableStateFlow3.getValue(), CircuitsContract.State.copy$default(this._state.getValue(), false, null, 2, null))) {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:47:0x0160  */
    /* JADX WARN: Code duplicated, block: B:56:? A[LOOP:0: B:48:0x0162->B:56:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object fetchCircuitDetail(String str, Continuation<? super Unit> continuation) {
        C05441 c05441;
        Circuit circuit;
        Object objMo967fetchCircuitDetailgIAlus;
        String str2;
        Circuit circuit2;
        Object obj;
        MutableStateFlow<CircuitsContract.State> mutableStateFlow;
        if (continuation instanceof C05441) {
            c05441 = (C05441) continuation;
            if ((c05441.label & Integer.MIN_VALUE) != 0) {
                c05441.label -= Integer.MIN_VALUE;
            } else {
                c05441 = new C05441(continuation);
            }
        } else {
            c05441 = new C05441(continuation);
        }
        Object obj2 = c05441.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c05441.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj2);
            MutableStateFlow<CircuitsContract.State> mutableStateFlow2 = this._state;
            while (!mutableStateFlow2.compareAndSet(mutableStateFlow2.getValue(), CircuitsContract.State.copy$default(this._state.getValue(), true, null, 2, null))) {
            }
            Iterator<T> it2 = this._state.getValue().getCircuits().iterator();
            do {
                if (!it2.hasNext()) {
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
                circuit = (Circuit) it2.next();
            } while (!Intrinsics.areEqual(circuit.getId(), str));
            CornerByCornerManager cornerByCornerManager = this.cornerByCornerManager;
            c05441.L$0 = SpillingKt.nullOutSpilledVariable(str);
            c05441.L$1 = SpillingKt.nullOutSpilledVariable(circuit);
            c05441.label = 1;
            objMo967fetchCircuitDetailgIAlus = cornerByCornerManager.mo967fetchCircuitDetailgIAlus(circuit, c05441);
            if (objMo967fetchCircuitDetailgIAlus != coroutine_suspended) {
                str2 = str;
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            circuit = (Circuit) c05441.L$1;
            str2 = (String) c05441.L$0;
            ResultKt.throwOnFailure(obj2);
            objMo967fetchCircuitDetailgIAlus = ((Result) obj2).getValue();
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i2 = c05441.I$0;
            obj = c05441.L$2;
            ResultKt.throwOnFailure(obj2);
        }
        objMo967fetchCircuitDetailgIAlus = obj;
        if (Result.m1376exceptionOrNullimpl(objMo967fetchCircuitDetailgIAlus) != null) {
            mutableStateFlow = this._state;
            while (!mutableStateFlow.compareAndSet(mutableStateFlow.getValue(), CircuitsContract.State.copy$default(this._state.getValue(), false, null, 2, null))) {
            }
        }
        return Unit.INSTANCE;
        if (Result.m1380isSuccessimpl(objMo967fetchCircuitDetailgIAlus)) {
            Pair pair = (Pair) objMo967fetchCircuitDetailgIAlus;
            List<Circuit> circuits = this._state.getValue().getCircuits();
            Iterator<T> it3 = circuits.iterator();
            do {
                if (!it3.hasNext()) {
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
                circuit2 = (Circuit) it3.next();
            } while (!Intrinsics.areEqual(circuit2.getId(), ((Circuit) pair.getFirst()).getId()));
            circuit2.setNeedUpdate(false);
            MutableStateFlow<CircuitsContract.State> mutableStateFlow3 = this._state;
            while (!mutableStateFlow3.compareAndSet(mutableStateFlow3.getValue(), this._state.getValue().copy(false, circuits))) {
            }
            Channel<CircuitsContract.SideEffect> channel = this._sideEffect;
            CircuitsContract.SideEffect.OpenCircuitDetail openCircuitDetail = new CircuitsContract.SideEffect.OpenCircuitDetail((Circuit) pair.getFirst());
            c05441.L$0 = SpillingKt.nullOutSpilledVariable(str2);
            c05441.L$1 = SpillingKt.nullOutSpilledVariable(circuit);
            c05441.L$2 = objMo967fetchCircuitDetailgIAlus;
            c05441.L$3 = SpillingKt.nullOutSpilledVariable(pair);
            c05441.L$4 = SpillingKt.nullOutSpilledVariable(circuits);
            c05441.I$0 = 0;
            c05441.label = 2;
            if (channel.send(openCircuitDetail, c05441) != coroutine_suspended) {
                obj = objMo967fetchCircuitDetailgIAlus;
                objMo967fetchCircuitDetailgIAlus = obj;
            }
            return coroutine_suspended;
        }
        if (Result.m1376exceptionOrNullimpl(objMo967fetchCircuitDetailgIAlus) != null) {
            mutableStateFlow = this._state;
            while (!mutableStateFlow.compareAndSet(mutableStateFlow.getValue(), CircuitsContract.State.copy$default(this._state.getValue(), false, null, 2, null))) {
            }
        }
        return Unit.INSTANCE;
    }
}
