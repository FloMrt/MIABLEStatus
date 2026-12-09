package com.piaggio.bike.data.manager;

import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.local.NavigatorLicenseLocalDataSource;
import com.piaggio.bike.data.model.NavigatorLicense;
import com.piaggio.bike.data.remote.NavigatorLicenseRemoteDataSource;
import com.piaggio.bike.data.vehicle.VehicleModel;
import com.piaggio.bike.database.entities.Vehicle;
import com.piaggio.bike.utils.InAppConsumer;
import java.util.Calendar;
import java.util.Date;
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
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import timber.log.Timber;

/* JADX INFO: compiled from: NavigatorLicenseManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\b\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002J$\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010\u0013J&\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u000f2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000bH\u0016J6\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u000f2\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u000bH\u0016JF\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00180\u000f2\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u000bH\u0016J\u0016\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00150\u000f2\u0006\u0010\u0011\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/piaggio/bike/data/manager/NavigatorLicenseManagerImpl;", "Lcom/piaggio/bike/data/manager/NavigatorLicenseManager;", "navigatorLicenseRemoteDataSource", "Lcom/piaggio/bike/data/remote/NavigatorLicenseRemoteDataSource;", "navigatorLicenseLocalDataSource", "Lcom/piaggio/bike/data/local/NavigatorLicenseLocalDataSource;", "inAppConsumer", "Lcom/piaggio/bike/utils/InAppConsumer;", "<init>", "(Lcom/piaggio/bike/data/remote/NavigatorLicenseRemoteDataSource;Lcom/piaggio/bike/data/local/NavigatorLicenseLocalDataSource;Lcom/piaggio/bike/utils/InAppConsumer;)V", "renewingTransactionToken", "", "getCorrectVID", "vid", "hasPendingNavigatorLicense", "Lkotlinx/coroutines/flow/Flow;", "", "originalVID", "userId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getNavigatorLicense", "Lcom/piaggio/bike/data/model/NavigatorLicense;", "brandId", "createNavigatorLicense", "", "ts", "", "modelId", "renewNavigatorLicense", "licenseId", "packageName", "productId", "purchasedToken", "getNavigatorLicenseObserver", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NavigatorLicenseManagerImpl implements NavigatorLicenseManager {
    private final InAppConsumer inAppConsumer;
    private final NavigatorLicenseLocalDataSource navigatorLicenseLocalDataSource;
    private final NavigatorLicenseRemoteDataSource navigatorLicenseRemoteDataSource;
    private String renewingTransactionToken;

    /* JADX INFO: renamed from: com.piaggio.bike.data.manager.NavigatorLicenseManagerImpl$hasPendingNavigatorLicense$1, reason: invalid class name */
    /* JADX INFO: compiled from: NavigatorLicenseManager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.manager.NavigatorLicenseManagerImpl", f = "NavigatorLicenseManager.kt", i = {0, 0, 0}, l = {54}, m = "hasPendingNavigatorLicense", n = {"originalVID", "userId", "vid"}, nl = {55}, s = {"L$0", "L$1", "L$2"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NavigatorLicenseManagerImpl.this.hasPendingNavigatorLicense(null, null, this);
        }
    }

    @Inject
    public NavigatorLicenseManagerImpl(NavigatorLicenseRemoteDataSource navigatorLicenseRemoteDataSource, NavigatorLicenseLocalDataSource navigatorLicenseLocalDataSource, InAppConsumer inAppConsumer) {
        Intrinsics.checkNotNullParameter(navigatorLicenseRemoteDataSource, "navigatorLicenseRemoteDataSource");
        Intrinsics.checkNotNullParameter(navigatorLicenseLocalDataSource, "navigatorLicenseLocalDataSource");
        Intrinsics.checkNotNullParameter(inAppConsumer, "inAppConsumer");
        this.navigatorLicenseRemoteDataSource = navigatorLicenseRemoteDataSource;
        this.navigatorLicenseLocalDataSource = navigatorLicenseLocalDataSource;
        this.inAppConsumer = inAppConsumer;
        this.renewingTransactionToken = "";
    }

    private final String getCorrectVID(String vid) {
        String realVin;
        VehicleModel associatedVehicleModel = DataManager.INSTANCE.getAssociatedVehicleModel();
        if (!(associatedVehicleModel != null ? Intrinsics.areEqual((Object) associatedVehicleModel.isPMP4(), (Object) true) : false)) {
            return vid;
        }
        Vehicle associatedVehicle = DataManager.INSTANCE.getAssociatedVehicle();
        if (associatedVehicle == null || (realVin = associatedVehicle.getRealVin()) == null) {
            realVin = "";
        }
        return vid + "_" + realVin;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.piaggio.bike.data.manager.NavigatorLicenseManager
    public Object hasPendingNavigatorLicense(String str, String str2, Continuation<? super Flow<Boolean>> continuation) {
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
        Object navigatorLicense = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(navigatorLicense);
            String correctVID = getCorrectVID(str);
            NavigatorLicenseLocalDataSource navigatorLicenseLocalDataSource = this.navigatorLicenseLocalDataSource;
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(correctVID);
            anonymousClass1.label = 1;
            navigatorLicense = navigatorLicenseLocalDataSource.getNavigatorLicense(correctVID, str2, anonymousClass1);
            if (navigatorLicense == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(navigatorLicense);
        }
        NavigatorLicense navigatorLicense2 = (NavigatorLicense) navigatorLicense;
        if (navigatorLicense2 != null) {
            Timber.INSTANCE.d("license hasPendingNavigatorLicense " + navigatorLicense2.getStatus(), new Object[0]);
            Flow flowFlowOf = FlowKt.flowOf(Boxing.boxBoolean(navigatorLicense2.isPending()));
            if (flowFlowOf != null) {
                return flowFlowOf;
            }
        }
        return FlowKt.flowOf(Boxing.boxBoolean(false));
    }

    @Override // com.piaggio.bike.data.manager.NavigatorLicenseManager
    public Flow<NavigatorLicense> getNavigatorLicense(String originalVID, String userId, String brandId) {
        Intrinsics.checkNotNullParameter(originalVID, "originalVID");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(brandId, "brandId");
        String correctVID = getCorrectVID(originalVID);
        return FlowKt.m2928catch(FlowKt.transformLatest(this.navigatorLicenseRemoteDataSource.getNavigatorLicense(correctVID, brandId, userId), new NavigatorLicenseManagerImpl$getNavigatorLicense$$inlined$flatMapLatest$1(null, this, correctVID, userId, brandId)), new AnonymousClass2(correctVID, userId, null));
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.manager.NavigatorLicenseManagerImpl$getNavigatorLicense$2, reason: invalid class name */
    /* JADX INFO: compiled from: NavigatorLicenseManager.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/piaggio/bike/data/model/NavigatorLicense;", "throwable", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.manager.NavigatorLicenseManagerImpl$getNavigatorLicense$2", f = "NavigatorLicenseManager.kt", i = {0, 0, 1, 1, 1}, l = {151, 152}, m = "invokeSuspend", n = {"$this$catch", "throwable", "$this$catch", "throwable", "navigatorLicense"}, nl = {152, 153}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function3<FlowCollector<? super NavigatorLicense>, Throwable, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $userId;
        final /* synthetic */ String $vid;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, String str2, Continuation<? super AnonymousClass2> continuation) {
            super(3, continuation);
            this.$vid = str;
            this.$userId = str2;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector<? super NavigatorLicense> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            AnonymousClass2 anonymousClass2 = NavigatorLicenseManagerImpl.this.new AnonymousClass2(this.$vid, this.$userId, continuation);
            anonymousClass2.L$0 = flowCollector;
            anonymousClass2.L$1 = th;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x006b, code lost:
        
            if (r0.emit(r9, r8) == r2) goto L17;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Throwable th = (Throwable) this.L$1;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Timber.INSTANCE.e(th);
                this.L$0 = flowCollector;
                this.L$1 = th;
                this.label = 1;
                obj = NavigatorLicenseManagerImpl.this.navigatorLicenseLocalDataSource.getNavigatorLicense(this.$vid, this.$userId, this);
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
            NavigatorLicense navigatorLicense = (NavigatorLicense) obj;
            if (navigatorLicense == null) {
                throw th;
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(th);
            this.L$2 = SpillingKt.nullOutSpilledVariable(navigatorLicense);
            this.label = 2;
        }
    }

    @Override // com.piaggio.bike.data.manager.NavigatorLicenseManager
    public Flow<Unit> createNavigatorLicense(final String userId, String brandId, String originalVID, long ts, String modelId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(brandId, "brandId");
        Intrinsics.checkNotNullParameter(originalVID, "originalVID");
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        final Flow<NavigatorLicense> flowCreateNavigatorLicense = this.navigatorLicenseRemoteDataSource.createNavigatorLicense(userId, brandId, getCorrectVID(originalVID), ts, modelId);
        return new Flow<Unit>() { // from class: com.piaggio.bike.data.manager.NavigatorLicenseManagerImpl$createNavigatorLicense$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Unit> flowCollector, Continuation continuation) {
                Object objCollect = flowCreateNavigatorLicense.collect(new AnonymousClass2(flowCollector, this, userId), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.data.manager.NavigatorLicenseManagerImpl$createNavigatorLicense$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;
                final /* synthetic */ String $userId$inlined;
                final /* synthetic */ NavigatorLicenseManagerImpl this$0;

                /* JADX INFO: renamed from: com.piaggio.bike.data.manager.NavigatorLicenseManagerImpl$createNavigatorLicense$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.data.manager.NavigatorLicenseManagerImpl$createNavigatorLicense$$inlined$map$1$2", f = "NavigatorLicenseManager.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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

                public AnonymousClass2(FlowCollector flowCollector, NavigatorLicenseManagerImpl navigatorLicenseManagerImpl, String str) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = navigatorLicenseManagerImpl;
                    this.$userId$inlined = str;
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
                        this.this$0.navigatorLicenseLocalDataSource.updateNavigatorLicense((NavigatorLicense) obj, this.$userId$inlined);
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
        };
    }

    @Override // com.piaggio.bike.data.manager.NavigatorLicenseManager
    public Flow<Unit> renewNavigatorLicense(String userId, String licenseId, String brandId, String originalVID, String packageName, String productId, String purchasedToken) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(licenseId, "licenseId");
        Intrinsics.checkNotNullParameter(brandId, "brandId");
        Intrinsics.checkNotNullParameter(originalVID, "originalVID");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(purchasedToken, "purchasedToken");
        return (Flow) BuildersKt.runBlocking(Dispatchers.getIO(), new C04041(getCorrectVID(originalVID), userId, brandId, packageName, productId, purchasedToken, null));
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.manager.NavigatorLicenseManagerImpl$renewNavigatorLicense$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NavigatorLicenseManager.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlinx/coroutines/flow/Flow;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.manager.NavigatorLicenseManagerImpl$renewNavigatorLicense$1", f = "NavigatorLicenseManager.kt", i = {2}, l = {173, 173, 176}, m = "invokeSuspend", n = {"hasPendingLicense"}, nl = {173, 175, 177}, s = {"Z$0"}, v = 2)
    static final class C04041 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Flow<? extends Unit>>, Object> {
        final /* synthetic */ String $brandId;
        final /* synthetic */ String $packageName;
        final /* synthetic */ String $productId;
        final /* synthetic */ String $purchasedToken;
        final /* synthetic */ String $userId;
        final /* synthetic */ String $vid;
        boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04041(String str, String str2, String str3, String str4, String str5, String str6, Continuation<? super C04041> continuation) {
            super(2, continuation);
            this.$vid = str;
            this.$userId = str2;
            this.$brandId = str3;
            this.$packageName = str4;
            this.$productId = str5;
            this.$purchasedToken = str6;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NavigatorLicenseManagerImpl.this.new C04041(this.$vid, this.$userId, this.$brandId, this.$packageName, this.$productId, this.$purchasedToken, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Flow<? extends Unit>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Flow<Unit>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Flow<Unit>> continuation) {
            return ((C04041) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:20:0x005a  */
        /* JADX WARN: Code duplicated, block: B:23:0x0072  */
        /* JADX WARN: Code duplicated, block: B:26:0x0078  */
        /* JADX WARN: Code duplicated, block: B:28:0x0086  */
        /* JADX WARN: Code duplicated, block: B:29:0x008e  */
        /* JADX WARN: Code duplicated, block: B:33:0x00c7  */
        /* JADX WARN: Code duplicated, block: B:35:0x00e9  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objHasPendingNavigatorLicense;
            Object objFirst;
            boolean zBooleanValue;
            Object navigatorLicense;
            boolean z;
            NavigatorLicense navigatorLicense2;
            Calendar calendar;
            long timeInMillis;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    objHasPendingNavigatorLicense = obj;
                } else {
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        objFirst = obj;
                        zBooleanValue = ((Boolean) objFirst).booleanValue();
                        if (!zBooleanValue) {
                            this.Z$0 = zBooleanValue;
                            this.label = 3;
                            navigatorLicense = NavigatorLicenseManagerImpl.this.navigatorLicenseLocalDataSource.getNavigatorLicense(this.$vid, this.$userId, this);
                            if (navigatorLicense != coroutine_suspended) {
                                z = zBooleanValue;
                            }
                            return coroutine_suspended;
                        }
                        if (!zBooleanValue) {
                            final Flow<NavigatorLicense> flowRenewNavigatorLicense = NavigatorLicenseManagerImpl.this.navigatorLicenseRemoteDataSource.renewNavigatorLicense(this.$brandId, this.$userId, this.$vid, this.$packageName, this.$productId, this.$purchasedToken);
                            final NavigatorLicenseManagerImpl navigatorLicenseManagerImpl = NavigatorLicenseManagerImpl.this;
                            final String str = this.$userId;
                            return new Flow<Unit>() { // from class: com.piaggio.bike.data.manager.NavigatorLicenseManagerImpl$renewNavigatorLicense$1$invokeSuspend$$inlined$map$1
                                @Override // kotlinx.coroutines.flow.Flow
                                public Object collect(FlowCollector<? super Unit> flowCollector, Continuation continuation) {
                                    Object objCollect = flowRenewNavigatorLicense.collect(new AnonymousClass2(flowCollector, navigatorLicenseManagerImpl, str), continuation);
                                    return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: com.piaggio.bike.data.manager.NavigatorLicenseManagerImpl$renewNavigatorLicense$1$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                                /* JADX INFO: compiled from: Emitters.kt */
                                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                                public static final class AnonymousClass2<T> implements FlowCollector {
                                    final /* synthetic */ FlowCollector $this_unsafeFlow;
                                    final /* synthetic */ String $userId$inlined;
                                    final /* synthetic */ NavigatorLicenseManagerImpl this$0;

                                    /* JADX INFO: renamed from: com.piaggio.bike.data.manager.NavigatorLicenseManagerImpl$renewNavigatorLicense$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
                                    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                                    @DebugMetadata(c = "com.piaggio.bike.data.manager.NavigatorLicenseManagerImpl$renewNavigatorLicense$1$invokeSuspend$$inlined$map$1$2", f = "NavigatorLicenseManager.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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

                                    public AnonymousClass2(FlowCollector flowCollector, NavigatorLicenseManagerImpl navigatorLicenseManagerImpl, String str) {
                                        this.$this_unsafeFlow = flowCollector;
                                        this.this$0 = navigatorLicenseManagerImpl;
                                        this.$userId$inlined = str;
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
                                            this.this$0.navigatorLicenseLocalDataSource.updateNavigatorLicense((NavigatorLicense) obj, this.$userId$inlined);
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
                            };
                        }
                        return FlowKt.emptyFlow();
                    }
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z = this.Z$0;
                    ResultKt.throwOnFailure(obj);
                    navigatorLicense = obj;
                }
                navigatorLicense2 = (NavigatorLicense) navigatorLicense;
                if (navigatorLicense2 != null) {
                    NavigatorLicenseManagerImpl navigatorLicenseManagerImpl2 = NavigatorLicenseManagerImpl.this;
                    String str2 = this.$userId;
                    calendar = Calendar.getInstance();
                    if (navigatorLicense2.isExpired()) {
                        calendar.add(1, 3);
                        timeInMillis = calendar.getTimeInMillis();
                    } else {
                        Long exp = navigatorLicense2.getExp();
                        Intrinsics.checkNotNull(exp);
                        calendar.setTime(new Date(exp.longValue()));
                        calendar.add(1, 3);
                        timeInMillis = calendar.getTimeInMillis();
                    }
                    navigatorLicenseManagerImpl2.navigatorLicenseLocalDataSource.updateNavigatorLicense(NavigatorLicense.copy$default(navigatorLicense2, null, null, null, Boxing.boxLong(timeInMillis), null, null, NavigatorLicense.Status.Pending.INSTANCE, 55, null), str2);
                }
                zBooleanValue = z;
                if (!zBooleanValue) {
                    final Flow flowRenewNavigatorLicense2 = NavigatorLicenseManagerImpl.this.navigatorLicenseRemoteDataSource.renewNavigatorLicense(this.$brandId, this.$userId, this.$vid, this.$packageName, this.$productId, this.$purchasedToken);
                    final NavigatorLicenseManagerImpl navigatorLicenseManagerImpl3 = NavigatorLicenseManagerImpl.this;
                    final String str3 = this.$userId;
                    return new Flow<Unit>() { // from class: com.piaggio.bike.data.manager.NavigatorLicenseManagerImpl$renewNavigatorLicense$1$invokeSuspend$$inlined$map$1
                        @Override // kotlinx.coroutines.flow.Flow
                        public Object collect(FlowCollector<? super Unit> flowCollector, Continuation continuation) {
                            Object objCollect = flowRenewNavigatorLicense2.collect(new AnonymousClass2(flowCollector, navigatorLicenseManagerImpl3, str3), continuation);
                            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: com.piaggio.bike.data.manager.NavigatorLicenseManagerImpl$renewNavigatorLicense$1$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                        /* JADX INFO: compiled from: Emitters.kt */
                        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                        public static final class AnonymousClass2<T> implements FlowCollector {
                            final /* synthetic */ FlowCollector $this_unsafeFlow;
                            final /* synthetic */ String $userId$inlined;
                            final /* synthetic */ NavigatorLicenseManagerImpl this$0;

                            /* JADX INFO: renamed from: com.piaggio.bike.data.manager.NavigatorLicenseManagerImpl$renewNavigatorLicense$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
                            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                            @DebugMetadata(c = "com.piaggio.bike.data.manager.NavigatorLicenseManagerImpl$renewNavigatorLicense$1$invokeSuspend$$inlined$map$1$2", f = "NavigatorLicenseManager.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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

                            public AnonymousClass2(FlowCollector flowCollector, NavigatorLicenseManagerImpl navigatorLicenseManagerImpl, String str) {
                                this.$this_unsafeFlow = flowCollector;
                                this.this$0 = navigatorLicenseManagerImpl;
                                this.$userId$inlined = str;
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
                                    this.this$0.navigatorLicenseLocalDataSource.updateNavigatorLicense((NavigatorLicense) obj, this.$userId$inlined);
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
                    };
                }
                return FlowKt.emptyFlow();
            }
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            objHasPendingNavigatorLicense = NavigatorLicenseManagerImpl.this.hasPendingNavigatorLicense(this.$vid, this.$userId, this);
            if (objHasPendingNavigatorLicense != coroutine_suspended) {
            }
            return coroutine_suspended;
            this.label = 2;
            objFirst = FlowKt.first((Flow) objHasPendingNavigatorLicense, this);
            if (objFirst != coroutine_suspended) {
                zBooleanValue = ((Boolean) objFirst).booleanValue();
                if (!zBooleanValue) {
                    this.Z$0 = zBooleanValue;
                    this.label = 3;
                    navigatorLicense = NavigatorLicenseManagerImpl.this.navigatorLicenseLocalDataSource.getNavigatorLicense(this.$vid, this.$userId, this);
                    if (navigatorLicense != coroutine_suspended) {
                        z = zBooleanValue;
                        navigatorLicense2 = (NavigatorLicense) navigatorLicense;
                        if (navigatorLicense2 != null) {
                            NavigatorLicenseManagerImpl navigatorLicenseManagerImpl4 = NavigatorLicenseManagerImpl.this;
                            String str4 = this.$userId;
                            calendar = Calendar.getInstance();
                            if (navigatorLicense2.isExpired()) {
                                calendar.add(1, 3);
                                timeInMillis = calendar.getTimeInMillis();
                            } else {
                                Long exp2 = navigatorLicense2.getExp();
                                Intrinsics.checkNotNull(exp2);
                                calendar.setTime(new Date(exp2.longValue()));
                                calendar.add(1, 3);
                                timeInMillis = calendar.getTimeInMillis();
                            }
                            navigatorLicenseManagerImpl4.navigatorLicenseLocalDataSource.updateNavigatorLicense(NavigatorLicense.copy$default(navigatorLicense2, null, null, null, Boxing.boxLong(timeInMillis), null, null, NavigatorLicense.Status.Pending.INSTANCE, 55, null), str4);
                        }
                        zBooleanValue = z;
                    }
                }
                if (!zBooleanValue) {
                    final Flow flowRenewNavigatorLicense3 = NavigatorLicenseManagerImpl.this.navigatorLicenseRemoteDataSource.renewNavigatorLicense(this.$brandId, this.$userId, this.$vid, this.$packageName, this.$productId, this.$purchasedToken);
                    final NavigatorLicenseManagerImpl navigatorLicenseManagerImpl5 = NavigatorLicenseManagerImpl.this;
                    final String str5 = this.$userId;
                    return new Flow<Unit>() { // from class: com.piaggio.bike.data.manager.NavigatorLicenseManagerImpl$renewNavigatorLicense$1$invokeSuspend$$inlined$map$1
                        @Override // kotlinx.coroutines.flow.Flow
                        public Object collect(FlowCollector<? super Unit> flowCollector, Continuation continuation) {
                            Object objCollect = flowRenewNavigatorLicense3.collect(new AnonymousClass2(flowCollector, navigatorLicenseManagerImpl5, str5), continuation);
                            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: com.piaggio.bike.data.manager.NavigatorLicenseManagerImpl$renewNavigatorLicense$1$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                        /* JADX INFO: compiled from: Emitters.kt */
                        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                        public static final class AnonymousClass2<T> implements FlowCollector {
                            final /* synthetic */ FlowCollector $this_unsafeFlow;
                            final /* synthetic */ String $userId$inlined;
                            final /* synthetic */ NavigatorLicenseManagerImpl this$0;

                            /* JADX INFO: renamed from: com.piaggio.bike.data.manager.NavigatorLicenseManagerImpl$renewNavigatorLicense$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
                            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                            @DebugMetadata(c = "com.piaggio.bike.data.manager.NavigatorLicenseManagerImpl$renewNavigatorLicense$1$invokeSuspend$$inlined$map$1$2", f = "NavigatorLicenseManager.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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

                            public AnonymousClass2(FlowCollector flowCollector, NavigatorLicenseManagerImpl navigatorLicenseManagerImpl, String str) {
                                this.$this_unsafeFlow = flowCollector;
                                this.this$0 = navigatorLicenseManagerImpl;
                                this.$userId$inlined = str;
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
                                    this.this$0.navigatorLicenseLocalDataSource.updateNavigatorLicense((NavigatorLicense) obj, this.$userId$inlined);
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
                    };
                }
                return FlowKt.emptyFlow();
            }
            return coroutine_suspended;
        }
    }

    @Override // com.piaggio.bike.data.manager.NavigatorLicenseManager
    public Flow<NavigatorLicense> getNavigatorLicenseObserver(String originalVID) {
        Intrinsics.checkNotNullParameter(originalVID, "originalVID");
        return this.navigatorLicenseLocalDataSource.observeNavigatorLicense(getCorrectVID(originalVID));
    }
}
