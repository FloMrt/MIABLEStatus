package com.piaggio.bike.data.synchronization;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ReceiveChannel;

/* JADX INFO: compiled from: SyncManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Ljava/util/ArrayList;", "Lcom/piaggio/bike/data/synchronization/SyncWSClient$DeleteRequest;", "Lkotlin/collections/ArrayList;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.piaggio.bike.data.synchronization.SyncManager$executeDeleteRequests$2$1$1", f = "SyncManager.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {779}, m = "invokeSuspend", n = {"failedRequestList", "$this$consumeEach$iv", "$this$consume$iv$iv", "$this$consumeEach_u24lambda_u240$iv", "$i$f$consumeEach", "$i$f$consume", "$i$a$-consume-ChannelsKt__Channels_commonKt$consumeEach$2$iv"}, nl = {404}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "I$2"}, v = 2)
final class SyncManager$executeDeleteRequests$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ArrayList<SyncWSClient.DeleteRequest>>, Object> {
    final /* synthetic */ ReceiveChannel<SyncWSClient.DeleteRequest> $bundleProducer;
    final /* synthetic */ int $index;
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SyncManager$executeDeleteRequests$2$1$1(ReceiveChannel<SyncWSClient.DeleteRequest> receiveChannel, int i, Continuation<? super SyncManager$executeDeleteRequests$2$1$1> continuation) {
        super(2, continuation);
        this.$bundleProducer = receiveChannel;
        this.$index = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SyncManager$executeDeleteRequests$2$1$1(this.$bundleProducer, this.$index, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ArrayList<SyncWSClient.DeleteRequest>> continuation) {
        return ((SyncManager$executeDeleteRequests$2$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0071 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:15:0x0072  */
    /* JADX WARN: Code duplicated, block: B:18:0x0085 A[Catch: all -> 0x00de, TryCatch #2 {all -> 0x00de, blocks: (B:16:0x007d, B:18:0x0085, B:20:0x0091, B:21:0x0098, B:23:0x00a4, B:25:0x00bc), top: B:39:0x007d }] */
    /* JADX WARN: Code duplicated, block: B:20:0x0091 A[Catch: all -> 0x00de, TryCatch #2 {all -> 0x00de, blocks: (B:16:0x007d, B:18:0x0085, B:20:0x0091, B:21:0x0098, B:23:0x00a4, B:25:0x00bc), top: B:39:0x007d }] */
    /* JADX WARN: Code duplicated, block: B:23:0x00a4 A[Catch: all -> 0x00de, TryCatch #2 {all -> 0x00de, blocks: (B:16:0x007d, B:18:0x0085, B:20:0x0091, B:21:0x0098, B:23:0x00a4, B:25:0x00bc), top: B:39:0x007d }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0072 -> B:39:0x007d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.piaggio.bike.data.synchronization.SyncManager$executeDeleteRequests$2$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
