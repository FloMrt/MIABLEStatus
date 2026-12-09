package com.piaggio.bike.ui.vehicle.features.purchase.detail;

import androidx.core.app.NotificationCompat;
import androidx.lifecycle.ViewModelKt;
import com.facebook.internal.ServerProtocol;
import com.piaggio.bike.base.BaseViewModel;
import com.piaggio.bike.data.model.AdvancedFeature;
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
import timber.log.Timber;

/* JADX INFO: compiled from: FeaturePurchaseDetailViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0006J\u0016\u0010\u001d\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0006H\u0082@¢\u0006\u0002\u0010\u001eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/purchase/detail/FeaturePurchaseDetailViewModel;", "Lcom/piaggio/bike/base/BaseViewModel;", "<init>", "()V", NotificationCompat.CATEGORY_EVENT, "Lkotlinx/coroutines/flow/SharedFlow;", "Lcom/piaggio/bike/ui/vehicle/features/purchase/detail/FeaturePurchaseDetailContract$Event;", "getEvent", "()Lkotlinx/coroutines/flow/SharedFlow;", "_event", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "sendEvent", "", ServerProtocol.DIALOG_PARAM_STATE, "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/piaggio/bike/ui/vehicle/features/purchase/detail/FeaturePurchaseDetailContract$State;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "sideEffect", "Lkotlinx/coroutines/flow/Flow;", "Lcom/piaggio/bike/ui/vehicle/features/purchase/detail/FeaturePurchaseDetailContract$SideEffect;", "getSideEffect", "()Lkotlinx/coroutines/flow/Flow;", "_sideEffect", "Lkotlinx/coroutines/channels/Channel;", "feature", "Lcom/piaggio/bike/data/model/AdvancedFeature;", "handleEvent", "(Lcom/piaggio/bike/ui/vehicle/features/purchase/detail/FeaturePurchaseDetailContract$Event;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FeaturePurchaseDetailViewModel extends BaseViewModel {
    private AdvancedFeature feature;
    private final MutableSharedFlow<FeaturePurchaseDetailContract.Event> _event = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
    private final MutableStateFlow<FeaturePurchaseDetailContract.State> _state = StateFlowKt.MutableStateFlow(FeaturePurchaseDetailContract.State.INSTANCE.idle());
    private final Channel<FeaturePurchaseDetailContract.SideEffect> _sideEffect = ChannelKt.Channel$default(0, null, null, 7, null);

    @Inject
    public FeaturePurchaseDetailViewModel() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new AnonymousClass1(null), 2, null);
    }

    public final SharedFlow<FeaturePurchaseDetailContract.Event> getEvent() {
        return FlowKt.asSharedFlow(this._event);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.purchase.detail.FeaturePurchaseDetailViewModel$sendEvent$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FeaturePurchaseDetailViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.purchase.detail.FeaturePurchaseDetailViewModel$sendEvent$1", f = "FeaturePurchaseDetailViewModel.kt", i = {}, l = {30}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class C05671 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ FeaturePurchaseDetailContract.Event $event;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05671(FeaturePurchaseDetailContract.Event event, Continuation<? super C05671> continuation) {
            super(2, continuation);
            this.$event = event;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FeaturePurchaseDetailViewModel.this.new C05671(this.$event, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05671) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (FeaturePurchaseDetailViewModel.this._event.emit(this.$event, this) == coroutine_suspended) {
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

    public final void sendEvent(FeaturePurchaseDetailContract.Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C05671(event, null), 2, null);
    }

    public final StateFlow<FeaturePurchaseDetailContract.State> getState() {
        return FlowKt.asStateFlow(this._state);
    }

    public final Flow<FeaturePurchaseDetailContract.SideEffect> getSideEffect() {
        return FlowKt.receiveAsFlow(this._sideEffect);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.purchase.detail.FeaturePurchaseDetailViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: FeaturePurchaseDetailViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.purchase.detail.FeaturePurchaseDetailViewModel$1", f = "FeaturePurchaseDetailViewModel.kt", i = {}, l = {46}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FeaturePurchaseDetailViewModel.this.new AnonymousClass1(continuation);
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
                SharedFlow<FeaturePurchaseDetailContract.Event> event = FeaturePurchaseDetailViewModel.this.getEvent();
                final FeaturePurchaseDetailViewModel featurePurchaseDetailViewModel = FeaturePurchaseDetailViewModel.this;
                this.label = 1;
                if (event.collect(new FlowCollector() { // from class: com.piaggio.bike.ui.vehicle.features.purchase.detail.FeaturePurchaseDetailViewModel.1.1
                    public final Object emit(FeaturePurchaseDetailContract.Event event2, Continuation<? super Unit> continuation) {
                        Object objHandleEvent = featurePurchaseDetailViewModel.handleEvent(event2, continuation);
                        return objHandleEvent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objHandleEvent : Unit.INSTANCE;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((FeaturePurchaseDetailContract.Event) obj2, (Continuation<? super Unit>) continuation);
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
    public final Object handleEvent(FeaturePurchaseDetailContract.Event event, Continuation<? super Unit> continuation) {
        FeaturePurchaseDetailContract.State value;
        FeaturePurchaseDetailContract.State value2;
        AdvancedFeature advancedFeature;
        FeaturePurchaseDetailContract.State value3;
        FeaturePurchaseDetailContract.State value4;
        AdvancedFeature advancedFeature2;
        Timber.INSTANCE.d("[BL] Handle Feature Purchase Event " + event, new Object[0]);
        if (event instanceof FeaturePurchaseDetailContract.Event.SetupAdvancedFeature) {
            this.feature = ((FeaturePurchaseDetailContract.Event.SetupAdvancedFeature) event).getFeature();
            MutableStateFlow<FeaturePurchaseDetailContract.State> mutableStateFlow = this._state;
            do {
                value3 = mutableStateFlow.getValue();
                value4 = this._state.getValue();
                advancedFeature2 = this.feature;
                Intrinsics.checkNotNull(advancedFeature2);
            } while (!mutableStateFlow.compareAndSet(value3, value4.copy(advancedFeature2)));
        } else {
            if (event instanceof FeaturePurchaseDetailContract.Event.PurchaseSuccess) {
                Channel<FeaturePurchaseDetailContract.SideEffect> channel = this._sideEffect;
                AdvancedFeature advancedFeature3 = this.feature;
                Intrinsics.checkNotNull(advancedFeature3);
                FeaturePurchaseDetailContract.Event.PurchaseSuccess purchaseSuccess = (FeaturePurchaseDetailContract.Event.PurchaseSuccess) event;
                Object objSend = channel.send(new FeaturePurchaseDetailContract.SideEffect.PurchaseFeature(advancedFeature3, purchaseSuccess.getPackageName(), purchaseSuccess.getPurchaseToken()), continuation);
                return objSend == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSend : Unit.INSTANCE;
            }
            if (event instanceof FeaturePurchaseDetailContract.Event.UpdateAdvancedFeatureStatus) {
                AdvancedFeature advancedFeature4 = this.feature;
                Intrinsics.checkNotNull(advancedFeature4);
                FeaturePurchaseDetailContract.Event.UpdateAdvancedFeatureStatus updateAdvancedFeatureStatus = (FeaturePurchaseDetailContract.Event.UpdateAdvancedFeatureStatus) event;
                this.feature = AdvancedFeature.copy$default(advancedFeature4, null, null, null, null, 0, null, updateAdvancedFeatureStatus.getStatus(), updateAdvancedFeatureStatus.getPurchaseOn(), null, 319, null);
                MutableStateFlow<FeaturePurchaseDetailContract.State> mutableStateFlow2 = this._state;
                do {
                    value = mutableStateFlow2.getValue();
                    value2 = this._state.getValue();
                    advancedFeature = this.feature;
                    Intrinsics.checkNotNull(advancedFeature);
                } while (!mutableStateFlow2.compareAndSet(value, value2.copy(advancedFeature)));
            } else {
                if (!(event instanceof FeaturePurchaseDetailContract.Event.ConsumeProductSuccess)) {
                    throw new NoWhenBranchMatchedException();
                }
                Channel<FeaturePurchaseDetailContract.SideEffect> channel2 = this._sideEffect;
                AdvancedFeature advancedFeature5 = this.feature;
                Intrinsics.checkNotNull(advancedFeature5);
                Object objSend2 = channel2.send(new FeaturePurchaseDetailContract.SideEffect.PurchaseFeature(advancedFeature5, "", ""), continuation);
                return objSend2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSend2 : Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
    }
}
