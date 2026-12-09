package com.piaggio.bike.ui.reminder.detail;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseActivity;
import com.piaggio.bike.base.BaseViewBindingActivity;
import com.piaggio.bike.database.entities.Reminder;
import com.piaggio.bike.databinding.ActivityReminderDetailBinding;
import com.piaggio.bike.utils.extension.ActivityExtensionKt;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: ReminderDetailActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0014J\b\u0010\n\u001a\u00020\u0007H\u0016J\b\u0010\u000b\u001a\u00020\u0007H\u0016¨\u0006\r"}, d2 = {"Lcom/piaggio/bike/ui/reminder/detail/ReminderDetailActivity;", "Lcom/piaggio/bike/base/BaseViewBindingActivity;", "Lcom/piaggio/bike/databinding/ActivityReminderDetailBinding;", "Lcom/piaggio/bike/ui/reminder/detail/ReminderDetailFragment$Listener;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onReminderSaved", "onReminderDeleted", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ReminderDetailActivity extends BaseViewBindingActivity<ActivityReminderDetailBinding> implements ReminderDetailFragment.Listener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String EXTRA_KEY_REMINDER = "reminder";

    @JvmStatic
    public static final void start(Context context, Reminder reminder) {
        INSTANCE.start(context, reminder);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.reminder.detail.ReminderDetailActivity$1, reason: invalid class name */
    /* JADX INFO: compiled from: ReminderDetailActivity.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<LayoutInflater, ActivityReminderDetailBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(1, ActivityReminderDetailBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;)Lcom/piaggio/bike/databinding/ActivityReminderDetailBinding;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final ActivityReminderDetailBinding invoke(LayoutInflater p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ActivityReminderDetailBinding.inflate(p0);
        }
    }

    public ReminderDetailActivity() {
        super(AnonymousClass1.INSTANCE);
    }

    /* JADX INFO: compiled from: ReminderDetailActivity.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/piaggio/bike/ui/reminder/detail/ReminderDetailActivity$Companion;", "", "<init>", "()V", "EXTRA_KEY_REMINDER", "", "start", "", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "reminder", "Lcom/piaggio/bike/database/entities/Reminder;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final void start(Context context, Reminder reminder) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(reminder, "reminder");
            Intent intent = new Intent(context, (Class<?>) ReminderDetailActivity.class);
            Bundle bundle = new Bundle();
            bundle.putSerializable("reminder", reminder);
            intent.putExtras(bundle);
            context.startActivity(intent);
        }
    }

    @Override // com.piaggio.bike.base.BaseViewBindingActivity, com.piaggio.bike.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Bundle extras;
        super.onCreate(savedInstanceState);
        ReminderDetailActivity reminderDetailActivity = this;
        AppBarLayout root = getViewBinding().toolbarLayout.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        BaseActivity.spacingWithStatusBar$default(reminderDetailActivity, root, false, 2, null);
        FrameLayout mainContainer = getViewBinding().mainContainer;
        Intrinsics.checkNotNullExpressionValue(mainContainer, "mainContainer");
        BaseActivity.spacingWithNavigationBar$default(reminderDetailActivity, mainContainer, false, 2, null);
        setSupportActionBar(getViewBinding().toolbarLayout.toolbar);
        enableHomeAsUpNavigation(true);
        Intent intent = getIntent();
        Serializable serializable = (intent == null || (extras = intent.getExtras()) == null) ? null : extras.getSerializable("reminder");
        Reminder reminder = serializable instanceof Reminder ? (Reminder) serializable : null;
        if (reminder != null) {
            ActivityExtensionKt.replaceFragment$default(this, R.id.mainContainer, ReminderDetailFragment.INSTANCE.newInstance(reminder), null, 0, 0, 0, 0, false, 252, null);
        }
    }

    @Override // com.piaggio.bike.ui.reminder.detail.ReminderDetailFragment.Listener
    public void onReminderSaved() {
        finish();
    }

    @Override // com.piaggio.bike.ui.reminder.detail.ReminderDetailFragment.Listener
    public void onReminderDeleted() {
        finish();
    }
}
