package com.piaggio.bike.ui.navigator.gpx.importroute;

import android.graphics.Bitmap;
import android.net.Uri;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelKt;
import com.facebook.internal.ServerProtocol;
import com.here.sdk.core.Location;
import com.piaggio.bike.base.BaseViewModel;
import com.piaggio.bike.data.gpx.RouteManager;
import com.piaggio.bike.data.gpx.exception.EmptyRouteNameException;
import com.piaggio.bike.data.gpx.model.GpxParseResult;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import io.ticofab.androidgpxparser.parser.domain.WayPoint;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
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

/* JADX INFO: compiled from: ImportRouteViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0003%&'B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J.\u0010\u0016\u001a \u0012\u001c\u0012\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u00190\u00180\u00172\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0016\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00172\u0006\u0010\u001c\u001a\u00020 H\u0002J\u000e\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$J\u000e\u0010\u001c\u001a\u00020\"2\u0006\u0010\u001c\u001a\u00020\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/piaggio/bike/ui/navigator/gpx/importroute/ImportRouteViewModel;", "Lcom/piaggio/bike/base/BaseViewModel;", "routeManager", "Lcom/piaggio/bike/data/gpx/RouteManager;", "<init>", "(Lcom/piaggio/bike/data/gpx/RouteManager;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/piaggio/bike/ui/navigator/gpx/importroute/ImportRouteViewModel$UiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "_uiDestination", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/piaggio/bike/ui/navigator/gpx/importroute/ImportRouteViewModel$UiDestination;", "uiDestination", "Lkotlinx/coroutines/flow/SharedFlow;", "getUiDestination", "()Lkotlinx/coroutines/flow/SharedFlow;", "_action", "Lcom/piaggio/bike/ui/navigator/gpx/importroute/ImportRouteViewModel$UiAction;", "handleParseFileAction", "Lkotlinx/coroutines/flow/Flow;", "Lkotlin/Pair;", "", "Lio/ticofab/androidgpxparser/parser/domain/WayPoint;", "Lcom/here/sdk/core/Location;", "action", "Lcom/piaggio/bike/ui/navigator/gpx/importroute/ImportRouteViewModel$UiAction$ParseFile;", "handleSaveRouteAction", "Lcom/piaggio/bike/ui/navigator/gpx/importroute/ImportRouteViewModel$UiDestination$SaveSuccessfullyDialog;", "Lcom/piaggio/bike/ui/navigator/gpx/importroute/ImportRouteViewModel$UiAction$SaveRoute;", "onArgumentReceived", "", "gpxUri", "Landroid/net/Uri;", "UiState", "UiAction", "UiDestination", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ImportRouteViewModel extends BaseViewModel {
    private final MutableSharedFlow<UiAction> _action;
    private final MutableSharedFlow<UiDestination> _uiDestination;
    private final MutableStateFlow<UiState> _uiState;
    private final RouteManager routeManager;
    private final SharedFlow<UiDestination> uiDestination;
    private final StateFlow<UiState> uiState;

    @Inject
    public ImportRouteViewModel(RouteManager routeManager) {
        Intrinsics.checkNotNullParameter(routeManager, "routeManager");
        this.routeManager = routeManager;
        MutableStateFlow<UiState> MutableStateFlow = StateFlowKt.MutableStateFlow(new UiState(null, null, null, 0, 0L, false, 63, null));
        this._uiState = MutableStateFlow;
        this.uiState = FlowKt.asStateFlow(MutableStateFlow);
        MutableSharedFlow<UiDestination> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this._uiDestination = mutableSharedFlowMutableSharedFlow$default;
        this.uiDestination = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default);
        MutableSharedFlow<UiAction> mutableSharedFlowMutableSharedFlow$default2 = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this._action = mutableSharedFlowMutableSharedFlow$default2;
        final MutableSharedFlow<UiAction> mutableSharedFlow = mutableSharedFlowMutableSharedFlow$default2;
        ImportRouteViewModel importRouteViewModel = this;
        FlowKt.launchIn(FlowKt.onEach(new Flow<Object>() { // from class: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteViewModel$special$$inlined$filterIsInstance$1

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteViewModel$special$$inlined$filterIsInstance$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteViewModel$special$$inlined$filterIsInstance$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteViewModel$special$$inlined$filterIsInstance$1$2", f = "ImportRouteViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof ImportRouteViewModel.UiAction.OnMapReady) {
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
        }, new AnonymousClass1(null)), ViewModelKt.getViewModelScope(importRouteViewModel));
        final MutableSharedFlow<UiAction> mutableSharedFlow2 = mutableSharedFlowMutableSharedFlow$default2;
        FlowKt.launchIn(FlowKt.onEach(FlowKt.transformLatest(new Flow<Object>() { // from class: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteViewModel$special$$inlined$filterIsInstance$2

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteViewModel$special$$inlined$filterIsInstance$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteViewModel$special$$inlined$filterIsInstance$2$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteViewModel$special$$inlined$filterIsInstance$2$2", f = "ImportRouteViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof ImportRouteViewModel.UiAction.ParseFile) {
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
        }, new ImportRouteViewModel$special$$inlined$flatMapLatest$1(null, this)), new AnonymousClass3(null)), ViewModelKt.getViewModelScope(importRouteViewModel));
        final MutableSharedFlow<UiAction> mutableSharedFlow3 = mutableSharedFlowMutableSharedFlow$default2;
        FlowKt.launchIn(FlowKt.onEach(FlowKt.transformLatest(new Flow<Object>() { // from class: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteViewModel$special$$inlined$filterIsInstance$3

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteViewModel$special$$inlined$filterIsInstance$3$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteViewModel$special$$inlined$filterIsInstance$3$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteViewModel$special$$inlined$filterIsInstance$3$2", f = "ImportRouteViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof ImportRouteViewModel.UiAction.SaveRoute) {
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
        }, new ImportRouteViewModel$special$$inlined$flatMapLatest$2(null, this)), new AnonymousClass5(mutableSharedFlowMutableSharedFlow$default)), ViewModelKt.getViewModelScope(importRouteViewModel));
        final MutableSharedFlow<UiAction> mutableSharedFlow4 = mutableSharedFlowMutableSharedFlow$default2;
        FlowKt.launchIn(FlowKt.onEach(new Flow<Object>() { // from class: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteViewModel$special$$inlined$filterIsInstance$4

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteViewModel$special$$inlined$filterIsInstance$4$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteViewModel$special$$inlined$filterIsInstance$4$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteViewModel$special$$inlined$filterIsInstance$4$2", f = "ImportRouteViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof ImportRouteViewModel.UiAction.OnRouteCalculated) {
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
        }, new AnonymousClass6(null)), ViewModelKt.getViewModelScope(importRouteViewModel));
    }

    public final StateFlow<UiState> getUiState() {
        return this.uiState;
    }

    public final SharedFlow<UiDestination> getUiDestination() {
        return this.uiDestination;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: ImportRouteViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/piaggio/bike/ui/navigator/gpx/importroute/ImportRouteViewModel$UiAction$OnMapReady;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteViewModel$1", f = "ImportRouteViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<UiAction.OnMapReady, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ImportRouteViewModel.this.new AnonymousClass1(continuation);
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
                MutableStateFlow mutableStateFlow = ImportRouteViewModel.this._uiState;
                do {
                    value = mutableStateFlow.getValue();
                } while (!mutableStateFlow.compareAndSet(value, UiState.copy$default((UiState) value, null, null, null, 0, 0L, true, 31, null)));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteViewModel$3, reason: invalid class name */
    /* JADX INFO: compiled from: ImportRouteViewModel.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u001e\u0010\u0002\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "<destruct>", "Lkotlin/Pair;", "", "Lio/ticofab/androidgpxparser/parser/domain/WayPoint;", "Lcom/here/sdk/core/Location;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteViewModel$3", f = "ImportRouteViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass3 extends SuspendLambda implements Function2<Pair<? extends List<? extends WayPoint>, ? extends List<? extends Location>>, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = ImportRouteViewModel.this.new AnonymousClass3(continuation);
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
                MutableStateFlow mutableStateFlow = ImportRouteViewModel.this._uiState;
                do {
                    value = mutableStateFlow.getValue();
                } while (!mutableStateFlow.compareAndSet(value, UiState.copy$default((UiState) value, null, list, list2, 0, 0L, false, 57, null)));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteViewModel$5, reason: invalid class name */
    /* JADX INFO: compiled from: ImportRouteViewModel.kt */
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

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteViewModel$6, reason: invalid class name */
    /* JADX INFO: compiled from: ImportRouteViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "action", "Lcom/piaggio/bike/ui/navigator/gpx/importroute/ImportRouteViewModel$UiAction$OnRouteCalculated;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteViewModel$6", f = "ImportRouteViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass6 extends SuspendLambda implements Function2<UiAction.OnRouteCalculated, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass6(Continuation<? super AnonymousClass6> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass6 anonymousClass6 = ImportRouteViewModel.this.new AnonymousClass6(continuation);
            anonymousClass6.L$0 = obj;
            return anonymousClass6;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(UiAction.OnRouteCalculated onRouteCalculated, Continuation<? super Unit> continuation) {
            return ((AnonymousClass6) create(onRouteCalculated, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            UiAction.OnRouteCalculated onRouteCalculated = (UiAction.OnRouteCalculated) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                MutableStateFlow mutableStateFlow = ImportRouteViewModel.this._uiState;
                do {
                    value = mutableStateFlow.getValue();
                } while (!mutableStateFlow.compareAndSet(value, UiState.copy$default((UiState) value, null, null, null, onRouteCalculated.getDistance(), onRouteCalculated.getDuration(), false, 39, null)));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Flow<Pair<List<WayPoint>, List<Location>>> handleParseFileAction(UiAction.ParseFile action) {
        return BaseViewModel.catchFlow$default(this, FlowKt.flowOn(FlowKt.mapLatest(FlowKt.filterNotNull(FlowKt.flowOf(this._uiState.getValue().getUri())), new AnonymousClass2(null)), Dispatchers.getIO()), null, 1, null);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteViewModel$handleParseFileAction$2, reason: invalid class name */
    /* JADX INFO: compiled from: ImportRouteViewModel.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0006H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", "Lio/ticofab/androidgpxparser/parser/domain/WayPoint;", "Lcom/here/sdk/core/Location;", "uri", "Landroid/net/Uri;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteViewModel$handleParseFileAction$2", f = "ImportRouteViewModel.kt", i = {0}, l = {98}, m = "invokeSuspend", n = {"uri"}, nl = {99}, s = {"L$0"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<Uri, Continuation<? super Pair<? extends List<? extends WayPoint>, ? extends List<? extends Location>>>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = ImportRouteViewModel.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Uri uri, Continuation<? super Pair<? extends List<? extends WayPoint>, ? extends List<Location>>> continuation) {
            return ((AnonymousClass2) create(uri, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Uri uri, Continuation<? super Pair<? extends List<? extends WayPoint>, ? extends List<? extends Location>>> continuation) {
            return invoke2(uri, (Continuation<? super Pair<? extends List<? extends WayPoint>, ? extends List<Location>>>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Uri uri = (Uri) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.L$0 = SpillingKt.nullOutSpilledVariable(uri);
                this.label = 1;
                obj = ImportRouteViewModel.this.routeManager.parseGpxFile(uri, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            GpxParseResult gpxParseResult = (GpxParseResult) obj;
            return new Pair(gpxParseResult.getWaypoints(), gpxParseResult.getLocations());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Flow<UiDestination.SaveSuccessfullyDialog> handleSaveRouteAction(UiAction.SaveRoute action) {
        final Flow flowFlowOf = FlowKt.flowOf(new Pair(this._uiState.getValue(), action));
        return BaseViewModel.transformLoading$default(this, FlowKt.flowOn(new Flow<UiDestination.SaveSuccessfullyDialog>() { // from class: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteViewModel$handleSaveRouteAction$$inlined$map$1

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteViewModel$handleSaveRouteAction$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;
                final /* synthetic */ ImportRouteViewModel this$0;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteViewModel$handleSaveRouteAction$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteViewModel$handleSaveRouteAction$$inlined$map$1$2", f = "ImportRouteViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2}, l = {51, ParserConstants.LETTER, 50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$completion", ServerProtocol.DIALOG_PARAM_STATE, "action1", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1", "$i$a$-map-ImportRouteViewModel$handleSaveRouteAction$2", "value", "$completion", "value", "$this$map_u24lambda_u245", "$completion", ServerProtocol.DIALOG_PARAM_STATE, "action1", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1", "$i$a$-map-ImportRouteViewModel$handleSaveRouteAction$2", "value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {53, ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT, 49}, s = {"L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "L$7", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "L$7", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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

                public AnonymousClass2(FlowCollector flowCollector, ImportRouteViewModel importRouteViewModel) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = importRouteViewModel;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0018  */
                /* JADX WARN: Code restructure failed: missing block: B:32:0x019c, code lost:
                
                    if (r3.emit(r1, r11) == r2) goto L33;
                 */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(Object obj, Continuation continuation) throws EmptyRouteNameException {
                    AnonymousClass1 anonymousClass1;
                    AnonymousClass1 anonymousClass2;
                    ImportRouteViewModel.UiState uiState;
                    ImportRouteViewModel.UiAction.SaveRoute saveRoute;
                    Object obj2;
                    Object obj3;
                    FlowCollector flowCollector;
                    FlowCollector flowCollector2;
                    int i;
                    int i2;
                    AnonymousClass1 anonymousClass3;
                    int i3;
                    Object obj4;
                    FlowCollector flowCollector3;
                    Object obj5;
                    FlowCollector flowCollector4;
                    AnonymousClass1 anonymousClass4;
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
                    AnonymousClass1 anonymousClass5 = anonymousClass1;
                    Object obj6 = anonymousClass5.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i4 = anonymousClass5.label;
                    if (i4 != 0) {
                        if (i4 == 1) {
                            i2 = anonymousClass5.I$1;
                            int i5 = anonymousClass5.I$0;
                            saveRoute = (ImportRouteViewModel.UiAction.SaveRoute) anonymousClass5.L$7;
                            uiState = (ImportRouteViewModel.UiState) anonymousClass5.L$6;
                            anonymousClass2 = (Continuation) anonymousClass5.L$5;
                            FlowCollector flowCollector5 = (FlowCollector) anonymousClass5.L$4;
                            FlowCollector flowCollector6 = (FlowCollector) anonymousClass5.L$3;
                            obj3 = anonymousClass5.L$2;
                            AnonymousClass1 anonymousClass6 = (AnonymousClass1) anonymousClass5.L$1;
                            obj2 = anonymousClass5.L$0;
                            ResultKt.throwOnFailure(obj6);
                            i = i5;
                            anonymousClass3 = anonymousClass6;
                            flowCollector2 = flowCollector6;
                            flowCollector = flowCollector5;
                        } else if (i4 == 2) {
                            int i6 = anonymousClass5.I$1;
                            i3 = anonymousClass5.I$0;
                            flowCollector3 = (FlowCollector) anonymousClass5.L$4;
                            flowCollector4 = (FlowCollector) anonymousClass5.L$3;
                            obj5 = anonymousClass5.L$2;
                            anonymousClass4 = (AnonymousClass1) anonymousClass5.L$1;
                            obj4 = anonymousClass5.L$0;
                            ResultKt.throwOnFailure(obj6);
                            ImportRouteViewModel.UiDestination.SaveSuccessfullyDialog saveSuccessfullyDialog = ImportRouteViewModel.UiDestination.SaveSuccessfullyDialog.INSTANCE;
                            anonymousClass5.L$0 = SpillingKt.nullOutSpilledVariable(obj4);
                            anonymousClass5.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass4);
                            anonymousClass5.L$2 = SpillingKt.nullOutSpilledVariable(obj5);
                            anonymousClass5.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector4);
                            anonymousClass5.L$4 = null;
                            anonymousClass5.L$5 = null;
                            anonymousClass5.L$6 = null;
                            anonymousClass5.L$7 = null;
                            anonymousClass5.I$0 = i3;
                            anonymousClass5.label = 3;
                        } else {
                            if (i4 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            int i7 = anonymousClass5.I$0;
                            Object obj7 = anonymousClass5.L$2;
                            Object obj8 = anonymousClass5.L$0;
                            ResultKt.throwOnFailure(obj6);
                        }
                        return Unit.INSTANCE;
                    }
                    ResultKt.throwOnFailure(obj6);
                    FlowCollector flowCollector7 = this.$this_unsafeFlow;
                    anonymousClass2 = anonymousClass5;
                    Pair pair = (Pair) obj;
                    uiState = (ImportRouteViewModel.UiState) pair.component1();
                    saveRoute = (ImportRouteViewModel.UiAction.SaveRoute) pair.component2();
                    anonymousClass5.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                    anonymousClass5.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass5);
                    anonymousClass5.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                    anonymousClass5.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector7);
                    anonymousClass5.L$4 = flowCollector7;
                    anonymousClass5.L$5 = SpillingKt.nullOutSpilledVariable(anonymousClass2);
                    anonymousClass5.L$6 = uiState;
                    anonymousClass5.L$7 = saveRoute;
                    anonymousClass5.I$0 = 0;
                    anonymousClass5.I$1 = 0;
                    anonymousClass5.label = 1;
                    if (DelayKt.delay(250L, anonymousClass5) != coroutine_suspended) {
                        obj2 = obj;
                        obj3 = obj2;
                        flowCollector = flowCollector7;
                        flowCollector2 = flowCollector;
                        i = 0;
                        i2 = 0;
                        anonymousClass3 = anonymousClass5;
                    }
                    return coroutine_suspended;
                    if (saveRoute.getTitle().length() != 0) {
                        RouteManager routeManager = this.this$0.routeManager;
                        String title = saveRoute.getTitle();
                        List<WayPoint> wayPoints = uiState.getWayPoints();
                        int size = wayPoints != null ? wayPoints.size() : 0;
                        long duration = uiState.getDuration();
                        ImportRouteViewModel.UiState uiState2 = uiState;
                        int distance = uiState2.getDistance();
                        Object obj9 = anonymousClass2;
                        Bitmap thumbnail = saveRoute.getThumbnail();
                        Uri uri = uiState2.getUri();
                        Intrinsics.checkNotNull(uri);
                        anonymousClass5.L$0 = SpillingKt.nullOutSpilledVariable(obj2);
                        anonymousClass5.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass3);
                        anonymousClass5.L$2 = SpillingKt.nullOutSpilledVariable(obj3);
                        anonymousClass5.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector2);
                        anonymousClass5.L$4 = flowCollector;
                        anonymousClass5.L$5 = SpillingKt.nullOutSpilledVariable(obj9);
                        anonymousClass5.L$6 = SpillingKt.nullOutSpilledVariable(uiState2);
                        anonymousClass5.L$7 = SpillingKt.nullOutSpilledVariable(saveRoute);
                        anonymousClass5.I$0 = i;
                        anonymousClass5.I$1 = i2;
                        anonymousClass5.label = 2;
                        if (routeManager.insertRoute(title, size, duration, distance, thumbnail, uri, anonymousClass5) != coroutine_suspended) {
                            i3 = i;
                            obj4 = obj2;
                            flowCollector3 = flowCollector;
                            obj5 = obj3;
                            flowCollector4 = flowCollector2;
                            anonymousClass4 = anonymousClass3;
                            ImportRouteViewModel.UiDestination.SaveSuccessfullyDialog saveSuccessfullyDialog2 = ImportRouteViewModel.UiDestination.SaveSuccessfullyDialog.INSTANCE;
                            anonymousClass5.L$0 = SpillingKt.nullOutSpilledVariable(obj4);
                            anonymousClass5.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass4);
                            anonymousClass5.L$2 = SpillingKt.nullOutSpilledVariable(obj5);
                            anonymousClass5.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector4);
                            anonymousClass5.L$4 = null;
                            anonymousClass5.L$5 = null;
                            anonymousClass5.L$6 = null;
                            anonymousClass5.L$7 = null;
                            anonymousClass5.I$0 = i3;
                            anonymousClass5.label = 3;
                        }
                        return coroutine_suspended;
                    }
                    throw new EmptyRouteNameException();
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super ImportRouteViewModel.UiDestination.SaveSuccessfullyDialog> flowCollector, Continuation continuation) {
                Object objCollect = flowFlowOf.collect(new AnonymousClass2(flowCollector, this), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, Dispatchers.getIO()), null, 1, null);
    }

    public final void onArgumentReceived(Uri gpxUri) {
        Intrinsics.checkNotNullParameter(gpxUri, "gpxUri");
        this._uiState.setValue(new UiState(gpxUri, null, null, 0, 0L, false, 62, null));
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteViewModel$action$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ImportRouteViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteViewModel$action$1", f = "ImportRouteViewModel.kt", i = {}, l = {134}, m = "invokeSuspend", n = {}, nl = {135}, s = {}, v = 2)
    static final class C04911 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ UiAction $action;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04911(UiAction uiAction, Continuation<? super C04911> continuation) {
            super(2, continuation);
            this.$action = uiAction;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ImportRouteViewModel.this.new C04911(this.$action, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C04911) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (ImportRouteViewModel.this._action.emit(this.$action, this) == coroutine_suspended) {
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
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C04911(action, null), 2, null);
    }

    /* JADX INFO: compiled from: ImportRouteViewModel.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\nHÆ\u0003J\t\u0010\u001f\u001a\u00020\fHÆ\u0003J\t\u0010 \u001a\u00020\u000eHÆ\u0003JW\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0014\u0010\"\u001a\u00020\u000e2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010$\u001a\u00020\nHÖ\u0081\u0004J\n\u0010%\u001a\u00020&HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u001a¨\u0006'"}, d2 = {"Lcom/piaggio/bike/ui/navigator/gpx/importroute/ImportRouteViewModel$UiState;", "", "uri", "Landroid/net/Uri;", "wayPoints", "", "Lio/ticofab/androidgpxparser/parser/domain/WayPoint;", "trackPoints", "Lcom/here/sdk/core/Location;", "distance", "", TypedValues.TransitionType.S_DURATION, "", "isMapReady", "", "<init>", "(Landroid/net/Uri;Ljava/util/List;Ljava/util/List;IJZ)V", "getUri", "()Landroid/net/Uri;", "getWayPoints", "()Ljava/util/List;", "getTrackPoints", "getDistance", "()I", "getDuration", "()J", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UiState {
        private final int distance;
        private final long duration;
        private final boolean isMapReady;
        private final List<Location> trackPoints;
        private final Uri uri;
        private final List<WayPoint> wayPoints;

        public UiState() {
            this(null, null, null, 0, 0L, false, 63, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ UiState copy$default(UiState uiState, Uri uri, List list, List list2, int i, long j, boolean z, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                uri = uiState.uri;
            }
            if ((i2 & 2) != 0) {
                list = uiState.wayPoints;
            }
            if ((i2 & 4) != 0) {
                list2 = uiState.trackPoints;
            }
            if ((i2 & 8) != 0) {
                i = uiState.distance;
            }
            if ((i2 & 16) != 0) {
                j = uiState.duration;
            }
            if ((i2 & 32) != 0) {
                z = uiState.isMapReady;
            }
            boolean z2 = z;
            long j2 = j;
            return uiState.copy(uri, list, list2, i, j2, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Uri getUri() {
            return this.uri;
        }

        public final List<WayPoint> component2() {
            return this.wayPoints;
        }

        public final List<Location> component3() {
            return this.trackPoints;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getDistance() {
            return this.distance;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final long getDuration() {
            return this.duration;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getIsMapReady() {
            return this.isMapReady;
        }

        public final UiState copy(Uri uri, List<? extends WayPoint> wayPoints, List<Location> trackPoints, int distance, long duration, boolean isMapReady) {
            return new UiState(uri, wayPoints, trackPoints, distance, duration, isMapReady);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UiState)) {
                return false;
            }
            UiState uiState = (UiState) other;
            return Intrinsics.areEqual(this.uri, uiState.uri) && Intrinsics.areEqual(this.wayPoints, uiState.wayPoints) && Intrinsics.areEqual(this.trackPoints, uiState.trackPoints) && this.distance == uiState.distance && this.duration == uiState.duration && this.isMapReady == uiState.isMapReady;
        }

        public int hashCode() {
            Uri uri = this.uri;
            int iHashCode = (uri == null ? 0 : uri.hashCode()) * 31;
            List<WayPoint> list = this.wayPoints;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            List<Location> list2 = this.trackPoints;
            return ((((((iHashCode2 + (list2 != null ? list2.hashCode() : 0)) * 31) + Integer.hashCode(this.distance)) * 31) + Long.hashCode(this.duration)) * 31) + Boolean.hashCode(this.isMapReady);
        }

        public String toString() {
            return "UiState(uri=" + this.uri + ", wayPoints=" + this.wayPoints + ", trackPoints=" + this.trackPoints + ", distance=" + this.distance + ", duration=" + this.duration + ", isMapReady=" + this.isMapReady + Constants.CLOSER;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public UiState(Uri uri, List<? extends WayPoint> list, List<Location> list2, int i, long j, boolean z) {
            this.uri = uri;
            this.wayPoints = list;
            this.trackPoints = list2;
            this.distance = i;
            this.duration = j;
            this.isMapReady = z;
        }

        public /* synthetic */ UiState(Uri uri, List list, List list2, int i, long j, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : uri, (i2 & 2) != 0 ? null : list, (i2 & 4) != 0 ? null : list2, (i2 & 8) != 0 ? 0 : i, (i2 & 16) != 0 ? 0L : j, (i2 & 32) != 0 ? false : z);
        }

        public final Uri getUri() {
            return this.uri;
        }

        public final List<WayPoint> getWayPoints() {
            return this.wayPoints;
        }

        public final List<Location> getTrackPoints() {
            return this.trackPoints;
        }

        public final int getDistance() {
            return this.distance;
        }

        public final long getDuration() {
            return this.duration;
        }

        public final boolean isMapReady() {
            return this.isMapReady;
        }
    }

    /* JADX INFO: compiled from: ImportRouteViewModel.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/piaggio/bike/ui/navigator/gpx/importroute/ImportRouteViewModel$UiAction;", "", "<init>", "()V", "SaveRoute", "OnRouteCalculated", "OnMapReady", "ParseFile", "Lcom/piaggio/bike/ui/navigator/gpx/importroute/ImportRouteViewModel$UiAction$OnMapReady;", "Lcom/piaggio/bike/ui/navigator/gpx/importroute/ImportRouteViewModel$UiAction$OnRouteCalculated;", "Lcom/piaggio/bike/ui/navigator/gpx/importroute/ImportRouteViewModel$UiAction$ParseFile;", "Lcom/piaggio/bike/ui/navigator/gpx/importroute/ImportRouteViewModel$UiAction$SaveRoute;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class UiAction {
        public /* synthetic */ UiAction(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: ImportRouteViewModel.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/piaggio/bike/ui/navigator/gpx/importroute/ImportRouteViewModel$UiAction$SaveRoute;", "Lcom/piaggio/bike/ui/navigator/gpx/importroute/ImportRouteViewModel$UiAction;", "title", "", "thumbnail", "Landroid/graphics/Bitmap;", "<init>", "(Ljava/lang/String;Landroid/graphics/Bitmap;)V", "getTitle", "()Ljava/lang/String;", "getThumbnail", "()Landroid/graphics/Bitmap;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class SaveRoute extends UiAction {
            private final Bitmap thumbnail;
            private final String title;

            public static /* synthetic */ SaveRoute copy$default(SaveRoute saveRoute, String str, Bitmap bitmap, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = saveRoute.title;
                }
                if ((i & 2) != 0) {
                    bitmap = saveRoute.thumbnail;
                }
                return saveRoute.copy(str, bitmap);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final Bitmap getThumbnail() {
                return this.thumbnail;
            }

            public final SaveRoute copy(String title, Bitmap thumbnail) {
                Intrinsics.checkNotNullParameter(title, "title");
                return new SaveRoute(title, thumbnail);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof SaveRoute)) {
                    return false;
                }
                SaveRoute saveRoute = (SaveRoute) other;
                return Intrinsics.areEqual(this.title, saveRoute.title) && Intrinsics.areEqual(this.thumbnail, saveRoute.thumbnail);
            }

            public int hashCode() {
                int iHashCode = this.title.hashCode() * 31;
                Bitmap bitmap = this.thumbnail;
                return iHashCode + (bitmap == null ? 0 : bitmap.hashCode());
            }

            public String toString() {
                return "SaveRoute(title=" + this.title + ", thumbnail=" + this.thumbnail + Constants.CLOSER;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SaveRoute(String title, Bitmap bitmap) {
                super(null);
                Intrinsics.checkNotNullParameter(title, "title");
                this.title = title;
                this.thumbnail = bitmap;
            }

            public final Bitmap getThumbnail() {
                return this.thumbnail;
            }

            public final String getTitle() {
                return this.title;
            }
        }

        private UiAction() {
        }

        /* JADX INFO: compiled from: ImportRouteViewModel.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/piaggio/bike/ui/navigator/gpx/importroute/ImportRouteViewModel$UiAction$OnRouteCalculated;", "Lcom/piaggio/bike/ui/navigator/gpx/importroute/ImportRouteViewModel$UiAction;", TypedValues.TransitionType.S_DURATION, "", "distance", "", "<init>", "(JI)V", "getDuration", "()J", "getDistance", "()I", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class OnRouteCalculated extends UiAction {
            private final int distance;
            private final long duration;

            public static /* synthetic */ OnRouteCalculated copy$default(OnRouteCalculated onRouteCalculated, long j, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    j = onRouteCalculated.duration;
                }
                if ((i2 & 2) != 0) {
                    i = onRouteCalculated.distance;
                }
                return onRouteCalculated.copy(j, i);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final long getDuration() {
                return this.duration;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final int getDistance() {
                return this.distance;
            }

            public final OnRouteCalculated copy(long duration, int distance) {
                return new OnRouteCalculated(duration, distance);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof OnRouteCalculated)) {
                    return false;
                }
                OnRouteCalculated onRouteCalculated = (OnRouteCalculated) other;
                return this.duration == onRouteCalculated.duration && this.distance == onRouteCalculated.distance;
            }

            public int hashCode() {
                return (Long.hashCode(this.duration) * 31) + Integer.hashCode(this.distance);
            }

            public String toString() {
                return "OnRouteCalculated(duration=" + this.duration + ", distance=" + this.distance + Constants.CLOSER;
            }

            public OnRouteCalculated(long j, int i) {
                super(null);
                this.duration = j;
                this.distance = i;
            }

            public final long getDuration() {
                return this.duration;
            }

            public final int getDistance() {
                return this.distance;
            }
        }

        /* JADX INFO: compiled from: ImportRouteViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/navigator/gpx/importroute/ImportRouteViewModel$UiAction$OnMapReady;", "Lcom/piaggio/bike/ui/navigator/gpx/importroute/ImportRouteViewModel$UiAction;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class OnMapReady extends UiAction {
            public static final OnMapReady INSTANCE = new OnMapReady();

            private OnMapReady() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: ImportRouteViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/navigator/gpx/importroute/ImportRouteViewModel$UiAction$ParseFile;", "Lcom/piaggio/bike/ui/navigator/gpx/importroute/ImportRouteViewModel$UiAction;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class ParseFile extends UiAction {
            public static final ParseFile INSTANCE = new ParseFile();

            private ParseFile() {
                super(null);
            }
        }
    }

    /* JADX INFO: compiled from: ImportRouteViewModel.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/piaggio/bike/ui/navigator/gpx/importroute/ImportRouteViewModel$UiDestination;", "", "<init>", "()V", "SaveSuccessfullyDialog", "Lcom/piaggio/bike/ui/navigator/gpx/importroute/ImportRouteViewModel$UiDestination$SaveSuccessfullyDialog;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class UiDestination {
        public /* synthetic */ UiDestination(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: ImportRouteViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/navigator/gpx/importroute/ImportRouteViewModel$UiDestination$SaveSuccessfullyDialog;", "Lcom/piaggio/bike/ui/navigator/gpx/importroute/ImportRouteViewModel$UiDestination;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class SaveSuccessfullyDialog extends UiDestination {
            public static final SaveSuccessfullyDialog INSTANCE = new SaveSuccessfullyDialog();

            private SaveSuccessfullyDialog() {
                super(null);
            }
        }

        private UiDestination() {
        }
    }
}
