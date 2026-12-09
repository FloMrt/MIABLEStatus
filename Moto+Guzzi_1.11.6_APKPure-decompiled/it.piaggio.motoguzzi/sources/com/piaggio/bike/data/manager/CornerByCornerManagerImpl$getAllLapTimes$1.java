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
@DebugMetadata(c = "com.piaggio.bike.data.manager.CornerByCornerManagerImpl", f = "CornerByCornerManager.kt", i = {0}, l = {370}, m = "getAllLapTimes-IoAF18A", n = {"vin"}, nl = {371}, s = {"L$0"}, v = 2)
final class CornerByCornerManagerImpl$getAllLapTimes$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CornerByCornerManagerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CornerByCornerManagerImpl$getAllLapTimes$1(CornerByCornerManagerImpl cornerByCornerManagerImpl, Continuation<? super CornerByCornerManagerImpl$getAllLapTimes$1> continuation) {
        super(continuation);
        this.this$0 = cornerByCornerManagerImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo971getAllLapTimesIoAF18A = this.this$0.mo971getAllLapTimesIoAF18A(this);
        return objMo971getAllLapTimesIoAF18A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo971getAllLapTimesIoAF18A : Result.m1372boximpl(objMo971getAllLapTimesIoAF18A);
    }
}
