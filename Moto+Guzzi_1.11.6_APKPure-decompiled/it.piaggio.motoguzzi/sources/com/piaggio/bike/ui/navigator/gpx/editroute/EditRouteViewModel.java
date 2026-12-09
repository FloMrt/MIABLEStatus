package com.piaggio.bike.ui.navigator.gpx.editroute;

import android.net.Uri;
import androidx.lifecycle.ViewModelKt;
import com.facebook.share.internal.ShareInternalUtility;
import com.here.sdk.core.Location;
import com.piaggio.bike.base.BaseViewModel;
import com.piaggio.bike.base.IndicatorState;
import com.piaggio.bike.data.gpx.RouteManager;
import com.piaggio.bike.data.gpx.exception.DeleteRouteFailedException;
import com.piaggio.bike.data.gpx.exception.EmptyRouteNameException;
import com.piaggio.bike.data.gpx.model.GpxParseResult;
import com.piaggio.bike.data.gpx.model.Route;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import io.ticofab.androidgpxparser.parser.domain.WayPoint;
import java.io.File;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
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

/* JADX INFO: compiled from: EditRouteViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0003/01B\u001b\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J.\u0010\u0018\u001a \u0012\u001c\u0012\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001b0\u001a0\u00192\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0016\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u00192\u0006\u0010\u001e\u001a\u00020\"H\u0002J\u0016\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u00192\u0006\u0010\u001e\u001a\u00020%H\u0002J\u0016\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u00192\u0006\u0010\u001e\u001a\u00020(H\u0002J\u0016\u0010)\u001a\b\u0012\u0004\u0012\u00020*0\u00192\u0006\u0010\u001e\u001a\u00020+H\u0002J\u000e\u0010\u001e\u001a\u00020,2\u0006\u0010\u001e\u001a\u00020\u0017J\u000e\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020*R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/piaggio/bike/ui/navigator/gpx/editroute/EditRouteViewModel;", "Lcom/piaggio/bike/base/BaseViewModel;", "routeManager", "Lcom/piaggio/bike/data/gpx/RouteManager;", "ioDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "<init>", "(Lcom/piaggio/bike/data/gpx/RouteManager;Lkotlinx/coroutines/CoroutineDispatcher;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/piaggio/bike/ui/navigator/gpx/editroute/EditRouteViewModel$UiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "_uiDestination", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/piaggio/bike/ui/navigator/gpx/editroute/EditRouteViewModel$UiDestination;", "uiDestination", "Lkotlinx/coroutines/flow/SharedFlow;", "getUiDestination", "()Lkotlinx/coroutines/flow/SharedFlow;", "_action", "Lcom/piaggio/bike/ui/navigator/gpx/editroute/EditRouteViewModel$UiAction;", "handleParseGpxAction", "Lkotlinx/coroutines/flow/Flow;", "Lkotlin/Pair;", "", "Lio/ticofab/androidgpxparser/parser/domain/WayPoint;", "Lcom/here/sdk/core/Location;", "action", "Lcom/piaggio/bike/ui/navigator/gpx/editroute/EditRouteViewModel$UiAction$ParseGpx;", "handleDeleteRouteAction", "Lcom/piaggio/bike/ui/navigator/gpx/editroute/EditRouteViewModel$UiDestination$DeleteRouteSuccessfullyDialog;", "Lcom/piaggio/bike/ui/navigator/gpx/editroute/EditRouteViewModel$UiAction$DeleteRoute;", "handleOnClickBeginRouteAction", "Lcom/piaggio/bike/ui/navigator/gpx/editroute/EditRouteViewModel$UiDestination$NavigationScreen;", "Lcom/piaggio/bike/ui/navigator/gpx/editroute/EditRouteViewModel$UiAction$OnClickBeginRoute;", "handleOnClickEditTitleAction", "Lcom/piaggio/bike/ui/navigator/gpx/editroute/EditRouteViewModel$UiDestination$EditTitleDialog;", "Lcom/piaggio/bike/ui/navigator/gpx/editroute/EditRouteViewModel$UiAction$OnClickEditTitle;", "handleEditTitleAction", "Lcom/piaggio/bike/data/gpx/model/Route;", "Lcom/piaggio/bike/ui/navigator/gpx/editroute/EditRouteViewModel$UiAction$EditTitle;", "", "onArgumentReceived", "route", "UiState", "UiAction", "UiDestination", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EditRouteViewModel extends BaseViewModel {
    private final MutableSharedFlow<UiAction> _action;
    private final MutableSharedFlow<UiDestination> _uiDestination;
    private final MutableStateFlow<UiState> _uiState;
    private final CoroutineDispatcher ioDispatcher;
    private final RouteManager routeManager;
    private final SharedFlow<UiDestination> uiDestination;
    private final StateFlow<UiState> uiState;

    @Inject
    public EditRouteViewModel(RouteManager routeManager, CoroutineDispatcher ioDispatcher) {
        Intrinsics.checkNotNullParameter(routeManager, "routeManager");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        this.routeManager = routeManager;
        this.ioDispatcher = ioDispatcher;
        MutableStateFlow<UiState> MutableStateFlow = StateFlowKt.MutableStateFlow(new UiState(null, null, null, false, 15, null));
        this._uiState = MutableStateFlow;
        this.uiState = FlowKt.asStateFlow(MutableStateFlow);
        MutableSharedFlow<UiDestination> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this._uiDestination = mutableSharedFlowMutableSharedFlow$default;
        this.uiDestination = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default);
        MutableSharedFlow<UiAction> mutableSharedFlowMutableSharedFlow$default2 = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this._action = mutableSharedFlowMutableSharedFlow$default2;
        final MutableSharedFlow<UiAction> mutableSharedFlow = mutableSharedFlowMutableSharedFlow$default2;
        EditRouteViewModel editRouteViewModel = this;
        FlowKt.launchIn(FlowKt.onEach(new Flow<Object>() { // from class: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$special$$inlined$filterIsInstance$1

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$special$$inlined$filterIsInstance$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$special$$inlined$filterIsInstance$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$special$$inlined$filterIsInstance$1$2", f = "EditRouteViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof EditRouteViewModel.UiAction.OnMapReady) {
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
        }, new AnonymousClass1(null)), ViewModelKt.getViewModelScope(editRouteViewModel));
        final MutableSharedFlow<UiAction> mutableSharedFlow2 = mutableSharedFlowMutableSharedFlow$default2;
        FlowKt.launchIn(FlowKt.onEach(FlowKt.transformLatest(new Flow<Object>() { // from class: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$special$$inlined$filterIsInstance$2

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$special$$inlined$filterIsInstance$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$special$$inlined$filterIsInstance$2$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$special$$inlined$filterIsInstance$2$2", f = "EditRouteViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof EditRouteViewModel.UiAction.ParseGpx) {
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
        }, new EditRouteViewModel$special$$inlined$flatMapLatest$1(null, this)), new AnonymousClass3(null)), ViewModelKt.getViewModelScope(editRouteViewModel));
        final MutableSharedFlow<UiAction> mutableSharedFlow3 = mutableSharedFlowMutableSharedFlow$default2;
        FlowKt.launchIn(FlowKt.onEach(FlowKt.transformLatest(new Flow<Object>() { // from class: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$special$$inlined$filterIsInstance$3

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$special$$inlined$filterIsInstance$3$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$special$$inlined$filterIsInstance$3$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$special$$inlined$filterIsInstance$3$2", f = "EditRouteViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof EditRouteViewModel.UiAction.DeleteRoute) {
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
        }, new EditRouteViewModel$special$$inlined$flatMapLatest$2(null, this)), new AnonymousClass5(mutableSharedFlowMutableSharedFlow$default)), ViewModelKt.getViewModelScope(editRouteViewModel));
        final MutableSharedFlow<UiAction> mutableSharedFlow4 = mutableSharedFlowMutableSharedFlow$default2;
        FlowKt.launchIn(FlowKt.onEach(FlowKt.transformLatest(new Flow<Object>() { // from class: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$special$$inlined$filterIsInstance$4

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$special$$inlined$filterIsInstance$4$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$special$$inlined$filterIsInstance$4$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$special$$inlined$filterIsInstance$4$2", f = "EditRouteViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof EditRouteViewModel.UiAction.OnClickBeginRoute) {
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
        }, new EditRouteViewModel$special$$inlined$flatMapLatest$3(null, this)), new AnonymousClass7(mutableSharedFlowMutableSharedFlow$default)), ViewModelKt.getViewModelScope(editRouteViewModel));
        final MutableSharedFlow<UiAction> mutableSharedFlow5 = mutableSharedFlowMutableSharedFlow$default2;
        FlowKt.launchIn(FlowKt.onEach(FlowKt.transformLatest(new Flow<Object>() { // from class: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$special$$inlined$filterIsInstance$5

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$special$$inlined$filterIsInstance$5$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$special$$inlined$filterIsInstance$5$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$special$$inlined$filterIsInstance$5$2", f = "EditRouteViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof EditRouteViewModel.UiAction.OnClickEditTitle) {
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
        }, new EditRouteViewModel$special$$inlined$flatMapLatest$4(null, this)), new AnonymousClass9(mutableSharedFlowMutableSharedFlow$default)), ViewModelKt.getViewModelScope(editRouteViewModel));
        final MutableSharedFlow<UiAction> mutableSharedFlow6 = mutableSharedFlowMutableSharedFlow$default2;
        FlowKt.launchIn(FlowKt.onEach(FlowKt.transformLatest(new Flow<Object>() { // from class: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$special$$inlined$filterIsInstance$6

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$special$$inlined$filterIsInstance$6$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$special$$inlined$filterIsInstance$6$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$special$$inlined$filterIsInstance$6$2", f = "EditRouteViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof EditRouteViewModel.UiAction.EditTitle) {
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
        }, new EditRouteViewModel$special$$inlined$flatMapLatest$5(null, this)), new AnonymousClass11(null)), ViewModelKt.getViewModelScope(editRouteViewModel));
    }

    public final StateFlow<UiState> getUiState() {
        return this.uiState;
    }

    public final SharedFlow<UiDestination> getUiDestination() {
        return this.uiDestination;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: EditRouteViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/piaggio/bike/ui/navigator/gpx/editroute/EditRouteViewModel$UiAction$OnMapReady;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$1", f = "EditRouteViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<UiAction.OnMapReady, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EditRouteViewModel.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(UiAction.OnMapReady onMapReady, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(onMapReady, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                MutableStateFlow mutableStateFlow = EditRouteViewModel.this._uiState;
                do {
                    value = mutableStateFlow.getValue();
                } while (!mutableStateFlow.compareAndSet(value, UiState.copy$default((UiState) value, null, null, null, true, 7, null)));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$3, reason: invalid class name */
    /* JADX INFO: compiled from: EditRouteViewModel.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u001e\u0010\u0002\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "<destruct>", "Lkotlin/Pair;", "", "Lio/ticofab/androidgpxparser/parser/domain/WayPoint;", "Lcom/here/sdk/core/Location;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$3", f = "EditRouteViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass3 extends SuspendLambda implements Function2<Pair<? extends List<? extends WayPoint>, ? extends List<? extends Location>>, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = EditRouteViewModel.this.new AnonymousClass3(continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Pair<? extends List<? extends WayPoint>, ? extends List<? extends Location>> pair, Continuation<? super Unit> continuation) {
            return invoke2((Pair<? extends List<? extends WayPoint>, ? extends List<Location>>) pair, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Pair<? extends List<? extends WayPoint>, ? extends List<Location>> pair, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(pair, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            Pair pair = (Pair) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                List list = (List) pair.component1();
                List list2 = (List) pair.component2();
                MutableStateFlow mutableStateFlow = EditRouteViewModel.this._uiState;
                do {
                    value = mutableStateFlow.getValue();
                } while (!mutableStateFlow.compareAndSet(value, UiState.copy$default((UiState) value, null, list, list2, false, 9, null)));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$5, reason: invalid class name */
    /* JADX INFO: compiled from: EditRouteViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements Function2<UiDestination, Continuation<? super Unit>, Object>, SuspendFunction {
        AnonymousClass5(Object obj) {
            super(2, obj, MutableSharedFlow.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(UiDestination uiDestination, Continuation<? super Unit> continuation) {
            return ((MutableSharedFlow) this.receiver).emit(uiDestination, continuation);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$7, reason: invalid class name */
    /* JADX INFO: compiled from: EditRouteViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass7 extends FunctionReferenceImpl implements Function2<UiDestination, Continuation<? super Unit>, Object>, SuspendFunction {
        AnonymousClass7(Object obj) {
            super(2, obj, MutableSharedFlow.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(UiDestination uiDestination, Continuation<? super Unit> continuation) {
            return ((MutableSharedFlow) this.receiver).emit(uiDestination, continuation);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$9, reason: invalid class name */
    /* JADX INFO: compiled from: EditRouteViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass9 extends FunctionReferenceImpl implements Function2<UiDestination, Continuation<? super Unit>, Object>, SuspendFunction {
        AnonymousClass9(Object obj) {
            super(2, obj, MutableSharedFlow.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(UiDestination uiDestination, Continuation<? super Unit> continuation) {
            return ((MutableSharedFlow) this.receiver).emit(uiDestination, continuation);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$11, reason: invalid class name */
    /* JADX INFO: compiled from: EditRouteViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "newRoute", "Lcom/piaggio/bike/data/gpx/model/Route;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$11", f = "EditRouteViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass11 extends SuspendLambda implements Function2<Route, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass11(Continuation<? super AnonymousClass11> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass11 anonymousClass11 = EditRouteViewModel.this.new AnonymousClass11(continuation);
            anonymousClass11.L$0 = obj;
            return anonymousClass11;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Route route, Continuation<? super Unit> continuation) {
            return ((AnonymousClass11) create(route, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            Route route = (Route) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                MutableStateFlow mutableStateFlow = EditRouteViewModel.this._uiState;
                do {
                    value = mutableStateFlow.getValue();
                } while (!mutableStateFlow.compareAndSet(value, UiState.copy$default((UiState) value, route, null, null, false, 14, null)));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Flow<Pair<List<WayPoint>, List<Location>>> handleParseGpxAction(UiAction.ParseGpx action) {
        final Flow flowFilterNotNull = FlowKt.filterNotNull(FlowKt.flowOf(this._uiState.getValue().getRoute()));
        return BaseViewModel.transformLoading$default(this, FlowKt.flowOn(new Flow<Pair<? extends List<? extends WayPoint>, ? extends List<? extends Location>>>() { // from class: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$handleParseGpxAction$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Pair<? extends List<? extends WayPoint>, ? extends List<? extends Location>>> flowCollector, Continuation continuation) {
                Object objCollect = flowFilterNotNull.collect(new AnonymousClass2(flowCollector, this), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$handleParseGpxAction$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;
                final /* synthetic */ EditRouteViewModel this$0;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$handleParseGpxAction$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$handleParseGpxAction$$inlined$map$1$2", f = "EditRouteViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {53, 50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$completion", "route", ShareInternalUtility.STAGING_PARAM, "uri", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1", "$i$a$-map-EditRouteViewModel$handleParseGpxAction$2", "value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {54, 49}, s = {"L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "L$7", "L$8", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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

                public AnonymousClass2(FlowCollector flowCollector, EditRouteViewModel editRouteViewModel) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = editRouteViewModel;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                /* JADX WARN: Code restructure failed: missing block: B:21:0x010e, code lost:
                
                    if (r10.emit(r7, r0) == r1) goto L22;
                 */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    Object obj2;
                    Object obj3;
                    FlowCollector flowCollector;
                    AnonymousClass1 anonymousClass2;
                    int i;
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
                            flowCollector = (FlowCollector) anonymousClass1.L$4;
                            flowCollector2 = (FlowCollector) anonymousClass1.L$3;
                            obj2 = anonymousClass1.L$2;
                            anonymousClass2 = (AnonymousClass1) anonymousClass1.L$1;
                            obj3 = anonymousClass1.L$0;
                            ResultKt.throwOnFailure(obj4);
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
                    FlowCollector flowCollector3 = this.$this_unsafeFlow;
                    Route route = (Route) obj;
                    File file = new File(route.getGpxPath());
                    Uri uriFromFile = Uri.fromFile(file);
                    RouteManager routeManager = this.this$0.routeManager;
                    Intrinsics.checkNotNull(uriFromFile);
                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector3);
                    anonymousClass1.L$4 = flowCollector3;
                    anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                    anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(route);
                    anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(file);
                    anonymousClass1.L$8 = SpillingKt.nullOutSpilledVariable(uriFromFile);
                    anonymousClass1.I$0 = 0;
                    anonymousClass1.I$1 = 0;
                    anonymousClass1.label = 1;
                    Object gpxFile = routeManager.parseGpxFile(uriFromFile, anonymousClass1);
                    if (gpxFile != coroutine_suspended) {
                        obj2 = obj;
                        obj3 = obj2;
                        flowCollector = flowCollector3;
                        anonymousClass2 = anonymousClass1;
                        obj4 = gpxFile;
                        i = 0;
                        flowCollector2 = flowCollector;
                    }
                    return coroutine_suspended;
                    GpxParseResult gpxParseResult = (GpxParseResult) obj4;
                    Pair pair = new Pair(gpxParseResult.getWaypoints(), gpxParseResult.getLocations());
                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj3);
                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass2);
                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj2);
                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector2);
                    anonymousClass1.L$4 = null;
                    anonymousClass1.L$5 = null;
                    anonymousClass1.L$6 = null;
                    anonymousClass1.L$7 = null;
                    anonymousClass1.L$8 = null;
                    anonymousClass1.I$0 = i;
                    anonymousClass1.label = 2;
                }
            }
        }, this.ioDispatcher), null, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Flow<UiDestination.DeleteRouteSuccessfullyDialog> handleDeleteRouteAction(UiAction.DeleteRoute action) {
        final Flow flowFilterNotNull = FlowKt.filterNotNull(FlowKt.flowOf(this._uiState.getValue().getRoute()));
        return transformLoading(FlowKt.flowOn(new Flow<UiDestination.DeleteRouteSuccessfullyDialog>() { // from class: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$handleDeleteRouteAction$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super EditRouteViewModel.UiDestination.DeleteRouteSuccessfullyDialog> flowCollector, Continuation continuation) {
                Object objCollect = flowFilterNotNull.collect(new AnonymousClass2(flowCollector, this), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$handleDeleteRouteAction$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;
                final /* synthetic */ EditRouteViewModel this$0;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$handleDeleteRouteAction$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$handleDeleteRouteAction$$inlined$map$1$2", f = "EditRouteViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {51, 50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$completion", "route", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1", "$i$a$-map-EditRouteViewModel$handleDeleteRouteAction$2", "value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {52, 49}, s = {"L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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

                public AnonymousClass2(FlowCollector flowCollector, EditRouteViewModel editRouteViewModel) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = editRouteViewModel;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                /* JADX WARN: Code restructure failed: missing block: B:21:0x00d8, code lost:
                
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
                    FlowCollector flowCollector;
                    AnonymousClass1 anonymousClass2;
                    int i;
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
                            flowCollector = (FlowCollector) anonymousClass1.L$4;
                            flowCollector2 = (FlowCollector) anonymousClass1.L$3;
                            obj2 = anonymousClass1.L$2;
                            anonymousClass2 = (AnonymousClass1) anonymousClass1.L$1;
                            obj3 = anonymousClass1.L$0;
                            ResultKt.throwOnFailure(obj4);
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
                    FlowCollector flowCollector3 = this.$this_unsafeFlow;
                    Route route = (Route) obj;
                    RouteManager routeManager = this.this$0.routeManager;
                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector3);
                    anonymousClass1.L$4 = flowCollector3;
                    anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                    anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(route);
                    anonymousClass1.I$0 = 0;
                    anonymousClass1.I$1 = 0;
                    anonymousClass1.label = 1;
                    if (routeManager.deleteRoute(route, anonymousClass1) != coroutine_suspended) {
                        obj2 = obj;
                        obj3 = obj2;
                        flowCollector = flowCollector3;
                        anonymousClass2 = anonymousClass1;
                        i = 0;
                        flowCollector2 = flowCollector;
                    }
                    return coroutine_suspended;
                    EditRouteViewModel.UiDestination.DeleteRouteSuccessfullyDialog deleteRouteSuccessfullyDialog = EditRouteViewModel.UiDestination.DeleteRouteSuccessfullyDialog.INSTANCE;
                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj3);
                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass2);
                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj2);
                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector2);
                    anonymousClass1.L$4 = null;
                    anonymousClass1.L$5 = null;
                    anonymousClass1.L$6 = null;
                    anonymousClass1.I$0 = i;
                    anonymousClass1.label = 2;
                }
            }
        }, this.ioDispatcher), new C04873(null));
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$handleDeleteRouteAction$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: EditRouteViewModel.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/piaggio/bike/ui/navigator/gpx/editroute/EditRouteViewModel$UiDestination$DeleteRouteSuccessfullyDialog;", "it", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$handleDeleteRouteAction$3", f = "EditRouteViewModel.kt", i = {0, 0}, l = {138}, m = "invokeSuspend", n = {"it", "error"}, nl = {139}, s = {"L$0", "L$1"}, v = 2)
    static final class C04873 extends SuspendLambda implements Function3<FlowCollector<? super UiDestination.DeleteRouteSuccessfullyDialog>, Throwable, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        Object L$1;
        int label;

        C04873(Continuation<? super C04873> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector<? super UiDestination.DeleteRouteSuccessfullyDialog> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            C04873 c04873 = EditRouteViewModel.this.new C04873(continuation);
            c04873.L$0 = th;
            return c04873.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Throwable th = (Throwable) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Timber.INSTANCE.e(th);
                IndicatorState.Error error = new IndicatorState.Error(new DeleteRouteFailedException());
                this.L$0 = SpillingKt.nullOutSpilledVariable(th);
                this.L$1 = SpillingKt.nullOutSpilledVariable(error);
                this.label = 1;
                if (EditRouteViewModel.this.get_indicatorEvent().emit(error, this) == coroutine_suspended) {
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
    public final Flow<UiDestination.NavigationScreen> handleOnClickBeginRouteAction(UiAction.OnClickBeginRoute action) {
        final Flow flowFlowOf = FlowKt.flowOf(this._uiState.getValue());
        final Flow<UiState> flow = new Flow<UiState>() { // from class: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$handleOnClickBeginRouteAction$$inlined$filter$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super EditRouteViewModel.UiState> flowCollector, Continuation continuation) {
                Object objCollect = flowFlowOf.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$handleOnClickBeginRouteAction$$inlined$filter$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$handleOnClickBeginRouteAction$$inlined$filter$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$handleOnClickBeginRouteAction$$inlined$filter$1$2", f = "EditRouteViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                    List<Location> tracks;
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
                        EditRouteViewModel.UiState uiState = (EditRouteViewModel.UiState) obj;
                        if (uiState.getRoute() != null && (tracks = uiState.getTracks()) != null && !tracks.isEmpty()) {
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
        return new Flow<UiDestination.NavigationScreen>() { // from class: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$handleOnClickBeginRouteAction$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super EditRouteViewModel.UiDestination.NavigationScreen> flowCollector, Continuation continuation) {
                Object objCollect = flow.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$handleOnClickBeginRouteAction$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$handleOnClickBeginRouteAction$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$handleOnClickBeginRouteAction$$inlined$map$1$2", f = "EditRouteViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        Route route = ((EditRouteViewModel.UiState) obj).getRoute();
                        Intrinsics.checkNotNull(route);
                        EditRouteViewModel.UiDestination.NavigationScreen navigationScreen = new EditRouteViewModel.UiDestination.NavigationScreen(route.getId());
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(navigationScreen, anonymousClass1) == coroutine_suspended) {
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
    public final Flow<UiDestination.EditTitleDialog> handleOnClickEditTitleAction(UiAction.OnClickEditTitle action) {
        Route route = this._uiState.getValue().getRoute();
        final Flow flowFilterNotNull = FlowKt.filterNotNull(FlowKt.flowOf(route != null ? route.getTitle() : null));
        return new Flow<UiDestination.EditTitleDialog>() { // from class: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$handleOnClickEditTitleAction$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super EditRouteViewModel.UiDestination.EditTitleDialog> flowCollector, Continuation continuation) {
                Object objCollect = flowFilterNotNull.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$handleOnClickEditTitleAction$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$handleOnClickEditTitleAction$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$handleOnClickEditTitleAction$$inlined$map$1$2", f = "EditRouteViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        EditRouteViewModel.UiDestination.EditTitleDialog editTitleDialog = new EditRouteViewModel.UiDestination.EditTitleDialog((String) obj);
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(editTitleDialog, anonymousClass1) == coroutine_suspended) {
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
    public final Flow<Route> handleEditTitleAction(UiAction.EditTitle action) {
        final Flow flowFlowOf = FlowKt.flowOf(new Pair(this._uiState.getValue().getRoute(), action.getText()));
        return BaseViewModel.transformLoading$default(this, FlowKt.flowOn(new Flow<Route>() { // from class: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$handleEditTitleAction$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Route> flowCollector, Continuation continuation) {
                Object objCollect = flowFlowOf.collect(new AnonymousClass2(flowCollector, this), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$handleEditTitleAction$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;
                final /* synthetic */ EditRouteViewModel this$0;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$handleEditTitleAction$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$handleEditTitleAction$$inlined$map$1$2", f = "EditRouteViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2}, l = {51, 60, 50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$completion", "route", "newTitle", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1", "$i$a$-map-EditRouteViewModel$handleEditTitleAction$2", "value", "$completion", "value", "$this$map_u24lambda_u245", "$completion", "route", "newTitle", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1", "$i$a$-map-EditRouteViewModel$handleEditTitleAction$2", "value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {53, ParserConstants.STRING_LITERAL, 49}, s = {"L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "L$7", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "L$7", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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

                public AnonymousClass2(FlowCollector flowCollector, EditRouteViewModel editRouteViewModel) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = editRouteViewModel;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0018  */
                /* JADX WARN: Code restructure failed: missing block: B:36:0x0180, code lost:
                
                    if (r1.emit(r10, r2) == r3) goto L37;
                 */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(Object obj, Continuation continuation) throws EmptyRouteNameException {
                    AnonymousClass1 anonymousClass1;
                    AnonymousClass1 anonymousClass2;
                    String str;
                    int i;
                    Object obj2;
                    Object obj3;
                    FlowCollector flowCollector;
                    AnonymousClass1 anonymousClass3;
                    int i2;
                    Route route;
                    FlowCollector flowCollector2;
                    int i3;
                    FlowCollector flowCollector3;
                    Object obj4;
                    FlowCollector flowCollector4;
                    Object obj5;
                    AnonymousClass1 anonymousClass4;
                    FlowCollector flowCollector5;
                    Object obj6;
                    FlowCollector flowCollector6;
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
                    Object obj7 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i4 = anonymousClass1.label;
                    if (i4 != 0) {
                        if (i4 == 1) {
                            int i5 = anonymousClass1.I$1;
                            int i6 = anonymousClass1.I$0;
                            str = (String) anonymousClass1.L$7;
                            Route route2 = (Route) anonymousClass1.L$6;
                            anonymousClass2 = (Continuation) anonymousClass1.L$5;
                            FlowCollector flowCollector7 = (FlowCollector) anonymousClass1.L$4;
                            FlowCollector flowCollector8 = (FlowCollector) anonymousClass1.L$3;
                            obj3 = anonymousClass1.L$2;
                            anonymousClass3 = (AnonymousClass1) anonymousClass1.L$1;
                            obj2 = anonymousClass1.L$0;
                            ResultKt.throwOnFailure(obj7);
                            i2 = i5;
                            i = i6;
                            flowCollector2 = flowCollector7;
                            route = route2;
                            flowCollector = flowCollector8;
                        } else if (i4 == 2) {
                            int i7 = anonymousClass1.I$1;
                            i3 = anonymousClass1.I$0;
                            FlowCollector flowCollector9 = (FlowCollector) anonymousClass1.L$4;
                            FlowCollector flowCollector10 = (FlowCollector) anonymousClass1.L$3;
                            obj5 = anonymousClass1.L$2;
                            anonymousClass4 = (AnonymousClass1) anonymousClass1.L$1;
                            obj4 = anonymousClass1.L$0;
                            ResultKt.throwOnFailure(obj7);
                            flowCollector3 = flowCollector9;
                            flowCollector4 = flowCollector10;
                            flowCollector5 = flowCollector4;
                            obj3 = obj5;
                            anonymousClass3 = anonymousClass4;
                            obj2 = obj4;
                            obj6 = obj7;
                            flowCollector6 = flowCollector3;
                            i = i3;
                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj2);
                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass3);
                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj3);
                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector5);
                            anonymousClass1.L$4 = null;
                            anonymousClass1.L$5 = null;
                            anonymousClass1.L$6 = null;
                            anonymousClass1.L$7 = null;
                            anonymousClass1.I$0 = i;
                            anonymousClass1.label = 3;
                        } else {
                            if (i4 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            int i8 = anonymousClass1.I$0;
                            Object obj8 = anonymousClass1.L$2;
                            Object obj9 = anonymousClass1.L$0;
                            ResultKt.throwOnFailure(obj7);
                        }
                        return Unit.INSTANCE;
                    }
                    ResultKt.throwOnFailure(obj7);
                    FlowCollector flowCollector11 = this.$this_unsafeFlow;
                    anonymousClass2 = anonymousClass1;
                    Pair pair = (Pair) obj;
                    Route route3 = (Route) pair.component1();
                    str = (String) pair.component2();
                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector11);
                    anonymousClass1.L$4 = flowCollector11;
                    anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(anonymousClass2);
                    anonymousClass1.L$6 = route3;
                    anonymousClass1.L$7 = str;
                    i = 0;
                    anonymousClass1.I$0 = 0;
                    anonymousClass1.I$1 = 0;
                    anonymousClass1.label = 1;
                    if (DelayKt.delay(250L, anonymousClass1) != coroutine_suspended) {
                        obj2 = obj;
                        obj3 = obj2;
                        flowCollector = flowCollector11;
                        anonymousClass3 = anonymousClass1;
                        i2 = 0;
                        flowCollector2 = flowCollector11;
                        route = route3;
                    }
                    return coroutine_suspended;
                    if (str.length() == 0) {
                        throw new EmptyRouteNameException();
                    }
                    String title = route != null ? route.getTitle() : null;
                    flowCollector6 = flowCollector2;
                    obj6 = route;
                    flowCollector5 = flowCollector;
                    if (!Intrinsics.areEqual(str, title)) {
                        RouteManager routeManager = this.this$0.routeManager;
                        Intrinsics.checkNotNull(route);
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj2);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass3);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj3);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        anonymousClass1.L$4 = flowCollector2;
                        anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(anonymousClass2);
                        anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(route);
                        anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(str);
                        anonymousClass1.I$0 = i;
                        anonymousClass1.I$1 = i2;
                        anonymousClass1.label = 2;
                        Object objUpdateTitle = routeManager.updateTitle(route, str, anonymousClass1);
                        if (objUpdateTitle != coroutine_suspended) {
                            FlowCollector flowCollector12 = flowCollector2;
                            obj7 = objUpdateTitle;
                            i3 = i;
                            flowCollector3 = flowCollector12;
                            obj4 = obj2;
                            flowCollector4 = flowCollector;
                            obj5 = obj3;
                            anonymousClass4 = anonymousClass3;
                            flowCollector5 = flowCollector4;
                            obj3 = obj5;
                            anonymousClass3 = anonymousClass4;
                            obj2 = obj4;
                            obj6 = obj7;
                            flowCollector6 = flowCollector3;
                            i = i3;
                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj2);
                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass3);
                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj3);
                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector5);
                            anonymousClass1.L$4 = null;
                            anonymousClass1.L$5 = null;
                            anonymousClass1.L$6 = null;
                            anonymousClass1.L$7 = null;
                            anonymousClass1.I$0 = i;
                            anonymousClass1.label = 3;
                        }
                    } else {
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj2);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass3);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj3);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector5);
                        anonymousClass1.L$4 = null;
                        anonymousClass1.L$5 = null;
                        anonymousClass1.L$6 = null;
                        anonymousClass1.L$7 = null;
                        anonymousClass1.I$0 = i;
                        anonymousClass1.label = 3;
                    }
                    return coroutine_suspended;
                }
            }
        }, Dispatchers.getIO()), null, 1, null);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$action$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: EditRouteViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.gpx.editroute.EditRouteViewModel$action$1", f = "EditRouteViewModel.kt", i = {}, l = {181}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class C04861 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ UiAction $action;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04861(UiAction uiAction, Continuation<? super C04861> continuation) {
            super(2, continuation);
            this.$action = uiAction;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EditRouteViewModel.this.new C04861(this.$action, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C04861) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (EditRouteViewModel.this._action.emit(this.$action, this) == coroutine_suspended) {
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
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C04861(action, null), 2, null);
    }

    public final void onArgumentReceived(Route route) {
        Intrinsics.checkNotNullParameter(route, "route");
        MutableStateFlow<UiState> mutableStateFlow = this._uiState;
        while (true) {
            UiState value = mutableStateFlow.getValue();
            Route route2 = route;
            if (mutableStateFlow.compareAndSet(value, UiState.copy$default(value, route2, null, null, false, 14, null))) {
                action(UiAction.ParseGpx.INSTANCE);
                return;
            }
            route = route2;
        }
    }

    /* JADX INFO: compiled from: EditRouteViewModel.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\nHÆ\u0003JC\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0014\u0010\u0018\u001a\u00020\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/piaggio/bike/ui/navigator/gpx/editroute/EditRouteViewModel$UiState;", "", "route", "Lcom/piaggio/bike/data/gpx/model/Route;", "wayPoints", "", "Lio/ticofab/androidgpxparser/parser/domain/WayPoint;", "tracks", "Lcom/here/sdk/core/Location;", "isMapReady", "", "<init>", "(Lcom/piaggio/bike/data/gpx/model/Route;Ljava/util/List;Ljava/util/List;Z)V", "getRoute", "()Lcom/piaggio/bike/data/gpx/model/Route;", "getWayPoints", "()Ljava/util/List;", "getTracks", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UiState {
        private final boolean isMapReady;
        private final Route route;
        private final List<Location> tracks;
        private final List<WayPoint> wayPoints;

        public UiState() {
            this(null, null, null, false, 15, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ UiState copy$default(UiState uiState, Route route, List list, List list2, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                route = uiState.route;
            }
            if ((i & 2) != 0) {
                list = uiState.wayPoints;
            }
            if ((i & 4) != 0) {
                list2 = uiState.tracks;
            }
            if ((i & 8) != 0) {
                z = uiState.isMapReady;
            }
            return uiState.copy(route, list, list2, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Route getRoute() {
            return this.route;
        }

        public final List<WayPoint> component2() {
            return this.wayPoints;
        }

        public final List<Location> component3() {
            return this.tracks;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getIsMapReady() {
            return this.isMapReady;
        }

        public final UiState copy(Route route, List<? extends WayPoint> wayPoints, List<Location> tracks, boolean isMapReady) {
            return new UiState(route, wayPoints, tracks, isMapReady);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UiState)) {
                return false;
            }
            UiState uiState = (UiState) other;
            return Intrinsics.areEqual(this.route, uiState.route) && Intrinsics.areEqual(this.wayPoints, uiState.wayPoints) && Intrinsics.areEqual(this.tracks, uiState.tracks) && this.isMapReady == uiState.isMapReady;
        }

        public int hashCode() {
            Route route = this.route;
            int iHashCode = (route == null ? 0 : route.hashCode()) * 31;
            List<WayPoint> list = this.wayPoints;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            List<Location> list2 = this.tracks;
            return ((iHashCode2 + (list2 != null ? list2.hashCode() : 0)) * 31) + Boolean.hashCode(this.isMapReady);
        }

        public String toString() {
            return "UiState(route=" + this.route + ", wayPoints=" + this.wayPoints + ", tracks=" + this.tracks + ", isMapReady=" + this.isMapReady + Constants.CLOSER;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public UiState(Route route, List<? extends WayPoint> list, List<Location> list2, boolean z) {
            this.route = route;
            this.wayPoints = list;
            this.tracks = list2;
            this.isMapReady = z;
        }

        public /* synthetic */ UiState(Route route, List list, List list2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : route, (i & 2) != 0 ? null : list, (i & 4) != 0 ? null : list2, (i & 8) != 0 ? false : z);
        }

        public final Route getRoute() {
            return this.route;
        }

        public final List<WayPoint> getWayPoints() {
            return this.wayPoints;
        }

        public final List<Location> getTracks() {
            return this.tracks;
        }

        public final boolean isMapReady() {
            return this.isMapReady;
        }
    }

    /* JADX INFO: compiled from: EditRouteViewModel.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/piaggio/bike/ui/navigator/gpx/editroute/EditRouteViewModel$UiAction;", "", "<init>", "()V", "EditTitle", "OnClickBeginRoute", "ParseGpx", "OnMapReady", "DeleteRoute", "OnClickEditTitle", "Lcom/piaggio/bike/ui/navigator/gpx/editroute/EditRouteViewModel$UiAction$DeleteRoute;", "Lcom/piaggio/bike/ui/navigator/gpx/editroute/EditRouteViewModel$UiAction$EditTitle;", "Lcom/piaggio/bike/ui/navigator/gpx/editroute/EditRouteViewModel$UiAction$OnClickBeginRoute;", "Lcom/piaggio/bike/ui/navigator/gpx/editroute/EditRouteViewModel$UiAction$OnClickEditTitle;", "Lcom/piaggio/bike/ui/navigator/gpx/editroute/EditRouteViewModel$UiAction$OnMapReady;", "Lcom/piaggio/bike/ui/navigator/gpx/editroute/EditRouteViewModel$UiAction$ParseGpx;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class UiAction {
        public /* synthetic */ UiAction(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: EditRouteViewModel.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/piaggio/bike/ui/navigator/gpx/editroute/EditRouteViewModel$UiAction$EditTitle;", "Lcom/piaggio/bike/ui/navigator/gpx/editroute/EditRouteViewModel$UiAction;", "text", "", "<init>", "(Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class EditTitle extends UiAction {
            private final String text;

            public static /* synthetic */ EditTitle copy$default(EditTitle editTitle, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = editTitle.text;
                }
                return editTitle.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getText() {
                return this.text;
            }

            public final EditTitle copy(String text) {
                Intrinsics.checkNotNullParameter(text, "text");
                return new EditTitle(text);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof EditTitle) && Intrinsics.areEqual(this.text, ((EditTitle) other).text);
            }

            public int hashCode() {
                return this.text.hashCode();
            }

            public String toString() {
                return "EditTitle(text=" + this.text + Constants.CLOSER;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public EditTitle(String text) {
                super(null);
                Intrinsics.checkNotNullParameter(text, "text");
                this.text = text;
            }

            public final String getText() {
                return this.text;
            }
        }

        private UiAction() {
        }

        /* JADX INFO: compiled from: EditRouteViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/navigator/gpx/editroute/EditRouteViewModel$UiAction$OnClickBeginRoute;", "Lcom/piaggio/bike/ui/navigator/gpx/editroute/EditRouteViewModel$UiAction;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class OnClickBeginRoute extends UiAction {
            public static final OnClickBeginRoute INSTANCE = new OnClickBeginRoute();

            private OnClickBeginRoute() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: EditRouteViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/navigator/gpx/editroute/EditRouteViewModel$UiAction$ParseGpx;", "Lcom/piaggio/bike/ui/navigator/gpx/editroute/EditRouteViewModel$UiAction;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class ParseGpx extends UiAction {
            public static final ParseGpx INSTANCE = new ParseGpx();

            private ParseGpx() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: EditRouteViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/navigator/gpx/editroute/EditRouteViewModel$UiAction$OnMapReady;", "Lcom/piaggio/bike/ui/navigator/gpx/editroute/EditRouteViewModel$UiAction;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class OnMapReady extends UiAction {
            public static final OnMapReady INSTANCE = new OnMapReady();

            private OnMapReady() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: EditRouteViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/navigator/gpx/editroute/EditRouteViewModel$UiAction$DeleteRoute;", "Lcom/piaggio/bike/ui/navigator/gpx/editroute/EditRouteViewModel$UiAction;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class DeleteRoute extends UiAction {
            public static final DeleteRoute INSTANCE = new DeleteRoute();

            private DeleteRoute() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: EditRouteViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/navigator/gpx/editroute/EditRouteViewModel$UiAction$OnClickEditTitle;", "Lcom/piaggio/bike/ui/navigator/gpx/editroute/EditRouteViewModel$UiAction;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class OnClickEditTitle extends UiAction {
            public static final OnClickEditTitle INSTANCE = new OnClickEditTitle();

            private OnClickEditTitle() {
                super(null);
            }
        }
    }

    /* JADX INFO: compiled from: EditRouteViewModel.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/piaggio/bike/ui/navigator/gpx/editroute/EditRouteViewModel$UiDestination;", "", "<init>", "()V", "NavigationScreen", "EditTitleDialog", "DeleteRouteSuccessfullyDialog", "Lcom/piaggio/bike/ui/navigator/gpx/editroute/EditRouteViewModel$UiDestination$DeleteRouteSuccessfullyDialog;", "Lcom/piaggio/bike/ui/navigator/gpx/editroute/EditRouteViewModel$UiDestination$EditTitleDialog;", "Lcom/piaggio/bike/ui/navigator/gpx/editroute/EditRouteViewModel$UiDestination$NavigationScreen;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class UiDestination {
        public /* synthetic */ UiDestination(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: EditRouteViewModel.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/ui/navigator/gpx/editroute/EditRouteViewModel$UiDestination$NavigationScreen;", "Lcom/piaggio/bike/ui/navigator/gpx/editroute/EditRouteViewModel$UiDestination;", "routeId", "", "<init>", "(Ljava/lang/String;)V", "getRouteId", "()Ljava/lang/String;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class NavigationScreen extends UiDestination {
            private final String routeId;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NavigationScreen(String routeId) {
                super(null);
                Intrinsics.checkNotNullParameter(routeId, "routeId");
                this.routeId = routeId;
            }

            public final String getRouteId() {
                return this.routeId;
            }
        }

        private UiDestination() {
        }

        /* JADX INFO: compiled from: EditRouteViewModel.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/ui/navigator/gpx/editroute/EditRouteViewModel$UiDestination$EditTitleDialog;", "Lcom/piaggio/bike/ui/navigator/gpx/editroute/EditRouteViewModel$UiDestination;", "title", "", "<init>", "(Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class EditTitleDialog extends UiDestination {
            private final String title;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public EditTitleDialog(String title) {
                super(null);
                Intrinsics.checkNotNullParameter(title, "title");
                this.title = title;
            }

            public final String getTitle() {
                return this.title;
            }
        }

        /* JADX INFO: compiled from: EditRouteViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/navigator/gpx/editroute/EditRouteViewModel$UiDestination$DeleteRouteSuccessfullyDialog;", "Lcom/piaggio/bike/ui/navigator/gpx/editroute/EditRouteViewModel$UiDestination;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class DeleteRouteSuccessfullyDialog extends UiDestination {
            public static final DeleteRouteSuccessfullyDialog INSTANCE = new DeleteRouteSuccessfullyDialog();

            private DeleteRouteSuccessfullyDialog() {
                super(null);
            }
        }
    }
}
