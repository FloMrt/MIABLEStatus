package com.piaggio.bike.ui.maps.dealerlocator;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelKt;
import com.facebook.appevents.UserDataStore;
import com.facebook.internal.ServerProtocol;
import com.piaggio.bike.base.BaseViewModel;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.manager.DealerManager;
import com.piaggio.bike.data.model.Dealer;
import com.piaggio.bike.data.vehicle.VehicleModel;
import com.piaggio.bike.utils.LocationHelper;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import com.yalantis.ucrop.UCrop;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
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
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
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

/* JADX INFO: compiled from: DealerLocatorViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0003./0B#\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ.\u0010\u001f\u001a \u0012\u001c\u0012\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\"0!0 2\u0006\u0010$\u001a\u00020%H\u0002J6\u0010&\u001a\b\u0012\u0004\u0012\u00020#0\"2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020#0\"2\b\u0010(\u001a\u0004\u0018\u00010)2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020+H\u0002J\u000e\u0010$\u001a\u00020-2\u0006\u0010$\u001a\u00020\u001dR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0014X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017¨\u00061"}, d2 = {"Lcom/piaggio/bike/ui/maps/dealerlocator/DealerLocatorViewModel;", "Lcom/piaggio/bike/base/BaseViewModel;", "dealerManager", "Lcom/piaggio/bike/data/manager/DealerManager;", "ioDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "locationHelper", "Lcom/piaggio/bike/utils/LocationHelper;", "<init>", "(Lcom/piaggio/bike/data/manager/DealerManager;Lkotlinx/coroutines/CoroutineDispatcher;Lcom/piaggio/bike/utils/LocationHelper;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/piaggio/bike/ui/maps/dealerlocator/DealerLocatorViewModel$UiState;", "get_uiState", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "_navigateScreenFlow", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/piaggio/bike/ui/maps/dealerlocator/DealerLocatorViewModel$UiDestination;", "get_navigateScreenFlow", "()Lkotlinx/coroutines/flow/MutableSharedFlow;", "navigateScreenFlow", "Lkotlinx/coroutines/flow/SharedFlow;", "getNavigateScreenFlow", "()Lkotlinx/coroutines/flow/SharedFlow;", "_action", "Lcom/piaggio/bike/ui/maps/dealerlocator/DealerLocatorViewModel$UiAction;", "get_action", "handleGetDealerAction", "Lkotlinx/coroutines/flow/Flow;", "Lkotlin/Pair;", "", "Lcom/piaggio/bike/data/model/Dealer;", "action", "Lcom/piaggio/bike/ui/maps/dealerlocator/DealerLocatorViewModel$UiAction$GetDealer;", "filterDealerList", "dealerList", "associatedVehicleModel", "Lcom/piaggio/bike/data/vehicle/VehicleModel;", "isStoresEnabled", "", "isAssistanceEnabled", "", "UiState", "UiAction", "UiDestination", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DealerLocatorViewModel extends BaseViewModel {
    private final MutableSharedFlow<UiAction> _action;
    private final MutableSharedFlow<UiDestination> _navigateScreenFlow;
    private final MutableStateFlow<UiState> _uiState;
    private final DealerManager dealerManager;
    private final CoroutineDispatcher ioDispatcher;
    private final LocationHelper locationHelper;
    private final SharedFlow<UiDestination> navigateScreenFlow;
    private final StateFlow<UiState> uiState;

    @Inject
    public DealerLocatorViewModel(DealerManager dealerManager, CoroutineDispatcher ioDispatcher, LocationHelper locationHelper) {
        UiState value;
        Intrinsics.checkNotNullParameter(dealerManager, "dealerManager");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(locationHelper, "locationHelper");
        this.dealerManager = dealerManager;
        this.ioDispatcher = ioDispatcher;
        this.locationHelper = locationHelper;
        MutableStateFlow<UiState> MutableStateFlow = StateFlowKt.MutableStateFlow(new UiState(null, null, null, 7, null));
        this._uiState = MutableStateFlow;
        this.uiState = FlowKt.asStateFlow(MutableStateFlow);
        MutableSharedFlow<UiDestination> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 1, BufferOverflow.DROP_OLDEST, 1, null);
        this._navigateScreenFlow = mutableSharedFlowMutableSharedFlow$default;
        this.navigateScreenFlow = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default);
        this._action = SharedFlowKt.MutableSharedFlow$default(0, 1, BufferOverflow.DROP_OLDEST, 1, null);
        do {
            value = MutableStateFlow.getValue();
        } while (!MutableStateFlow.compareAndSet(value, UiState.copy$default(value, null, null, DataManager.INSTANCE.getAssociatedVehicleModel(), 3, null)));
        final MutableSharedFlow<UiAction> mutableSharedFlow = this._action;
        FlowKt.launchIn(FlowKt.onEach(FlowKt.transformLatest(new Flow<Object>() { // from class: com.piaggio.bike.ui.maps.dealerlocator.DealerLocatorViewModel$special$$inlined$filterIsInstance$1

            /* JADX INFO: renamed from: com.piaggio.bike.ui.maps.dealerlocator.DealerLocatorViewModel$special$$inlined$filterIsInstance$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.maps.dealerlocator.DealerLocatorViewModel$special$$inlined$filterIsInstance$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.maps.dealerlocator.DealerLocatorViewModel$special$$inlined$filterIsInstance$1$2", f = "DealerLocatorViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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
                        if (obj instanceof DealerLocatorViewModel.UiAction.GetDealer) {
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
        }, new DealerLocatorViewModel$special$$inlined$flatMapLatest$1(null, this)), new AnonymousClass3(null)), ViewModelKt.getViewModelScope(this));
    }

    protected final MutableStateFlow<UiState> get_uiState() {
        return this._uiState;
    }

    public final StateFlow<UiState> getUiState() {
        return this.uiState;
    }

    protected final MutableSharedFlow<UiDestination> get_navigateScreenFlow() {
        return this._navigateScreenFlow;
    }

    public final SharedFlow<UiDestination> getNavigateScreenFlow() {
        return this.navigateScreenFlow;
    }

    protected final MutableSharedFlow<UiAction> get_action() {
        return this._action;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.maps.dealerlocator.DealerLocatorViewModel$3, reason: invalid class name */
    /* JADX INFO: compiled from: DealerLocatorViewModel.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u001e\u0010\u0002\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "<destruct>", "Lkotlin/Pair;", "", "Lcom/piaggio/bike/data/model/Dealer;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.maps.dealerlocator.DealerLocatorViewModel$3", f = "DealerLocatorViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass3 extends SuspendLambda implements Function2<Pair<? extends List<? extends Dealer>, ? extends List<? extends Dealer>>, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = DealerLocatorViewModel.this.new AnonymousClass3(continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Pair<? extends List<? extends Dealer>, ? extends List<? extends Dealer>> pair, Continuation<? super Unit> continuation) {
            return invoke2((Pair<? extends List<Dealer>, ? extends List<Dealer>>) pair, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Pair<? extends List<Dealer>, ? extends List<Dealer>> pair, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(pair, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            UiState value;
            Pair pair = (Pair) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List list = (List) pair.component1();
            List list2 = (List) pair.component2();
            MutableStateFlow<UiState> mutableStateFlow = DealerLocatorViewModel.this.get_uiState();
            do {
                value = mutableStateFlow.getValue();
            } while (!mutableStateFlow.compareAndSet(value, UiState.copy$default(value, list, list2, null, 4, null)));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.maps.dealerlocator.DealerLocatorViewModel$handleGetDealerAction$2, reason: invalid class name */
    /* JADX INFO: compiled from: DealerLocatorViewModel.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00012\u0006\u0010\u0005\u001a\u00020\u0006H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", "Lcom/piaggio/bike/data/model/Dealer;", "Lcom/piaggio/bike/data/vehicle/VehicleModel;", ServerProtocol.DIALOG_PARAM_STATE, "Lcom/piaggio/bike/ui/maps/dealerlocator/DealerLocatorViewModel$UiState;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.maps.dealerlocator.DealerLocatorViewModel$handleGetDealerAction$2", f = "DealerLocatorViewModel.kt", i = {0, 0, 1, 1, 1, 2, 2, 2}, l = {ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT, ConstraintLayout.LayoutParams.Table.GUIDELINE_USE_RTL, UCrop.REQUEST_CROP}, m = "invokeSuspend", n = {ServerProtocol.DIALOG_PARAM_STATE, "dealers", ServerProtocol.DIALOG_PARAM_STATE, "dealers", "currCountryCode", ServerProtocol.DIALOG_PARAM_STATE, "dealers", "currCountryCode"}, nl = {ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT, UCrop.REQUEST_CROP, 70}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<UiState, Continuation<? super Pair<? extends List<? extends Dealer>, ? extends VehicleModel>>, Object> {
        final /* synthetic */ UiAction.GetDealer $action;
        /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(UiAction.GetDealer getDealer, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$action = getDealer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = DealerLocatorViewModel.this.new AnonymousClass2(this.$action, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(UiState uiState, Continuation<? super Pair<? extends List<Dealer>, VehicleModel>> continuation) {
            return ((AnonymousClass2) create(uiState, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(UiState uiState, Continuation<? super Pair<? extends List<? extends Dealer>, ? extends VehicleModel>> continuation) {
            return invoke2(uiState, (Continuation<? super Pair<? extends List<Dealer>, VehicleModel>>) continuation);
        }

        /* JADX WARN: Code duplicated, block: B:31:0x00e9  */
        /* JADX WARN: Code duplicated, block: B:34:0x00f6  */
        /* JADX WARN: Code duplicated, block: B:36:0x0107  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List list;
            String lowerCase;
            String str;
            List list2;
            List list3;
            List list4;
            UiState uiState = (UiState) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                List mutableList = CollectionsKt.toMutableList((Collection) CollectionsKt.emptyList());
                this.L$0 = uiState;
                this.L$1 = mutableList;
                this.label = 1;
                Object currentCountryCode = DealerLocatorViewModel.this.locationHelper.getCurrentCountryCode(this);
                if (currentCountryCode != coroutine_suspended) {
                    list = mutableList;
                    obj = currentCountryCode;
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                list = (List) this.L$1;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i == 2) {
                    list = (List) this.L$3;
                    str = (String) this.L$2;
                    list2 = (List) this.L$1;
                    ResultKt.throwOnFailure(obj);
                    list.addAll((Collection) obj);
                    lowerCase = str;
                    list = list2;
                    this.L$0 = uiState;
                    this.L$1 = list;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(lowerCase);
                    this.L$3 = list;
                    this.label = 3;
                    obj = DealerLocatorViewModel.this.dealerManager.getDealers(this.$action.getCountry(), this.$action.getBrand(), this);
                    if (obj != coroutine_suspended) {
                        list3 = list;
                        list4 = list3;
                    }
                    return coroutine_suspended;
                }
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list4 = (List) this.L$3;
                list3 = (List) this.L$1;
                ResultKt.throwOnFailure(obj);
            }
            list4.addAll((Collection) obj);
            if (uiState.getDealerList() != null) {
                List<Dealer> dealerList = uiState.getDealerList();
                Intrinsics.checkNotNull(dealerList);
                return new Pair(dealerList, uiState.getAssociatedVehicleModel());
            }
            return new Pair(CollectionsKt.toList(list3), uiState.getAssociatedVehicleModel());
            String str2 = (String) obj;
            if (str2 != null) {
                lowerCase = str2.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            if (StringsKt.equals$default(lowerCase, this.$action.getCountry(), false, 2, null) || lowerCase == null) {
                this.L$0 = uiState;
                this.L$1 = list;
                this.L$2 = SpillingKt.nullOutSpilledVariable(lowerCase);
                this.L$3 = list;
                this.label = 3;
                obj = DealerLocatorViewModel.this.dealerManager.getDealers(this.$action.getCountry(), this.$action.getBrand(), this);
                if (obj != coroutine_suspended) {
                    list3 = list;
                    list4 = list3;
                    list4.addAll((Collection) obj);
                    if (uiState.getDealerList() != null) {
                        List<Dealer> dealerList2 = uiState.getDealerList();
                        Intrinsics.checkNotNull(dealerList2);
                        return new Pair(dealerList2, uiState.getAssociatedVehicleModel());
                    }
                    return new Pair(CollectionsKt.toList(list3), uiState.getAssociatedVehicleModel());
                }
            } else {
                this.L$0 = uiState;
                this.L$1 = list;
                this.L$2 = SpillingKt.nullOutSpilledVariable(lowerCase);
                this.L$3 = list;
                this.label = 2;
                Object dealers = DealerLocatorViewModel.this.dealerManager.getDealers(lowerCase, this.$action.getBrand(), this);
                if (dealers != coroutine_suspended) {
                    str = lowerCase;
                    obj = dealers;
                    list2 = list;
                    list.addAll((Collection) obj);
                    lowerCase = str;
                    list = list2;
                    this.L$0 = uiState;
                    this.L$1 = list;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(lowerCase);
                    this.L$3 = list;
                    this.label = 3;
                    obj = DealerLocatorViewModel.this.dealerManager.getDealers(this.$action.getCountry(), this.$action.getBrand(), this);
                    if (obj != coroutine_suspended) {
                        list3 = list;
                        list4 = list3;
                        list4.addAll((Collection) obj);
                        if (uiState.getDealerList() != null) {
                            List<Dealer> dealerList3 = uiState.getDealerList();
                            Intrinsics.checkNotNull(dealerList3);
                            return new Pair(dealerList3, uiState.getAssociatedVehicleModel());
                        }
                        return new Pair(CollectionsKt.toList(list3), uiState.getAssociatedVehicleModel());
                    }
                }
            }
            return coroutine_suspended;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Flow<Pair<List<Dealer>, List<Dealer>>> handleGetDealerAction(UiAction.GetDealer action) {
        return BaseViewModel.catchFlow$default(this, FlowKt.flowOn(FlowKt.mapLatest(FlowKt.mapLatest(FlowKt.flowOf(this._uiState.getValue()), new AnonymousClass2(action, null)), new C04823(action, null)), this.ioDispatcher), null, 1, null);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.maps.dealerlocator.DealerLocatorViewModel$handleGetDealerAction$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DealerLocatorViewModel.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00012\u001a\u0010\u0004\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0001H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", "Lcom/piaggio/bike/data/model/Dealer;", "<destruct>", "Lcom/piaggio/bike/data/vehicle/VehicleModel;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.maps.dealerlocator.DealerLocatorViewModel$handleGetDealerAction$3", f = "DealerLocatorViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C04823 extends SuspendLambda implements Function2<Pair<? extends List<? extends Dealer>, ? extends VehicleModel>, Continuation<? super Pair<? extends List<? extends Dealer>, ? extends List<? extends Dealer>>>, Object> {
        final /* synthetic */ UiAction.GetDealer $action;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04823(UiAction.GetDealer getDealer, Continuation<? super C04823> continuation) {
            super(2, continuation);
            this.$action = getDealer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04823 c04823 = DealerLocatorViewModel.this.new C04823(this.$action, continuation);
            c04823.L$0 = obj;
            return c04823;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Pair<? extends List<? extends Dealer>, ? extends VehicleModel> pair, Continuation<? super Pair<? extends List<? extends Dealer>, ? extends List<? extends Dealer>>> continuation) {
            return invoke2((Pair<? extends List<Dealer>, VehicleModel>) pair, (Continuation<? super Pair<? extends List<Dealer>, ? extends List<Dealer>>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Pair<? extends List<Dealer>, VehicleModel> pair, Continuation<? super Pair<? extends List<Dealer>, ? extends List<Dealer>>> continuation) {
            return ((C04823) create(pair, continuation)).invokeSuspend(Unit.INSTANCE);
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
            return new Pair(list, DealerLocatorViewModel.this.filterDealerList(list, (VehicleModel) pair.component2(), this.$action.getIsStoresEnabled(), this.$action.getIsAssistanceEnabled()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<Dealer> filterDealerList(List<Dealer> dealerList, VehicleModel associatedVehicleModel, boolean isStoresEnabled, boolean isAssistanceEnabled) {
        String strDealersFilter = associatedVehicleModel != null ? associatedVehicleModel.dealersFilter() : null;
        ArrayList arrayList = new ArrayList();
        for (Dealer dealer : dealerList) {
            if (isStoresEnabled && dealer.isDealer()) {
                arrayList.add(dealer);
            }
            if (isAssistanceEnabled && dealer.isAssistance() && (strDealersFilter == null || dealer.getProperties().getIdoneitaTecnica().contains(strDealersFilter))) {
                arrayList.add(dealer);
            }
        }
        return arrayList;
    }

    public final void action(UiAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this._action.tryEmit(action);
    }

    /* JADX INFO: compiled from: DealerLocatorViewModel.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J9\u0010\u0017\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004R\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/piaggio/bike/ui/maps/dealerlocator/DealerLocatorViewModel$UiState;", "", "dealerList", "", "Lcom/piaggio/bike/data/model/Dealer;", "filteredDealerList", "associatedVehicleModel", "Lcom/piaggio/bike/data/vehicle/VehicleModel;", "<init>", "(Ljava/util/List;Ljava/util/List;Lcom/piaggio/bike/data/vehicle/VehicleModel;)V", "getDealerList", "()Ljava/util/List;", "setDealerList", "(Ljava/util/List;)V", "getFilteredDealerList", "setFilteredDealerList", "getAssociatedVehicleModel", "()Lcom/piaggio/bike/data/vehicle/VehicleModel;", "setAssociatedVehicleModel", "(Lcom/piaggio/bike/data/vehicle/VehicleModel;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UiState {
        private VehicleModel associatedVehicleModel;
        private List<Dealer> dealerList;
        private List<Dealer> filteredDealerList;

        public UiState() {
            this(null, null, null, 7, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ UiState copy$default(UiState uiState, List list, List list2, VehicleModel vehicleModel, int i, Object obj) {
            if ((i & 1) != 0) {
                list = uiState.dealerList;
            }
            if ((i & 2) != 0) {
                list2 = uiState.filteredDealerList;
            }
            if ((i & 4) != 0) {
                vehicleModel = uiState.associatedVehicleModel;
            }
            return uiState.copy(list, list2, vehicleModel);
        }

        public final List<Dealer> component1() {
            return this.dealerList;
        }

        public final List<Dealer> component2() {
            return this.filteredDealerList;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final VehicleModel getAssociatedVehicleModel() {
            return this.associatedVehicleModel;
        }

        public final UiState copy(List<Dealer> dealerList, List<Dealer> filteredDealerList, VehicleModel associatedVehicleModel) {
            return new UiState(dealerList, filteredDealerList, associatedVehicleModel);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UiState)) {
                return false;
            }
            UiState uiState = (UiState) other;
            return Intrinsics.areEqual(this.dealerList, uiState.dealerList) && Intrinsics.areEqual(this.filteredDealerList, uiState.filteredDealerList) && Intrinsics.areEqual(this.associatedVehicleModel, uiState.associatedVehicleModel);
        }

        public int hashCode() {
            List<Dealer> list = this.dealerList;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            List<Dealer> list2 = this.filteredDealerList;
            int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
            VehicleModel vehicleModel = this.associatedVehicleModel;
            return iHashCode2 + (vehicleModel != null ? vehicleModel.hashCode() : 0);
        }

        public String toString() {
            return "UiState(dealerList=" + this.dealerList + ", filteredDealerList=" + this.filteredDealerList + ", associatedVehicleModel=" + this.associatedVehicleModel + Constants.CLOSER;
        }

        public UiState(List<Dealer> list, List<Dealer> list2, VehicleModel vehicleModel) {
            this.dealerList = list;
            this.filteredDealerList = list2;
            this.associatedVehicleModel = vehicleModel;
        }

        public /* synthetic */ UiState(List list, List list2, VehicleModel vehicleModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : list2, (i & 4) != 0 ? null : vehicleModel);
        }

        public final List<Dealer> getDealerList() {
            return this.dealerList;
        }

        public final void setDealerList(List<Dealer> list) {
            this.dealerList = list;
        }

        public final List<Dealer> getFilteredDealerList() {
            return this.filteredDealerList;
        }

        public final void setFilteredDealerList(List<Dealer> list) {
            this.filteredDealerList = list;
        }

        public final VehicleModel getAssociatedVehicleModel() {
            return this.associatedVehicleModel;
        }

        public final void setAssociatedVehicleModel(VehicleModel vehicleModel) {
            this.associatedVehicleModel = vehicleModel;
        }
    }

    /* JADX INFO: compiled from: DealerLocatorViewModel.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/piaggio/bike/ui/maps/dealerlocator/DealerLocatorViewModel$UiAction;", "", "<init>", "()V", "GetDealer", "Lcom/piaggio/bike/ui/maps/dealerlocator/DealerLocatorViewModel$UiAction$GetDealer;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class UiAction {
        public /* synthetic */ UiAction(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: DealerLocatorViewModel.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/piaggio/bike/ui/maps/dealerlocator/DealerLocatorViewModel$UiAction$GetDealer;", "Lcom/piaggio/bike/ui/maps/dealerlocator/DealerLocatorViewModel$UiAction;", "isStoresEnabled", "", "isAssistanceEnabled", UserDataStore.COUNTRY, "", "brand", "<init>", "(ZZLjava/lang/String;Ljava/lang/String;)V", "()Z", "getCountry", "()Ljava/lang/String;", "getBrand", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class GetDealer extends UiAction {
            private final String brand;
            private final String country;
            private final boolean isAssistanceEnabled;
            private final boolean isStoresEnabled;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public GetDealer(boolean z, boolean z2, String country, String brand) {
                super(null);
                Intrinsics.checkNotNullParameter(country, "country");
                Intrinsics.checkNotNullParameter(brand, "brand");
                this.isStoresEnabled = z;
                this.isAssistanceEnabled = z2;
                this.country = country;
                this.brand = brand;
            }

            /* JADX INFO: renamed from: isStoresEnabled, reason: from getter */
            public final boolean getIsStoresEnabled() {
                return this.isStoresEnabled;
            }

            /* JADX INFO: renamed from: isAssistanceEnabled, reason: from getter */
            public final boolean getIsAssistanceEnabled() {
                return this.isAssistanceEnabled;
            }

            public final String getCountry() {
                return this.country;
            }

            public final String getBrand() {
                return this.brand;
            }
        }

        private UiAction() {
        }
    }

    /* JADX INFO: compiled from: DealerLocatorViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b6\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/maps/dealerlocator/DealerLocatorViewModel$UiDestination;", "", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class UiDestination {
        public /* synthetic */ UiDestination(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private UiDestination() {
        }
    }
}
