package com.piaggio.bike.ui.vehicle.features.catalog;

import androidx.core.app.NotificationCompat;
import androidx.lifecycle.ViewModelKt;
import com.android.billingclient.api.ProductDetails;
import com.appdoit.utils.UtilsKt;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.facebook.internal.ServerProtocol;
import com.piaggio.bike.base.BaseViewModel;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.manager.UnlockFeatureManager;
import com.piaggio.bike.data.model.AdvancedFeature;
import com.piaggio.bike.data.model.AdvancedFeatureStatus;
import com.piaggio.bike.data.model.response.CheckDashboardStatusResponse;
import com.piaggio.bike.database.entities.User;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import javax.inject.Inject;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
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

/* JADX INFO: compiled from: FeatureCatalogViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\bJ\u0016\u0010 \u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\bH\u0082@¢\u0006\u0002\u0010!JL\u0010\"\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020$2\b\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010(\u001a\u00020'2\u0010\b\u0002\u0010)\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010*2\b\u0010+\u001a\u0004\u0018\u00010'H\u0082@¢\u0006\u0002\u0010,J\u0016\u0010-\u001a\u00020\u000e2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020/0*H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/catalog/FeatureCatalogViewModel;", "Lcom/piaggio/bike/base/BaseViewModel;", "unlockFeatureManager", "Lcom/piaggio/bike/data/manager/UnlockFeatureManager;", "<init>", "(Lcom/piaggio/bike/data/manager/UnlockFeatureManager;)V", NotificationCompat.CATEGORY_EVENT, "Lkotlinx/coroutines/flow/SharedFlow;", "Lcom/piaggio/bike/ui/vehicle/features/catalog/FeatureCatalogContract$Event;", "getEvent", "()Lkotlinx/coroutines/flow/SharedFlow;", "_event", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "sendEvent", "", ServerProtocol.DIALOG_PARAM_STATE, "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/piaggio/bike/ui/vehicle/features/catalog/FeatureCatalogContract$State;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "sideEffect", "Lkotlinx/coroutines/flow/Flow;", "Lcom/piaggio/bike/ui/vehicle/features/catalog/FeatureCatalogContract$SideEffect;", "getSideEffect", "()Lkotlinx/coroutines/flow/Flow;", "_sideEffect", "Lkotlinx/coroutines/channels/Channel;", "featureStatuses", "", "Lcom/piaggio/bike/data/model/AdvancedFeatureStatus;", "handleEvent", "(Lcom/piaggio/bike/ui/vehicle/features/catalog/FeatureCatalogContract$Event;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkDashboardStatus", "vin", "", DeviceRequestsHelper.DEVICE_INFO_MODEL, "submodel", "", "status", "installedHardware", "", "idmodelv", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;ILjava/util/List;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setupWithProductDetail", "productDetailsList", "Lcom/android/billingclient/api/ProductDetails;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FeatureCatalogViewModel extends BaseViewModel {
    private final MutableSharedFlow<FeatureCatalogContract.Event> _event;
    private final Channel<FeatureCatalogContract.SideEffect> _sideEffect;
    private final MutableStateFlow<FeatureCatalogContract.State> _state;
    private final List<AdvancedFeatureStatus> featureStatuses;
    private final UnlockFeatureManager unlockFeatureManager;

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.catalog.FeatureCatalogViewModel$checkDashboardStatus$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FeatureCatalogViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.catalog.FeatureCatalogViewModel", f = "FeatureCatalogViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {72}, m = "checkDashboardStatus", n = {"vin", DeviceRequestsHelper.DEVICE_INFO_MODEL, "submodel", "installedHardware", "idmodelv", "userId", "status"}, nl = {73}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0"}, v = 2)
    static final class C05371 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C05371(Continuation<? super C05371> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FeatureCatalogViewModel.this.checkDashboardStatus(null, null, null, 0, null, null, this);
        }
    }

    @Inject
    public FeatureCatalogViewModel(UnlockFeatureManager unlockFeatureManager) {
        Intrinsics.checkNotNullParameter(unlockFeatureManager, "unlockFeatureManager");
        this.unlockFeatureManager = unlockFeatureManager;
        this._event = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this._state = StateFlowKt.MutableStateFlow(FeatureCatalogContract.State.INSTANCE.idle());
        this._sideEffect = ChannelKt.Channel$default(0, null, null, 7, null);
        this.featureStatuses = new ArrayList();
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new AnonymousClass1(null), 2, null);
    }

    public final SharedFlow<FeatureCatalogContract.Event> getEvent() {
        return FlowKt.asSharedFlow(this._event);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.catalog.FeatureCatalogViewModel$sendEvent$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FeatureCatalogViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.catalog.FeatureCatalogViewModel$sendEvent$1", f = "FeatureCatalogViewModel.kt", i = {}, l = {37}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class C05381 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ FeatureCatalogContract.Event $event;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05381(FeatureCatalogContract.Event event, Continuation<? super C05381> continuation) {
            super(2, continuation);
            this.$event = event;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FeatureCatalogViewModel.this.new C05381(this.$event, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05381) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (FeatureCatalogViewModel.this._event.emit(this.$event, this) == coroutine_suspended) {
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

    public final void sendEvent(FeatureCatalogContract.Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C05381(event, null), 2, null);
    }

    public final StateFlow<FeatureCatalogContract.State> getState() {
        return FlowKt.asStateFlow(this._state);
    }

    public final Flow<FeatureCatalogContract.SideEffect> getSideEffect() {
        return FlowKt.receiveAsFlow(this._sideEffect);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.catalog.FeatureCatalogViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: FeatureCatalogViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.catalog.FeatureCatalogViewModel$1", f = "FeatureCatalogViewModel.kt", i = {}, l = {53}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FeatureCatalogViewModel.this.new AnonymousClass1(continuation);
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
                SharedFlow<FeatureCatalogContract.Event> event = FeatureCatalogViewModel.this.getEvent();
                final FeatureCatalogViewModel featureCatalogViewModel = FeatureCatalogViewModel.this;
                this.label = 1;
                if (event.collect(new FlowCollector() { // from class: com.piaggio.bike.ui.vehicle.features.catalog.FeatureCatalogViewModel.1.1
                    public final Object emit(FeatureCatalogContract.Event event2, Continuation<? super Unit> continuation) {
                        Object objHandleEvent = featureCatalogViewModel.handleEvent(event2, continuation);
                        return objHandleEvent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objHandleEvent : Unit.INSTANCE;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((FeatureCatalogContract.Event) obj2, (Continuation<? super Unit>) continuation);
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
    public final Object handleEvent(FeatureCatalogContract.Event event, Continuation<? super Unit> continuation) {
        if (event instanceof FeatureCatalogContract.Event.CheckDashboardStatus) {
            FeatureCatalogContract.Event.CheckDashboardStatus checkDashboardStatus = (FeatureCatalogContract.Event.CheckDashboardStatus) event;
            Object objCheckDashboardStatus = checkDashboardStatus(checkDashboardStatus.getVin(), checkDashboardStatus.getModel(), checkDashboardStatus.getSubmodel(), checkDashboardStatus.getStatus(), checkDashboardStatus.getInstalledHardware(), checkDashboardStatus.getIdmodelv(), continuation);
            return objCheckDashboardStatus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCheckDashboardStatus : Unit.INSTANCE;
        }
        if (!(event instanceof FeatureCatalogContract.Event.SetupWithProductDetail)) {
            throw new NoWhenBranchMatchedException();
        }
        setupWithProductDetail(((FeatureCatalogContract.Event.SetupWithProductDetail) event).getProductDetailsList());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public final Object checkDashboardStatus(String str, String str2, Integer num, int i, List<String> list, Integer num2, Continuation<? super Unit> continuation) {
        C05371 c05371;
        String id;
        FeatureCatalogContract.State value;
        FeatureCatalogContract.State value2;
        ArrayList arrayList;
        if (continuation instanceof C05371) {
            c05371 = (C05371) continuation;
            if ((c05371.label & Integer.MIN_VALUE) != 0) {
                c05371.label -= Integer.MIN_VALUE;
            } else {
                c05371 = new C05371(continuation);
            }
        } else {
            c05371 = new C05371(continuation);
        }
        Object objSingle = c05371.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c05371.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objSingle);
            MutableStateFlow<FeatureCatalogContract.State> mutableStateFlow = this._state;
            while (!mutableStateFlow.compareAndSet(mutableStateFlow.getValue(), FeatureCatalogContract.State.copy$default(this._state.getValue(), true, null, null, 6, null))) {
            }
            User currentUser = DataManager.INSTANCE.getCurrentUser();
            if (currentUser == null || (id = currentUser.getId()) == null) {
                id = "";
            }
            String str3 = id;
            Timber.INSTANCE.d("[DEBUG FU] FCViewModel submodel " + num, new Object[0]);
            Flow<Result<CheckDashboardStatusResponse>> flowCheckDashboardStatus = this.unlockFeatureManager.checkDashboardStatus(str3, str, str2, num, i, list, num2);
            c05371.L$0 = SpillingKt.nullOutSpilledVariable(str);
            c05371.L$1 = SpillingKt.nullOutSpilledVariable(str2);
            c05371.L$2 = SpillingKt.nullOutSpilledVariable(num);
            c05371.L$3 = SpillingKt.nullOutSpilledVariable(list);
            c05371.L$4 = SpillingKt.nullOutSpilledVariable(num2);
            c05371.L$5 = SpillingKt.nullOutSpilledVariable(str3);
            c05371.I$0 = i;
            c05371.label = 1;
            objSingle = FlowKt.single(flowCheckDashboardStatus, c05371);
            if (objSingle == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i3 = c05371.I$0;
            ResultKt.throwOnFailure(objSingle);
        }
        Object value3 = ((Result) objSingle).getValue();
        if (Result.m1380isSuccessimpl(value3)) {
            CheckDashboardStatusResponse checkDashboardStatusResponse = (CheckDashboardStatusResponse) value3;
            this.featureStatuses.clear();
            this.featureStatuses.addAll(checkDashboardStatusResponse.getFeatureStatus());
            Timber.INSTANCE.d("Got features: " + checkDashboardStatusResponse.getFeatureStatus(), new Object[0]);
            MutableStateFlow<FeatureCatalogContract.State> mutableStateFlow2 = this._state;
            do {
                value = mutableStateFlow2.getValue();
                value2 = this._state.getValue();
                List<AdvancedFeatureStatus> featureStatus = checkDashboardStatusResponse.getFeatureStatus();
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(featureStatus, 10));
                Iterator<T> it2 = featureStatus.iterator();
                while (it2.hasNext()) {
                    arrayList.add(((AdvancedFeatureStatus) it2.next()).getAndroidSKU());
                }
            } while (!mutableStateFlow2.compareAndSet(value, value2.copy(false, arrayList, CollectionsKt.emptyList())));
        }
        if (Result.m1376exceptionOrNullimpl(value3) != null) {
            MutableStateFlow<FeatureCatalogContract.State> mutableStateFlow3 = this._state;
            while (!mutableStateFlow3.compareAndSet(mutableStateFlow3.getValue(), FeatureCatalogContract.State.copy$default(this._state.getValue(), false, null, null, 6, null))) {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object checkDashboardStatus$default(FeatureCatalogViewModel featureCatalogViewModel, String str, String str2, Integer num, int i, List list, Integer num2, Continuation continuation, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            list = null;
        }
        return featureCatalogViewModel.checkDashboardStatus(str, str2, num, i, list, num2, continuation);
    }

    private final void setupWithProductDetail(List<ProductDetails> productDetailsList) {
        AdvancedFeatureStatus advancedFeatureStatus;
        String formattedPrice;
        List<ProductDetails> list = productDetailsList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (ProductDetails productDetails : list) {
            Iterator<T> it2 = this.featureStatuses.iterator();
            do {
                if (!it2.hasNext()) {
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
                advancedFeatureStatus = (AdvancedFeatureStatus) it2.next();
            } while (!Intrinsics.areEqual(advancedFeatureStatus.getAndroidSKU(), productDetails.getProductId()));
            String purchasedDate = advancedFeatureStatus.getPurchasedDate();
            if (purchasedDate == null) {
                purchasedDate = "";
            }
            String dateToCustomString = UtilsKt.formatDateToCustomString(purchasedDate);
            String productId = productDetails.getProductId();
            Intrinsics.checkNotNullExpressionValue(productId, "getProductId(...)");
            String name = productDetails.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            String description = productDetails.getDescription();
            Intrinsics.checkNotNullExpressionValue(description, "getDescription(...)");
            ProductDetails.OneTimePurchaseOfferDetails oneTimePurchaseOfferDetails = productDetails.getOneTimePurchaseOfferDetails();
            arrayList.add(new AdvancedFeature(productId, name, description, (oneTimePurchaseOfferDetails == null || (formattedPrice = oneTimePurchaseOfferDetails.getFormattedPrice()) == null) ? "" : formattedPrice, advancedFeatureStatus.getStatus(), advancedFeatureStatus.getBitmaskId(), 0, dateToCustomString, advancedFeatureStatus.getBitPositionList()));
        }
        ArrayList arrayList2 = arrayList;
        MutableStateFlow<FeatureCatalogContract.State> mutableStateFlow = this._state;
        while (!mutableStateFlow.compareAndSet(mutableStateFlow.getValue(), FeatureCatalogContract.State.copy$default(this._state.getValue(), false, null, arrayList2, 2, null))) {
        }
    }
}
