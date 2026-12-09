package com.piaggio.bike.utils;

import android.app.Activity;
import android.content.Context;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingClientKotlinKt;
import com.android.billingclient.api.BillingClientStateListener;
import com.android.billingclient.api.BillingFlowParams;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.ConsumeParams;
import com.android.billingclient.api.ConsumeResponseListener;
import com.android.billingclient.api.PendingPurchasesParams;
import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.ProductDetailsResult;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.PurchasesResult;
import com.android.billingclient.api.PurchasesUpdatedListener;
import com.android.billingclient.api.QueryProductDetailsParams;
import com.android.billingclient.api.QueryPurchasesParams;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.piaggio.bike.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;
import timber.log.Timber;

/* JADX INFO: compiled from: InAppPurchaser.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 *2\u00020\u0001:\u0003*+,Bi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u001c\b\u0002\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\n\u0012\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\b\u0018\u00010\f\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00190\u0018J\u0006\u0010\u001a\u001a\u00020\bJ \u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001eH\u0086@¢\u0006\u0002\u0010 J\u0016\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\"H\u0086@¢\u0006\u0002\u0010#J\u0010\u0010$\u001a\u00020\b2\b\u0010%\u001a\u0004\u0018\u00010\u0006J \u0010&\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r0'0\u00182\u0006\u0010%\u001a\u00020\u0006J\u000e\u0010(\u001a\u00020\b2\u0006\u0010)\u001a\u00020\u001cR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\b\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/piaggio/bike/utils/InAppPurchaser;", "", "activity", "Landroid/app/Activity;", "onPurchaseCompleted", "Lkotlin/Function2;", "Lcom/android/billingclient/api/Purchase;", "", "", "onPurchaseCancelledListener", "Lkotlin/Function0;", "onPurchaseErrorListener", "Lkotlin/Function1;", "", "onItemOwnedListener", "<init>", "(Landroid/app/Activity;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "billingClient", "Lcom/android/billingclient/api/BillingClient;", "purchaseUpdatedListener", "Lcom/android/billingclient/api/PurchasesUpdatedListener;", "pendingPurchasesParams", "Lcom/android/billingclient/api/PendingPurchasesParams;", "initialize", "Lkotlinx/coroutines/flow/Flow;", "Lkotlin/Result;", "release", "queryProduct", "Lcom/android/billingclient/api/ProductDetails;", "sku", "", "productType", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryIncompletePurchase", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "consumeProduct", FirebaseAnalytics.Event.PURCHASE, "consumeProductSync", "Lkotlin/Pair;", "showBillingDialog", "productDetails", "Companion", "BillingSetupFailedException", "BillingServiceDisconnectedException", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InAppPurchaser {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Activity activity;
    private BillingClient billingClient;
    private Function0<Unit> onItemOwnedListener;
    private Function0<Unit> onPurchaseCancelledListener;
    private Function2<? super Purchase, ? super Boolean, Unit> onPurchaseCompleted;
    private Function1<? super Integer, Unit> onPurchaseErrorListener;
    private final PendingPurchasesParams pendingPurchasesParams;
    private final PurchasesUpdatedListener purchaseUpdatedListener;

    /* JADX INFO: compiled from: InAppPurchaser.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/piaggio/bike/utils/InAppPurchaser$BillingServiceDisconnectedException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class BillingServiceDisconnectedException extends Exception {
    }

    /* JADX INFO: renamed from: com.piaggio.bike.utils.InAppPurchaser$queryIncompletePurchase$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: InAppPurchaser.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.utils.InAppPurchaser", f = "InAppPurchaser.kt", i = {0}, l = {146}, m = "queryIncompletePurchase", n = {"queryPurchaseParam"}, nl = {147}, s = {"L$0"}, v = 2)
    static final class C05821 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C05821(Continuation<? super C05821> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InAppPurchaser.this.queryIncompletePurchase(this);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.utils.InAppPurchaser$queryProduct$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: InAppPurchaser.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.utils.InAppPurchaser", f = "InAppPurchaser.kt", i = {0, 0, 0, 0}, l = {138}, m = "queryProduct", n = {"sku", "productType", "productList", "params"}, nl = {-1}, s = {"L$0", "L$1", "L$2", "L$3"}, v = 2)
    static final class C05831 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C05831(Continuation<? super C05831> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InAppPurchaser.this.queryProduct(null, null, this);
        }
    }

    @JvmStatic
    public static final String parseBillingErrorCodeToMessage(int i, Context context) {
        return INSTANCE.parseBillingErrorCodeToMessage(i, context);
    }

    public InAppPurchaser(Activity activity, Function2<? super Purchase, ? super Boolean, Unit> function2, Function0<Unit> function0, Function1<? super Integer, Unit> function1, Function0<Unit> function3) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
        this.onPurchaseCompleted = function2;
        this.onPurchaseCancelledListener = function0;
        this.onPurchaseErrorListener = function1;
        this.onItemOwnedListener = function3;
        this.purchaseUpdatedListener = new PurchasesUpdatedListener() { // from class: com.piaggio.bike.utils.InAppPurchaser$$ExternalSyntheticLambda1
            @Override // com.android.billingclient.api.PurchasesUpdatedListener
            public final void onPurchasesUpdated(BillingResult billingResult, List list) {
                InAppPurchaser.purchaseUpdatedListener$lambda$0(this.f$0, billingResult, list);
            }
        };
        PendingPurchasesParams pendingPurchasesParamsBuild = PendingPurchasesParams.newBuilder().enableOneTimeProducts().build();
        Intrinsics.checkNotNullExpressionValue(pendingPurchasesParamsBuild, "build(...)");
        this.pendingPurchasesParams = pendingPurchasesParamsBuild;
    }

    public /* synthetic */ InAppPurchaser(Activity activity, Function2 function2, Function0 function0, Function1 function1, Function0 function3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(activity, (i & 2) != 0 ? null : function2, (i & 4) != 0 ? null : function0, (i & 8) != 0 ? null : function1, (i & 16) != 0 ? null : function3);
    }

    /* JADX INFO: compiled from: InAppPurchaser.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007¨\u0006\n"}, d2 = {"Lcom/piaggio/bike/utils/InAppPurchaser$Companion;", "", "<init>", "()V", "parseBillingErrorCodeToMessage", "", "billingErrorCode", "", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final String parseBillingErrorCodeToMessage(int billingErrorCode, Context context) {
            String string;
            Intrinsics.checkNotNullParameter(context, "context");
            if (billingErrorCode == -3) {
                string = context.getString(R.string.iap_error_timeout);
            } else if (billingErrorCode == 12) {
                string = context.getString(R.string.iap_error_network);
            } else if (billingErrorCode == 2) {
                string = context.getString(R.string.error_iap_error_2);
            } else if (billingErrorCode == 3) {
                string = context.getString(R.string.iap_error_unavailable);
            } else {
                string = "[Error " + billingErrorCode + "] " + context.getString(R.string.iap_error_unavailable);
            }
            Intrinsics.checkNotNull(string);
            return string;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void purchaseUpdatedListener$lambda$0(InAppPurchaser inAppPurchaser, BillingResult billingResult, List list) {
        Purchase purchase;
        Purchase purchase2;
        Purchase purchase3;
        Intrinsics.checkNotNullParameter(billingResult, "billingResult");
        if (billingResult.getResponseCode() == 0 && list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                Purchase purchase4 = (Purchase) it2.next();
                Timber.INSTANCE.d("Purchase state changed>>>" + purchase4.getPurchaseState(), new Object[0]);
                if (purchase4.getPurchaseState() == 1) {
                    Function2<? super Purchase, ? super Boolean, Unit> function2 = inAppPurchaser.onPurchaseCompleted;
                    if (function2 != null) {
                        Intrinsics.checkNotNull(purchase4);
                        function2.invoke(purchase4, true);
                    }
                } else {
                    Function2<? super Purchase, ? super Boolean, Unit> function3 = inAppPurchaser.onPurchaseCompleted;
                    if (function3 != null) {
                        Intrinsics.checkNotNull(purchase4);
                        function3.invoke(purchase4, false);
                    }
                }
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
            Function0<Unit> function0 = inAppPurchaser.onPurchaseCancelledListener;
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        if (billingResult.getResponseCode() == 7) {
            Timber.Companion companion2 = Timber.INSTANCE;
            if (list != null && (purchase2 = (Purchase) CollectionsKt.firstOrNull(list)) != null) {
                numValueOf = Integer.valueOf(purchase2.getPurchaseState());
            }
            companion2.d("Purchase already owned>>>" + numValueOf, new Object[0]);
            Function0<Unit> function1 = inAppPurchaser.onItemOwnedListener;
            if (function1 != null) {
                function1.invoke();
                return;
            }
            return;
        }
        Timber.Companion companion3 = Timber.INSTANCE;
        if (list != null && (purchase = (Purchase) CollectionsKt.firstOrNull(list)) != null) {
            numValueOf = Integer.valueOf(purchase.getPurchaseState());
        }
        companion3.d("Purchase error>>>" + numValueOf, new Object[0]);
        Function1<? super Integer, Unit> function4 = inAppPurchaser.onPurchaseErrorListener;
        if (function4 != null) {
            function4.invoke(Integer.valueOf(billingResult.getResponseCode()));
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.utils.InAppPurchaser$initialize$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: InAppPurchaser.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Lkotlin/Result;", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.utils.InAppPurchaser$initialize$1", f = "InAppPurchaser.kt", i = {0}, l = {117}, m = "invokeSuspend", n = {"$this$callbackFlow"}, nl = {118}, s = {"L$0"}, v = 2)
    static final class C05811 extends SuspendLambda implements Function2<ProducerScope<? super Result<? extends Boolean>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C05811(Continuation<? super C05811> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C05811 c05811 = InAppPurchaser.this.new C05811(continuation);
            c05811.L$0 = obj;
            return c05811;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(ProducerScope<? super Result<? extends Boolean>> producerScope, Continuation<? super Unit> continuation) {
            return invoke2((ProducerScope<? super Result<Boolean>>) producerScope, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(ProducerScope<? super Result<Boolean>> producerScope, Continuation<? super Unit> continuation) {
            return ((C05811) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            final ProducerScope producerScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (InAppPurchaser.this.billingClient != null) {
                    Result.Companion companion = Result.INSTANCE;
                    producerScope.mo2891trySendJP2dKIU(Result.m1372boximpl(Result.m1373constructorimpl(Boxing.boxBoolean(true))));
                }
                InAppPurchaser inAppPurchaser = InAppPurchaser.this;
                inAppPurchaser.billingClient = BillingClient.newBuilder(inAppPurchaser.activity).setListener(InAppPurchaser.this.purchaseUpdatedListener).enablePendingPurchases(InAppPurchaser.this.pendingPurchasesParams).enableAutoServiceReconnection().build();
                BillingClient billingClient = InAppPurchaser.this.billingClient;
                if (billingClient != null) {
                    billingClient.startConnection(new BillingClientStateListener() { // from class: com.piaggio.bike.utils.InAppPurchaser.initialize.1.1
                        @Override // com.android.billingclient.api.BillingClientStateListener
                        public void onBillingSetupFinished(BillingResult billingResult) {
                            Intrinsics.checkNotNullParameter(billingResult, "billingResult");
                            if (billingResult.getResponseCode() == 0) {
                                ProducerScope<Result<Boolean>> producerScope2 = producerScope;
                                Result.Companion companion2 = Result.INSTANCE;
                                producerScope2.mo2891trySendJP2dKIU(Result.m1372boximpl(Result.m1373constructorimpl(true)));
                            } else {
                                ProducerScope<Result<Boolean>> producerScope3 = producerScope;
                                Result.Companion companion3 = Result.INSTANCE;
                                producerScope3.mo2891trySendJP2dKIU(Result.m1372boximpl(Result.m1373constructorimpl(ResultKt.createFailure(new BillingSetupFailedException(billingResult.getResponseCode())))));
                            }
                        }

                        @Override // com.android.billingclient.api.BillingClientStateListener
                        public void onBillingServiceDisconnected() {
                            ProducerScope<Result<Boolean>> producerScope2 = producerScope;
                            Result.Companion companion2 = Result.INSTANCE;
                            producerScope2.mo2891trySendJP2dKIU(Result.m1372boximpl(Result.m1373constructorimpl(ResultKt.createFailure(new BillingServiceDisconnectedException()))));
                        }
                    });
                }
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.label = 1;
                if (ProduceKt.awaitClose$default(producerScope, null, this, 1, null) == coroutine_suspended) {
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

    public final Flow<Result<Boolean>> initialize() {
        return FlowKt.callbackFlow(new C05811(null));
    }

    public final void release() {
        BillingClient billingClient = this.billingClient;
        if (billingClient != null) {
            billingClient.endConnection();
        }
        this.billingClient = null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object queryProduct(String str, String str2, Continuation<? super ProductDetails> continuation) {
        C05831 c05831;
        List<ProductDetails> productDetailsList;
        if (continuation instanceof C05831) {
            c05831 = (C05831) continuation;
            if ((c05831.label & Integer.MIN_VALUE) != 0) {
                c05831.label -= Integer.MIN_VALUE;
            } else {
                c05831 = new C05831(continuation);
            }
        } else {
            c05831 = new C05831(continuation);
        }
        Object objQueryProductDetails = c05831.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c05831.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objQueryProductDetails);
            ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf(QueryProductDetailsParams.Product.newBuilder().setProductId(str).setProductType(str2).build());
            QueryProductDetailsParams queryProductDetailsParamsBuild = QueryProductDetailsParams.newBuilder().setProductList(arrayListArrayListOf).build();
            Intrinsics.checkNotNullExpressionValue(queryProductDetailsParamsBuild, "build(...)");
            BillingClient billingClient = this.billingClient;
            if (billingClient == null) {
                return null;
            }
            c05831.L$0 = SpillingKt.nullOutSpilledVariable(str);
            c05831.L$1 = SpillingKt.nullOutSpilledVariable(str2);
            c05831.L$2 = SpillingKt.nullOutSpilledVariable(arrayListArrayListOf);
            c05831.L$3 = SpillingKt.nullOutSpilledVariable(queryProductDetailsParamsBuild);
            c05831.label = 1;
            objQueryProductDetails = BillingClientKotlinKt.queryProductDetails(billingClient, queryProductDetailsParamsBuild, c05831);
            if (objQueryProductDetails == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objQueryProductDetails);
        }
        ProductDetailsResult productDetailsResult = (ProductDetailsResult) objQueryProductDetails;
        if (productDetailsResult == null || (productDetailsList = productDetailsResult.getProductDetailsList()) == null) {
            return null;
        }
        return (ProductDetails) CollectionsKt.firstOrNull((List) productDetailsList);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0077  */
    /* JADX WARN: Code duplicated, block: B:31:0x0085  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object queryIncompletePurchase(Continuation<? super List<? extends Purchase>> continuation) {
        C05821 c05821;
        PurchasesResult purchasesResult;
        Integer numBoxInt;
        String debugMessage;
        List<Purchase> purchasesList;
        List<Purchase> purchasesList2;
        BillingResult billingResult;
        BillingResult billingResult2;
        if (continuation instanceof C05821) {
            c05821 = (C05821) continuation;
            if ((c05821.label & Integer.MIN_VALUE) != 0) {
                c05821.label -= Integer.MIN_VALUE;
            } else {
                c05821 = new C05821(continuation);
            }
        } else {
            c05821 = new C05821(continuation);
        }
        Object objQueryPurchasesAsync = c05821.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c05821.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objQueryPurchasesAsync);
            QueryPurchasesParams queryPurchasesParamsBuild = QueryPurchasesParams.newBuilder().setProductType("inapp").build();
            Intrinsics.checkNotNullExpressionValue(queryPurchasesParamsBuild, "build(...)");
            BillingClient billingClient = this.billingClient;
            if (billingClient != null) {
                c05821.L$0 = SpillingKt.nullOutSpilledVariable(queryPurchasesParamsBuild);
                c05821.label = 1;
                objQueryPurchasesAsync = BillingClientKotlinKt.queryPurchasesAsync(billingClient, queryPurchasesParamsBuild, c05821);
                if (objQueryPurchasesAsync == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                purchasesResult = null;
            }
            Timber.Companion companion = Timber.INSTANCE;
            if (purchasesResult != null || (billingResult2 = purchasesResult.getBillingResult()) == null) {
                numBoxInt = null;
            } else {
                numBoxInt = Boxing.boxInt(billingResult2.getResponseCode());
            }
            if (purchasesResult != null || (billingResult = purchasesResult.getBillingResult()) == null) {
                debugMessage = null;
            } else {
                debugMessage = billingResult.getDebugMessage();
            }
            companion.d("[BL] Query incomplete purchases; response code: " + numBoxInt + " debug message: " + debugMessage, new Object[0]);
            Timber.Companion companion2 = Timber.INSTANCE;
            if (purchasesResult != null) {
                purchasesList = purchasesResult.getPurchasesList();
            } else {
                purchasesList = null;
            }
            companion2.d("[BL] Query incomplete purchases raw list from lib: " + purchasesList, new Object[0]);
            if (purchasesResult != null || (purchasesList2 = purchasesResult.getPurchasesList()) == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : purchasesList2) {
                if (((Purchase) obj).getPurchaseState() != 2) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objQueryPurchasesAsync);
        purchasesResult = (PurchasesResult) objQueryPurchasesAsync;
        Timber.Companion companion3 = Timber.INSTANCE;
        if (purchasesResult != null) {
            numBoxInt = null;
        } else {
            numBoxInt = null;
        }
        if (purchasesResult != null) {
            debugMessage = null;
        } else {
            debugMessage = null;
        }
        companion3.d("[BL] Query incomplete purchases; response code: " + numBoxInt + " debug message: " + debugMessage, new Object[0]);
        Timber.Companion companion4 = Timber.INSTANCE;
        if (purchasesResult != null) {
            purchasesList = purchasesResult.getPurchasesList();
        } else {
            purchasesList = null;
        }
        companion4.d("[BL] Query incomplete purchases raw list from lib: " + purchasesList, new Object[0]);
        if (purchasesResult != null) {
        }
        return null;
    }

    public final void consumeProduct(Purchase purchase) {
        if (purchase == null || purchase.isAcknowledged()) {
            return;
        }
        ConsumeParams consumeParamsBuild = ConsumeParams.newBuilder().setPurchaseToken(purchase.getPurchaseToken()).build();
        Intrinsics.checkNotNullExpressionValue(consumeParamsBuild, "build(...)");
        BillingClient billingClient = this.billingClient;
        if (billingClient != null) {
            billingClient.consumeAsync(consumeParamsBuild, new ConsumeResponseListener() { // from class: com.piaggio.bike.utils.InAppPurchaser$$ExternalSyntheticLambda0
                @Override // com.android.billingclient.api.ConsumeResponseListener
                public final void onConsumeResponse(BillingResult billingResult, String str) {
                    InAppPurchaser.consumeProduct$lambda$0(billingResult, str);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void consumeProduct$lambda$0(BillingResult billingResult, String purchaseToken) {
        Intrinsics.checkNotNullParameter(billingResult, "billingResult");
        Intrinsics.checkNotNullParameter(purchaseToken, "purchaseToken");
        Timber.INSTANCE.d(">>>>handleConsumableProductResponseCode:" + billingResult.getResponseCode(), new Object[0]);
        if (billingResult.getResponseCode() == 0) {
            Timber.INSTANCE.d("Purchase consumed>>>>>>: " + purchaseToken, new Object[0]);
            return;
        }
        Timber.INSTANCE.d("Purchase consume failed>>>>>>: " + purchaseToken, new Object[0]);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.utils.InAppPurchaser$consumeProductSync$1, reason: invalid class name */
    /* JADX INFO: compiled from: InAppPurchaser.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Lkotlin/Pair;", "", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.utils.InAppPurchaser$consumeProductSync$1", f = "InAppPurchaser.kt", i = {0}, l = {197}, m = "invokeSuspend", n = {"$this$callbackFlow"}, nl = {198}, s = {"L$0"}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<ProducerScope<? super Pair<? extends Boolean, ? extends Integer>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ Purchase $purchase;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ InAppPurchaser this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Purchase purchase, InAppPurchaser inAppPurchaser, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$purchase = purchase;
            this.this$0 = inAppPurchaser;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$purchase, this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(ProducerScope<? super Pair<? extends Boolean, ? extends Integer>> producerScope, Continuation<? super Unit> continuation) {
            return invoke2((ProducerScope<? super Pair<Boolean, Integer>>) producerScope, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(ProducerScope<? super Pair<Boolean, Integer>> producerScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            final ProducerScope producerScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$purchase.isAcknowledged()) {
                    ChannelResult.m2906boximpl(producerScope.mo2891trySendJP2dKIU(new Pair(Boxing.boxBoolean(true), Boxing.boxInt(0))));
                } else {
                    ConsumeParams consumeParamsBuild = ConsumeParams.newBuilder().setPurchaseToken(this.$purchase.getPurchaseToken()).build();
                    Intrinsics.checkNotNullExpressionValue(consumeParamsBuild, "build(...)");
                    BillingClient billingClient = this.this$0.billingClient;
                    if (billingClient != null) {
                        billingClient.consumeAsync(consumeParamsBuild, new ConsumeResponseListener() { // from class: com.piaggio.bike.utils.InAppPurchaser$consumeProductSync$1$$ExternalSyntheticLambda0
                            @Override // com.android.billingclient.api.ConsumeResponseListener
                            public final void onConsumeResponse(BillingResult billingResult, String str) {
                                InAppPurchaser.AnonymousClass1.invokeSuspend$lambda$0(producerScope, billingResult, str);
                            }
                        });
                    }
                }
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.label = 1;
                if (ProduceKt.awaitClose$default(producerScope, null, this, 1, null) == coroutine_suspended) {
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

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0(ProducerScope producerScope, BillingResult billingResult, String str) {
            Timber.INSTANCE.d(">>>>handleConsumableProductResponseCode:" + billingResult.getResponseCode(), new Object[0]);
            if (billingResult.getResponseCode() == 0) {
                Timber.INSTANCE.d("Purchase consumed>>>>>>: " + str, new Object[0]);
                producerScope.mo2891trySendJP2dKIU(new Pair(true, Integer.valueOf(billingResult.getResponseCode())));
                return;
            }
            Timber.INSTANCE.d("Purchase consume failed>>>>>>: " + str, new Object[0]);
            producerScope.mo2891trySendJP2dKIU(new Pair(false, Integer.valueOf(billingResult.getResponseCode())));
        }
    }

    public final Flow<Pair<Boolean, Integer>> consumeProductSync(Purchase purchase) {
        Intrinsics.checkNotNullParameter(purchase, "purchase");
        return FlowKt.callbackFlow(new AnonymousClass1(purchase, this, null));
    }

    public final void showBillingDialog(ProductDetails productDetails) {
        Intrinsics.checkNotNullParameter(productDetails, "productDetails");
        BillingFlowParams billingFlowParamsBuild = BillingFlowParams.newBuilder().setProductDetailsParamsList(CollectionsKt.listOf(BillingFlowParams.ProductDetailsParams.newBuilder().setProductDetails(productDetails).build())).build();
        Intrinsics.checkNotNullExpressionValue(billingFlowParamsBuild, "build(...)");
        BillingClient billingClient = this.billingClient;
        if (billingClient != null) {
            billingClient.launchBillingFlow(this.activity, billingFlowParamsBuild);
        }
    }

    /* JADX INFO: compiled from: InAppPurchaser.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/piaggio/bike/utils/InAppPurchaser$BillingSetupFailedException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "responseCode", "", "<init>", "(I)V", "getResponseCode", "()I", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class BillingSetupFailedException extends Exception {
        private final int responseCode;

        public BillingSetupFailedException(int i) {
            this.responseCode = i;
        }

        public final int getResponseCode() {
            return this.responseCode;
        }
    }
}
