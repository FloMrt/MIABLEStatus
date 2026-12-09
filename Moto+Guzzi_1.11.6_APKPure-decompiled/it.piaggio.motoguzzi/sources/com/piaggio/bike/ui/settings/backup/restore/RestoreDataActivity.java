package com.piaggio.bike.ui.settings.backup.restore;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseActivity;
import com.piaggio.bike.databinding.ActivityRestoreDataBinding;
import com.piaggio.bike.ui.commons.DialogSettings;
import com.piaggio.bike.utils.extension.ActivityExtensionKt;
import dagger.hilt.android.AndroidEntryPoint;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: RestoreDataActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\t\u001a\u00020\u0006H\u0002¨\u0006\u000b"}, d2 = {"Lcom/piaggio/bike/ui/settings/backup/restore/RestoreDataActivity;", "Lcom/piaggio/bike/base/BaseViewBindingActivity;", "Lcom/piaggio/bike/databinding/ActivityRestoreDataBinding;", "<init>", "()V", "onActivityCreated", "", "savedInstanceState", "Landroid/os/Bundle;", "showSkipConfirmDialog", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class RestoreDataActivity extends Hilt_RestoreDataActivity<ActivityRestoreDataBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @JvmStatic
    public static final void start(Context context) {
        INSTANCE.start(context);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.settings.backup.restore.RestoreDataActivity$1, reason: invalid class name */
    /* JADX INFO: compiled from: RestoreDataActivity.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<LayoutInflater, ActivityRestoreDataBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(1, ActivityRestoreDataBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;)Lcom/piaggio/bike/databinding/ActivityRestoreDataBinding;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final ActivityRestoreDataBinding invoke(LayoutInflater p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ActivityRestoreDataBinding.inflate(p0);
        }
    }

    public RestoreDataActivity() {
        super(AnonymousClass1.INSTANCE);
    }

    /* JADX INFO: compiled from: RestoreDataActivity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/ui/settings/backup/restore/RestoreDataActivity$Companion;", "", "<init>", "()V", "start", "", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final void start(Context context) {
            Intent intent = new Intent(context, (Class<?>) RestoreDataActivity.class);
            if (context != null) {
                context.startActivity(intent);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseViewBindingActivity
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        ConstraintLayout relativeLayout = ((ActivityRestoreDataBinding) getViewBinding()).relativeLayout;
        Intrinsics.checkNotNullExpressionValue(relativeLayout, "relativeLayout");
        BaseActivity.spacingWithStatusBar$default(this, relativeLayout, false, 2, null);
        ((ActivityRestoreDataBinding) getViewBinding()).tvSkip.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.settings.backup.restore.RestoreDataActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.showSkipConfirmDialog();
            }
        });
        ActivityExtensionKt.replaceFragment$default(this, R.id.container, new RestoreDataFragment(), null, 0, 0, 0, 0, false, 252, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showSkipConfirmDialog() {
        DialogSettings dialogSettings = new DialogSettings();
        dialogSettings.setType(DialogSettings.Type.INFO);
        String string = getString(R.string.settings_restore_skip_confirm_dialog_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        dialogSettings.setTitle(string);
        String string2 = getString(R.string.settings_restore_skip_confirm_dialog_message);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        dialogSettings.setMessage(string2);
        dialogSettings.setShowIcon(false);
        dialogSettings.setTitleColor(Integer.valueOf(getColor(android.R.color.black)));
        dialogSettings.setMessageColor(Integer.valueOf(getColor(android.R.color.black)));
        dialogSettings.setBoldPositiveButton(true);
        dialogSettings.setNegativeButtonLabel(getString(R.string.settings_restore_skip_confirm_dialog_negative_button));
        String string3 = getString(R.string.cancel);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        dialogSettings.setPositiveButtonLabel(string3);
        dialogSettings.setNegativeButtonCallback(new Function0() { // from class: com.piaggio.bike.ui.settings.backup.restore.RestoreDataActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RestoreDataActivity.showSkipConfirmDialog$lambda$0$0(this.f$0);
            }
        });
        showCustomDialog(dialogSettings);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showSkipConfirmDialog$lambda$0$0(RestoreDataActivity restoreDataActivity) {
        restoreDataActivity.finish();
        return Unit.INSTANCE;
    }
}
