package com.piaggio.bike.ui.user;

import android.content.Context;
import com.piaggio.bike.data.authentication.AuthenticationManager;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: DeleteAccountFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.piaggio.bike.ui.user.DeleteAccountFragment$onCreate$1$1", f = "DeleteAccountFragment.kt", i = {0, 1}, l = {93, 94}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, nl = {94, 95}, s = {"L$0", "L$0"}, v = 2)
final class DeleteAccountFragment$onCreate$1$1 extends SuspendLambda implements Function2<FlowCollector<? super Unit>, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ DeleteAccountFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DeleteAccountFragment$onCreate$1$1(DeleteAccountFragment deleteAccountFragment, Continuation<? super DeleteAccountFragment$onCreate$1$1> continuation) {
        super(2, continuation);
        this.this$0 = deleteAccountFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DeleteAccountFragment$onCreate$1$1 deleteAccountFragment$onCreate$1$1 = new DeleteAccountFragment$onCreate$1$1(this.this$0, continuation);
        deleteAccountFragment$onCreate$1$1.L$0 = obj;
        return deleteAccountFragment$onCreate$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super Unit> flowCollector, Continuation<? super Unit> continuation) {
        return ((DeleteAccountFragment$onCreate$1$1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x005a, code lost:
    
        if (r0.emit(kotlin.Unit.INSTANCE, r6) == r1) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AuthenticationManager authenticationManager = AuthenticationManager.INSTANCE;
            Context applicationContext = this.this$0.requireContext().getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            authenticationManager.logout(applicationContext);
            this.L$0 = flowCollector;
            this.label = 1;
            if (DelayKt.delay(500L, this) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
        this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
        this.label = 2;
    }
}
