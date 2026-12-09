package com.piaggio.bike.data.remote;

import com.piaggio.bike.data.model.NavigatorLicense;
import com.piaggio.bike.data.remote.api.NavigatorApi;
import com.piaggio.bike.data.remote.entity.request.CreateNavigatorLicenseRequest;
import com.piaggio.bike.data.remote.entity.request.RenewNavigatorLicenseRequest;
import com.piaggio.bike.data.remote.entity.response.CreateNavigatorLicenseResponse;
import com.piaggio.bike.data.remote.entity.response.CreateNavigatorLicenseResponseKt;
import com.piaggio.bike.data.remote.entity.response.GetNavigatorLicenseResponse;
import com.piaggio.bike.data.remote.entity.response.GetNavigatorLicenseResponseKt;
import com.piaggio.bike.data.remote.entity.response.RenewNavigatorLicenseResponse;
import com.piaggio.bike.data.remote.entity.response.RenewNavigatorLicenseResponseKt;
import com.piaggio.bike.utils.extension.StringExtensionKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: NavigatorLicenseRemoteDataSource.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nJ4\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\nJ>\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/piaggio/bike/data/remote/NavigatorLicenseRemoteDataSource;", "Lcom/piaggio/bike/data/remote/BaseRemoteDataSource;", "navigatorApi", "Lcom/piaggio/bike/data/remote/api/NavigatorApi;", "<init>", "(Lcom/piaggio/bike/data/remote/api/NavigatorApi;)V", "getNavigatorLicense", "Lkotlinx/coroutines/flow/Flow;", "Lcom/piaggio/bike/data/model/NavigatorLicense;", "vid", "", "brand", "userId", "createNavigatorLicense", "brandId", "ts", "", "modelId", "renewNavigatorLicense", "packageName", "productId", "purchasedToken", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NavigatorLicenseRemoteDataSource extends BaseRemoteDataSource {
    private final NavigatorApi navigatorApi;

    @Inject
    public NavigatorLicenseRemoteDataSource(NavigatorApi navigatorApi) {
        Intrinsics.checkNotNullParameter(navigatorApi, "navigatorApi");
        this.navigatorApi = navigatorApi;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.remote.NavigatorLicenseRemoteDataSource$getNavigatorLicense$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NavigatorLicenseRemoteDataSource.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/piaggio/bike/data/model/NavigatorLicense;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.remote.NavigatorLicenseRemoteDataSource$getNavigatorLicense$1", f = "NavigatorLicenseRemoteDataSource.kt", i = {}, l = {18}, m = "invokeSuspend", n = {}, nl = {19}, s = {}, v = 2)
    static final class C04081 extends SuspendLambda implements Function1<Continuation<? super NavigatorLicense>, Object> {
        final /* synthetic */ String $brand;
        final /* synthetic */ String $userId;
        final /* synthetic */ String $vid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04081(String str, String str2, String str3, Continuation<? super C04081> continuation) {
            super(1, continuation);
            this.$vid = str;
            this.$brand = str2;
            this.$userId = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return NavigatorLicenseRemoteDataSource.this.new C04081(this.$vid, this.$brand, this.$userId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super NavigatorLicense> continuation) {
            return ((C04081) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = NavigatorLicenseRemoteDataSource.this.navigatorApi.getNavigatorLicense(this.$vid, StringExtensionKt.apiSafeString(this.$brand), this.$userId, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return GetNavigatorLicenseResponseKt.toDomain((GetNavigatorLicenseResponse) obj);
        }
    }

    public final Flow<NavigatorLicense> getNavigatorLicense(String vid, String brand, String userId) {
        Intrinsics.checkNotNullParameter(vid, "vid");
        Intrinsics.checkNotNullParameter(brand, "brand");
        Intrinsics.checkNotNullParameter(userId, "userId");
        return getRemoteDataFlow(new C04081(vid, brand, userId, null));
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.remote.NavigatorLicenseRemoteDataSource$createNavigatorLicense$1, reason: invalid class name */
    /* JADX INFO: compiled from: NavigatorLicenseRemoteDataSource.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/piaggio/bike/data/model/NavigatorLicense;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.remote.NavigatorLicenseRemoteDataSource$createNavigatorLicense$1", f = "NavigatorLicenseRemoteDataSource.kt", i = {0}, l = {26}, m = "invokeSuspend", n = {"request"}, nl = {27}, s = {"L$0"}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super NavigatorLicense>, Object> {
        final /* synthetic */ String $brandId;
        final /* synthetic */ String $modelId;
        final /* synthetic */ long $ts;
        final /* synthetic */ String $userId;
        final /* synthetic */ String $vid;
        Object L$0;
        int label;
        final /* synthetic */ NavigatorLicenseRemoteDataSource this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, long j, String str2, String str3, NavigatorLicenseRemoteDataSource navigatorLicenseRemoteDataSource, String str4, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$vid = str;
            this.$ts = j;
            this.$brandId = str2;
            this.$modelId = str3;
            this.this$0 = navigatorLicenseRemoteDataSource;
            this.$userId = str4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.$vid, this.$ts, this.$brandId, this.$modelId, this.this$0, this.$userId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super NavigatorLicense> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CreateNavigatorLicenseRequest createNavigatorLicenseRequest = new CreateNavigatorLicenseRequest(this.$vid, String.valueOf(this.$ts), StringExtensionKt.apiSafeString(this.$brandId), this.$modelId);
                this.L$0 = SpillingKt.nullOutSpilledVariable(createNavigatorLicenseRequest);
                this.label = 1;
                obj = this.this$0.navigatorApi.createNavigatorLicense(this.$userId, StringExtensionKt.apiSafeString(this.$brandId), createNavigatorLicenseRequest, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return CreateNavigatorLicenseResponseKt.toDomain((CreateNavigatorLicenseResponse) obj);
        }
    }

    public final Flow<NavigatorLicense> createNavigatorLicense(String userId, String brandId, String vid, long ts, String modelId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(brandId, "brandId");
        Intrinsics.checkNotNullParameter(vid, "vid");
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        return getRemoteDataFlow(new AnonymousClass1(vid, ts, brandId, modelId, this, userId, null));
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.remote.NavigatorLicenseRemoteDataSource$renewNavigatorLicense$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NavigatorLicenseRemoteDataSource.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/piaggio/bike/data/model/NavigatorLicense;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.remote.NavigatorLicenseRemoteDataSource$renewNavigatorLicense$1", f = "NavigatorLicenseRemoteDataSource.kt", i = {0}, l = {34}, m = "invokeSuspend", n = {"renewNavigatorLicenseRequest"}, nl = {35}, s = {"L$0"}, v = 2)
    static final class C04091 extends SuspendLambda implements Function1<Continuation<? super NavigatorLicense>, Object> {
        final /* synthetic */ String $brandId;
        final /* synthetic */ String $packageName;
        final /* synthetic */ String $productId;
        final /* synthetic */ String $purchasedToken;
        final /* synthetic */ String $userId;
        final /* synthetic */ String $vid;
        Object L$0;
        int label;
        final /* synthetic */ NavigatorLicenseRemoteDataSource this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04091(String str, String str2, String str3, String str4, NavigatorLicenseRemoteDataSource navigatorLicenseRemoteDataSource, String str5, String str6, Continuation<? super C04091> continuation) {
            super(1, continuation);
            this.$vid = str;
            this.$packageName = str2;
            this.$productId = str3;
            this.$purchasedToken = str4;
            this.this$0 = navigatorLicenseRemoteDataSource;
            this.$brandId = str5;
            this.$userId = str6;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C04091(this.$vid, this.$packageName, this.$productId, this.$purchasedToken, this.this$0, this.$brandId, this.$userId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super NavigatorLicense> continuation) {
            return ((C04091) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                RenewNavigatorLicenseRequest renewNavigatorLicenseRequest = new RenewNavigatorLicenseRequest(this.$vid, this.$packageName, this.$productId, this.$purchasedToken);
                this.L$0 = SpillingKt.nullOutSpilledVariable(renewNavigatorLicenseRequest);
                this.label = 1;
                obj = this.this$0.navigatorApi.renewNavigatorLicense(StringExtensionKt.apiSafeString(this.$brandId), this.$userId, renewNavigatorLicenseRequest, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return RenewNavigatorLicenseResponseKt.toDomain((RenewNavigatorLicenseResponse) obj);
        }
    }

    public final Flow<NavigatorLicense> renewNavigatorLicense(String brandId, String userId, String vid, String packageName, String productId, String purchasedToken) {
        Intrinsics.checkNotNullParameter(brandId, "brandId");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(purchasedToken, "purchasedToken");
        return getRemoteDataFlow(new C04091(vid, packageName, productId, purchasedToken, this, brandId, userId, null));
    }
}
