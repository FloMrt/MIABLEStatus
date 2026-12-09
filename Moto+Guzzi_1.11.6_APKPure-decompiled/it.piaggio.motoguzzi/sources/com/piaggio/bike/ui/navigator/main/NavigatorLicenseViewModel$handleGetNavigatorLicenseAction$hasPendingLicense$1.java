package com.piaggio.bike.ui.navigator.main;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: NavigatorLicenseViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.piaggio.bike.ui.navigator.main.NavigatorLicenseViewModel$handleGetNavigatorLicenseAction$hasPendingLicense$1", f = "NavigatorLicenseViewModel.kt", i = {}, l = {94, 94}, m = "invokeSuspend", n = {}, nl = {94, -1}, s = {}, v = 2)
final class NavigatorLicenseViewModel$handleGetNavigatorLicenseAction$hasPendingLicense$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ String $userId;
    final /* synthetic */ String $vid;
    int label;
    final /* synthetic */ NavigatorLicenseViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NavigatorLicenseViewModel$handleGetNavigatorLicenseAction$hasPendingLicense$1(NavigatorLicenseViewModel navigatorLicenseViewModel, String str, String str2, Continuation<? super NavigatorLicenseViewModel$handleGetNavigatorLicenseAction$hasPendingLicense$1> continuation) {
        super(2, continuation);
        this.this$0 = navigatorLicenseViewModel;
        this.$vid = str;
        this.$userId = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NavigatorLicenseViewModel$handleGetNavigatorLicenseAction$hasPendingLicense$1(this.this$0, this.$vid, this.$userId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((NavigatorLicenseViewModel$handleGetNavigatorLicenseAction$hasPendingLicense$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = this.this$0.navigatorLicenseManager.hasPendingNavigatorLicense(this.$vid, this.$userId, this);
            if (obj != coroutine_suspended) {
            }
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        this.label = 2;
        Object objFirst = FlowKt.first((Flow) obj, this);
        return objFirst == coroutine_suspended ? coroutine_suspended : objFirst;
    }
}
