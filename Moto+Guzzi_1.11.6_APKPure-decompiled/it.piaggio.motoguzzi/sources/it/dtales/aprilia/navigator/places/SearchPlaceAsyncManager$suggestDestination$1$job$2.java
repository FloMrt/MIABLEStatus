package it.dtales.aprilia.navigator.places;

import it.dtales.aprilia.navigator.places.model.SearchResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: SearchPlaceAsyncManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lit/dtales/aprilia/navigator/places/model/SearchResult;", "throwable", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "it.dtales.aprilia.navigator.places.SearchPlaceAsyncManager$suggestDestination$1$job$2", f = "SearchPlaceAsyncManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class SearchPlaceAsyncManager$suggestDestination$1$job$2 extends SuspendLambda implements Function3<FlowCollector<? super List<? extends SearchResult>>, Throwable, Continuation<? super Unit>, Object> {
    final /* synthetic */ ProducerScope<List<SearchResult>> $$this$callbackFlow;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    SearchPlaceAsyncManager$suggestDestination$1$job$2(ProducerScope<? super List<SearchResult>> producerScope, Continuation<? super SearchPlaceAsyncManager$suggestDestination$1$job$2> continuation) {
        super(3, continuation);
        this.$$this$callbackFlow = producerScope;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super List<? extends SearchResult>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        return invoke2((FlowCollector<? super List<SearchResult>>) flowCollector, th, continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(FlowCollector<? super List<SearchResult>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        SearchPlaceAsyncManager$suggestDestination$1$job$2 searchPlaceAsyncManager$suggestDestination$1$job$2 = new SearchPlaceAsyncManager$suggestDestination$1$job$2(this.$$this$callbackFlow, continuation);
        searchPlaceAsyncManager$suggestDestination$1$job$2.L$0 = th;
        return searchPlaceAsyncManager$suggestDestination$1$job$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Throwable th = (Throwable) this.L$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.$$this$callbackFlow.close(th);
        return Unit.INSTANCE;
    }
}
