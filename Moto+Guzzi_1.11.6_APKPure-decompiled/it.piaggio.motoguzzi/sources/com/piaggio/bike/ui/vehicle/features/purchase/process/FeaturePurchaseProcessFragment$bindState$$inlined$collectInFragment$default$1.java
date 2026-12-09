package com.piaggio.bike.ui.vehicle.features.purchase.process;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: FlowExt.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\n¨\u0006\u0004"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "it", "com/piaggio/bike/core/extension/FlowExt__FlowExtKt$collectIn$1"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.purchase.process.FeaturePurchaseProcessFragment$bindState$$inlined$collectInFragment$default$1", f = "FeaturePurchaseProcessFragment.kt", i = {0, 0, 0, 0}, l = {32}, m = "invokeSuspend", n = {"it", "$completion", "it", "$i$a$-collectInFragment$default-FeaturePurchaseProcessFragment$bindState$1"}, nl = {21}, s = {"L$0", "L$1", "L$2", "I$0"}, v = 2)
public final class FeaturePurchaseProcessFragment$bindState$$inlined$collectInFragment$default$1 extends SuspendLambda implements Function2<FeaturePurchaseProcessContract.State, Continuation<? super Unit>, Object> {
    int I$0;
    /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ FeaturePurchaseProcessFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeaturePurchaseProcessFragment$bindState$$inlined$collectInFragment$default$1(Continuation continuation, FeaturePurchaseProcessFragment featurePurchaseProcessFragment) {
        super(2, continuation);
        this.this$0 = featurePurchaseProcessFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FeaturePurchaseProcessFragment$bindState$$inlined$collectInFragment$default$1 featurePurchaseProcessFragment$bindState$$inlined$collectInFragment$default$1 = new FeaturePurchaseProcessFragment$bindState$$inlined$collectInFragment$default$1(continuation, this.this$0);
        featurePurchaseProcessFragment$bindState$$inlined$collectInFragment$default$1.L$0 = obj;
        return featurePurchaseProcessFragment$bindState$$inlined$collectInFragment$default$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FeaturePurchaseProcessContract.State state, Continuation<? super Unit> continuation) {
        return ((FeaturePurchaseProcessFragment$bindState$$inlined$collectInFragment$default$1) create(state, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2 = this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FeaturePurchaseProcessContract.State state = (FeaturePurchaseProcessContract.State) obj2;
            FeaturePurchaseProcessFragment featurePurchaseProcessFragment = this.this$0;
            this.L$0 = SpillingKt.nullOutSpilledVariable(obj2);
            this.L$1 = SpillingKt.nullOutSpilledVariable(this);
            this.L$2 = SpillingKt.nullOutSpilledVariable(state);
            this.I$0 = 0;
            this.label = 1;
            if (featurePurchaseProcessFragment.renderUI(state, this) == coroutine_suspended) {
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
