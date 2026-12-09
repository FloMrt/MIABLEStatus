package it.dtales.aprilia.navigator.places;

import it.dtales.aprilia.navigator.places.model.SearchResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.SendChannel;

/* JADX INFO: compiled from: SearchPlaceAsyncManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "it", "", "Lit/dtales/aprilia/navigator/places/model/SearchResult;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "it.dtales.aprilia.navigator.places.SearchPlaceAsyncManager$suggestDestination$1$job$1", f = "SearchPlaceAsyncManager.kt", i = {0}, l = {31}, m = "invokeSuspend", n = {"it"}, nl = {32}, s = {"L$0"}, v = 2)
final class SearchPlaceAsyncManager$suggestDestination$1$job$1 extends SuspendLambda implements Function2<List<? extends SearchResult>, Continuation<? super Unit>, Object> {
    final /* synthetic */ ProducerScope<List<SearchResult>> $$this$callbackFlow;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    SearchPlaceAsyncManager$suggestDestination$1$job$1(ProducerScope<? super List<SearchResult>> producerScope, Continuation<? super SearchPlaceAsyncManager$suggestDestination$1$job$1> continuation) {
        super(2, continuation);
        this.$$this$callbackFlow = producerScope;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SearchPlaceAsyncManager$suggestDestination$1$job$1 searchPlaceAsyncManager$suggestDestination$1$job$1 = new SearchPlaceAsyncManager$suggestDestination$1$job$1(this.$$this$callbackFlow, continuation);
        searchPlaceAsyncManager$suggestDestination$1$job$1.L$0 = obj;
        return searchPlaceAsyncManager$suggestDestination$1$job$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(List<? extends SearchResult> list, Continuation<? super Unit> continuation) {
        return invoke2((List<SearchResult>) list, continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(List<SearchResult> list, Continuation<? super Unit> continuation) {
        return ((SearchPlaceAsyncManager$suggestDestination$1$job$1) create(list, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<SearchResult> list = (List) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.L$0 = SpillingKt.nullOutSpilledVariable(list);
            this.label = 1;
            if (this.$$this$callbackFlow.send(list, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        SendChannel.DefaultImpls.close$default(this.$$this$callbackFlow, null, 1, null);
        return Unit.INSTANCE;
    }
}
