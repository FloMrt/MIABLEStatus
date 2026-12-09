package com.piaggio.bike.ui.navigator.purchase;

import androidx.lifecycle.ViewModelKt;
import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.Purchase;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.piaggio.bike.base.BaseViewModel;
import com.piaggio.bike.base.IndicatorState;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.featureflag.NavigatorLicenseFeatureFlag;
import com.piaggio.bike.data.manager.NavigatorLicenseManager;
import com.piaggio.bike.data.model.NavigatorLicense;
import com.piaggio.bike.data.remote.entity.exception.NavigatorNotSupportedException;
import com.piaggio.bike.database.entities.User;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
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
import kotlin.jvm.functions.Function3;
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

/* JADX INFO: compiled from: NavigatorPurchaseViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001:\u0006234567B\u001b\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0018\u001a\u00020\u0019H\u0002J\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0016\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u001b2\u0006\u0010\u001d\u001a\u00020!H\u0002J\u0016\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u001b2\u0006\u0010\u001d\u001a\u00020$H\u0002J\u0018\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010&0\u001b2\u0006\u0010\u001d\u001a\u00020'H\u0002J\u0016\u0010(\u001a\b\u0012\u0004\u0012\u00020#0\u001b2\u0006\u0010\u001d\u001a\u00020)H\u0002J\u0016\u0010*\u001a\b\u0012\u0004\u0012\u00020#0\u001b2\u0006\u0010+\u001a\u00020,H\u0002J:\u0010-\u001a\b\u0012\u0004\u0012\u00020#0\u001b2\u0006\u0010.\u001a\u00020,2\b\u0010+\u001a\u0004\u0018\u00010,2\u0006\u0010/\u001a\u00020,2\b\u00100\u001a\u0004\u0018\u00010,2\u0006\u00101\u001a\u00020&H\u0002J\u000e\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel;", "Lcom/piaggio/bike/base/BaseViewModel;", "navigatorLicenseManager", "Lcom/piaggio/bike/data/manager/NavigatorLicenseManager;", "ioDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "<init>", "(Lcom/piaggio/bike/data/manager/NavigatorLicenseManager;Lkotlinx/coroutines/CoroutineDispatcher;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$UiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "_uiDestination", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$UiDestination;", "uiDestination", "Lkotlinx/coroutines/flow/SharedFlow;", "getUiDestination", "()Lkotlinx/coroutines/flow/SharedFlow;", "actionSharedFlow", "Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$UiAction;", "observeNavigatorLicense", "", "handleGetNavigatorLicenseAction", "Lkotlinx/coroutines/flow/Flow;", "Lcom/piaggio/bike/data/model/NavigatorLicense;", "action", "Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$UiAction$GetNavigatorLicense;", "handleClickPaymentAction", "", "Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$UiAction$ClickPayment;", "handlePurchaseCompletedAction", "Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$ScreenState$SuccessfulPayment;", "Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$UiAction$PurchaseCompleted;", "handlePurchaseFailedAction", "Lcom/android/billingclient/api/Purchase;", "Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$UiAction$PurchaseFailed;", "handleCreateLicenseAction", "Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$UiAction$CreateLicense;", "createLicense", "brand", "", "renewLicense", "licenseId", "productId", "packageName", FirebaseAnalytics.Event.PURCHASE, "UiState", "UiAction", "UiDestination", "ScreenState", "RenewNavigatorLicenseFailedException", "EmptyProductException", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NavigatorPurchaseViewModel extends BaseViewModel {
    private final MutableSharedFlow<UiDestination> _uiDestination;
    private final MutableStateFlow<UiState> _uiState;
    private final MutableSharedFlow<UiAction> actionSharedFlow;
    private final CoroutineDispatcher ioDispatcher;
    private final NavigatorLicenseManager navigatorLicenseManager;
    private final SharedFlow<UiDestination> uiDestination;
    private final StateFlow<UiState> uiState;

    /* JADX INFO: compiled from: NavigatorPurchaseViewModel.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$EmptyProductException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class EmptyProductException extends Exception {
    }

    /* JADX INFO: compiled from: NavigatorPurchaseViewModel.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$RenewNavigatorLicenseFailedException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RenewNavigatorLicenseFailedException extends Exception {
    }

    @Inject
    public NavigatorPurchaseViewModel(NavigatorLicenseManager navigatorLicenseManager, CoroutineDispatcher ioDispatcher) {
        Intrinsics.checkNotNullParameter(navigatorLicenseManager, "navigatorLicenseManager");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        this.navigatorLicenseManager = navigatorLicenseManager;
        this.ioDispatcher = ioDispatcher;
        MutableStateFlow<UiState> MutableStateFlow = StateFlowKt.MutableStateFlow(new UiState(null, null, null, null, 15, null));
        this._uiState = MutableStateFlow;
        this.uiState = FlowKt.asStateFlow(MutableStateFlow);
        MutableSharedFlow<UiDestination> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 1, BufferOverflow.DROP_OLDEST, 1, null);
        this._uiDestination = mutableSharedFlowMutableSharedFlow$default;
        this.uiDestination = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default);
        MutableSharedFlow<UiAction> mutableSharedFlowMutableSharedFlow$default2 = SharedFlowKt.MutableSharedFlow$default(0, 1, BufferOverflow.DROP_OLDEST, 1, null);
        this.actionSharedFlow = mutableSharedFlowMutableSharedFlow$default2;
        observeNavigatorLicense();
        final MutableSharedFlow<UiAction> mutableSharedFlow = mutableSharedFlowMutableSharedFlow$default2;
        NavigatorPurchaseViewModel navigatorPurchaseViewModel = this;
        FlowKt.launchIn(FlowKt.transformLatest(new Flow<Object>() { // from class: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseViewModel$special$$inlined$filterIsInstance$1

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseViewModel$special$$inlined$filterIsInstance$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseViewModel$special$$inlined$filterIsInstance$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseViewModel$special$$inlined$filterIsInstance$1$2", f = "NavigatorPurchaseViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof NavigatorPurchaseViewModel.UiAction.GetNavigatorLicense) {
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
        }, new NavigatorPurchaseViewModel$special$$inlined$flatMapLatest$1(null, this)), ViewModelKt.getViewModelScope(navigatorPurchaseViewModel));
        final MutableSharedFlow<UiAction> mutableSharedFlow2 = mutableSharedFlowMutableSharedFlow$default2;
        final Flow<Object> flow = new Flow<Object>() { // from class: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseViewModel$special$$inlined$filterIsInstance$2

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseViewModel$special$$inlined$filterIsInstance$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseViewModel$special$$inlined$filterIsInstance$2$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseViewModel$special$$inlined$filterIsInstance$2$2", f = "NavigatorPurchaseViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof NavigatorPurchaseViewModel.UiAction.SetProductDetail) {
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
        };
        FlowKt.launchIn(new Flow<Object>() { // from class: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseViewModel$special$$inlined$map$1

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseViewModel$special$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;
                final /* synthetic */ NavigatorPurchaseViewModel this$0;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseViewModel$special$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseViewModel$special$$inlined$map$1$2", f = "NavigatorPurchaseViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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

                public AnonymousClass2(FlowCollector flowCollector, NavigatorPurchaseViewModel navigatorPurchaseViewModel) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = navigatorPurchaseViewModel;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                /* JADX WARN: Multi-variable type inference failed */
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
                    Object value;
                    Object objBoxBoolean;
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
                        NavigatorPurchaseViewModel.UiAction.SetProductDetail setProductDetail = (NavigatorPurchaseViewModel.UiAction.SetProductDetail) obj;
                        if (setProductDetail.getProductDetails() != null) {
                            MutableStateFlow mutableStateFlow = this.this$0._uiState;
                            do {
                                value = mutableStateFlow.getValue();
                            } while (!mutableStateFlow.compareAndSet(value, NavigatorPurchaseViewModel.UiState.copy$default((NavigatorPurchaseViewModel.UiState) value, null, null, setProductDetail.getProductDetails(), setProductDetail.getIncompletePurchase(), 3, null)));
                            objBoxBoolean = Unit.INSTANCE;
                        } else {
                            objBoxBoolean = Boxing.boxBoolean(this.this$0.get_indicatorEvent().tryEmit(new IndicatorState.Error(new NavigatorPurchaseViewModel.EmptyProductException())));
                        }
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(objBoxBoolean, anonymousClass1) == coroutine_suspended) {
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
            public Object collect(FlowCollector<? super Object> flowCollector, Continuation continuation) {
                Object objCollect = flow.collect(new AnonymousClass2(flowCollector, this), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, ViewModelKt.getViewModelScope(navigatorPurchaseViewModel));
        final MutableSharedFlow<UiAction> mutableSharedFlow3 = mutableSharedFlowMutableSharedFlow$default2;
        FlowKt.launchIn(FlowKt.onEach(FlowKt.transformLatest(new Flow<Object>() { // from class: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseViewModel$special$$inlined$filterIsInstance$3

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseViewModel$special$$inlined$filterIsInstance$3$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseViewModel$special$$inlined$filterIsInstance$3$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseViewModel$special$$inlined$filterIsInstance$3$2", f = "NavigatorPurchaseViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof NavigatorPurchaseViewModel.UiAction.ClickPayment) {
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
        }, new NavigatorPurchaseViewModel$special$$inlined$flatMapLatest$2(null, this)), new AnonymousClass4(null)), ViewModelKt.getViewModelScope(navigatorPurchaseViewModel));
        final MutableSharedFlow<UiAction> mutableSharedFlow4 = mutableSharedFlowMutableSharedFlow$default2;
        FlowKt.launchIn(FlowKt.onEach(FlowKt.transformLatest(new Flow<Object>() { // from class: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseViewModel$special$$inlined$filterIsInstance$4

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseViewModel$special$$inlined$filterIsInstance$4$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseViewModel$special$$inlined$filterIsInstance$4$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseViewModel$special$$inlined$filterIsInstance$4$2", f = "NavigatorPurchaseViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof NavigatorPurchaseViewModel.UiAction.PurchaseCompleted) {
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
        }, new NavigatorPurchaseViewModel$special$$inlined$flatMapLatest$3(null, this)), new AnonymousClass6(null)), ViewModelKt.getViewModelScope(navigatorPurchaseViewModel));
        final MutableSharedFlow<UiAction> mutableSharedFlow5 = mutableSharedFlowMutableSharedFlow$default2;
        FlowKt.launchIn(FlowKt.onEach(FlowKt.transformLatest(new Flow<Object>() { // from class: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseViewModel$special$$inlined$filterIsInstance$5

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseViewModel$special$$inlined$filterIsInstance$5$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseViewModel$special$$inlined$filterIsInstance$5$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseViewModel$special$$inlined$filterIsInstance$5$2", f = "NavigatorPurchaseViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof NavigatorPurchaseViewModel.UiAction.PurchaseFailed) {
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
        }, new NavigatorPurchaseViewModel$special$$inlined$flatMapLatest$4(null, this)), new AnonymousClass8(null)), ViewModelKt.getViewModelScope(navigatorPurchaseViewModel));
        final MutableSharedFlow<UiAction> mutableSharedFlow6 = mutableSharedFlowMutableSharedFlow$default2;
        FlowKt.launchIn(FlowKt.onEach(FlowKt.transformLatest(new Flow<Object>() { // from class: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseViewModel$special$$inlined$filterIsInstance$6
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Object> flowCollector, Continuation continuation) {
                Object objCollect = mutableSharedFlow6.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseViewModel$special$$inlined$filterIsInstance$6$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseViewModel$special$$inlined$filterIsInstance$6$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseViewModel$special$$inlined$filterIsInstance$6$2", f = "NavigatorPurchaseViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof NavigatorPurchaseViewModel.UiAction.CreateLicense) {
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
        }, new NavigatorPurchaseViewModel$special$$inlined$flatMapLatest$5(null, this)), new AnonymousClass10(null)), ViewModelKt.getViewModelScope(navigatorPurchaseViewModel));
    }

    public final StateFlow<UiState> getUiState() {
        return this.uiState;
    }

    public final SharedFlow<UiDestination> getUiDestination() {
        return this.uiDestination;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseViewModel$4, reason: invalid class name */
    /* JADX INFO: compiled from: NavigatorPurchaseViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseViewModel$4", f = "NavigatorPurchaseViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass4 extends SuspendLambda implements Function2<Object, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass4 anonymousClass4 = NavigatorPurchaseViewModel.this.new AnonymousClass4(continuation);
            anonymousClass4.L$0 = obj;
            return anonymousClass4;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(obj, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object obj2 = this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (obj2 instanceof UiDestination) {
                NavigatorPurchaseViewModel.this._uiDestination.tryEmit(obj2);
            } else if (obj2 instanceof ScreenState.SuccessfulPayment) {
                NavigatorPurchaseViewModel.this._uiState.setValue(UiState.copy$default((UiState) NavigatorPurchaseViewModel.this._uiState.getValue(), (ScreenState) obj2, null, null, null, 14, null));
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseViewModel$6, reason: invalid class name */
    /* JADX INFO: compiled from: NavigatorPurchaseViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "screenState", "Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$ScreenState$SuccessfulPayment;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseViewModel$6", f = "NavigatorPurchaseViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass6 extends SuspendLambda implements Function2<ScreenState.SuccessfulPayment, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass6(Continuation<? super AnonymousClass6> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass6 anonymousClass6 = NavigatorPurchaseViewModel.this.new AnonymousClass6(continuation);
            anonymousClass6.L$0 = obj;
            return anonymousClass6;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ScreenState.SuccessfulPayment successfulPayment, Continuation<? super Unit> continuation) {
            return ((AnonymousClass6) create(successfulPayment, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            ScreenState.SuccessfulPayment successfulPayment = (ScreenState.SuccessfulPayment) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                MutableStateFlow mutableStateFlow = NavigatorPurchaseViewModel.this._uiState;
                do {
                    value = mutableStateFlow.getValue();
                } while (!mutableStateFlow.compareAndSet(value, UiState.copy$default((UiState) value, successfulPayment, null, null, null, 14, null)));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseViewModel$8, reason: invalid class name */
    /* JADX INFO: compiled from: NavigatorPurchaseViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "incompletePurchase", "Lcom/android/billingclient/api/Purchase;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseViewModel$8", f = "NavigatorPurchaseViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass8 extends SuspendLambda implements Function2<Purchase, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass8(Continuation<? super AnonymousClass8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass8 anonymousClass8 = NavigatorPurchaseViewModel.this.new AnonymousClass8(continuation);
            anonymousClass8.L$0 = obj;
            return anonymousClass8;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Purchase purchase, Continuation<? super Unit> continuation) {
            return ((AnonymousClass8) create(purchase, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            Purchase purchase = (Purchase) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                MutableStateFlow mutableStateFlow = NavigatorPurchaseViewModel.this._uiState;
                do {
                    value = mutableStateFlow.getValue();
                } while (!mutableStateFlow.compareAndSet(value, UiState.copy$default((UiState) value, null, null, null, purchase, 7, null)));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseViewModel$10, reason: invalid class name */
    /* JADX INFO: compiled from: NavigatorPurchaseViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "screenState", "Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$ScreenState$SuccessfulPayment;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseViewModel$10", f = "NavigatorPurchaseViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass10 extends SuspendLambda implements Function2<ScreenState.SuccessfulPayment, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass10(Continuation<? super AnonymousClass10> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass10 anonymousClass10 = NavigatorPurchaseViewModel.this.new AnonymousClass10(continuation);
            anonymousClass10.L$0 = obj;
            return anonymousClass10;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ScreenState.SuccessfulPayment successfulPayment, Continuation<? super Unit> continuation) {
            return ((AnonymousClass10) create(successfulPayment, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            ScreenState.SuccessfulPayment successfulPayment = (ScreenState.SuccessfulPayment) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                MutableStateFlow mutableStateFlow = NavigatorPurchaseViewModel.this._uiState;
                do {
                    value = mutableStateFlow.getValue();
                } while (!mutableStateFlow.compareAndSet(value, UiState.copy$default((UiState) value, successfulPayment, null, null, null, 14, null)));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final void observeNavigatorLicense() {
        String vid = NavigatorLicenseFeatureFlag.INSTANCE.getInstance().getVid();
        if (vid == null) {
            return;
        }
        FlowKt.launchIn(FlowKt.onEach(this.navigatorLicenseManager.getNavigatorLicenseObserver(vid), new AnonymousClass1(null)), ViewModelKt.getViewModelScope(this));
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseViewModel$observeNavigatorLicense$1, reason: invalid class name */
    /* JADX INFO: compiled from: NavigatorPurchaseViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "navigatorLicense", "Lcom/piaggio/bike/data/model/NavigatorLicense;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseViewModel$observeNavigatorLicense$1", f = "NavigatorPurchaseViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<NavigatorLicense, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = NavigatorPurchaseViewModel.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(NavigatorLicense navigatorLicense, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(navigatorLicense, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            NavigatorLicense navigatorLicense = (NavigatorLicense) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                NavigatorPurchaseViewModel.this._uiState.setValue(UiState.copy$default((UiState) NavigatorPurchaseViewModel.this._uiState.getValue(), null, navigatorLicense, null, null, 13, null));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Flow<NavigatorLicense> handleGetNavigatorLicenseAction(UiAction.GetNavigatorLicense action) {
        if (!NavigatorLicenseFeatureFlag.INSTANCE.getInstance().isEnabled()) {
            return FlowKt.emptyFlow();
        }
        if (!NavigatorLicenseFeatureFlag.INSTANCE.getInstance().isDashboardSupported()) {
            get_indicatorEvent().tryEmit(new IndicatorState.Error(new NavigatorNotSupportedException()));
            return FlowKt.emptyFlow();
        }
        return BaseViewModel.transformLoading$default(this, FlowKt.flowOn(FlowKt.transformLatest(FlowKt.filterNotNull(FlowKt.flowOf(action.getBrand())), new NavigatorPurchaseViewModel$handleGetNavigatorLicenseAction$$inlined$flatMapLatest$1(null, this)), this.ioDispatcher), null, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Flow<Object> handleClickPaymentAction(UiAction.ClickPayment action) {
        final Flow flowFlowOf = FlowKt.flowOf(new Pair(this._uiState.getValue(), action.getBrand()));
        return FlowKt.transformLatest(new Flow<Pair<? extends UiState, ? extends String>>() { // from class: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseViewModel$handleClickPaymentAction$$inlined$filter$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Pair<? extends NavigatorPurchaseViewModel.UiState, ? extends String>> flowCollector, Continuation continuation) {
                Object objCollect = flowFlowOf.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseViewModel$handleClickPaymentAction$$inlined$filter$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseViewModel$handleClickPaymentAction$$inlined$filter$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseViewModel$handleClickPaymentAction$$inlined$filter$1$2", f = "NavigatorPurchaseViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        NavigatorPurchaseViewModel.UiState uiState = (NavigatorPurchaseViewModel.UiState) pair.component1();
                        String str = (String) pair.component2();
                        if (uiState.getProductDetails() != null && str != null) {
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
        }, new NavigatorPurchaseViewModel$handleClickPaymentAction$$inlined$flatMapLatest$1(null, this, action));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Flow<ScreenState.SuccessfulPayment> handlePurchaseCompletedAction(UiAction.PurchaseCompleted action) {
        return FlowKt.transformLatest(FlowKt.flowOf(new Pair(this._uiState.getValue(), action)), new NavigatorPurchaseViewModel$handlePurchaseCompletedAction$$inlined$flatMapLatest$1(null, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Flow<Purchase> handlePurchaseFailedAction(UiAction.PurchaseFailed action) {
        return FlowKt.flowOf(action.getPurchase());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Flow<ScreenState.SuccessfulPayment> handleCreateLicenseAction(UiAction.CreateLicense action) {
        return FlowKt.transformLatest(FlowKt.filterNotNull(FlowKt.flowOf(action.getBrand())), new NavigatorPurchaseViewModel$handleCreateLicenseAction$$inlined$flatMapLatest$1(null, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Flow<ScreenState.SuccessfulPayment> createLicense(String brand) {
        String id;
        String modelId;
        User currentUser = DataManager.INSTANCE.getCurrentUser();
        if (currentUser == null || (id = currentUser.getId()) == null) {
            return FlowKt.emptyFlow();
        }
        String vid = NavigatorLicenseFeatureFlag.INSTANCE.getInstance().getVid();
        if (vid != null && (modelId = NavigatorLicenseFeatureFlag.INSTANCE.getInstance().getModelId()) != null) {
            final Flow<Unit> flowCreateNavigatorLicense = this.navigatorLicenseManager.createNavigatorLicense(id, brand, vid, System.currentTimeMillis() / ((long) 1000), modelId);
            return BaseViewModel.transformLoading$default(this, FlowKt.flowOn(new Flow<ScreenState.SuccessfulPayment>() { // from class: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseViewModel$createLicense$$inlined$map$1
                @Override // kotlinx.coroutines.flow.Flow
                public Object collect(FlowCollector<? super NavigatorPurchaseViewModel.ScreenState.SuccessfulPayment> flowCollector, Continuation continuation) {
                    Object objCollect = flowCreateNavigatorLicense.collect(new AnonymousClass2(flowCollector), continuation);
                    return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseViewModel$createLicense$$inlined$map$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: Emitters.kt */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                public static final class AnonymousClass2<T> implements FlowCollector {
                    final /* synthetic */ FlowCollector $this_unsafeFlow;

                    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseViewModel$createLicense$$inlined$map$1$2$1, reason: invalid class name */
                    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseViewModel$createLicense$$inlined$map$1$2", f = "NavigatorPurchaseViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        int i2 = 1;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj2);
                            FlowCollector flowCollector = this.$this_unsafeFlow;
                            NavigatorPurchaseViewModel.ScreenState.SuccessfulPayment successfulPayment = new NavigatorPurchaseViewModel.ScreenState.SuccessfulPayment(null, i2, 0 == true ? 1 : 0);
                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                            anonymousClass1.I$0 = 0;
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(successfulPayment, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            int i3 = anonymousClass1.I$0;
                            Object obj3 = anonymousClass1.L$2;
                            Object obj4 = anonymousClass1.L$0;
                            ResultKt.throwOnFailure(obj2);
                        }
                        return Unit.INSTANCE;
                    }
                }
            }, this.ioDispatcher), null, 1, null);
        }
        return FlowKt.emptyFlow();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Flow<ScreenState.SuccessfulPayment> renewLicense(String licenseId, String brand, String productId, String packageName, final Purchase purchase) {
        String id;
        if (brand == null) {
            return FlowKt.emptyFlow();
        }
        User currentUser = DataManager.INSTANCE.getCurrentUser();
        if (currentUser == null || (id = currentUser.getId()) == null) {
            return FlowKt.emptyFlow();
        }
        String vid = NavigatorLicenseFeatureFlag.INSTANCE.getInstance().getVid();
        if (vid == null) {
            return FlowKt.emptyFlow();
        }
        String purchaseToken = purchase.getPurchaseToken();
        Intrinsics.checkNotNullExpressionValue(purchaseToken, "getPurchaseToken(...)");
        NavigatorLicenseManager navigatorLicenseManager = this.navigatorLicenseManager;
        Intrinsics.checkNotNull(packageName);
        final Flow<Unit> flowRenewNavigatorLicense = navigatorLicenseManager.renewNavigatorLicense(id, licenseId, brand, vid, packageName, productId, purchaseToken);
        return transformLoading(FlowKt.flowOn(new Flow<ScreenState.SuccessfulPayment>() { // from class: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseViewModel$renewLicense$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super NavigatorPurchaseViewModel.ScreenState.SuccessfulPayment> flowCollector, Continuation continuation) {
                Object objCollect = flowRenewNavigatorLicense.collect(new AnonymousClass2(flowCollector, purchase), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseViewModel$renewLicense$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ Purchase $purchase$inlined;
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseViewModel$renewLicense$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseViewModel$renewLicense$$inlined$map$1$2", f = "NavigatorPurchaseViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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

                public AnonymousClass2(FlowCollector flowCollector, Purchase purchase) {
                    this.$this_unsafeFlow = flowCollector;
                    this.$purchase$inlined = purchase;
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
                        NavigatorPurchaseViewModel.ScreenState.SuccessfulPayment successfulPayment = new NavigatorPurchaseViewModel.ScreenState.SuccessfulPayment(this.$purchase$inlined);
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(successfulPayment, anonymousClass1) == coroutine_suspended) {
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
        }, this.ioDispatcher), new AnonymousClass2(null));
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseViewModel$renewLicense$2, reason: invalid class name */
    /* JADX INFO: compiled from: NavigatorPurchaseViewModel.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$ScreenState$SuccessfulPayment;", "it", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseViewModel$renewLicense$2", f = "NavigatorPurchaseViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function3<FlowCollector<? super ScreenState.SuccessfulPayment>, Throwable, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector<? super ScreenState.SuccessfulPayment> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            return NavigatorPurchaseViewModel.this.new AnonymousClass2(continuation).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                MutableStateFlow mutableStateFlow = NavigatorPurchaseViewModel.this._uiState;
                do {
                    value = mutableStateFlow.getValue();
                } while (!mutableStateFlow.compareAndSet(value, UiState.copy$default((UiState) value, ScreenState.PendingRenewLicense.INSTANCE, null, null, null, 14, null)));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void action(UiAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.actionSharedFlow.tryEmit(action);
    }

    /* JADX INFO: compiled from: NavigatorPurchaseViewModel.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003J7\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$UiState;", "", "screenState", "Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$ScreenState;", "navigatorLicense", "Lcom/piaggio/bike/data/model/NavigatorLicense;", "productDetails", "Lcom/android/billingclient/api/ProductDetails;", "incompletePurchase", "Lcom/android/billingclient/api/Purchase;", "<init>", "(Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$ScreenState;Lcom/piaggio/bike/data/model/NavigatorLicense;Lcom/android/billingclient/api/ProductDetails;Lcom/android/billingclient/api/Purchase;)V", "getScreenState", "()Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$ScreenState;", "getNavigatorLicense", "()Lcom/piaggio/bike/data/model/NavigatorLicense;", "getProductDetails", "()Lcom/android/billingclient/api/ProductDetails;", "getIncompletePurchase", "()Lcom/android/billingclient/api/Purchase;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UiState {
        private final Purchase incompletePurchase;
        private final NavigatorLicense navigatorLicense;
        private final ProductDetails productDetails;
        private final ScreenState screenState;

        public UiState() {
            this(null, null, null, null, 15, null);
        }

        public static /* synthetic */ UiState copy$default(UiState uiState, ScreenState screenState, NavigatorLicense navigatorLicense, ProductDetails productDetails, Purchase purchase, int i, Object obj) {
            if ((i & 1) != 0) {
                screenState = uiState.screenState;
            }
            if ((i & 2) != 0) {
                navigatorLicense = uiState.navigatorLicense;
            }
            if ((i & 4) != 0) {
                productDetails = uiState.productDetails;
            }
            if ((i & 8) != 0) {
                purchase = uiState.incompletePurchase;
            }
            return uiState.copy(screenState, navigatorLicense, productDetails, purchase);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ScreenState getScreenState() {
            return this.screenState;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final NavigatorLicense getNavigatorLicense() {
            return this.navigatorLicense;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final ProductDetails getProductDetails() {
            return this.productDetails;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Purchase getIncompletePurchase() {
            return this.incompletePurchase;
        }

        public final UiState copy(ScreenState screenState, NavigatorLicense navigatorLicense, ProductDetails productDetails, Purchase incompletePurchase) {
            Intrinsics.checkNotNullParameter(screenState, "screenState");
            return new UiState(screenState, navigatorLicense, productDetails, incompletePurchase);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UiState)) {
                return false;
            }
            UiState uiState = (UiState) other;
            return Intrinsics.areEqual(this.screenState, uiState.screenState) && Intrinsics.areEqual(this.navigatorLicense, uiState.navigatorLicense) && Intrinsics.areEqual(this.productDetails, uiState.productDetails) && Intrinsics.areEqual(this.incompletePurchase, uiState.incompletePurchase);
        }

        public int hashCode() {
            int iHashCode = this.screenState.hashCode() * 31;
            NavigatorLicense navigatorLicense = this.navigatorLicense;
            int iHashCode2 = (iHashCode + (navigatorLicense == null ? 0 : navigatorLicense.hashCode())) * 31;
            ProductDetails productDetails = this.productDetails;
            int iHashCode3 = (iHashCode2 + (productDetails == null ? 0 : productDetails.hashCode())) * 31;
            Purchase purchase = this.incompletePurchase;
            return iHashCode3 + (purchase != null ? purchase.hashCode() : 0);
        }

        public String toString() {
            return "UiState(screenState=" + this.screenState + ", navigatorLicense=" + this.navigatorLicense + ", productDetails=" + this.productDetails + ", incompletePurchase=" + this.incompletePurchase + Constants.CLOSER;
        }

        public UiState(ScreenState screenState, NavigatorLicense navigatorLicense, ProductDetails productDetails, Purchase purchase) {
            Intrinsics.checkNotNullParameter(screenState, "screenState");
            this.screenState = screenState;
            this.navigatorLicense = navigatorLicense;
            this.productDetails = productDetails;
            this.incompletePurchase = purchase;
        }

        public /* synthetic */ UiState(ScreenState.Idle idle, NavigatorLicense navigatorLicense, ProductDetails productDetails, Purchase purchase, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? ScreenState.Idle.INSTANCE : idle, (i & 2) != 0 ? null : navigatorLicense, (i & 4) != 0 ? null : productDetails, (i & 8) != 0 ? null : purchase);
        }

        public final ScreenState getScreenState() {
            return this.screenState;
        }

        public final NavigatorLicense getNavigatorLicense() {
            return this.navigatorLicense;
        }

        public final ProductDetails getProductDetails() {
            return this.productDetails;
        }

        public final Purchase getIncompletePurchase() {
            return this.incompletePurchase;
        }
    }

    /* JADX INFO: compiled from: NavigatorPurchaseViewModel.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$UiAction;", "", "<init>", "()V", "GetNavigatorLicense", "SetProductDetail", "ClickPayment", "PurchaseCompleted", "PurchaseFailed", "CreateLicense", "Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$UiAction$ClickPayment;", "Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$UiAction$CreateLicense;", "Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$UiAction$GetNavigatorLicense;", "Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$UiAction$PurchaseCompleted;", "Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$UiAction$PurchaseFailed;", "Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$UiAction$SetProductDetail;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class UiAction {
        public /* synthetic */ UiAction(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: NavigatorPurchaseViewModel.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$UiAction$GetNavigatorLicense;", "Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$UiAction;", "brand", "", "<init>", "(Ljava/lang/String;)V", "getBrand", "()Ljava/lang/String;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class GetNavigatorLicense extends UiAction {
            private final String brand;

            public GetNavigatorLicense(String str) {
                super(null);
                this.brand = str;
            }

            public final String getBrand() {
                return this.brand;
            }
        }

        private UiAction() {
        }

        /* JADX INFO: compiled from: NavigatorPurchaseViewModel.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$UiAction$SetProductDetail;", "Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$UiAction;", "productDetails", "Lcom/android/billingclient/api/ProductDetails;", "incompletePurchase", "Lcom/android/billingclient/api/Purchase;", "<init>", "(Lcom/android/billingclient/api/ProductDetails;Lcom/android/billingclient/api/Purchase;)V", "getProductDetails", "()Lcom/android/billingclient/api/ProductDetails;", "getIncompletePurchase", "()Lcom/android/billingclient/api/Purchase;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class SetProductDetail extends UiAction {
            private final Purchase incompletePurchase;
            private final ProductDetails productDetails;

            public SetProductDetail(ProductDetails productDetails, Purchase purchase) {
                super(null);
                this.productDetails = productDetails;
                this.incompletePurchase = purchase;
            }

            public final Purchase getIncompletePurchase() {
                return this.incompletePurchase;
            }

            public final ProductDetails getProductDetails() {
                return this.productDetails;
            }
        }

        /* JADX INFO: compiled from: NavigatorPurchaseViewModel.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$UiAction$ClickPayment;", "Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$UiAction;", "brand", "", "packageName", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getBrand", "()Ljava/lang/String;", "getPackageName", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class ClickPayment extends UiAction {
            private final String brand;
            private final String packageName;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ClickPayment(String str, String packageName) {
                super(null);
                Intrinsics.checkNotNullParameter(packageName, "packageName");
                this.brand = str;
                this.packageName = packageName;
            }

            public final String getBrand() {
                return this.brand;
            }

            public final String getPackageName() {
                return this.packageName;
            }
        }

        /* JADX INFO: compiled from: NavigatorPurchaseViewModel.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$UiAction$PurchaseCompleted;", "Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$UiAction;", FirebaseAnalytics.Event.PURCHASE, "Lcom/android/billingclient/api/Purchase;", "brand", "", "packageName", "<init>", "(Lcom/android/billingclient/api/Purchase;Ljava/lang/String;Ljava/lang/String;)V", "getPurchase", "()Lcom/android/billingclient/api/Purchase;", "getBrand", "()Ljava/lang/String;", "getPackageName", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class PurchaseCompleted extends UiAction {
            private final String brand;
            private final String packageName;
            private final Purchase purchase;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PurchaseCompleted(Purchase purchase, String str, String str2) {
                super(null);
                Intrinsics.checkNotNullParameter(purchase, "purchase");
                this.purchase = purchase;
                this.brand = str;
                this.packageName = str2;
            }

            public final String getBrand() {
                return this.brand;
            }

            public final String getPackageName() {
                return this.packageName;
            }

            public final Purchase getPurchase() {
                return this.purchase;
            }
        }

        /* JADX INFO: compiled from: NavigatorPurchaseViewModel.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$UiAction$PurchaseFailed;", "Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$UiAction;", FirebaseAnalytics.Event.PURCHASE, "Lcom/android/billingclient/api/Purchase;", "<init>", "(Lcom/android/billingclient/api/Purchase;)V", "getPurchase", "()Lcom/android/billingclient/api/Purchase;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class PurchaseFailed extends UiAction {
            private final Purchase purchase;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PurchaseFailed(Purchase purchase) {
                super(null);
                Intrinsics.checkNotNullParameter(purchase, "purchase");
                this.purchase = purchase;
            }

            public final Purchase getPurchase() {
                return this.purchase;
            }
        }

        /* JADX INFO: compiled from: NavigatorPurchaseViewModel.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$UiAction$CreateLicense;", "Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$UiAction;", "brand", "", "<init>", "(Ljava/lang/String;)V", "getBrand", "()Ljava/lang/String;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class CreateLicense extends UiAction {
            private final String brand;

            public CreateLicense(String str) {
                super(null);
                this.brand = str;
            }

            public final String getBrand() {
                return this.brand;
            }
        }
    }

    /* JADX INFO: compiled from: NavigatorPurchaseViewModel.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$UiDestination;", "", "<init>", "()V", "RenewLicenseConfirmDialog", "CreateLicenseConfirmDialog", "CreateLicenseSuccessfullyToast", "Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$UiDestination$CreateLicenseConfirmDialog;", "Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$UiDestination$CreateLicenseSuccessfullyToast;", "Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$UiDestination$RenewLicenseConfirmDialog;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class UiDestination {
        public /* synthetic */ UiDestination(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: NavigatorPurchaseViewModel.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$UiDestination$RenewLicenseConfirmDialog;", "Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$UiDestination;", "productDetails", "Lcom/android/billingclient/api/ProductDetails;", "<init>", "(Lcom/android/billingclient/api/ProductDetails;)V", "getProductDetails", "()Lcom/android/billingclient/api/ProductDetails;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class RenewLicenseConfirmDialog extends UiDestination {
            private final ProductDetails productDetails;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RenewLicenseConfirmDialog(ProductDetails productDetails) {
                super(null);
                Intrinsics.checkNotNullParameter(productDetails, "productDetails");
                this.productDetails = productDetails;
            }

            public final ProductDetails getProductDetails() {
                return this.productDetails;
            }
        }

        private UiDestination() {
        }

        /* JADX INFO: compiled from: NavigatorPurchaseViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$UiDestination$CreateLicenseConfirmDialog;", "Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$UiDestination;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class CreateLicenseConfirmDialog extends UiDestination {
            public static final CreateLicenseConfirmDialog INSTANCE = new CreateLicenseConfirmDialog();

            private CreateLicenseConfirmDialog() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: NavigatorPurchaseViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$UiDestination$CreateLicenseSuccessfullyToast;", "Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$UiDestination;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class CreateLicenseSuccessfullyToast extends UiDestination {
            public static final CreateLicenseSuccessfullyToast INSTANCE = new CreateLicenseSuccessfullyToast();

            private CreateLicenseSuccessfullyToast() {
                super(null);
            }
        }
    }

    /* JADX INFO: compiled from: NavigatorPurchaseViewModel.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$ScreenState;", "", "<init>", "()V", "Idle", "SuccessfulPayment", "PendingRenewLicense", "Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$ScreenState$Idle;", "Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$ScreenState$PendingRenewLicense;", "Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$ScreenState$SuccessfulPayment;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class ScreenState {
        public /* synthetic */ ScreenState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: NavigatorPurchaseViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$ScreenState$Idle;", "Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$ScreenState;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Idle extends ScreenState {
            public static final Idle INSTANCE = new Idle();

            private Idle() {
                super(null);
            }
        }

        private ScreenState() {
        }

        /* JADX INFO: compiled from: NavigatorPurchaseViewModel.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$ScreenState$SuccessfulPayment;", "Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$ScreenState;", FirebaseAnalytics.Event.PURCHASE, "Lcom/android/billingclient/api/Purchase;", "<init>", "(Lcom/android/billingclient/api/Purchase;)V", "getPurchase", "()Lcom/android/billingclient/api/Purchase;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class SuccessfulPayment extends ScreenState {
            private final Purchase purchase;

            /* JADX WARN: Multi-variable type inference failed */
            public SuccessfulPayment() {
                this(null, 1, 0 == true ? 1 : 0);
            }

            public SuccessfulPayment(Purchase purchase) {
                super(null);
                this.purchase = purchase;
            }

            public /* synthetic */ SuccessfulPayment(Purchase purchase, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : purchase);
            }

            public final Purchase getPurchase() {
                return this.purchase;
            }
        }

        /* JADX INFO: compiled from: NavigatorPurchaseViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$ScreenState$PendingRenewLicense;", "Lcom/piaggio/bike/ui/navigator/purchase/NavigatorPurchaseViewModel$ScreenState;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class PendingRenewLicense extends ScreenState {
            public static final PendingRenewLicense INSTANCE = new PendingRenewLicense();

            private PendingRenewLicense() {
                super(null);
            }
        }
    }
}
