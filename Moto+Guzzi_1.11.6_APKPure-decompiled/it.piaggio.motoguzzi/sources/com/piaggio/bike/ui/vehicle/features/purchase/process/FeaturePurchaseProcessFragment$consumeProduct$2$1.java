package com.piaggio.bike.ui.vehicle.features.purchase.process;

import androidx.lifecycle.LifecycleOwnerKt;
import com.android.billingclient.api.Purchase;
import com.piaggio.bike.R;
import com.piaggio.bike.data.model.AdvancedFeature;
import com.piaggio.bike.utils.InAppPurchaser;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: FeaturePurchaseProcessFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.purchase.process.FeaturePurchaseProcessFragment$consumeProduct$2$1", f = "FeaturePurchaseProcessFragment.kt", i = {}, l = {319}, m = "invokeSuspend", n = {}, nl = {321}, s = {}, v = 2)
final class FeaturePurchaseProcessFragment$consumeProduct$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ AdvancedFeature $feature;
    final /* synthetic */ Purchase $incompletePurchase;
    final /* synthetic */ InAppPurchaser $purchaser;
    int label;
    final /* synthetic */ FeaturePurchaseProcessFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FeaturePurchaseProcessFragment$consumeProduct$2$1(InAppPurchaser inAppPurchaser, Purchase purchase, FeaturePurchaseProcessFragment featurePurchaseProcessFragment, AdvancedFeature advancedFeature, Continuation<? super FeaturePurchaseProcessFragment$consumeProduct$2$1> continuation) {
        super(2, continuation);
        this.$purchaser = inAppPurchaser;
        this.$incompletePurchase = purchase;
        this.this$0 = featurePurchaseProcessFragment;
        this.$feature = advancedFeature;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FeaturePurchaseProcessFragment$consumeProduct$2$1(this.$purchaser, this.$incompletePurchase, this.this$0, this.$feature, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FeaturePurchaseProcessFragment$consumeProduct$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = FlowKt.first(this.$purchaser.consumeProductSync(this.$incompletePurchase), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Pair pair = (Pair) obj;
        if (((Boolean) pair.getFirst()).booleanValue()) {
            this.this$0.getViewModel().sendEvent(FeaturePurchaseProcessContract.Event.ConsumeProductSuccess.INSTANCE);
        } else {
            FeaturePurchaseProcessFragment featurePurchaseProcessFragment = this.this$0;
            int iIntValue = ((Number) pair.getSecond()).intValue();
            String string = this.this$0.getString(R.string.retry);
            final FeaturePurchaseProcessFragment featurePurchaseProcessFragment2 = this.this$0;
            final AdvancedFeature advancedFeature = this.$feature;
            featurePurchaseProcessFragment.showIapErrorDialog(iIntValue, string, new Function0() { // from class: com.piaggio.bike.ui.vehicle.features.purchase.process.FeaturePurchaseProcessFragment$consumeProduct$2$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return FeaturePurchaseProcessFragment$consumeProduct$2$1.invokeSuspend$lambda$0(featurePurchaseProcessFragment2, advancedFeature);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(FeaturePurchaseProcessFragment featurePurchaseProcessFragment, AdvancedFeature advancedFeature) {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(featurePurchaseProcessFragment), null, null, new FeaturePurchaseProcessFragment$consumeProduct$2$1$1$1(featurePurchaseProcessFragment, advancedFeature, null), 3, null);
        return Unit.INSTANCE;
    }
}
