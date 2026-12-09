package com.piaggio.bike.ui.vehicle.features.cornerbycorner;

import androidx.core.app.NotificationCompat;
import androidx.lifecycle.ViewModelKt;
import com.facebook.internal.ServerProtocol;
import com.piaggio.bike.base.BaseViewModel;
import javax.inject.Inject;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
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

/* JADX INFO: compiled from: CornerByCornerViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0006J\u0016\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0006H\u0082@¢\u0006\u0002\u0010\u001cR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u001aX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/CornerByCornerViewModel;", "Lcom/piaggio/bike/base/BaseViewModel;", "<init>", "()V", NotificationCompat.CATEGORY_EVENT, "Lkotlinx/coroutines/flow/SharedFlow;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/CornerByCornerContract$Event;", "getEvent", "()Lkotlinx/coroutines/flow/SharedFlow;", "_event", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "sendEvent", "", ServerProtocol.DIALOG_PARAM_STATE, "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/CornerByCornerContract$State;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "sideEffect", "Lkotlinx/coroutines/flow/Flow;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/CornerByCornerContract$SideEffect;", "getSideEffect", "()Lkotlinx/coroutines/flow/Flow;", "_sideEffect", "Lkotlinx/coroutines/channels/Channel;", "handleEvent", "(Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/CornerByCornerContract$Event;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CornerByCornerViewModel extends BaseViewModel {
    private final MutableSharedFlow<CornerByCornerContract.Event> _event = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
    private final MutableStateFlow<CornerByCornerContract.State> _state = StateFlowKt.MutableStateFlow(CornerByCornerContract.State.INSTANCE.idle());
    private final Channel<CornerByCornerContract.SideEffect> _sideEffect = ChannelKt.Channel$default(0, null, null, 7, null);

    @Inject
    public CornerByCornerViewModel() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new AnonymousClass1(null), 2, null);
    }

    public final SharedFlow<CornerByCornerContract.Event> getEvent() {
        return FlowKt.asSharedFlow(this._event);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.cornerbycorner.CornerByCornerViewModel$sendEvent$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CornerByCornerViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.cornerbycorner.CornerByCornerViewModel$sendEvent$1", f = "CornerByCornerViewModel.kt", i = {}, l = {29}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class C05401 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CornerByCornerContract.Event $event;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05401(CornerByCornerContract.Event event, Continuation<? super C05401> continuation) {
            super(2, continuation);
            this.$event = event;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CornerByCornerViewModel.this.new C05401(this.$event, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05401) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (CornerByCornerViewModel.this._event.emit(this.$event, this) == coroutine_suspended) {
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

    public final void sendEvent(CornerByCornerContract.Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C05401(event, null), 2, null);
    }

    public final StateFlow<CornerByCornerContract.State> getState() {
        return FlowKt.asStateFlow(this._state);
    }

    public final Flow<CornerByCornerContract.SideEffect> getSideEffect() {
        return FlowKt.receiveAsFlow(this._sideEffect);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.cornerbycorner.CornerByCornerViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: CornerByCornerViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.cornerbycorner.CornerByCornerViewModel$1", f = "CornerByCornerViewModel.kt", i = {}, l = {43}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CornerByCornerViewModel.this.new AnonymousClass1(continuation);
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
                SharedFlow<CornerByCornerContract.Event> event = CornerByCornerViewModel.this.getEvent();
                final CornerByCornerViewModel cornerByCornerViewModel = CornerByCornerViewModel.this;
                this.label = 1;
                if (event.collect(new FlowCollector() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.CornerByCornerViewModel.1.1
                    public final Object emit(CornerByCornerContract.Event event2, Continuation<? super Unit> continuation) {
                        Object objHandleEvent = cornerByCornerViewModel.handleEvent(event2, continuation);
                        return objHandleEvent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objHandleEvent : Unit.INSTANCE;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((CornerByCornerContract.Event) obj2, (Continuation<? super Unit>) continuation);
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
    public final Object handleEvent(CornerByCornerContract.Event event, Continuation<? super Unit> continuation) {
        CornerByCornerContract.State value;
        CornerByCornerContract.State value2;
        CornerByCornerContract.State value3;
        CornerByCornerContract.State value4;
        CornerByCornerContract.State value5;
        CornerByCornerContract.State value6;
        if (!(event instanceof CornerByCornerContract.Event.ShowCircuits)) {
            if (!(event instanceof CornerByCornerContract.Event.ShowCircuitSettings)) {
                if (!(event instanceof CornerByCornerContract.Event.UpdateCircuitDetail)) {
                    if (!(event instanceof CornerByCornerContract.Event.ShowCircuitHistory)) {
                        if (!(event instanceof CornerByCornerContract.Event.UpdateBestLap)) {
                            if (!(event instanceof CornerByCornerContract.Event.ShowCircuitUpload)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            MutableStateFlow<CornerByCornerContract.State> mutableStateFlow = this._state;
                            do {
                                value = mutableStateFlow.getValue();
                            } while (!mutableStateFlow.compareAndSet(value, CornerByCornerContract.State.copy$default(value, 2, null, null, 6, null)));
                        } else {
                            MutableStateFlow<CornerByCornerContract.State> mutableStateFlow2 = this._state;
                            do {
                                value2 = mutableStateFlow2.getValue();
                            } while (!mutableStateFlow2.compareAndSet(value2, CornerByCornerContract.State.copy$default(value2, 0, null, ((CornerByCornerContract.Event.UpdateBestLap) event).getLapTime(), 3, null)));
                        }
                    } else {
                        MutableStateFlow<CornerByCornerContract.State> mutableStateFlow3 = this._state;
                        do {
                            value3 = mutableStateFlow3.getValue();
                        } while (!mutableStateFlow3.compareAndSet(value3, CornerByCornerContract.State.copy$default(value3, 1, null, null, 6, null)));
                    }
                } else {
                    MutableStateFlow<CornerByCornerContract.State> mutableStateFlow4 = this._state;
                    do {
                        value4 = mutableStateFlow4.getValue();
                    } while (!mutableStateFlow4.compareAndSet(value4, CornerByCornerContract.State.copy$default(value4, 0, ((CornerByCornerContract.Event.UpdateCircuitDetail) event).getCircuitDetail(), null, 5, null)));
                }
            } else {
                MutableStateFlow<CornerByCornerContract.State> mutableStateFlow5 = this._state;
                do {
                    value5 = mutableStateFlow5.getValue();
                } while (!mutableStateFlow5.compareAndSet(value5, CornerByCornerContract.State.copy$default(value5, 0, null, null, 4, null)));
            }
        } else {
            MutableStateFlow<CornerByCornerContract.State> mutableStateFlow6 = this._state;
            do {
                value6 = mutableStateFlow6.getValue();
            } while (!mutableStateFlow6.compareAndSet(value6, CornerByCornerContract.State.copy$default(value6, -1, null, null, 6, null)));
        }
        return Unit.INSTANCE;
    }
}
