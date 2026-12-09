package com.piaggio.bike.ui.user;

import androidx.fragment.app.FragmentActivity;
import com.piaggio.bike.R;
import com.piaggio.bike.ui.commons.DialogSettings;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeleteAccountFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "it"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.piaggio.bike.ui.user.DeleteAccountFragment$onCreate$1$4", f = "DeleteAccountFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class DeleteAccountFragment$onCreate$1$4 extends SuspendLambda implements Function2<Unit, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ DeleteAccountFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DeleteAccountFragment$onCreate$1$4(DeleteAccountFragment deleteAccountFragment, Continuation<? super DeleteAccountFragment$onCreate$1$4> continuation) {
        super(2, continuation);
        this.this$0 = deleteAccountFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DeleteAccountFragment$onCreate$1$4(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Unit unit, Continuation<? super Unit> continuation) {
        return ((DeleteAccountFragment$onCreate$1$4) create(unit, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        DeleteAccountFragment deleteAccountFragment = this.this$0;
        DialogSettings dialogSettings = new DialogSettings();
        final DeleteAccountFragment deleteAccountFragment2 = this.this$0;
        dialogSettings.setType(DialogSettings.Type.INFO);
        String string = deleteAccountFragment2.getString(R.string.delete_account_success_alert_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        dialogSettings.setTitle(string);
        String string2 = deleteAccountFragment2.getString(R.string.delete_account_success_alert_message);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        dialogSettings.setMessage(string2);
        String string3 = deleteAccountFragment2.getString(R.string.delete_account_success_alert_confirm_button);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        dialogSettings.setPositiveButtonLabel(string3);
        dialogSettings.setPositiveButtonCallback(new Function0() { // from class: com.piaggio.bike.ui.user.DeleteAccountFragment$onCreate$1$4$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DeleteAccountFragment$onCreate$1$4.invokeSuspend$lambda$0$0(deleteAccountFragment2);
            }
        });
        deleteAccountFragment.showCustomDialog(dialogSettings);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0$0(DeleteAccountFragment deleteAccountFragment) {
        FragmentActivity activity = deleteAccountFragment.getActivity();
        if (activity != null) {
            activity.getOnBackPressedDispatcher().onBackPressed();
        }
        return Unit.INSTANCE;
    }
}
