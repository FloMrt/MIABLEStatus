package com.piaggio.bike.ui.commons.dialog;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import com.piaggio.bike.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: MessageDialog.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u001aB\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u001a0\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u001a:\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u001a(\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u001aF\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¨\u0006\u000e"}, d2 = {"createMessageDialog", "Landroid/app/Dialog;", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "titleResId", "", "messageResId", "positiveBtnFn", "Lkotlin/Function0;", "", "negativeBtnFn", "message", "", "title", "app_motoguzziRelease"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class MessageDialogKt {
    public static /* synthetic */ Dialog createMessageDialog$default(Context context, int i, int i2, Function0 function0, Function0 function1, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            function0 = null;
        }
        if ((i3 & 16) != 0) {
            function1 = null;
        }
        return createMessageDialog(context, i, i2, (Function0<Unit>) function0, (Function0<Unit>) function1);
    }

    public static final Dialog createMessageDialog(Context context, int i, int i2, Function0<Unit> function0, Function0<Unit> function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        return createMessageDialog(context, context.getString(i), context.getString(i2), function0, function1);
    }

    public static /* synthetic */ Dialog createMessageDialog$default(Context context, int i, int i2, Function0 function0, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            function0 = null;
        }
        return createMessageDialog(context, i, i2, (Function0<Unit>) function0);
    }

    public static final Dialog createMessageDialog(Context context, int i, int i2, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(context, "context");
        return createMessageDialog$default(context, context.getString(i), context.getString(i2), function0, (Function0) null, 16, (Object) null);
    }

    public static /* synthetic */ Dialog createMessageDialog$default(Context context, int i, Function0 function0, Function0 function1, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            function0 = null;
        }
        if ((i2 & 8) != 0) {
            function1 = null;
        }
        return createMessageDialog(context, i, (Function0<Unit>) function0, (Function0<Unit>) function1);
    }

    public static final Dialog createMessageDialog(Context context, int i, Function0<Unit> function0, Function0<Unit> function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        return createMessageDialog(context, "", context.getString(i), function0, function1);
    }

    public static /* synthetic */ Dialog createMessageDialog$default(Context context, String str, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            function0 = null;
        }
        return createMessageDialog(context, str, function0);
    }

    public static final Dialog createMessageDialog(Context context, String message, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(message, "message");
        return createMessageDialog$default(context, "", message, function0, (Function0) null, 16, (Object) null);
    }

    public static /* synthetic */ Dialog createMessageDialog$default(Context context, String str, String str2, Function0 function0, Function0 function1, int i, Object obj) {
        if ((i & 8) != 0) {
            function0 = null;
        }
        if ((i & 16) != 0) {
            function1 = null;
        }
        return createMessageDialog(context, str, str2, (Function0<Unit>) function0, (Function0<Unit>) function1);
    }

    public static final Dialog createMessageDialog(Context context, String str, String str2, final Function0<Unit> function0, final Function0<Unit> function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(str);
        builder.setMessage(str2);
        builder.setPositiveButton(context.getString(R.string.common_ok), new DialogInterface.OnClickListener() { // from class: com.piaggio.bike.ui.commons.dialog.MessageDialogKt$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                MessageDialogKt.createMessageDialog$lambda$0$0(function0, dialogInterface, i);
            }
        });
        if (function1 != null) {
            builder.setNegativeButton(context.getString(R.string.no), new DialogInterface.OnClickListener() { // from class: com.piaggio.bike.ui.commons.dialog.MessageDialogKt$$ExternalSyntheticLambda1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    MessageDialogKt.createMessageDialog$lambda$0$1(function1, dialogInterface, i);
                }
            });
        }
        builder.setCancelable(false);
        AlertDialog alertDialogCreate = builder.create();
        Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
        return alertDialogCreate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createMessageDialog$lambda$0$0(Function0 function0, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createMessageDialog$lambda$0$1(Function0 function0, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        function0.invoke();
    }
}
