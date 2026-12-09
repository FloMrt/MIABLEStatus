package com.piaggio.bike.utils;

import com.here.posclient.analytics.TrackerEvent;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: InAppConsumer.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.piaggio.bike.utils.InAppConsumer$startConnection$1$onBillingSetupFinished$1", f = "InAppConsumer.kt", i = {}, l = {TrackerEvent.PositioningHybridOutdoor}, m = "invokeSuspend", n = {}, nl = {124}, s = {}, v = 2)
final class InAppConsumer$startConnection$1$onBillingSetupFinished$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ InAppConsumer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InAppConsumer$startConnection$1$onBillingSetupFinished$1(InAppConsumer inAppConsumer, Continuation<? super InAppConsumer$startConnection$1$onBillingSetupFinished$1> continuation) {
        super(2, continuation);
        this.this$0 = inAppConsumer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InAppConsumer$startConnection$1$onBillingSetupFinished$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InAppConsumer$startConnection$1$onBillingSetupFinished$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            InAppConsumer inAppConsumer = this.this$0;
            this.label = 1;
            if (inAppConsumer.consumeProductFromPurchaseToken((String) inAppConsumer.consumeData.getSecond(), this) == coroutine_suspended) {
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
