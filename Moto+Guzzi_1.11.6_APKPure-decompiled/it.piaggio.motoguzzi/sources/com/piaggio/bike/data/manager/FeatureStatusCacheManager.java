package com.piaggio.bike.data.manager;

import android.content.Context;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.piaggio.bike.BuildConfig;
import com.piaggio.bike.PiaggioApplication;
import com.piaggio.bike.core.di.module.ManagerModule;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.model.AdvancedFeatureStatus;
import com.piaggio.bike.data.model.response.CheckDashboardStatusResponse;
import com.piaggio.bike.data.model.response.RequestKeyResponse;
import dagger.hilt.android.EntryPointAccessors;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.flow.FlowCollector;
import timber.log.Timber;

/* JADX INFO: compiled from: UnlockFeatureManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 32\u00020\u0001:\u00013B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\f2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00060\"J\u0006\u0010#\u001a\u00020\u001fJq\u0010$\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020\u00132\u0006\u0010&\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\f2\b\u0010(\u001a\u0004\u0018\u00010\f2\u0010\b\u0002\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\"2\b\u0010*\u001a\u0004\u0018\u00010\f2\u001e\u0010+\u001a\u001a\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u001f0,¢\u0006\u0002\u0010.JW\u0010/\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020\u00132\u0006\u0010&\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\f2\u0006\u00100\u001a\u00020\u00132\b\u0010*\u001a\u0004\u0018\u00010\f2\u0018\u0010+\u001a\u0014\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u001f01¢\u0006\u0002\u00102R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001b\u0010\u0018\u001a\u00020\u00198FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001a\u0010\u001b¨\u00064"}, d2 = {"Lcom/piaggio/bike/data/manager/FeatureStatusCacheManager;", "", "<init>", "()V", "cachedfeatures", "", "Lcom/piaggio/bike/data/model/AdvancedFeatureStatus;", "getCachedfeatures", "()Ljava/util/List;", "setCachedfeatures", "(Ljava/util/List;)V", "cachedStatus", "", "getCachedStatus", "()Ljava/lang/Integer;", "setCachedStatus", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "brand", "", "getBrand", "()Ljava/lang/String;", "setBrand", "(Ljava/lang/String;)V", "unlockFeatureManager", "Lcom/piaggio/bike/data/manager/UnlockFeatureManager;", "getUnlockFeatureManager", "()Lcom/piaggio/bike/data/manager/UnlockFeatureManager;", "unlockFeatureManager$delegate", "Lkotlin/Lazy;", "cacheFeatures", "", "status", "features", "", "clearCachedFeatures", "compareStatus", "userId", "vin", DeviceRequestsHelper.DEVICE_INFO_MODEL, "submodel", "installedHardware", "idmodelv", "callback", "Lkotlin/Function3;", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Integer;Ljava/util/List;Ljava/lang/Integer;Lkotlin/jvm/functions/Function3;)V", "fetchKey", "seed", "Lkotlin/Function2;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FeatureStatusCacheManager {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final FeatureStatusCacheManager shared = new FeatureStatusCacheManager();
    private String brand;
    private Integer cachedStatus;
    private List<AdvancedFeatureStatus> cachedfeatures = new ArrayList();

    /* JADX INFO: renamed from: unlockFeatureManager$delegate, reason: from kotlin metadata */
    private final Lazy unlockFeatureManager;

    private FeatureStatusCacheManager() {
        String lowerCase = BuildConfig.FLAVOR.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        this.brand = lowerCase;
        this.unlockFeatureManager = LazyKt.lazy(new Function0() { // from class: com.piaggio.bike.data.manager.FeatureStatusCacheManager$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FeatureStatusCacheManager.unlockFeatureManager_delegate$lambda$0();
            }
        });
    }

    public final List<AdvancedFeatureStatus> getCachedfeatures() {
        return this.cachedfeatures;
    }

    public final void setCachedfeatures(List<AdvancedFeatureStatus> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.cachedfeatures = list;
    }

    public final Integer getCachedStatus() {
        return this.cachedStatus;
    }

    public final void setCachedStatus(Integer num) {
        this.cachedStatus = num;
    }

    public final String getBrand() {
        return this.brand;
    }

    public final void setBrand(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.brand = str;
    }

    public final UnlockFeatureManager getUnlockFeatureManager() {
        return (UnlockFeatureManager) this.unlockFeatureManager.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UnlockFeatureManager unlockFeatureManager_delegate$lambda$0() {
        Context applicationContext = PiaggioApplication.INSTANCE.getInstance().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext);
        return ((ManagerModule.UnlockFeatureManagerEntryPoint) EntryPointAccessors.fromApplication(applicationContext, ManagerModule.UnlockFeatureManagerEntryPoint.class)).unlockFeatureManager();
    }

    public final void cacheFeatures(int status, List<AdvancedFeatureStatus> features) {
        Intrinsics.checkNotNullParameter(features, "features");
        this.cachedfeatures = CollectionsKt.toMutableList((Collection) features);
        this.cachedStatus = Integer.valueOf(status);
    }

    public final void clearCachedFeatures() {
        this.cachedfeatures.clear();
        this.cachedStatus = null;
    }

    public final void compareStatus(String userId, String vin, String model, int status, Integer submodel, List<String> installedHardware, Integer idmodelv, Function3<? super Boolean, ? super Integer, ? super Integer, Unit> callback) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(vin, "vin");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Integer num = this.cachedStatus;
        if (num == null) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new AnonymousClass2(userId, vin, model, submodel, status, installedHardware, idmodelv, callback, null), 3, null);
            return;
        }
        int iIntValue = num.intValue();
        for (AdvancedFeatureStatus advancedFeatureStatus : this.cachedfeatures) {
            if (advancedFeatureStatus.isAppOnlyFeature()) {
                DataManager.INSTANCE.updateNonDashboardVehicleFeature(advancedFeatureStatus.getAndroidSKU(), advancedFeatureStatus.getStatus());
            }
        }
        callback.invoke(Boolean.valueOf(iIntValue != status), Integer.valueOf(iIntValue), -1);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.manager.FeatureStatusCacheManager$compareStatus$2, reason: invalid class name */
    /* JADX INFO: compiled from: UnlockFeatureManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.manager.FeatureStatusCacheManager$compareStatus$2", f = "UnlockFeatureManager.kt", i = {1}, l = {192, 217}, m = "invokeSuspend", n = {"e"}, nl = {215, 221}, s = {"L$0"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function3<Boolean, Integer, Integer, Unit> $callback;
        final /* synthetic */ Integer $idmodelv;
        final /* synthetic */ List<String> $installedHardware;
        final /* synthetic */ String $model;
        final /* synthetic */ int $status;
        final /* synthetic */ Integer $submodel;
        final /* synthetic */ String $userId;
        final /* synthetic */ String $vin;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(String str, String str2, String str3, Integer num, int i, List<String> list, Integer num2, Function3<? super Boolean, ? super Integer, ? super Integer, Unit> function3, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$userId = str;
            this.$vin = str2;
            this.$model = str3;
            this.$submodel = num;
            this.$status = i;
            this.$installedHardware = list;
            this.$idmodelv = num2;
            this.$callback = function3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FeatureStatusCacheManager.this.new AnonymousClass2(this.$userId, this.$vin, this.$model, this.$submodel, this.$status, this.$installedHardware, this.$idmodelv, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x005e, code lost:
        
            if (r12 == r1) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0080, code lost:
        
            if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.piaggio.bike.data.manager.FeatureStatusCacheManager.AnonymousClass2.C00792(r12.$callback, null), r12) == r1) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0082, code lost:
        
            return r1;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r12v10 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Timber.INSTANCE.d("Check 2", new Object[0]);
                    this.label = 1;
                    Object objCollect = FeatureStatusCacheManager.this.getUnlockFeatureManager().checkDashboardStatus(this.$userId, this.$vin, this.$model, this.$submodel, this.$status, this.$installedHardware, this.$idmodelv).collect(new AnonymousClass1(this.$status, this.$callback), this);
                    this = objCollect;
                } else {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                        this = this;
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
            } catch (Exception e) {
                this.L$0 = SpillingKt.nullOutSpilledVariable(e);
                this.label = 2;
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.piaggio.bike.data.manager.FeatureStatusCacheManager$compareStatus$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: UnlockFeatureManager.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        static final class AnonymousClass1<T> implements FlowCollector {
            final /* synthetic */ Function3<Boolean, Integer, Integer, Unit> $callback;
            final /* synthetic */ int $status;

            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass1(int i, Function3<? super Boolean, ? super Integer, ? super Integer, Unit> function3) {
                this.$status = i;
                this.$callback = function3;
            }

            /* JADX WARN: Code duplicated, block: B:25:0x0099  */
            /* JADX WARN: Code duplicated, block: B:7:0x0014  */
            /* JADX WARN: Code restructure failed: missing block: B:26:0x00bc, code lost:
            
                if (kotlinx.coroutines.BuildersKt.withContext(r6, r7, r0) == r1) goto L27;
             */
            @Override // kotlinx.coroutines.flow.FlowCollector
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(Object obj, Continuation<? super Unit> continuation) {
                FeatureStatusCacheManager$compareStatus$2$1$emit$1 featureStatusCacheManager$compareStatus$2$1$emit$1;
                Object value;
                Object obj2;
                Object obj3;
                Function3<Boolean, Integer, Integer, Unit> function3;
                Throwable thM1376exceptionOrNullimpl;
                if (continuation instanceof FeatureStatusCacheManager$compareStatus$2$1$emit$1) {
                    featureStatusCacheManager$compareStatus$2$1$emit$1 = (FeatureStatusCacheManager$compareStatus$2$1$emit$1) continuation;
                    if ((featureStatusCacheManager$compareStatus$2$1$emit$1.label & Integer.MIN_VALUE) != 0) {
                        featureStatusCacheManager$compareStatus$2$1$emit$1.label -= Integer.MIN_VALUE;
                    } else {
                        featureStatusCacheManager$compareStatus$2$1$emit$1 = new FeatureStatusCacheManager$compareStatus$2$1$emit$1(this, continuation);
                    }
                } else {
                    featureStatusCacheManager$compareStatus$2$1$emit$1 = new FeatureStatusCacheManager$compareStatus$2$1$emit$1(this, continuation);
                }
                Object obj4 = featureStatusCacheManager$compareStatus$2$1$emit$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = featureStatusCacheManager$compareStatus$2$1$emit$1.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj4);
                    value = ((Result) obj).getValue();
                    int i2 = this.$status;
                    Function3<Boolean, Integer, Integer, Unit> function4 = this.$callback;
                    if (!Result.m1380isSuccessimpl(value)) {
                        function3 = this.$callback;
                        thM1376exceptionOrNullimpl = Result.m1376exceptionOrNullimpl(value);
                        if (thM1376exceptionOrNullimpl != null) {
                            MainCoroutineDispatcher main = Dispatchers.getMain();
                            FeatureStatusCacheManager$compareStatus$2$1$2$1 featureStatusCacheManager$compareStatus$2$1$2$1 = new FeatureStatusCacheManager$compareStatus$2$1$2$1(function3, null);
                            featureStatusCacheManager$compareStatus$2$1$emit$1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                            featureStatusCacheManager$compareStatus$2$1$emit$1.L$1 = value;
                            featureStatusCacheManager$compareStatus$2$1$emit$1.L$2 = SpillingKt.nullOutSpilledVariable(thM1376exceptionOrNullimpl);
                            featureStatusCacheManager$compareStatus$2$1$emit$1.I$0 = 0;
                            featureStatusCacheManager$compareStatus$2$1$emit$1.label = 2;
                        }
                        return Unit.INSTANCE;
                    }
                    CheckDashboardStatusResponse checkDashboardStatusResponse = (CheckDashboardStatusResponse) value;
                    MainCoroutineDispatcher main2 = Dispatchers.getMain();
                    FeatureStatusCacheManager$compareStatus$2$1$1$1 featureStatusCacheManager$compareStatus$2$1$1$1 = new FeatureStatusCacheManager$compareStatus$2$1$1$1(checkDashboardStatusResponse, i2, function4, null);
                    featureStatusCacheManager$compareStatus$2$1$emit$1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                    featureStatusCacheManager$compareStatus$2$1$emit$1.L$1 = value;
                    featureStatusCacheManager$compareStatus$2$1$emit$1.L$2 = SpillingKt.nullOutSpilledVariable(checkDashboardStatusResponse);
                    featureStatusCacheManager$compareStatus$2$1$emit$1.I$0 = 0;
                    featureStatusCacheManager$compareStatus$2$1$emit$1.label = 1;
                    if (BuildersKt.withContext(main2, featureStatusCacheManager$compareStatus$2$1$1$1, featureStatusCacheManager$compareStatus$2$1$emit$1) != coroutine_suspended) {
                        obj2 = obj;
                        obj3 = value;
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    int i3 = featureStatusCacheManager$compareStatus$2$1$emit$1.I$0;
                    obj3 = featureStatusCacheManager$compareStatus$2$1$emit$1.L$1;
                    obj2 = featureStatusCacheManager$compareStatus$2$1$emit$1.L$0;
                    ResultKt.throwOnFailure(obj4);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i4 = featureStatusCacheManager$compareStatus$2$1$emit$1.I$0;
                    Object obj5 = featureStatusCacheManager$compareStatus$2$1$emit$1.L$1;
                    Object obj6 = featureStatusCacheManager$compareStatus$2$1$emit$1.L$0;
                    ResultKt.throwOnFailure(obj4);
                }
                return Unit.INSTANCE;
                value = obj3;
                obj = obj2;
                function3 = this.$callback;
                thM1376exceptionOrNullimpl = Result.m1376exceptionOrNullimpl(value);
                if (thM1376exceptionOrNullimpl != null) {
                    MainCoroutineDispatcher main3 = Dispatchers.getMain();
                    FeatureStatusCacheManager$compareStatus$2$1$2$1 featureStatusCacheManager$compareStatus$2$1$2$2 = new FeatureStatusCacheManager$compareStatus$2$1$2$1(function3, null);
                    featureStatusCacheManager$compareStatus$2$1$emit$1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                    featureStatusCacheManager$compareStatus$2$1$emit$1.L$1 = value;
                    featureStatusCacheManager$compareStatus$2$1$emit$1.L$2 = SpillingKt.nullOutSpilledVariable(thM1376exceptionOrNullimpl);
                    featureStatusCacheManager$compareStatus$2$1$emit$1.I$0 = 0;
                    featureStatusCacheManager$compareStatus$2$1$emit$1.label = 2;
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.piaggio.bike.data.manager.FeatureStatusCacheManager$compareStatus$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: UnlockFeatureManager.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.piaggio.bike.data.manager.FeatureStatusCacheManager$compareStatus$2$2", f = "UnlockFeatureManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        static final class C00792 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Function3<Boolean, Integer, Integer, Unit> $callback;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C00792(Function3<? super Boolean, ? super Integer, ? super Integer, Unit> function3, Continuation<? super C00792> continuation) {
                super(2, continuation);
                this.$callback = function3;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00792(this.$callback, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C00792) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$callback.invoke(Boxing.boxBoolean(false), Boxing.boxInt(0), Boxing.boxInt(5));
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.manager.FeatureStatusCacheManager$fetchKey$1, reason: invalid class name */
    /* JADX INFO: compiled from: UnlockFeatureManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.manager.FeatureStatusCacheManager$fetchKey$1", f = "UnlockFeatureManager.kt", i = {1}, l = {229, 245}, m = "invokeSuspend", n = {"e"}, nl = {243, 249}, s = {"L$0"}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<String, Integer, Unit> $callback;
        final /* synthetic */ Integer $idmodelv;
        final /* synthetic */ String $model;
        final /* synthetic */ String $seed;
        final /* synthetic */ int $status;
        final /* synthetic */ String $userId;
        final /* synthetic */ String $vin;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(String str, String str2, String str3, int i, String str4, Integer num, Function2<? super String, ? super Integer, Unit> function2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$userId = str;
            this.$vin = str2;
            this.$model = str3;
            this.$status = i;
            this.$seed = str4;
            this.$idmodelv = num;
            this.$callback = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FeatureStatusCacheManager.this.new AnonymousClass1(this.$userId, this.$vin, this.$model, this.$status, this.$seed, this.$idmodelv, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0056, code lost:
        
            if (r12 == r1) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0078, code lost:
        
            if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.piaggio.bike.data.manager.FeatureStatusCacheManager.AnonymousClass1.AnonymousClass2(r12.$callback, null), r12) == r1) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x007a, code lost:
        
            return r1;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r12v10 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    Object objCollect = FeatureStatusCacheManager.this.getUnlockFeatureManager().requestKey(this.$userId, FeatureStatusCacheManager.this.getBrand(), this.$vin, this.$model, this.$status, this.$seed, this.$idmodelv).collect(new C00801(this.$callback), this);
                    this = objCollect;
                } else {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                        this = this;
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
            } catch (Exception e) {
                this.L$0 = SpillingKt.nullOutSpilledVariable(e);
                this.label = 2;
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.piaggio.bike.data.manager.FeatureStatusCacheManager$fetchKey$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: UnlockFeatureManager.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        static final class C00801<T> implements FlowCollector {
            final /* synthetic */ Function2<String, Integer, Unit> $callback;

            /* JADX WARN: Multi-variable type inference failed */
            C00801(Function2<? super String, ? super Integer, Unit> function2) {
                this.$callback = function2;
            }

            /* JADX WARN: Code duplicated, block: B:25:0x0097  */
            /* JADX WARN: Code duplicated, block: B:7:0x0014  */
            /* JADX WARN: Code restructure failed: missing block: B:26:0x00ba, code lost:
            
                if (kotlinx.coroutines.BuildersKt.withContext(r6, r7, r0) == r1) goto L27;
             */
            @Override // kotlinx.coroutines.flow.FlowCollector
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(Object obj, Continuation<? super Unit> continuation) {
                FeatureStatusCacheManager$fetchKey$1$1$emit$1 featureStatusCacheManager$fetchKey$1$1$emit$1;
                Object value;
                Object obj2;
                Object obj3;
                Function2<String, Integer, Unit> function2;
                Throwable thM1376exceptionOrNullimpl;
                if (continuation instanceof FeatureStatusCacheManager$fetchKey$1$1$emit$1) {
                    featureStatusCacheManager$fetchKey$1$1$emit$1 = (FeatureStatusCacheManager$fetchKey$1$1$emit$1) continuation;
                    if ((featureStatusCacheManager$fetchKey$1$1$emit$1.label & Integer.MIN_VALUE) != 0) {
                        featureStatusCacheManager$fetchKey$1$1$emit$1.label -= Integer.MIN_VALUE;
                    } else {
                        featureStatusCacheManager$fetchKey$1$1$emit$1 = new FeatureStatusCacheManager$fetchKey$1$1$emit$1(this, continuation);
                    }
                } else {
                    featureStatusCacheManager$fetchKey$1$1$emit$1 = new FeatureStatusCacheManager$fetchKey$1$1$emit$1(this, continuation);
                }
                Object obj4 = featureStatusCacheManager$fetchKey$1$1$emit$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = featureStatusCacheManager$fetchKey$1$1$emit$1.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj4);
                    value = ((Result) obj).getValue();
                    Function2<String, Integer, Unit> function3 = this.$callback;
                    if (!Result.m1380isSuccessimpl(value)) {
                        function2 = this.$callback;
                        thM1376exceptionOrNullimpl = Result.m1376exceptionOrNullimpl(value);
                        if (thM1376exceptionOrNullimpl != null) {
                            MainCoroutineDispatcher main = Dispatchers.getMain();
                            FeatureStatusCacheManager$fetchKey$1$1$2$1 featureStatusCacheManager$fetchKey$1$1$2$1 = new FeatureStatusCacheManager$fetchKey$1$1$2$1(function2, null);
                            featureStatusCacheManager$fetchKey$1$1$emit$1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                            featureStatusCacheManager$fetchKey$1$1$emit$1.L$1 = value;
                            featureStatusCacheManager$fetchKey$1$1$emit$1.L$2 = SpillingKt.nullOutSpilledVariable(thM1376exceptionOrNullimpl);
                            featureStatusCacheManager$fetchKey$1$1$emit$1.I$0 = 0;
                            featureStatusCacheManager$fetchKey$1$1$emit$1.label = 2;
                        }
                        return Unit.INSTANCE;
                    }
                    RequestKeyResponse requestKeyResponse = (RequestKeyResponse) value;
                    MainCoroutineDispatcher main2 = Dispatchers.getMain();
                    FeatureStatusCacheManager$fetchKey$1$1$1$1 featureStatusCacheManager$fetchKey$1$1$1$1 = new FeatureStatusCacheManager$fetchKey$1$1$1$1(function3, requestKeyResponse, null);
                    featureStatusCacheManager$fetchKey$1$1$emit$1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                    featureStatusCacheManager$fetchKey$1$1$emit$1.L$1 = value;
                    featureStatusCacheManager$fetchKey$1$1$emit$1.L$2 = SpillingKt.nullOutSpilledVariable(requestKeyResponse);
                    featureStatusCacheManager$fetchKey$1$1$emit$1.I$0 = 0;
                    featureStatusCacheManager$fetchKey$1$1$emit$1.label = 1;
                    if (BuildersKt.withContext(main2, featureStatusCacheManager$fetchKey$1$1$1$1, featureStatusCacheManager$fetchKey$1$1$emit$1) != coroutine_suspended) {
                        obj2 = obj;
                        obj3 = value;
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    int i2 = featureStatusCacheManager$fetchKey$1$1$emit$1.I$0;
                    obj3 = featureStatusCacheManager$fetchKey$1$1$emit$1.L$1;
                    obj2 = featureStatusCacheManager$fetchKey$1$1$emit$1.L$0;
                    ResultKt.throwOnFailure(obj4);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i3 = featureStatusCacheManager$fetchKey$1$1$emit$1.I$0;
                    Object obj5 = featureStatusCacheManager$fetchKey$1$1$emit$1.L$1;
                    Object obj6 = featureStatusCacheManager$fetchKey$1$1$emit$1.L$0;
                    ResultKt.throwOnFailure(obj4);
                }
                return Unit.INSTANCE;
                value = obj3;
                obj = obj2;
                function2 = this.$callback;
                thM1376exceptionOrNullimpl = Result.m1376exceptionOrNullimpl(value);
                if (thM1376exceptionOrNullimpl != null) {
                    MainCoroutineDispatcher main3 = Dispatchers.getMain();
                    FeatureStatusCacheManager$fetchKey$1$1$2$1 featureStatusCacheManager$fetchKey$1$1$2$2 = new FeatureStatusCacheManager$fetchKey$1$1$2$1(function2, null);
                    featureStatusCacheManager$fetchKey$1$1$emit$1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                    featureStatusCacheManager$fetchKey$1$1$emit$1.L$1 = value;
                    featureStatusCacheManager$fetchKey$1$1$emit$1.L$2 = SpillingKt.nullOutSpilledVariable(thM1376exceptionOrNullimpl);
                    featureStatusCacheManager$fetchKey$1$1$emit$1.I$0 = 0;
                    featureStatusCacheManager$fetchKey$1$1$emit$1.label = 2;
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.piaggio.bike.data.manager.FeatureStatusCacheManager$fetchKey$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: UnlockFeatureManager.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.piaggio.bike.data.manager.FeatureStatusCacheManager$fetchKey$1$2", f = "UnlockFeatureManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Function2<String, Integer, Unit> $callback;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass2(Function2<? super String, ? super Integer, Unit> function2, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$callback = function2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.$callback, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$callback.invoke("", Boxing.boxInt(-1));
                return Unit.INSTANCE;
            }
        }
    }

    public final void fetchKey(String userId, String vin, String model, int status, String seed, Integer idmodelv, Function2<? super String, ? super Integer, Unit> callback) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(vin, "vin");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(seed, "seed");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new AnonymousClass1(userId, vin, model, status, seed, idmodelv, callback, null), 3, null);
    }

    /* JADX INFO: compiled from: UnlockFeatureManager.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/data/manager/FeatureStatusCacheManager$Companion;", "", "<init>", "()V", "shared", "Lcom/piaggio/bike/data/manager/FeatureStatusCacheManager;", "getShared", "()Lcom/piaggio/bike/data/manager/FeatureStatusCacheManager;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final FeatureStatusCacheManager getShared() {
            return FeatureStatusCacheManager.shared;
        }
    }
}
