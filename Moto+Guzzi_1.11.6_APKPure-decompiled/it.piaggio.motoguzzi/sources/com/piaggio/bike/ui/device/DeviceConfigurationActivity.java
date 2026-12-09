package com.piaggio.bike.ui.device;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import androidx.appcompat.app.ActionBar;
import com.dquid.dquidpmp2.btrouter.event.InquiryEntry;
import com.google.android.material.appbar.AppBarLayout;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseActivity;
import com.piaggio.bike.base.BaseViewBindingActivity;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.vehicle.IDashboardConnector;
import com.piaggio.bike.databinding.ActivityConfigurationBinding;
import com.piaggio.bike.ui.device.detail.DeviceConfigurationFragment;
import com.piaggio.bike.ui.device.list.DeviceListFragment;
import com.piaggio.bike.utils.extension.ActivityExtensionKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: DeviceConfigurationActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00132\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u0013B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\b\u0010\n\u001a\u00020\u0007H\u0014J\u0018\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0012H\u0016¨\u0006\u0014"}, d2 = {"Lcom/piaggio/bike/ui/device/DeviceConfigurationActivity;", "Lcom/piaggio/bike/base/BaseViewBindingActivity;", "Lcom/piaggio/bike/databinding/ActivityConfigurationBinding;", "Lcom/piaggio/bike/ui/device/DeviceConfigurationListener;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "openAssociatedDevice", "name", "", "tableRow", "", "openNotAssociatedDevice", "inquiryEntry", "Lcom/dquid/dquidpmp2/btrouter/event/InquiryEntry;", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DeviceConfigurationActivity extends BaseViewBindingActivity<ActivityConfigurationBinding> implements DeviceConfigurationListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.piaggio.bike.ui.device.DeviceConfigurationActivity$1, reason: invalid class name */
    /* JADX INFO: compiled from: DeviceConfigurationActivity.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<LayoutInflater, ActivityConfigurationBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(1, ActivityConfigurationBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;)Lcom/piaggio/bike/databinding/ActivityConfigurationBinding;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final ActivityConfigurationBinding invoke(LayoutInflater p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ActivityConfigurationBinding.inflate(p0);
        }
    }

    public DeviceConfigurationActivity() {
        super(AnonymousClass1.INSTANCE);
    }

    @Override // com.piaggio.bike.base.BaseViewBindingActivity, com.piaggio.bike.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        DeviceConfigurationActivity deviceConfigurationActivity = this;
        AppBarLayout root = getViewBinding().toolbarLayout.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        BaseActivity.spacingWithStatusBar$default(deviceConfigurationActivity, root, false, 2, null);
        FrameLayout mainContainer = getViewBinding().mainContainer;
        Intrinsics.checkNotNullExpressionValue(mainContainer, "mainContainer");
        BaseActivity.spacingWithNavigationBar$default(deviceConfigurationActivity, mainContainer, false, 2, null);
        setSupportActionBar(getViewBinding().toolbarLayout.toolbar);
        enableHomeAsUpNavigation(true);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.setDisplayShowTitleEnabled(false);
        }
        IDashboardConnector dashboardConnector = DataManager.INSTANCE.getDashboardConnector();
        if (dashboardConnector != null) {
            dashboardConnector.pauseReading();
        }
        if (savedInstanceState == null) {
            ActivityExtensionKt.replaceFragment$default(this, R.id.mainContainer, DeviceListFragment.INSTANCE.newInstance(), null, 0, 0, 0, 0, false, 252, null);
        }
    }

    @Override // com.piaggio.bike.base.BaseViewBindingActivity, com.piaggio.bike.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        IDashboardConnector dashboardConnector = DataManager.INSTANCE.getDashboardConnector();
        if (dashboardConnector != null) {
            dashboardConnector.resumeReading();
        }
        super.onDestroy();
    }

    @Override // com.piaggio.bike.ui.device.DeviceConfigurationListener
    public void openAssociatedDevice(String name, int tableRow) {
        Intrinsics.checkNotNullParameter(name, "name");
        ActivityExtensionKt.replaceFragment$default(this, R.id.mainContainer, DeviceConfigurationFragment.INSTANCE.newInstance(name, Integer.valueOf(tableRow), null), null, 0, 0, 0, 0, true, 124, null);
    }

    @Override // com.piaggio.bike.ui.device.DeviceConfigurationListener
    public void openNotAssociatedDevice(InquiryEntry inquiryEntry) {
        Intrinsics.checkNotNullParameter(inquiryEntry, "inquiryEntry");
        DeviceConfigurationActivity deviceConfigurationActivity = this;
        int i = R.id.mainContainer;
        DeviceConfigurationFragment.Companion companion = DeviceConfigurationFragment.INSTANCE;
        String friendlyName = inquiryEntry.getFriendlyName();
        Intrinsics.checkNotNullExpressionValue(friendlyName, "getFriendlyName(...)");
        ActivityExtensionKt.replaceFragment$default(deviceConfigurationActivity, i, companion.newInstance(friendlyName, null, Integer.valueOf(inquiryEntry.getEntryNumber())), null, 0, 0, 0, 0, true, 124, null);
    }

    /* JADX INFO: compiled from: DeviceConfigurationActivity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/ui/device/DeviceConfigurationActivity$Companion;", "", "<init>", "()V", "start", "", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void start(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            context.startActivity(new Intent(context, (Class<?>) DeviceConfigurationActivity.class));
        }
    }
}
