package com.piaggio.bike.data.manager;

import com.hella.pmp3lib.BLE;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: CornerByCornerManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.piaggio.bike.data.manager.CornerByCornerManagerImpl", f = "CornerByCornerManager.kt", i = {0, 0}, l = {BLE.Interfaces.BLEOperationCallback.EVENT_ID_RUNTIME_DATA}, m = "getCornerByCornerSettings-gIAlu-s", n = {"circuitId", "userId"}, nl = {203}, s = {"L$0", "L$1"}, v = 2)
final class CornerByCornerManagerImpl$getCornerByCornerSettings$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CornerByCornerManagerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CornerByCornerManagerImpl$getCornerByCornerSettings$1(CornerByCornerManagerImpl cornerByCornerManagerImpl, Continuation<? super CornerByCornerManagerImpl$getCornerByCornerSettings$1> continuation) {
        super(continuation);
        this.this$0 = cornerByCornerManagerImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo973getCornerByCornerSettingsgIAlus = this.this$0.mo973getCornerByCornerSettingsgIAlus(null, this);
        return objMo973getCornerByCornerSettingsgIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo973getCornerByCornerSettingsgIAlus : Result.m1372boximpl(objMo973getCornerByCornerSettingsgIAlus);
    }
}
