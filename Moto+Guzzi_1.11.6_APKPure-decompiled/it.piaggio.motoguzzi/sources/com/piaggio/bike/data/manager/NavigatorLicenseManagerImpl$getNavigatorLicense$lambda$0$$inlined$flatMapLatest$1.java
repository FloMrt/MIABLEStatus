package com.piaggio.bike.data.manager;

import androidx.exifinterface.media.ExifInterface;
import com.android.billingclient.api.Purchase;
import com.piaggio.bike.data.entities.ServiceProgram;
import com.piaggio.bike.data.model.NavigatorLicense;
import com.piaggio.bike.utils.InAppConsumer;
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
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import timber.log.Timber;

/* JADX INFO: compiled from: Merge.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00042\u0006\u0010\u0005\u001a\u0002H\u0003H\n¨\u0006\u0006"}, d2 = {"<anonymous>", "", ServiceProgram.Intervention.REPLACING, ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/flow/FlowCollector;", "it", "kotlinx/coroutines/flow/FlowKt__MergeKt$flatMapLatest$1"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.piaggio.bike.data.manager.NavigatorLicenseManagerImpl$getNavigatorLicense$lambda$0$$inlined$flatMapLatest$1", f = "NavigatorLicenseManager.kt", i = {0, 0, 0, 0, 0, 1, 1}, l = {192, 189}, m = "invokeSuspend", n = {"$this$transformLatest", "it", "$completion", "newNavigatorLicense", "$i$a$-flatMapLatest-NavigatorLicenseManagerImpl$getNavigatorLicense$1$1", "$this$transformLatest", "it"}, nl = {195, -1}, s = {"L$0", "L$1", "L$3", "L$4", "I$0", "L$0", "L$1"}, v = 2)
public final class NavigatorLicenseManagerImpl$getNavigatorLicense$lambda$0$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3<FlowCollector<? super NavigatorLicense>, NavigatorLicense, Continuation<? super Unit>, Object> {
    final /* synthetic */ List $incompletePurchase$inlined;
    final /* synthetic */ String $userId$inlined;
    int I$0;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ NavigatorLicenseManagerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigatorLicenseManagerImpl$getNavigatorLicense$lambda$0$$inlined$flatMapLatest$1(Continuation continuation, NavigatorLicenseManagerImpl navigatorLicenseManagerImpl, List list, String str) {
        super(3, continuation);
        this.this$0 = navigatorLicenseManagerImpl;
        this.$incompletePurchase$inlined = list;
        this.$userId$inlined = str;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FlowCollector<? super NavigatorLicense> flowCollector, NavigatorLicense navigatorLicense, Continuation<? super Unit> continuation) {
        NavigatorLicenseManagerImpl$getNavigatorLicense$lambda$0$$inlined$flatMapLatest$1 navigatorLicenseManagerImpl$getNavigatorLicense$lambda$0$$inlined$flatMapLatest$1 = new NavigatorLicenseManagerImpl$getNavigatorLicense$lambda$0$$inlined$flatMapLatest$1(continuation, this.this$0, this.$incompletePurchase$inlined, this.$userId$inlined);
        navigatorLicenseManagerImpl$getNavigatorLicense$lambda$0$$inlined$flatMapLatest$1.L$0 = flowCollector;
        navigatorLicenseManagerImpl$getNavigatorLicense$lambda$0$$inlined$flatMapLatest$1.L$1 = navigatorLicense;
        return navigatorLicenseManagerImpl$getNavigatorLicense$lambda$0$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00bf  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00f3, code lost:
    
        if (kotlinx.coroutines.flow.FlowKt.emitAll(r2, r12, r11) == r1) goto L29;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector;
        Object obj2;
        Exception e;
        FlowCollector flowCollector2;
        NavigatorLicense navigatorLicense;
        Flow flowFlowOf;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                navigatorLicense = (NavigatorLicense) this.L$4;
                flowCollector = (FlowCollector) this.L$2;
                obj2 = this.L$1;
                flowCollector2 = (FlowCollector) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Exception e2) {
                    e = e2;
                    Timber.INSTANCE.e("[LM] Failed to consume purchase", new Object[0]);
                    if (e instanceof InAppConsumer.PurchaseNotFoundException) {
                        Timber.INSTANCE.e("[LM] Purchase is refunded", new Object[0]);
                    }
                    this.this$0.navigatorLicenseLocalDataSource.updateNavigatorLicense(navigatorLicense, this.$userId$inlined);
                    flowFlowOf = FlowKt.flowOf(navigatorLicense);
                }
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
        Object obj3 = this.L$1;
        NavigatorLicenseManagerImpl$getNavigatorLicense$lambda$0$$inlined$flatMapLatest$1 navigatorLicenseManagerImpl$getNavigatorLicense$lambda$0$$inlined$flatMapLatest$1 = this;
        NavigatorLicense navigatorLicense2 = (NavigatorLicense) obj3;
        try {
            Timber.INSTANCE.d("[LM] updated license new status: " + navigatorLicense2.getStatus(), new Object[0]);
            InAppConsumer inAppConsumer = this.this$0.inAppConsumer;
            String purchaseToken = ((Purchase) CollectionsKt.first(this.$incompletePurchase$inlined)).getPurchaseToken();
            Intrinsics.checkNotNullExpressionValue(purchaseToken, "getPurchaseToken(...)");
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj3);
            this.L$2 = flowCollector;
            this.L$3 = SpillingKt.nullOutSpilledVariable(navigatorLicenseManagerImpl$getNavigatorLicense$lambda$0$$inlined$flatMapLatest$1);
            this.L$4 = navigatorLicense2;
            this.I$0 = 0;
            this.label = 1;
            if (inAppConsumer.consumeProductFromPurchaseToken(purchaseToken, this) != coroutine_suspended) {
                obj2 = obj3;
                flowCollector2 = flowCollector;
                navigatorLicense = navigatorLicense2;
            }
        } catch (Exception e3) {
            obj2 = obj3;
            e = e3;
            flowCollector2 = flowCollector;
            navigatorLicense = navigatorLicense2;
            Timber.INSTANCE.e("[LM] Failed to consume purchase", new Object[0]);
            if (e instanceof InAppConsumer.PurchaseNotFoundException) {
                Timber.INSTANCE.e("[LM] Purchase is refunded", new Object[0]);
            }
            this.this$0.navigatorLicenseLocalDataSource.updateNavigatorLicense(navigatorLicense, this.$userId$inlined);
            flowFlowOf = FlowKt.flowOf(navigatorLicense);
        }
        return coroutine_suspended;
        this.this$0.navigatorLicenseLocalDataSource.updateNavigatorLicense(navigatorLicense, this.$userId$inlined);
        flowFlowOf = FlowKt.flowOf(navigatorLicense);
        this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector2);
        this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
        this.L$2 = null;
        this.L$3 = null;
        this.L$4 = null;
        this.label = 2;
    }
}
