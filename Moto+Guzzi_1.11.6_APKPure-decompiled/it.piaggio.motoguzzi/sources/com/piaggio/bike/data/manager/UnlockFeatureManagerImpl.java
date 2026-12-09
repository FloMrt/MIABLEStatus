package com.piaggio.bike.data.manager;

import androidx.appcompat.app.AppCompatDelegate;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.hella.pmp3lib.BLE;
import com.piaggio.bike.data.model.response.CheckDashboardStatusResponse;
import com.piaggio.bike.data.model.response.RequestKeyResponse;
import com.piaggio.bike.data.model.response.ValidateReceiptResponse;
import com.piaggio.bike.data.repository.UnlockFeatureRepository;
import java.util.List;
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

/* JADX INFO: compiled from: UnlockFeatureManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J]\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0002\u0010\u0014JS\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\b0\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0002\u0010\u0019J[\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\b0\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0002\u0010\u001fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/piaggio/bike/data/manager/UnlockFeatureManagerImpl;", "Lcom/piaggio/bike/data/manager/UnlockFeatureManager;", "repository", "Lcom/piaggio/bike/data/repository/UnlockFeatureRepository;", "<init>", "(Lcom/piaggio/bike/data/repository/UnlockFeatureRepository;)V", "checkDashboardStatus", "Lkotlinx/coroutines/flow/Flow;", "Lkotlin/Result;", "Lcom/piaggio/bike/data/model/response/CheckDashboardStatusResponse;", "userId", "", "vin", DeviceRequestsHelper.DEVICE_INFO_MODEL, "submodel", "", "status", "installedHardware", "", "idmodelv", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;ILjava/util/List;Ljava/lang/Integer;)Lkotlinx/coroutines/flow/Flow;", "requestKey", "Lcom/piaggio/bike/data/model/response/RequestKeyResponse;", "brand", "seed", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/Integer;)Lkotlinx/coroutines/flow/Flow;", "validateReceipt", "Lcom/piaggio/bike/data/model/response/ValidateReceiptResponse;", "packageName", "productId", SDKConstants.PARAM_PURCHASE_TOKEN, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lkotlinx/coroutines/flow/Flow;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UnlockFeatureManagerImpl implements UnlockFeatureManager {
    private final UnlockFeatureRepository repository;

    @Inject
    public UnlockFeatureManagerImpl(UnlockFeatureRepository repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.repository = repository;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.manager.UnlockFeatureManagerImpl$checkDashboardStatus$1, reason: invalid class name */
    /* JADX INFO: compiled from: UnlockFeatureManager.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lkotlin/Result;", "Lcom/piaggio/bike/data/model/response/CheckDashboardStatusResponse;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.manager.UnlockFeatureManagerImpl$checkDashboardStatus$1", f = "UnlockFeatureManager.kt", i = {0, 1, 1, 1, 2, 2, 2}, l = {84, 87, 90}, m = "invokeSuspend", n = {"$this$flow", "$this$flow", "it", "$i$a$-onSuccess-UnlockFeatureManagerImpl$checkDashboardStatus$1$1", "$this$flow", "it", "$i$a$-onFailure-UnlockFeatureManagerImpl$checkDashboardStatus$1$2"}, nl = {85, 88, 91}, s = {"L$0", "L$0", "L$2", "I$0", "L$0", "L$2", "I$0"}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super Result<? extends CheckDashboardStatusResponse>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ Integer $idmodelv;
        final /* synthetic */ List<String> $installedHardware;
        final /* synthetic */ String $model;
        final /* synthetic */ int $status;
        final /* synthetic */ Integer $submodel;
        final /* synthetic */ String $userId;
        final /* synthetic */ String $vin;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, String str2, String str3, Integer num, int i, List<String> list, Integer num2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$userId = str;
            this.$vin = str2;
            this.$model = str3;
            this.$submodel = num;
            this.$status = i;
            this.$installedHardware = list;
            this.$idmodelv = num2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = UnlockFeatureManagerImpl.this.new AnonymousClass1(this.$userId, this.$vin, this.$model, this.$submodel, this.$status, this.$installedHardware, this.$idmodelv, continuation);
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

        /* JADX WARN: Code duplicated, block: B:22:0x00a7  */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x00cb, code lost:
        
            if (r1.emit(r7, r16) == r2) goto L24;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object objSingle;
            Object value;
            Throwable thM1376exceptionOrNullimpl;
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.L$0 = flowCollector;
                this.label = 1;
                objSingle = FlowKt.single(UnlockFeatureManagerImpl.this.repository.checkDashboardStatus(this.$userId, this.$vin, this.$model, this.$submodel, this.$status, this.$installedHardware, this.$idmodelv), this);
                if (objSingle != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                objSingle = obj;
            } else if (i == 2) {
                value = this.L$1;
                ResultKt.throwOnFailure(obj);
                thM1376exceptionOrNullimpl = Result.m1376exceptionOrNullimpl(value);
                if (thM1376exceptionOrNullimpl != null) {
                    Result.Companion companion = Result.INSTANCE;
                    Result resultM1372boximpl = Result.m1372boximpl(Result.m1373constructorimpl(ResultKt.createFailure(thM1376exceptionOrNullimpl)));
                    this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                    this.L$1 = value;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(thM1376exceptionOrNullimpl);
                    this.I$0 = 0;
                    this.label = 3;
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            value = ((Result) objSingle).getValue();
            if (Result.m1380isSuccessimpl(value)) {
                CheckDashboardStatusResponse checkDashboardStatusResponse = (CheckDashboardStatusResponse) value;
                FeatureStatusCacheManager.INSTANCE.getShared().cacheFeatures(checkDashboardStatusResponse.getStatus(), checkDashboardStatusResponse.getFeatureStatus());
                Result.Companion companion2 = Result.INSTANCE;
                Result resultM1372boximpl2 = Result.m1372boximpl(Result.m1373constructorimpl(checkDashboardStatusResponse));
                this.L$0 = flowCollector;
                this.L$1 = value;
                this.L$2 = SpillingKt.nullOutSpilledVariable(checkDashboardStatusResponse);
                this.I$0 = 0;
                this.label = 2;
                if (flowCollector.emit(resultM1372boximpl2, this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            thM1376exceptionOrNullimpl = Result.m1376exceptionOrNullimpl(value);
            if (thM1376exceptionOrNullimpl != null) {
                Result.Companion companion3 = Result.INSTANCE;
                Result resultM1372boximpl3 = Result.m1372boximpl(Result.m1373constructorimpl(ResultKt.createFailure(thM1376exceptionOrNullimpl)));
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.L$1 = value;
                this.L$2 = SpillingKt.nullOutSpilledVariable(thM1376exceptionOrNullimpl);
                this.I$0 = 0;
                this.label = 3;
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.piaggio.bike.data.manager.UnlockFeatureManager
    public Flow<Result<CheckDashboardStatusResponse>> checkDashboardStatus(String userId, String vin, String model, Integer submodel, int status, List<String> installedHardware, Integer idmodelv) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(vin, "vin");
        Intrinsics.checkNotNullParameter(model, "model");
        return FlowKt.flow(new AnonymousClass1(userId, vin, model, submodel, status, installedHardware, idmodelv, null));
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.manager.UnlockFeatureManagerImpl$requestKey$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UnlockFeatureManager.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lkotlin/Result;", "Lcom/piaggio/bike/data/model/response/RequestKeyResponse;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.manager.UnlockFeatureManagerImpl$requestKey$1", f = "UnlockFeatureManager.kt", i = {0, 1, 1, 1, 2, 2, 2}, l = {104, BLE.Interfaces.BLEOperationCallback.EVENT_ID_TRIP_DATA_B4, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY}, m = "invokeSuspend", n = {"$this$flow", "$this$flow", "it", "$i$a$-onSuccess-UnlockFeatureManagerImpl$requestKey$1$1", "$this$flow", "it", "$i$a$-onFailure-UnlockFeatureManagerImpl$requestKey$1$2"}, nl = {105, 107, 110}, s = {"L$0", "L$0", "L$2", "I$0", "L$0", "L$2", "I$0"}, v = 2)
    static final class C04051 extends SuspendLambda implements Function2<FlowCollector<? super Result<? extends RequestKeyResponse>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $brand;
        final /* synthetic */ Integer $idmodelv;
        final /* synthetic */ String $model;
        final /* synthetic */ String $seed;
        final /* synthetic */ int $status;
        final /* synthetic */ String $userId;
        final /* synthetic */ String $vin;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04051(String str, String str2, String str3, String str4, int i, String str5, Integer num, Continuation<? super C04051> continuation) {
            super(2, continuation);
            this.$userId = str;
            this.$brand = str2;
            this.$vin = str3;
            this.$model = str4;
            this.$status = i;
            this.$seed = str5;
            this.$idmodelv = num;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04051 c04051 = UnlockFeatureManagerImpl.this.new C04051(this.$userId, this.$brand, this.$vin, this.$model, this.$status, this.$seed, this.$idmodelv, continuation);
            c04051.L$0 = obj;
            return c04051;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super Result<? extends RequestKeyResponse>> flowCollector, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super Result<RequestKeyResponse>>) flowCollector, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(FlowCollector<? super Result<RequestKeyResponse>> flowCollector, Continuation<? super Unit> continuation) {
            return ((C04051) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0096  */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x00ba, code lost:
        
            if (r1.emit(r7, r16) == r2) goto L24;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object objSingle;
            Object value;
            Throwable thM1376exceptionOrNullimpl;
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.L$0 = flowCollector;
                this.label = 1;
                objSingle = FlowKt.single(UnlockFeatureManagerImpl.this.repository.requestKey(this.$userId, this.$brand, this.$vin, this.$model, this.$status, this.$seed, this.$idmodelv), this);
                if (objSingle != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                objSingle = obj;
            } else if (i == 2) {
                value = this.L$1;
                ResultKt.throwOnFailure(obj);
                thM1376exceptionOrNullimpl = Result.m1376exceptionOrNullimpl(value);
                if (thM1376exceptionOrNullimpl != null) {
                    Result.Companion companion = Result.INSTANCE;
                    Result resultM1372boximpl = Result.m1372boximpl(Result.m1373constructorimpl(ResultKt.createFailure(thM1376exceptionOrNullimpl)));
                    this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                    this.L$1 = value;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(thM1376exceptionOrNullimpl);
                    this.I$0 = 0;
                    this.label = 3;
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            value = ((Result) objSingle).getValue();
            if (Result.m1380isSuccessimpl(value)) {
                RequestKeyResponse requestKeyResponse = (RequestKeyResponse) value;
                Result.Companion companion2 = Result.INSTANCE;
                Result resultM1372boximpl2 = Result.m1372boximpl(Result.m1373constructorimpl(requestKeyResponse));
                this.L$0 = flowCollector;
                this.L$1 = value;
                this.L$2 = SpillingKt.nullOutSpilledVariable(requestKeyResponse);
                this.I$0 = 0;
                this.label = 2;
                if (flowCollector.emit(resultM1372boximpl2, this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            thM1376exceptionOrNullimpl = Result.m1376exceptionOrNullimpl(value);
            if (thM1376exceptionOrNullimpl != null) {
                Result.Companion companion3 = Result.INSTANCE;
                Result resultM1372boximpl3 = Result.m1372boximpl(Result.m1373constructorimpl(ResultKt.createFailure(thM1376exceptionOrNullimpl)));
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.L$1 = value;
                this.L$2 = SpillingKt.nullOutSpilledVariable(thM1376exceptionOrNullimpl);
                this.I$0 = 0;
                this.label = 3;
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.piaggio.bike.data.manager.UnlockFeatureManager
    public Flow<Result<RequestKeyResponse>> requestKey(String userId, String brand, String vin, String model, int status, String seed, Integer idmodelv) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(brand, "brand");
        Intrinsics.checkNotNullParameter(vin, "vin");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(seed, "seed");
        return FlowKt.flow(new C04051(userId, brand, vin, model, status, seed, idmodelv, null));
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.manager.UnlockFeatureManagerImpl$validateReceipt$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UnlockFeatureManager.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lkotlin/Result;", "Lcom/piaggio/bike/data/model/response/ValidateReceiptResponse;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.manager.UnlockFeatureManagerImpl$validateReceipt$1", f = "UnlockFeatureManager.kt", i = {0, 1, 1, 1, 2, 2, 2}, l = {132, 135, 138}, m = "invokeSuspend", n = {"$this$flow", "$this$flow", "it", "$i$a$-onSuccess-UnlockFeatureManagerImpl$validateReceipt$1$1", "$this$flow", "it", "$i$a$-onFailure-UnlockFeatureManagerImpl$validateReceipt$1$2"}, nl = {133, 136, 139}, s = {"L$0", "L$0", "L$2", "I$0", "L$0", "L$2", "I$0"}, v = 2)
    static final class C04061 extends SuspendLambda implements Function2<FlowCollector<? super Result<? extends ValidateReceiptResponse>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $brand;
        final /* synthetic */ Integer $idmodelv;
        final /* synthetic */ String $model;
        final /* synthetic */ String $packageName;
        final /* synthetic */ String $productId;
        final /* synthetic */ String $purchaseToken;
        final /* synthetic */ String $userId;
        final /* synthetic */ String $vin;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04061(String str, String str2, String str3, String str4, String str5, String str6, String str7, Integer num, Continuation<? super C04061> continuation) {
            super(2, continuation);
            this.$userId = str;
            this.$brand = str2;
            this.$vin = str3;
            this.$model = str4;
            this.$packageName = str5;
            this.$productId = str6;
            this.$purchaseToken = str7;
            this.$idmodelv = num;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04061 c04061 = UnlockFeatureManagerImpl.this.new C04061(this.$userId, this.$brand, this.$vin, this.$model, this.$packageName, this.$productId, this.$purchaseToken, this.$idmodelv, continuation);
            c04061.L$0 = obj;
            return c04061;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super Result<? extends ValidateReceiptResponse>> flowCollector, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super Result<ValidateReceiptResponse>>) flowCollector, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(FlowCollector<? super Result<ValidateReceiptResponse>> flowCollector, Continuation<? super Unit> continuation) {
            return ((C04061) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x00ac  */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x00d0, code lost:
        
            if (r1.emit(r7, r17) == r2) goto L24;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object objSingle;
            Object value;
            Throwable thM1376exceptionOrNullimpl;
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.L$0 = flowCollector;
                this.label = 1;
                objSingle = FlowKt.single(UnlockFeatureManagerImpl.this.repository.validateReceipt(this.$userId, this.$brand, this.$vin, this.$model, this.$packageName, this.$productId, this.$purchaseToken, this.$idmodelv), this);
                if (objSingle != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                objSingle = obj;
            } else if (i == 2) {
                value = this.L$1;
                ResultKt.throwOnFailure(obj);
                thM1376exceptionOrNullimpl = Result.m1376exceptionOrNullimpl(value);
                if (thM1376exceptionOrNullimpl != null) {
                    Result.Companion companion = Result.INSTANCE;
                    Result resultM1372boximpl = Result.m1372boximpl(Result.m1373constructorimpl(ResultKt.createFailure(thM1376exceptionOrNullimpl)));
                    this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                    this.L$1 = value;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(thM1376exceptionOrNullimpl);
                    this.I$0 = 0;
                    this.label = 3;
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            value = ((Result) objSingle).getValue();
            if (Result.m1380isSuccessimpl(value)) {
                ValidateReceiptResponse validateReceiptResponse = (ValidateReceiptResponse) value;
                FeatureStatusCacheManager.INSTANCE.getShared().cacheFeatures(validateReceiptResponse.getStatus(), validateReceiptResponse.getFeatureStatus());
                Result.Companion companion2 = Result.INSTANCE;
                Result resultM1372boximpl2 = Result.m1372boximpl(Result.m1373constructorimpl(validateReceiptResponse));
                this.L$0 = flowCollector;
                this.L$1 = value;
                this.L$2 = SpillingKt.nullOutSpilledVariable(validateReceiptResponse);
                this.I$0 = 0;
                this.label = 2;
                if (flowCollector.emit(resultM1372boximpl2, this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            thM1376exceptionOrNullimpl = Result.m1376exceptionOrNullimpl(value);
            if (thM1376exceptionOrNullimpl != null) {
                Result.Companion companion3 = Result.INSTANCE;
                Result resultM1372boximpl3 = Result.m1372boximpl(Result.m1373constructorimpl(ResultKt.createFailure(thM1376exceptionOrNullimpl)));
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.L$1 = value;
                this.L$2 = SpillingKt.nullOutSpilledVariable(thM1376exceptionOrNullimpl);
                this.I$0 = 0;
                this.label = 3;
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.piaggio.bike.data.manager.UnlockFeatureManager
    public Flow<Result<ValidateReceiptResponse>> validateReceipt(String userId, String brand, String vin, String model, String packageName, String productId, String purchaseToken, Integer idmodelv) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(brand, "brand");
        Intrinsics.checkNotNullParameter(vin, "vin");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(purchaseToken, "purchaseToken");
        return FlowKt.flow(new C04061(userId, brand, vin, model, packageName, productId, purchaseToken, idmodelv, null));
    }
}
