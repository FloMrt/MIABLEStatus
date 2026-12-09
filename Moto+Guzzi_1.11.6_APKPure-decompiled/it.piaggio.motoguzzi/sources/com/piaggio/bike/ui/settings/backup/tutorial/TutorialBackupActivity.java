package com.piaggio.bike.ui.settings.backup.tutorial;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import com.piaggio.bike.R;
import com.piaggio.bike.data.preferences.PersistentPreferences;
import com.piaggio.bike.databinding.ActivityTutorialBackupBinding;
import com.piaggio.bike.ui.settings.backup.tutorial.screen.TutorialBackupFragment;
import com.piaggio.bike.utils.extension.ActivityExtensionKt;
import dagger.hilt.android.AndroidEntryPoint;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: TutorialBackupActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/ui/settings/backup/tutorial/TutorialBackupActivity;", "Lcom/piaggio/bike/base/BaseViewBindingActivity;", "Lcom/piaggio/bike/databinding/ActivityTutorialBackupBinding;", "<init>", "()V", "bindView", "", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class TutorialBackupActivity extends Hilt_TutorialBackupActivity<ActivityTutorialBackupBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @JvmStatic
    public static final void start(Context context) {
        INSTANCE.start(context);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.settings.backup.tutorial.TutorialBackupActivity$1, reason: invalid class name */
    /* JADX INFO: compiled from: TutorialBackupActivity.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<LayoutInflater, ActivityTutorialBackupBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(1, ActivityTutorialBackupBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;)Lcom/piaggio/bike/databinding/ActivityTutorialBackupBinding;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final ActivityTutorialBackupBinding invoke(LayoutInflater p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ActivityTutorialBackupBinding.inflate(p0);
        }
    }

    public TutorialBackupActivity() {
        super(AnonymousClass1.INSTANCE);
    }

    /* JADX INFO: compiled from: TutorialBackupActivity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/ui/settings/backup/tutorial/TutorialBackupActivity$Companion;", "", "<init>", "()V", "start", "", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final void start(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            context.startActivity(new Intent(context, (Class<?>) TutorialBackupActivity.class));
        }
    }

    @Override // com.piaggio.bike.base.BaseViewBindingActivity
    public void bindView() {
        setTheme(R.style.AppTheme_Light);
        super.bindView();
        PersistentPreferences.INSTANCE.setRestoreTutorialScreenShown(true);
        ActivityExtensionKt.replaceFragment$default(this, R.id.container, TutorialBackupFragment.INSTANCE.newInstance(), null, 0, 0, 0, 0, false, 252, null);
    }
}
