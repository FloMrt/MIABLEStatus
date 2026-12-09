package com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.section;

import androidx.core.app.NotificationCompat;
import androidx.lifecycle.ViewModelKt;
import com.facebook.internal.ServerProtocol;
import com.piaggio.bike.base.BaseViewModel;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.manager.CornerByCornerManager;
import com.piaggio.bike.data.model.CircuitDetail;
import com.piaggio.bike.data.model.CornerByCornerParameterType;
import java.util.ArrayList;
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

/* JADX INFO: compiled from: CircuitSectionSettingViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\bJ\u0016\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\bH\u0082@¢\u0006\u0002\u0010\u001eJ\u000e\u0010\u001f\u001a\u00020\u000eH\u0082@¢\u0006\u0002\u0010 J\u0016\u0010!\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020#H\u0082@¢\u0006\u0002\u0010$R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u001cX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/section/CircuitSectionSettingViewModel;", "Lcom/piaggio/bike/base/BaseViewModel;", "cornerManager", "Lcom/piaggio/bike/data/manager/CornerByCornerManager;", "<init>", "(Lcom/piaggio/bike/data/manager/CornerByCornerManager;)V", NotificationCompat.CATEGORY_EVENT, "Lkotlinx/coroutines/flow/SharedFlow;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/section/CircuitSectionSettingContract$Event;", "getEvent", "()Lkotlinx/coroutines/flow/SharedFlow;", "_event", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "sendEvent", "", ServerProtocol.DIALOG_PARAM_STATE, "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/section/CircuitSectionSettingContract$State;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "sideEffect", "Lkotlinx/coroutines/flow/Flow;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/section/CircuitSectionSettingContract$SideEffect;", "getSideEffect", "()Lkotlinx/coroutines/flow/Flow;", "_sideEffect", "Lkotlinx/coroutines/channels/Channel;", "handleEvent", "(Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/section/CircuitSectionSettingContract$Event;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchSettingsToHide", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchCircuitDetail", "id", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CircuitSectionSettingViewModel extends BaseViewModel {
    private final MutableSharedFlow<CircuitSectionSettingContract.Event> _event;
    private final Channel<CircuitSectionSettingContract.SideEffect> _sideEffect;
    private final MutableStateFlow<CircuitSectionSettingContract.State> _state;
    private final CornerByCornerManager cornerManager;

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.section.CircuitSectionSettingViewModel$fetchCircuitDetail$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CircuitSectionSettingViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.section.CircuitSectionSettingViewModel", f = "CircuitSectionSettingViewModel.kt", i = {0}, l = {78}, m = "fetchCircuitDetail", n = {"id"}, nl = {79}, s = {"L$0"}, v = 2)
    static final class C05621 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C05621(Continuation<? super C05621> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CircuitSectionSettingViewModel.this.fetchCircuitDetail(null, this);
        }
    }

    @Inject
    public CircuitSectionSettingViewModel(CornerByCornerManager cornerManager) {
        Intrinsics.checkNotNullParameter(cornerManager, "cornerManager");
        this.cornerManager = cornerManager;
        this._event = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this._state = StateFlowKt.MutableStateFlow(CircuitSectionSettingContract.State.INSTANCE.idle());
        this._sideEffect = ChannelKt.Channel$default(0, null, null, 7, null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new AnonymousClass1(null), 2, null);
    }

    public final SharedFlow<CircuitSectionSettingContract.Event> getEvent() {
        return FlowKt.asSharedFlow(this._event);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.section.CircuitSectionSettingViewModel$sendEvent$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CircuitSectionSettingViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.section.CircuitSectionSettingViewModel$sendEvent$1", f = "CircuitSectionSettingViewModel.kt", i = {}, l = {34}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class C05631 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CircuitSectionSettingContract.Event $event;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05631(CircuitSectionSettingContract.Event event, Continuation<? super C05631> continuation) {
            super(2, continuation);
            this.$event = event;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CircuitSectionSettingViewModel.this.new C05631(this.$event, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05631) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (CircuitSectionSettingViewModel.this._event.emit(this.$event, this) == coroutine_suspended) {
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

    public final void sendEvent(CircuitSectionSettingContract.Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C05631(event, null), 2, null);
    }

    public final StateFlow<CircuitSectionSettingContract.State> getState() {
        return FlowKt.asStateFlow(this._state);
    }

    public final Flow<CircuitSectionSettingContract.SideEffect> getSideEffect() {
        return FlowKt.receiveAsFlow(this._sideEffect);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.section.CircuitSectionSettingViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: CircuitSectionSettingViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.section.CircuitSectionSettingViewModel$1", f = "CircuitSectionSettingViewModel.kt", i = {}, l = {48}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CircuitSectionSettingViewModel.this.new AnonymousClass1(continuation);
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
                SharedFlow<CircuitSectionSettingContract.Event> event = CircuitSectionSettingViewModel.this.getEvent();
                final CircuitSectionSettingViewModel circuitSectionSettingViewModel = CircuitSectionSettingViewModel.this;
                this.label = 1;
                if (event.collect(new FlowCollector() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.section.CircuitSectionSettingViewModel.1.1
                    public final Object emit(CircuitSectionSettingContract.Event event2, Continuation<? super Unit> continuation) {
                        Object objHandleEvent = circuitSectionSettingViewModel.handleEvent(event2, continuation);
                        return objHandleEvent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objHandleEvent : Unit.INSTANCE;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((CircuitSectionSettingContract.Event) obj2, (Continuation<? super Unit>) continuation);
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
    public final Object handleEvent(CircuitSectionSettingContract.Event event, Continuation<? super Unit> continuation) {
        if (event instanceof CircuitSectionSettingContract.Event.FetchCircuitDetail) {
            Object objFetchCircuitDetail = fetchCircuitDetail(((CircuitSectionSettingContract.Event.FetchCircuitDetail) event).getId(), continuation);
            return objFetchCircuitDetail == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objFetchCircuitDetail : Unit.INSTANCE;
        }
        if (!(event instanceof CircuitSectionSettingContract.Event.FetchSettingsToHide)) {
            throw new NoWhenBranchMatchedException();
        }
        Object objFetchSettingsToHide = fetchSettingsToHide(continuation);
        return objFetchSettingsToHide == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objFetchSettingsToHide : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object fetchSettingsToHide(Continuation<? super Unit> continuation) {
        ArrayList arrayList = new ArrayList();
        DataManager.CbcSettingsState cbcSettingsStateCheckCbcSetting = DataManager.INSTANCE.checkCbcSetting();
        if (!cbcSettingsStateCheckCbcSetting.isCbcEngine()) {
            CollectionsKt.addAll(arrayList, CornerByCornerParameterType.INSTANCE.getRACE_PACK_SETTINGS());
        } else if (!cbcSettingsStateCheckCbcSetting.isCbcSuspension()) {
            CollectionsKt.addAll(arrayList, CornerByCornerParameterType.INSTANCE.getSUSPENSION_PACK_SETTINGS());
        }
        MutableStateFlow<CircuitSectionSettingContract.State> mutableStateFlow = this._state;
        while (!mutableStateFlow.compareAndSet(mutableStateFlow.getValue(), CircuitSectionSettingContract.State.copy$default(this._state.getValue(), false, null, arrayList, 3, null))) {
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object fetchCircuitDetail(String str, Continuation<? super Unit> continuation) {
        C05621 c05621;
        Object objMo972getCircuitByIdgIAlus;
        if (continuation instanceof C05621) {
            c05621 = (C05621) continuation;
            if ((c05621.label & Integer.MIN_VALUE) != 0) {
                c05621.label -= Integer.MIN_VALUE;
            } else {
                c05621 = new C05621(continuation);
            }
        } else {
            c05621 = new C05621(continuation);
        }
        Object obj = c05621.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c05621.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MutableStateFlow<CircuitSectionSettingContract.State> mutableStateFlow = this._state;
            while (!mutableStateFlow.compareAndSet(mutableStateFlow.getValue(), CircuitSectionSettingContract.State.copy$default(this._state.getValue(), true, null, null, 6, null))) {
            }
            CornerByCornerManager cornerByCornerManager = this.cornerManager;
            c05621.L$0 = SpillingKt.nullOutSpilledVariable(str);
            c05621.label = 1;
            objMo972getCircuitByIdgIAlus = cornerByCornerManager.mo972getCircuitByIdgIAlus(str, c05621);
            if (objMo972getCircuitByIdgIAlus == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objMo972getCircuitByIdgIAlus = ((Result) obj).getValue();
        }
        if (Result.m1380isSuccessimpl(objMo972getCircuitByIdgIAlus)) {
            Pair pair = (Pair) objMo972getCircuitByIdgIAlus;
            MutableStateFlow<CircuitSectionSettingContract.State> mutableStateFlow2 = this._state;
            while (!mutableStateFlow2.compareAndSet(mutableStateFlow2.getValue(), CircuitSectionSettingContract.State.copy$default(this._state.getValue(), false, (CircuitDetail) pair.getSecond(), null, 4, null))) {
            }
        }
        if (Result.m1376exceptionOrNullimpl(objMo972getCircuitByIdgIAlus) != null) {
            MutableStateFlow<CircuitSectionSettingContract.State> mutableStateFlow3 = this._state;
            while (!mutableStateFlow3.compareAndSet(mutableStateFlow3.getValue(), CircuitSectionSettingContract.State.copy$default(this._state.getValue(), false, null, null, 6, null))) {
            }
        }
        return Unit.INSTANCE;
    }
}
