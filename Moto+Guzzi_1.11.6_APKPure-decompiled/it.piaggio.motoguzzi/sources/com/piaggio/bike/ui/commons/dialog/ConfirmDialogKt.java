package com.piaggio.bike.ui.commons.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: ConfirmDialog.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\\\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¨\u0006\r"}, d2 = {"createConfirmDialog", "Landroid/app/Dialog;", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "title", "", "message", "positiveTextButton", "negativeTextButton", "positiveBtnFn", "Lkotlin/Function0;", "", "negativeBtnFn", "app_motoguzziRelease"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ConfirmDialogKt {
    public static /* synthetic */ Dialog createConfirmDialog$default(Context context, String str, String str2, String str3, String str4, Function0 function0, Function0 function1, int i, Object obj) {
        if ((i & 16) != 0) {
            str4 = null;
        }
        if ((i & 32) != 0) {
            function0 = null;
        }
        if ((i & 64) != 0) {
            function1 = null;
        }
        return createConfirmDialog(context, str, str2, str3, str4, function0, function1);
    }

    public static final Dialog createConfirmDialog(Context context, String str, String str2, String str3, String str4, final Function0<Unit> function0, final Function0<Unit> function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        ConfirmDialog confirmDialog = new ConfirmDialog(context);
        confirmDialog.setTitle(str);
        confirmDialog.setMessage(str2);
        confirmDialog.setButton(-1, str3, new DialogInterface.OnClickListener() { // from class: com.piaggio.bike.ui.commons.dialog.ConfirmDialogKt$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ConfirmDialogKt.createConfirmDialog$lambda$0$0(function0, dialogInterface, i);
            }
        });
        if (str4 != null && function1 != null) {
            confirmDialog.setButton(-2, str4, new DialogInterface.OnClickListener() { // from class: com.piaggio.bike.ui.commons.dialog.ConfirmDialogKt$$ExternalSyntheticLambda1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    ConfirmDialogKt.createConfirmDialog$lambda$0$1(function1, dialogInterface, i);
                }
            });
        }
        confirmDialog.setCancelable(false);
        return confirmDialog;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createConfirmDialog$lambda$0$0(Function0 function0, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createConfirmDialog$lambda$0$1(Function0 function0, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        function0.invoke();
    }
}
