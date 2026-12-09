package it.dtales.aprilia.navigator.places;

import android.content.Context;
import com.here.sdk.core.GeoCoordinates;
import it.dtales.aprilia.navigator.places.model.SearchResult;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import org.apache.commons.jexl2.parser.ParserConstants;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: SearchPlaceAsyncManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000A\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\"\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u001a\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u00102\u0006\u0010\u0013\u001a\u00020\u0014R\u0010\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\bR\u001a\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lit/dtales/aprilia/navigator/places/SearchPlaceAsyncManager;", "", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "searchPlaceManagerCallback", "it/dtales/aprilia/navigator/places/SearchPlaceAsyncManager$searchPlaceManagerCallback$1", "Lit/dtales/aprilia/navigator/places/SearchPlaceAsyncManager$searchPlaceManagerCallback$1;", "_searchResultSharedFlow", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "", "Lit/dtales/aprilia/navigator/places/model/SearchResult;", "searchPlaceManager", "Lit/dtales/aprilia/navigator/places/SearchPlaceManager;", "suggestDestination", "Lkotlinx/coroutines/flow/Flow;", "text", "", "coordinates", "Lcom/here/sdk/core/GeoCoordinates;", "searchDestination", "navigator_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SearchPlaceAsyncManager {
    private final MutableSharedFlow<List<SearchResult>> _searchResultSharedFlow;
    private final SearchPlaceManager searchPlaceManager;
    private final SearchPlaceAsyncManager$searchPlaceManagerCallback$1 searchPlaceManagerCallback;

    /* JADX WARN: Type inference failed for: r0v1, types: [it.dtales.aprilia.navigator.places.SearchPlaceAsyncManager$searchPlaceManagerCallback$1] */
    public SearchPlaceAsyncManager(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ?? r0 = new SearchPlaceManager.Delegate() { // from class: it.dtales.aprilia.navigator.places.SearchPlaceAsyncManager$searchPlaceManagerCallback$1
            @Override // it.dtales.aprilia.navigator.places.SearchPlaceManager.Delegate
            public void onSearchResultAvailable(List<SearchResult> list) {
                Intrinsics.checkNotNullParameter(list, "list");
                this.this$0._searchResultSharedFlow.tryEmit(list);
            }
        };
        this.searchPlaceManagerCallback = r0;
        this._searchResultSharedFlow = SharedFlowKt.MutableSharedFlow$default(0, 3, BufferOverflow.DROP_OLDEST, 1, null);
        this.searchPlaceManager = new SearchPlaceManager(context, (SearchPlaceManager.Delegate) r0);
    }

    /* JADX INFO: renamed from: it.dtales.aprilia.navigator.places.SearchPlaceAsyncManager$suggestDestination$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SearchPlaceAsyncManager.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "", "Lit/dtales/aprilia/navigator/places/model/SearchResult;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "it.dtales.aprilia.navigator.places.SearchPlaceAsyncManager$suggestDestination$1", f = "SearchPlaceAsyncManager.kt", i = {0, 0}, l = {41}, m = "invokeSuspend", n = {"$this$callbackFlow", "job"}, nl = {44}, s = {"L$0", "L$1"}, v = 2)
    static final class C05901 extends SuspendLambda implements Function2<ProducerScope<? super List<? extends SearchResult>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ GeoCoordinates $coordinates;
        final /* synthetic */ String $text;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05901(String str, GeoCoordinates geoCoordinates, Continuation<? super C05901> continuation) {
            super(2, continuation);
            this.$text = str;
            this.$coordinates = geoCoordinates;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C05901 c05901 = SearchPlaceAsyncManager.this.new C05901(this.$text, this.$coordinates, continuation);
            c05901.L$0 = obj;
            return c05901;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(ProducerScope<? super List<? extends SearchResult>> producerScope, Continuation<? super Unit> continuation) {
            return invoke2((ProducerScope<? super List<SearchResult>>) producerScope, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(ProducerScope<? super List<SearchResult>> producerScope, Continuation<? super Unit> continuation) {
            return ((C05901) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final Job jobLaunchIn = FlowKt.launchIn(FlowKt.m2928catch(FlowKt.onEach(SearchPlaceAsyncManager.this._searchResultSharedFlow, new SearchPlaceAsyncManager$suggestDestination$1$job$1(producerScope, null)), new SearchPlaceAsyncManager$suggestDestination$1$job$2(producerScope, null)), producerScope);
                SearchPlaceAsyncManager.this.searchPlaceManager.suggestDestination(this.$text, this.$coordinates);
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(jobLaunchIn);
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, new Function0() { // from class: it.dtales.aprilia.navigator.places.SearchPlaceAsyncManager$suggestDestination$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SearchPlaceAsyncManager.C05901.invokeSuspend$lambda$0(jobLaunchIn);
                    }
                }, this) == coroutine_suspended) {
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

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(Job job) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            return Unit.INSTANCE;
        }
    }

    public final Flow<List<SearchResult>> suggestDestination(String text, GeoCoordinates coordinates) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        return FlowKt.callbackFlow(new C05901(text, coordinates, null));
    }

    /* JADX INFO: renamed from: it.dtales.aprilia.navigator.places.SearchPlaceAsyncManager$searchDestination$1, reason: invalid class name */
    /* JADX INFO: compiled from: SearchPlaceAsyncManager.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "", "Lit/dtales/aprilia/navigator/places/model/SearchResult;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "it.dtales.aprilia.navigator.places.SearchPlaceAsyncManager$searchDestination$1", f = "SearchPlaceAsyncManager.kt", i = {0, 0}, l = {ParserConstants.REGISTER}, m = "invokeSuspend", n = {"$this$callbackFlow", "job"}, nl = {ParserConstants.STRING_LITERAL}, s = {"L$0", "L$1"}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<ProducerScope<? super List<? extends SearchResult>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ GeoCoordinates $coordinates;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(GeoCoordinates geoCoordinates, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$coordinates = geoCoordinates;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = SearchPlaceAsyncManager.this.new AnonymousClass1(this.$coordinates, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(ProducerScope<? super List<? extends SearchResult>> producerScope, Continuation<? super Unit> continuation) {
            return invoke2((ProducerScope<? super List<SearchResult>>) producerScope, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(ProducerScope<? super List<SearchResult>> producerScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final Job jobLaunchIn = FlowKt.launchIn(FlowKt.m2928catch(FlowKt.onEach(SearchPlaceAsyncManager.this._searchResultSharedFlow, new SearchPlaceAsyncManager$searchDestination$1$job$1(producerScope, null)), new SearchPlaceAsyncManager$searchDestination$1$job$2(producerScope, null)), producerScope);
                SearchPlaceAsyncManager.this.searchPlaceManager.searchDestination(this.$coordinates);
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(jobLaunchIn);
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, new Function0() { // from class: it.dtales.aprilia.navigator.places.SearchPlaceAsyncManager$searchDestination$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SearchPlaceAsyncManager.AnonymousClass1.invokeSuspend$lambda$0(jobLaunchIn);
                    }
                }, this) == coroutine_suspended) {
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

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(Job job) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            return Unit.INSTANCE;
        }
    }

    public final Flow<List<SearchResult>> searchDestination(GeoCoordinates coordinates) {
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        return FlowKt.callbackFlow(new AnonymousClass1(coordinates, null));
    }
}
