package com.piaggio.bike.ui.vehicle.features.purchase.process;

import androidx.core.app.NotificationCompat;
import androidx.lifecycle.ViewModelKt;
import com.appdoit.utils.UtilsKt;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.internal.ServerProtocol;
import com.hella.pmp3lib.BLE;
import com.piaggio.bike.base.BaseViewModel;
import com.piaggio.bike.core.di.qualifier.Brand;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.manager.FeatureStatusCacheManager;
import com.piaggio.bike.data.manager.UnlockFeatureManager;
import com.piaggio.bike.data.model.AdvancedFeature;
import com.piaggio.bike.data.model.AdvancedFeatureStatus;
import com.piaggio.bike.data.model.response.ValidateReceiptResponse;
import com.piaggio.bike.data.vehicle.BaseVehicleData;
import com.piaggio.bike.database.entities.User;
import com.piaggio.bike.database.entities.Vehicle;
import javax.inject.Inject;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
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
import kotlinx.coroutines.DelayKt;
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
import org.apache.commons.jexl2.parser.ParserConstants;
import timber.log.Timber;

/* JADX INFO: compiled from: FeaturePurchaseProcessViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\u000bJ\b\u0010$\u001a\u00020\u0011H\u0014J\u0010\u0010%\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020&H\u0016J\u0016\u0010'\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\u000bH\u0082@¢\u0006\u0002\u0010(J\u000e\u0010)\u001a\u00020\u0011H\u0082@¢\u0006\u0002\u0010*J\u000e\u0010+\u001a\u00020\u0011H\u0082@¢\u0006\u0002\u0010*J\u000e\u0010,\u001a\u00020\u0011H\u0082@¢\u0006\u0002\u0010*J\b\u0010-\u001a\u00020\u0011H\u0002J\u0010\u0010.\u001a\u00020\u00112\u0006\u0010/\u001a\u000200H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/purchase/process/FeaturePurchaseProcessViewModel;", "Lcom/piaggio/bike/base/BaseViewModel;", "Lcom/piaggio/bike/data/DataManager$DataManagerDelegate;", "unlockFeatureManager", "Lcom/piaggio/bike/data/manager/UnlockFeatureManager;", "brand", "", "<init>", "(Lcom/piaggio/bike/data/manager/UnlockFeatureManager;Ljava/lang/String;)V", NotificationCompat.CATEGORY_EVENT, "Lkotlinx/coroutines/flow/SharedFlow;", "Lcom/piaggio/bike/ui/vehicle/features/purchase/process/FeaturePurchaseProcessContract$Event;", "getEvent", "()Lkotlinx/coroutines/flow/SharedFlow;", "_event", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "sendEvent", "", ServerProtocol.DIALOG_PARAM_STATE, "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/piaggio/bike/ui/vehicle/features/purchase/process/FeaturePurchaseProcessContract$State;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "sideEffect", "Lkotlinx/coroutines/flow/Flow;", "Lcom/piaggio/bike/ui/vehicle/features/purchase/process/FeaturePurchaseProcessContract$SideEffect;", "getSideEffect", "()Lkotlinx/coroutines/flow/Flow;", "_sideEffect", "Lkotlinx/coroutines/channels/Channel;", "feature", "Lcom/piaggio/bike/data/model/AdvancedFeature;", SDKConstants.PARAM_PURCHASE_TOKEN, "packageName", "onCleared", "onFeatureUnlockStateChanged", "Lcom/piaggio/bike/data/vehicle/BaseVehicleData$FeatureUnlockState;", "handleEvent", "(Lcom/piaggio/bike/ui/vehicle/features/purchase/process/FeaturePurchaseProcessContract$Event;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processUnlockFeature", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "validateTransaction", "activateFeatureUnlock", "onUnlockSucceed", "onUnlockFailed", "errorCode", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FeaturePurchaseProcessViewModel extends BaseViewModel implements DataManager.DataManagerDelegate {
    private final MutableSharedFlow<FeaturePurchaseProcessContract.Event> _event;
    private final Channel<FeaturePurchaseProcessContract.SideEffect> _sideEffect;
    private final MutableStateFlow<FeaturePurchaseProcessContract.State> _state;
    private final String brand;
    private AdvancedFeature feature;
    private String packageName;
    private String purchaseToken;
    private final UnlockFeatureManager unlockFeatureManager;

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.purchase.process.FeaturePurchaseProcessViewModel$activateFeatureUnlock$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FeaturePurchaseProcessViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.purchase.process.FeaturePurchaseProcessViewModel", f = "FeaturePurchaseProcessViewModel.kt", i = {0, 0, 0, 0, 0}, l = {229}, m = "activateFeatureUnlock", n = {"it", "updatedFeature", "$i$a$-let-FeaturePurchaseProcessViewModel$activateFeatureUnlock$2", "status", "$i$a$-let-FeaturePurchaseProcessViewModel$activateFeatureUnlock$2$2"}, nl = {230}, s = {"L$0", "L$1", "I$0", "I$1", "I$2"}, v = 2)
    static final class C05711 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C05711(Continuation<? super C05711> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FeaturePurchaseProcessViewModel.this.activateFeatureUnlock(this);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.purchase.process.FeaturePurchaseProcessViewModel$handleEvent$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FeaturePurchaseProcessViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.purchase.process.FeaturePurchaseProcessViewModel", f = "FeaturePurchaseProcessViewModel.kt", i = {0, 1, 2, 3}, l = {102, BLE.Interfaces.BLEOperationCallback.EVENT_ID_TRIP_DATA_B4, 107, 111}, m = "handleEvent", n = {NotificationCompat.CATEGORY_EVENT, NotificationCompat.CATEGORY_EVENT, NotificationCompat.CATEGORY_EVENT, NotificationCompat.CATEGORY_EVENT}, nl = {114, 107, 114, 114}, s = {"L$0", "L$0", "L$0", "L$0"}, v = 2)
    static final class C05721 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C05721(Continuation<? super C05721> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FeaturePurchaseProcessViewModel.this.handleEvent(null, this);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.purchase.process.FeaturePurchaseProcessViewModel$validateTransaction$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FeaturePurchaseProcessViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.purchase.process.FeaturePurchaseProcessViewModel", f = "FeaturePurchaseProcessViewModel.kt", i = {0, 0, 0, 0}, l = {171}, m = "validateTransaction", n = {"vehicle", "vin", DeviceRequestsHelper.DEVICE_INFO_MODEL, "dashboardStatus"}, nl = {172}, s = {"L$0", "L$1", "L$2", "I$0"}, v = 2)
    static final class C05741 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C05741(Continuation<? super C05741> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FeaturePurchaseProcessViewModel.this.validateTransaction(this);
        }
    }

    @Inject
    public FeaturePurchaseProcessViewModel(UnlockFeatureManager unlockFeatureManager, @Brand String brand) {
        Intrinsics.checkNotNullParameter(unlockFeatureManager, "unlockFeatureManager");
        Intrinsics.checkNotNullParameter(brand, "brand");
        this.unlockFeatureManager = unlockFeatureManager;
        this.brand = brand;
        this._event = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this._state = StateFlowKt.MutableStateFlow(FeaturePurchaseProcessContract.State.INSTANCE.idle());
        this._sideEffect = ChannelKt.Channel$default(0, null, null, 7, null);
        this.purchaseToken = "";
        this.packageName = "";
        DataManager.INSTANCE.setDelegate(this);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new AnonymousClass1(null), 2, null);
    }

    public final SharedFlow<FeaturePurchaseProcessContract.Event> getEvent() {
        return FlowKt.asSharedFlow(this._event);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.purchase.process.FeaturePurchaseProcessViewModel$sendEvent$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FeaturePurchaseProcessViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.purchase.process.FeaturePurchaseProcessViewModel$sendEvent$1", f = "FeaturePurchaseProcessViewModel.kt", i = {}, l = {43}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class C05731 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ FeaturePurchaseProcessContract.Event $event;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05731(FeaturePurchaseProcessContract.Event event, Continuation<? super C05731> continuation) {
            super(2, continuation);
            this.$event = event;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FeaturePurchaseProcessViewModel.this.new C05731(this.$event, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05731) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (FeaturePurchaseProcessViewModel.this._event.emit(this.$event, this) == coroutine_suspended) {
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

    public final void sendEvent(FeaturePurchaseProcessContract.Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C05731(event, null), 2, null);
    }

    public final StateFlow<FeaturePurchaseProcessContract.State> getState() {
        return FlowKt.asStateFlow(this._state);
    }

    public final Flow<FeaturePurchaseProcessContract.SideEffect> getSideEffect() {
        return FlowKt.receiveAsFlow(this._sideEffect);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.purchase.process.FeaturePurchaseProcessViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: FeaturePurchaseProcessViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.purchase.process.FeaturePurchaseProcessViewModel$1", f = "FeaturePurchaseProcessViewModel.kt", i = {}, l = {ParserConstants.STRING_LITERAL}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FeaturePurchaseProcessViewModel.this.new AnonymousClass1(continuation);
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
                SharedFlow<FeaturePurchaseProcessContract.Event> event = FeaturePurchaseProcessViewModel.this.getEvent();
                final FeaturePurchaseProcessViewModel featurePurchaseProcessViewModel = FeaturePurchaseProcessViewModel.this;
                this.label = 1;
                if (event.collect(new FlowCollector() { // from class: com.piaggio.bike.ui.vehicle.features.purchase.process.FeaturePurchaseProcessViewModel.1.1
                    public final Object emit(FeaturePurchaseProcessContract.Event event2, Continuation<? super Unit> continuation) {
                        Object objHandleEvent = featurePurchaseProcessViewModel.handleEvent(event2, continuation);
                        return objHandleEvent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objHandleEvent : Unit.INSTANCE;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((FeaturePurchaseProcessContract.Event) obj2, (Continuation<? super Unit>) continuation);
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

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        if (Intrinsics.areEqual(DataManager.INSTANCE.getDelegate(), this)) {
            DataManager.INSTANCE.setDelegate(null);
        }
    }

    @Override // com.piaggio.bike.data.DataManager.DataManagerDelegate
    public void onFeatureUnlockStateChanged(BaseVehicleData.FeatureUnlockState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (state == BaseVehicleData.FeatureUnlockState.UNLOCKED) {
            onUnlockSucceed();
        } else {
            onUnlockFailed(state.ordinal());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0080, code lost:
    
        if (processUnlockFeature(r0) == r1) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a7, code lost:
    
        if (activateFeatureUnlock(r0) == r1) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00bd, code lost:
    
        if (activateFeatureUnlock(r0) == r1) goto L41;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object handleEvent(FeaturePurchaseProcessContract.Event event, Continuation<? super Unit> continuation) {
        C05721 c05721;
        if (continuation instanceof C05721) {
            c05721 = (C05721) continuation;
            if ((c05721.label & Integer.MIN_VALUE) != 0) {
                c05721.label -= Integer.MIN_VALUE;
            } else {
                c05721 = new C05721(continuation);
            }
        } else {
            c05721 = new C05721(continuation);
        }
        Object obj = c05721.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c05721.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    event = (FeaturePurchaseProcessContract.Event) c05721.L$0;
                    ResultKt.throwOnFailure(obj);
                    c05721.L$0 = SpillingKt.nullOutSpilledVariable(event);
                    c05721.label = 3;
                } else {
                    if (i != 3) {
                        if (i != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        if (event instanceof FeaturePurchaseProcessContract.Event.SetupAdvancedFeature) {
            FeaturePurchaseProcessContract.Event.SetupAdvancedFeature setupAdvancedFeature = (FeaturePurchaseProcessContract.Event.SetupAdvancedFeature) event;
            this.feature = setupAdvancedFeature.getFeature();
            this.purchaseToken = setupAdvancedFeature.getPurchaseToken();
            this.packageName = setupAdvancedFeature.getPackageName();
            c05721.L$0 = SpillingKt.nullOutSpilledVariable(event);
            c05721.label = 1;
        } else if (event instanceof FeaturePurchaseProcessContract.Event.ConsumeProductSuccess) {
            c05721.L$0 = SpillingKt.nullOutSpilledVariable(event);
            c05721.label = 2;
            if (DelayKt.delay(2000L, c05721) != coroutine_suspended) {
                c05721.L$0 = SpillingKt.nullOutSpilledVariable(event);
                c05721.label = 3;
            }
        } else {
            if (!(event instanceof FeaturePurchaseProcessContract.Event.RetryActivation)) {
                throw new NoWhenBranchMatchedException();
            }
            c05721.L$0 = SpillingKt.nullOutSpilledVariable(event);
            c05721.label = 4;
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object processUnlockFeature(Continuation<? super Unit> continuation) {
        FeaturePurchaseProcessContract.State value;
        FeaturePurchaseProcessContract.State value2;
        AdvancedFeature advancedFeature;
        AdvancedFeature advancedFeature2 = this.feature;
        if (advancedFeature2 == null) {
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNull(advancedFeature2);
        int state = advancedFeature2.getState();
        if (state == 0 || state == 1) {
            MutableStateFlow<FeaturePurchaseProcessContract.State> mutableStateFlow = this._state;
            do {
                value = mutableStateFlow.getValue();
                value2 = this._state.getValue();
                advancedFeature = this.feature;
                Intrinsics.checkNotNull(advancedFeature);
            } while (!mutableStateFlow.compareAndSet(value, FeaturePurchaseProcessContract.State.copy$default(value2, advancedFeature, FeaturePurchaseProcessContract.State.ProcessState.purchasing, 0, 4, null)));
            Object objValidateTransaction = validateTransaction(continuation);
            return objValidateTransaction == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objValidateTransaction : Unit.INSTANCE;
        }
        if (state == 2) {
            Object objActivateFeatureUnlock = activateFeatureUnlock(continuation);
            return objActivateFeatureUnlock == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objActivateFeatureUnlock : Unit.INSTANCE;
        }
        if (state == 3) {
            Timber.Companion forest = Timber.INSTANCE;
            AdvancedFeature advancedFeature3 = this.feature;
            Intrinsics.checkNotNull(advancedFeature3);
            forest.d("[BL] Feature " + advancedFeature3.getId() + " is already unlocked; nothing to activate", new Object[0]);
            onUnlockSucceed();
        } else {
            Timber.Companion forest2 = Timber.INSTANCE;
            AdvancedFeature advancedFeature4 = this.feature;
            Intrinsics.checkNotNull(advancedFeature4);
            int state2 = advancedFeature4.getState();
            AdvancedFeature advancedFeature5 = this.feature;
            Intrinsics.checkNotNull(advancedFeature5);
            forest2.e("[BL] Unhandled feature state " + state2 + " for " + advancedFeature5.getId() + " in processUnlockFeature", new Object[0]);
            onUnlockFailed(10);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object validateTransaction(Continuation<? super Unit> continuation) {
        C05741 c05741;
        String realVin;
        String modelId;
        String id;
        Integer dbs;
        FeaturePurchaseProcessContract.State value;
        FeaturePurchaseProcessContract.State value2;
        AdvancedFeature advancedFeature;
        FeaturePurchaseProcessContract.State value3;
        FeaturePurchaseProcessContract.State value4;
        AdvancedFeature advancedFeature2;
        String purchasedDate;
        if (continuation instanceof C05741) {
            c05741 = (C05741) continuation;
            if ((c05741.label & Integer.MIN_VALUE) != 0) {
                c05741.label -= Integer.MIN_VALUE;
            } else {
                c05741 = new C05741(continuation);
            }
        } else {
            c05741 = new C05741(continuation);
        }
        Object objSingle = c05741.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c05741.label;
        Object obj = null;
        String str = "";
        if (i == 0) {
            ResultKt.throwOnFailure(objSingle);
            Vehicle associatedVehicle = DataManager.INSTANCE.getAssociatedVehicle();
            if (associatedVehicle == null || (realVin = associatedVehicle.getRealVin()) == null) {
                realVin = "";
            }
            if (associatedVehicle == null || (modelId = associatedVehicle.getModelId()) == null) {
                modelId = "";
            }
            Triple triple = new Triple(realVin, modelId, Boxing.boxInt((associatedVehicle == null || (dbs = associatedVehicle.getDbs()) == null) ? -1 : dbs.intValue()));
            String str2 = (String) triple.component1();
            String str3 = (String) triple.component2();
            int iIntValue = ((Number) triple.component3()).intValue();
            UnlockFeatureManager unlockFeatureManager = this.unlockFeatureManager;
            User currentUser = DataManager.INSTANCE.getCurrentUser();
            String str4 = (currentUser == null || (id = currentUser.getId()) == null) ? "" : id;
            String str5 = this.brand;
            String str6 = this.packageName;
            AdvancedFeature advancedFeature3 = this.feature;
            Intrinsics.checkNotNull(advancedFeature3);
            Flow<Result<ValidateReceiptResponse>> flowValidateReceipt = unlockFeatureManager.validateReceipt(str4, str5, str2, str3, str6, advancedFeature3.getId(), this.purchaseToken, associatedVehicle != null ? associatedVehicle.getIdModelV() : null);
            c05741.L$0 = SpillingKt.nullOutSpilledVariable(associatedVehicle);
            c05741.L$1 = SpillingKt.nullOutSpilledVariable(str2);
            c05741.L$2 = SpillingKt.nullOutSpilledVariable(str3);
            c05741.I$0 = iIntValue;
            c05741.label = 1;
            objSingle = FlowKt.single(flowValidateReceipt, c05741);
            if (objSingle == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i2 = c05741.I$0;
            ResultKt.throwOnFailure(objSingle);
        }
        Object value5 = ((Result) objSingle).getValue();
        if (Result.m1380isSuccessimpl(value5)) {
            for (Object obj2 : ((ValidateReceiptResponse) value5).getFeatureStatus()) {
                String androidSKU = ((AdvancedFeatureStatus) obj2).getAndroidSKU();
                AdvancedFeature advancedFeature4 = this.feature;
                Intrinsics.checkNotNull(advancedFeature4);
                if (Intrinsics.areEqual(androidSKU, advancedFeature4.getId())) {
                    obj = obj2;
                    break;
                }
            }
            AdvancedFeatureStatus advancedFeatureStatus = (AdvancedFeatureStatus) obj;
            if (advancedFeatureStatus != null && (purchasedDate = advancedFeatureStatus.getPurchasedDate()) != null) {
                str = purchasedDate;
            }
            String dateToCustomString = UtilsKt.formatDateToCustomString(str);
            AdvancedFeature advancedFeature5 = this.feature;
            Intrinsics.checkNotNull(advancedFeature5);
            this.feature = AdvancedFeature.copy$default(advancedFeature5, null, null, null, null, 0, null, 2, dateToCustomString, null, 319, null);
            MutableStateFlow<FeaturePurchaseProcessContract.State> mutableStateFlow = this._state;
            do {
                value3 = mutableStateFlow.getValue();
                value4 = this._state.getValue();
                advancedFeature2 = this.feature;
                Intrinsics.checkNotNull(advancedFeature2);
            } while (!mutableStateFlow.compareAndSet(value3, FeaturePurchaseProcessContract.State.copy$default(value4, advancedFeature2, FeaturePurchaseProcessContract.State.ProcessState.purchaseSuccess, 0, 4, null)));
        }
        if (Result.m1376exceptionOrNullimpl(value5) != null) {
            AdvancedFeature advancedFeature6 = this.feature;
            Intrinsics.checkNotNull(advancedFeature6);
            this.feature = AdvancedFeature.copy$default(advancedFeature6, null, null, null, null, 0, null, 1, "", null, 319, null);
            MutableStateFlow<FeaturePurchaseProcessContract.State> mutableStateFlow2 = this._state;
            do {
                value = mutableStateFlow2.getValue();
                value2 = this._state.getValue();
                advancedFeature = this.feature;
                Intrinsics.checkNotNull(advancedFeature);
            } while (!mutableStateFlow2.compareAndSet(value, value2.copy(advancedFeature, FeaturePurchaseProcessContract.State.ProcessState.purchaseFail, 24)));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:46:? A[LOOP:0: B:41:0x00df->B:46:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [T, com.piaggio.bike.data.model.AdvancedFeature] */
    public final Object activateFeatureUnlock(Continuation<? super Unit> continuation) {
        C05711 c05711;
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        MutableStateFlow<FeaturePurchaseProcessContract.State> mutableStateFlow;
        if (continuation instanceof C05711) {
            c05711 = (C05711) continuation;
            if ((c05711.label & Integer.MIN_VALUE) != 0) {
                c05711.label -= Integer.MIN_VALUE;
            } else {
                c05711 = new C05711(continuation);
            }
        } else {
            c05711 = new C05711(continuation);
        }
        Object obj = c05711.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c05711.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AdvancedFeature advancedFeature = this.feature;
            if (advancedFeature != null && advancedFeature.noUnlocking()) {
                AdvancedFeature advancedFeature2 = this.feature;
                if (advancedFeature2 != null) {
                    advancedFeature2.updateVehicleIfNeeded();
                }
                onUnlockSucceed();
                return Unit.INSTANCE;
            }
            AdvancedFeature advancedFeature3 = this.feature;
            if (advancedFeature3 != null) {
                Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                objectRef3.element = AdvancedFeature.copy$default(advancedFeature3, null, null, null, null, 0, null, 2, null, null, 447, null);
                MutableStateFlow<FeaturePurchaseProcessContract.State> mutableStateFlow2 = this._state;
                while (!mutableStateFlow2.compareAndSet(mutableStateFlow2.getValue(), FeaturePurchaseProcessContract.State.copy$default(this._state.getValue(), (AdvancedFeature) objectRef3.element, FeaturePurchaseProcessContract.State.ProcessState.unlocking, 0, 4, null))) {
                }
                Integer cachedStatus = FeatureStatusCacheManager.INSTANCE.getShared().getCachedStatus();
                if (cachedStatus != null) {
                    int iIntValue = cachedStatus.intValue();
                    DataManager dataManager = DataManager.INSTANCE;
                    c05711.L$0 = SpillingKt.nullOutSpilledVariable(advancedFeature3);
                    c05711.L$1 = objectRef3;
                    c05711.I$0 = 0;
                    c05711.I$1 = iIntValue;
                    c05711.I$2 = 0;
                    c05711.label = 1;
                    Object objRequestFeatureUnlockWith = dataManager.requestFeatureUnlockWith(iIntValue, c05711);
                    if (objRequestFeatureUnlockWith == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objectRef2 = objectRef3;
                    obj = objRequestFeatureUnlockWith;
                } else {
                    objectRef = objectRef3;
                }
                mutableStateFlow = this._state;
                while (!mutableStateFlow.compareAndSet(mutableStateFlow.getValue(), this._state.getValue().copy((AdvancedFeature) objectRef.element, FeaturePurchaseProcessContract.State.ProcessState.unlockFail, 10))) {
                }
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        int i2 = c05711.I$2;
        int i3 = c05711.I$1;
        int i4 = c05711.I$0;
        objectRef2 = (Ref.ObjectRef) c05711.L$1;
        ResultKt.throwOnFailure(obj);
        if (((Boolean) obj).booleanValue()) {
            return Unit.INSTANCE;
        }
        objectRef = objectRef2;
        mutableStateFlow = this._state;
        while (!mutableStateFlow.compareAndSet(mutableStateFlow.getValue(), this._state.getValue().copy((AdvancedFeature) objectRef.element, FeaturePurchaseProcessContract.State.ProcessState.unlockFail, 10))) {
        }
        return Unit.INSTANCE;
    }

    private final void onUnlockSucceed() {
        AdvancedFeature advancedFeature = this.feature;
        if (advancedFeature != null) {
            AdvancedFeature advancedFeatureCopy$default = AdvancedFeature.copy$default(advancedFeature, null, null, null, null, 0, null, 3, null, null, 447, null);
            MutableStateFlow<FeaturePurchaseProcessContract.State> mutableStateFlow = this._state;
            while (!mutableStateFlow.compareAndSet(mutableStateFlow.getValue(), FeaturePurchaseProcessContract.State.copy$default(this._state.getValue(), advancedFeatureCopy$default, FeaturePurchaseProcessContract.State.ProcessState.unlockSuccess, 0, 4, null))) {
            }
        }
    }

    private final void onUnlockFailed(int errorCode) {
        AdvancedFeature advancedFeature = this.feature;
        if (advancedFeature != null) {
            AdvancedFeature advancedFeatureCopy$default = AdvancedFeature.copy$default(advancedFeature, null, null, null, null, 0, null, 2, null, null, 447, null);
            MutableStateFlow<FeaturePurchaseProcessContract.State> mutableStateFlow = this._state;
            while (!mutableStateFlow.compareAndSet(mutableStateFlow.getValue(), this._state.getValue().copy(advancedFeatureCopy$default, FeaturePurchaseProcessContract.State.ProcessState.unlockFail, errorCode))) {
            }
        }
    }
}
