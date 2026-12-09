package com.piaggio.bike.data.sos;

import androidx.collection.ArrayMap;
import androidx.collection.SimpleArrayMap;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.facebook.internal.FacebookRequestErrorClassification;
import com.gigya.android.sdk.account.models.Phone;
import com.gigya.android.sdk.account.models.Profile;
import com.gigya.android.sdk.ui.plugin.PluginAuthEventDef;
import com.google.android.gms.maps.model.LatLng;
import com.hella.pmp3lib.BLE;
import com.piaggio.bike.core.di.qualifier.Brand;
import com.piaggio.bike.data.authentication.GigyaManager;
import com.piaggio.bike.data.repository.SosRepository;
import com.piaggio.bike.data.sos.model.SosSendingEventState;
import com.piaggio.bike.ui.sos.exception.EmptyContactsException;
import com.piaggio.bike.ui.sos.model.SosConnection;
import com.piaggio.bike.ui.sos.model.SosEvent;
import com.piaggio.bike.ui.sos.model.SosUserProfile;
import com.piaggio.bike.utils.LocationHelper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import retrofit2.HttpException;
import timber.log.Timber;

/* JADX INFO: compiled from: SosManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0016J\b\u0010\u001d\u001a\u00020\u001cH\u0016J\u0016\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\r0\u001b2\u0006\u0010\u001f\u001a\u00020\u0007H\u0016JA\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010!\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u00072\b\u0010\"\u001a\u0004\u0018\u00010\u00072\b\u0010#\u001a\u0004\u0018\u00010\u00072\b\u0010$\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0002\u0010&J\u0016\u0010'\u001a\b\u0012\u0004\u0012\u00020%0\u001b2\u0006\u0010(\u001a\u00020\u0007H\u0016J\u0010\u0010)\u001a\u00020\u001c2\u0006\u0010(\u001a\u00020\u0007H\u0016J\u0016\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010+\u001a\u00020\rH\u0016J\u0016\u0010,\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010+\u001a\u00020\rH\u0016J(\u0010-\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010(\u001a\u00020\u00072\u0006\u0010$\u001a\u00020%2\b\u0010\"\u001a\u0004\u0018\u00010\u0007H\u0016J\u0016\u0010.\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010(\u001a\u00020\u0007H\u0016J\u0010\u0010/\u001a\u00020\u001c2\u0006\u00100\u001a\u00020\u0011H\u0016J\u0016\u00101\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u00102\u001a\u00020\u0007H\u0016J\b\u00103\u001a\u00020\u001cH\u0016J\u000e\u00104\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0016J\u0010\u00105\u001a\u00020\u001c2\u0006\u00100\u001a\u00020\u0011H\u0016J\b\u00106\u001a\u00020\u001cH\u0016J\u0016\u00107\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u00108\u001a\u00020\u0007H\u0016J\u0010\u00109\u001a\u00020\u001c2\u0006\u00100\u001a\u00020\u0011H\u0002J\u0010\u0010:\u001a\u00020\u001c2\u0006\u00108\u001a\u00020\u0007H\u0002J\u0016\u0010;\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0\u001bH\u0016J\u0016\u0010<\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0\u001bH\u0016J\u0016\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00110\u001b2\u0006\u00108\u001a\u00020\u0007H\u0016J\u0014\u0010=\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\f0\u001bH\u0016J\u000e\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00130\u001bH\u0016J\u0014\u0010?\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\f0\u001bH\u0016J\b\u0010@\u001a\u00020\u001cH\u0016J.\u0010A\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0B2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002J\u0010\u0010D\u001a\u00020\u001c2\u0006\u00100\u001a\u00020\u0011H\u0002J0\u0010E\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00072\b\u0010!\u001a\u0004\u0018\u00010\u00072\b\u0010F\u001a\u0004\u0018\u00010\u00072\b\u0010G\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010H\u001a\u00020\u001c2\b\u0010F\u001a\u0004\u0018\u00010\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00110\u00100\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00110\u00100\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006I"}, d2 = {"Lcom/piaggio/bike/data/sos/SosManagerImpl;", "Lcom/piaggio/bike/data/sos/SosManager;", "sosRepository", "Lcom/piaggio/bike/data/repository/SosRepository;", "locationHelper", "Lcom/piaggio/bike/utils/LocationHelper;", "brand", "", "<init>", "(Lcom/piaggio/bike/data/repository/SosRepository;Lcom/piaggio/bike/utils/LocationHelper;Ljava/lang/String;)V", "_connectionsState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/piaggio/bike/ui/sos/model/SosConnection;", "_requestsState", "_receivingEventState", "Landroidx/collection/ArrayMap;", "Lcom/piaggio/bike/ui/sos/model/SosEvent;", "_sendingEventState", "Lcom/piaggio/bike/data/sos/model/SosSendingEventState;", "_pendingSendingEventState", "localDataObserverJob", "Lkotlinx/coroutines/Job;", "timerSendingEventJob", "scope", "Lkotlinx/coroutines/CoroutineScope;", "getConnections", "Lkotlinx/coroutines/flow/Flow;", "", "getConnectionsInternal", "getConnection", "email", PluginAuthEventDef.ADD_CONNECTION, "fullName", "phoneNumber", "relationship", "primaryContact", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lkotlinx/coroutines/flow/Flow;", "deleteConnection", "connectionId", "deleteConnectionLocal", "acceptConnection", "connection", "declineConnection", "togglePrimaryConnection", "deleteRequest", "onReceiveSosEvent", "sosEvent", "ignoreReceivingEvent", "senderEmail", "startTimerSendingEvent", "sendSosEvent", "onUpdateSosEvent", "cancelSendingEvent", "markSosSafe", "eventId", "cacheSendingEventInternal", "removeSendingEventInternal", "getConnectionObserver", "getRequestObserver", "getSosReceivingEventObserver", "getSosSendingEventObserver", "getSosPendingSendingEventObserver", "clearSosEventSession", "classifyConnection", "Lkotlin/Pair;", "connections", "cacheEventInternal", "createSosUserProfile", "playerId", "preferredLanguage", PluginAuthEventDef.LOGOUT, "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SosManagerImpl implements SosManager {
    private final MutableStateFlow<List<SosConnection>> _connectionsState;
    private final MutableStateFlow<ArrayMap<String, SosEvent>> _pendingSendingEventState;
    private final MutableStateFlow<ArrayMap<String, SosEvent>> _receivingEventState;
    private final MutableStateFlow<List<SosConnection>> _requestsState;
    private final MutableStateFlow<SosSendingEventState> _sendingEventState;
    private final String brand;
    private Job localDataObserverJob;
    private final LocationHelper locationHelper;
    private final CoroutineScope scope;
    private final SosRepository sosRepository;
    private Job timerSendingEventJob;

    @Inject
    public SosManagerImpl(SosRepository sosRepository, LocationHelper locationHelper, @Brand String brand) {
        Intrinsics.checkNotNullParameter(sosRepository, "sosRepository");
        Intrinsics.checkNotNullParameter(locationHelper, "locationHelper");
        Intrinsics.checkNotNullParameter(brand, "brand");
        this.sosRepository = sosRepository;
        this.locationHelper = locationHelper;
        this.brand = brand;
        this._connectionsState = StateFlowKt.MutableStateFlow(null);
        this._requestsState = StateFlowKt.MutableStateFlow(null);
        this._receivingEventState = StateFlowKt.MutableStateFlow(new ArrayMap());
        MutableStateFlow<SosSendingEventState> MutableStateFlow = StateFlowKt.MutableStateFlow(SosSendingEventState.Idle.INSTANCE);
        this._sendingEventState = MutableStateFlow;
        this._pendingSendingEventState = StateFlowKt.MutableStateFlow(new ArrayMap());
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO());
        this.scope = CoroutineScope;
        final Flow<List<SosConnection>> flowObserveConnectionsLocal = sosRepository.observeConnectionsLocal();
        this.localDataObserverJob = FlowKt.launchIn(FlowKt.onEach(new Flow<Pair<? extends List<? extends SosConnection>, ? extends List<? extends SosConnection>>>() { // from class: com.piaggio.bike.data.sos.SosManagerImpl$special$$inlined$map$1

            /* JADX INFO: renamed from: com.piaggio.bike.data.sos.SosManagerImpl$special$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;
                final /* synthetic */ SosManagerImpl receiver$inlined;

                /* JADX INFO: renamed from: com.piaggio.bike.data.sos.SosManagerImpl$special$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.data.sos.SosManagerImpl$special$$inlined$map$1$2", f = "SosManager.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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

                public AnonymousClass2(FlowCollector flowCollector, SosManagerImpl sosManagerImpl) {
                    this.$this_unsafeFlow = flowCollector;
                    this.receiver$inlined = sosManagerImpl;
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
                        Pair pairClassifyConnection = this.receiver$inlined.classifyConnection((List) obj);
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(pairClassifyConnection, anonymousClass1) == coroutine_suspended) {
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
            public Object collect(FlowCollector<? super Pair<? extends List<? extends SosConnection>, ? extends List<? extends SosConnection>>> flowCollector, Continuation continuation) {
                Object objCollect = flowObserveConnectionsLocal.collect(new AnonymousClass2(flowCollector, this), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, new AnonymousClass2(null)), CoroutineScope);
        final MutableStateFlow<SosSendingEventState> mutableStateFlow = MutableStateFlow;
        FlowKt.launchIn(FlowKt.transformLatest(new Flow<Object>() { // from class: com.piaggio.bike.data.sos.SosManagerImpl$special$$inlined$filterIsInstance$1

            /* JADX INFO: renamed from: com.piaggio.bike.data.sos.SosManagerImpl$special$$inlined$filterIsInstance$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.data.sos.SosManagerImpl$special$$inlined$filterIsInstance$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.data.sos.SosManagerImpl$special$$inlined$filterIsInstance$1$2", f = "SosManager.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof SosSendingEventState.Sending) {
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
                Object objCollect = mutableStateFlow.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, new SosManagerImpl$special$$inlined$flatMapLatest$1(null, this)), CoroutineScope);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.sos.SosManagerImpl$2, reason: invalid class name */
    /* JADX INFO: compiled from: SosManager.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u001e\u0010\u0002\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "<destruct>", "Lkotlin/Pair;", "", "Lcom/piaggio/bike/ui/sos/model/SosConnection;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.sos.SosManagerImpl$2", f = "SosManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<Pair<? extends List<? extends SosConnection>, ? extends List<? extends SosConnection>>, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = SosManagerImpl.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Pair<? extends List<? extends SosConnection>, ? extends List<? extends SosConnection>> pair, Continuation<? super Unit> continuation) {
            return invoke2((Pair<? extends List<SosConnection>, ? extends List<SosConnection>>) pair, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Pair<? extends List<SosConnection>, ? extends List<SosConnection>> pair, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(pair, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Pair pair = (Pair) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List list = (List) pair.component1();
            List list2 = (List) pair.component2();
            Timber.INSTANCE.d("[SOS] Update contact state event from local repo", new Object[0]);
            SosManagerImpl.this._connectionsState.setValue(list);
            SosManagerImpl.this._requestsState.setValue(list2);
            return Unit.INSTANCE;
        }
    }

    @Override // com.piaggio.bike.data.sos.SosManager
    public Flow<Unit> getConnections() {
        final Flow<List<SosConnection>> connectionsRemote = this.sosRepository.getConnectionsRemote(this.brand);
        return new Flow<Unit>() { // from class: com.piaggio.bike.data.sos.SosManagerImpl$getConnections$$inlined$map$1

            /* JADX INFO: renamed from: com.piaggio.bike.data.sos.SosManagerImpl$getConnections$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;
                final /* synthetic */ SosManagerImpl this$0;

                /* JADX INFO: renamed from: com.piaggio.bike.data.sos.SosManagerImpl$getConnections$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.data.sos.SosManagerImpl$getConnections$$inlined$map$1$2", f = "SosManager.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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

                public AnonymousClass2(FlowCollector flowCollector, SosManagerImpl sosManagerImpl) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = sosManagerImpl;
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
                        this.this$0.sosRepository.insertConnectionsLocal((List) obj);
                        Unit unit = Unit.INSTANCE;
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(unit, anonymousClass1) == coroutine_suspended) {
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
            public Object collect(FlowCollector<? super Unit> flowCollector, Continuation continuation) {
                Object objCollect = connectionsRemote.collect(new AnonymousClass2(flowCollector, this), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.sos.SosManagerImpl$getConnectionsInternal$1, reason: invalid class name */
    /* JADX INFO: compiled from: SosManager.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "throwable", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.sos.SosManagerImpl$getConnectionsInternal$1", f = "SosManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function3<FlowCollector<? super Unit>, Throwable, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector<? super Unit> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
            anonymousClass1.L$0 = th;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Throwable th = (Throwable) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Timber.INSTANCE.e(th);
            return Unit.INSTANCE;
        }
    }

    @Override // com.piaggio.bike.data.sos.SosManager
    public void getConnectionsInternal() {
        FlowKt.launchIn(FlowKt.m2928catch(getConnections(), new AnonymousClass1(null)), this.scope);
    }

    @Override // com.piaggio.bike.data.sos.SosManager
    public Flow<SosConnection> getConnection(String email) {
        Intrinsics.checkNotNullParameter(email, "email");
        return this.sosRepository.getConnectionRemote(this.brand, email);
    }

    @Override // com.piaggio.bike.data.sos.SosManager
    public Flow<Unit> addConnection(String fullName, String email, String phoneNumber, String relationship, Boolean primaryContact) {
        Intrinsics.checkNotNullParameter(fullName, "fullName");
        Intrinsics.checkNotNullParameter(email, "email");
        final Flow<SosConnection> flowAddConnection = this.sosRepository.addConnection(this.brand, fullName, email, phoneNumber, relationship, primaryContact);
        return new Flow<Unit>() { // from class: com.piaggio.bike.data.sos.SosManagerImpl$addConnection$$inlined$map$1

            /* JADX INFO: renamed from: com.piaggio.bike.data.sos.SosManagerImpl$addConnection$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;
                final /* synthetic */ SosManagerImpl this$0;

                /* JADX INFO: renamed from: com.piaggio.bike.data.sos.SosManagerImpl$addConnection$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.data.sos.SosManagerImpl$addConnection$$inlined$map$1$2", f = "SosManager.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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

                public AnonymousClass2(FlowCollector flowCollector, SosManagerImpl sosManagerImpl) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = sosManagerImpl;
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
                        this.this$0.sosRepository.insertConnectionLocal((SosConnection) obj);
                        Unit unit = Unit.INSTANCE;
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(unit, anonymousClass1) == coroutine_suspended) {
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
            public Object collect(FlowCollector<? super Unit> flowCollector, Continuation continuation) {
                Object objCollect = flowAddConnection.collect(new AnonymousClass2(flowCollector, this), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
    }

    @Override // com.piaggio.bike.data.sos.SosManager
    public Flow<Boolean> deleteConnection(String connectionId) {
        Intrinsics.checkNotNullParameter(connectionId, "connectionId");
        return this.sosRepository.deleteConnection(this.brand, connectionId);
    }

    @Override // com.piaggio.bike.data.sos.SosManager
    public void deleteConnectionLocal(String connectionId) {
        Intrinsics.checkNotNullParameter(connectionId, "connectionId");
        this.sosRepository.deleteConnectionLocal(connectionId);
    }

    @Override // com.piaggio.bike.data.sos.SosManager
    public Flow<Unit> acceptConnection(final SosConnection connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        SosRepository sosRepository = this.sosRepository;
        String str = this.brand;
        String id = connection.getId();
        Intrinsics.checkNotNull(id);
        final Flow<Boolean> flowAcceptConnection = sosRepository.acceptConnection(str, id);
        return new Flow<Unit>() { // from class: com.piaggio.bike.data.sos.SosManagerImpl$acceptConnection$$inlined$map$1

            /* JADX INFO: renamed from: com.piaggio.bike.data.sos.SosManagerImpl$acceptConnection$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ SosConnection $connection$inlined;
                final /* synthetic */ FlowCollector $this_unsafeFlow;
                final /* synthetic */ SosManagerImpl this$0;

                /* JADX INFO: renamed from: com.piaggio.bike.data.sos.SosManagerImpl$acceptConnection$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.data.sos.SosManagerImpl$acceptConnection$$inlined$map$1$2", f = "SosManager.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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

                public AnonymousClass2(FlowCollector flowCollector, SosManagerImpl sosManagerImpl, SosConnection sosConnection) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = sosManagerImpl;
                    this.$connection$inlined = sosConnection;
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
                        ((Boolean) obj).booleanValue();
                        this.this$0.sosRepository.acceptConnectionLocal(this.$connection$inlined);
                        Unit unit = Unit.INSTANCE;
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(unit, anonymousClass1) == coroutine_suspended) {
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
            public Object collect(FlowCollector<? super Unit> flowCollector, Continuation continuation) {
                Object objCollect = flowAcceptConnection.collect(new AnonymousClass2(flowCollector, this, connection), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
    }

    @Override // com.piaggio.bike.data.sos.SosManager
    public Flow<Unit> declineConnection(final SosConnection connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        SosRepository sosRepository = this.sosRepository;
        String str = this.brand;
        String id = connection.getId();
        Intrinsics.checkNotNull(id);
        final Flow<Boolean> flowDeclineConnection = sosRepository.declineConnection(str, id);
        return new Flow<Unit>() { // from class: com.piaggio.bike.data.sos.SosManagerImpl$declineConnection$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Unit> flowCollector, Continuation continuation) {
                Object objCollect = flowDeclineConnection.collect(new AnonymousClass2(flowCollector, this, connection), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.data.sos.SosManagerImpl$declineConnection$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ SosConnection $connection$inlined;
                final /* synthetic */ FlowCollector $this_unsafeFlow;
                final /* synthetic */ SosManagerImpl this$0;

                /* JADX INFO: renamed from: com.piaggio.bike.data.sos.SosManagerImpl$declineConnection$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.data.sos.SosManagerImpl$declineConnection$$inlined$map$1$2", f = "SosManager.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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

                public AnonymousClass2(FlowCollector flowCollector, SosManagerImpl sosManagerImpl, SosConnection sosConnection) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = sosManagerImpl;
                    this.$connection$inlined = sosConnection;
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
                        ((Boolean) obj).booleanValue();
                        this.this$0.sosRepository.declineConnectionLocal(this.$connection$inlined);
                        Unit unit = Unit.INSTANCE;
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(unit, anonymousClass1) == coroutine_suspended) {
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

    @Override // com.piaggio.bike.data.sos.SosManager
    public Flow<Unit> togglePrimaryConnection(String connectionId, boolean primaryContact, String phoneNumber) {
        Intrinsics.checkNotNullParameter(connectionId, "connectionId");
        final Flow<SosConnection> flow = this.sosRepository.togglePrimaryConnection(this.brand, connectionId, primaryContact, phoneNumber);
        return new Flow<Unit>() { // from class: com.piaggio.bike.data.sos.SosManagerImpl$togglePrimaryConnection$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Unit> flowCollector, Continuation continuation) {
                Object objCollect = flow.collect(new AnonymousClass2(flowCollector, this), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.data.sos.SosManagerImpl$togglePrimaryConnection$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;
                final /* synthetic */ SosManagerImpl this$0;

                /* JADX INFO: renamed from: com.piaggio.bike.data.sos.SosManagerImpl$togglePrimaryConnection$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.data.sos.SosManagerImpl$togglePrimaryConnection$$inlined$map$1$2", f = "SosManager.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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

                public AnonymousClass2(FlowCollector flowCollector, SosManagerImpl sosManagerImpl) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = sosManagerImpl;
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
                        this.this$0.sosRepository.togglePrimaryConnectionLocal((SosConnection) obj);
                        Unit unit = Unit.INSTANCE;
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(unit, anonymousClass1) == coroutine_suspended) {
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

    @Override // com.piaggio.bike.data.sos.SosManager
    public Flow<Unit> deleteRequest(final String connectionId) {
        Intrinsics.checkNotNullParameter(connectionId, "connectionId");
        final Flow<Boolean> flowDeleteConnection = this.sosRepository.deleteConnection(this.brand, connectionId);
        return new Flow<Unit>() { // from class: com.piaggio.bike.data.sos.SosManagerImpl$deleteRequest$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Unit> flowCollector, Continuation continuation) {
                Object objCollect = flowDeleteConnection.collect(new AnonymousClass2(flowCollector, this, connectionId), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.data.sos.SosManagerImpl$deleteRequest$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ String $connectionId$inlined;
                final /* synthetic */ FlowCollector $this_unsafeFlow;
                final /* synthetic */ SosManagerImpl this$0;

                /* JADX INFO: renamed from: com.piaggio.bike.data.sos.SosManagerImpl$deleteRequest$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.data.sos.SosManagerImpl$deleteRequest$$inlined$map$1$2", f = "SosManager.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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

                public AnonymousClass2(FlowCollector flowCollector, SosManagerImpl sosManagerImpl, String str) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = sosManagerImpl;
                    this.$connectionId$inlined = str;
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
                        ((Boolean) obj).booleanValue();
                        this.this$0.sosRepository.deleteConnectionLocal(this.$connectionId$inlined);
                        Unit unit = Unit.INSTANCE;
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(unit, anonymousClass1) == coroutine_suspended) {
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

    @Override // com.piaggio.bike.data.sos.SosManager
    public void onReceiveSosEvent(SosEvent sosEvent) {
        Intrinsics.checkNotNullParameter(sosEvent, "sosEvent");
        cacheEventInternal(sosEvent);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.sos.SosManagerImpl$ignoreReceivingEvent$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SosManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.sos.SosManagerImpl$ignoreReceivingEvent$1", f = "SosManager.kt", i = {0, 0}, l = {153}, m = "invokeSuspend", n = {"$this$flow", "newCachedEvent"}, nl = {154}, s = {"L$0", "L$1"}, v = 2)
    static final class C04381 extends SuspendLambda implements Function2<FlowCollector<? super Unit>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $senderEmail;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04381(String str, Continuation<? super C04381> continuation) {
            super(2, continuation);
            this.$senderEmail = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04381 c04381 = SosManagerImpl.this.new C04381(this.$senderEmail, continuation);
            c04381.L$0 = obj;
            return c04381;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super Unit> flowCollector, Continuation<? super Unit> continuation) {
            return ((C04381) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ArrayMap arrayMap = new ArrayMap((SimpleArrayMap) SosManagerImpl.this._receivingEventState.getValue());
                Map map = (Map) SosManagerImpl.this._receivingEventState.getValue();
                String str = this.$senderEmail;
                for (Map.Entry entry : map.entrySet()) {
                    String str2 = (String) entry.getKey();
                    if (Intrinsics.areEqual(((SosEvent) entry.getValue()).getSenderEmailAddress(), str)) {
                        arrayMap.remove(str2);
                    }
                }
                SosManagerImpl.this._receivingEventState.setValue(arrayMap);
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.L$1 = SpillingKt.nullOutSpilledVariable(arrayMap);
                this.label = 1;
                if (flowCollector.emit(Unit.INSTANCE, this) == coroutine_suspended) {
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

    @Override // com.piaggio.bike.data.sos.SosManager
    public Flow<Unit> ignoreReceivingEvent(String senderEmail) {
        Intrinsics.checkNotNullParameter(senderEmail, "senderEmail");
        return FlowKt.flow(new C04381(senderEmail, null));
    }

    @Override // com.piaggio.bike.data.sos.SosManager
    public void startTimerSendingEvent() {
        if (this.timerSendingEventJob != null) {
            return;
        }
        this._sendingEventState.setValue(SosSendingEventState.Idle.INSTANCE);
        this.timerSendingEventJob = FlowKt.launchIn(FlowKt.onEach(FlowKt.asFlow(CollectionsKt.asSequence(RangesKt.downTo(30, 0))), new C04411(null)), this.scope);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.sos.SosManagerImpl$startTimerSendingEvent$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SosManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "remainingTime", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.sos.SosManagerImpl$startTimerSendingEvent$1", f = "SosManager.kt", i = {0, 1}, l = {173, 178}, m = "invokeSuspend", n = {"remainingTime", "remainingTime"}, nl = {174, 180}, s = {"I$0", "I$0"}, v = 2)
    static final class C04411 extends SuspendLambda implements Function2<Integer, Continuation<? super Unit>, Object> {
        /* synthetic */ int I$0;
        int label;

        C04411(Continuation<? super C04411> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04411 c04411 = SosManagerImpl.this.new C04411(continuation);
            c04411.I$0 = ((Number) obj).intValue();
            return c04411;
        }

        public final Object invoke(int i, Continuation<? super Unit> continuation) {
            return ((C04411) create(Integer.valueOf(i), continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Integer num, Continuation<? super Unit> continuation) {
            return invoke(num.intValue(), continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0040, code lost:
        
            if (kotlinx.coroutines.DelayKt.delay(50, r5) == r1) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x006d, code lost:
        
            if (kotlinx.coroutines.DelayKt.delay(1000, r5) == r1) goto L21;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            int i = this.I$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                SosManagerImpl.this._sendingEventState.setValue(new SosSendingEventState.Countdown(i));
                if (i == 0) {
                    this.I$0 = i;
                    this.label = 1;
                } else {
                    this.I$0 = i;
                    this.label = 2;
                }
                return coroutine_suspended;
            }
            if (i2 == 1) {
                ResultKt.throwOnFailure(obj);
                SosManagerImpl.this._sendingEventState.setValue(SosSendingEventState.Sending.INSTANCE);
                Job job = SosManagerImpl.this.timerSendingEventJob;
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                SosManagerImpl.this.timerSendingEventJob = null;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.sos.SosManagerImpl$sendSosEvent$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SosManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.sos.SosManagerImpl$sendSosEvent$1", f = "SosManager.kt", i = {0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4}, l = {FacebookRequestErrorClassification.EC_INVALID_TOKEN, 204, 213, 215, 221}, m = "invokeSuspend", n = {"currentUserEmail", "hasAcceptedContact", "currentUserEmail", "hasAcceptedContact", "canFetchLocation", "isPermissionGranted", "currentUserEmail", "hasAcceptedContact", "canFetchLocation", "isPermissionGranted", "currentUserEmail", "hasAcceptedContact", "currentLocation", "currentUserPhone", "canFetchLocation", "isPermissionGranted", "currentUserEmail", "hasAcceptedContact", "error", "canFetchLocation", "isPermissionGranted"}, nl = {192, BLE.Interfaces.BLEOperationCallback.EVENT_ID_VARIANT_ID, 212, 216, 222}, s = {"L$0", "L$1", "L$0", "L$1", "I$0", "Z$0", "L$0", "L$1", "I$0", "Z$0", "L$0", "L$1", "L$2", "L$3", "I$0", "Z$0", "L$0", "L$1", "L$2", "I$0", "Z$0"}, v = 2)
    static final class C04401 extends SuspendLambda implements Function2<FlowCollector<? super Unit>, Continuation<? super Unit>, Object> {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;

        C04401(Continuation<? super C04401> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SosManagerImpl.this.new C04401(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super Unit> flowCollector, Continuation<? super Unit> continuation) {
            return ((C04401) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:78:0x0190 A[Catch: all -> 0x0068, TRY_ENTER, TryCatch #5 {all -> 0x0068, blocks: (B:18:0x0061, B:72:0x017a, B:78:0x0190, B:80:0x0196, B:82:0x019c, B:84:0x01a4), top: B:126:0x0061 }] */
        /* JADX WARN: Code duplicated, block: B:86:0x01aa  */
        /* JADX WARN: Code duplicated, block: B:92:0x01ed  */
        /* JADX WARN: Code restructure failed: missing block: B:106:0x0243, code lost:
        
            if (kotlinx.coroutines.DelayKt.delay(50, r21) == r2) goto L113;
         */
        /* JADX WARN: Code restructure failed: missing block: B:112:0x026e, code lost:
        
            if (kotlinx.coroutines.DelayKt.delay(50, r21) == r2) goto L113;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            String email;
            Boolean boolBoxBoolean;
            boolean z;
            String str;
            boolean z2;
            Profile profile;
            boolean z3;
            int i;
            Boolean bool;
            LatLng latLng;
            boolean z4;
            int i2;
            String str2;
            Boolean bool2;
            Object currentLocation;
            Boolean bool3;
            GigyaManager.PiaggioGigyaAccount accountData;
            String number;
            Object objReportFall;
            Profile profile2;
            List<Phone> phones;
            Phone phone;
            SosEvent sosEvent;
            MutableStateFlow mutableStateFlow;
            Object value;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i3 = this.label;
            int i4 = 1;
            int i5 = 0;
            try {
                if (i3 == 0) {
                    ResultKt.throwOnFailure(obj);
                    GigyaManager.PiaggioGigyaAccount accountData2 = GigyaManager.INSTANCE.getAccountData();
                    email = (accountData2 == null || (profile = accountData2.getProfile()) == null) ? null : profile.getEmail();
                    List list = (List) SosManagerImpl.this._connectionsState.getValue();
                    if (list != null) {
                        List list2 = list;
                        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                            Iterator it2 = list2.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    z2 = false;
                                    break;
                                }
                                SosConnection sosConnection = (SosConnection) it2.next();
                                if (sosConnection.isContact(email) && sosConnection.isAccepted()) {
                                    z2 = true;
                                    break;
                                }
                            }
                        } else {
                            z2 = false;
                            break;
                        }
                        boolBoxBoolean = Boxing.boxBoolean(z2);
                    } else {
                        boolBoxBoolean = null;
                    }
                    Timber.INSTANCE.d("[SOS] Sending SOS event hasAcceptedContact " + boolBoxBoolean, new Object[0]);
                    if (boolBoxBoolean == null || Intrinsics.areEqual(boolBoxBoolean, Boxing.boxBoolean(false))) {
                        this.L$0 = SpillingKt.nullOutSpilledVariable(email);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(boolBoxBoolean);
                        this.label = 1;
                    } else {
                        boolean locationPermissionState = SosManagerImpl.this.locationHelper.getLocationPermissionState();
                        if (locationPermissionState) {
                            try {
                                this.L$0 = SpillingKt.nullOutSpilledVariable(email);
                                this.L$1 = SpillingKt.nullOutSpilledVariable(boolBoxBoolean);
                                this.I$0 = 1;
                                this.Z$0 = locationPermissionState;
                                this.label = 2;
                                if (SosManagerImpl.this.locationHelper.getLocationSettingsState(this) != coroutine_suspended) {
                                    z = locationPermissionState;
                                    i5 = i4;
                                    str = email;
                                }
                            } catch (Throwable th) {
                                th = th;
                                z = locationPermissionState;
                                Timber.INSTANCE.e(th);
                                Unit unit = Unit.INSTANCE;
                                str = email;
                                i5 = 0;
                            }
                        } else {
                            str = email;
                            z = locationPermissionState;
                        }
                    }
                    return coroutine_suspended;
                }
                if (i3 == 1) {
                    ResultKt.throwOnFailure(obj);
                    SosManagerImpl.this._sendingEventState.setValue(new SosSendingEventState.Error(new EmptyContactsException(TypedValues.CycleType.TYPE_CUSTOM_WAVE_SHAPE)));
                    return Unit.INSTANCE;
                }
                if (i3 != 2) {
                    if (i3 != 3) {
                        if (i3 != 4) {
                            if (i3 != 5) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            th = (Throwable) this.L$2;
                            ResultKt.throwOnFailure(obj);
                            SosManagerImpl.this._sendingEventState.setValue(new SosSendingEventState.Error(th));
                            return Unit.INSTANCE;
                        }
                        z3 = this.Z$0;
                        i = this.I$0;
                        bool = (Boolean) this.L$1;
                        str = (String) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            objReportFall = obj;
                            sosEvent = (SosEvent) objReportFall;
                            mutableStateFlow = SosManagerImpl.this._sendingEventState;
                            do {
                                value = mutableStateFlow.getValue();
                            } while (!mutableStateFlow.compareAndSet(value, new SosSendingEventState.Sent(sosEvent)));
                            SosManagerImpl.this.cacheSendingEventInternal(sosEvent);
                        } catch (Throwable th2) {
                            th = th2;
                            this.L$0 = SpillingKt.nullOutSpilledVariable(str);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(bool);
                            this.L$2 = th;
                            this.L$3 = null;
                            this.I$0 = i;
                            this.Z$0 = z3;
                            this.label = 5;
                        }
                        return Unit.INSTANCE;
                    }
                    z4 = this.Z$0;
                    i2 = this.I$0;
                    bool2 = (Boolean) this.L$1;
                    str2 = (String) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        currentLocation = obj;
                        latLng = (LatLng) currentLocation;
                        try {
                            accountData = GigyaManager.INSTANCE.getAccountData();
                            if (accountData != null || (profile2 = accountData.getProfile()) == null || (phones = profile2.getPhones()) == null || (phone = (Phone) CollectionsKt.firstOrNull((List) phones)) == null || (number = phone.getNumber()) == null) {
                                number = "";
                            }
                            String str3 = number;
                            SosRepository sosRepository = SosManagerImpl.this.sosRepository;
                            String str4 = SosManagerImpl.this.brand;
                            double d = latLng.latitude;
                            bool3 = bool2;
                            try {
                                this.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                                this.L$1 = SpillingKt.nullOutSpilledVariable(bool3);
                                this.L$2 = SpillingKt.nullOutSpilledVariable(latLng);
                                this.L$3 = SpillingKt.nullOutSpilledVariable(str3);
                                this.I$0 = i2;
                                this.Z$0 = z4;
                                this.label = 4;
                                objReportFall = sosRepository.reportFall(str4, d, latLng.longitude, str3, this);
                                if (objReportFall != coroutine_suspended) {
                                    z3 = z4;
                                    i = i2;
                                    str = str2;
                                    bool = bool3;
                                    sosEvent = (SosEvent) objReportFall;
                                    mutableStateFlow = SosManagerImpl.this._sendingEventState;
                                    do {
                                        value = mutableStateFlow.getValue();
                                    } while (!mutableStateFlow.compareAndSet(value, new SosSendingEventState.Sent(sosEvent)));
                                    SosManagerImpl.this.cacheSendingEventInternal(sosEvent);
                                    return Unit.INSTANCE;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                z3 = z4;
                                i = i2;
                                str = str2;
                                bool = bool3;
                                this.L$0 = SpillingKt.nullOutSpilledVariable(str);
                                this.L$1 = SpillingKt.nullOutSpilledVariable(bool);
                                this.L$2 = th;
                                this.L$3 = null;
                                this.I$0 = i;
                                this.Z$0 = z3;
                                this.label = 5;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            bool3 = bool2;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        z3 = z4;
                        i = i2;
                        bool = bool2;
                        str = str2;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(str);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(bool);
                        this.L$2 = th;
                        this.L$3 = null;
                        this.I$0 = i;
                        this.Z$0 = z3;
                        this.label = 5;
                    }
                    return coroutine_suspended;
                }
                z = this.Z$0;
                i4 = this.I$0;
                boolBoxBoolean = (Boolean) this.L$1;
                email = (String) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    i5 = i4;
                    str = email;
                } catch (Throwable th6) {
                    th = th6;
                    Timber.INSTANCE.e(th);
                    Unit unit2 = Unit.INSTANCE;
                    str = email;
                    i5 = 0;
                }
                if (i5 != 0) {
                    this.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(boolBoxBoolean);
                    this.I$0 = i5;
                    this.Z$0 = z;
                    this.label = 3;
                    currentLocation = SosManagerImpl.this.locationHelper.getCurrentLocation(this);
                    if (currentLocation != coroutine_suspended) {
                        z4 = z;
                        i2 = i5;
                        str2 = str;
                        bool2 = boolBoxBoolean;
                        latLng = (LatLng) currentLocation;
                        accountData = GigyaManager.INSTANCE.getAccountData();
                        if (accountData != null) {
                            number = "";
                        } else {
                            number = "";
                        }
                        String str5 = number;
                        SosRepository sosRepository2 = SosManagerImpl.this.sosRepository;
                        String str6 = SosManagerImpl.this.brand;
                        double d2 = latLng.latitude;
                        bool3 = bool2;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(bool3);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(latLng);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(str5);
                        this.I$0 = i2;
                        this.Z$0 = z4;
                        this.label = 4;
                        objReportFall = sosRepository2.reportFall(str6, d2, latLng.longitude, str5, this);
                        if (objReportFall != coroutine_suspended) {
                            z3 = z4;
                            i = i2;
                            str = str2;
                            bool = bool3;
                            sosEvent = (SosEvent) objReportFall;
                            mutableStateFlow = SosManagerImpl.this._sendingEventState;
                            do {
                                value = mutableStateFlow.getValue();
                            } while (!mutableStateFlow.compareAndSet(value, new SosSendingEventState.Sent(sosEvent)));
                            SosManagerImpl.this.cacheSendingEventInternal(sosEvent);
                            return Unit.INSTANCE;
                        }
                    }
                } else {
                    latLng = new LatLng(0.0d, 0.0d);
                    z4 = z;
                    i2 = i5;
                    str2 = str;
                    bool2 = boolBoxBoolean;
                    accountData = GigyaManager.INSTANCE.getAccountData();
                    if (accountData != null) {
                        number = "";
                    } else {
                        number = "";
                    }
                    String str7 = number;
                    SosRepository sosRepository3 = SosManagerImpl.this.sosRepository;
                    String str8 = SosManagerImpl.this.brand;
                    double d3 = latLng.latitude;
                    bool3 = bool2;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(bool3);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(latLng);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(str7);
                    this.I$0 = i2;
                    this.Z$0 = z4;
                    this.label = 4;
                    objReportFall = sosRepository3.reportFall(str8, d3, latLng.longitude, str7, this);
                    if (objReportFall != coroutine_suspended) {
                        z3 = z4;
                        i = i2;
                        str = str2;
                        bool = bool3;
                        sosEvent = (SosEvent) objReportFall;
                        mutableStateFlow = SosManagerImpl.this._sendingEventState;
                        do {
                            value = mutableStateFlow.getValue();
                        } while (!mutableStateFlow.compareAndSet(value, new SosSendingEventState.Sent(sosEvent)));
                        SosManagerImpl.this.cacheSendingEventInternal(sosEvent);
                        return Unit.INSTANCE;
                    }
                }
            } catch (Throwable th7) {
                th = th7;
                z3 = z;
                i = i5;
                bool = boolBoxBoolean;
                this.L$0 = SpillingKt.nullOutSpilledVariable(str);
                this.L$1 = SpillingKt.nullOutSpilledVariable(bool);
                this.L$2 = th;
                this.L$3 = null;
                this.I$0 = i;
                this.Z$0 = z3;
                this.label = 5;
            }
            return coroutine_suspended;
        }
    }

    @Override // com.piaggio.bike.data.sos.SosManager
    public Flow<Unit> sendSosEvent() {
        return FlowKt.flow(new C04401(null));
    }

    @Override // com.piaggio.bike.data.sos.SosManager
    public void onUpdateSosEvent(SosEvent sosEvent) {
        Intrinsics.checkNotNullParameter(sosEvent, "sosEvent");
        MutableStateFlow<SosSendingEventState> mutableStateFlow = this._sendingEventState;
        while (!mutableStateFlow.compareAndSet(mutableStateFlow.getValue(), new SosSendingEventState.Sent(sosEvent))) {
        }
    }

    @Override // com.piaggio.bike.data.sos.SosManager
    public void cancelSendingEvent() {
        Job job = this.timerSendingEventJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.timerSendingEventJob = null;
        this._sendingEventState.setValue(SosSendingEventState.Cancelled.INSTANCE);
    }

    @Override // com.piaggio.bike.data.sos.SosManager
    public Flow<Unit> markSosSafe(final String eventId) {
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        final Flow<Boolean> flowMarkSafe = this.sosRepository.markSafe(this.brand, eventId);
        return new Flow<Unit>() { // from class: com.piaggio.bike.data.sos.SosManagerImpl$markSosSafe$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Unit> flowCollector, Continuation continuation) {
                Object objCollect = flowMarkSafe.collect(new AnonymousClass2(flowCollector, this, eventId), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.data.sos.SosManagerImpl$markSosSafe$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ String $eventId$inlined;
                final /* synthetic */ FlowCollector $this_unsafeFlow;
                final /* synthetic */ SosManagerImpl this$0;

                /* JADX INFO: renamed from: com.piaggio.bike.data.sos.SosManagerImpl$markSosSafe$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.data.sos.SosManagerImpl$markSosSafe$$inlined$map$1$2", f = "SosManager.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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

                public AnonymousClass2(FlowCollector flowCollector, SosManagerImpl sosManagerImpl, String str) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = sosManagerImpl;
                    this.$eventId$inlined = str;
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
                        ((Boolean) obj).booleanValue();
                        this.this$0.removeSendingEventInternal(this.$eventId$inlined);
                        Unit unit = Unit.INSTANCE;
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(unit, anonymousClass1) == coroutine_suspended) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void cacheSendingEventInternal(SosEvent sosEvent) {
        ArrayMap<String, SosEvent> arrayMap = new ArrayMap<>(this._pendingSendingEventState.getValue());
        arrayMap.put(sosEvent.getId(), sosEvent);
        this._pendingSendingEventState.setValue(arrayMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void removeSendingEventInternal(String eventId) {
        if (this._pendingSendingEventState.getValue().containsKey(eventId)) {
            ArrayMap<String, SosEvent> arrayMap = new ArrayMap<>(this._pendingSendingEventState.getValue());
            arrayMap.remove(eventId);
            this._pendingSendingEventState.setValue(arrayMap);
        }
    }

    @Override // com.piaggio.bike.data.sos.SosManager
    public Flow<List<SosConnection>> getConnectionObserver() {
        return this._connectionsState;
    }

    @Override // com.piaggio.bike.data.sos.SosManager
    public Flow<List<SosConnection>> getRequestObserver() {
        return this._requestsState;
    }

    @Override // com.piaggio.bike.data.sos.SosManager
    public Flow<SosEvent> getSosReceivingEventObserver(final String eventId) {
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        final MutableStateFlow<ArrayMap<String, SosEvent>> mutableStateFlow = this._receivingEventState;
        return new Flow<SosEvent>() { // from class: com.piaggio.bike.data.sos.SosManagerImpl$getSosReceivingEventObserver$$inlined$mapNotNull$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super SosEvent> flowCollector, Continuation continuation) {
                Object objCollect = mutableStateFlow.collect(new AnonymousClass2(flowCollector, eventId), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.data.sos.SosManagerImpl$getSosReceivingEventObserver$$inlined$mapNotNull$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ String $eventId$inlined;
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.data.sos.SosManagerImpl$getSosReceivingEventObserver$$inlined$mapNotNull$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.data.sos.SosManagerImpl$getSosReceivingEventObserver$$inlined$mapNotNull$1$2", f = "SosManager.kt", i = {0, 0, 0, 0, 0, 0}, l = {52}, m = "emit", n = {"value", "$completion", "value", "$this$mapNotNull_u24lambda_u246", "transformed", "$i$a$-unsafeTransform-FlowKt__TransformKt$mapNotNull$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0"}, v = 2)
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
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

                public AnonymousClass2(FlowCollector flowCollector, String str) {
                    this.$this_unsafeFlow = flowCollector;
                    this.$eventId$inlined = str;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                /* JADX WARN: Multi-variable type inference failed */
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
                        Object obj3 = ((ArrayMap) obj).get(this.$eventId$inlined);
                        if (obj3 != null) {
                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                            anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(obj3);
                            anonymousClass1.I$0 = 0;
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(obj3, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        int i2 = anonymousClass1.I$0;
                        Object obj4 = anonymousClass1.L$4;
                        Object obj5 = anonymousClass1.L$2;
                        Object obj6 = anonymousClass1.L$0;
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }
        };
    }

    @Override // com.piaggio.bike.data.sos.SosManager
    public Flow<List<SosEvent>> getSosReceivingEventObserver() {
        final MutableStateFlow<ArrayMap<String, SosEvent>> mutableStateFlow = this._receivingEventState;
        return (Flow) new Flow<List<? extends SosEvent>>() { // from class: com.piaggio.bike.data.sos.SosManagerImpl$getSosReceivingEventObserver$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super List<? extends SosEvent>> flowCollector, Continuation continuation) {
                Object objCollect = mutableStateFlow.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.data.sos.SosManagerImpl$getSosReceivingEventObserver$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.data.sos.SosManagerImpl$getSosReceivingEventObserver$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.data.sos.SosManagerImpl$getSosReceivingEventObserver$$inlined$map$1$2", f = "SosManager.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        List list = CollectionsKt.toList(((ArrayMap) obj).values());
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(list, anonymousClass1) == coroutine_suspended) {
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

    @Override // com.piaggio.bike.data.sos.SosManager
    public Flow<SosSendingEventState> getSosSendingEventObserver() {
        return this._sendingEventState;
    }

    @Override // com.piaggio.bike.data.sos.SosManager
    public Flow<List<SosEvent>> getSosPendingSendingEventObserver() {
        final MutableStateFlow<ArrayMap<String, SosEvent>> mutableStateFlow = this._pendingSendingEventState;
        return (Flow) new Flow<List<? extends SosEvent>>() { // from class: com.piaggio.bike.data.sos.SosManagerImpl$getSosPendingSendingEventObserver$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super List<? extends SosEvent>> flowCollector, Continuation continuation) {
                Object objCollect = mutableStateFlow.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.data.sos.SosManagerImpl$getSosPendingSendingEventObserver$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.data.sos.SosManagerImpl$getSosPendingSendingEventObserver$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.data.sos.SosManagerImpl$getSosPendingSendingEventObserver$$inlined$map$1$2", f = "SosManager.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        List list = CollectionsKt.toList(((ArrayMap) obj).values());
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(list, anonymousClass1) == coroutine_suspended) {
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

    @Override // com.piaggio.bike.data.sos.SosManager
    public void clearSosEventSession() {
        this._sendingEventState.setValue(SosSendingEventState.Idle.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Pair<List<SosConnection>, List<SosConnection>> classifyConnection(List<SosConnection> connections) {
        Profile profile;
        GigyaManager.PiaggioGigyaAccount accountData = GigyaManager.INSTANCE.getAccountData();
        String email = (accountData == null || (profile = accountData.getProfile()) == null) ? null : profile.getEmail();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : connections) {
            if (((SosConnection) obj).isContact(email)) {
                arrayList.add(obj);
            } else {
                arrayList2.add(obj);
            }
        }
        Pair pair = new Pair(arrayList, arrayList2);
        return new Pair<>((List) pair.component1(), (List) pair.component2());
    }

    private final void cacheEventInternal(SosEvent sosEvent) {
        ArrayMap<String, SosEvent> arrayMap = new ArrayMap<>(this._receivingEventState.getValue());
        arrayMap.put(sosEvent.getId(), sosEvent);
        this._receivingEventState.setValue(arrayMap);
    }

    @Override // com.piaggio.bike.data.sos.SosManager
    public void createSosUserProfile(final String email, final String fullName, final String playerId, final String preferredLanguage) {
        final Flow<SosUserProfile> sosUserProfile = this.sosRepository.getSosUserProfile(this.brand);
        FlowKt.launchIn(FlowKt.m2928catch(new Flow<Job>() { // from class: com.piaggio.bike.data.sos.SosManagerImpl$createSosUserProfile$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Job> flowCollector, Continuation continuation) {
                Object objCollect = sosUserProfile.collect(new AnonymousClass2(flowCollector, email, fullName, playerId, preferredLanguage, this), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.data.sos.SosManagerImpl$createSosUserProfile$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ String $email$inlined;
                final /* synthetic */ String $fullName$inlined;
                final /* synthetic */ String $playerId$inlined;
                final /* synthetic */ String $preferredLanguage$inlined;
                final /* synthetic */ FlowCollector $this_unsafeFlow;
                final /* synthetic */ SosManagerImpl this$0;

                /* JADX INFO: renamed from: com.piaggio.bike.data.sos.SosManagerImpl$createSosUserProfile$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.data.sos.SosManagerImpl$createSosUserProfile$$inlined$map$1$2", f = "SosManager.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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

                public AnonymousClass2(FlowCollector flowCollector, String str, String str2, String str3, String str4, SosManagerImpl sosManagerImpl) {
                    this.$this_unsafeFlow = flowCollector;
                    this.$email$inlined = str;
                    this.$fullName$inlined = str2;
                    this.$playerId$inlined = str3;
                    this.$preferredLanguage$inlined = str4;
                    this.this$0 = sosManagerImpl;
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
                        Timber.INSTANCE.d("updateSosUserProfile with param: " + this.$email$inlined + " - " + this.$fullName$inlined + " - " + this.$playerId$inlined + " - " + this.$preferredLanguage$inlined, new Object[0]);
                        Job jobLaunchIn = FlowKt.launchIn(FlowKt.m2928catch(this.this$0.sosRepository.updateSosUserProfile(this.this$0.brand, this.$email$inlined, this.$fullName$inlined, this.$playerId$inlined, this.$preferredLanguage$inlined), new SosManagerImpl$createSosUserProfile$1$1(null)), this.this$0.scope);
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(jobLaunchIn, anonymousClass1) == coroutine_suspended) {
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
        }, new C04372(email, fullName, playerId, preferredLanguage, this, null)), this.scope);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.sos.SosManagerImpl$createSosUserProfile$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SosManager.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lkotlinx/coroutines/Job;", "it", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.sos.SosManagerImpl$createSosUserProfile$2", f = "SosManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C04372 extends SuspendLambda implements Function3<FlowCollector<? super Job>, Throwable, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $email;
        final /* synthetic */ String $fullName;
        final /* synthetic */ String $playerId;
        final /* synthetic */ String $preferredLanguage;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ SosManagerImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04372(String str, String str2, String str3, String str4, SosManagerImpl sosManagerImpl, Continuation<? super C04372> continuation) {
            super(3, continuation);
            this.$email = str;
            this.$fullName = str2;
            this.$playerId = str3;
            this.$preferredLanguage = str4;
            this.this$0 = sosManagerImpl;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector<? super Job> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            C04372 c04372 = new C04372(this.$email, this.$fullName, this.$playerId, this.$preferredLanguage, this.this$0, continuation);
            c04372.L$0 = th;
            return c04372.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            Throwable th = (Throwable) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            HttpException httpException = th instanceof HttpException ? (HttpException) th : null;
            if (httpException != null && httpException.code() == 404) {
                Timber.INSTANCE.d("createSosUserProfile with param: " + this.$email + " - " + this.$fullName + " - " + this.$playerId + " - " + this.$preferredLanguage, new Object[0]);
                String str2 = this.$email;
                if (str2 != null && str2.length() != 0 && (str = this.$fullName) != null && str.length() != 0) {
                    FlowKt.launchIn(FlowKt.m2928catch(this.this$0.sosRepository.createSosUserProfile(this.this$0.brand, this.$email, this.$fullName, this.$playerId, this.$preferredLanguage), new AnonymousClass1(null)), this.this$0.scope);
                } else {
                    return Unit.INSTANCE;
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.piaggio.bike.data.sos.SosManagerImpl$createSosUserProfile$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: SosManager.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/piaggio/bike/ui/sos/model/SosUserProfile;", "throwable", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.piaggio.bike.data.sos.SosManagerImpl$createSosUserProfile$2$1", f = "SosManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        static final class AnonymousClass1 extends SuspendLambda implements Function3<FlowCollector<? super SosUserProfile>, Throwable, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;

            AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(FlowCollector<? super SosUserProfile> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
                anonymousClass1.L$0 = th;
                return anonymousClass1.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Throwable th = (Throwable) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Timber.INSTANCE.e(th);
                return Unit.INSTANCE;
            }
        }
    }

    @Override // com.piaggio.bike.data.sos.SosManager
    public void logout(String playerId) {
        FlowKt.launchIn(FlowKt.m2928catch(this.sosRepository.logoutSosUserProfile(this.brand, playerId), new C04391(null)), this.scope);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.sos.SosManagerImpl$logout$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SosManager.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/piaggio/bike/ui/sos/model/SosUserProfile;", "throwable", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.sos.SosManagerImpl$logout$1", f = "SosManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C04391 extends SuspendLambda implements Function3<FlowCollector<? super SosUserProfile>, Throwable, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        C04391(Continuation<? super C04391> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector<? super SosUserProfile> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            C04391 c04391 = new C04391(continuation);
            c04391.L$0 = th;
            return c04391.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Throwable th = (Throwable) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Timber.INSTANCE.e(th);
            return Unit.INSTANCE;
        }
    }
}
