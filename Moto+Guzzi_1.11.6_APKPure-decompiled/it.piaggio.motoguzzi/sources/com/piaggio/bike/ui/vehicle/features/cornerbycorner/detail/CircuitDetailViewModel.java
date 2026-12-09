package com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.ViewModelKt;
import com.facebook.internal.ServerProtocol;
import com.facebook.share.internal.ShareInternalUtility;
import com.hella.pmp3lib.BLE;
import com.piaggio.bike.base.BaseViewModel;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.manager.CornerByCornerManager;
import com.piaggio.bike.data.model.CircuitDetail;
import com.piaggio.bike.data.model.CircuitWaypoint;
import com.piaggio.bike.data.model.CornerByCornerSetting;
import com.piaggio.bike.data.model.CornerByCornerSettingMarkerType;
import com.piaggio.bike.data.model.CornerByCornerSettingPoint;
import com.piaggio.bike.data.model.LapTime;
import com.piaggio.bike.data.model.TelemetryFile;
import com.piaggio.bike.database.entities.User;
import com.piaggio.bike.database.entities.Vehicle;
import com.piaggio.bike.utils.extension.StringExtensionKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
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
import org.apache.commons.jexl2.parser.ParserConstants;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;
import timber.log.Timber;

/* JADX INFO: compiled from: CircuitDetailViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\bJ\u0016\u0010 \u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\bH\u0082@¢\u0006\u0002\u0010!J\u0016\u0010\"\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020$H\u0082@¢\u0006\u0002\u0010%J\u0016\u0010&\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020$H\u0082@¢\u0006\u0002\u0010%J\u0016\u0010'\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020$H\u0082@¢\u0006\u0002\u0010%J\u000e\u0010(\u001a\u00020\u000eH\u0082@¢\u0006\u0002\u0010)J\u0016\u0010*\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020$H\u0082@¢\u0006\u0002\u0010%J\u0016\u0010,\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020.H\u0082@¢\u0006\u0002\u0010/J\u0016\u00100\u001a\u00020\u000e2\u0006\u00101\u001a\u00020$H\u0082@¢\u0006\u0002\u0010%J\u000e\u00102\u001a\u00020\u000eH\u0082@¢\u0006\u0002\u0010)J\u000e\u00103\u001a\u00020\u000eH\u0082@¢\u0006\u0002\u0010)J\u0016\u00104\u001a\u00020\u000e2\u0006\u00105\u001a\u00020$H\u0082@¢\u0006\u0002\u0010%J\u000e\u00106\u001a\u00020\u000eH\u0082@¢\u0006\u0002\u0010)J\u0016\u00107\u001a\u00020\u000e2\u0006\u00108\u001a\u000209H\u0082@¢\u0006\u0002\u0010:R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006;"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailViewModel;", "Lcom/piaggio/bike/base/BaseViewModel;", "cornerManager", "Lcom/piaggio/bike/data/manager/CornerByCornerManager;", "<init>", "(Lcom/piaggio/bike/data/manager/CornerByCornerManager;)V", NotificationCompat.CATEGORY_EVENT, "Lkotlinx/coroutines/flow/SharedFlow;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailContract$Event;", "getEvent", "()Lkotlinx/coroutines/flow/SharedFlow;", "_event", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "sendEvent", "", ServerProtocol.DIALOG_PARAM_STATE, "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailContract$State;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "sideEffect", "Lkotlinx/coroutines/flow/Flow;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailContract$SideEffect;", "getSideEffect", "()Lkotlinx/coroutines/flow/Flow;", "_sideEffect", "Lkotlinx/coroutines/channels/Channel;", "vehicleLapTimes", "", "Lcom/piaggio/bike/data/model/LapTime;", "handleEvent", "(Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailContract$Event;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchCircuitDetail", "id", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchCircuitSetting", "deleteCircuitSetting", "generateDefaultCircuitSetting", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "highlightPushedSetting", "settingId", "pushDefaultSettings", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchCircuitLapTimes", "circuitName", "sortLapTimesByDate", "sortLapTimesByBestTime", "deleteCircuitLapTime", "lapTimeId", "fetchCircuitTelemetryFiles", "deleteCircuitTelemetryFile", ShareInternalUtility.STAGING_PARAM, "Lcom/piaggio/bike/data/model/TelemetryFile;", "(Lcom/piaggio/bike/data/model/TelemetryFile;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CircuitDetailViewModel extends BaseViewModel {
    private final MutableSharedFlow<CircuitDetailContract.Event> _event;
    private final Channel<CircuitDetailContract.SideEffect> _sideEffect;
    private final MutableStateFlow<CircuitDetailContract.State> _state;
    private final CornerByCornerManager cornerManager;
    private List<LapTime> vehicleLapTimes;

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailViewModel$deleteCircuitLapTime$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CircuitDetailViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailViewModel", f = "CircuitDetailViewModel.kt", i = {0, 0, 0, 0}, l = {240}, m = "deleteCircuitLapTime", n = {"lapTimeId", "lapTime", "it", "$i$a$-let-CircuitDetailViewModel$deleteCircuitLapTime$3"}, nl = {240}, s = {"L$0", "L$1", "L$2", "I$0"}, v = 2)
    static final class C05491 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C05491(Continuation<? super C05491> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CircuitDetailViewModel.this.deleteCircuitLapTime(null, this);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailViewModel$deleteCircuitSetting$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CircuitDetailViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailViewModel", f = "CircuitDetailViewModel.kt", i = {0}, l = {134}, m = "deleteCircuitSetting", n = {"id"}, nl = {136}, s = {"L$0"}, v = 2)
    static final class C05501 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C05501(Continuation<? super C05501> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CircuitDetailViewModel.this.deleteCircuitSetting(null, this);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailViewModel$deleteCircuitTelemetryFile$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CircuitDetailViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailViewModel", f = "CircuitDetailViewModel.kt", i = {0, 1, 1, 1, 2, 2, 2}, l = {268, 282, 288}, m = "deleteCircuitTelemetryFile", n = {ShareInternalUtility.STAGING_PARAM, ShareInternalUtility.STAGING_PARAM, "isSuccessful", "$i$a$-onSuccess-CircuitDetailViewModel$deleteCircuitTelemetryFile$3", ShareInternalUtility.STAGING_PARAM, "it", "$i$a$-onFailure-CircuitDetailViewModel$deleteCircuitTelemetryFile$4"}, nl = {269, 284, 289}, s = {"L$0", "L$0", "Z$0", "I$0", "L$0", "L$2", "I$0"}, v = 2)
    static final class C05511 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C05511(Continuation<? super C05511> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CircuitDetailViewModel.this.deleteCircuitTelemetryFile(null, this);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailViewModel$fetchCircuitDetail$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CircuitDetailViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailViewModel", f = "CircuitDetailViewModel.kt", i = {0}, l = {85}, m = "fetchCircuitDetail", n = {"id"}, nl = {86}, s = {"L$0"}, v = 2)
    static final class C05521 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C05521(Continuation<? super C05521> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CircuitDetailViewModel.this.fetchCircuitDetail(null, this);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailViewModel$fetchCircuitLapTimes$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CircuitDetailViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailViewModel", f = "CircuitDetailViewModel.kt", i = {0}, l = {214}, m = "fetchCircuitLapTimes", n = {"circuitName"}, nl = {215}, s = {"L$0"}, v = 2)
    static final class C05531 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C05531(Continuation<? super C05531> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CircuitDetailViewModel.this.fetchCircuitLapTimes(null, this);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailViewModel$fetchCircuitSetting$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CircuitDetailViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailViewModel", f = "CircuitDetailViewModel.kt", i = {0, 1, 1, 1}, l = {93, 98}, m = "fetchCircuitSetting", n = {"id", "id", "result", "$i$a$-onSuccess-CircuitDetailViewModel$fetchCircuitSetting$2"}, nl = {94, 99}, s = {"L$0", "L$0", "L$2", "I$0"}, v = 2)
    static final class C05541 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C05541(Continuation<? super C05541> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CircuitDetailViewModel.this.fetchCircuitSetting(null, this);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailViewModel$fetchCircuitTelemetryFiles$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CircuitDetailViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailViewModel", f = "CircuitDetailViewModel.kt", i = {0, 0, 0}, l = {251}, m = "fetchCircuitTelemetryFiles", n = {"it", "names", "$i$a$-let-CircuitDetailViewModel$fetchCircuitTelemetryFiles$2"}, nl = {252}, s = {"L$0", "L$1", "I$0"}, v = 2)
    static final class C05551 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C05551(Continuation<? super C05551> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CircuitDetailViewModel.this.fetchCircuitTelemetryFiles(this);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailViewModel$pushDefaultSettings$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CircuitDetailViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailViewModel", f = "CircuitDetailViewModel.kt", i = {0, 0, 1, 1, 1}, l = {201, BLE.Interfaces.BLEOperationCallback.EVENT_ID_RUNTIME_DATA}, m = "pushDefaultSettings", n = {JexlScriptEngine.CONTEXT_KEY, "id", JexlScriptEngine.CONTEXT_KEY, "id", "pushed"}, nl = {BLE.Interfaces.BLEOperationCallback.EVENT_ID_RUNTIME_DATA, 207}, s = {"L$0", "L$1", "L$0", "L$1", "I$0"}, v = 2)
    static final class C05561 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C05561(Continuation<? super C05561> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CircuitDetailViewModel.this.pushDefaultSettings(null, this);
        }
    }

    @Inject
    public CircuitDetailViewModel(CornerByCornerManager cornerManager) {
        Intrinsics.checkNotNullParameter(cornerManager, "cornerManager");
        this.cornerManager = cornerManager;
        this._event = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this._state = StateFlowKt.MutableStateFlow(CircuitDetailContract.State.INSTANCE.idle());
        this._sideEffect = ChannelKt.Channel$default(0, null, null, 7, null);
        this.vehicleLapTimes = new ArrayList();
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new AnonymousClass1(null), 2, null);
    }

    public final SharedFlow<CircuitDetailContract.Event> getEvent() {
        return FlowKt.asSharedFlow(this._event);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailViewModel$sendEvent$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CircuitDetailViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailViewModel$sendEvent$1", f = "CircuitDetailViewModel.kt", i = {}, l = {40}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class C05571 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CircuitDetailContract.Event $event;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05571(CircuitDetailContract.Event event, Continuation<? super C05571> continuation) {
            super(2, continuation);
            this.$event = event;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CircuitDetailViewModel.this.new C05571(this.$event, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05571) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (CircuitDetailViewModel.this._event.emit(this.$event, this) == coroutine_suspended) {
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

    public final void sendEvent(CircuitDetailContract.Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C05571(event, null), 2, null);
    }

    public final StateFlow<CircuitDetailContract.State> getState() {
        return FlowKt.asStateFlow(this._state);
    }

    public final Flow<CircuitDetailContract.SideEffect> getSideEffect() {
        return FlowKt.receiveAsFlow(this._sideEffect);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: CircuitDetailViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailViewModel$1", f = "CircuitDetailViewModel.kt", i = {}, l = {ParserConstants.IDENTIFIER}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CircuitDetailViewModel.this.new AnonymousClass1(continuation);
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
                SharedFlow<CircuitDetailContract.Event> event = CircuitDetailViewModel.this.getEvent();
                final CircuitDetailViewModel circuitDetailViewModel = CircuitDetailViewModel.this;
                this.label = 1;
                if (event.collect(new FlowCollector() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailViewModel.1.1
                    public final Object emit(CircuitDetailContract.Event event2, Continuation<? super Unit> continuation) {
                        Object objHandleEvent = circuitDetailViewModel.handleEvent(event2, continuation);
                        return objHandleEvent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objHandleEvent : Unit.INSTANCE;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((CircuitDetailContract.Event) obj2, (Continuation<? super Unit>) continuation);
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
    public final Object handleEvent(CircuitDetailContract.Event event, Continuation<? super Unit> continuation) {
        if (event instanceof CircuitDetailContract.Event.FetchCircuitDetail) {
            Object objFetchCircuitDetail = fetchCircuitDetail(((CircuitDetailContract.Event.FetchCircuitDetail) event).getId(), continuation);
            return objFetchCircuitDetail == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objFetchCircuitDetail : Unit.INSTANCE;
        }
        if (event instanceof CircuitDetailContract.Event.FetchCircuitSettings) {
            Object objFetchCircuitSetting = fetchCircuitSetting(((CircuitDetailContract.Event.FetchCircuitSettings) event).getId(), continuation);
            return objFetchCircuitSetting == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objFetchCircuitSetting : Unit.INSTANCE;
        }
        if (event instanceof CircuitDetailContract.Event.DeleteCircuitSetting) {
            Object objDeleteCircuitSetting = deleteCircuitSetting(((CircuitDetailContract.Event.DeleteCircuitSetting) event).getId(), continuation);
            return objDeleteCircuitSetting == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDeleteCircuitSetting : Unit.INSTANCE;
        }
        if (event instanceof CircuitDetailContract.Event.GenerateDefaultCircuitSetting) {
            Object objGenerateDefaultCircuitSetting = generateDefaultCircuitSetting(continuation);
            return objGenerateDefaultCircuitSetting == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objGenerateDefaultCircuitSetting : Unit.INSTANCE;
        }
        if (event instanceof CircuitDetailContract.Event.HighlightPushedSetting) {
            Object objHighlightPushedSetting = highlightPushedSetting(((CircuitDetailContract.Event.HighlightPushedSetting) event).getSettingId(), continuation);
            return objHighlightPushedSetting == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objHighlightPushedSetting : Unit.INSTANCE;
        }
        if (event instanceof CircuitDetailContract.Event.PushDefaultSettings) {
            Object objPushDefaultSettings = pushDefaultSettings(((CircuitDetailContract.Event.PushDefaultSettings) event).getContext(), continuation);
            return objPushDefaultSettings == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objPushDefaultSettings : Unit.INSTANCE;
        }
        if (event instanceof CircuitDetailContract.Event.FetchCircuitLapTimes) {
            Object objFetchCircuitLapTimes = fetchCircuitLapTimes(((CircuitDetailContract.Event.FetchCircuitLapTimes) event).getCircuitName(), continuation);
            return objFetchCircuitLapTimes == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objFetchCircuitLapTimes : Unit.INSTANCE;
        }
        if (event instanceof CircuitDetailContract.Event.SortHistoryByDate) {
            Object objSortLapTimesByDate = sortLapTimesByDate(continuation);
            return objSortLapTimesByDate == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSortLapTimesByDate : Unit.INSTANCE;
        }
        if (event instanceof CircuitDetailContract.Event.SortHistoryByBestTime) {
            Object objSortLapTimesByBestTime = sortLapTimesByBestTime(continuation);
            return objSortLapTimesByBestTime == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSortLapTimesByBestTime : Unit.INSTANCE;
        }
        if (event instanceof CircuitDetailContract.Event.DeleteHistory) {
            Object objDeleteCircuitLapTime = deleteCircuitLapTime(((CircuitDetailContract.Event.DeleteHistory) event).getId(), continuation);
            return objDeleteCircuitLapTime == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDeleteCircuitLapTime : Unit.INSTANCE;
        }
        if (event instanceof CircuitDetailContract.Event.FetchCircuitTelemetryFiles) {
            Object objFetchCircuitTelemetryFiles = fetchCircuitTelemetryFiles(continuation);
            return objFetchCircuitTelemetryFiles == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objFetchCircuitTelemetryFiles : Unit.INSTANCE;
        }
        if (!(event instanceof CircuitDetailContract.Event.DeleteCircuitTelemetryFile)) {
            throw new NoWhenBranchMatchedException();
        }
        Object objDeleteCircuitTelemetryFile = deleteCircuitTelemetryFile(((CircuitDetailContract.Event.DeleteCircuitTelemetryFile) event).getFile(), continuation);
        return objDeleteCircuitTelemetryFile == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDeleteCircuitTelemetryFile : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object fetchCircuitDetail(String str, Continuation<? super Unit> continuation) {
        C05521 c05521;
        Object objMo972getCircuitByIdgIAlus;
        if (continuation instanceof C05521) {
            c05521 = (C05521) continuation;
            if ((c05521.label & Integer.MIN_VALUE) != 0) {
                c05521.label -= Integer.MIN_VALUE;
            } else {
                c05521 = new C05521(continuation);
            }
        } else {
            c05521 = new C05521(continuation);
        }
        Object obj = c05521.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c05521.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CornerByCornerManager cornerByCornerManager = this.cornerManager;
            c05521.L$0 = SpillingKt.nullOutSpilledVariable(str);
            c05521.label = 1;
            objMo972getCircuitByIdgIAlus = cornerByCornerManager.mo972getCircuitByIdgIAlus(str, c05521);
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
            MutableStateFlow<CircuitDetailContract.State> mutableStateFlow = this._state;
            while (!mutableStateFlow.compareAndSet(mutableStateFlow.getValue(), CircuitDetailContract.State.copy$default(this._state.getValue(), false, (CircuitDetail) pair.getSecond(), null, null, null, 29, null))) {
            }
        }
        Result.m1376exceptionOrNullimpl(objMo972getCircuitByIdgIAlus);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:29:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:35:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:39:0x0101  */
    /* JADX WARN: Code duplicated, block: B:63:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:67:? A[LOOP:0: B:30:0x00ac->B:67:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x0108 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:? A[LOOP:2: B:44:0x0111->B:74:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public final Object fetchCircuitSetting(String str, Continuation<? super Unit> continuation) {
        C05541 c05541;
        Object objMo973getCornerByCornerSettingsgIAlus;
        String version;
        Object obj;
        Object value;
        List list;
        Pair pair;
        MutableStateFlow<CircuitDetailContract.State> mutableStateFlow;
        ArrayList arrayList;
        ArrayList arrayList2;
        MutableStateFlow<CircuitDetailContract.State> mutableStateFlow2;
        String version2;
        CircuitDetail circuitDetail;
        String version3;
        String str2 = str;
        if (continuation instanceof C05541) {
            c05541 = (C05541) continuation;
            if ((c05541.label & Integer.MIN_VALUE) != 0) {
                c05541.label -= Integer.MIN_VALUE;
            } else {
                c05541 = new C05541(continuation);
            }
        } else {
            c05541 = new C05541(continuation);
        }
        Object obj2 = c05541.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c05541.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj2);
            CornerByCornerManager cornerByCornerManager = this.cornerManager;
            c05541.L$0 = str2;
            c05541.label = 1;
            objMo973getCornerByCornerSettingsgIAlus = cornerByCornerManager.mo973getCornerByCornerSettingsgIAlus(str2, c05541);
            if (objMo973getCornerByCornerSettingsgIAlus != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            str2 = (String) c05541.L$0;
            ResultKt.throwOnFailure(obj2);
            objMo973getCornerByCornerSettingsgIAlus = ((Result) obj2).getValue();
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i2 = c05541.I$0;
            list = (List) c05541.L$2;
            obj = c05541.L$1;
            ResultKt.throwOnFailure(obj2);
            value = ((Result) obj2).getValue();
        }
        if (Result.m1380isSuccessimpl(value)) {
            pair = (Pair) value;
            mutableStateFlow = this._state;
            while (!mutableStateFlow.compareAndSet(mutableStateFlow.getValue(), CircuitDetailContract.State.copy$default(this._state.getValue(), false, (CircuitDetail) pair.getSecond(), null, null, null, 29, null))) {
            }
            arrayList = new ArrayList();
            for (Object obj3 : list) {
                version2 = ((CornerByCornerSetting) obj3).getVersion();
                circuitDetail = (CircuitDetail) pair.getSecond();
                if (circuitDetail != null || (version3 = circuitDetail.getVersion()) == null) {
                    version3 = "0.0.0";
                }
                if (StringExtensionKt.compareMajorVersions(version2, version3) == 0) {
                    arrayList.add(obj3);
                }
            }
            arrayList2 = arrayList;
            mutableStateFlow2 = this._state;
            while (!mutableStateFlow2.compareAndSet(mutableStateFlow2.getValue(), CircuitDetailContract.State.copy$default(this._state.getValue(), false, null, arrayList2, null, null, 27, null))) {
            }
        }
        Result.m1376exceptionOrNullimpl(value);
        Result.m1372boximpl(value);
        objMo973getCornerByCornerSettingsgIAlus = obj;
        if (Result.m1376exceptionOrNullimpl(objMo973getCornerByCornerSettingsgIAlus) != null) {
            Timber.INSTANCE.d("CBC Fail to get corner by corner settings", new Object[0]);
        }
        return Unit.INSTANCE;
        if (Result.m1380isSuccessimpl(objMo973getCornerByCornerSettingsgIAlus)) {
            List list2 = (List) objMo973getCornerByCornerSettingsgIAlus;
            if (getState().getValue().getCircuitDetail() == null) {
                CornerByCornerManager cornerByCornerManager2 = this.cornerManager;
                c05541.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                c05541.L$1 = objMo973getCornerByCornerSettingsgIAlus;
                c05541.L$2 = list2;
                c05541.I$0 = 0;
                c05541.label = 2;
                Object objMo972getCircuitByIdgIAlus = cornerByCornerManager2.mo972getCircuitByIdgIAlus(str2, c05541);
                if (objMo972getCircuitByIdgIAlus != coroutine_suspended) {
                    obj = objMo973getCornerByCornerSettingsgIAlus;
                    value = objMo972getCircuitByIdgIAlus;
                    list = list2;
                    if (Result.m1380isSuccessimpl(value)) {
                        pair = (Pair) value;
                        mutableStateFlow = this._state;
                        while (!mutableStateFlow.compareAndSet(mutableStateFlow.getValue(), CircuitDetailContract.State.copy$default(this._state.getValue(), false, (CircuitDetail) pair.getSecond(), null, null, null, 29, null))) {
                        }
                        arrayList = new ArrayList();
                        while (r1.hasNext()) {
                            version2 = ((CornerByCornerSetting) obj3).getVersion();
                            circuitDetail = (CircuitDetail) pair.getSecond();
                            if (circuitDetail != null) {
                                version3 = "0.0.0";
                            } else {
                                version3 = "0.0.0";
                            }
                            if (StringExtensionKt.compareMajorVersions(version2, version3) == 0) {
                                arrayList.add(obj3);
                            }
                        }
                        arrayList2 = arrayList;
                        mutableStateFlow2 = this._state;
                        while (!mutableStateFlow2.compareAndSet(mutableStateFlow2.getValue(), CircuitDetailContract.State.copy$default(this._state.getValue(), false, null, arrayList2, null, null, 27, null))) {
                        }
                    }
                    Result.m1376exceptionOrNullimpl(value);
                    Result.m1372boximpl(value);
                    objMo973getCornerByCornerSettingsgIAlus = obj;
                }
                return coroutine_suspended;
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj4 : list2) {
                String version4 = ((CornerByCornerSetting) obj4).getVersion();
                CircuitDetail circuitDetail2 = getState().getValue().getCircuitDetail();
                if (circuitDetail2 == null || (version = circuitDetail2.getVersion()) == null) {
                    version = "0.0.0";
                }
                if (StringExtensionKt.compareMajorVersions(version4, version) == 0) {
                    arrayList3.add(obj4);
                }
            }
            ArrayList arrayList4 = arrayList3;
            MutableStateFlow<CircuitDetailContract.State> mutableStateFlow3 = this._state;
            while (!mutableStateFlow3.compareAndSet(mutableStateFlow3.getValue(), CircuitDetailContract.State.copy$default(this._state.getValue(), false, null, arrayList4, null, null, 27, null))) {
            }
        }
        if (Result.m1376exceptionOrNullimpl(objMo973getCornerByCornerSettingsgIAlus) != null) {
            Timber.INSTANCE.d("CBC Fail to get corner by corner settings", new Object[0]);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object deleteCircuitSetting(String str, Continuation<? super Unit> continuation) {
        C05501 c05501;
        Object next;
        if (continuation instanceof C05501) {
            c05501 = (C05501) continuation;
            if ((c05501.label & Integer.MIN_VALUE) != 0) {
                c05501.label -= Integer.MIN_VALUE;
            } else {
                c05501 = new C05501(continuation);
            }
        } else {
            c05501 = new C05501(continuation);
        }
        Object obj = c05501.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c05501.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CornerByCornerManager cornerByCornerManager = this.cornerManager;
            c05501.L$0 = str;
            c05501.label = 1;
            if (cornerByCornerManager.deleteCornerByCornerSetting(str, c05501) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) c05501.L$0;
            ResultKt.throwOnFailure(obj);
        }
        Iterator<T> it2 = getState().getValue().getCircuitSettings().iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!Intrinsics.areEqual(((CornerByCornerSetting) next).getId(), str));
        CornerByCornerSetting cornerByCornerSetting = (CornerByCornerSetting) next;
        if (cornerByCornerSetting != null) {
            List mutableList = CollectionsKt.toMutableList((Collection) getState().getValue().getCircuitSettings());
            mutableList.remove(cornerByCornerSetting);
            MutableStateFlow<CircuitDetailContract.State> mutableStateFlow = this._state;
            while (!mutableStateFlow.compareAndSet(mutableStateFlow.getValue(), CircuitDetailContract.State.copy$default(this._state.getValue(), false, null, mutableList, null, null, 27, null))) {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object generateDefaultCircuitSetting(Continuation<? super Unit> continuation) {
        String version;
        String id;
        String model;
        String vin;
        String id2;
        User currentUser = DataManager.INSTANCE.getCurrentUser();
        String str = (currentUser == null || (id2 = currentUser.getId()) == null) ? "" : id2;
        Vehicle associatedVehicle = DataManager.INSTANCE.getAssociatedVehicle();
        String str2 = (associatedVehicle == null || (vin = associatedVehicle.getVin()) == null) ? "" : vin;
        Vehicle associatedVehicle2 = DataManager.INSTANCE.getAssociatedVehicle();
        String str3 = (associatedVehicle2 == null || (model = associatedVehicle2.getModel()) == null) ? "" : model;
        ArrayList arrayList = new ArrayList();
        CircuitDetail circuitDetail = getState().getValue().getCircuitDetail();
        if (circuitDetail != null) {
            List<CircuitWaypoint> waypoints = circuitDetail.getWaypoints();
            ArrayList<CircuitWaypoint> arrayList2 = new ArrayList();
            for (Object obj : waypoints) {
                CircuitWaypoint circuitWaypoint = (CircuitWaypoint) obj;
                if (circuitWaypoint.getType() != null) {
                    Integer type = circuitWaypoint.getType();
                    int value = CornerByCornerSettingMarkerType.FL.getValue();
                    if (type == null || type.intValue() != value) {
                        Integer type2 = circuitWaypoint.getType();
                        int value2 = CornerByCornerSettingMarkerType.I1.getValue();
                        if (type2 == null || type2.intValue() != value2) {
                            Integer type3 = circuitWaypoint.getType();
                            int value3 = CornerByCornerSettingMarkerType.I2.getValue();
                            if (type3 == null || type3.intValue() != value3) {
                                Integer type4 = circuitWaypoint.getType();
                                int value4 = CornerByCornerSettingMarkerType.I3.getValue();
                                if (type4 == null || type4.intValue() != value4) {
                                    arrayList2.add(obj);
                                }
                            }
                        }
                    }
                }
            }
            int i = 0;
            for (CircuitWaypoint circuitWaypoint2 : arrayList2) {
                double lat = circuitWaypoint2.getLat();
                double d = circuitWaypoint2.getLong();
                String name = circuitWaypoint2.getName();
                if (name == null) {
                    i++;
                    name = String.valueOf(i);
                }
                String str4 = name;
                Integer type5 = circuitWaypoint2.getType();
                Intrinsics.checkNotNull(type5);
                int iIntValue = type5.intValue();
                Double heading = circuitWaypoint2.getHeading();
                arrayList.add(new CornerByCornerSettingPoint(lat, d, str4, iIntValue, heading != null ? heading.doubleValue() : 0.0d, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2097120, null));
            }
        }
        CircuitDetail circuitDetail2 = getState().getValue().getCircuitDetail();
        String str5 = (circuitDetail2 == null || (id = circuitDetail2.getId()) == null) ? "" : id;
        CircuitDetail circuitDetail3 = getState().getValue().getCircuitDetail();
        if (circuitDetail3 == null || (version = circuitDetail3.getVersion()) == null) {
            version = "1.0.0";
        }
        Object objSend = this._sideEffect.send(new CircuitDetailContract.SideEffect.DefaultCircuitSettingGenerated(new CornerByCornerSetting(null, str5, str, "unnamed", str2, arrayList, str3, version, 0L, 0L, false, 1793, null)), continuation);
        return objSend == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSend : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object highlightPushedSetting(String str, Continuation<? super Unit> continuation) {
        List<CornerByCornerSetting> circuitSettings = this._state.getValue().getCircuitSettings();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(circuitSettings, 10));
        for (CornerByCornerSetting cornerByCornerSettingCopy$default : circuitSettings) {
            if (Intrinsics.areEqual(cornerByCornerSettingCopy$default.getId(), str)) {
                cornerByCornerSettingCopy$default = CornerByCornerSetting.copy$default(cornerByCornerSettingCopy$default, null, null, null, null, null, null, null, null, 0L, 0L, true, 1023, null);
            } else if (cornerByCornerSettingCopy$default.isLastSettingPushed()) {
                cornerByCornerSettingCopy$default = CornerByCornerSetting.copy$default(cornerByCornerSettingCopy$default, null, null, null, null, null, null, null, null, 0L, 0L, false, 1023, null);
            }
            arrayList.add(cornerByCornerSettingCopy$default);
        }
        ArrayList arrayList2 = arrayList;
        MutableStateFlow<CircuitDetailContract.State> mutableStateFlow = this._state;
        while (!mutableStateFlow.compareAndSet(mutableStateFlow.getValue(), CircuitDetailContract.State.copy$default(this._state.getValue(), false, null, arrayList2, null, null, 27, null))) {
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d5, code lost:
    
        if (r0.send(r8, r2) == r3) goto L41;
     */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object pushDefaultSettings(Context context, Continuation<? super Unit> continuation) {
        C05561 c05561;
        String id;
        Context context2;
        Object objMo976pushDefaultSetting0E7RQCE;
        if (continuation instanceof C05561) {
            c05561 = (C05561) continuation;
            if ((c05561.label & Integer.MIN_VALUE) != 0) {
                c05561.label -= Integer.MIN_VALUE;
            } else {
                c05561 = new C05561(continuation);
            }
        } else {
            c05561 = new C05561(continuation);
        }
        Object obj = c05561.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c05561.label;
        ?? r6 = 1;
        try {
            if (i != 0) {
                if (i == 1) {
                    id = (String) c05561.L$1;
                    context2 = (Context) c05561.L$0;
                    ResultKt.throwOnFailure(obj);
                    objMo976pushDefaultSetting0E7RQCE = ((Result) obj).getValue();
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i2 = c05561.I$0;
                    ResultKt.throwOnFailure(obj);
                }
                MutableStateFlow<CircuitDetailContract.State> mutableStateFlow = this._state;
                while (!mutableStateFlow.compareAndSet(mutableStateFlow.getValue(), CircuitDetailContract.State.copy$default(this._state.getValue(), false, null, null, null, null, 30, null))) {
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            MutableStateFlow<CircuitDetailContract.State> mutableStateFlow2 = this._state;
            while (!mutableStateFlow2.compareAndSet(mutableStateFlow2.getValue(), CircuitDetailContract.State.copy$default(this._state.getValue(), true, null, null, null, null, 30, null))) {
            }
            CircuitDetail circuitDetail = this._state.getValue().getCircuitDetail();
            id = circuitDetail != null ? circuitDetail.getId() : null;
            if (id != null) {
                CornerByCornerManager cornerByCornerManager = this.cornerManager;
                c05561.L$0 = SpillingKt.nullOutSpilledVariable(context);
                c05561.L$1 = SpillingKt.nullOutSpilledVariable(id);
                c05561.label = 1;
                context2 = context;
                objMo976pushDefaultSetting0E7RQCE = cornerByCornerManager.mo976pushDefaultSetting0E7RQCE(context2, id, c05561);
                if (objMo976pushDefaultSetting0E7RQCE == coroutine_suspended) {
                }
            } else {
                context2 = context;
                r6 = 0;
                Channel<CircuitDetailContract.SideEffect> channel = this._sideEffect;
                CircuitDetailContract.SideEffect.PushedDefaultSettings pushedDefaultSettings = new CircuitDetailContract.SideEffect.PushedDefaultSettings(r6);
                c05561.L$0 = SpillingKt.nullOutSpilledVariable(context2);
                c05561.L$1 = SpillingKt.nullOutSpilledVariable(id);
                c05561.I$0 = r6;
                c05561.label = 2;
            }
            return coroutine_suspended;
            if (!Result.m1380isSuccessimpl(objMo976pushDefaultSetting0E7RQCE)) {
                r6 = 0;
            }
            Channel<CircuitDetailContract.SideEffect> channel2 = this._sideEffect;
            CircuitDetailContract.SideEffect.PushedDefaultSettings pushedDefaultSettings2 = new CircuitDetailContract.SideEffect.PushedDefaultSettings(r6);
            c05561.L$0 = SpillingKt.nullOutSpilledVariable(context2);
            c05561.L$1 = SpillingKt.nullOutSpilledVariable(id);
            c05561.I$0 = r6;
            c05561.label = 2;
        } catch (Throwable th) {
            MutableStateFlow<CircuitDetailContract.State> mutableStateFlow3 = this._state;
            while (!mutableStateFlow3.compareAndSet(mutableStateFlow3.getValue(), CircuitDetailContract.State.copy$default(this._state.getValue(), false, null, null, null, null, 30, null))) {
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object fetchCircuitLapTimes(String str, Continuation<? super Unit> continuation) {
        C05531 c05531;
        String id;
        Object objMo974getLapTimesgIAlus;
        if (continuation instanceof C05531) {
            c05531 = (C05531) continuation;
            if ((c05531.label & Integer.MIN_VALUE) != 0) {
                c05531.label -= Integer.MIN_VALUE;
            } else {
                c05531 = new C05531(continuation);
            }
        } else {
            c05531 = new C05531(continuation);
        }
        Object obj = c05531.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c05531.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MutableStateFlow<CircuitDetailContract.State> mutableStateFlow = this._state;
            while (!mutableStateFlow.compareAndSet(mutableStateFlow.getValue(), CircuitDetailContract.State.copy$default(this._state.getValue(), true, null, null, null, null, 30, null))) {
            }
            CornerByCornerManager cornerByCornerManager = this.cornerManager;
            CircuitDetail circuitDetail = getState().getValue().getCircuitDetail();
            if (circuitDetail == null || (id = circuitDetail.getId()) == null) {
                id = "";
            }
            List<String> listListOf = CollectionsKt.listOf((Object[]) new String[]{str, id});
            c05531.L$0 = SpillingKt.nullOutSpilledVariable(str);
            c05531.label = 1;
            objMo974getLapTimesgIAlus = cornerByCornerManager.mo974getLapTimesgIAlus(listListOf, c05531);
            if (objMo974getLapTimesgIAlus == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objMo974getLapTimesgIAlus = ((Result) obj).getValue();
        }
        if (Result.m1380isSuccessimpl(objMo974getLapTimesgIAlus)) {
            this.vehicleLapTimes.clear();
            this.vehicleLapTimes.addAll((List) objMo974getLapTimesgIAlus);
            List<LapTime> list = this.vehicleLapTimes;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (!((LapTime) obj2).isHidden()) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = arrayList;
            MutableStateFlow<CircuitDetailContract.State> mutableStateFlow2 = this._state;
            while (!mutableStateFlow2.compareAndSet(mutableStateFlow2.getValue(), CircuitDetailContract.State.copy$default(this._state.getValue(), false, null, null, arrayList2, null, 22, null))) {
            }
        }
        if (Result.m1376exceptionOrNullimpl(objMo974getLapTimesgIAlus) != null) {
            MutableStateFlow<CircuitDetailContract.State> mutableStateFlow3 = this._state;
            while (!mutableStateFlow3.compareAndSet(mutableStateFlow3.getValue(), CircuitDetailContract.State.copy$default(this._state.getValue(), false, null, null, null, null, 30, null))) {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object sortLapTimesByDate(Continuation<? super Unit> continuation) {
        List listSortedWith = CollectionsKt.sortedWith(this.vehicleLapTimes, new Comparator() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailViewModel$sortLapTimesByDate$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Long.valueOf(((LapTime) t2).getDate()), Long.valueOf(((LapTime) t).getDate()));
            }
        });
        MutableStateFlow<CircuitDetailContract.State> mutableStateFlow = this._state;
        while (!mutableStateFlow.compareAndSet(mutableStateFlow.getValue(), CircuitDetailContract.State.copy$default(this._state.getValue(), false, null, null, listSortedWith, null, 23, null))) {
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object sortLapTimesByBestTime(Continuation<? super Unit> continuation) {
        List listSortedWith = CollectionsKt.sortedWith(this.vehicleLapTimes, new Comparator() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailViewModel$sortLapTimesByBestTime$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Long.valueOf(((LapTime) t).getLapTime()), Long.valueOf(((LapTime) t2).getLapTime()));
            }
        });
        MutableStateFlow<CircuitDetailContract.State> mutableStateFlow = this._state;
        while (!mutableStateFlow.compareAndSet(mutableStateFlow.getValue(), CircuitDetailContract.State.copy$default(this._state.getValue(), false, null, null, listSortedWith, null, 23, null))) {
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object deleteCircuitLapTime(String str, Continuation<? super Unit> continuation) {
        C05491 c05491;
        Object next;
        if (continuation instanceof C05491) {
            c05491 = (C05491) continuation;
            if ((c05491.label & Integer.MIN_VALUE) != 0) {
                c05491.label -= Integer.MIN_VALUE;
            } else {
                c05491 = new C05491(continuation);
            }
        } else {
            c05491 = new C05491(continuation);
        }
        Object obj = c05491.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c05491.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Iterator<T> it2 = this.vehicleLapTimes.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!Intrinsics.areEqual(((LapTime) next).getId(), str));
            LapTime lapTime = (LapTime) next;
            if (lapTime != null) {
                lapTime.setHidden(true);
            }
            if (lapTime != null) {
                CornerByCornerManager cornerByCornerManager = this.cornerManager;
                c05491.L$0 = SpillingKt.nullOutSpilledVariable(str);
                c05491.L$1 = SpillingKt.nullOutSpilledVariable(lapTime);
                c05491.L$2 = SpillingKt.nullOutSpilledVariable(lapTime);
                c05491.I$0 = 0;
                c05491.label = 1;
                if (cornerByCornerManager.deleteLapTime(lapTime, c05491) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i2 = c05491.I$0;
            ResultKt.throwOnFailure(obj);
        }
        List<LapTime> list = this.vehicleLapTimes;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (!((LapTime) obj2).isHidden()) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = arrayList;
        MutableStateFlow<CircuitDetailContract.State> mutableStateFlow = this._state;
        while (!mutableStateFlow.compareAndSet(mutableStateFlow.getValue(), CircuitDetailContract.State.copy$default(this._state.getValue(), false, null, null, arrayList2, null, 23, null))) {
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object fetchCircuitTelemetryFiles(Continuation<? super Unit> continuation) {
        C05551 c05551;
        String id;
        Object objMo968fetchCircuitTelemetryFilesgIAlus;
        String name;
        String strReplace$default;
        if (continuation instanceof C05551) {
            c05551 = (C05551) continuation;
            if ((c05551.label & Integer.MIN_VALUE) != 0) {
                c05551.label -= Integer.MIN_VALUE;
            } else {
                c05551 = new C05551(continuation);
            }
        } else {
            c05551 = new C05551(continuation);
        }
        Object obj = c05551.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c05551.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CircuitDetail circuitDetail = getState().getValue().getCircuitDetail();
            if (circuitDetail != null && (id = circuitDetail.getId()) != null) {
                MutableStateFlow<CircuitDetailContract.State> mutableStateFlow = this._state;
                while (!mutableStateFlow.compareAndSet(mutableStateFlow.getValue(), CircuitDetailContract.State.copy$default(this._state.getValue(), true, null, null, null, null, 30, null))) {
                }
                List<String> listMutableListOf = CollectionsKt.mutableListOf(id);
                CircuitDetail circuitDetail2 = getState().getValue().getCircuitDetail();
                if (circuitDetail2 != null && (name = circuitDetail2.getName()) != null && (strReplace$default = StringsKt.replace$default(name, " ", "_", false, 4, (Object) null)) != null) {
                    Boxing.boxBoolean(listMutableListOf.add(strReplace$default));
                }
                CornerByCornerManager cornerByCornerManager = this.cornerManager;
                c05551.L$0 = SpillingKt.nullOutSpilledVariable(id);
                c05551.L$1 = SpillingKt.nullOutSpilledVariable(listMutableListOf);
                c05551.I$0 = 0;
                c05551.label = 1;
                objMo968fetchCircuitTelemetryFilesgIAlus = cornerByCornerManager.mo968fetchCircuitTelemetryFilesgIAlus(listMutableListOf, c05551);
                if (objMo968fetchCircuitTelemetryFilesgIAlus == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        int i2 = c05551.I$0;
        ResultKt.throwOnFailure(obj);
        objMo968fetchCircuitTelemetryFilesgIAlus = ((Result) obj).getValue();
        if (Result.m1380isSuccessimpl(objMo968fetchCircuitTelemetryFilesgIAlus)) {
            List list = (List) objMo968fetchCircuitTelemetryFilesgIAlus;
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                ((TelemetryFile) it2.next()).setSelected(false);
            }
            List listSortedWith = CollectionsKt.sortedWith(list, new Comparator() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailViewModel$fetchCircuitTelemetryFiles$lambda$0$2$$inlined$sortedByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Long.valueOf(((TelemetryFile) t2).getDate()), Long.valueOf(((TelemetryFile) t).getDate()));
                }
            });
            MutableStateFlow<CircuitDetailContract.State> mutableStateFlow2 = this._state;
            while (!mutableStateFlow2.compareAndSet(mutableStateFlow2.getValue(), CircuitDetailContract.State.copy$default(this._state.getValue(), false, null, null, null, listSortedWith, 14, null))) {
            }
        }
        if (Result.m1376exceptionOrNullimpl(objMo968fetchCircuitTelemetryFilesgIAlus) != null) {
            MutableStateFlow<CircuitDetailContract.State> mutableStateFlow3 = this._state;
            while (!mutableStateFlow3.compareAndSet(mutableStateFlow3.getValue(), CircuitDetailContract.State.copy$default(this._state.getValue(), false, null, null, null, null, 30, null))) {
            }
        }
        Result.m1372boximpl(objMo968fetchCircuitTelemetryFilesgIAlus);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:48:0x0154  */
    /* JADX WARN: Code duplicated, block: B:57:? A[LOOP:0: B:49:0x0156->B:57:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0194, code lost:
    
        if (r0.send(r8, r3) == r4) goto L53;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object deleteCircuitTelemetryFile(TelemetryFile telemetryFile, Continuation<? super Unit> continuation) {
        C05511 c05511;
        Object objMo966deleteCircuitTelemetryFilegIAlus;
        TelemetryFile telemetryFile2;
        Object obj;
        Throwable thM1376exceptionOrNullimpl;
        MutableStateFlow<CircuitDetailContract.State> mutableStateFlow;
        TelemetryFile telemetryFile3 = telemetryFile;
        if (continuation instanceof C05511) {
            c05511 = (C05511) continuation;
            if ((c05511.label & Integer.MIN_VALUE) != 0) {
                c05511.label -= Integer.MIN_VALUE;
            } else {
                c05511 = new C05511(continuation);
            }
        } else {
            c05511 = new C05511(continuation);
        }
        Object obj2 = c05511.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c05511.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj2);
            MutableStateFlow<CircuitDetailContract.State> mutableStateFlow2 = this._state;
            while (!mutableStateFlow2.compareAndSet(mutableStateFlow2.getValue(), CircuitDetailContract.State.copy$default(this._state.getValue(), true, null, null, null, null, 30, null))) {
            }
            CornerByCornerManager cornerByCornerManager = this.cornerManager;
            c05511.L$0 = telemetryFile3;
            c05511.label = 1;
            objMo966deleteCircuitTelemetryFilegIAlus = cornerByCornerManager.mo966deleteCircuitTelemetryFilegIAlus(telemetryFile3, c05511);
            if (objMo966deleteCircuitTelemetryFilegIAlus != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            telemetryFile3 = (TelemetryFile) c05511.L$0;
            ResultKt.throwOnFailure(obj2);
            objMo966deleteCircuitTelemetryFilegIAlus = ((Result) obj2).getValue();
        } else if (i == 2) {
            int i2 = c05511.I$0;
            boolean z = c05511.Z$0;
            obj = c05511.L$1;
            telemetryFile2 = (TelemetryFile) c05511.L$0;
            ResultKt.throwOnFailure(obj2);
            objMo966deleteCircuitTelemetryFilegIAlus = obj;
            telemetryFile3 = telemetryFile2;
            thM1376exceptionOrNullimpl = Result.m1376exceptionOrNullimpl(objMo966deleteCircuitTelemetryFilegIAlus);
            if (thM1376exceptionOrNullimpl != null) {
                mutableStateFlow = this._state;
                while (!mutableStateFlow.compareAndSet(mutableStateFlow.getValue(), CircuitDetailContract.State.copy$default(this._state.getValue(), false, null, null, null, null, 30, null))) {
                }
                Channel<CircuitDetailContract.SideEffect> channel = this._sideEffect;
                CircuitDetailContract.SideEffect.ErrorToast errorToast = CircuitDetailContract.SideEffect.ErrorToast.INSTANCE;
                c05511.L$0 = SpillingKt.nullOutSpilledVariable(telemetryFile3);
                c05511.L$1 = objMo966deleteCircuitTelemetryFilegIAlus;
                c05511.L$2 = SpillingKt.nullOutSpilledVariable(thM1376exceptionOrNullimpl);
                c05511.I$0 = 0;
                c05511.label = 3;
            }
        } else {
            if (i != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i3 = c05511.I$0;
            Object obj3 = c05511.L$1;
            ResultKt.throwOnFailure(obj2);
        }
        return Unit.INSTANCE;
        if (Result.m1380isSuccessimpl(objMo966deleteCircuitTelemetryFilegIAlus)) {
            boolean zBooleanValue = ((Boolean) objMo966deleteCircuitTelemetryFilegIAlus).booleanValue();
            if (zBooleanValue) {
                List<TelemetryFile> circuitTelemetryFiles = getState().getValue().getCircuitTelemetryFiles();
                ArrayList arrayList = new ArrayList();
                for (Object obj4 : circuitTelemetryFiles) {
                    if (!Intrinsics.areEqual(telemetryFile3, (TelemetryFile) obj4)) {
                        arrayList.add(obj4);
                    }
                }
                ArrayList arrayList2 = arrayList;
                MutableStateFlow<CircuitDetailContract.State> mutableStateFlow3 = this._state;
                while (!mutableStateFlow3.compareAndSet(mutableStateFlow3.getValue(), CircuitDetailContract.State.copy$default(this._state.getValue(), false, null, null, null, arrayList2, 14, null))) {
                }
            } else {
                MutableStateFlow<CircuitDetailContract.State> mutableStateFlow4 = this._state;
                while (!mutableStateFlow4.compareAndSet(mutableStateFlow4.getValue(), CircuitDetailContract.State.copy$default(this._state.getValue(), false, null, null, null, null, 30, null))) {
                }
                Channel<CircuitDetailContract.SideEffect> channel2 = this._sideEffect;
                CircuitDetailContract.SideEffect.ErrorToast errorToast2 = CircuitDetailContract.SideEffect.ErrorToast.INSTANCE;
                c05511.L$0 = SpillingKt.nullOutSpilledVariable(telemetryFile3);
                c05511.L$1 = objMo966deleteCircuitTelemetryFilegIAlus;
                c05511.Z$0 = zBooleanValue;
                c05511.I$0 = 0;
                c05511.label = 2;
                if (channel2.send(errorToast2, c05511) != coroutine_suspended) {
                    telemetryFile2 = telemetryFile3;
                    obj = objMo966deleteCircuitTelemetryFilegIAlus;
                    objMo966deleteCircuitTelemetryFilegIAlus = obj;
                    telemetryFile3 = telemetryFile2;
                }
            }
            return coroutine_suspended;
        }
        thM1376exceptionOrNullimpl = Result.m1376exceptionOrNullimpl(objMo966deleteCircuitTelemetryFilegIAlus);
        if (thM1376exceptionOrNullimpl != null) {
            mutableStateFlow = this._state;
            while (!mutableStateFlow.compareAndSet(mutableStateFlow.getValue(), CircuitDetailContract.State.copy$default(this._state.getValue(), false, null, null, null, null, 30, null))) {
            }
            Channel<CircuitDetailContract.SideEffect> channel3 = this._sideEffect;
            CircuitDetailContract.SideEffect.ErrorToast errorToast3 = CircuitDetailContract.SideEffect.ErrorToast.INSTANCE;
            c05511.L$0 = SpillingKt.nullOutSpilledVariable(telemetryFile3);
            c05511.L$1 = objMo966deleteCircuitTelemetryFilegIAlus;
            c05511.L$2 = SpillingKt.nullOutSpilledVariable(thM1376exceptionOrNullimpl);
            c05511.I$0 = 0;
            c05511.label = 3;
        }
        return Unit.INSTANCE;
    }
}
