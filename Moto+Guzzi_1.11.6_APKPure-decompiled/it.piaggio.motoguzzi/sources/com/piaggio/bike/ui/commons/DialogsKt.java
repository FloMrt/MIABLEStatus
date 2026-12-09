package com.piaggio.bike.ui.commons;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.core.content.ContextCompat;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.piaggio.bike.R;
import com.piaggio.bike.databinding.DialogBinding;
import com.piaggio.bike.databinding.DialogTwoButtonsBinding;
import com.piaggio.bike.databinding.DialogVerticalButtonBinding;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Dialogs.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u001e\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u001a\u001e\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u001a\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r\u001a\u0018\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\rH\u0002\u001a\u0018\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\rH\u0002\u001a\u0018\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\rH\u0002\u001a \u0010\u0013\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\rH\u0002\u001a \u0010\u0013\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\rH\u0002\u001a \u0010\u0013\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\rH\u0002¨\u0006\u0016"}, d2 = {"showToast", "", "Landroid/content/Context;", "message", "", "length", "", "messageResId", "createCustomDialog", "Landroid/app/Dialog;", "viewGroup", "Landroid/view/ViewGroup;", "settings", "Lcom/piaggio/bike/ui/commons/DialogSettings;", "setupUIDialog", "binding", "Lcom/piaggio/bike/databinding/DialogBinding;", "Lcom/piaggio/bike/databinding/DialogVerticalButtonBinding;", "Lcom/piaggio/bike/databinding/DialogTwoButtonsBinding;", "setupControl", "dialog", "Landroidx/appcompat/app/AlertDialog;", "app_motoguzziRelease"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class DialogsKt {

    /* JADX INFO: compiled from: Dialogs.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DialogSettings.Type.values().length];
            try {
                iArr[DialogSettings.Type.INFO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DialogSettings.Type.WARNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DialogSettings.Type.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ void showToast$default(Context context, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        showToast(context, str, i);
    }

    public static final void showToast(Context context, String str, int i) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        if (str != null) {
            Toast.makeText(context, str, i).show();
        }
    }

    public static /* synthetic */ void showToast$default(Context context, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        showToast(context, i, i2);
    }

    public static final void showToast(Context context, int i, int i2) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Toast.makeText(context, context.getString(i), i2).show();
    }

    public static final Dialog createCustomDialog(final ViewGroup viewGroup, final DialogSettings settings) {
        DialogTwoButtonsBinding dialogTwoButtonsBinding;
        DialogBinding dialogBindingInflate;
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(settings, "settings");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(viewGroup.getContext());
        DialogVerticalButtonBinding dialogVerticalButtonBinding = null;
        if (settings.getIsVerticalButton()) {
            DialogVerticalButtonBinding dialogVerticalButtonBindingInflate = DialogVerticalButtonBinding.inflate(layoutInflaterFrom, viewGroup, false);
            setupUIDialog(dialogVerticalButtonBindingInflate, settings);
            materialAlertDialogBuilder.setView((View) dialogVerticalButtonBindingInflate.getRoot());
            dialogTwoButtonsBinding = null;
            dialogVerticalButtonBinding = dialogVerticalButtonBindingInflate;
            dialogBindingInflate = null;
        } else if (settings.getNegativeButtonLabel() == null) {
            dialogBindingInflate = DialogBinding.inflate(layoutInflaterFrom, viewGroup, false);
            setupUIDialog(dialogBindingInflate, settings);
            materialAlertDialogBuilder.setView((View) dialogBindingInflate.getRoot());
            dialogTwoButtonsBinding = null;
        } else {
            DialogTwoButtonsBinding dialogTwoButtonsBindingInflate = DialogTwoButtonsBinding.inflate(layoutInflaterFrom, viewGroup, false);
            setupUIDialog(dialogTwoButtonsBindingInflate, settings);
            materialAlertDialogBuilder.setView((View) dialogTwoButtonsBindingInflate.getRoot());
            dialogTwoButtonsBinding = dialogTwoButtonsBindingInflate;
            dialogBindingInflate = null;
        }
        materialAlertDialogBuilder.setCancelable(false);
        materialAlertDialogBuilder.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.piaggio.bike.ui.commons.DialogsKt$$ExternalSyntheticLambda4
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                DialogsKt.createCustomDialog$lambda$0(settings, dialogInterface);
            }
        });
        final AlertDialog alertDialogCreate = materialAlertDialogBuilder.create();
        Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
        if (settings.getIsVerticalButton() && dialogVerticalButtonBinding != null) {
            setupControl(dialogVerticalButtonBinding, alertDialogCreate, settings);
        } else if (settings.getNegativeButtonLabel() != null || dialogBindingInflate == null) {
            Intrinsics.checkNotNull(dialogTwoButtonsBinding);
            setupControl(dialogTwoButtonsBinding, alertDialogCreate, settings);
        } else {
            setupControl(dialogBindingInflate, alertDialogCreate, settings);
        }
        Long autoHideAfterDelay = settings.getAutoHideAfterDelay();
        if (autoHideAfterDelay != null) {
            long jLongValue = autoHideAfterDelay.longValue();
            final Handler handler = new Handler(Looper.getMainLooper());
            final Runnable runnable = new Runnable() { // from class: com.piaggio.bike.ui.commons.DialogsKt$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    DialogsKt.createCustomDialog$lambda$1$0(viewGroup, alertDialogCreate);
                }
            };
            alertDialogCreate.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.piaggio.bike.ui.commons.DialogsKt$$ExternalSyntheticLambda6
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    handler.removeCallbacks(runnable);
                }
            });
            handler.postDelayed(runnable, jLongValue);
        }
        return alertDialogCreate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createCustomDialog$lambda$0(DialogSettings dialogSettings, DialogInterface dialogInterface) {
        Function0<Unit> dismissCallback = dialogSettings.getDismissCallback();
        if (dismissCallback != null) {
            dismissCallback.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public static final void createCustomDialog$lambda$1$0(ViewGroup viewGroup, AlertDialog alertDialog) {
        boolean z;
        if (viewGroup.getContext() instanceof Activity) {
            Context context = viewGroup.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            if (((Activity) context).isFinishing()) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        if (alertDialog.isShowing() && z) {
            alertDialog.dismiss();
        }
    }

    private static final void setupUIDialog(DialogBinding dialogBinding, DialogSettings dialogSettings) {
        int color;
        dialogBinding.dialogTitle.setText(dialogSettings.getTitle());
        dialogBinding.dialogMessage.setText(dialogSettings.getMessage());
        dialogBinding.dialogButton.setText(dialogSettings.getPositiveButtonLabel());
        int i = WhenMappings.$EnumSwitchMapping$0[dialogSettings.getType().ordinal()];
        if (i == 1) {
            color = ContextCompat.getColor(dialogBinding.getRoot().getContext(), R.color.alert_info);
        } else if (i == 2) {
            color = ContextCompat.getColor(dialogBinding.getRoot().getContext(), R.color.alert_warning);
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            color = ContextCompat.getColor(dialogBinding.getRoot().getContext(), R.color.alert_error);
        }
        TextView textView = dialogBinding.dialogTitle;
        Integer titleColor = dialogSettings.getTitleColor();
        textView.setTextColor(titleColor != null ? titleColor.intValue() : color);
        if (dialogSettings.getIsShowIcon()) {
            Drawable drawable = ContextCompat.getDrawable(dialogBinding.getRoot().getContext(), R.drawable.ic_alert_white);
            if (drawable != null) {
                drawable.mutate();
                drawable.setTintMode(PorterDuff.Mode.SRC_IN);
                Integer iconColor = dialogSettings.getIconColor();
                if (iconColor != null) {
                    color = iconColor.intValue();
                }
                drawable.setTint(color);
            } else {
                drawable = null;
            }
            dialogBinding.dialogTitle.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, drawable, (Drawable) null, (Drawable) null);
        }
        Integer messageColor = dialogSettings.getMessageColor();
        if (messageColor != null) {
            dialogBinding.dialogMessage.setTextColor(messageColor.intValue());
        }
    }

    private static final void setupUIDialog(DialogVerticalButtonBinding dialogVerticalButtonBinding, DialogSettings dialogSettings) {
        int color;
        dialogVerticalButtonBinding.dialogTitle.setText(dialogSettings.getTitle());
        dialogVerticalButtonBinding.dialogMessage.setText(dialogSettings.getMessage());
        dialogVerticalButtonBinding.dialogPositiveButton.setText(dialogSettings.getPositiveButtonLabel());
        dialogVerticalButtonBinding.dialogNegativeButton.setText(dialogSettings.getNegativeButtonLabel());
        int i = WhenMappings.$EnumSwitchMapping$0[dialogSettings.getType().ordinal()];
        if (i == 1) {
            color = ContextCompat.getColor(dialogVerticalButtonBinding.getRoot().getContext(), R.color.alert_info);
        } else if (i == 2) {
            color = ContextCompat.getColor(dialogVerticalButtonBinding.getRoot().getContext(), R.color.alert_warning);
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            color = ContextCompat.getColor(dialogVerticalButtonBinding.getRoot().getContext(), R.color.alert_error);
        }
        TextView textView = dialogVerticalButtonBinding.dialogTitle;
        Integer titleColor = dialogSettings.getTitleColor();
        textView.setTextColor(titleColor != null ? titleColor.intValue() : color);
        if (dialogSettings.getIsShowIcon()) {
            Drawable drawable = ContextCompat.getDrawable(dialogVerticalButtonBinding.getRoot().getContext(), R.drawable.ic_alert_white);
            if (drawable != null) {
                drawable.mutate();
                drawable.setTintMode(PorterDuff.Mode.SRC_IN);
                Integer iconColor = dialogSettings.getIconColor();
                if (iconColor != null) {
                    color = iconColor.intValue();
                }
                drawable.setTint(color);
            } else {
                drawable = null;
            }
            dialogVerticalButtonBinding.dialogTitle.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, drawable, (Drawable) null, (Drawable) null);
        }
        Integer messageColor = dialogSettings.getMessageColor();
        if (messageColor != null) {
            dialogVerticalButtonBinding.dialogMessage.setTextColor(messageColor.intValue());
        }
        Integer positiveButtonColor = dialogSettings.getPositiveButtonColor();
        if (positiveButtonColor != null) {
            dialogVerticalButtonBinding.dialogPositiveButton.setTextColor(positiveButtonColor.intValue());
        }
        Integer negativeButtonColor = dialogSettings.getNegativeButtonColor();
        if (negativeButtonColor != null) {
            dialogVerticalButtonBinding.dialogNegativeButton.setTextColor(negativeButtonColor.intValue());
        }
        if (!dialogSettings.getIsBoldPositiveButton()) {
            dialogVerticalButtonBinding.dialogPositiveButton.setTypeface(Typeface.DEFAULT);
        }
        if (dialogSettings.getIsBoldNegativeButton()) {
            return;
        }
        dialogVerticalButtonBinding.dialogNegativeButton.setTypeface(Typeface.DEFAULT);
    }

    private static final void setupUIDialog(DialogTwoButtonsBinding dialogTwoButtonsBinding, DialogSettings dialogSettings) {
        int color;
        dialogTwoButtonsBinding.dialogTitle.setText(dialogSettings.getTitle());
        dialogTwoButtonsBinding.dialogMessage.setText(dialogSettings.getMessage());
        dialogTwoButtonsBinding.dialogPositiveButton.setText(dialogSettings.getPositiveButtonLabel());
        dialogTwoButtonsBinding.dialogNegativeButton.setText(dialogSettings.getNegativeButtonLabel());
        int i = WhenMappings.$EnumSwitchMapping$0[dialogSettings.getType().ordinal()];
        if (i == 1) {
            color = ContextCompat.getColor(dialogTwoButtonsBinding.getRoot().getContext(), R.color.alert_info);
        } else if (i == 2) {
            color = ContextCompat.getColor(dialogTwoButtonsBinding.getRoot().getContext(), R.color.alert_warning);
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            color = ContextCompat.getColor(dialogTwoButtonsBinding.getRoot().getContext(), R.color.alert_error);
        }
        TextView textView = dialogTwoButtonsBinding.dialogTitle;
        Integer titleColor = dialogSettings.getTitleColor();
        textView.setTextColor(titleColor != null ? titleColor.intValue() : color);
        if (dialogSettings.getIsShowIcon()) {
            Drawable drawable = ContextCompat.getDrawable(dialogTwoButtonsBinding.getRoot().getContext(), R.drawable.ic_alert_white);
            if (drawable != null) {
                drawable.mutate();
                drawable.setTintMode(PorterDuff.Mode.SRC_IN);
                Integer iconColor = dialogSettings.getIconColor();
                if (iconColor != null) {
                    color = iconColor.intValue();
                }
                drawable.setTint(color);
            } else {
                drawable = null;
            }
            dialogTwoButtonsBinding.dialogTitle.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, drawable, (Drawable) null, (Drawable) null);
        }
        Integer messageColor = dialogSettings.getMessageColor();
        if (messageColor != null) {
            dialogTwoButtonsBinding.dialogMessage.setTextColor(messageColor.intValue());
        }
        Integer positiveButtonColor = dialogSettings.getPositiveButtonColor();
        if (positiveButtonColor != null) {
            dialogTwoButtonsBinding.dialogPositiveButton.setTextColor(positiveButtonColor.intValue());
        }
        Integer negativeButtonColor = dialogSettings.getNegativeButtonColor();
        if (negativeButtonColor != null) {
            dialogTwoButtonsBinding.dialogNegativeButton.setTextColor(negativeButtonColor.intValue());
        }
        if (!dialogSettings.getIsBoldPositiveButton()) {
            dialogTwoButtonsBinding.dialogPositiveButton.setTypeface(Typeface.DEFAULT);
        }
        if (dialogSettings.getIsBoldNegativeButton()) {
            return;
        }
        dialogTwoButtonsBinding.dialogNegativeButton.setTypeface(Typeface.DEFAULT);
    }

    private static final void setupControl(DialogBinding dialogBinding, final AlertDialog alertDialog, final DialogSettings dialogSettings) {
        dialogBinding.dialogButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.commons.DialogsKt$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogsKt.setupControl$lambda$0(dialogSettings, alertDialog, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupControl$lambda$0(DialogSettings dialogSettings, AlertDialog alertDialog, View view) {
        Function0<Unit> positiveButtonCallback = dialogSettings.getPositiveButtonCallback();
        if (positiveButtonCallback != null) {
            positiveButtonCallback.invoke();
        }
        alertDialog.dismiss();
    }

    private static final void setupControl(DialogVerticalButtonBinding dialogVerticalButtonBinding, final AlertDialog alertDialog, final DialogSettings dialogSettings) {
        dialogVerticalButtonBinding.dialogPositiveButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.commons.DialogsKt$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogsKt.setupControl$lambda$1(dialogSettings, alertDialog, view);
            }
        });
        dialogVerticalButtonBinding.dialogNegativeButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.commons.DialogsKt$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogsKt.setupControl$lambda$2(dialogSettings, alertDialog, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupControl$lambda$1(DialogSettings dialogSettings, AlertDialog alertDialog, View view) {
        Function0<Unit> positiveButtonCallback = dialogSettings.getPositiveButtonCallback();
        if (positiveButtonCallback != null) {
            positiveButtonCallback.invoke();
        }
        alertDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupControl$lambda$2(DialogSettings dialogSettings, AlertDialog alertDialog, View view) {
        Function0<Unit> negativeButtonCallback = dialogSettings.getNegativeButtonCallback();
        if (negativeButtonCallback != null) {
            negativeButtonCallback.invoke();
        }
        alertDialog.dismiss();
    }

    private static final void setupControl(DialogTwoButtonsBinding dialogTwoButtonsBinding, final AlertDialog alertDialog, final DialogSettings dialogSettings) {
        dialogTwoButtonsBinding.dialogPositiveButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.commons.DialogsKt$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogsKt.setupControl$lambda$3(dialogSettings, alertDialog, view);
            }
        });
        dialogTwoButtonsBinding.dialogNegativeButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.commons.DialogsKt$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogsKt.setupControl$lambda$4(dialogSettings, alertDialog, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupControl$lambda$3(DialogSettings dialogSettings, AlertDialog alertDialog, View view) {
        Function0<Unit> positiveButtonCallback = dialogSettings.getPositiveButtonCallback();
        if (positiveButtonCallback != null) {
            positiveButtonCallback.invoke();
        }
        alertDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupControl$lambda$4(DialogSettings dialogSettings, AlertDialog alertDialog, View view) {
        Function0<Unit> negativeButtonCallback = dialogSettings.getNegativeButtonCallback();
        if (negativeButtonCallback != null) {
            negativeButtonCallback.invoke();
        }
        alertDialog.dismiss();
    }
}
