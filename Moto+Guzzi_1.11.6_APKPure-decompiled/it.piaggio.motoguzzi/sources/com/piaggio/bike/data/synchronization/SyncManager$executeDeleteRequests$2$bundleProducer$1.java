package com.piaggio.bike.data.synchronization;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: SyncManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Lcom/piaggio/bike/data/synchronization/SyncWSClient$DeleteRequest;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.piaggio.bike.data.synchronization.SyncManager$executeDeleteRequests$2$bundleProducer$1", f = "SyncManager.kt", i = {0, 0}, l = {385}, m = "invokeSuspend", n = {"$this$produce", "request"}, nl = {386}, s = {"L$0", "L$2"}, v = 2)
final class SyncManager$executeDeleteRequests$2$bundleProducer$1 extends SuspendLambda implements Function2<ProducerScope<? super SyncWSClient.DeleteRequest>, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<SyncWSClient.DeleteRequest> $requestList;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SyncManager$executeDeleteRequests$2$bundleProducer$1(List<SyncWSClient.DeleteRequest> list, Continuation<? super SyncManager$executeDeleteRequests$2$bundleProducer$1> continuation) {
        super(2, continuation);
        this.$requestList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SyncManager$executeDeleteRequests$2$bundleProducer$1 syncManager$executeDeleteRequests$2$bundleProducer$1 = new SyncManager$executeDeleteRequests$2$bundleProducer$1(this.$requestList, continuation);
        syncManager$executeDeleteRequests$2$bundleProducer$1.L$0 = obj;
        return syncManager$executeDeleteRequests$2$bundleProducer$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProducerScope<? super SyncWSClient.DeleteRequest> producerScope, Continuation<? super Unit> continuation) {
        return ((SyncManager$executeDeleteRequests$2$bundleProducer$1) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0033  */
    /* JADX WARN: Code duplicated, block: B:13:0x0060 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x005e -> B:14:0x0061). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.L$0
            kotlinx.coroutines.channels.ProducerScope r0 = (kotlinx.coroutines.channels.ProducerScope) r0
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r7.label
            r3 = 1
            if (r2 == 0) goto L23
            if (r2 != r3) goto L1b
            java.lang.Object r2 = r7.L$2
            com.piaggio.bike.data.synchronization.SyncWSClient$DeleteRequest r2 = (com.piaggio.bike.data.synchronization.SyncWSClient.DeleteRequest) r2
            java.lang.Object r4 = r7.L$1
            java.util.Iterator r4 = (java.util.Iterator) r4
            kotlin.ResultKt.throwOnFailure(r8)
            goto L61
        L1b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L23:
            kotlin.ResultKt.throwOnFailure(r8)
            java.util.List<com.piaggio.bike.data.synchronization.SyncWSClient$DeleteRequest> r8 = r7.$requestList
            java.util.Iterator r8 = r8.iterator()
            r4 = r8
        L2d:
            boolean r8 = r4.hasNext()
            if (r8 == 0) goto L77
            java.lang.Object r8 = r4.next()
            r2 = r8
            com.piaggio.bike.data.synchronization.SyncWSClient$DeleteRequest r2 = (com.piaggio.bike.data.synchronization.SyncWSClient.DeleteRequest) r2
            java.lang.String r8 = com.piaggio.bike.data.synchronization.SyncManager.access$getTAG$p()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "producing request: "
            r5.<init>(r6)
            r5.append(r2)
            java.lang.String r5 = r5.toString()
            android.util.Log.v(r8, r5)
            r8 = r7
            kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
            r7.L$0 = r0
            r7.L$1 = r4
            r7.L$2 = r2
            r7.label = r3
            java.lang.Object r8 = r0.send(r2, r8)
            if (r8 != r1) goto L61
            return r1
        L61:
            java.lang.String r8 = com.piaggio.bike.data.synchronization.SyncManager.access$getTAG$p()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "produced request: "
            r5.<init>(r6)
            r5.append(r2)
            java.lang.String r2 = r5.toString()
            android.util.Log.v(r8, r2)
            goto L2d
        L77:
            java.lang.String r7 = com.piaggio.bike.data.synchronization.SyncManager.access$getTAG$p()
            java.lang.String r8 = "Producing finished"
            android.util.Log.v(r7, r8)
            kotlinx.coroutines.channels.SendChannel r0 = (kotlinx.coroutines.channels.SendChannel) r0
            r7 = 0
            kotlinx.coroutines.channels.SendChannel.DefaultImpls.close$default(r0, r7, r3, r7)
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.piaggio.bike.data.synchronization.SyncManager$executeDeleteRequests$2$bundleProducer$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
