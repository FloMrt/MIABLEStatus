package com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.ViewModelKt;
import com.facebook.internal.ServerProtocol;
import com.piaggio.bike.base.BaseViewModel;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.manager.CornerByCornerManager;
import com.piaggio.bike.data.model.CircuitDetail;
import com.piaggio.bike.data.model.CornerByCornerSetting;
import java.util.List;
import javax.inject.Inject;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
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

/* JADX INFO: compiled from: CircuitSettingViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\bJ\u0016\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\bH\u0082@¢\u0006\u0002\u0010\u001eJ\u0016\u0010\u001f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020!H\u0082@¢\u0006\u0002\u0010\"J\u001e\u0010#\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0082@¢\u0006\u0002\u0010(J\u000e\u0010)\u001a\u00020\u000eH\u0082@¢\u0006\u0002\u0010*J\u000e\u0010+\u001a\u00020\u000eH\u0082@¢\u0006\u0002\u0010*R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u001cX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/CircuitSettingViewModel;", "Lcom/piaggio/bike/base/BaseViewModel;", "cornerManager", "Lcom/piaggio/bike/data/manager/CornerByCornerManager;", "<init>", "(Lcom/piaggio/bike/data/manager/CornerByCornerManager;)V", NotificationCompat.CATEGORY_EVENT, "Lkotlinx/coroutines/flow/SharedFlow;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/CircuitSettingContract$Event;", "getEvent", "()Lkotlinx/coroutines/flow/SharedFlow;", "_event", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "sendEvent", "", ServerProtocol.DIALOG_PARAM_STATE, "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/CircuitSettingContract$State;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "sideEffect", "Lkotlinx/coroutines/flow/Flow;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/CircuitSettingContract$SideEffect;", "getSideEffect", "()Lkotlinx/coroutines/flow/Flow;", "_sideEffect", "Lkotlinx/coroutines/channels/Channel;", "handleEvent", "(Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/CircuitSettingContract$Event;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleSaveChanges", "isForceSave", "", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchCircuitDetail", "id", "", "cornerByCornerSetting", "Lcom/piaggio/bike/data/model/CornerByCornerSetting;", "(Ljava/lang/String;Lcom/piaggio/bike/data/model/CornerByCornerSetting;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "compareSettingsBeforeExit", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchSettingsAccess", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CircuitSettingViewModel extends BaseViewModel {
    private final MutableSharedFlow<CircuitSettingContract.Event> _event;
    private final Channel<CircuitSettingContract.SideEffect> _sideEffect;
    private final MutableStateFlow<CircuitSettingContract.State> _state;
    private final CornerByCornerManager cornerManager;

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.CircuitSettingViewModel$compareSettingsBeforeExit$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CircuitSettingViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.CircuitSettingViewModel", f = "CircuitSettingViewModel.kt", i = {1, 2}, l = {137, 140, 150}, m = "compareSettingsBeforeExit", n = {"isSettingsSaved", "isSettingsSaved"}, nl = {154, 141, 154}, s = {"L$0", "L$0"}, v = 2)
    static final class C05581 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C05581(Continuation<? super C05581> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CircuitSettingViewModel.this.compareSettingsBeforeExit(this);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.CircuitSettingViewModel$fetchCircuitDetail$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CircuitSettingViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.CircuitSettingViewModel", f = "CircuitSettingViewModel.kt", i = {0, 0}, l = {123}, m = "fetchCircuitDetail", n = {"id", "cornerByCornerSetting"}, nl = {124}, s = {"L$0", "L$1"}, v = 2)
    static final class C05591 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C05591(Continuation<? super C05591> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CircuitSettingViewModel.this.fetchCircuitDetail(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.CircuitSettingViewModel$handleEvent$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CircuitSettingViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.CircuitSettingViewModel", f = "CircuitSettingViewModel.kt", i = {0, 1, 2, 3, 4, 5, 5, 6, 7}, l = {53, ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT, ConstraintLayout.LayoutParams.Table.GUIDELINE_USE_RTL, 73, 75, 80, 92, 93}, m = "handleEvent", n = {NotificationCompat.CATEGORY_EVENT, NotificationCompat.CATEGORY_EVENT, NotificationCompat.CATEGORY_EVENT, NotificationCompat.CATEGORY_EVENT, NotificationCompat.CATEGORY_EVENT, NotificationCompat.CATEGORY_EVENT, "pushed", NotificationCompat.CATEGORY_EVENT, NotificationCompat.CATEGORY_EVENT}, nl = {95, ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT, 95, 74, 79, 88, 95, 95}, s = {"L$0", "L$0", "L$0", "L$0", "L$0", "L$0", "I$0", "L$0", "L$0"}, v = 2)
    static final class C05601 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C05601(Continuation<? super C05601> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CircuitSettingViewModel.this.handleEvent(null, this);
        }
    }

    @Inject
    public CircuitSettingViewModel(CornerByCornerManager cornerManager) {
        Intrinsics.checkNotNullParameter(cornerManager, "cornerManager");
        this.cornerManager = cornerManager;
        this._event = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this._state = StateFlowKt.MutableStateFlow(CircuitSettingContract.State.INSTANCE.idle());
        this._sideEffect = ChannelKt.Channel$default(0, null, null, 7, null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new AnonymousClass1(null), 2, null);
    }

    public final SharedFlow<CircuitSettingContract.Event> getEvent() {
        return FlowKt.asSharedFlow(this._event);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.CircuitSettingViewModel$sendEvent$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CircuitSettingViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.CircuitSettingViewModel$sendEvent$1", f = "CircuitSettingViewModel.kt", i = {}, l = {32}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class C05611 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CircuitSettingContract.Event $event;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05611(CircuitSettingContract.Event event, Continuation<? super C05611> continuation) {
            super(2, continuation);
            this.$event = event;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CircuitSettingViewModel.this.new C05611(this.$event, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05611) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (CircuitSettingViewModel.this._event.emit(this.$event, this) == coroutine_suspended) {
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

    public final void sendEvent(CircuitSettingContract.Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C05611(event, null), 2, null);
    }

    public final StateFlow<CircuitSettingContract.State> getState() {
        return FlowKt.asStateFlow(this._state);
    }

    public final Flow<CircuitSettingContract.SideEffect> getSideEffect() {
        return FlowKt.receiveAsFlow(this._sideEffect);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.CircuitSettingViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: CircuitSettingViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.CircuitSettingViewModel$1", f = "CircuitSettingViewModel.kt", i = {}, l = {46}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CircuitSettingViewModel.this.new AnonymousClass1(continuation);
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
                SharedFlow<CircuitSettingContract.Event> event = CircuitSettingViewModel.this.getEvent();
                final CircuitSettingViewModel circuitSettingViewModel = CircuitSettingViewModel.this;
                this.label = 1;
                if (event.collect(new FlowCollector() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.CircuitSettingViewModel.1.1
                    public final Object emit(CircuitSettingContract.Event event2, Continuation<? super Unit> continuation) {
                        Object objHandleEvent = circuitSettingViewModel.handleEvent(event2, continuation);
                        return objHandleEvent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objHandleEvent : Unit.INSTANCE;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((CircuitSettingContract.Event) obj2, (Continuation<? super Unit>) continuation);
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
    /* JADX WARN: Code duplicated, block: B:115:? A[LOOP:1: B:51:0x011e->B:115:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x019c A[Catch: all -> 0x0069, TryCatch #0 {all -> 0x0069, blocks: (B:15:0x004c, B:18:0x0055, B:71:0x01e0, B:74:0x01eb, B:78:0x01f5, B:80:0x01f9, B:82:0x0202, B:81:0x01fe, B:21:0x0064, B:66:0x0190, B:68:0x019c, B:63:0x0183), top: B:111:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x01de  */
    /* JADX WARN: Code duplicated, block: B:71:0x01e0 A[Catch: all -> 0x0069, PHI: r0 r2
      0x01e0: PHI (r0v32 com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.CircuitSettingContract$Event) = 
      (r0v24 com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.CircuitSettingContract$Event)
      (r0v34 com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.CircuitSettingContract$Event)
     binds: [B:69:0x01dc, B:18:0x0055] A[DONT_GENERATE, DONT_INLINE]
      0x01e0: PHI (r2v36 java.lang.Object) = (r2v34 java.lang.Object), (r2v42 java.lang.Object) binds: [B:69:0x01dc, B:18:0x0055] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0069, blocks: (B:15:0x004c, B:18:0x0055, B:71:0x01e0, B:74:0x01eb, B:78:0x01f5, B:80:0x01f9, B:82:0x0202, B:81:0x01fe, B:21:0x0064, B:66:0x0190, B:68:0x019c, B:63:0x0183), top: B:111:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:76:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:77:0x01f4 A[PHI: r0
      0x01f4: PHI (r0v27 com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.CircuitSettingContract$Event) = 
      (r0v24 com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.CircuitSettingContract$Event)
      (r0v32 com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.CircuitSettingContract$Event)
     binds: [B:67:0x019a, B:75:0x01f1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:80:0x01f9 A[Catch: all -> 0x0069, TryCatch #0 {all -> 0x0069, blocks: (B:15:0x004c, B:18:0x0055, B:71:0x01e0, B:74:0x01eb, B:78:0x01f5, B:80:0x01f9, B:82:0x0202, B:81:0x01fe, B:21:0x0064, B:66:0x0190, B:68:0x019c, B:63:0x0183), top: B:111:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x01fe A[Catch: all -> 0x0069, TryCatch #0 {all -> 0x0069, blocks: (B:15:0x004c, B:18:0x0055, B:71:0x01e0, B:74:0x01eb, B:78:0x01f5, B:80:0x01f9, B:82:0x0202, B:81:0x01fe, B:21:0x0064, B:66:0x0190, B:68:0x019c, B:63:0x0183), top: B:111:0x0029 }] */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0297, code lost:
    
        if (fetchSettingsAccess(r3) == r4) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a5, code lost:
    
        if (fetchCircuitDetail(r5, r2, r3) == r4) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0151, code lost:
    
        if (r0.send(r1, r3) == r4) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0211, code lost:
    
        if (r2.send(r5, r3) == r4) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x027b, code lost:
    
        if (compareSettingsBeforeExit(r3) == r4) goto L106;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object handleEvent(CircuitSettingContract.Event event, Continuation<? super Unit> continuation) {
        C05601 c05601;
        MutableStateFlow<CircuitSettingContract.State> mutableStateFlow;
        Object objMo977pushSettingBWLJW6A;
        CircuitSettingContract.SideEffect.SaveAndPushFail saveAndPushFail;
        Object objBoxBoolean;
        CircuitSettingContract.Event event2 = event;
        if (continuation instanceof C05601) {
            c05601 = (C05601) continuation;
            if ((c05601.label & Integer.MIN_VALUE) != 0) {
                c05601.label -= Integer.MIN_VALUE;
            } else {
                c05601 = new C05601(continuation);
            }
        } else {
            c05601 = new C05601(continuation);
        }
        Object obj = c05601.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = 1;
        try {
            switch (c05601.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    if (!(event2 instanceof CircuitSettingContract.Event.FetchCircuitDetail)) {
                        if (!(event2 instanceof CircuitSettingContract.Event.UpdateCornerByCornerSetting)) {
                            if (!(event2 instanceof CircuitSettingContract.Event.SaveChanges)) {
                                if (!(event2 instanceof CircuitSettingContract.Event.SaveAndPushChanges)) {
                                    if (Intrinsics.areEqual(event2, CircuitSettingContract.Event.CompareSettingsBeforeExit.INSTANCE)) {
                                        c05601.L$0 = SpillingKt.nullOutSpilledVariable(event2);
                                        c05601.label = 7;
                                    } else {
                                        if (!Intrinsics.areEqual(event2, CircuitSettingContract.Event.FetchSettingsAccess.INSTANCE)) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        c05601.L$0 = SpillingKt.nullOutSpilledVariable(event2);
                                        c05601.label = 8;
                                    }
                                    break;
                                } else {
                                    MutableStateFlow<CircuitSettingContract.State> mutableStateFlow2 = this._state;
                                    while (!mutableStateFlow2.compareAndSet(mutableStateFlow2.getValue(), CircuitSettingContract.State.copy$default(getState().getValue(), true, null, null, false, false, 30, null))) {
                                    }
                                    c05601.L$0 = event2;
                                    c05601.label = 4;
                                    if (handleSaveChanges(false, c05601) != coroutine_suspended) {
                                        if (DataManager.INSTANCE.getAppStatus().isVehicleConnectedState()) {
                                            i = 0;
                                            Channel<CircuitSettingContract.SideEffect> channel = this._sideEffect;
                                            if (i != 0) {
                                                saveAndPushFail = CircuitSettingContract.SideEffect.SaveAndPushSuccess.INSTANCE;
                                            } else {
                                                saveAndPushFail = CircuitSettingContract.SideEffect.SaveAndPushFail.INSTANCE;
                                            }
                                            c05601.L$0 = SpillingKt.nullOutSpilledVariable(event2);
                                            c05601.I$0 = i;
                                            c05601.label = 6;
                                            break;
                                        } else {
                                            CornerByCornerManager cornerByCornerManager = this.cornerManager;
                                            Context context = ((CircuitSettingContract.Event.SaveAndPushChanges) event2).getContext();
                                            CornerByCornerSetting cornerByCornerSetting = getState().getValue().getCornerByCornerSetting();
                                            Intrinsics.checkNotNull(cornerByCornerSetting);
                                            String circuitId = cornerByCornerSetting.getCircuitId();
                                            CornerByCornerSetting cornerByCornerSetting2 = getState().getValue().getCornerByCornerSetting();
                                            Intrinsics.checkNotNull(cornerByCornerSetting2);
                                            String id = cornerByCornerSetting2.getId();
                                            c05601.L$0 = SpillingKt.nullOutSpilledVariable(event2);
                                            c05601.label = 5;
                                            objMo977pushSettingBWLJW6A = cornerByCornerManager.mo977pushSettingBWLJW6A(context, circuitId, id, c05601);
                                            if (objMo977pushSettingBWLJW6A == coroutine_suspended) {
                                                objBoxBoolean = Boxing.boxBoolean(false);
                                                if (Result.m1379isFailureimpl(objMo977pushSettingBWLJW6A)) {
                                                    objMo977pushSettingBWLJW6A = objBoxBoolean;
                                                }
                                                if (!((Boolean) objMo977pushSettingBWLJW6A).booleanValue()) {
                                                    i = 0;
                                                }
                                                Channel<CircuitSettingContract.SideEffect> channel2 = this._sideEffect;
                                                if (i != 0) {
                                                    saveAndPushFail = CircuitSettingContract.SideEffect.SaveAndPushSuccess.INSTANCE;
                                                } else {
                                                    saveAndPushFail = CircuitSettingContract.SideEffect.SaveAndPushFail.INSTANCE;
                                                }
                                                c05601.L$0 = SpillingKt.nullOutSpilledVariable(event2);
                                                c05601.I$0 = i;
                                                c05601.label = 6;
                                                break;
                                            }
                                        }
                                    }
                                }
                            } else {
                                MutableStateFlow<CircuitSettingContract.State> mutableStateFlow3 = this._state;
                                while (!mutableStateFlow3.compareAndSet(mutableStateFlow3.getValue(), CircuitSettingContract.State.copy$default(this._state.getValue(), true, null, null, false, false, 30, null))) {
                                }
                                boolean zIsForceSave = ((CircuitSettingContract.Event.SaveChanges) event2).isForceSave();
                                c05601.L$0 = SpillingKt.nullOutSpilledVariable(event2);
                                c05601.label = 2;
                                if (handleSaveChanges(zIsForceSave, c05601) != coroutine_suspended) {
                                    CircuitSettingContract.Event event3 = event2;
                                    mutableStateFlow = this._state;
                                    while (!mutableStateFlow.compareAndSet(mutableStateFlow.getValue(), CircuitSettingContract.State.copy$default(this._state.getValue(), false, null, null, false, false, 30, null))) {
                                    }
                                    Channel<CircuitSettingContract.SideEffect> channel3 = this._sideEffect;
                                    CircuitSettingContract.SideEffect.SaveChangesSuccess saveChangesSuccess = CircuitSettingContract.SideEffect.SaveChangesSuccess.INSTANCE;
                                    c05601.L$0 = SpillingKt.nullOutSpilledVariable(event3);
                                    c05601.label = 3;
                                }
                                break;
                            }
                        } else {
                            MutableStateFlow<CircuitSettingContract.State> mutableStateFlow4 = this._state;
                            while (!mutableStateFlow4.compareAndSet(mutableStateFlow4.getValue(), CircuitSettingContract.State.copy$default(this._state.getValue(), false, null, ((CircuitSettingContract.Event.UpdateCornerByCornerSetting) event2).getCornerByCornerSetting(), false, false, 27, null))) {
                            }
                        }
                        return Unit.INSTANCE;
                    }
                    CircuitSettingContract.Event.FetchCircuitDetail fetchCircuitDetail = (CircuitSettingContract.Event.FetchCircuitDetail) event2;
                    String id2 = fetchCircuitDetail.getId();
                    CornerByCornerSetting cornerByCornerSetting3 = fetchCircuitDetail.getCornerByCornerSetting();
                    c05601.L$0 = SpillingKt.nullOutSpilledVariable(event2);
                    c05601.label = 1;
                    break;
                    return coroutine_suspended;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                case 2:
                    event2 = (CircuitSettingContract.Event) c05601.L$0;
                    ResultKt.throwOnFailure(obj);
                    CircuitSettingContract.Event event4 = event2;
                    mutableStateFlow = this._state;
                    while (!mutableStateFlow.compareAndSet(mutableStateFlow.getValue(), CircuitSettingContract.State.copy$default(this._state.getValue(), false, null, null, false, false, 30, null))) {
                    }
                    Channel<CircuitSettingContract.SideEffect> channel4 = this._sideEffect;
                    CircuitSettingContract.SideEffect.SaveChangesSuccess saveChangesSuccess2 = CircuitSettingContract.SideEffect.SaveChangesSuccess.INSTANCE;
                    c05601.L$0 = SpillingKt.nullOutSpilledVariable(event4);
                    c05601.label = 3;
                    break;
                case 3:
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                case 4:
                    event2 = (CircuitSettingContract.Event) c05601.L$0;
                    ResultKt.throwOnFailure(obj);
                    if (DataManager.INSTANCE.getAppStatus().isVehicleConnectedState()) {
                        i = 0;
                        Channel<CircuitSettingContract.SideEffect> channel5 = this._sideEffect;
                        if (i != 0) {
                            saveAndPushFail = CircuitSettingContract.SideEffect.SaveAndPushSuccess.INSTANCE;
                        } else {
                            saveAndPushFail = CircuitSettingContract.SideEffect.SaveAndPushFail.INSTANCE;
                        }
                        c05601.L$0 = SpillingKt.nullOutSpilledVariable(event2);
                        c05601.I$0 = i;
                        c05601.label = 6;
                        break;
                    } else {
                        CornerByCornerManager cornerByCornerManager2 = this.cornerManager;
                        Context context2 = ((CircuitSettingContract.Event.SaveAndPushChanges) event2).getContext();
                        CornerByCornerSetting cornerByCornerSetting4 = getState().getValue().getCornerByCornerSetting();
                        Intrinsics.checkNotNull(cornerByCornerSetting4);
                        String circuitId2 = cornerByCornerSetting4.getCircuitId();
                        CornerByCornerSetting cornerByCornerSetting5 = getState().getValue().getCornerByCornerSetting();
                        Intrinsics.checkNotNull(cornerByCornerSetting5);
                        String id3 = cornerByCornerSetting5.getId();
                        c05601.L$0 = SpillingKt.nullOutSpilledVariable(event2);
                        c05601.label = 5;
                        objMo977pushSettingBWLJW6A = cornerByCornerManager2.mo977pushSettingBWLJW6A(context2, circuitId2, id3, c05601);
                        if (objMo977pushSettingBWLJW6A == coroutine_suspended) {
                            objBoxBoolean = Boxing.boxBoolean(false);
                            if (Result.m1379isFailureimpl(objMo977pushSettingBWLJW6A)) {
                                objMo977pushSettingBWLJW6A = objBoxBoolean;
                            }
                            if (!((Boolean) objMo977pushSettingBWLJW6A).booleanValue()) {
                                i = 0;
                            }
                            Channel<CircuitSettingContract.SideEffect> channel6 = this._sideEffect;
                            if (i != 0) {
                                saveAndPushFail = CircuitSettingContract.SideEffect.SaveAndPushSuccess.INSTANCE;
                            } else {
                                saveAndPushFail = CircuitSettingContract.SideEffect.SaveAndPushFail.INSTANCE;
                            }
                            c05601.L$0 = SpillingKt.nullOutSpilledVariable(event2);
                            c05601.I$0 = i;
                            c05601.label = 6;
                            break;
                        }
                    }
                    return coroutine_suspended;
                case 5:
                    event2 = (CircuitSettingContract.Event) c05601.L$0;
                    ResultKt.throwOnFailure(obj);
                    objMo977pushSettingBWLJW6A = ((Result) obj).getValue();
                    objBoxBoolean = Boxing.boxBoolean(false);
                    if (Result.m1379isFailureimpl(objMo977pushSettingBWLJW6A)) {
                        objMo977pushSettingBWLJW6A = objBoxBoolean;
                    }
                    if (!((Boolean) objMo977pushSettingBWLJW6A).booleanValue()) {
                        i = 0;
                    }
                    Channel<CircuitSettingContract.SideEffect> channel7 = this._sideEffect;
                    if (i != 0) {
                        saveAndPushFail = CircuitSettingContract.SideEffect.SaveAndPushSuccess.INSTANCE;
                    } else {
                        saveAndPushFail = CircuitSettingContract.SideEffect.SaveAndPushFail.INSTANCE;
                    }
                    c05601.L$0 = SpillingKt.nullOutSpilledVariable(event2);
                    c05601.I$0 = i;
                    c05601.label = 6;
                    break;
                case 6:
                    int i2 = c05601.I$0;
                    ResultKt.throwOnFailure(obj);
                    MutableStateFlow<CircuitSettingContract.State> mutableStateFlow5 = this._state;
                    while (!mutableStateFlow5.compareAndSet(mutableStateFlow5.getValue(), CircuitSettingContract.State.copy$default(getState().getValue(), false, null, null, false, false, 30, null))) {
                    }
                    return Unit.INSTANCE;
                case 7:
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                case 8:
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th) {
            MutableStateFlow<CircuitSettingContract.State> mutableStateFlow6 = this._state;
            while (!mutableStateFlow6.compareAndSet(mutableStateFlow6.getValue(), CircuitSettingContract.State.copy$default(getState().getValue(), false, null, null, false, false, 30, null))) {
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object handleSaveChanges(boolean z, Continuation<? super Unit> continuation) {
        String strSubstring;
        CircuitSettingContract.State value;
        CircuitSettingContract.State value2;
        CornerByCornerSetting cornerByCornerSetting;
        Object objSaveCornerByCornerSettings;
        CornerByCornerSetting cornerByCornerSetting2 = getState().getValue().getCornerByCornerSetting();
        if (cornerByCornerSetting2 == null || (strSubstring = cornerByCornerSetting2.getName()) == null) {
            strSubstring = "new";
        }
        if (Intrinsics.areEqual(strSubstring, "unnamed") && z) {
            Object objSend = this._sideEffect.send(CircuitSettingContract.SideEffect.NameNotChangeError.INSTANCE, continuation);
            return objSend == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSend : Unit.INSTANCE;
        }
        if (strSubstring.length() > 3) {
            strSubstring = strSubstring.substring(0, 3);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        }
        String str = strSubstring;
        MutableStateFlow<CircuitSettingContract.State> mutableStateFlow = this._state;
        do {
            value = mutableStateFlow.getValue();
            value2 = this._state.getValue();
            cornerByCornerSetting = value.getCornerByCornerSetting();
        } while (!mutableStateFlow.compareAndSet(value, CircuitSettingContract.State.copy$default(value2, false, null, cornerByCornerSetting != null ? CornerByCornerSetting.copy$default(cornerByCornerSetting, null, null, null, str, null, null, null, null, 0L, 0L, false, 2039, null) : null, false, false, 27, null)));
        CornerByCornerSetting cornerByCornerSetting3 = getState().getValue().getCornerByCornerSetting();
        return (cornerByCornerSetting3 == null || (objSaveCornerByCornerSettings = this.cornerManager.saveCornerByCornerSettings(new CornerByCornerSetting[]{cornerByCornerSetting3}, continuation)) != IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objSaveCornerByCornerSettings;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object fetchCircuitDetail(String str, CornerByCornerSetting cornerByCornerSetting, Continuation<? super Unit> continuation) {
        C05591 c05591;
        Object objMo972getCircuitByIdgIAlus;
        if (continuation instanceof C05591) {
            c05591 = (C05591) continuation;
            if ((c05591.label & Integer.MIN_VALUE) != 0) {
                c05591.label -= Integer.MIN_VALUE;
            } else {
                c05591 = new C05591(continuation);
            }
        } else {
            c05591 = new C05591(continuation);
        }
        Object obj = c05591.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c05591.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CornerByCornerManager cornerByCornerManager = this.cornerManager;
            c05591.L$0 = SpillingKt.nullOutSpilledVariable(str);
            c05591.L$1 = cornerByCornerSetting;
            c05591.label = 1;
            objMo972getCircuitByIdgIAlus = cornerByCornerManager.mo972getCircuitByIdgIAlus(str, c05591);
            if (objMo972getCircuitByIdgIAlus == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cornerByCornerSetting = (CornerByCornerSetting) c05591.L$1;
            ResultKt.throwOnFailure(obj);
            objMo972getCircuitByIdgIAlus = ((Result) obj).getValue();
        }
        CornerByCornerSetting cornerByCornerSetting2 = cornerByCornerSetting;
        if (Result.m1380isSuccessimpl(objMo972getCircuitByIdgIAlus)) {
            Pair pair = (Pair) objMo972getCircuitByIdgIAlus;
            MutableStateFlow<CircuitSettingContract.State> mutableStateFlow = this._state;
            while (!mutableStateFlow.compareAndSet(mutableStateFlow.getValue(), CircuitSettingContract.State.copy$default(this._state.getValue(), false, (CircuitDetail) pair.getSecond(), cornerByCornerSetting2, false, false, 25, null))) {
            }
        }
        Result.m1376exceptionOrNullimpl(objMo972getCircuitByIdgIAlus);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:39:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:42:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:44:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:? A[LOOP:0: B:40:0x00c9->B:59:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007c, code lost:
    
        if (r9.send(r10, r0) == r1) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0108, code lost:
    
        if (r9.send(r10, r0) == r1) goto L54;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object compareSettingsBeforeExit(Continuation<? super Unit> continuation) {
        C05581 c05581;
        Ref.BooleanRef booleanRef;
        String id;
        Object objMo973getCornerByCornerSettingsgIAlus;
        CornerByCornerSetting cornerByCornerSetting;
        CornerByCornerSetting cornerByCornerSetting2;
        String id2;
        String id3;
        if (continuation instanceof C05581) {
            c05581 = (C05581) continuation;
            if ((c05581.label & Integer.MIN_VALUE) != 0) {
                c05581.label -= Integer.MIN_VALUE;
            } else {
                c05581 = new C05581(continuation);
            }
        } else {
            c05581 = new C05581(continuation);
        }
        Object obj = c05581.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c05581.label;
        Object obj2 = null;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    booleanRef = (Ref.BooleanRef) c05581.L$0;
                    ResultKt.throwOnFailure(obj);
                    objMo973getCornerByCornerSettingsgIAlus = ((Result) obj).getValue();
                    if (Result.m1380isSuccessimpl(objMo973getCornerByCornerSettingsgIAlus)) {
                        cornerByCornerSetting = getState().getValue().getCornerByCornerSetting();
                        for (Object obj3 : (List) objMo973getCornerByCornerSettingsgIAlus) {
                            id2 = ((CornerByCornerSetting) obj3).getId();
                            if (cornerByCornerSetting != null) {
                                id3 = cornerByCornerSetting.getId();
                            } else {
                                id3 = null;
                            }
                            if (Intrinsics.areEqual(id2, id3)) {
                                obj2 = obj3;
                                break;
                            }
                        }
                        cornerByCornerSetting2 = (CornerByCornerSetting) obj2;
                        if (cornerByCornerSetting2 != null) {
                            booleanRef.element = Intrinsics.areEqual(cornerByCornerSetting2, cornerByCornerSetting);
                        }
                    }
                    Channel<CircuitSettingContract.SideEffect> channel = this._sideEffect;
                    CircuitSettingContract.SideEffect.SettingsSaved settingsSaved = new CircuitSettingContract.SideEffect.SettingsSaved(booleanRef.element);
                    c05581.L$0 = SpillingKt.nullOutSpilledVariable(booleanRef);
                    c05581.label = 3;
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        CornerByCornerSetting cornerByCornerSetting3 = getState().getValue().getCornerByCornerSetting();
        if (Intrinsics.areEqual(cornerByCornerSetting3 != null ? cornerByCornerSetting3.getName() : null, "unnamed")) {
            Channel<CircuitSettingContract.SideEffect> channel2 = this._sideEffect;
            CircuitSettingContract.SideEffect.NameNotChangeError nameNotChangeError = CircuitSettingContract.SideEffect.NameNotChangeError.INSTANCE;
            c05581.label = 1;
        } else {
            booleanRef = new Ref.BooleanRef();
            CornerByCornerManager cornerByCornerManager = this.cornerManager;
            CircuitDetail circuitDetail = getState().getValue().getCircuitDetail();
            if (circuitDetail == null || (id = circuitDetail.getId()) == null) {
                id = "";
            }
            c05581.L$0 = booleanRef;
            c05581.label = 2;
            objMo973getCornerByCornerSettingsgIAlus = cornerByCornerManager.mo973getCornerByCornerSettingsgIAlus(id, c05581);
            if (objMo973getCornerByCornerSettingsgIAlus != coroutine_suspended) {
                if (Result.m1380isSuccessimpl(objMo973getCornerByCornerSettingsgIAlus)) {
                    cornerByCornerSetting = getState().getValue().getCornerByCornerSetting();
                    while (r10.hasNext()) {
                        id2 = ((CornerByCornerSetting) obj3).getId();
                        if (cornerByCornerSetting != null) {
                            id3 = cornerByCornerSetting.getId();
                        } else {
                            id3 = null;
                        }
                        if (Intrinsics.areEqual(id2, id3)) {
                            obj2 = obj3;
                            break;
                        }
                    }
                    cornerByCornerSetting2 = (CornerByCornerSetting) obj2;
                    if (cornerByCornerSetting2 != null) {
                        booleanRef.element = Intrinsics.areEqual(cornerByCornerSetting2, cornerByCornerSetting);
                    }
                }
                Channel<CircuitSettingContract.SideEffect> channel3 = this._sideEffect;
                CircuitSettingContract.SideEffect.SettingsSaved settingsSaved2 = new CircuitSettingContract.SideEffect.SettingsSaved(booleanRef.element);
                c05581.L$0 = SpillingKt.nullOutSpilledVariable(booleanRef);
                c05581.label = 3;
            }
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object fetchSettingsAccess(Continuation<? super Unit> continuation) {
        MutableStateFlow<CircuitSettingContract.State> mutableStateFlow = this._state;
        while (!mutableStateFlow.compareAndSet(mutableStateFlow.getValue(), CircuitSettingContract.State.copy$default(this._state.getValue(), false, null, null, DataManager.INSTANCE.checkCbcSetting().isCbcEngine(), DataManager.INSTANCE.checkCbcSetting().isCbcSuspension(), 7, null))) {
        }
        return Unit.INSTANCE;
    }
}
