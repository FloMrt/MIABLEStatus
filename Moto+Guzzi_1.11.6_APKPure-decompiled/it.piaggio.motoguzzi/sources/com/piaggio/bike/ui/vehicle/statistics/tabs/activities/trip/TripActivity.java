package com.piaggio.bike.ui.vehicle.statistics.tabs.activities.trip;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseActivity;
import com.piaggio.bike.base.BaseViewBindingActivity;
import com.piaggio.bike.database.entities.Activity;
import com.piaggio.bike.databinding.ActivityTripBinding;
import com.piaggio.bike.utils.extension.ActivityExtensionKt;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: TripActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u000bB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0014J\b\u0010\n\u001a\u00020\u0007H\u0016¨\u0006\f"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/statistics/tabs/activities/trip/TripActivity;", "Lcom/piaggio/bike/base/BaseViewBindingActivity;", "Lcom/piaggio/bike/databinding/ActivityTripBinding;", "Lcom/piaggio/bike/ui/vehicle/statistics/tabs/activities/trip/TripFragment$Listener;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onOpenTripDetail", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TripActivity extends BaseViewBindingActivity<ActivityTripBinding> implements TripFragment.Listener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String EXTRA_KEY_ACTIVITY = "activity";
    private static final String EXTRA_KEY_TOOLBAR_TITLE = "toolbar_title";

    @JvmStatic
    public static final void start(Context context, Activity activity, String str) {
        INSTANCE.start(context, activity, str);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.statistics.tabs.activities.trip.TripActivity$1, reason: invalid class name */
    /* JADX INFO: compiled from: TripActivity.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<LayoutInflater, ActivityTripBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(1, ActivityTripBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;)Lcom/piaggio/bike/databinding/ActivityTripBinding;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final ActivityTripBinding invoke(LayoutInflater p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ActivityTripBinding.inflate(p0);
        }
    }

    public TripActivity() {
        super(AnonymousClass1.INSTANCE);
    }

    /* JADX INFO: compiled from: TripActivity.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/statistics/tabs/activities/trip/TripActivity$Companion;", "", "<init>", "()V", "EXTRA_KEY_ACTIVITY", "", "EXTRA_KEY_TOOLBAR_TITLE", "start", "", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", TripActivity.EXTRA_KEY_ACTIVITY, "Lcom/piaggio/bike/database/entities/Activity;", "toolbarTitle", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final void start(Context context, Activity activity, String toolbarTitle) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(toolbarTitle, "toolbarTitle");
            Intent intent = new Intent(context, (Class<?>) TripActivity.class);
            intent.putExtra(TripActivity.EXTRA_KEY_ACTIVITY, activity);
            intent.putExtra(TripActivity.EXTRA_KEY_TOOLBAR_TITLE, toolbarTitle);
            context.startActivity(intent);
        }
    }

    @Override // com.piaggio.bike.base.BaseViewBindingActivity, com.piaggio.bike.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        String string;
        super.onCreate(savedInstanceState);
        Bundle extras = getIntent().getExtras();
        Serializable serializable = extras != null ? extras.getSerializable(EXTRA_KEY_ACTIVITY) : null;
        Activity activity = serializable instanceof Activity ? (Activity) serializable : null;
        if (activity == null) {
            throw new IllegalArgumentException("activity cannot be null");
        }
        Bundle extras2 = getIntent().getExtras();
        if (extras2 == null || (string = extras2.getString(EXTRA_KEY_TOOLBAR_TITLE)) == null) {
            string = "";
        }
        TripActivity tripActivity = this;
        AppBarLayout root = getViewBinding().toolbarLayout.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        BaseActivity.spacingWithStatusBar$default(tripActivity, root, false, 2, null);
        FrameLayout mainContainer = getViewBinding().mainContainer;
        Intrinsics.checkNotNullExpressionValue(mainContainer, "mainContainer");
        BaseActivity.spacingWithNavigationBar$default(tripActivity, mainContainer, false, 2, null);
        setSupportActionBar(getViewBinding().toolbarLayout.toolbarWithLabel);
        getViewBinding().toolbarLayout.toolbarTitle.setText(string);
        enableHomeAsUpNavigation(true);
        ActivityExtensionKt.replaceFragment$default(this, R.id.mainContainer, TripFragment.INSTANCE.newInstance(activity), null, 0, 0, 0, 0, false, 252, null);
    }

    @Override // com.piaggio.bike.ui.vehicle.statistics.tabs.activities.trip.TripFragment.Listener
    public void onOpenTripDetail() {
        Bundle extras = getIntent().getExtras();
        Serializable serializable = extras != null ? extras.getSerializable(EXTRA_KEY_ACTIVITY) : null;
        Activity activity = serializable instanceof Activity ? (Activity) serializable : null;
        if (activity == null) {
            throw new IllegalArgumentException("activity cannot be null");
        }
        ActivityExtensionKt.replaceFragment$default(this, R.id.mainContainer, TripDetailFragment.INSTANCE.newInstance(activity), null, 0, 0, 0, 0, true, 124, null);
    }
}
