package com.piaggio.bike.data.manager;

import com.facebook.internal.FacebookRequestErrorClassification;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: CornerByCornerManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.piaggio.bike.data.manager.CornerByCornerManagerImpl", f = "CornerByCornerManager.kt", i = {0, 1, 1, 1}, l = {FacebookRequestErrorClassification.EC_APP_NOT_INSTALLED, 414}, m = "fetchCircuitTelemetryFiles-gIAlu-s", n = {"circuitNames", "circuitNames", "fileNames", "$i$a$-onSuccess-CornerByCornerManagerImpl$fetchCircuitTelemetryFiles$2"}, nl = {413, 415}, s = {"L$0", "L$0", "L$1", "I$0"}, v = 2)
final class CornerByCornerManagerImpl$fetchCircuitTelemetryFiles$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CornerByCornerManagerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CornerByCornerManagerImpl$fetchCircuitTelemetryFiles$1(CornerByCornerManagerImpl cornerByCornerManagerImpl, Continuation<? super CornerByCornerManagerImpl$fetchCircuitTelemetryFiles$1> continuation) {
        super(continuation);
        this.this$0 = cornerByCornerManagerImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo968fetchCircuitTelemetryFilesgIAlus = this.this$0.mo968fetchCircuitTelemetryFilesgIAlus(null, this);
        return objMo968fetchCircuitTelemetryFilesgIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo968fetchCircuitTelemetryFilesgIAlus : Result.m1372boximpl(objMo968fetchCircuitTelemetryFilesgIAlus);
    }
}
