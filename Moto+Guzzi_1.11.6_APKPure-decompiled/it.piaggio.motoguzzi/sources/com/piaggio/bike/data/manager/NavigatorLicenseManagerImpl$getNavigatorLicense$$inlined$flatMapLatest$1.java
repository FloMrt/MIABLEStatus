package com.piaggio.bike.data.manager;

import androidx.exifinterface.media.ExifInterface;
import com.android.billingclient.api.Purchase;
import com.piaggio.bike.data.entities.ServiceProgram;
import com.piaggio.bike.data.local.NavigatorLicenseLocalDataSource;
import com.piaggio.bike.data.model.NavigatorLicense;
import com.piaggio.bike.data.remote.NavigatorLicenseRemoteDataSource;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import timber.log.Timber;

/* JADX INFO: compiled from: Merge.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00042\u0006\u0010\u0005\u001a\u0002H\u0003H\n¨\u0006\u0006"}, d2 = {"<anonymous>", "", ServiceProgram.Intervention.REPLACING, ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/flow/FlowCollector;", "it", "kotlinx/coroutines/flow/FlowKt__MergeKt$flatMapLatest$1"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.piaggio.bike.data.manager.NavigatorLicenseManagerImpl$getNavigatorLicense$$inlined$flatMapLatest$1", f = "NavigatorLicenseManager.kt", i = {0, 0, 0, 0, 0, 1, 1}, l = {194, 189}, m = "invokeSuspend", n = {"$this$transformLatest", "it", "$completion", "navigatorLicense", "$i$a$-flatMapLatest-NavigatorLicenseManagerImpl$getNavigatorLicense$1", "$this$transformLatest", "it"}, nl = {193, -1}, s = {"L$0", "L$1", "L$3", "L$4", "I$0", "L$0", "L$1"}, v = 2)
public final class NavigatorLicenseManagerImpl$getNavigatorLicense$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3<FlowCollector<? super NavigatorLicense>, NavigatorLicense, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $brandId$inlined;
    final /* synthetic */ String $userId$inlined;
    final /* synthetic */ String $vid$inlined;
    int I$0;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ NavigatorLicenseManagerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigatorLicenseManagerImpl$getNavigatorLicense$$inlined$flatMapLatest$1(Continuation continuation, NavigatorLicenseManagerImpl navigatorLicenseManagerImpl, String str, String str2, String str3) {
        super(3, continuation);
        this.this$0 = navigatorLicenseManagerImpl;
        this.$vid$inlined = str;
        this.$userId$inlined = str2;
        this.$brandId$inlined = str3;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FlowCollector<? super NavigatorLicense> flowCollector, NavigatorLicense navigatorLicense, Continuation<? super Unit> continuation) {
        NavigatorLicenseManagerImpl$getNavigatorLicense$$inlined$flatMapLatest$1 navigatorLicenseManagerImpl$getNavigatorLicense$$inlined$flatMapLatest$1 = new NavigatorLicenseManagerImpl$getNavigatorLicense$$inlined$flatMapLatest$1(continuation, this.this$0, this.$vid$inlined, this.$userId$inlined, this.$brandId$inlined);
        navigatorLicenseManagerImpl$getNavigatorLicense$$inlined$flatMapLatest$1.L$0 = flowCollector;
        navigatorLicenseManagerImpl$getNavigatorLicense$$inlined$flatMapLatest$1.L$1 = navigatorLicense;
        return navigatorLicenseManagerImpl$getNavigatorLicense$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x01fa, code lost:
    
        if (kotlinx.coroutines.flow.FlowKt.emitAll(r7, r2, r19) == r1) goto L34;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector;
        Object obj2;
        NavigatorLicense navigatorLicense;
        Object navigatorLicense2;
        FlowCollector flowCollector2;
        Flow flowFlowOf;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                NavigatorLicense navigatorLicense3 = (NavigatorLicense) this.L$4;
                flowCollector = (FlowCollector) this.L$2;
                obj2 = this.L$1;
                FlowCollector flowCollector3 = (FlowCollector) this.L$0;
                ResultKt.throwOnFailure(obj);
                flowCollector2 = flowCollector3;
                navigatorLicense = navigatorLicense3;
                navigatorLicense2 = obj;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        flowCollector = (FlowCollector) this.L$0;
        obj2 = this.L$1;
        NavigatorLicenseManagerImpl$getNavigatorLicense$$inlined$flatMapLatest$1 navigatorLicenseManagerImpl$getNavigatorLicense$$inlined$flatMapLatest$1 = this;
        navigatorLicense = (NavigatorLicense) obj2;
        Timber.INSTANCE.d("[LM] license " + navigatorLicense.getStatus(), new Object[0]);
        if (!navigatorLicense.isExpired() && !navigatorLicense.isExpiredSoon()) {
            this.this$0.navigatorLicenseLocalDataSource.updateNavigatorLicense(navigatorLicense, this.$userId$inlined);
            flowFlowOf = FlowKt.flowOf(navigatorLicense);
            flowCollector2 = flowCollector;
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector2);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.L$2 = null;
            this.L$3 = null;
            this.L$4 = null;
            this.label = 2;
        } else {
            Timber.INSTANCE.d("[LM] license is expired or expires soon from remote", new Object[0]);
            NavigatorLicenseLocalDataSource navigatorLicenseLocalDataSource = this.this$0.navigatorLicenseLocalDataSource;
            String str = this.$vid$inlined;
            String str2 = this.$userId$inlined;
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.L$2 = flowCollector;
            this.L$3 = SpillingKt.nullOutSpilledVariable(navigatorLicenseManagerImpl$getNavigatorLicense$$inlined$flatMapLatest$1);
            this.L$4 = navigatorLicense;
            this.I$0 = 0;
            this.label = 1;
            navigatorLicense2 = navigatorLicenseLocalDataSource.getNavigatorLicense(str, str2, this);
            if (navigatorLicense2 != coroutine_suspended) {
                flowCollector2 = flowCollector;
            }
        }
        return coroutine_suspended;
        NavigatorLicense navigatorLicense4 = (NavigatorLicense) navigatorLicense2;
        if (navigatorLicense4 != null && navigatorLicense4.isPending()) {
            Timber.INSTANCE.d("[LM] license local is pending", new Object[0]);
            List list = (List) BuildersKt__BuildersKt.runBlocking$default(null, new NavigatorLicenseManagerImpl$getNavigatorLicense$1$incompletePurchase$1(this.this$0, null), 1, null);
            Timber.INSTANCE.d("[LM] incompletePurchase " + CollectionsKt.firstOrNull((List<? extends Object>) list), new Object[0]);
            if (!list.isEmpty()) {
                if (Intrinsics.areEqual(((Purchase) CollectionsKt.first(list)).getPurchaseToken(), this.this$0.renewingTransactionToken)) {
                    flowFlowOf = FlowKt.flowOf(navigatorLicense4);
                } else {
                    Timber.INSTANCE.d("[LM] license have pending purchase send receipt: " + ((Purchase) CollectionsKt.first(list)).getPurchaseToken(), new Object[0]);
                    NavigatorLicenseManagerImpl navigatorLicenseManagerImpl = this.this$0;
                    String purchaseToken = ((Purchase) CollectionsKt.first(list)).getPurchaseToken();
                    Intrinsics.checkNotNullExpressionValue(purchaseToken, "getPurchaseToken(...)");
                    navigatorLicenseManagerImpl.renewingTransactionToken = purchaseToken;
                    NavigatorLicenseRemoteDataSource navigatorLicenseRemoteDataSource = this.this$0.navigatorLicenseRemoteDataSource;
                    String str3 = this.$brandId$inlined;
                    String str4 = this.$userId$inlined;
                    String str5 = this.$vid$inlined;
                    String packageName = ((Purchase) CollectionsKt.first(list)).getPackageName();
                    Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
                    List<String> products = ((Purchase) CollectionsKt.first(list)).getProducts();
                    Intrinsics.checkNotNullExpressionValue(products, "getProducts(...)");
                    Object objFirst = CollectionsKt.first((List<? extends Object>) products);
                    Intrinsics.checkNotNullExpressionValue(objFirst, "first(...)");
                    String str6 = (String) objFirst;
                    String purchaseToken2 = ((Purchase) CollectionsKt.first(list)).getPurchaseToken();
                    Intrinsics.checkNotNullExpressionValue(purchaseToken2, "getPurchaseToken(...)");
                    flowFlowOf = FlowKt.m2928catch(FlowKt.transformLatest(navigatorLicenseRemoteDataSource.renewNavigatorLicense(str3, str4, str5, packageName, str6, purchaseToken2), new NavigatorLicenseManagerImpl$getNavigatorLicense$lambda$0$$inlined$flatMapLatest$1(null, this.this$0, list, this.$userId$inlined)), new NavigatorLicenseManagerImpl$getNavigatorLicense$1$2(navigatorLicense4, null));
                }
            } else {
                Timber.INSTANCE.d("[LM] no pending purchases using server license", new Object[0]);
                this.this$0.navigatorLicenseLocalDataSource.updateNavigatorLicense(navigatorLicense, this.$userId$inlined);
                flowFlowOf = FlowKt.flowOf(navigatorLicense);
            }
        } else {
            this.this$0.navigatorLicenseLocalDataSource.updateNavigatorLicense(navigatorLicense, this.$userId$inlined);
            flowFlowOf = FlowKt.flowOf(navigatorLicense);
        }
        this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector2);
        this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
        this.L$2 = null;
        this.L$3 = null;
        this.L$4 = null;
        this.label = 2;
    }
}
