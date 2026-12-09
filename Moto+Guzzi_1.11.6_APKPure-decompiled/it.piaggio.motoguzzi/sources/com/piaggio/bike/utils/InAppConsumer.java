package com.piaggio.bike.utils;

import android.content.Context;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingClientKotlinKt;
import com.android.billingclient.api.BillingClientStateListener;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.ConsumeParams;
import com.android.billingclient.api.ConsumeResponseListener;
import com.android.billingclient.api.PendingPurchasesParams;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.PurchasesResult;
import com.android.billingclient.api.PurchasesUpdatedListener;
import com.android.billingclient.api.QueryPurchasesParams;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import java.util.Iterator;
import java.util.List;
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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;
import timber.log.Timber;

/* JADX INFO: compiled from: InAppConsumer.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u001cB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u0010\u0015J\u0006\u0010\u0016\u001a\u00020\u0013J\b\u0010\u0017\u001a\u00020\u0013H\u0002J\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0086@¢\u0006\u0002\u0010\u001bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/piaggio/bike/utils/InAppConsumer;", "", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "purchaseUpdatedListener", "Lcom/android/billingclient/api/PurchasesUpdatedListener;", "pendingPurchasesParams", "Lcom/android/billingclient/api/PendingPurchasesParams;", "billingClient", "Lcom/android/billingclient/api/BillingClient;", "exception", "", "consumeData", "Lkotlin/Pair;", "", "", "consumeProductFromPurchaseToken", "", SDKConstants.PARAM_PURCHASE_TOKEN, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "restartConnection", "startConnection", "queryIncompletePurchase", "", "Lcom/android/billingclient/api/Purchase;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "PurchaseNotFoundException", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InAppConsumer {
    private BillingClient billingClient;
    private Pair<Integer, String> consumeData;
    private final Context context;
    private Throwable exception;
    private final PendingPurchasesParams pendingPurchasesParams;
    private final PurchasesUpdatedListener purchaseUpdatedListener;

    /* JADX INFO: compiled from: InAppConsumer.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/piaggio/bike/utils/InAppConsumer$PurchaseNotFoundException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PurchaseNotFoundException extends Exception {
    }

    /* JADX INFO: renamed from: com.piaggio.bike.utils.InAppConsumer$consumeProductFromPurchaseToken$1, reason: invalid class name */
    /* JADX INFO: compiled from: InAppConsumer.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.utils.InAppConsumer", f = "InAppConsumer.kt", i = {0}, l = {70}, m = "consumeProductFromPurchaseToken", n = {SDKConstants.PARAM_PURCHASE_TOKEN}, nl = {71}, s = {"L$0"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InAppConsumer.this.consumeProductFromPurchaseToken(null, this);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.utils.InAppConsumer$queryIncompletePurchase$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: InAppConsumer.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.utils.InAppConsumer", f = "InAppConsumer.kt", i = {0}, l = {145}, m = "queryIncompletePurchase", n = {"queryPurchaseParam"}, nl = {146}, s = {"L$0"}, v = 2)
    static final class C05791 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C05791(Continuation<? super C05791> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InAppConsumer.this.queryIncompletePurchase(this);
        }
    }

    public InAppConsumer(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        PurchasesUpdatedListener purchasesUpdatedListener = new PurchasesUpdatedListener() { // from class: com.piaggio.bike.utils.InAppConsumer$$ExternalSyntheticLambda0
            @Override // com.android.billingclient.api.PurchasesUpdatedListener
            public final void onPurchasesUpdated(BillingResult billingResult, List list) {
                InAppConsumer.purchaseUpdatedListener$lambda$0(billingResult, list);
            }
        };
        this.purchaseUpdatedListener = purchasesUpdatedListener;
        PendingPurchasesParams pendingPurchasesParamsBuild = PendingPurchasesParams.newBuilder().enableOneTimeProducts().build();
        Intrinsics.checkNotNullExpressionValue(pendingPurchasesParamsBuild, "build(...)");
        this.pendingPurchasesParams = pendingPurchasesParamsBuild;
        BillingClient billingClientBuild = BillingClient.newBuilder(context).setListener(purchasesUpdatedListener).enablePendingPurchases(pendingPurchasesParamsBuild).enableAutoServiceReconnection().build();
        Intrinsics.checkNotNullExpressionValue(billingClientBuild, "build(...)");
        this.billingClient = billingClientBuild;
        this.consumeData = new Pair<>(0, "");
        startConnection();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void purchaseUpdatedListener$lambda$0(BillingResult billingResult, List list) {
        Purchase purchase;
        Purchase purchase2;
        Purchase purchase3;
        Intrinsics.checkNotNullParameter(billingResult, "billingResult");
        if (billingResult.getResponseCode() == 0 && list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                Purchase purchase4 = (Purchase) it2.next();
                Timber.INSTANCE.d("Purchase state changed>>>" + purchase4.getPurchaseState(), new Object[0]);
            }
            return;
        }
        Integer numValueOf = null;
        if (billingResult.getResponseCode() == 1) {
            Timber.Companion companion = Timber.INSTANCE;
            if (list != null && (purchase3 = (Purchase) CollectionsKt.firstOrNull(list)) != null) {
                numValueOf = Integer.valueOf(purchase3.getPurchaseState());
            }
            companion.d("Purchase cancelled>>>" + numValueOf, new Object[0]);
            return;
        }
        if (billingResult.getResponseCode() == 7) {
            Timber.Companion companion2 = Timber.INSTANCE;
            if (list != null && (purchase2 = (Purchase) CollectionsKt.firstOrNull(list)) != null) {
                numValueOf = Integer.valueOf(purchase2.getPurchaseState());
            }
            companion2.d("Purchase already owned>>>" + numValueOf, new Object[0]);
            return;
        }
        Timber.Companion companion3 = Timber.INSTANCE;
        if (list != null && (purchase = (Purchase) CollectionsKt.firstOrNull(list)) != null) {
            numValueOf = Integer.valueOf(purchase.getPurchaseState());
        }
        companion3.d("Purchase error>>>" + numValueOf, new Object[0]);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object consumeProductFromPurchaseToken(String str, Continuation<? super Unit> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Object next;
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
        Object objQueryIncompletePurchase = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objQueryIncompletePurchase);
            Timber.INSTANCE.d(">>>>>> license consume purchase", new Object[0]);
            if (this.billingClient.isReady() && this.exception == null) {
                anonymousClass1.L$0 = str;
                anonymousClass1.label = 1;
                objQueryIncompletePurchase = queryIncompletePurchase(anonymousClass1);
                if (objQueryIncompletePurchase == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                restartConnection();
                Throwable th = this.exception;
                if (th == null) {
                    throw new InAppPurchaser.BillingSetupFailedException(-1);
                }
                throw th;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objQueryIncompletePurchase);
        }
        Iterator it2 = ((Iterable) objQueryIncompletePurchase).iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!Intrinsics.areEqual(((Purchase) next).getPurchaseToken(), str));
        Purchase purchase = (Purchase) next;
        if (purchase != null) {
            if (!purchase.isAcknowledged()) {
                ConsumeParams consumeParamsBuild = ConsumeParams.newBuilder().setPurchaseToken(purchase.getPurchaseToken()).build();
                Intrinsics.checkNotNullExpressionValue(consumeParamsBuild, "build(...)");
                this.billingClient.consumeAsync(consumeParamsBuild, new ConsumeResponseListener() { // from class: com.piaggio.bike.utils.InAppConsumer$$ExternalSyntheticLambda1
                    @Override // com.android.billingclient.api.ConsumeResponseListener
                    public final void onConsumeResponse(BillingResult billingResult, String str2) {
                        InAppConsumer.consumeProductFromPurchaseToken$lambda$1$0(this.f$0, billingResult, str2);
                    }
                });
            }
            return Unit.INSTANCE;
        }
        throw new PurchaseNotFoundException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void consumeProductFromPurchaseToken$lambda$1$0(InAppConsumer inAppConsumer, BillingResult billingResult, String purchaseToken) {
        Intrinsics.checkNotNullParameter(billingResult, "billingResult");
        Intrinsics.checkNotNullParameter(purchaseToken, "purchaseToken");
        Timber.INSTANCE.d(">>>>handleConsumableProductResponseCode:" + billingResult.getResponseCode(), new Object[0]);
        if (billingResult.getResponseCode() == 0) {
            Timber.INSTANCE.d("Purchase consumed>>>>>>: " + purchaseToken, new Object[0]);
            return;
        }
        Timber.INSTANCE.d("Purchase consume failed>>>>>>: " + purchaseToken, new Object[0]);
        int iIntValue = inAppConsumer.consumeData.getFirst().intValue();
        if (iIntValue < 3) {
            inAppConsumer.consumeData = new Pair<>(Integer.valueOf(iIntValue + 1), purchaseToken);
            inAppConsumer.restartConnection();
        } else {
            inAppConsumer.consumeData = new Pair<>(0, "");
        }
    }

    public final void restartConnection() {
        this.billingClient.endConnection();
        BillingClient billingClientBuild = BillingClient.newBuilder(this.context).setListener(this.purchaseUpdatedListener).enablePendingPurchases(this.pendingPurchasesParams).build();
        Intrinsics.checkNotNullExpressionValue(billingClientBuild, "build(...)");
        this.billingClient = billingClientBuild;
        startConnection();
    }

    private final void startConnection() {
        this.billingClient.startConnection(new BillingClientStateListener() { // from class: com.piaggio.bike.utils.InAppConsumer.startConnection.1
            @Override // com.android.billingclient.api.BillingClientStateListener
            public void onBillingSetupFinished(BillingResult billingResult) {
                Intrinsics.checkNotNullParameter(billingResult, "billingResult");
                if (billingResult.getResponseCode() == 0) {
                    InAppConsumer.this.exception = null;
                    if (((Number) InAppConsumer.this.consumeData.getFirst()).intValue() == 0 || ((CharSequence) InAppConsumer.this.consumeData.getSecond()).length() <= 0) {
                        return;
                    }
                    BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), Dispatchers.getIO(), null, new InAppConsumer$startConnection$1$onBillingSetupFinished$1(InAppConsumer.this, null), 2, null);
                    return;
                }
                InAppConsumer.this.exception = new InAppPurchaser.BillingSetupFailedException(billingResult.getResponseCode());
            }

            @Override // com.android.billingclient.api.BillingClientStateListener
            public void onBillingServiceDisconnected() {
                InAppConsumer.this.exception = new InAppPurchaser.BillingServiceDisconnectedException();
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object queryIncompletePurchase(Continuation<? super List<? extends Purchase>> continuation) {
        C05791 c05791;
        if (continuation instanceof C05791) {
            c05791 = (C05791) continuation;
            if ((c05791.label & Integer.MIN_VALUE) != 0) {
                c05791.label -= Integer.MIN_VALUE;
            } else {
                c05791 = new C05791(continuation);
            }
        } else {
            c05791 = new C05791(continuation);
        }
        Object objQueryPurchasesAsync = c05791.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c05791.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objQueryPurchasesAsync);
            QueryPurchasesParams queryPurchasesParamsBuild = QueryPurchasesParams.newBuilder().setProductType("inapp").build();
            Intrinsics.checkNotNullExpressionValue(queryPurchasesParamsBuild, "build(...)");
            BillingClient billingClient = this.billingClient;
            c05791.L$0 = SpillingKt.nullOutSpilledVariable(queryPurchasesParamsBuild);
            c05791.label = 1;
            objQueryPurchasesAsync = BillingClientKotlinKt.queryPurchasesAsync(billingClient, queryPurchasesParamsBuild, c05791);
            if (objQueryPurchasesAsync == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objQueryPurchasesAsync);
        }
        PurchasesResult purchasesResult = (PurchasesResult) objQueryPurchasesAsync;
        Timber.INSTANCE.d("license Purchase list: " + purchasesResult.getPurchasesList(), new Object[0]);
        return purchasesResult.getPurchasesList();
    }
}
