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
@DebugMetadata(c = "com.piaggio.bike.data.manager.CornerByCornerManagerImpl", f = "CornerByCornerManager.kt", i = {0}, l = {525}, m = "getTelemetryFilesFromDashWrapper-gIAlu-s", n = {"circuitNames"}, nl = {537}, s = {"L$0"}, v = 2)
final class CornerByCornerManagerImpl$getTelemetryFilesFromDashWrapper$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CornerByCornerManagerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CornerByCornerManagerImpl$getTelemetryFilesFromDashWrapper$1(CornerByCornerManagerImpl cornerByCornerManagerImpl, Continuation<? super CornerByCornerManagerImpl$getTelemetryFilesFromDashWrapper$1> continuation) {
        super(continuation);
        this.this$0 = cornerByCornerManagerImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM981getTelemetryFilesFromDashWrappergIAlus = this.this$0.m981getTelemetryFilesFromDashWrappergIAlus(null, this);
        return objM981getTelemetryFilesFromDashWrappergIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM981getTelemetryFilesFromDashWrappergIAlus : Result.m1372boximpl(objM981getTelemetryFilesFromDashWrappergIAlus);
    }
}
