package it.dtales.aprilia.navigator;

import com.here.sdk.core.engine.SDKNativeEngine;
import com.here.sdk.maploader.MapDownloader;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: OfflineMapManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/here/sdk/maploader/MapDownloader;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "it.dtales.aprilia.navigator.OfflineMapManager$setupOfflineMapManager$2$downloader$1", f = "OfflineMapManager.kt", i = {}, l = {54}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
final class OfflineMapManager$setupOfflineMapManager$2$downloader$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super MapDownloader>, Object> {
    final /* synthetic */ SDKNativeEngine $sdkNativeEngine;
    int label;
    final /* synthetic */ OfflineMapManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OfflineMapManager$setupOfflineMapManager$2$downloader$1(OfflineMapManager offlineMapManager, SDKNativeEngine sDKNativeEngine, Continuation<? super OfflineMapManager$setupOfflineMapManager$2$downloader$1> continuation) {
        super(2, continuation);
        this.this$0 = offlineMapManager;
        this.$sdkNativeEngine = sDKNativeEngine;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OfflineMapManager$setupOfflineMapManager$2$downloader$1(this.this$0, this.$sdkNativeEngine, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super MapDownloader> continuation) {
        return ((OfflineMapManager$setupOfflineMapManager$2$downloader$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        this.label = 1;
        Object objLoadMapDownloader = this.this$0.loadMapDownloader(this.$sdkNativeEngine, this);
        return objLoadMapDownloader == coroutine_suspended ? coroutine_suspended : objLoadMapDownloader;
    }
}
