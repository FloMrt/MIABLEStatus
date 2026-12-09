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
@DebugMetadata(c = "com.piaggio.bike.data.manager.CornerByCornerManagerImpl", f = "CornerByCornerManager.kt", i = {0}, l = {174}, m = "fetchCircuitDetail-gIAlu-s", n = {"circuit"}, nl = {175}, s = {"L$0"}, v = 2)
final class CornerByCornerManagerImpl$fetchCircuitDetail$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CornerByCornerManagerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CornerByCornerManagerImpl$fetchCircuitDetail$1(CornerByCornerManagerImpl cornerByCornerManagerImpl, Continuation<? super CornerByCornerManagerImpl$fetchCircuitDetail$1> continuation) {
        super(continuation);
        this.this$0 = cornerByCornerManagerImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo967fetchCircuitDetailgIAlus = this.this$0.mo967fetchCircuitDetailgIAlus(null, this);
        return objMo967fetchCircuitDetailgIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo967fetchCircuitDetailgIAlus : Result.m1372boximpl(objMo967fetchCircuitDetailgIAlus);
    }
}
