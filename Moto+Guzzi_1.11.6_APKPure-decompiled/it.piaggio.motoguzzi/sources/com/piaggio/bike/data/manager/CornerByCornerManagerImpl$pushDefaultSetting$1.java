package com.piaggio.bike.data.manager;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: CornerByCornerManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.piaggio.bike.data.manager.CornerByCornerManagerImpl", f = "CornerByCornerManager.kt", i = {0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3}, l = {215, 221, 223, 226}, m = "pushDefaultSetting-0E7RQCE", n = {JexlScriptEngine.CONTEXT_KEY, "circuitId", JexlScriptEngine.CONTEXT_KEY, "circuitId", "circuit", "circuitDetail", JexlScriptEngine.CONTEXT_KEY, "circuitId", "circuit", "circuitDetail", "setting", JexlScriptEngine.CONTEXT_KEY, "circuitId", "circuit", "circuitDetail", "setting", "res", "$i$a$-onSuccess-CornerByCornerManagerImpl$pushDefaultSetting$3"}, nl = {216, 223, 224, 228}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0"}, v = 2)
final class CornerByCornerManagerImpl$pushDefaultSetting$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CornerByCornerManagerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CornerByCornerManagerImpl$pushDefaultSetting$1(CornerByCornerManagerImpl cornerByCornerManagerImpl, Continuation<? super CornerByCornerManagerImpl$pushDefaultSetting$1> continuation) {
        super(continuation);
        this.this$0 = cornerByCornerManagerImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo976pushDefaultSetting0E7RQCE = this.this$0.mo976pushDefaultSetting0E7RQCE(null, null, this);
        return objMo976pushDefaultSetting0E7RQCE == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo976pushDefaultSetting0E7RQCE : Result.m1372boximpl(objMo976pushDefaultSetting0E7RQCE);
    }
}
