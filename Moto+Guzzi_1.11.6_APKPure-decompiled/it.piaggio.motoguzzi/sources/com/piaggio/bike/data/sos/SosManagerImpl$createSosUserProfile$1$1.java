package com.piaggio.bike.data.sos;

import com.piaggio.bike.ui.sos.model.SosUserProfile;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;
import timber.log.Timber;

/* JADX INFO: compiled from: SosManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/piaggio/bike/ui/sos/model/SosUserProfile;", "throwable", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.piaggio.bike.data.sos.SosManagerImpl$createSosUserProfile$1$1", f = "SosManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class SosManagerImpl$createSosUserProfile$1$1 extends SuspendLambda implements Function3<FlowCollector<? super SosUserProfile>, Throwable, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;

    SosManagerImpl$createSosUserProfile$1$1(Continuation<? super SosManagerImpl$createSosUserProfile$1$1> continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FlowCollector<? super SosUserProfile> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        SosManagerImpl$createSosUserProfile$1$1 sosManagerImpl$createSosUserProfile$1$1 = new SosManagerImpl$createSosUserProfile$1$1(continuation);
        sosManagerImpl$createSosUserProfile$1$1.L$0 = th;
        return sosManagerImpl$createSosUserProfile$1$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Throwable th = (Throwable) this.L$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Timber.INSTANCE.e(th);
        return Unit.INSTANCE;
    }
}
