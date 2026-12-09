package com.piaggio.bike.data.repository;

import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.piaggio.bike.core.di.qualifier.Brand;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.model.request.CheckDashboardStatusRequest;
import com.piaggio.bike.data.model.request.RequestKeyRequest;
import com.piaggio.bike.data.model.request.ValidateReceiptRequest;
import com.piaggio.bike.data.model.response.CheckDashboardStatusResponse;
import com.piaggio.bike.data.model.response.RequestKeyResponse;
import com.piaggio.bike.data.model.response.ValidateReceiptResponse;
import com.piaggio.bike.data.remote.api.UnlockApi;
import com.piaggio.bike.data.vehicle.VehicleModel;
import com.yalantis.ucrop.UCrop;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import timber.log.Timber;

/* JADX INFO: compiled from: UnlockFeatureRepository.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\b\u001a\u0004\u0018\u00010\u00032\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0002\u0010\u000bJ]\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0014\u001a\u00020\n2\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00162\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0002\u0010\u0017JS\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u000e0\r2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0002\u0010\u001bJ[\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u000e0\r2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0002\u0010!R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/piaggio/bike/data/repository/UnlockFeatureRepositoryImpl;", "Lcom/piaggio/bike/data/repository/UnlockFeatureRepository;", "brand", "", "api", "Lcom/piaggio/bike/data/remote/api/UnlockApi;", "<init>", "(Ljava/lang/String;Lcom/piaggio/bike/data/remote/api/UnlockApi;)V", "getModelName", "idmodelv", "", "(Ljava/lang/Integer;)Ljava/lang/String;", "checkDashboardStatus", "Lkotlinx/coroutines/flow/Flow;", "Lkotlin/Result;", "Lcom/piaggio/bike/data/model/response/CheckDashboardStatusResponse;", "userId", "vin", DeviceRequestsHelper.DEVICE_INFO_MODEL, "submodelId", "status", "installedHardware", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;ILjava/util/List;Ljava/lang/Integer;)Lkotlinx/coroutines/flow/Flow;", "requestKey", "Lcom/piaggio/bike/data/model/response/RequestKeyResponse;", "seed", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/Integer;)Lkotlinx/coroutines/flow/Flow;", "validateReceipt", "Lcom/piaggio/bike/data/model/response/ValidateReceiptResponse;", "packageName", "productId", SDKConstants.PARAM_PURCHASE_TOKEN, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lkotlinx/coroutines/flow/Flow;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UnlockFeatureRepositoryImpl implements UnlockFeatureRepository {
    private final UnlockApi api;
    private final String brand;

    @Inject
    public UnlockFeatureRepositoryImpl(@Brand String brand, UnlockApi api) {
        Intrinsics.checkNotNullParameter(brand, "brand");
        Intrinsics.checkNotNullParameter(api, "api");
        this.brand = brand;
        this.api = api;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getModelName(Integer idmodelv) {
        if (idmodelv != null && idmodelv.intValue() == 62) {
            VehicleModel associatedVehicleModel = DataManager.INSTANCE.getAssociatedVehicleModel();
            String modelId = associatedVehicleModel != null ? associatedVehicleModel.getModelId() : null;
            if (Intrinsics.areEqual(modelId, "rsv4_x_works_adc") || Intrinsics.areEqual(modelId, "rsv4_x_works")) {
                return "rsv4_x_works_adc";
            }
            return "rsv4_e5_plus";
        }
        if (idmodelv != null && idmodelv.intValue() == 63) {
            return "tuono_v4";
        }
        if (idmodelv != null && idmodelv.intValue() == 55) {
            return "rs660_e5_plus";
        }
        if (idmodelv != null && idmodelv.intValue() == 56) {
            return "tuono660_e5_plus";
        }
        if (idmodelv != null && idmodelv.intValue() == 58) {
            return "tuono660_e5_plus";
        }
        return null;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.repository.UnlockFeatureRepositoryImpl$checkDashboardStatus$1, reason: invalid class name */
    /* JADX INFO: compiled from: UnlockFeatureRepository.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lkotlin/Result;", "Lcom/piaggio/bike/data/model/response/CheckDashboardStatusResponse;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.repository.UnlockFeatureRepositoryImpl$checkDashboardStatus$1", f = "UnlockFeatureRepository.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2}, l = {UCrop.RESULT_ERROR, 97, 100}, m = "invokeSuspend", n = {"$this$flow", "modelId", "request", "$this$flow", "modelId", "request", "result", "$this$flow", "e"}, nl = {97, 98, 102}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1"}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super Result<? extends CheckDashboardStatusResponse>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ Integer $idmodelv;
        final /* synthetic */ List<String> $installedHardware;
        final /* synthetic */ String $model;
        final /* synthetic */ int $status;
        final /* synthetic */ Integer $submodelId;
        final /* synthetic */ String $vin;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Integer num, String str, String str2, Integer num2, int i, List<String> list, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$idmodelv = num;
            this.$model = str;
            this.$vin = str2;
            this.$submodelId = num2;
            this.$status = i;
            this.$installedHardware = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = UnlockFeatureRepositoryImpl.this.new AnonymousClass1(this.$idmodelv, this.$model, this.$vin, this.$submodelId, this.$status, this.$installedHardware, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super Result<? extends CheckDashboardStatusResponse>> flowCollector, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super Result<CheckDashboardStatusResponse>>) flowCollector, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(FlowCollector<? super Result<CheckDashboardStatusResponse>> flowCollector, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:25:0x00c7, code lost:
        
            if (r2.emit(kotlin.Result.m1372boximpl(kotlin.Result.m1373constructorimpl(r0)), r17) == r3) goto L30;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x00fb, code lost:
        
            if (r2.emit(kotlin.Result.m1372boximpl(kotlin.Result.m1373constructorimpl(kotlin.ResultKt.createFailure(r6))), r17) == r3) goto L30;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            CheckDashboardStatusRequest checkDashboardStatusRequest;
            Object objCheckDashboardStatus;
            String str;
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    String modelName = UnlockFeatureRepositoryImpl.this.getModelName(this.$idmodelv);
                    if (modelName == null) {
                        modelName = this.$model;
                    }
                    String str2 = modelName;
                    String lowerCase = UnlockFeatureRepositoryImpl.this.brand.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    checkDashboardStatusRequest = new CheckDashboardStatusRequest(lowerCase, this.$vin, str2, this.$submodelId, this.$status, this.$installedHardware, null, 64, null);
                    this.L$0 = flowCollector;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(checkDashboardStatusRequest);
                    this.label = 1;
                    objCheckDashboardStatus = UnlockFeatureRepositoryImpl.this.api.checkDashboardStatus(checkDashboardStatusRequest, this);
                    if (objCheckDashboardStatus != coroutine_suspended) {
                        str = str2;
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    CheckDashboardStatusRequest checkDashboardStatusRequest2 = (CheckDashboardStatusRequest) this.L$2;
                    str = (String) this.L$1;
                    ResultKt.throwOnFailure(obj);
                    checkDashboardStatusRequest = checkDashboardStatusRequest2;
                    objCheckDashboardStatus = obj;
                } else if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
                CheckDashboardStatusResponse checkDashboardStatusResponse = (CheckDashboardStatusResponse) objCheckDashboardStatus;
                Result.Companion companion = Result.INSTANCE;
                this.L$0 = flowCollector;
                this.L$1 = SpillingKt.nullOutSpilledVariable(str);
                this.L$2 = SpillingKt.nullOutSpilledVariable(checkDashboardStatusRequest);
                this.L$3 = SpillingKt.nullOutSpilledVariable(checkDashboardStatusResponse);
                this.label = 2;
            } catch (Exception e) {
                Exception exc = e;
                Timber.INSTANCE.e(exc);
                Result.Companion companion2 = Result.INSTANCE;
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.L$1 = SpillingKt.nullOutSpilledVariable(e);
                this.L$2 = null;
                this.L$3 = null;
                this.label = 3;
            }
        }
    }

    @Override // com.piaggio.bike.data.repository.UnlockFeatureRepository
    public Flow<Result<CheckDashboardStatusResponse>> checkDashboardStatus(String userId, String vin, String model, Integer submodelId, int status, List<String> installedHardware, Integer idmodelv) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(vin, "vin");
        Intrinsics.checkNotNullParameter(model, "model");
        return FlowKt.flow(new AnonymousClass1(idmodelv, model, vin, submodelId, status, installedHardware, null));
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.repository.UnlockFeatureRepositoryImpl$requestKey$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UnlockFeatureRepository.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lkotlin/Result;", "Lcom/piaggio/bike/data/model/response/RequestKeyResponse;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.repository.UnlockFeatureRepositoryImpl$requestKey$1", f = "UnlockFeatureRepository.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2}, l = {116, 117, 120}, m = "invokeSuspend", n = {"$this$flow", "modelId", "request", "$this$flow", "modelId", "request", "result", "$this$flow", "e"}, nl = {117, 118, 122}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1"}, v = 2)
    static final class C04351 extends SuspendLambda implements Function2<FlowCollector<? super Result<? extends RequestKeyResponse>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $brand;
        final /* synthetic */ Integer $idmodelv;
        final /* synthetic */ String $model;
        final /* synthetic */ String $seed;
        final /* synthetic */ int $status;
        final /* synthetic */ String $userId;
        final /* synthetic */ String $vin;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04351(Integer num, String str, String str2, String str3, int i, String str4, String str5, Continuation<? super C04351> continuation) {
            super(2, continuation);
            this.$idmodelv = num;
            this.$model = str;
            this.$brand = str2;
            this.$vin = str3;
            this.$status = i;
            this.$seed = str4;
            this.$userId = str5;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04351 c04351 = UnlockFeatureRepositoryImpl.this.new C04351(this.$idmodelv, this.$model, this.$brand, this.$vin, this.$status, this.$seed, this.$userId, continuation);
            c04351.L$0 = obj;
            return c04351;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super Result<? extends RequestKeyResponse>> flowCollector, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super Result<RequestKeyResponse>>) flowCollector, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(FlowCollector<? super Result<RequestKeyResponse>> flowCollector, Continuation<? super Unit> continuation) {
            return ((C04351) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:25:0x00ba, code lost:
        
            if (r1.emit(kotlin.Result.m1372boximpl(kotlin.Result.m1373constructorimpl(r13)), r12) == r2) goto L30;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x00ef, code lost:
        
            if (r1.emit(kotlin.Result.m1372boximpl(kotlin.Result.m1373constructorimpl(kotlin.ResultKt.createFailure(r4))), r12) == r2) goto L30;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            RequestKeyRequest requestKeyRequest;
            String str;
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    String modelName = UnlockFeatureRepositoryImpl.this.getModelName(this.$idmodelv);
                    if (modelName == null) {
                        modelName = this.$model;
                    }
                    String str2 = modelName;
                    String lowerCase = this.$brand.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    RequestKeyRequest requestKeyRequest2 = new RequestKeyRequest(lowerCase, this.$vin, str2, this.$status, this.$seed);
                    this.L$0 = flowCollector;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(requestKeyRequest2);
                    this.label = 1;
                    obj = UnlockFeatureRepositoryImpl.this.api.requestKey(this.$userId, requestKeyRequest2, this);
                    if (obj != coroutine_suspended) {
                        requestKeyRequest = requestKeyRequest2;
                        str = str2;
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    requestKeyRequest = (RequestKeyRequest) this.L$2;
                    str = (String) this.L$1;
                    ResultKt.throwOnFailure(obj);
                } else if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
                RequestKeyResponse requestKeyResponse = (RequestKeyResponse) obj;
                Result.Companion companion = Result.INSTANCE;
                this.L$0 = flowCollector;
                this.L$1 = SpillingKt.nullOutSpilledVariable(str);
                this.L$2 = SpillingKt.nullOutSpilledVariable(requestKeyRequest);
                this.L$3 = SpillingKt.nullOutSpilledVariable(requestKeyResponse);
                this.label = 2;
            } catch (Exception e) {
                Exception exc = e;
                Timber.INSTANCE.e(exc);
                Result.Companion companion2 = Result.INSTANCE;
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.L$1 = SpillingKt.nullOutSpilledVariable(e);
                this.L$2 = null;
                this.L$3 = null;
                this.label = 3;
            }
        }
    }

    @Override // com.piaggio.bike.data.repository.UnlockFeatureRepository
    public Flow<Result<RequestKeyResponse>> requestKey(String userId, String brand, String vin, String model, int status, String seed, Integer idmodelv) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(brand, "brand");
        Intrinsics.checkNotNullParameter(vin, "vin");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(seed, "seed");
        return FlowKt.flow(new C04351(idmodelv, model, brand, vin, status, seed, userId, null));
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.repository.UnlockFeatureRepositoryImpl$validateReceipt$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UnlockFeatureRepository.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lkotlin/Result;", "Lcom/piaggio/bike/data/model/response/ValidateReceiptResponse;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.repository.UnlockFeatureRepositoryImpl$validateReceipt$1", f = "UnlockFeatureRepository.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2}, l = {140, 141, 144}, m = "invokeSuspend", n = {"$this$flow", "modelId", "transactionData", "request", "$this$flow", "modelId", "transactionData", "request", "result", "$this$flow", "e"}, nl = {141, 142, 146}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1"}, v = 2)
    static final class C04361 extends SuspendLambda implements Function2<FlowCollector<? super Result<? extends ValidateReceiptResponse>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $brand;
        final /* synthetic */ Integer $idmodelv;
        final /* synthetic */ String $model;
        final /* synthetic */ String $packageName;
        final /* synthetic */ String $productId;
        final /* synthetic */ String $purchaseToken;
        final /* synthetic */ String $vin;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04361(Integer num, String str, String str2, String str3, String str4, String str5, String str6, Continuation<? super C04361> continuation) {
            super(2, continuation);
            this.$idmodelv = num;
            this.$model = str;
            this.$packageName = str2;
            this.$productId = str3;
            this.$purchaseToken = str4;
            this.$brand = str5;
            this.$vin = str6;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04361 c04361 = UnlockFeatureRepositoryImpl.this.new C04361(this.$idmodelv, this.$model, this.$packageName, this.$productId, this.$purchaseToken, this.$brand, this.$vin, continuation);
            c04361.L$0 = obj;
            return c04361;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super Result<? extends ValidateReceiptResponse>> flowCollector, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super Result<ValidateReceiptResponse>>) flowCollector, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(FlowCollector<? super Result<ValidateReceiptResponse>> flowCollector, Continuation<? super Unit> continuation) {
            return ((C04361) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:25:0x00d3, code lost:
        
            if (r0.emit(kotlin.Result.m1372boximpl(kotlin.Result.m1373constructorimpl(r12)), r11) == r1) goto L30;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x0109, code lost:
        
            if (r0.emit(kotlin.Result.m1372boximpl(kotlin.Result.m1373constructorimpl(kotlin.ResultKt.createFailure(r4))), r11) == r1) goto L30;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            String str;
            ValidateReceiptRequest validateReceiptRequest;
            ValidateReceiptRequest.TransactionData transactionData;
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    String modelName = UnlockFeatureRepositoryImpl.this.getModelName(this.$idmodelv);
                    if (modelName == null) {
                        modelName = this.$model;
                    }
                    str = modelName;
                    ValidateReceiptRequest.TransactionData transactionData2 = new ValidateReceiptRequest.TransactionData(this.$packageName, this.$productId, this.$purchaseToken);
                    String lowerCase = this.$brand.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    validateReceiptRequest = new ValidateReceiptRequest(lowerCase, this.$vin, str, transactionData2);
                    this.L$0 = flowCollector;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(str);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(transactionData2);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(validateReceiptRequest);
                    this.label = 1;
                    Object objValidateReceipt = UnlockFeatureRepositoryImpl.this.api.validateReceipt(validateReceiptRequest, this);
                    if (objValidateReceipt != coroutine_suspended) {
                        transactionData = transactionData2;
                        obj = objValidateReceipt;
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    validateReceiptRequest = (ValidateReceiptRequest) this.L$3;
                    transactionData = (ValidateReceiptRequest.TransactionData) this.L$2;
                    str = (String) this.L$1;
                    ResultKt.throwOnFailure(obj);
                } else if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
                ValidateReceiptResponse validateReceiptResponse = (ValidateReceiptResponse) obj;
                Result.Companion companion = Result.INSTANCE;
                this.L$0 = flowCollector;
                this.L$1 = SpillingKt.nullOutSpilledVariable(str);
                this.L$2 = SpillingKt.nullOutSpilledVariable(transactionData);
                this.L$3 = SpillingKt.nullOutSpilledVariable(validateReceiptRequest);
                this.L$4 = SpillingKt.nullOutSpilledVariable(validateReceiptResponse);
                this.label = 2;
            } catch (Exception e) {
                Exception exc = e;
                Timber.INSTANCE.e(exc);
                Result.Companion companion2 = Result.INSTANCE;
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.L$1 = SpillingKt.nullOutSpilledVariable(e);
                this.L$2 = null;
                this.L$3 = null;
                this.L$4 = null;
                this.label = 3;
            }
        }
    }

    @Override // com.piaggio.bike.data.repository.UnlockFeatureRepository
    public Flow<Result<ValidateReceiptResponse>> validateReceipt(String userId, String brand, String vin, String model, String packageName, String productId, String purchaseToken, Integer idmodelv) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(brand, "brand");
        Intrinsics.checkNotNullParameter(vin, "vin");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(purchaseToken, "purchaseToken");
        return FlowKt.flow(new C04361(idmodelv, model, packageName, productId, purchaseToken, brand, vin, null));
    }
}
