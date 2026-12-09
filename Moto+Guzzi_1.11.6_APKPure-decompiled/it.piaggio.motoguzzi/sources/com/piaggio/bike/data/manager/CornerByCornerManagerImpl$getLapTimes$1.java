package com.piaggio.bike.data.manager;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: CornerByCornerManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.piaggio.bike.data.manager.CornerByCornerManagerImpl", f = "CornerByCornerManager.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {382, 384}, m = "getLapTimes-gIAlu-s", n = {"circuitName", "circuitNameWithUnderscores", "updatedCircuitList", "circuitName", "circuitNameWithUnderscores", "updatedCircuitList", "vin"}, nl = {383, 385}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"}, v = 2)
final class CornerByCornerManagerImpl$getLapTimes$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CornerByCornerManagerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CornerByCornerManagerImpl$getLapTimes$1(CornerByCornerManagerImpl cornerByCornerManagerImpl, Continuation<? super CornerByCornerManagerImpl$getLapTimes$1> continuation) {
        super(continuation);
        this.this$0 = cornerByCornerManagerImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo974getLapTimesgIAlus = this.this$0.mo974getLapTimesgIAlus(null, this);
        return objMo974getLapTimesgIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo974getLapTimesgIAlus : Result.m1372boximpl(objMo974getLapTimesgIAlus);
    }
}
