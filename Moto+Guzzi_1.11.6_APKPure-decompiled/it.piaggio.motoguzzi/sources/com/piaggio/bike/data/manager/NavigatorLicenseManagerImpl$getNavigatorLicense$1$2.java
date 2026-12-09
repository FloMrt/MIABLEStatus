package com.piaggio.bike.data.manager;

import com.piaggio.bike.data.model.NavigatorLicense;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: NavigatorLicenseManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/piaggio/bike/data/model/NavigatorLicense;", "it", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.piaggio.bike.data.manager.NavigatorLicenseManagerImpl$getNavigatorLicense$1$2", f = "NavigatorLicenseManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class NavigatorLicenseManagerImpl$getNavigatorLicense$1$2 extends SuspendLambda implements Function3<FlowCollector<? super NavigatorLicense>, Throwable, Continuation<? super Unit>, Object> {
    final /* synthetic */ NavigatorLicense $localLicense;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NavigatorLicenseManagerImpl$getNavigatorLicense$1$2(NavigatorLicense navigatorLicense, Continuation<? super NavigatorLicenseManagerImpl$getNavigatorLicense$1$2> continuation) {
        super(3, continuation);
        this.$localLicense = navigatorLicense;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FlowCollector<? super NavigatorLicense> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        return new NavigatorLicenseManagerImpl$getNavigatorLicense$1$2(this.$localLicense, continuation).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        FlowKt.flowOf(this.$localLicense);
        return Unit.INSTANCE;
    }
}
