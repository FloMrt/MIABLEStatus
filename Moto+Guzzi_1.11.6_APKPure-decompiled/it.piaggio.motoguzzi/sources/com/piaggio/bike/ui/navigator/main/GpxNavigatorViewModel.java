package com.piaggio.bike.ui.navigator.main;

import android.net.Uri;
import androidx.lifecycle.ViewModelKt;
import com.facebook.internal.FacebookRequestErrorClassification;
import com.facebook.share.internal.ShareInternalUtility;
import com.here.sdk.core.Location;
import com.piaggio.bike.base.BaseViewModel;
import com.piaggio.bike.data.gpx.RouteManager;
import com.piaggio.bike.data.gpx.exception.NoOngoingRouteException;
import com.piaggio.bike.data.gpx.model.GpxParseResult;
import com.piaggio.bike.data.gpx.model.Route;
import com.piaggio.bike.database.entities.ParcelablePoints;
import com.piaggio.bike.ui.navigator.OpenMode;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import io.ticofab.androidgpxparser.parser.domain.WayPoint;
import it.dtales.aprilia.navigator.navigation.TurnByTurnManager;
import it.dtales.aprilia.navigator.places.model.SearchResult;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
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
import org.joda.time.DateTimeConstants;
import timber.log.Timber;

/* JADX INFO: compiled from: GpxNavigatorViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0003+,-B\u001b\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00192\u0006\u0010\u001a\u001a\u00020\u001eH\u0002J\u0018\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u00192\u0006\u0010\u001a\u001a\u00020 H\u0002J\u0016\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u00192\u0006\u0010\u001a\u001a\u00020#H\u0002J\u0016\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u00192\u0006\u0010\u001a\u001a\u00020&H\u0002J\u0016\u0010'\u001a\b\u0012\u0004\u0012\u00020%0\u00192\u0006\u0010\u001a\u001a\u00020(H\u0002J\u0016\u0010)\u001a\b\u0012\u0004\u0012\u00020\"0\u00192\u0006\u0010\u001a\u001a\u00020*H\u0002J\u000e\u0010\u001a\u001a\u00020\"2\u0006\u0010\u001a\u001a\u00020\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/piaggio/bike/ui/navigator/main/GpxNavigatorViewModel;", "Lcom/piaggio/bike/base/BaseViewModel;", "routeManager", "Lcom/piaggio/bike/data/gpx/RouteManager;", "ioDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "<init>", "(Lcom/piaggio/bike/data/gpx/RouteManager;Lkotlinx/coroutines/CoroutineDispatcher;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/piaggio/bike/ui/navigator/main/GpxNavigatorViewModel$UiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "_uiDestination", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/piaggio/bike/ui/navigator/main/GpxNavigatorViewModel$UiDestination;", "uiDestination", "Lkotlinx/coroutines/flow/SharedFlow;", "getUiDestination", "()Lkotlinx/coroutines/flow/SharedFlow;", "_action", "Lcom/piaggio/bike/ui/navigator/main/GpxNavigatorViewModel$UiAction;", "handleOnArgumentReceivedAction", "Lkotlinx/coroutines/flow/Flow;", "action", "Lcom/piaggio/bike/ui/navigator/main/GpxNavigatorViewModel$UiAction$OnArgumentReceived;", "handleOnRouteStartedAction", "Lcom/piaggio/bike/data/gpx/model/Route;", "Lcom/piaggio/bike/ui/navigator/main/GpxNavigatorViewModel$UiAction$OnRouteStarted;", "handleOnRoutePausedAction", "Lcom/piaggio/bike/ui/navigator/main/GpxNavigatorViewModel$UiAction$OnRoutePaused;", "handleOnRouteStoppedAction", "", "Lcom/piaggio/bike/ui/navigator/main/GpxNavigatorViewModel$UiAction$OnRouteStopped;", "handleResumeLastTripAction", "Lcom/piaggio/bike/ui/navigator/main/GpxNavigatorViewModel$UiDestination$NavigatorActivity;", "Lcom/piaggio/bike/ui/navigator/main/GpxNavigatorViewModel$UiAction$ResumeLastTrip;", "handleResumeLastTripFromDashboardAction", "Lcom/piaggio/bike/ui/navigator/main/GpxNavigatorViewModel$UiAction$ResumeLastTripFromDashboard;", "handleOnBackPressedAction", "Lcom/piaggio/bike/ui/navigator/main/GpxNavigatorViewModel$UiAction$OnBackPressed;", "UiState", "UiAction", "UiDestination", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GpxNavigatorViewModel extends BaseViewModel {
    private final MutableSharedFlow<UiAction> _action;
    private final MutableSharedFlow<UiDestination> _uiDestination;
    private final MutableStateFlow<UiState> _uiState;
    private final CoroutineDispatcher ioDispatcher;
    private final RouteManager routeManager;
    private final SharedFlow<UiDestination> uiDestination;
    private final StateFlow<UiState> uiState;

    @Inject
    public GpxNavigatorViewModel(RouteManager routeManager, CoroutineDispatcher ioDispatcher) {
        Intrinsics.checkNotNullParameter(routeManager, "routeManager");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        this.routeManager = routeManager;
        this.ioDispatcher = ioDispatcher;
        MutableStateFlow<UiState> MutableStateFlow = StateFlowKt.MutableStateFlow(new UiState(null, null, null, null, false, 31, null));
        this._uiState = MutableStateFlow;
        this.uiState = FlowKt.asStateFlow(MutableStateFlow);
        MutableSharedFlow<UiDestination> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this._uiDestination = mutableSharedFlowMutableSharedFlow$default;
        this.uiDestination = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default);
        MutableSharedFlow<UiAction> mutableSharedFlowMutableSharedFlow$default2 = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this._action = mutableSharedFlowMutableSharedFlow$default2;
        final MutableSharedFlow<UiAction> mutableSharedFlow = mutableSharedFlowMutableSharedFlow$default2;
        GpxNavigatorViewModel gpxNavigatorViewModel = this;
        FlowKt.launchIn(FlowKt.onEach(FlowKt.transformLatest(new Flow<Object>() { // from class: com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$special$$inlined$filterIsInstance$1

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$special$$inlined$filterIsInstance$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$special$$inlined$filterIsInstance$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$special$$inlined$filterIsInstance$1$2", f = "GpxNavigatorViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof GpxNavigatorViewModel.UiAction.OnArgumentReceived) {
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
                Object objCollect = mutableSharedFlow.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, new GpxNavigatorViewModel$special$$inlined$flatMapLatest$1(null, this)), new AnonymousClass2(null)), ViewModelKt.getViewModelScope(gpxNavigatorViewModel));
        final MutableSharedFlow<UiAction> mutableSharedFlow2 = mutableSharedFlowMutableSharedFlow$default2;
        FlowKt.launchIn(FlowKt.onEach(FlowKt.transformLatest(new Flow<Object>() { // from class: com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$special$$inlined$filterIsInstance$2

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$special$$inlined$filterIsInstance$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$special$$inlined$filterIsInstance$2$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$special$$inlined$filterIsInstance$2$2", f = "GpxNavigatorViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof GpxNavigatorViewModel.UiAction.OnRouteStarted) {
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
                Object objCollect = mutableSharedFlow2.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, new GpxNavigatorViewModel$special$$inlined$flatMapLatest$2(null, this)), new AnonymousClass4(null)), ViewModelKt.getViewModelScope(gpxNavigatorViewModel));
        final MutableSharedFlow<UiAction> mutableSharedFlow3 = mutableSharedFlowMutableSharedFlow$default2;
        FlowKt.launchIn(FlowKt.onEach(FlowKt.transformLatest(new Flow<Object>() { // from class: com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$special$$inlined$filterIsInstance$3

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$special$$inlined$filterIsInstance$3$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$special$$inlined$filterIsInstance$3$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$special$$inlined$filterIsInstance$3$2", f = "GpxNavigatorViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof GpxNavigatorViewModel.UiAction.OnRoutePaused) {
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
                Object objCollect = mutableSharedFlow3.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, new GpxNavigatorViewModel$special$$inlined$flatMapLatest$3(null, this)), new AnonymousClass6(null)), ViewModelKt.getViewModelScope(gpxNavigatorViewModel));
        final MutableSharedFlow<UiAction> mutableSharedFlow4 = mutableSharedFlowMutableSharedFlow$default2;
        FlowKt.launchIn(FlowKt.onEach(FlowKt.transformLatest(new Flow<Object>() { // from class: com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$special$$inlined$filterIsInstance$4

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$special$$inlined$filterIsInstance$4$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$special$$inlined$filterIsInstance$4$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$special$$inlined$filterIsInstance$4$2", f = "GpxNavigatorViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof GpxNavigatorViewModel.UiAction.OnRouteStopped) {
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
                Object objCollect = mutableSharedFlow4.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, new GpxNavigatorViewModel$special$$inlined$flatMapLatest$4(null, this)), new AnonymousClass8(null)), ViewModelKt.getViewModelScope(gpxNavigatorViewModel));
        final MutableSharedFlow<UiAction> mutableSharedFlow5 = mutableSharedFlowMutableSharedFlow$default2;
        FlowKt.launchIn(FlowKt.onEach(FlowKt.transformLatest(new Flow<Object>() { // from class: com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$special$$inlined$filterIsInstance$5

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$special$$inlined$filterIsInstance$5$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$special$$inlined$filterIsInstance$5$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$special$$inlined$filterIsInstance$5$2", f = "GpxNavigatorViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof GpxNavigatorViewModel.UiAction.ResumeLastTrip) {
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
                Object objCollect = mutableSharedFlow5.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, new GpxNavigatorViewModel$special$$inlined$flatMapLatest$5(null, this)), new AnonymousClass10(mutableSharedFlowMutableSharedFlow$default)), ViewModelKt.getViewModelScope(gpxNavigatorViewModel));
        final MutableSharedFlow<UiAction> mutableSharedFlow6 = mutableSharedFlowMutableSharedFlow$default2;
        FlowKt.launchIn(FlowKt.onEach(FlowKt.transformLatest(new Flow<Object>() { // from class: com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$special$$inlined$filterIsInstance$6

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$special$$inlined$filterIsInstance$6$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$special$$inlined$filterIsInstance$6$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$special$$inlined$filterIsInstance$6$2", f = "GpxNavigatorViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof GpxNavigatorViewModel.UiAction.ResumeLastTripFromDashboard) {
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
                Object objCollect = mutableSharedFlow6.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, new GpxNavigatorViewModel$special$$inlined$flatMapLatest$6(null, this)), new AnonymousClass12(mutableSharedFlowMutableSharedFlow$default)), ViewModelKt.getViewModelScope(gpxNavigatorViewModel));
        final MutableSharedFlow<UiAction> mutableSharedFlow7 = mutableSharedFlowMutableSharedFlow$default2;
        FlowKt.launchIn(FlowKt.onEach(FlowKt.transformLatest(new Flow<Object>() { // from class: com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$special$$inlined$filterIsInstance$7
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Object> flowCollector, Continuation continuation) {
                Object objCollect = mutableSharedFlow7.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$special$$inlined$filterIsInstance$7$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$special$$inlined$filterIsInstance$7$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$special$$inlined$filterIsInstance$7$2", f = "GpxNavigatorViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof GpxNavigatorViewModel.UiAction.OnBackPressed) {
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
        }, new GpxNavigatorViewModel$special$$inlined$flatMapLatest$7(null, this)), new AnonymousClass14(null)), ViewModelKt.getViewModelScope(gpxNavigatorViewModel));
    }

    public final StateFlow<UiState> getUiState() {
        return this.uiState;
    }

    public final SharedFlow<UiDestination> getUiDestination() {
        return this.uiDestination;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$2, reason: invalid class name */
    /* JADX INFO: compiled from: GpxNavigatorViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/piaggio/bike/ui/navigator/main/GpxNavigatorViewModel$UiState;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$2", f = "GpxNavigatorViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<UiState, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = GpxNavigatorViewModel.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(UiState uiState, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(uiState, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            UiState uiState = (UiState) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                GpxNavigatorViewModel.this._uiState.setValue(uiState);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$4, reason: invalid class name */
    /* JADX INFO: compiled from: GpxNavigatorViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "updatedRoute", "Lcom/piaggio/bike/data/gpx/model/Route;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$4", f = "GpxNavigatorViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass4 extends SuspendLambda implements Function2<Route, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass4 anonymousClass4 = GpxNavigatorViewModel.this.new AnonymousClass4(continuation);
            anonymousClass4.L$0 = obj;
            return anonymousClass4;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Route route, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(route, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            Route route = (Route) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                MutableStateFlow mutableStateFlow = GpxNavigatorViewModel.this._uiState;
                do {
                    value = mutableStateFlow.getValue();
                } while (!mutableStateFlow.compareAndSet(value, UiState.copy$default((UiState) value, route, null, null, TurnByTurnManager.NavigationState.RUNNING, false, 22, null)));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$6, reason: invalid class name */
    /* JADX INFO: compiled from: GpxNavigatorViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "updatedRoute", "Lcom/piaggio/bike/data/gpx/model/Route;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$6", f = "GpxNavigatorViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass6 extends SuspendLambda implements Function2<Route, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass6(Continuation<? super AnonymousClass6> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass6 anonymousClass6 = GpxNavigatorViewModel.this.new AnonymousClass6(continuation);
            anonymousClass6.L$0 = obj;
            return anonymousClass6;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Route route, Continuation<? super Unit> continuation) {
            return ((AnonymousClass6) create(route, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            Route route = (Route) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                MutableStateFlow mutableStateFlow = GpxNavigatorViewModel.this._uiState;
                do {
                    value = mutableStateFlow.getValue();
                } while (!mutableStateFlow.compareAndSet(value, UiState.copy$default((UiState) value, route, null, null, TurnByTurnManager.NavigationState.PAUSED, false, 22, null)));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$8, reason: invalid class name */
    /* JADX INFO: compiled from: GpxNavigatorViewModel.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "it"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$8", f = "GpxNavigatorViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass8 extends SuspendLambda implements Function2<Unit, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass8(Continuation<? super AnonymousClass8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GpxNavigatorViewModel.this.new AnonymousClass8(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Unit unit, Continuation<? super Unit> continuation) {
            return ((AnonymousClass8) create(unit, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                GpxNavigatorViewModel.this._uiState.setValue(new UiState(null, null, null, null, false, 31, null));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$10, reason: invalid class name */
    /* JADX INFO: compiled from: GpxNavigatorViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass10 extends FunctionReferenceImpl implements Function2<UiDestination, Continuation<? super Unit>, Object>, SuspendFunction {
        AnonymousClass10(Object obj) {
            super(2, obj, MutableSharedFlow.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(UiDestination uiDestination, Continuation<? super Unit> continuation) {
            return ((MutableSharedFlow) this.receiver).emit(uiDestination, continuation);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$12, reason: invalid class name */
    /* JADX INFO: compiled from: GpxNavigatorViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass12 extends FunctionReferenceImpl implements Function2<UiDestination, Continuation<? super Unit>, Object>, SuspendFunction {
        AnonymousClass12(Object obj) {
            super(2, obj, MutableSharedFlow.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(UiDestination uiDestination, Continuation<? super Unit> continuation) {
            return ((MutableSharedFlow) this.receiver).emit(uiDestination, continuation);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$14, reason: invalid class name */
    /* JADX INFO: compiled from: GpxNavigatorViewModel.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "it"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$14", f = "GpxNavigatorViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass14 extends SuspendLambda implements Function2<Unit, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass14(Continuation<? super AnonymousClass14> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GpxNavigatorViewModel.this.new AnonymousClass14(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Unit unit, Continuation<? super Unit> continuation) {
            return ((AnonymousClass14) create(unit, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                GpxNavigatorViewModel.this._uiState.setValue(new UiState(null, null, null, null, false, 31, null));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Flow<UiState> handleOnArgumentReceivedAction(final UiAction.OnArgumentReceived action) {
        final Flow flowFlowOf = FlowKt.flowOf(action.getOpenMode());
        return BaseViewModel.transformLoading$default(this, FlowKt.flowOn(new Flow<UiState>() { // from class: com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$handleOnArgumentReceivedAction$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super GpxNavigatorViewModel.UiState> flowCollector, Continuation continuation) {
                Object objCollect = flowFlowOf.collect(new AnonymousClass2(flowCollector, this, action), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$handleOnArgumentReceivedAction$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ GpxNavigatorViewModel.UiAction.OnArgumentReceived $action$inlined;
                final /* synthetic */ FlowCollector $this_unsafeFlow;
                final /* synthetic */ GpxNavigatorViewModel this$0;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$handleOnArgumentReceivedAction$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$handleOnArgumentReceivedAction$$inlined$map$1$2", f = "GpxNavigatorViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2}, l = {52, 54, 50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$completion", "routeId", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1", "$i$a$-map-GpxNavigatorViewModel$handleOnArgumentReceivedAction$2", "value", "$completion", "value", "$this$map_u24lambda_u245", "$completion", "routeId", "route", ShareInternalUtility.STAGING_PARAM, "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1", "$i$a$-map-GpxNavigatorViewModel$handleOnArgumentReceivedAction$2", "value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {53, ParserConstants.IDENTIFIER, 49}, s = {"L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "L$7", "L$8", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    int I$1;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
                    Object L$5;
                    Object L$6;
                    Object L$7;
                    Object L$8;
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

                public AnonymousClass2(FlowCollector flowCollector, GpxNavigatorViewModel gpxNavigatorViewModel, GpxNavigatorViewModel.UiAction.OnArgumentReceived onArgumentReceived) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = gpxNavigatorViewModel;
                    this.$action$inlined = onArgumentReceived;
                }

                /* JADX WARN: Code duplicated, block: B:30:0x0187 A[LOOP:0: B:28:0x0181->B:30:0x0187, LOOP_END] */
                /* JADX WARN: Code duplicated, block: B:7:0x0018  */
                /* JADX WARN: Code restructure failed: missing block: B:32:0x020e, code lost:
                
                    if (r11.emit(r5, r2) == r3) goto L33;
                 */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    int i;
                    Object obj2;
                    Object obj3;
                    FlowCollector flowCollector;
                    AnonymousClass1 anonymousClass2;
                    Continuation continuation2;
                    String str;
                    int i2;
                    FlowCollector flowCollector2;
                    Route route;
                    Object obj4;
                    AnonymousClass1 anonymousClass3;
                    Object obj5;
                    FlowCollector flowCollector3;
                    ArrayList arrayList;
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
                    Object obj6 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i3 = anonymousClass1.label;
                    if (i3 != 0) {
                        if (i3 == 1) {
                            int i4 = anonymousClass1.I$1;
                            int i5 = anonymousClass1.I$0;
                            String str2 = (String) anonymousClass1.L$6;
                            Continuation continuation3 = (Continuation) anonymousClass1.L$5;
                            FlowCollector flowCollector4 = (FlowCollector) anonymousClass1.L$4;
                            FlowCollector flowCollector5 = (FlowCollector) anonymousClass1.L$3;
                            obj2 = anonymousClass1.L$2;
                            anonymousClass2 = (AnonymousClass1) anonymousClass1.L$1;
                            obj3 = anonymousClass1.L$0;
                            ResultKt.throwOnFailure(obj6);
                            i = i4;
                            i2 = i5;
                            flowCollector = flowCollector4;
                            continuation2 = continuation3;
                            str = str2;
                            flowCollector2 = flowCollector5;
                        } else if (i3 == 2) {
                            int i6 = anonymousClass1.I$1;
                            i2 = anonymousClass1.I$0;
                            route = (Route) anonymousClass1.L$7;
                            flowCollector = (FlowCollector) anonymousClass1.L$4;
                            FlowCollector flowCollector6 = (FlowCollector) anonymousClass1.L$3;
                            Object obj7 = anonymousClass1.L$2;
                            AnonymousClass1 anonymousClass4 = (AnonymousClass1) anonymousClass1.L$1;
                            Object obj8 = anonymousClass1.L$0;
                            ResultKt.throwOnFailure(obj6);
                            flowCollector3 = flowCollector6;
                            obj5 = obj7;
                            anonymousClass3 = anonymousClass4;
                            obj4 = obj8;
                            FlowCollector flowCollector7 = flowCollector;
                            GpxParseResult gpxParseResult = (GpxParseResult) obj6;
                            List<WayPoint> waypoints = gpxParseResult.getWaypoints();
                            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(waypoints, 10));
                            for (WayPoint wayPoint : waypoints) {
                                Double latitude = wayPoint.getLatitude();
                                Intrinsics.checkNotNullExpressionValue(latitude, "getLatitude(...)");
                                double dDoubleValue = latitude.doubleValue();
                                Double longitude = wayPoint.getLongitude();
                                Intrinsics.checkNotNullExpressionValue(longitude, "getLongitude(...)");
                                double dDoubleValue2 = longitude.doubleValue();
                                String name = wayPoint.getName();
                                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                                arrayList.add(new SearchResult(dDoubleValue, dDoubleValue2, name, false, false, null, 56, null));
                            }
                            GpxNavigatorViewModel.UiState uiState = new GpxNavigatorViewModel.UiState(route, arrayList, gpxParseResult.getLocations(), TurnByTurnManager.NavigationState.IDLE, this.$action$inlined.getOpenMode().getResumeFromDashboard());
                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj4);
                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass3);
                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj5);
                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector3);
                            anonymousClass1.L$4 = null;
                            anonymousClass1.L$5 = null;
                            anonymousClass1.L$6 = null;
                            anonymousClass1.L$7 = null;
                            anonymousClass1.L$8 = null;
                            anonymousClass1.I$0 = i2;
                            anonymousClass1.label = 3;
                        } else {
                            if (i3 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            int i7 = anonymousClass1.I$0;
                            Object obj9 = anonymousClass1.L$2;
                            Object obj10 = anonymousClass1.L$0;
                            ResultKt.throwOnFailure(obj6);
                        }
                        return Unit.INSTANCE;
                    }
                    ResultKt.throwOnFailure(obj6);
                    FlowCollector flowCollector8 = this.$this_unsafeFlow;
                    AnonymousClass1 anonymousClass5 = anonymousClass1;
                    String routeId = ((OpenMode.GpxRoute) obj).getRouteId();
                    i = 0;
                    Timber.INSTANCE.d("handleOnArgumentReceivedAction", new Object[0]);
                    RouteManager routeManager = this.this$0.routeManager;
                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector8);
                    anonymousClass1.L$4 = flowCollector8;
                    anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(anonymousClass5);
                    anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(routeId);
                    anonymousClass1.I$0 = 0;
                    anonymousClass1.I$1 = 0;
                    anonymousClass1.label = 1;
                    Object route2 = routeManager.getRoute(routeId, anonymousClass1);
                    if (route2 != coroutine_suspended) {
                        obj2 = obj;
                        obj3 = obj2;
                        flowCollector = flowCollector8;
                        anonymousClass2 = anonymousClass1;
                        continuation2 = anonymousClass5;
                        obj6 = route2;
                        str = routeId;
                        i2 = 0;
                        flowCollector2 = flowCollector;
                    }
                    return coroutine_suspended;
                    Intrinsics.checkNotNull(obj6);
                    Route route3 = (Route) obj6;
                    String gpxPath = route3.getGpxPath();
                    Intrinsics.checkNotNull(gpxPath);
                    File file = new File(gpxPath);
                    RouteManager routeManager2 = this.this$0.routeManager;
                    Uri uriFromFile = Uri.fromFile(file);
                    FlowCollector flowCollector9 = flowCollector2;
                    Intrinsics.checkNotNullExpressionValue(uriFromFile, "fromFile(...)");
                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj3);
                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass2);
                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj2);
                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector9);
                    anonymousClass1.L$4 = flowCollector;
                    anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(continuation2);
                    anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(str);
                    anonymousClass1.L$7 = route3;
                    anonymousClass1.L$8 = SpillingKt.nullOutSpilledVariable(file);
                    anonymousClass1.I$0 = i2;
                    anonymousClass1.I$1 = i;
                    anonymousClass1.label = 2;
                    Object gpxFile = routeManager2.parseGpxFile(uriFromFile, anonymousClass1);
                    if (gpxFile != coroutine_suspended) {
                        route = route3;
                        obj6 = gpxFile;
                        obj4 = obj3;
                        anonymousClass3 = anonymousClass2;
                        obj5 = obj2;
                        flowCollector3 = flowCollector9;
                        FlowCollector flowCollector10 = flowCollector;
                        GpxParseResult gpxParseResult2 = (GpxParseResult) obj6;
                        List<WayPoint> waypoints2 = gpxParseResult2.getWaypoints();
                        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(waypoints2, 10));
                        while (r5.hasNext()) {
                            Double latitude2 = wayPoint.getLatitude();
                            Intrinsics.checkNotNullExpressionValue(latitude2, "getLatitude(...)");
                            double dDoubleValue3 = latitude2.doubleValue();
                            Double longitude2 = wayPoint.getLongitude();
                            Intrinsics.checkNotNullExpressionValue(longitude2, "getLongitude(...)");
                            double dDoubleValue4 = longitude2.doubleValue();
                            String name2 = wayPoint.getName();
                            Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                            arrayList.add(new SearchResult(dDoubleValue3, dDoubleValue4, name2, false, false, null, 56, null));
                        }
                        GpxNavigatorViewModel.UiState uiState2 = new GpxNavigatorViewModel.UiState(route, arrayList, gpxParseResult2.getLocations(), TurnByTurnManager.NavigationState.IDLE, this.$action$inlined.getOpenMode().getResumeFromDashboard());
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj4);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass3);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj5);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector3);
                        anonymousClass1.L$4 = null;
                        anonymousClass1.L$5 = null;
                        anonymousClass1.L$6 = null;
                        anonymousClass1.L$7 = null;
                        anonymousClass1.L$8 = null;
                        anonymousClass1.I$0 = i2;
                        anonymousClass1.label = 3;
                    }
                    return coroutine_suspended;
                }
            }
        }, this.ioDispatcher), null, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Flow<Route> handleOnRouteStartedAction(UiAction.OnRouteStarted action) {
        GpxNavigatorViewModel gpxNavigatorViewModel = this;
        Route route = this._uiState.getValue().getRoute();
        final Flow flowFlowOf = FlowKt.flowOf(new Pair(route != null ? route.getId() : null, Boolean.valueOf(action.isResume())));
        final Flow<Pair<? extends String, ? extends Boolean>> flow = new Flow<Pair<? extends String, ? extends Boolean>>() { // from class: com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$handleOnRouteStartedAction$$inlined$filter$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Pair<? extends String, ? extends Boolean>> flowCollector, Continuation continuation) {
                Object objCollect = flowFlowOf.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$handleOnRouteStartedAction$$inlined$filter$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$handleOnRouteStartedAction$$inlined$filter$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$handleOnRouteStartedAction$$inlined$filter$1$2", f = "GpxNavigatorViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        Pair pair = (Pair) obj;
                        if (pair.getFirst() != null && !((Boolean) pair.getSecond()).booleanValue()) {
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
        };
        return BaseViewModel.catchFlow$default(gpxNavigatorViewModel, FlowKt.flowOn(new Flow<Route>() { // from class: com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$handleOnRouteStartedAction$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Route> flowCollector, Continuation continuation) {
                Object objCollect = flow.collect(new AnonymousClass2(flowCollector, this), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$handleOnRouteStartedAction$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;
                final /* synthetic */ GpxNavigatorViewModel this$0;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$handleOnRouteStartedAction$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$handleOnRouteStartedAction$$inlined$map$1$2", f = "GpxNavigatorViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {51, 50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$completion", "routeId", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1", "$i$a$-map-GpxNavigatorViewModel$handleOnRouteStartedAction$3", "value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {50, 49}, s = {"L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    int I$1;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
                    Object L$5;
                    Object L$6;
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

                public AnonymousClass2(FlowCollector flowCollector, GpxNavigatorViewModel gpxNavigatorViewModel) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = gpxNavigatorViewModel;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                /* JADX WARN: Code restructure failed: missing block: B:21:0x00e0, code lost:
                
                    if (r8.emit(r9, r0) == r1) goto L22;
                 */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    Object obj2;
                    Object obj3;
                    AnonymousClass1 anonymousClass2;
                    int i;
                    FlowCollector flowCollector;
                    FlowCollector flowCollector2;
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
                    Object obj4 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i2 = anonymousClass1.label;
                    if (i2 != 0) {
                        if (i2 == 1) {
                            int i3 = anonymousClass1.I$1;
                            i = anonymousClass1.I$0;
                            FlowCollector flowCollector3 = (FlowCollector) anonymousClass1.L$4;
                            FlowCollector flowCollector4 = (FlowCollector) anonymousClass1.L$3;
                            obj2 = anonymousClass1.L$2;
                            anonymousClass2 = (AnonymousClass1) anonymousClass1.L$1;
                            obj3 = anonymousClass1.L$0;
                            ResultKt.throwOnFailure(obj4);
                            flowCollector = flowCollector4;
                            flowCollector2 = flowCollector3;
                        } else {
                            if (i2 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            int i4 = anonymousClass1.I$0;
                            Object obj5 = anonymousClass1.L$2;
                            Object obj6 = anonymousClass1.L$0;
                            ResultKt.throwOnFailure(obj4);
                        }
                        return Unit.INSTANCE;
                    }
                    ResultKt.throwOnFailure(obj4);
                    FlowCollector flowCollector5 = this.$this_unsafeFlow;
                    String str = (String) ((Pair) obj).component1();
                    RouteManager routeManager = this.this$0.routeManager;
                    Intrinsics.checkNotNull(str);
                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector5);
                    anonymousClass1.L$4 = flowCollector5;
                    anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                    anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(str);
                    anonymousClass1.I$0 = 0;
                    anonymousClass1.I$1 = 0;
                    anonymousClass1.label = 1;
                    Object objStartRoute = routeManager.startRoute(str, anonymousClass1);
                    if (objStartRoute != coroutine_suspended) {
                        obj2 = obj;
                        obj3 = obj2;
                        FlowCollector flowCollector6 = flowCollector5;
                        anonymousClass2 = anonymousClass1;
                        obj4 = objStartRoute;
                        i = 0;
                        flowCollector = flowCollector6;
                        flowCollector2 = flowCollector6;
                    }
                    return coroutine_suspended;
                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj3);
                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass2);
                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj2);
                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                    anonymousClass1.L$4 = null;
                    anonymousClass1.L$5 = null;
                    anonymousClass1.L$6 = null;
                    anonymousClass1.I$0 = i;
                    anonymousClass1.label = 2;
                }
            }
        }, this.ioDispatcher), null, 1, null);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$handleOnRoutePausedAction$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: GpxNavigatorViewModel.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/piaggio/bike/data/gpx/model/Route;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$handleOnRoutePausedAction$2", f = "GpxNavigatorViewModel.kt", i = {0, 1, 1}, l = {158, 159}, m = "invokeSuspend", n = {"$this$flow", "$this$flow", "newRoute"}, nl = {159, 160}, s = {"L$0", "L$0", "L$1"}, v = 2)
    static final class C04962 extends SuspendLambda implements Function2<FlowCollector<? super Route>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        C04962(Continuation<? super C04962> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04962 c04962 = GpxNavigatorViewModel.this.new C04962(continuation);
            c04962.L$0 = obj;
            return c04962;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super Route> flowCollector, Continuation<? super Unit> continuation) {
            return ((C04962) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0054, code lost:
        
            if (r0.emit(r6, r5) == r1) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.L$0 = flowCollector;
                this.label = 1;
                obj = GpxNavigatorViewModel.this.routeManager.updateRemainingGpxPoints(this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            Route route = (Route) obj;
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(route);
            this.label = 2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Flow<Route> handleOnRoutePausedAction(UiAction.OnRoutePaused action) {
        return BaseViewModel.transformLoading$default(this, FlowKt.flowOn(FlowKt.flow(new C04962(null)), this.ioDispatcher), null, 1, null);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$handleOnRouteStoppedAction$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: GpxNavigatorViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$handleOnRouteStoppedAction$2", f = "GpxNavigatorViewModel.kt", i = {0, 0, 1, 1}, l = {DateTimeConstants.HOURS_PER_WEEK, 169}, m = "invokeSuspend", n = {"$this$flow", "route", "$this$flow", "route"}, nl = {169, 170}, s = {"L$0", "L$1", "L$0", "L$1"}, v = 2)
    static final class C04972 extends SuspendLambda implements Function2<FlowCollector<? super Unit>, Continuation<? super Unit>, Object> {
        final /* synthetic */ UiAction.OnRouteStopped $action;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04972(UiAction.OnRouteStopped onRouteStopped, Continuation<? super C04972> continuation) {
            super(2, continuation);
            this.$action = onRouteStopped;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04972 c04972 = GpxNavigatorViewModel.this.new C04972(this.$action, continuation);
            c04972.L$0 = obj;
            return c04972;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super Unit> flowCollector, Continuation<? super Unit> continuation) {
            return ((C04972) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0077, code lost:
        
            if (r0.emit(kotlin.Unit.INSTANCE, r8) == r1) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Route route;
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                route = ((UiState) GpxNavigatorViewModel.this._uiState.getValue()).getRoute();
                Intrinsics.checkNotNull(route);
                this.L$0 = flowCollector;
                this.L$1 = SpillingKt.nullOutSpilledVariable(route);
                this.label = 1;
                if (GpxNavigatorViewModel.this.routeManager.stopRoute(route, this.$action.isFinished(), this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                route = (Route) this.L$1;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(route);
            this.label = 2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Flow<Unit> handleOnRouteStoppedAction(UiAction.OnRouteStopped action) {
        return BaseViewModel.transformLoading$default(this, FlowKt.flowOn(FlowKt.flow(new C04972(action, null)), this.ioDispatcher), null, 1, null);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$handleResumeLastTripAction$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: GpxNavigatorViewModel.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/piaggio/bike/ui/navigator/main/GpxNavigatorViewModel$UiDestination$NavigatorActivity;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$handleResumeLastTripAction$2", f = "GpxNavigatorViewModel.kt", i = {0, 1, 1, 1}, l = {178, 180}, m = "invokeSuspend", n = {"$this$flow", "$this$flow", "ongoingRoute", "destination"}, nl = {179, 181}, s = {"L$0", "L$0", "L$1", "L$2"}, v = 2)
    static final class C04982 extends SuspendLambda implements Function2<FlowCollector<? super UiDestination.NavigatorActivity>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        C04982(Continuation<? super C04982> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04982 c04982 = GpxNavigatorViewModel.this.new C04982(continuation);
            c04982.L$0 = obj;
            return c04982;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super UiDestination.NavigatorActivity> flowCollector, Continuation<? super Unit> continuation) {
            return ((C04982) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0079, code lost:
        
            if (r0.emit(r4, r11) == r1) goto L17;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoOngoingRouteException {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Timber.INSTANCE.d("handleResumeLastTripAction", new Object[0]);
                this.L$0 = flowCollector;
                this.label = 1;
                obj = GpxNavigatorViewModel.this.routeManager.getOngoingRoute(this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            Route route = (Route) obj;
            if (route == null) {
                throw new NoOngoingRouteException();
            }
            UiDestination.NavigatorActivity navigatorActivity = new UiDestination.NavigatorActivity(route.getId(), true, false, null, 12, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(route);
            this.L$2 = SpillingKt.nullOutSpilledVariable(navigatorActivity);
            this.label = 2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Flow<UiDestination.NavigatorActivity> handleResumeLastTripAction(UiAction.ResumeLastTrip action) {
        return BaseViewModel.transformLoading$default(this, FlowKt.flowOn(FlowKt.flow(new C04982(null)), this.ioDispatcher), null, 1, null);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$handleResumeLastTripFromDashboardAction$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: GpxNavigatorViewModel.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/piaggio/bike/ui/navigator/main/GpxNavigatorViewModel$UiDestination$NavigatorActivity;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$handleResumeLastTripFromDashboardAction$2", f = "GpxNavigatorViewModel.kt", i = {0, 1, 1, 1, 2, 2}, l = {189, 191, 200}, m = "invokeSuspend", n = {"$this$flow", "$this$flow", "ongoingRoute", "$i$a$-let-GpxNavigatorViewModel$handleResumeLastTripFromDashboardAction$2$1", "$this$flow", "$i$a$-run-GpxNavigatorViewModel$handleResumeLastTripFromDashboardAction$2$2"}, nl = {FacebookRequestErrorClassification.EC_INVALID_TOKEN, 199, 203}, s = {"L$0", "L$0", "L$1", "I$0", "L$0", "I$0"}, v = 2)
    static final class C04992 extends SuspendLambda implements Function2<FlowCollector<? super UiDestination.NavigatorActivity>, Continuation<? super Unit>, Object> {
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        C04992(Continuation<? super C04992> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04992 c04992 = GpxNavigatorViewModel.this.new C04992(continuation);
            c04992.L$0 = obj;
            return c04992;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super UiDestination.NavigatorActivity> flowCollector, Continuation<? super Unit> continuation) {
            return ((C04992) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0075, code lost:
        
            if (r0.emit(r2, r13) == r1) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0096, code lost:
        
            if (r0.emit(r6, r13) == r1) goto L23;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Timber.INSTANCE.d("handleResumeLastTripFromDashboardAction", new Object[0]);
                this.L$0 = flowCollector;
                this.label = 1;
                obj = GpxNavigatorViewModel.this.routeManager.getOngoingRoute(this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i == 2) {
                } else if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            Route route = (Route) obj;
            if (route != null) {
                Timber.INSTANCE.d("handleResumeLastTripFromDashboardAction got ongoing route", new Object[0]);
                UiDestination.NavigatorActivity navigatorActivity = new UiDestination.NavigatorActivity(route.getId(), true, true, CollectionsKt.emptyList());
                this.L$0 = flowCollector;
                this.L$1 = SpillingKt.nullOutSpilledVariable(route);
                this.I$0 = 0;
                this.label = 2;
            } else {
                UiDestination.NavigatorActivity navigatorActivity2 = new UiDestination.NavigatorActivity("", false, false, null, 12, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.L$1 = null;
                this.I$0 = 0;
                this.label = 3;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Flow<UiDestination.NavigatorActivity> handleResumeLastTripFromDashboardAction(UiAction.ResumeLastTripFromDashboard action) {
        return BaseViewModel.transformLoading$default(this, FlowKt.flowOn(FlowKt.flow(new C04992(null)), this.ioDispatcher), null, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Flow<Unit> handleOnBackPressedAction(UiAction.OnBackPressed action) {
        final Flow flowFlowOf = FlowKt.flowOf(this._uiState.getValue().getNavigationStatus());
        return new Flow<Unit>() { // from class: com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$handleOnBackPressedAction$$inlined$mapNotNull$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Unit> flowCollector, Continuation continuation) {
                Object objCollect = flowFlowOf.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$handleOnBackPressedAction$$inlined$mapNotNull$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$handleOnBackPressedAction$$inlined$mapNotNull$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$handleOnBackPressedAction$$inlined$mapNotNull$1$2", f = "GpxNavigatorViewModel.kt", i = {0, 0, 0, 0, 0, 0}, l = {ParserConstants.IDENTIFIER}, m = "emit", n = {"value", "$completion", "value", "$this$mapNotNull_u24lambda_u246", "transformed", "$i$a$-unsafeTransform-FlowKt__TransformKt$mapNotNull$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0"}, v = 2)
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
                        Unit unit = ((TurnByTurnManager.NavigationState) obj) == null ? null : Unit.INSTANCE;
                        if (unit != null) {
                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                            anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(unit);
                            anonymousClass1.I$0 = 0;
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(unit, anonymousClass1) == coroutine_suspended) {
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
        };
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$action$1, reason: invalid class name */
    /* JADX INFO: compiled from: GpxNavigatorViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.main.GpxNavigatorViewModel$action$1", f = "GpxNavigatorViewModel.kt", i = {}, l = {222}, m = "invokeSuspend", n = {}, nl = {223}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ UiAction $action;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(UiAction uiAction, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$action = uiAction;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GpxNavigatorViewModel.this.new AnonymousClass1(this.$action, continuation);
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
                this.label = 1;
                if (GpxNavigatorViewModel.this._action.emit(this.$action, this) == coroutine_suspended) {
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

    public final void action(UiAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), this.ioDispatcher, null, new AnonymousClass1(action, null), 2, null);
    }

    /* JADX INFO: compiled from: GpxNavigatorViewModel.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010\u001c\u001a\u00020\fHÆ\u0003JO\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0014\u0010\u001e\u001a\u00020\f2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010 \u001a\u00020!HÖ\u0081\u0004J\n\u0010\"\u001a\u00020#HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lcom/piaggio/bike/ui/navigator/main/GpxNavigatorViewModel$UiState;", "", "route", "Lcom/piaggio/bike/data/gpx/model/Route;", "waypoints", "", "Lit/dtales/aprilia/navigator/places/model/SearchResult;", "trackPoints", "Lcom/here/sdk/core/Location;", "navigationStatus", "Lit/dtales/aprilia/navigator/navigation/TurnByTurnManager$NavigationState;", "resumeFromDashboard", "", "<init>", "(Lcom/piaggio/bike/data/gpx/model/Route;Ljava/util/List;Ljava/util/List;Lit/dtales/aprilia/navigator/navigation/TurnByTurnManager$NavigationState;Z)V", "getRoute", "()Lcom/piaggio/bike/data/gpx/model/Route;", "getWaypoints", "()Ljava/util/List;", "getTrackPoints", "getNavigationStatus", "()Lit/dtales/aprilia/navigator/navigation/TurnByTurnManager$NavigationState;", "getResumeFromDashboard", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UiState {
        private final TurnByTurnManager.NavigationState navigationStatus;
        private final boolean resumeFromDashboard;
        private final Route route;
        private final List<Location> trackPoints;
        private final List<SearchResult> waypoints;

        public UiState() {
            this(null, null, null, null, false, 31, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ UiState copy$default(UiState uiState, Route route, List list, List list2, TurnByTurnManager.NavigationState navigationState, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                route = uiState.route;
            }
            if ((i & 2) != 0) {
                list = uiState.waypoints;
            }
            if ((i & 4) != 0) {
                list2 = uiState.trackPoints;
            }
            if ((i & 8) != 0) {
                navigationState = uiState.navigationStatus;
            }
            if ((i & 16) != 0) {
                z = uiState.resumeFromDashboard;
            }
            boolean z2 = z;
            List list3 = list2;
            return uiState.copy(route, list, list3, navigationState, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Route getRoute() {
            return this.route;
        }

        public final List<SearchResult> component2() {
            return this.waypoints;
        }

        public final List<Location> component3() {
            return this.trackPoints;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final TurnByTurnManager.NavigationState getNavigationStatus() {
            return this.navigationStatus;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getResumeFromDashboard() {
            return this.resumeFromDashboard;
        }

        public final UiState copy(Route route, List<SearchResult> waypoints, List<Location> trackPoints, TurnByTurnManager.NavigationState navigationStatus, boolean resumeFromDashboard) {
            return new UiState(route, waypoints, trackPoints, navigationStatus, resumeFromDashboard);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UiState)) {
                return false;
            }
            UiState uiState = (UiState) other;
            return Intrinsics.areEqual(this.route, uiState.route) && Intrinsics.areEqual(this.waypoints, uiState.waypoints) && Intrinsics.areEqual(this.trackPoints, uiState.trackPoints) && this.navigationStatus == uiState.navigationStatus && this.resumeFromDashboard == uiState.resumeFromDashboard;
        }

        public int hashCode() {
            Route route = this.route;
            int iHashCode = (route == null ? 0 : route.hashCode()) * 31;
            List<SearchResult> list = this.waypoints;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            List<Location> list2 = this.trackPoints;
            int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
            TurnByTurnManager.NavigationState navigationState = this.navigationStatus;
            return ((iHashCode3 + (navigationState != null ? navigationState.hashCode() : 0)) * 31) + Boolean.hashCode(this.resumeFromDashboard);
        }

        public String toString() {
            return "UiState(route=" + this.route + ", waypoints=" + this.waypoints + ", trackPoints=" + this.trackPoints + ", navigationStatus=" + this.navigationStatus + ", resumeFromDashboard=" + this.resumeFromDashboard + Constants.CLOSER;
        }

        public UiState(Route route, List<SearchResult> list, List<Location> list2, TurnByTurnManager.NavigationState navigationState, boolean z) {
            this.route = route;
            this.waypoints = list;
            this.trackPoints = list2;
            this.navigationStatus = navigationState;
            this.resumeFromDashboard = z;
        }

        public /* synthetic */ UiState(Route route, List list, List list2, TurnByTurnManager.NavigationState navigationState, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : route, (i & 2) != 0 ? null : list, (i & 4) != 0 ? null : list2, (i & 8) != 0 ? null : navigationState, (i & 16) != 0 ? false : z);
        }

        public final Route getRoute() {
            return this.route;
        }

        public final List<SearchResult> getWaypoints() {
            return this.waypoints;
        }

        public final List<Location> getTrackPoints() {
            return this.trackPoints;
        }

        public final TurnByTurnManager.NavigationState getNavigationStatus() {
            return this.navigationStatus;
        }

        public final boolean getResumeFromDashboard() {
            return this.resumeFromDashboard;
        }
    }

    /* JADX INFO: compiled from: GpxNavigatorViewModel.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/piaggio/bike/ui/navigator/main/GpxNavigatorViewModel$UiAction;", "", "<init>", "()V", "OnArgumentReceived", "OnRouteStarted", "OnRoutePaused", "OnRouteStopped", "ResumeLastTrip", "ResumeLastTripFromDashboard", "OnBackPressed", "Lcom/piaggio/bike/ui/navigator/main/GpxNavigatorViewModel$UiAction$OnArgumentReceived;", "Lcom/piaggio/bike/ui/navigator/main/GpxNavigatorViewModel$UiAction$OnBackPressed;", "Lcom/piaggio/bike/ui/navigator/main/GpxNavigatorViewModel$UiAction$OnRoutePaused;", "Lcom/piaggio/bike/ui/navigator/main/GpxNavigatorViewModel$UiAction$OnRouteStarted;", "Lcom/piaggio/bike/ui/navigator/main/GpxNavigatorViewModel$UiAction$OnRouteStopped;", "Lcom/piaggio/bike/ui/navigator/main/GpxNavigatorViewModel$UiAction$ResumeLastTrip;", "Lcom/piaggio/bike/ui/navigator/main/GpxNavigatorViewModel$UiAction$ResumeLastTripFromDashboard;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class UiAction {
        public /* synthetic */ UiAction(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: GpxNavigatorViewModel.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/piaggio/bike/ui/navigator/main/GpxNavigatorViewModel$UiAction$OnArgumentReceived;", "Lcom/piaggio/bike/ui/navigator/main/GpxNavigatorViewModel$UiAction;", "openMode", "Lcom/piaggio/bike/ui/navigator/OpenMode$GpxRoute;", "<init>", "(Lcom/piaggio/bike/ui/navigator/OpenMode$GpxRoute;)V", "getOpenMode", "()Lcom/piaggio/bike/ui/navigator/OpenMode$GpxRoute;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class OnArgumentReceived extends UiAction {
            private final OpenMode.GpxRoute openMode;

            public static /* synthetic */ OnArgumentReceived copy$default(OnArgumentReceived onArgumentReceived, OpenMode.GpxRoute gpxRoute, int i, Object obj) {
                if ((i & 1) != 0) {
                    gpxRoute = onArgumentReceived.openMode;
                }
                return onArgumentReceived.copy(gpxRoute);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OpenMode.GpxRoute getOpenMode() {
                return this.openMode;
            }

            public final OnArgumentReceived copy(OpenMode.GpxRoute openMode) {
                Intrinsics.checkNotNullParameter(openMode, "openMode");
                return new OnArgumentReceived(openMode);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OnArgumentReceived) && Intrinsics.areEqual(this.openMode, ((OnArgumentReceived) other).openMode);
            }

            public int hashCode() {
                return this.openMode.hashCode();
            }

            public String toString() {
                return "OnArgumentReceived(openMode=" + this.openMode + Constants.CLOSER;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OnArgumentReceived(OpenMode.GpxRoute openMode) {
                super(null);
                Intrinsics.checkNotNullParameter(openMode, "openMode");
                this.openMode = openMode;
            }

            public final OpenMode.GpxRoute getOpenMode() {
                return this.openMode;
            }
        }

        private UiAction() {
        }

        /* JADX INFO: compiled from: GpxNavigatorViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0083\u0004J\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/piaggio/bike/ui/navigator/main/GpxNavigatorViewModel$UiAction$OnRouteStarted;", "Lcom/piaggio/bike/ui/navigator/main/GpxNavigatorViewModel$UiAction;", "isResume", "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class OnRouteStarted extends UiAction {
            private final boolean isResume;

            public static /* synthetic */ OnRouteStarted copy$default(OnRouteStarted onRouteStarted, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = onRouteStarted.isResume;
                }
                return onRouteStarted.copy(z);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final boolean getIsResume() {
                return this.isResume;
            }

            public final OnRouteStarted copy(boolean isResume) {
                return new OnRouteStarted(isResume);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OnRouteStarted) && this.isResume == ((OnRouteStarted) other).isResume;
            }

            public int hashCode() {
                return Boolean.hashCode(this.isResume);
            }

            public String toString() {
                return "OnRouteStarted(isResume=" + this.isResume + Constants.CLOSER;
            }

            public OnRouteStarted(boolean z) {
                super(null);
                this.isResume = z;
            }

            public final boolean isResume() {
                return this.isResume;
            }
        }

        /* JADX INFO: compiled from: GpxNavigatorViewModel.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/piaggio/bike/ui/navigator/main/GpxNavigatorViewModel$UiAction$OnRoutePaused;", "Lcom/piaggio/bike/ui/navigator/main/GpxNavigatorViewModel$UiAction;", "userLocation", "Lcom/here/sdk/core/Location;", "<init>", "(Lcom/here/sdk/core/Location;)V", "getUserLocation", "()Lcom/here/sdk/core/Location;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class OnRoutePaused extends UiAction {
            private final Location userLocation;

            public static /* synthetic */ OnRoutePaused copy$default(OnRoutePaused onRoutePaused, Location location, int i, Object obj) {
                if ((i & 1) != 0) {
                    location = onRoutePaused.userLocation;
                }
                return onRoutePaused.copy(location);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Location getUserLocation() {
                return this.userLocation;
            }

            public final OnRoutePaused copy(Location userLocation) {
                Intrinsics.checkNotNullParameter(userLocation, "userLocation");
                return new OnRoutePaused(userLocation);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OnRoutePaused) && Intrinsics.areEqual(this.userLocation, ((OnRoutePaused) other).userLocation);
            }

            public int hashCode() {
                return this.userLocation.hashCode();
            }

            public String toString() {
                return "OnRoutePaused(userLocation=" + this.userLocation + Constants.CLOSER;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OnRoutePaused(Location userLocation) {
                super(null);
                Intrinsics.checkNotNullParameter(userLocation, "userLocation");
                this.userLocation = userLocation;
            }

            public final Location getUserLocation() {
                return this.userLocation;
            }
        }

        /* JADX INFO: compiled from: GpxNavigatorViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0083\u0004J\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/piaggio/bike/ui/navigator/main/GpxNavigatorViewModel$UiAction$OnRouteStopped;", "Lcom/piaggio/bike/ui/navigator/main/GpxNavigatorViewModel$UiAction;", "isFinished", "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class OnRouteStopped extends UiAction {
            private final boolean isFinished;

            public static /* synthetic */ OnRouteStopped copy$default(OnRouteStopped onRouteStopped, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = onRouteStopped.isFinished;
                }
                return onRouteStopped.copy(z);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final boolean getIsFinished() {
                return this.isFinished;
            }

            public final OnRouteStopped copy(boolean isFinished) {
                return new OnRouteStopped(isFinished);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OnRouteStopped) && this.isFinished == ((OnRouteStopped) other).isFinished;
            }

            public int hashCode() {
                return Boolean.hashCode(this.isFinished);
            }

            public String toString() {
                return "OnRouteStopped(isFinished=" + this.isFinished + Constants.CLOSER;
            }

            public OnRouteStopped(boolean z) {
                super(null);
                this.isFinished = z;
            }

            public final boolean isFinished() {
                return this.isFinished;
            }
        }

        /* JADX INFO: compiled from: GpxNavigatorViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/navigator/main/GpxNavigatorViewModel$UiAction$ResumeLastTrip;", "Lcom/piaggio/bike/ui/navigator/main/GpxNavigatorViewModel$UiAction;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class ResumeLastTrip extends UiAction {
            public static final ResumeLastTrip INSTANCE = new ResumeLastTrip();

            private ResumeLastTrip() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: GpxNavigatorViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/navigator/main/GpxNavigatorViewModel$UiAction$ResumeLastTripFromDashboard;", "Lcom/piaggio/bike/ui/navigator/main/GpxNavigatorViewModel$UiAction;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class ResumeLastTripFromDashboard extends UiAction {
            public static final ResumeLastTripFromDashboard INSTANCE = new ResumeLastTripFromDashboard();

            private ResumeLastTripFromDashboard() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: GpxNavigatorViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/navigator/main/GpxNavigatorViewModel$UiAction$OnBackPressed;", "Lcom/piaggio/bike/ui/navigator/main/GpxNavigatorViewModel$UiAction;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class OnBackPressed extends UiAction {
            public static final OnBackPressed INSTANCE = new OnBackPressed();

            private OnBackPressed() {
                super(null);
            }
        }
    }

    /* JADX INFO: compiled from: GpxNavigatorViewModel.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/piaggio/bike/ui/navigator/main/GpxNavigatorViewModel$UiDestination;", "", "<init>", "()V", "NavigatorActivity", "Lcom/piaggio/bike/ui/navigator/main/GpxNavigatorViewModel$UiDestination$NavigatorActivity;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class UiDestination {
        public /* synthetic */ UiDestination(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: GpxNavigatorViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/piaggio/bike/ui/navigator/main/GpxNavigatorViewModel$UiDestination$NavigatorActivity;", "Lcom/piaggio/bike/ui/navigator/main/GpxNavigatorViewModel$UiDestination;", "ongoingRouteId", "", "resume", "", "resumeFromDashboard", "remainingPoints", "", "Lcom/piaggio/bike/database/entities/ParcelablePoints;", "<init>", "(Ljava/lang/String;ZZLjava/util/List;)V", "getOngoingRouteId", "()Ljava/lang/String;", "getResume", "()Z", "getResumeFromDashboard", "getRemainingPoints", "()Ljava/util/List;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class NavigatorActivity extends UiDestination {
            private final String ongoingRouteId;
            private final List<ParcelablePoints> remainingPoints;
            private final boolean resume;
            private final boolean resumeFromDashboard;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NavigatorActivity(String ongoingRouteId, boolean z, boolean z2, List<ParcelablePoints> list) {
                super(null);
                Intrinsics.checkNotNullParameter(ongoingRouteId, "ongoingRouteId");
                this.ongoingRouteId = ongoingRouteId;
                this.resume = z;
                this.resumeFromDashboard = z2;
                this.remainingPoints = list;
            }

            public /* synthetic */ NavigatorActivity(String str, boolean z, boolean z2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, z, (i & 4) != 0 ? false : z2, (i & 8) != 0 ? null : list);
            }

            public final String getOngoingRouteId() {
                return this.ongoingRouteId;
            }

            public final boolean getResume() {
                return this.resume;
            }

            public final boolean getResumeFromDashboard() {
                return this.resumeFromDashboard;
            }

            public final List<ParcelablePoints> getRemainingPoints() {
                return this.remainingPoints;
            }
        }

        private UiDestination() {
        }
    }
}
