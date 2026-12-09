package com.piaggio.bike.utils;

import androidx.exifinterface.media.ExifInterface;
import com.piaggio.bike.data.entities.ServiceProgram;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: compiled from: Merge.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00042\u0006\u0010\u0005\u001a\u0002H\u0003H\n¨\u0006\u0006"}, d2 = {"<anonymous>", "", ServiceProgram.Intervention.REPLACING, ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/flow/FlowCollector;", "it", "kotlinx/coroutines/flow/FlowKt__MergeKt$flatMapLatest$1"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.piaggio.bike.utils.NetworkObserverKt$flatmapNetwork$$inlined$flatMapLatest$1", f = "NetworkObserver.kt", i = {0, 0}, l = {189}, m = "invokeSuspend", n = {"$this$transformLatest", "it"}, nl = {-1}, s = {"L$0", "L$1"}, v = 2)
public final class NetworkObserverKt$flatmapNetwork$$inlined$flatMapLatest$1<T> extends SuspendLambda implements Function3<FlowCollector<? super T>, NetworkObserver.Status, Continuation<? super Unit>, Object> {
    final /* synthetic */ Flow $onConnected$inlined;
    final /* synthetic */ Flow $onDisconnected$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkObserverKt$flatmapNetwork$$inlined$flatMapLatest$1(Continuation continuation, Flow flow, Flow flow2) {
        super(3, continuation);
        this.$onConnected$inlined = flow;
        this.$onDisconnected$inlined = flow2;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FlowCollector<? super T> flowCollector, NetworkObserver.Status status, Continuation<? super Unit> continuation) {
        NetworkObserverKt$flatmapNetwork$$inlined$flatMapLatest$1 networkObserverKt$flatmapNetwork$$inlined$flatMapLatest$1 = new NetworkObserverKt$flatmapNetwork$$inlined$flatMapLatest$1(continuation, this.$onConnected$inlined, this.$onDisconnected$inlined);
        networkObserverKt$flatmapNetwork$$inlined$flatMapLatest$1.L$0 = flowCollector;
        networkObserverKt$flatmapNetwork$$inlined$flatMapLatest$1.L$1 = status;
        return networkObserverKt$flatmapNetwork$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object obj2 = this.L$1;
            NetworkObserverKt$flatmapNetwork$$inlined$flatMapLatest$1<T> networkObserverKt$flatmapNetwork$$inlined$flatMapLatest$1 = this;
            Flow flow = NetworkObserverKt.isNetworkAvailable((NetworkObserver.Status) obj2) ? this.$onConnected$inlined : this.$onDisconnected$inlined;
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flow, networkObserverKt$flatmapNetwork$$inlined$flatMapLatest$1) == coroutine_suspended) {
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
