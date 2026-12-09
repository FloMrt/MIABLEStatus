package com.piaggio.bike.ui.navigator.common;

import androidx.lifecycle.ViewModelKt;
import com.piaggio.bike.base.BaseViewModel;
import com.piaggio.bike.base.IndicatorState;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.featureflag.NavigatorLicenseFeatureFlag;
import com.piaggio.bike.data.manager.NavigatorLicenseManager;
import com.piaggio.bike.data.model.Dealer;
import com.piaggio.bike.data.model.NavigatorLicense;
import com.piaggio.bike.data.remote.entity.exception.NavigatorLicenseNotFoundException;
import com.piaggio.bike.data.remote.entity.exception.NavigatorNotSupportedException;
import com.piaggio.bike.database.entities.User;
import com.piaggio.bike.ui.maps.dealerlocator.DealerLocatorActivity;
import com.piaggio.bike.ui.sos.model.SosEvent;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.channels.BufferOverflow;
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

/* JADX INFO: compiled from: NavigatorLicenseRedirectViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0003123B\u001b\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00130\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0016\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00130\u001e2\u0006\u0010\u001f\u001a\u00020\"H\u0002J\u0016\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00130\u001e2\u0006\u0010\u001f\u001a\u00020$H\u0002J\u001e\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00130\u001e2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0002J\u0010\u0010*\u001a\u00020+2\u0006\u0010\u001f\u001a\u00020,H\u0002J\u0016\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00130\u001e2\u0006\u0010&\u001a\u00020'H\u0002J\u000e\u0010.\u001a\u00020+2\u0006\u0010/\u001a\u000200J\u000e\u0010.\u001a\u00020+2\u0006\u0010(\u001a\u00020)J\u000e\u0010\u001f\u001a\u00020+2\u0006\u0010\u001f\u001a\u00020\u001bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0012X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015¨\u00064"}, d2 = {"Lcom/piaggio/bike/ui/navigator/common/NavigatorLicenseRedirectViewModel;", "Lcom/piaggio/bike/base/BaseViewModel;", "navigatorLicenseManager", "Lcom/piaggio/bike/data/manager/NavigatorLicenseManager;", "ioDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "<init>", "(Lcom/piaggio/bike/data/manager/NavigatorLicenseManager;Lkotlinx/coroutines/CoroutineDispatcher;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/piaggio/bike/ui/navigator/common/NavigatorLicenseRedirectViewModel$UiState;", "get_uiState", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "_uiDestination", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/piaggio/bike/ui/navigator/common/NavigatorLicenseRedirectViewModel$UiDestination;", "get_uiDestination", "()Lkotlinx/coroutines/flow/MutableSharedFlow;", "uiDestination", "Lkotlinx/coroutines/flow/SharedFlow;", "getUiDestination", "()Lkotlinx/coroutines/flow/SharedFlow;", "_action", "Lcom/piaggio/bike/ui/navigator/common/NavigatorLicenseRedirectViewModel$UiAction;", "get_action", "handleClickNavigatorWidgetAction", "Lkotlinx/coroutines/flow/Flow;", "action", "Lcom/piaggio/bike/ui/navigator/common/NavigatorLicenseRedirectViewModel$UiAction$ClickNavigatorWidget;", "handleClickDirection", "Lcom/piaggio/bike/ui/navigator/common/NavigatorLicenseRedirectViewModel$UiAction$ClickDirection;", "handleSosClickDirection", "Lcom/piaggio/bike/ui/navigator/common/NavigatorLicenseRedirectViewModel$UiAction$SosClickDirection;", "getNavigatorLicenseAndRedirectForSOS", "brand", "", "sosEvent", "Lcom/piaggio/bike/ui/sos/model/SosEvent;", "handleCheckNavigatorLicense", "", "Lcom/piaggio/bike/ui/navigator/common/NavigatorLicenseRedirectViewModel$UiAction$CheckNavigatorLicense;", "getNavigatorLicenseAndRedirect", "onArgumentReceived", DealerLocatorActivity.RESULT_EXTRA_DEALER, "Lcom/piaggio/bike/data/model/Dealer;", "UiState", "UiAction", "UiDestination", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NavigatorLicenseRedirectViewModel extends BaseViewModel {
    private final MutableSharedFlow<UiAction> _action;
    private final MutableSharedFlow<UiDestination> _uiDestination;
    private final MutableStateFlow<UiState> _uiState;
    private final CoroutineDispatcher ioDispatcher;
    private final NavigatorLicenseManager navigatorLicenseManager;
    private final SharedFlow<UiDestination> uiDestination;
    private final StateFlow<UiState> uiState;

    @Inject
    public NavigatorLicenseRedirectViewModel(NavigatorLicenseManager navigatorLicenseManager, CoroutineDispatcher ioDispatcher) {
        Intrinsics.checkNotNullParameter(navigatorLicenseManager, "navigatorLicenseManager");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        this.navigatorLicenseManager = navigatorLicenseManager;
        this.ioDispatcher = ioDispatcher;
        MutableStateFlow<UiState> MutableStateFlow = StateFlowKt.MutableStateFlow(new UiState(null, null, null, 7, null));
        this._uiState = MutableStateFlow;
        this.uiState = FlowKt.asStateFlow(MutableStateFlow);
        MutableSharedFlow<UiDestination> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 1, BufferOverflow.DROP_OLDEST, 1, null);
        this._uiDestination = mutableSharedFlowMutableSharedFlow$default;
        this.uiDestination = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default);
        MutableSharedFlow<UiAction> mutableSharedFlowMutableSharedFlow$default2 = SharedFlowKt.MutableSharedFlow$default(0, 1, BufferOverflow.DROP_OLDEST, 1, null);
        this._action = mutableSharedFlowMutableSharedFlow$default2;
        final MutableSharedFlow<UiAction> mutableSharedFlow = mutableSharedFlowMutableSharedFlow$default2;
        NavigatorLicenseRedirectViewModel navigatorLicenseRedirectViewModel = this;
        FlowKt.launchIn(FlowKt.onEach(FlowKt.transformLatest(new Flow<Object>() { // from class: com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectViewModel$special$$inlined$filterIsInstance$1

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectViewModel$special$$inlined$filterIsInstance$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectViewModel$special$$inlined$filterIsInstance$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectViewModel$special$$inlined$filterIsInstance$1$2", f = "NavigatorLicenseRedirectViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof NavigatorLicenseRedirectViewModel.UiAction.ClickNavigatorWidget) {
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
        }, new NavigatorLicenseRedirectViewModel$special$$inlined$flatMapLatest$1(null, this)), new AnonymousClass2(mutableSharedFlowMutableSharedFlow$default)), ViewModelKt.getViewModelScope(navigatorLicenseRedirectViewModel));
        final MutableSharedFlow<UiAction> mutableSharedFlow2 = mutableSharedFlowMutableSharedFlow$default2;
        FlowKt.launchIn(FlowKt.onEach(FlowKt.transformLatest(new Flow<Object>() { // from class: com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectViewModel$special$$inlined$filterIsInstance$2

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectViewModel$special$$inlined$filterIsInstance$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectViewModel$special$$inlined$filterIsInstance$2$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectViewModel$special$$inlined$filterIsInstance$2$2", f = "NavigatorLicenseRedirectViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof NavigatorLicenseRedirectViewModel.UiAction.ClickDirection) {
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
        }, new NavigatorLicenseRedirectViewModel$special$$inlined$flatMapLatest$2(null, this)), new AnonymousClass4(mutableSharedFlowMutableSharedFlow$default)), ViewModelKt.getViewModelScope(navigatorLicenseRedirectViewModel));
        final MutableSharedFlow<UiAction> mutableSharedFlow3 = mutableSharedFlowMutableSharedFlow$default2;
        FlowKt.launchIn(FlowKt.onEach(FlowKt.transformLatest(new Flow<Object>() { // from class: com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectViewModel$special$$inlined$filterIsInstance$3

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectViewModel$special$$inlined$filterIsInstance$3$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectViewModel$special$$inlined$filterIsInstance$3$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectViewModel$special$$inlined$filterIsInstance$3$2", f = "NavigatorLicenseRedirectViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof NavigatorLicenseRedirectViewModel.UiAction.SosClickDirection) {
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
        }, new NavigatorLicenseRedirectViewModel$special$$inlined$flatMapLatest$3(null, this)), new AnonymousClass6(mutableSharedFlowMutableSharedFlow$default)), ViewModelKt.getViewModelScope(navigatorLicenseRedirectViewModel));
        final MutableSharedFlow<UiAction> mutableSharedFlow4 = mutableSharedFlowMutableSharedFlow$default2;
        FlowKt.launchIn(FlowKt.onEach(new Flow<Object>() { // from class: com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectViewModel$special$$inlined$filterIsInstance$4

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectViewModel$special$$inlined$filterIsInstance$4$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectViewModel$special$$inlined$filterIsInstance$4$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectViewModel$special$$inlined$filterIsInstance$4$2", f = "NavigatorLicenseRedirectViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof NavigatorLicenseRedirectViewModel.UiAction.CheckNavigatorLicense) {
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
        }, new AnonymousClass7(null)), ViewModelKt.getViewModelScope(navigatorLicenseRedirectViewModel));
    }

    protected final MutableStateFlow<UiState> get_uiState() {
        return this._uiState;
    }

    public final StateFlow<UiState> getUiState() {
        return this.uiState;
    }

    protected final MutableSharedFlow<UiDestination> get_uiDestination() {
        return this._uiDestination;
    }

    public final SharedFlow<UiDestination> getUiDestination() {
        return this.uiDestination;
    }

    protected final MutableSharedFlow<UiAction> get_action() {
        return this._action;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectViewModel$2, reason: invalid class name */
    /* JADX INFO: compiled from: NavigatorLicenseRedirectViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass2 extends AdaptedFunctionReference implements Function2<UiDestination, Continuation<? super Unit>, Object>, SuspendFunction {
        AnonymousClass2(Object obj) {
            super(2, obj, MutableSharedFlow.class, "tryEmit", "tryEmit(Ljava/lang/Object;)Z", 12);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(UiDestination uiDestination, Continuation<? super Unit> continuation) {
            return NavigatorLicenseRedirectViewModel._init_$tryEmit((MutableSharedFlow) this.receiver, uiDestination, continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object _init_$tryEmit(MutableSharedFlow mutableSharedFlow, UiDestination uiDestination, Continuation continuation) {
        mutableSharedFlow.tryEmit(uiDestination);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectViewModel$4, reason: invalid class name */
    /* JADX INFO: compiled from: NavigatorLicenseRedirectViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass4 extends AdaptedFunctionReference implements Function2<UiDestination, Continuation<? super Unit>, Object>, SuspendFunction {
        AnonymousClass4(Object obj) {
            super(2, obj, MutableSharedFlow.class, "tryEmit", "tryEmit(Ljava/lang/Object;)Z", 12);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(UiDestination uiDestination, Continuation<? super Unit> continuation) {
            return NavigatorLicenseRedirectViewModel._init_$tryEmit$0((MutableSharedFlow) this.receiver, uiDestination, continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object _init_$tryEmit$0(MutableSharedFlow mutableSharedFlow, UiDestination uiDestination, Continuation continuation) {
        mutableSharedFlow.tryEmit(uiDestination);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectViewModel$6, reason: invalid class name */
    /* JADX INFO: compiled from: NavigatorLicenseRedirectViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass6 extends AdaptedFunctionReference implements Function2<UiDestination, Continuation<? super Unit>, Object>, SuspendFunction {
        AnonymousClass6(Object obj) {
            super(2, obj, MutableSharedFlow.class, "tryEmit", "tryEmit(Ljava/lang/Object;)Z", 12);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(UiDestination uiDestination, Continuation<? super Unit> continuation) {
            return NavigatorLicenseRedirectViewModel._init_$tryEmit$1((MutableSharedFlow) this.receiver, uiDestination, continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object _init_$tryEmit$1(MutableSharedFlow mutableSharedFlow, UiDestination uiDestination, Continuation continuation) {
        mutableSharedFlow.tryEmit(uiDestination);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectViewModel$7, reason: invalid class name */
    /* JADX INFO: compiled from: NavigatorLicenseRedirectViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/piaggio/bike/ui/navigator/common/NavigatorLicenseRedirectViewModel$UiAction$CheckNavigatorLicense;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectViewModel$7", f = "NavigatorLicenseRedirectViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass7 extends SuspendLambda implements Function2<UiAction.CheckNavigatorLicense, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass7(Continuation<? super AnonymousClass7> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass7 anonymousClass7 = NavigatorLicenseRedirectViewModel.this.new AnonymousClass7(continuation);
            anonymousClass7.L$0 = obj;
            return anonymousClass7;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(UiAction.CheckNavigatorLicense checkNavigatorLicense, Continuation<? super Unit> continuation) {
            return ((AnonymousClass7) create(checkNavigatorLicense, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            UiAction.CheckNavigatorLicense checkNavigatorLicense = (UiAction.CheckNavigatorLicense) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                NavigatorLicenseRedirectViewModel.this.handleCheckNavigatorLicense(checkNavigatorLicense);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Flow<UiDestination> handleClickNavigatorWidgetAction(UiAction.ClickNavigatorWidget action) {
        if (!NavigatorLicenseFeatureFlag.INSTANCE.getInstance().isEnabled()) {
            return FlowKt.emptyFlow();
        }
        if (!NavigatorLicenseFeatureFlag.INSTANCE.getInstance().isDashboardSupported()) {
            get_indicatorEvent().tryEmit(new IndicatorState.Error(new NavigatorNotSupportedException()));
            return FlowKt.emptyFlow();
        }
        return getNavigatorLicenseAndRedirect(action.getBrand());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Flow<UiDestination> handleClickDirection(UiAction.ClickDirection action) {
        Dealer dealer = this._uiState.getValue().getDealer();
        if (dealer == null) {
            return FlowKt.emptyFlow();
        }
        if (!NavigatorLicenseFeatureFlag.INSTANCE.getInstance().isEnabled() || !NavigatorLicenseFeatureFlag.INSTANCE.getInstance().isDashboardSupported()) {
            return FlowKt.flowOf(new UiDestination.GoogleMap(dealer));
        }
        return getNavigatorLicenseAndRedirect(action.getBrand());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Flow<UiDestination> handleSosClickDirection(UiAction.SosClickDirection action) {
        SosEvent sosEvent = this._uiState.getValue().getSosEvent();
        if (sosEvent == null) {
            return FlowKt.emptyFlow();
        }
        if (!NavigatorLicenseFeatureFlag.INSTANCE.getInstance().isEnabled() || !NavigatorLicenseFeatureFlag.INSTANCE.getInstance().isDashboardSupported()) {
            return FlowKt.flowOf(new UiDestination.SosGoogleMap(sosEvent));
        }
        return getNavigatorLicenseAndRedirectForSOS(action.getBrand(), sosEvent);
    }

    private final Flow<UiDestination> getNavigatorLicenseAndRedirectForSOS(String brand, final SosEvent sosEvent) {
        String id;
        User currentUser = DataManager.INSTANCE.getCurrentUser();
        if (currentUser == null || (id = currentUser.getId()) == null) {
            return FlowKt.emptyFlow();
        }
        String vid = NavigatorLicenseFeatureFlag.INSTANCE.getInstance().getVid();
        if (vid == null) {
            return FlowKt.emptyFlow();
        }
        final Flow<NavigatorLicense> navigatorLicense = this.navigatorLicenseManager.getNavigatorLicense(vid, id, brand);
        return transformLoading(FlowKt.flowOn(new Flow<UiDestination>() { // from class: com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectViewModel$getNavigatorLicenseAndRedirectForSOS$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super NavigatorLicenseRedirectViewModel.UiDestination> flowCollector, Continuation continuation) {
                Object objCollect = navigatorLicense.collect(new AnonymousClass2(flowCollector, sosEvent, this), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectViewModel$getNavigatorLicenseAndRedirectForSOS$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ SosEvent $sosEvent$inlined;
                final /* synthetic */ FlowCollector $this_unsafeFlow;
                final /* synthetic */ NavigatorLicenseRedirectViewModel this$0;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectViewModel$getNavigatorLicenseAndRedirectForSOS$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectViewModel$getNavigatorLicenseAndRedirectForSOS$$inlined$map$1$2", f = "NavigatorLicenseRedirectViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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

                public AnonymousClass2(FlowCollector flowCollector, SosEvent sosEvent, NavigatorLicenseRedirectViewModel navigatorLicenseRedirectViewModel) {
                    this.$this_unsafeFlow = flowCollector;
                    this.$sosEvent$inlined = sosEvent;
                    this.this$0 = navigatorLicenseRedirectViewModel;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    NavigatorLicenseRedirectViewModel.UiDestination sosGoogleMap;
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
                        NavigatorLicense navigatorLicense = (NavigatorLicense) obj;
                        if (navigatorLicense.isNotFound() || navigatorLicense.isExpired() || navigatorLicense.isExpiredSoon()) {
                            sosGoogleMap = new NavigatorLicenseRedirectViewModel.UiDestination.SosGoogleMap(this.$sosEvent$inlined);
                        } else {
                            sosGoogleMap = new NavigatorLicenseRedirectViewModel.UiDestination.NavigatorScreen(this.this$0.get_uiState().getValue().getDealer(), this.this$0.get_uiState().getValue().getSosEvent());
                        }
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(sosGoogleMap, anonymousClass1) == coroutine_suspended) {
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
        }, this.ioDispatcher), new C04852(sosEvent, this, null));
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectViewModel$getNavigatorLicenseAndRedirectForSOS$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NavigatorLicenseRedirectViewModel.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/piaggio/bike/ui/navigator/common/NavigatorLicenseRedirectViewModel$UiDestination;", "throwable", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectViewModel$getNavigatorLicenseAndRedirectForSOS$2", f = "NavigatorLicenseRedirectViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C04852 extends SuspendLambda implements Function3<FlowCollector<? super UiDestination>, Throwable, Continuation<? super Unit>, Object> {
        final /* synthetic */ SosEvent $sosEvent;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ NavigatorLicenseRedirectViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04852(SosEvent sosEvent, NavigatorLicenseRedirectViewModel navigatorLicenseRedirectViewModel, Continuation<? super C04852> continuation) {
            super(3, continuation);
            this.$sosEvent = sosEvent;
            this.this$0 = navigatorLicenseRedirectViewModel;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector<? super UiDestination> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            C04852 c04852 = new C04852(this.$sosEvent, this.this$0, continuation);
            c04852.L$0 = th;
            return c04852.invokeSuspend(Unit.INSTANCE);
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
            if (!(th instanceof NavigatorLicenseNotFoundException)) {
                Boxing.boxBoolean(this.this$0.get_indicatorEvent().tryEmit(new IndicatorState.Error(th)));
            } else {
                new UiDestination.SosGoogleMap(this.$sosEvent);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleCheckNavigatorLicense(UiAction.CheckNavigatorLicense action) {
        UiState value;
        UiState value2;
        String id;
        UiState value3;
        if (!NavigatorLicenseFeatureFlag.INSTANCE.getInstance().isEnabled() || !NavigatorLicenseFeatureFlag.INSTANCE.getInstance().isDashboardSupported()) {
            MutableStateFlow<UiState> mutableStateFlow = this._uiState;
            do {
                value = mutableStateFlow.getValue();
            } while (!mutableStateFlow.compareAndSet(value, UiState.copy$default(value, null, null, null, 6, null)));
            return;
        }
        User currentUser = DataManager.INSTANCE.getCurrentUser();
        if (currentUser == null || (id = currentUser.getId()) == null) {
            MutableStateFlow<UiState> mutableStateFlow2 = this._uiState;
            do {
                value2 = mutableStateFlow2.getValue();
            } while (!mutableStateFlow2.compareAndSet(value2, UiState.copy$default(value2, null, null, null, 6, null)));
            return;
        }
        String vid = NavigatorLicenseFeatureFlag.INSTANCE.getInstance().getVid();
        if (vid == null) {
            MutableStateFlow<UiState> mutableStateFlow3 = this._uiState;
            do {
                value3 = mutableStateFlow3.getValue();
            } while (!mutableStateFlow3.compareAndSet(value3, UiState.copy$default(value3, null, null, null, 6, null)));
        } else {
            final Flow<NavigatorLicense> navigatorLicense = this.navigatorLicenseManager.getNavigatorLicense(vid, id, action.getBrand());
            transformLoading(FlowKt.flowOn(new Flow<Unit>() { // from class: com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectViewModel$handleCheckNavigatorLicense$$inlined$map$1
                @Override // kotlinx.coroutines.flow.Flow
                public Object collect(FlowCollector<? super Unit> flowCollector, Continuation continuation) {
                    Object objCollect = navigatorLicense.collect(new AnonymousClass2(flowCollector, this), continuation);
                    return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectViewModel$handleCheckNavigatorLicense$$inlined$map$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: Emitters.kt */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                public static final class AnonymousClass2<T> implements FlowCollector {
                    final /* synthetic */ FlowCollector $this_unsafeFlow;
                    final /* synthetic */ NavigatorLicenseRedirectViewModel this$0;

                    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectViewModel$handleCheckNavigatorLicense$$inlined$map$1$2$1, reason: invalid class name */
                    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectViewModel$handleCheckNavigatorLicense$$inlined$map$1$2", f = "NavigatorLicenseRedirectViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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

                    public AnonymousClass2(FlowCollector flowCollector, NavigatorLicenseRedirectViewModel navigatorLicenseRedirectViewModel) {
                        this.$this_unsafeFlow = flowCollector;
                        this.this$0 = navigatorLicenseRedirectViewModel;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        AnonymousClass1 anonymousClass1;
                        NavigatorLicenseRedirectViewModel.UiState value;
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
                            NavigatorLicense navigatorLicense = (NavigatorLicense) obj;
                            MutableStateFlow<NavigatorLicenseRedirectViewModel.UiState> mutableStateFlow = this.this$0.get_uiState();
                            do {
                                value = mutableStateFlow.getValue();
                            } while (!mutableStateFlow.compareAndSet(value, NavigatorLicenseRedirectViewModel.UiState.copy$default(value, navigatorLicense, null, null, 6, null)));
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
            }, this.ioDispatcher), new AnonymousClass3(null));
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectViewModel$handleCheckNavigatorLicense$3, reason: invalid class name */
    /* JADX INFO: compiled from: NavigatorLicenseRedirectViewModel.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "throwable", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectViewModel$handleCheckNavigatorLicense$3", f = "NavigatorLicenseRedirectViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass3 extends SuspendLambda implements Function3<FlowCollector<? super Unit>, Throwable, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector<? super Unit> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            AnonymousClass3 anonymousClass3 = NavigatorLicenseRedirectViewModel.this.new AnonymousClass3(continuation);
            anonymousClass3.L$0 = th;
            return anonymousClass3.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            UiState value;
            Throwable th = (Throwable) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Timber.INSTANCE.e(th);
            MutableStateFlow<UiState> mutableStateFlow = NavigatorLicenseRedirectViewModel.this.get_uiState();
            do {
                value = mutableStateFlow.getValue();
            } while (!mutableStateFlow.compareAndSet(value, UiState.copy$default(value, null, null, null, 6, null)));
            return Unit.INSTANCE;
        }
    }

    private final Flow<UiDestination> getNavigatorLicenseAndRedirect(String brand) {
        String id;
        User currentUser = DataManager.INSTANCE.getCurrentUser();
        if (currentUser == null || (id = currentUser.getId()) == null) {
            return FlowKt.emptyFlow();
        }
        String vid = NavigatorLicenseFeatureFlag.INSTANCE.getInstance().getVid();
        if (vid == null) {
            return FlowKt.emptyFlow();
        }
        final Flow<NavigatorLicense> navigatorLicense = this.navigatorLicenseManager.getNavigatorLicense(vid, id, brand);
        return transformLoading(FlowKt.flowOn(new Flow<UiDestination>() { // from class: com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectViewModel$getNavigatorLicenseAndRedirect$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super NavigatorLicenseRedirectViewModel.UiDestination> flowCollector, Continuation continuation) {
                Object objCollect = navigatorLicense.collect(new AnonymousClass2(flowCollector, this), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectViewModel$getNavigatorLicenseAndRedirect$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;
                final /* synthetic */ NavigatorLicenseRedirectViewModel this$0;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectViewModel$getNavigatorLicenseAndRedirect$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectViewModel$getNavigatorLicenseAndRedirect$$inlined$map$1$2", f = "NavigatorLicenseRedirectViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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

                public AnonymousClass2(FlowCollector flowCollector, NavigatorLicenseRedirectViewModel navigatorLicenseRedirectViewModel) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = navigatorLicenseRedirectViewModel;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    NavigatorLicenseRedirectViewModel.UiDestination warningDialog;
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
                        NavigatorLicense navigatorLicense = (NavigatorLicense) obj;
                        if (navigatorLicense.isNotFound()) {
                            warningDialog = NavigatorLicenseRedirectViewModel.UiDestination.NavigatorLicenseDetail.INSTANCE;
                        } else if (navigatorLicense.isExpired() || navigatorLicense.isExpiredSoon()) {
                            warningDialog = new NavigatorLicenseRedirectViewModel.UiDestination.WarningDialog(navigatorLicense, this.this$0.get_uiState().getValue().getDealer(), this.this$0.get_uiState().getValue().getSosEvent());
                        } else {
                            warningDialog = new NavigatorLicenseRedirectViewModel.UiDestination.NavigatorScreen(this.this$0.get_uiState().getValue().getDealer(), this.this$0.get_uiState().getValue().getSosEvent());
                        }
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(warningDialog, anonymousClass1) == coroutine_suspended) {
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
        }, this.ioDispatcher), new C04842(null));
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectViewModel$getNavigatorLicenseAndRedirect$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NavigatorLicenseRedirectViewModel.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/piaggio/bike/ui/navigator/common/NavigatorLicenseRedirectViewModel$UiDestination;", "throwable", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.common.NavigatorLicenseRedirectViewModel$getNavigatorLicenseAndRedirect$2", f = "NavigatorLicenseRedirectViewModel.kt", i = {0, 0}, l = {210}, m = "invokeSuspend", n = {"$this$transformLoading", "throwable"}, nl = {212}, s = {"L$0", "L$1"}, v = 2)
    static final class C04842 extends SuspendLambda implements Function3<FlowCollector<? super UiDestination>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        C04842(Continuation<? super C04842> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector<? super UiDestination> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            C04842 c04842 = NavigatorLicenseRedirectViewModel.this.new C04842(continuation);
            c04842.L$0 = flowCollector;
            c04842.L$1 = th;
            return c04842.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Throwable th = (Throwable) this.L$1;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Timber.INSTANCE.e(th);
                if (!(th instanceof NavigatorLicenseNotFoundException)) {
                    Boxing.boxBoolean(NavigatorLicenseRedirectViewModel.this.get_indicatorEvent().tryEmit(new IndicatorState.Error(th)));
                } else {
                    this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(th);
                    this.label = 1;
                    if (flowCollector.emit(UiDestination.NavigatorLicenseDetail.INSTANCE, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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

    public final void onArgumentReceived(Dealer dealer) {
        Intrinsics.checkNotNullParameter(dealer, "dealer");
        MutableStateFlow<UiState> mutableStateFlow = this._uiState;
        while (true) {
            UiState value = mutableStateFlow.getValue();
            Dealer dealer2 = dealer;
            if (mutableStateFlow.compareAndSet(value, UiState.copy$default(value, null, dealer2, null, 5, null))) {
                return;
            } else {
                dealer = dealer2;
            }
        }
    }

    public final void onArgumentReceived(SosEvent sosEvent) {
        Intrinsics.checkNotNullParameter(sosEvent, "sosEvent");
        MutableStateFlow<UiState> mutableStateFlow = this._uiState;
        while (true) {
            UiState value = mutableStateFlow.getValue();
            SosEvent sosEvent2 = sosEvent;
            if (mutableStateFlow.compareAndSet(value, UiState.copy$default(value, null, null, sosEvent2, 3, null))) {
                return;
            } else {
                sosEvent = sosEvent2;
            }
        }
    }

    public final void action(UiAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this._action.tryEmit(action);
    }

    /* JADX INFO: compiled from: NavigatorLicenseRedirectViewModel.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/piaggio/bike/ui/navigator/common/NavigatorLicenseRedirectViewModel$UiState;", "", "navigatorLicense", "Lcom/piaggio/bike/data/model/NavigatorLicense;", DealerLocatorActivity.RESULT_EXTRA_DEALER, "Lcom/piaggio/bike/data/model/Dealer;", "sosEvent", "Lcom/piaggio/bike/ui/sos/model/SosEvent;", "<init>", "(Lcom/piaggio/bike/data/model/NavigatorLicense;Lcom/piaggio/bike/data/model/Dealer;Lcom/piaggio/bike/ui/sos/model/SosEvent;)V", "getNavigatorLicense", "()Lcom/piaggio/bike/data/model/NavigatorLicense;", "getDealer", "()Lcom/piaggio/bike/data/model/Dealer;", "getSosEvent", "()Lcom/piaggio/bike/ui/sos/model/SosEvent;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UiState {
        private final Dealer dealer;
        private final NavigatorLicense navigatorLicense;
        private final SosEvent sosEvent;

        public UiState() {
            this(null, null, null, 7, null);
        }

        public static /* synthetic */ UiState copy$default(UiState uiState, NavigatorLicense navigatorLicense, Dealer dealer, SosEvent sosEvent, int i, Object obj) {
            if ((i & 1) != 0) {
                navigatorLicense = uiState.navigatorLicense;
            }
            if ((i & 2) != 0) {
                dealer = uiState.dealer;
            }
            if ((i & 4) != 0) {
                sosEvent = uiState.sosEvent;
            }
            return uiState.copy(navigatorLicense, dealer, sosEvent);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final NavigatorLicense getNavigatorLicense() {
            return this.navigatorLicense;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Dealer getDealer() {
            return this.dealer;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final SosEvent getSosEvent() {
            return this.sosEvent;
        }

        public final UiState copy(NavigatorLicense navigatorLicense, Dealer dealer, SosEvent sosEvent) {
            return new UiState(navigatorLicense, dealer, sosEvent);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UiState)) {
                return false;
            }
            UiState uiState = (UiState) other;
            return Intrinsics.areEqual(this.navigatorLicense, uiState.navigatorLicense) && Intrinsics.areEqual(this.dealer, uiState.dealer) && Intrinsics.areEqual(this.sosEvent, uiState.sosEvent);
        }

        public int hashCode() {
            NavigatorLicense navigatorLicense = this.navigatorLicense;
            int iHashCode = (navigatorLicense == null ? 0 : navigatorLicense.hashCode()) * 31;
            Dealer dealer = this.dealer;
            int iHashCode2 = (iHashCode + (dealer == null ? 0 : dealer.hashCode())) * 31;
            SosEvent sosEvent = this.sosEvent;
            return iHashCode2 + (sosEvent != null ? sosEvent.hashCode() : 0);
        }

        public String toString() {
            return "UiState(navigatorLicense=" + this.navigatorLicense + ", dealer=" + this.dealer + ", sosEvent=" + this.sosEvent + Constants.CLOSER;
        }

        public UiState(NavigatorLicense navigatorLicense, Dealer dealer, SosEvent sosEvent) {
            this.navigatorLicense = navigatorLicense;
            this.dealer = dealer;
            this.sosEvent = sosEvent;
        }

        public /* synthetic */ UiState(NavigatorLicense navigatorLicense, Dealer dealer, SosEvent sosEvent, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : navigatorLicense, (i & 2) != 0 ? null : dealer, (i & 4) != 0 ? null : sosEvent);
        }

        public final NavigatorLicense getNavigatorLicense() {
            return this.navigatorLicense;
        }

        public final Dealer getDealer() {
            return this.dealer;
        }

        public final SosEvent getSosEvent() {
            return this.sosEvent;
        }
    }

    /* JADX INFO: compiled from: NavigatorLicenseRedirectViewModel.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/piaggio/bike/ui/navigator/common/NavigatorLicenseRedirectViewModel$UiAction;", "", "<init>", "()V", "ClickNavigatorWidget", "ClickDirection", "SosClickDirection", "CheckNavigatorLicense", "Lcom/piaggio/bike/ui/navigator/common/NavigatorLicenseRedirectViewModel$UiAction$CheckNavigatorLicense;", "Lcom/piaggio/bike/ui/navigator/common/NavigatorLicenseRedirectViewModel$UiAction$ClickDirection;", "Lcom/piaggio/bike/ui/navigator/common/NavigatorLicenseRedirectViewModel$UiAction$ClickNavigatorWidget;", "Lcom/piaggio/bike/ui/navigator/common/NavigatorLicenseRedirectViewModel$UiAction$SosClickDirection;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class UiAction {
        public /* synthetic */ UiAction(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: NavigatorLicenseRedirectViewModel.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/ui/navigator/common/NavigatorLicenseRedirectViewModel$UiAction$ClickNavigatorWidget;", "Lcom/piaggio/bike/ui/navigator/common/NavigatorLicenseRedirectViewModel$UiAction;", "brand", "", "<init>", "(Ljava/lang/String;)V", "getBrand", "()Ljava/lang/String;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class ClickNavigatorWidget extends UiAction {
            private final String brand;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ClickNavigatorWidget(String brand) {
                super(null);
                Intrinsics.checkNotNullParameter(brand, "brand");
                this.brand = brand;
            }

            public final String getBrand() {
                return this.brand;
            }
        }

        private UiAction() {
        }

        /* JADX INFO: compiled from: NavigatorLicenseRedirectViewModel.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/ui/navigator/common/NavigatorLicenseRedirectViewModel$UiAction$ClickDirection;", "Lcom/piaggio/bike/ui/navigator/common/NavigatorLicenseRedirectViewModel$UiAction;", "brand", "", "<init>", "(Ljava/lang/String;)V", "getBrand", "()Ljava/lang/String;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class ClickDirection extends UiAction {
            private final String brand;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ClickDirection(String brand) {
                super(null);
                Intrinsics.checkNotNullParameter(brand, "brand");
                this.brand = brand;
            }

            public final String getBrand() {
                return this.brand;
            }
        }

        /* JADX INFO: compiled from: NavigatorLicenseRedirectViewModel.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/ui/navigator/common/NavigatorLicenseRedirectViewModel$UiAction$SosClickDirection;", "Lcom/piaggio/bike/ui/navigator/common/NavigatorLicenseRedirectViewModel$UiAction;", "brand", "", "<init>", "(Ljava/lang/String;)V", "getBrand", "()Ljava/lang/String;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class SosClickDirection extends UiAction {
            private final String brand;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SosClickDirection(String brand) {
                super(null);
                Intrinsics.checkNotNullParameter(brand, "brand");
                this.brand = brand;
            }

            public final String getBrand() {
                return this.brand;
            }
        }

        /* JADX INFO: compiled from: NavigatorLicenseRedirectViewModel.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/ui/navigator/common/NavigatorLicenseRedirectViewModel$UiAction$CheckNavigatorLicense;", "Lcom/piaggio/bike/ui/navigator/common/NavigatorLicenseRedirectViewModel$UiAction;", "brand", "", "<init>", "(Ljava/lang/String;)V", "getBrand", "()Ljava/lang/String;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class CheckNavigatorLicense extends UiAction {
            private final String brand;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public CheckNavigatorLicense(String brand) {
                super(null);
                Intrinsics.checkNotNullParameter(brand, "brand");
                this.brand = brand;
            }

            public final String getBrand() {
                return this.brand;
            }
        }
    }

    /* JADX INFO: compiled from: NavigatorLicenseRedirectViewModel.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/piaggio/bike/ui/navigator/common/NavigatorLicenseRedirectViewModel$UiDestination;", "", "<init>", "()V", "NavigatorLicenseDetail", "NavigatorScreen", "GoogleMap", "SosGoogleMap", "WarningDialog", "Lcom/piaggio/bike/ui/navigator/common/NavigatorLicenseRedirectViewModel$UiDestination$GoogleMap;", "Lcom/piaggio/bike/ui/navigator/common/NavigatorLicenseRedirectViewModel$UiDestination$NavigatorLicenseDetail;", "Lcom/piaggio/bike/ui/navigator/common/NavigatorLicenseRedirectViewModel$UiDestination$NavigatorScreen;", "Lcom/piaggio/bike/ui/navigator/common/NavigatorLicenseRedirectViewModel$UiDestination$SosGoogleMap;", "Lcom/piaggio/bike/ui/navigator/common/NavigatorLicenseRedirectViewModel$UiDestination$WarningDialog;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class UiDestination {
        public /* synthetic */ UiDestination(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: NavigatorLicenseRedirectViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/navigator/common/NavigatorLicenseRedirectViewModel$UiDestination$NavigatorLicenseDetail;", "Lcom/piaggio/bike/ui/navigator/common/NavigatorLicenseRedirectViewModel$UiDestination;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class NavigatorLicenseDetail extends UiDestination {
            public static final NavigatorLicenseDetail INSTANCE = new NavigatorLicenseDetail();

            private NavigatorLicenseDetail() {
                super(null);
            }
        }

        private UiDestination() {
        }

        /* JADX INFO: compiled from: NavigatorLicenseRedirectViewModel.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/piaggio/bike/ui/navigator/common/NavigatorLicenseRedirectViewModel$UiDestination$NavigatorScreen;", "Lcom/piaggio/bike/ui/navigator/common/NavigatorLicenseRedirectViewModel$UiDestination;", DealerLocatorActivity.RESULT_EXTRA_DEALER, "Lcom/piaggio/bike/data/model/Dealer;", "sosEvent", "Lcom/piaggio/bike/ui/sos/model/SosEvent;", "<init>", "(Lcom/piaggio/bike/data/model/Dealer;Lcom/piaggio/bike/ui/sos/model/SosEvent;)V", "getDealer", "()Lcom/piaggio/bike/data/model/Dealer;", "getSosEvent", "()Lcom/piaggio/bike/ui/sos/model/SosEvent;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class NavigatorScreen extends UiDestination {
            private final Dealer dealer;
            private final SosEvent sosEvent;

            /* JADX WARN: Multi-variable type inference failed */
            public NavigatorScreen() {
                this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
            }

            public NavigatorScreen(Dealer dealer, SosEvent sosEvent) {
                super(null);
                this.dealer = dealer;
                this.sosEvent = sosEvent;
            }

            public /* synthetic */ NavigatorScreen(Dealer dealer, SosEvent sosEvent, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : dealer, (i & 2) != 0 ? null : sosEvent);
            }

            public final Dealer getDealer() {
                return this.dealer;
            }

            public final SosEvent getSosEvent() {
                return this.sosEvent;
            }
        }

        /* JADX INFO: compiled from: NavigatorLicenseRedirectViewModel.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/ui/navigator/common/NavigatorLicenseRedirectViewModel$UiDestination$GoogleMap;", "Lcom/piaggio/bike/ui/navigator/common/NavigatorLicenseRedirectViewModel$UiDestination;", DealerLocatorActivity.RESULT_EXTRA_DEALER, "Lcom/piaggio/bike/data/model/Dealer;", "<init>", "(Lcom/piaggio/bike/data/model/Dealer;)V", "getDealer", "()Lcom/piaggio/bike/data/model/Dealer;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class GoogleMap extends UiDestination {
            private final Dealer dealer;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public GoogleMap(Dealer dealer) {
                super(null);
                Intrinsics.checkNotNullParameter(dealer, "dealer");
                this.dealer = dealer;
            }

            public final Dealer getDealer() {
                return this.dealer;
            }
        }

        /* JADX INFO: compiled from: NavigatorLicenseRedirectViewModel.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/ui/navigator/common/NavigatorLicenseRedirectViewModel$UiDestination$SosGoogleMap;", "Lcom/piaggio/bike/ui/navigator/common/NavigatorLicenseRedirectViewModel$UiDestination;", "sosEvent", "Lcom/piaggio/bike/ui/sos/model/SosEvent;", "<init>", "(Lcom/piaggio/bike/ui/sos/model/SosEvent;)V", "getSosEvent", "()Lcom/piaggio/bike/ui/sos/model/SosEvent;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class SosGoogleMap extends UiDestination {
            private final SosEvent sosEvent;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SosGoogleMap(SosEvent sosEvent) {
                super(null);
                Intrinsics.checkNotNullParameter(sosEvent, "sosEvent");
                this.sosEvent = sosEvent;
            }

            public final SosEvent getSosEvent() {
                return this.sosEvent;
            }
        }

        /* JADX INFO: compiled from: NavigatorLicenseRedirectViewModel.kt */
        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/piaggio/bike/ui/navigator/common/NavigatorLicenseRedirectViewModel$UiDestination$WarningDialog;", "Lcom/piaggio/bike/ui/navigator/common/NavigatorLicenseRedirectViewModel$UiDestination;", "navigatorLicense", "Lcom/piaggio/bike/data/model/NavigatorLicense;", DealerLocatorActivity.RESULT_EXTRA_DEALER, "Lcom/piaggio/bike/data/model/Dealer;", "sosEvent", "Lcom/piaggio/bike/ui/sos/model/SosEvent;", "<init>", "(Lcom/piaggio/bike/data/model/NavigatorLicense;Lcom/piaggio/bike/data/model/Dealer;Lcom/piaggio/bike/ui/sos/model/SosEvent;)V", "getNavigatorLicense", "()Lcom/piaggio/bike/data/model/NavigatorLicense;", "getDealer", "()Lcom/piaggio/bike/data/model/Dealer;", "getSosEvent", "()Lcom/piaggio/bike/ui/sos/model/SosEvent;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class WarningDialog extends UiDestination {
            private final Dealer dealer;
            private final NavigatorLicense navigatorLicense;
            private final SosEvent sosEvent;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public WarningDialog(NavigatorLicense navigatorLicense, Dealer dealer, SosEvent sosEvent) {
                super(null);
                Intrinsics.checkNotNullParameter(navigatorLicense, "navigatorLicense");
                this.navigatorLicense = navigatorLicense;
                this.dealer = dealer;
                this.sosEvent = sosEvent;
            }

            public /* synthetic */ WarningDialog(NavigatorLicense navigatorLicense, Dealer dealer, SosEvent sosEvent, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(navigatorLicense, (i & 2) != 0 ? null : dealer, (i & 4) != 0 ? null : sosEvent);
            }

            public final NavigatorLicense getNavigatorLicense() {
                return this.navigatorLicense;
            }

            public final Dealer getDealer() {
                return this.dealer;
            }

            public final SosEvent getSosEvent() {
                return this.sosEvent;
            }
        }
    }
}
