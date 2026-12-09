package com.piaggio.bike.data.manager;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: UnlockFeatureManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.piaggio.bike.data.manager.FeatureStatusCacheManager$fetchKey$1$1", f = "UnlockFeatureManager.kt", i = {0, 0, 0, 1, 1, 1}, l = {232, 238}, m = "emit", n = {"result", "data", "$i$a$-onSuccess-FeatureStatusCacheManager$fetchKey$1$1$1", "result", "it", "$i$a$-onFailure-FeatureStatusCacheManager$fetchKey$1$1$2"}, nl = {235, 241}, s = {"L$0", "L$2", "I$0", "L$0", "L$2", "I$0"}, v = 2)
final class FeatureStatusCacheManager$fetchKey$1$1$emit$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FeatureStatusCacheManager.AnonymousClass1.C00801<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    FeatureStatusCacheManager$fetchKey$1$1$emit$1(FeatureStatusCacheManager.AnonymousClass1.C00801<? super T> c00801, Continuation<? super FeatureStatusCacheManager$fetchKey$1$1$emit$1> continuation) {
        super(continuation);
        this.this$0 = c00801;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit(Result.m1372boximpl(null), this);
    }
}
