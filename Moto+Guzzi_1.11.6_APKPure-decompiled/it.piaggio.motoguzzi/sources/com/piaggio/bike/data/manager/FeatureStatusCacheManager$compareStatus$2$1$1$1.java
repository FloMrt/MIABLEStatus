package com.piaggio.bike.data.manager;

import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.model.AdvancedFeatureStatus;
import com.piaggio.bike.data.model.response.CheckDashboardStatusResponse;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: UnlockFeatureManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.piaggio.bike.data.manager.FeatureStatusCacheManager$compareStatus$2$1$1$1", f = "UnlockFeatureManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class FeatureStatusCacheManager$compareStatus$2$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function3<Boolean, Integer, Integer, Unit> $callback;
    final /* synthetic */ CheckDashboardStatusResponse $data;
    final /* synthetic */ int $status;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    FeatureStatusCacheManager$compareStatus$2$1$1$1(CheckDashboardStatusResponse checkDashboardStatusResponse, int i, Function3<? super Boolean, ? super Integer, ? super Integer, Unit> function3, Continuation<? super FeatureStatusCacheManager$compareStatus$2$1$1$1> continuation) {
        super(2, continuation);
        this.$data = checkDashboardStatusResponse;
        this.$status = i;
        this.$callback = function3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FeatureStatusCacheManager$compareStatus$2$1$1$1(this.$data, this.$status, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FeatureStatusCacheManager$compareStatus$2$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        for (AdvancedFeatureStatus advancedFeatureStatus : this.$data.getFeatureStatus()) {
            if (advancedFeatureStatus.isAppOnlyFeature()) {
                DataManager.INSTANCE.updateNonDashboardVehicleFeature(advancedFeatureStatus.getAndroidSKU(), advancedFeatureStatus.getStatus());
            }
        }
        this.$callback.invoke(Boxing.boxBoolean(this.$data.getStatus() != this.$status), Boxing.boxInt(this.$data.getStatus()), Boxing.boxInt(-1));
        return Unit.INSTANCE;
    }
}
