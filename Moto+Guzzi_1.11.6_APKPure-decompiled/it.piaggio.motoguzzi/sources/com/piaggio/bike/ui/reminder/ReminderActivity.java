package com.piaggio.bike.ui.reminder;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseActivity;
import com.piaggio.bike.base.BaseViewBindingActivity;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.database.entities.Reminder;
import com.piaggio.bike.databinding.ActivityReminderBinding;
import com.piaggio.bike.ui.commons.DialogSettings;
import com.piaggio.bike.ui.commons.DialogsKt;
import com.piaggio.bike.ui.navigator.detail.NavigatorLicenseDetailActivity;
import com.piaggio.bike.ui.reminder.detail.ReminderDetailFragment;
import com.piaggio.bike.ui.reminder.list.ReminderListFragment;
import com.piaggio.bike.utils.extension.ActivityExtensionKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: ReminderActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001\u0012B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0014J\b\u0010\u000b\u001a\u00020\bH\u0016J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\bH\u0016J\b\u0010\u0010\u001a\u00020\bH\u0016J\b\u0010\u0011\u001a\u00020\bH\u0016¨\u0006\u0013"}, d2 = {"Lcom/piaggio/bike/ui/reminder/ReminderActivity;", "Lcom/piaggio/bike/base/BaseViewBindingActivity;", "Lcom/piaggio/bike/databinding/ActivityReminderBinding;", "Lcom/piaggio/bike/ui/reminder/list/ReminderListFragment$Listener;", "Lcom/piaggio/bike/ui/reminder/detail/ReminderDetailFragment$Listener;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onNewReminderClick", "onReminderClick", "reminder", "Lcom/piaggio/bike/database/entities/Reminder;", "onServiceReminderClick", "onReminderSaved", "onReminderDeleted", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ReminderActivity extends BaseViewBindingActivity<ActivityReminderBinding> implements ReminderListFragment.Listener, ReminderDetailFragment.Listener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @JvmStatic
    public static final void start(Context context) {
        INSTANCE.start(context);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.reminder.ReminderActivity$1, reason: invalid class name */
    /* JADX INFO: compiled from: ReminderActivity.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<LayoutInflater, ActivityReminderBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(1, ActivityReminderBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;)Lcom/piaggio/bike/databinding/ActivityReminderBinding;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final ActivityReminderBinding invoke(LayoutInflater p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ActivityReminderBinding.inflate(p0);
        }
    }

    public ReminderActivity() {
        super(AnonymousClass1.INSTANCE);
    }

    /* JADX INFO: compiled from: ReminderActivity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/ui/reminder/ReminderActivity$Companion;", "", "<init>", "()V", "start", "", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final void start(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            context.startActivity(new Intent(context, (Class<?>) ReminderActivity.class));
        }
    }

    @Override // com.piaggio.bike.base.BaseViewBindingActivity, com.piaggio.bike.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ReminderActivity reminderActivity = this;
        AppBarLayout root = getViewBinding().toolbarLayout.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        BaseActivity.spacingWithStatusBar$default(reminderActivity, root, false, 2, null);
        FrameLayout mainContainer = getViewBinding().mainContainer;
        Intrinsics.checkNotNullExpressionValue(mainContainer, "mainContainer");
        BaseActivity.spacingWithNavigationBar$default(reminderActivity, mainContainer, false, 2, null);
        setSupportActionBar(getViewBinding().toolbarLayout.toolbar);
        enableHomeAsUpNavigation(true);
        ActivityExtensionKt.replaceFragment$default(this, R.id.mainContainer, ReminderListFragment.INSTANCE.newInstance(), null, 0, 0, 0, 0, false, 252, null);
    }

    @Override // com.piaggio.bike.ui.reminder.list.ReminderListFragment.Listener
    public void onNewReminderClick() {
        ActivityExtensionKt.replaceFragment$default(this, R.id.mainContainer, ReminderDetailFragment.INSTANCE.newInstance(), null, 0, 0, 0, 0, true, 124, null);
    }

    @Override // com.piaggio.bike.ui.reminder.list.ReminderListFragment.Listener
    public void onReminderClick(Reminder reminder) {
        Intrinsics.checkNotNullParameter(reminder, "reminder");
        if (reminder.getType() == Reminder.Type.NAVIGATOR_LICENSE) {
            NavigatorLicenseDetailActivity.INSTANCE.start(this);
        } else {
            ActivityExtensionKt.replaceFragment$default(this, R.id.mainContainer, ReminderDetailFragment.INSTANCE.newInstance(reminder), null, 0, 0, 0, 0, true, 124, null);
        }
    }

    @Override // com.piaggio.bike.ui.reminder.list.ReminderListFragment.Listener
    public void onServiceReminderClick() {
        View viewFindViewById = findViewById(android.R.id.content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        DialogSettings dialogSettings = new DialogSettings();
        dialogSettings.setType(DialogSettings.Type.INFO);
        String string = getString(R.string.vehicle_notification_service_check_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        dialogSettings.setTitle(string);
        String string2 = getString(R.string.vehicle_notification_service_check_desc);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        dialogSettings.setMessage(string2);
        dialogSettings.setPositiveButtonCallback(new Function0() { // from class: com.piaggio.bike.ui.reminder.ReminderActivity$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReminderActivity.onServiceReminderClick$lambda$0$0(this.f$0);
            }
        });
        String string3 = getString(R.string.yes);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        dialogSettings.setPositiveButtonLabel(string3);
        dialogSettings.setNegativeButtonLabel(getString(R.string.no));
        dialogSettings.setAutoHideAfterDelay(null);
        DialogsKt.createCustomDialog((ViewGroup) viewFindViewById, dialogSettings).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onServiceReminderClick$lambda$0$0(ReminderActivity reminderActivity) {
        DataManager.setVehicleLastService$default(DataManager.INSTANCE, null, 1, null);
        String name = ReminderListFragment.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        reminderActivity.updateFragment(name);
        return Unit.INSTANCE;
    }

    @Override // com.piaggio.bike.ui.reminder.detail.ReminderDetailFragment.Listener
    public void onReminderSaved() {
        ActivityExtensionKt.popFragment(this, R.id.mainContainer, ReminderDetailFragment.class);
    }

    @Override // com.piaggio.bike.ui.reminder.detail.ReminderDetailFragment.Listener
    public void onReminderDeleted() {
        ActivityExtensionKt.popFragment(this, R.id.mainContainer, ReminderDetailFragment.class);
    }
}
