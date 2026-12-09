package com.piaggio.bike.ui.sos.request;

import androidx.exifinterface.media.ExifInterface;
import com.piaggio.bike.data.entities.ServiceProgram;
import com.piaggio.bike.ui.sos.model.SosConnection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: Merge.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00042\u0006\u0010\u0005\u001a\u0002H\u0003H\n¨\u0006\u0006"}, d2 = {"<anonymous>", "", ServiceProgram.Intervention.REPLACING, ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/flow/FlowCollector;", "it", "kotlinx/coroutines/flow/FlowKt__MergeKt$flatMapLatest$1"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.piaggio.bike.ui.sos.request.SosRequestViewModel$handleAcceptRequestContactAction$$inlined$flatMapLatest$1", f = "SosRequestViewModel.kt", i = {0, 0}, l = {189}, m = "invokeSuspend", n = {"$this$transformLatest", "it"}, nl = {-1}, s = {"L$0", "L$1"}, v = 2)
public final class SosRequestViewModel$handleAcceptRequestContactAction$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3<FlowCollector<? super Unit>, Pair<? extends List<? extends SosConnection>, ? extends Integer>, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ SosRequestViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SosRequestViewModel$handleAcceptRequestContactAction$$inlined$flatMapLatest$1(Continuation continuation, SosRequestViewModel sosRequestViewModel) {
        super(3, continuation);
        this.this$0 = sosRequestViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FlowCollector<? super Unit> flowCollector, Pair<? extends List<? extends SosConnection>, ? extends Integer> pair, Continuation<? super Unit> continuation) {
        SosRequestViewModel$handleAcceptRequestContactAction$$inlined$flatMapLatest$1 sosRequestViewModel$handleAcceptRequestContactAction$$inlined$flatMapLatest$1 = new SosRequestViewModel$handleAcceptRequestContactAction$$inlined$flatMapLatest$1(continuation, this.this$0);
        sosRequestViewModel$handleAcceptRequestContactAction$$inlined$flatMapLatest$1.L$0 = flowCollector;
        sosRequestViewModel$handleAcceptRequestContactAction$$inlined$flatMapLatest$1.L$1 = pair;
        return sosRequestViewModel$handleAcceptRequestContactAction$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object obj2 = this.L$1;
            SosRequestViewModel$handleAcceptRequestContactAction$$inlined$flatMapLatest$1 sosRequestViewModel$handleAcceptRequestContactAction$$inlined$flatMapLatest$1 = this;
            Pair pair = (Pair) obj2;
            List list = (List) pair.component1();
            SosConnection sosConnection = list != null ? (SosConnection) list.get(((Number) pair.component2()).intValue()) : null;
            Intrinsics.checkNotNull(sosConnection);
            Flow<Unit> flowAcceptConnection = this.this$0.sosManager.acceptConnection(sosConnection);
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowAcceptConnection, sosRequestViewModel$handleAcceptRequestContactAction$$inlined$flatMapLatest$1) == coroutine_suspended) {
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
