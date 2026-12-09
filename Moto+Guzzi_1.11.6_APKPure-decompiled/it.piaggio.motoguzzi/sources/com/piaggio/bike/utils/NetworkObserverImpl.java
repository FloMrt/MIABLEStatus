package com.piaggio.bike.utils;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import androidx.constraintlayout.widget.ConstraintLayout;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.apache.commons.jexl2.parser.ParserConstants;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: NetworkObserver.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/piaggio/bike/utils/NetworkObserverImpl;", "Lcom/piaggio/bike/utils/NetworkObserver;", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "connectionManager", "Landroid/net/ConnectivityManager;", "observe", "Lkotlinx/coroutines/flow/Flow;", "Lcom/piaggio/bike/utils/NetworkObserver$Status;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NetworkObserverImpl implements NetworkObserver {
    private final ConnectivityManager connectionManager;

    public NetworkObserverImpl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("connectivity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.connectionManager = (ConnectivityManager) systemService;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.utils.NetworkObserverImpl$observe$1, reason: invalid class name */
    /* JADX INFO: compiled from: NetworkObserver.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Lcom/piaggio/bike/utils/NetworkObserver$Status;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.utils.NetworkObserverImpl$observe$1", f = "NetworkObserver.kt", i = {0, 0}, l = {ParserConstants.STRING_LITERAL}, m = "invokeSuspend", n = {"$this$callbackFlow", "callback"}, nl = {ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT}, s = {"L$0", "L$1"}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<ProducerScope<? super NetworkObserver.Status>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = NetworkObserverImpl.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ProducerScope<? super NetworkObserver.Status> producerScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r7v1, types: [com.piaggio.bike.utils.NetworkObserverImpl$observe$1$callback$1, java.lang.Object] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            final ProducerScope producerScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final ?? r7 = new ConnectivityManager.NetworkCallback() { // from class: com.piaggio.bike.utils.NetworkObserverImpl$observe$1$callback$1
                    @Override // android.net.ConnectivityManager.NetworkCallback
                    public void onAvailable(Network network) {
                        Intrinsics.checkNotNullParameter(network, "network");
                        super.onAvailable(network);
                        BuildersKt__Builders_commonKt.launch$default(producerScope, null, null, new NetworkObserverImpl$observe$1$callback$1$onAvailable$1(producerScope, null), 3, null);
                    }

                    @Override // android.net.ConnectivityManager.NetworkCallback
                    public void onLosing(Network network, int maxMsToLive) {
                        Intrinsics.checkNotNullParameter(network, "network");
                        super.onLosing(network, maxMsToLive);
                        BuildersKt__Builders_commonKt.launch$default(producerScope, null, null, new NetworkObserverImpl$observe$1$callback$1$onLosing$1(producerScope, null), 3, null);
                    }

                    @Override // android.net.ConnectivityManager.NetworkCallback
                    public void onLost(Network network) {
                        Intrinsics.checkNotNullParameter(network, "network");
                        super.onLost(network);
                        BuildersKt__Builders_commonKt.launch$default(producerScope, null, null, new NetworkObserverImpl$observe$1$callback$1$onLost$1(producerScope, null), 3, null);
                    }

                    @Override // android.net.ConnectivityManager.NetworkCallback
                    public void onUnavailable() {
                        super.onUnavailable();
                        BuildersKt__Builders_commonKt.launch$default(producerScope, null, null, new NetworkObserverImpl$observe$1$callback$1$onUnavailable$1(producerScope, null), 3, null);
                    }
                };
                NetworkObserverImpl.this.connectionManager.registerDefaultNetworkCallback((ConnectivityManager.NetworkCallback) r7);
                final NetworkObserverImpl networkObserverImpl = NetworkObserverImpl.this;
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(r7);
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, new Function0() { // from class: com.piaggio.bike.utils.NetworkObserverImpl$observe$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return NetworkObserverImpl.AnonymousClass1.invokeSuspend$lambda$0(networkObserverImpl, r7);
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
        public static final Unit invokeSuspend$lambda$0(NetworkObserverImpl networkObserverImpl, NetworkObserverImpl$observe$1$callback$1 networkObserverImpl$observe$1$callback$1) {
            networkObserverImpl.connectionManager.unregisterNetworkCallback(networkObserverImpl$observe$1$callback$1);
            return Unit.INSTANCE;
        }
    }

    @Override // com.piaggio.bike.utils.NetworkObserver
    public Flow<NetworkObserver.Status> observe() {
        return FlowKt.callbackFlow(new AnonymousClass1(null));
    }
}
