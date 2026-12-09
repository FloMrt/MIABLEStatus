package com.piaggio.bike.base;

import android.R;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.app.NotificationCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.piaggio.bike.connection.pmp4.PMP4Manager;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.events.AppNotificationEvent;
import com.piaggio.bike.data.notification.AppAlertManager;
import com.piaggio.bike.data.preferences.PersistentPreferences;
import com.piaggio.bike.data.vehicle.BaseVehicleData;
import com.piaggio.bike.data.vehicle.IDashboardConnector;
import com.piaggio.bike.ui.ThemeUtils;
import com.piaggio.bike.ui.commons.DialogSettings;
import com.piaggio.bike.ui.commons.DialogsKt;
import com.piaggio.bike.ui.commons.dialog.ProgressDialog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import timber.log.Timber;

/* JADX INFO: compiled from: BaseActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000q\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\"\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0014J\b\u0010\u0013\u001a\u00020\u0010H\u0014J\u001a\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\tH\u0005J\u001a\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\tH\u0005J\b\u0010\u001a\u001a\u00020\u0010H\u0014J\b\u0010\u001b\u001a\u00020\u0010H\u0014J\b\u0010\u001c\u001a\u00020\u0010H\u0014J\b\u0010\u001d\u001a\u00020\u0010H\u0014J\u000e\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\tJ\b\u0010 \u001a\u00020\tH\u0016J\b\u0010$\u001a\u00020\u0010H\u0016J\u0010\u0010%\u001a\u00020\u00102\b\b\u0002\u0010&\u001a\u00020\tJH\u0010+\u001a\u00020\u00102\b\b\u0002\u0010,\u001a\u00020*2\b\b\u0002\u0010-\u001a\u00020\t2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010/2\u0016\b\u0002\u00100\u001a\u0010\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020\u0010\u0018\u0001012\b\b\u0002\u00103\u001a\u00020\tJ\u0018\u0010+\u001a\u00020\u00102\u0006\u00104\u001a\u00020*2\b\b\u0002\u00103\u001a\u00020\tJ\u0018\u0010+\u001a\u00020\u00102\u0006\u00105\u001a\u00020/2\b\b\u0002\u00103\u001a\u00020\tJ\u0006\u00106\u001a\u00020\u0010J\u000e\u00107\u001a\u00020\u00102\u0006\u00108\u001a\u000209J\u0012\u0010:\u001a\u00020\t2\b\u0010;\u001a\u0004\u0018\u00010<H\u0016J\b\u0010=\u001a\u00020\u0010H\u0002J\u0010\u0010>\u001a\u00020\u00102\u0006\u0010?\u001a\u00020@H\u0007J\u000e\u0010A\u001a\u00020\u00102\u0006\u0010B\u001a\u00020/R\u001e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086.¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR$\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\t@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\fR\u000e\u0010\u001e\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0004\n\u0002\u0010#R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006C"}, d2 = {"Lcom/piaggio/bike/base/BaseActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "value", "Lcom/google/firebase/analytics/FirebaseAnalytics;", "firebaseAnalytics", "getFirebaseAnalytics", "()Lcom/google/firebase/analytics/FirebaseAnalytics;", "", "shouldOverrideOnBackPressed", "getShouldOverrideOnBackPressed", "()Z", "setShouldOverrideOnBackPressed", "(Z)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "spacingWithStatusBar", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "isMargin", "spacingWithNavigationBar", "isActive", "onResume", "onPause", "onStart", "onStop", "enableHomeAsUpNavigation", "enable", "onSupportNavigateUp", "onBackPressedCallback", "com/piaggio/bike/base/BaseActivity$onBackPressedCallback$1", "Lcom/piaggio/bike/base/BaseActivity$onBackPressedCallback$1;", "onBackPressedActivity", "clearColorStatusBar", "isDarkColor", "progressDialog", "Lcom/piaggio/bike/ui/commons/dialog/ProgressDialog;", "progressDialogRetainCount", "", "showWaitDialog", "orientation", "transparent", "message", "", "onCancelListener", "Lkotlin/Function1;", "Landroid/content/DialogInterface;", "cancelable", "stringResId", TypedValues.Custom.S_STRING, "dismissWaitDialog", "showCustomDialog", "settings", "Lcom/piaggio/bike/ui/commons/DialogSettings;", "dispatchTouchEvent", "ev", "Landroid/view/MotionEvent;", "showTouchDisabledDialog", "onAppNotificationReceived", NotificationCompat.CATEGORY_EVENT, "Lcom/piaggio/bike/data/events/AppNotificationEvent$Event;", "updateFragment", "tag", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class BaseActivity extends AppCompatActivity {
    private boolean enableHomeAsUpNavigation;
    private FirebaseAnalytics firebaseAnalytics;
    private boolean isActive;
    private final BaseActivity$onBackPressedCallback$1 onBackPressedCallback;
    private ProgressDialog progressDialog;
    private int progressDialogRetainCount;
    private boolean shouldOverrideOnBackPressed;

    protected final void spacingWithNavigationBar(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        spacingWithNavigationBar$default(this, view, false, 2, null);
    }

    protected final void spacingWithStatusBar(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        spacingWithStatusBar$default(this, view, false, 2, null);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.piaggio.bike.base.BaseActivity$onBackPressedCallback$1] */
    public BaseActivity() {
        final boolean z = this.shouldOverrideOnBackPressed;
        this.onBackPressedCallback = new OnBackPressedCallback(z) { // from class: com.piaggio.bike.base.BaseActivity$onBackPressedCallback$1
            @Override // androidx.activity.OnBackPressedCallback
            public void handleOnBackPressed() {
                this.this$0.onBackPressedActivity();
            }
        };
    }

    public final FirebaseAnalytics getFirebaseAnalytics() {
        FirebaseAnalytics firebaseAnalytics = this.firebaseAnalytics;
        if (firebaseAnalytics != null) {
            return firebaseAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("firebaseAnalytics");
        return null;
    }

    public final boolean getShouldOverrideOnBackPressed() {
        return this.shouldOverrideOnBackPressed;
    }

    public final void setShouldOverrideOnBackPressed(boolean z) {
        Timber.INSTANCE.d("[BS] shouldOverrideOnBackPressed " + this.shouldOverrideOnBackPressed, new Object[0]);
        this.shouldOverrideOnBackPressed = z;
        setEnabled(z);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        if (Build.VERSION.SDK_INT > 29) {
            EdgeToEdge.enable$default(this, null, null, 3, null);
        }
        BaseActivity baseActivity = this;
        ThemeUtils.INSTANCE.setupTheme(baseActivity);
        super.onCreate(savedInstanceState);
        EventBus.getDefault().register(this);
        getOnBackPressedDispatcher().addCallback(this, this.onBackPressedCallback);
        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(baseActivity);
        Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
        this.firebaseAnalytics = firebaseAnalytics;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        ProgressDialog progressDialog;
        EventBus.getDefault().unregister(this);
        ProgressDialog progressDialog2 = this.progressDialog;
        if (progressDialog2 != null && progressDialog2.isAdded() && (progressDialog = this.progressDialog) != null) {
            progressDialog.dismiss();
        }
        super.onDestroy();
    }

    public static /* synthetic */ void spacingWithStatusBar$default(BaseActivity baseActivity, View view, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: spacingWithStatusBar");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        baseActivity.spacingWithStatusBar(view, z);
    }

    protected final void spacingWithStatusBar(View view, final boolean isMargin) {
        Intrinsics.checkNotNullParameter(view, "view");
        ViewCompat.setOnApplyWindowInsetsListener(view, new OnApplyWindowInsetsListener() { // from class: com.piaggio.bike.base.BaseActivity$$ExternalSyntheticLambda1
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view2, WindowInsetsCompat windowInsetsCompat) {
                return BaseActivity.spacingWithStatusBar$lambda$0(isMargin, view2, windowInsetsCompat);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat spacingWithStatusBar$lambda$0(boolean z, View v, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(insets, "insets");
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.statusBars() | WindowInsetsCompat.Type.displayCutout());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        if (!z) {
            v.setPadding(v.getPaddingLeft(), insets2.top, v.getPaddingRight(), v.getPaddingBottom());
        } else {
            ViewGroup.LayoutParams layoutParams = v.getLayoutParams();
            if (layoutParams != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.topMargin = insets2.top;
                v.setLayoutParams(marginLayoutParams);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
        }
        return WindowInsetsCompat.CONSUMED;
    }

    public static /* synthetic */ void spacingWithNavigationBar$default(BaseActivity baseActivity, View view, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: spacingWithNavigationBar");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        baseActivity.spacingWithNavigationBar(view, z);
    }

    protected final void spacingWithNavigationBar(View view, final boolean isMargin) {
        Intrinsics.checkNotNullParameter(view, "view");
        ViewCompat.setOnApplyWindowInsetsListener(view, new OnApplyWindowInsetsListener() { // from class: com.piaggio.bike.base.BaseActivity$$ExternalSyntheticLambda2
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view2, WindowInsetsCompat windowInsetsCompat) {
                return BaseActivity.spacingWithNavigationBar$lambda$0(isMargin, view2, windowInsetsCompat);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat spacingWithNavigationBar$lambda$0(boolean z, View v, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(insets, "insets");
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.navigationBars());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        if (!z) {
            v.setPadding(v.getPaddingLeft(), v.getPaddingTop(), v.getPaddingRight(), insets2.bottom);
        } else {
            ViewGroup.LayoutParams layoutParams = v.getLayoutParams();
            if (layoutParams != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.bottomMargin = insets2.bottom;
                v.setLayoutParams(marginLayoutParams);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
        }
        return WindowInsetsCompat.CONSUMED;
    }

    /* JADX INFO: renamed from: isActive, reason: from getter */
    public final boolean getIsActive() {
        return this.isActive;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.isActive = true;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        this.isActive = false;
        super.onPause();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
    }

    public final void enableHomeAsUpNavigation(boolean enable) {
        this.enableHomeAsUpNavigation = enable;
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.setDisplayHomeAsUpEnabled(enable);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        if (this.enableHomeAsUpNavigation) {
            getOnBackPressedDispatcher().onBackPressed();
            return true;
        }
        return super.onSupportNavigateUp();
    }

    public void onBackPressedActivity() {
        finish();
    }

    public static /* synthetic */ void clearColorStatusBar$default(BaseActivity baseActivity, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clearColorStatusBar");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        baseActivity.clearColorStatusBar(z);
    }

    public final void clearColorStatusBar(boolean isDarkColor) {
        Window window = getWindow();
        if (window != null) {
            window.clearFlags(67108864);
            window.addFlags(Integer.MIN_VALUE);
            window.getDecorView().setSystemUiVisibility(1024);
            window.setStatusBarColor(0);
            if (isDarkColor) {
                window.getDecorView().setSystemUiVisibility(9472);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void showWaitDialog$default(BaseActivity baseActivity, int i, boolean z, String str, Function1 function1, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showWaitDialog");
        }
        if ((i2 & 1) != 0) {
            i = 0;
        }
        if ((i2 & 2) != 0) {
            z = true;
        }
        if ((i2 & 4) != 0) {
            str = null;
        }
        if ((i2 & 8) != 0) {
            function1 = null;
        }
        if ((i2 & 16) != 0) {
            z2 = false;
        }
        baseActivity.showWaitDialog(i, z, str, function1, z2);
    }

    public final void showWaitDialog(int orientation, boolean transparent, String message, final Function1<? super DialogInterface, Unit> onCancelListener, boolean cancelable) {
        ProgressDialog progressDialog;
        this.progressDialogRetainCount++;
        Timber.INSTANCE.d("Show progress dialog: " + this.progressDialogRetainCount, new Object[0]);
        if (this.progressDialog == null) {
            this.progressDialog = new ProgressDialog.Builder().setOrientation(orientation).setIsTransparent(transparent).setMessage(message).setIsCancellable(cancelable).setOnCancelListener(new Function1() { // from class: com.piaggio.bike.base.BaseActivity$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BaseActivity.showWaitDialog$lambda$0(this.f$0, onCancelListener, (DialogInterface) obj);
                }
            }).build();
            if (isFinishing() || (progressDialog = this.progressDialog) == null) {
                return;
            }
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            progressDialog.show(supportFragmentManager);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showWaitDialog$lambda$0(BaseActivity baseActivity, Function1 function1, DialogInterface it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        int i = baseActivity.progressDialogRetainCount;
        if (i > 0) {
            baseActivity.progressDialogRetainCount = i - 1;
        }
        if (function1 != null) {
            function1.invoke(it2);
        }
        baseActivity.progressDialog = null;
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void showWaitDialog$default(BaseActivity baseActivity, int i, boolean z, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showWaitDialog");
        }
        if ((i2 & 2) != 0) {
            z = false;
        }
        baseActivity.showWaitDialog(i, z);
    }

    public final void showWaitDialog(int stringResId, boolean cancelable) {
        showWaitDialog$default(this, 0, false, getString(stringResId), null, cancelable, 9, null);
    }

    public static /* synthetic */ void showWaitDialog$default(BaseActivity baseActivity, String str, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showWaitDialog");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        baseActivity.showWaitDialog(str, z);
    }

    public final void showWaitDialog(String string, boolean cancelable) {
        Intrinsics.checkNotNullParameter(string, "string");
        showWaitDialog$default(this, 0, false, string, null, cancelable, 9, null);
    }

    public final void dismissWaitDialog() {
        ProgressDialog progressDialog = this.progressDialog;
        if (progressDialog != null && progressDialog.isAdded()) {
            ProgressDialog progressDialog2 = this.progressDialog;
            if (progressDialog2 != null) {
                progressDialog2.dismiss();
            }
            this.progressDialog = null;
        }
        int i = this.progressDialogRetainCount;
        if (i > 0) {
            this.progressDialogRetainCount = i - 1;
        }
        Timber.INSTANCE.d("Dismiss progress dialog: " + this.progressDialogRetainCount, new Object[0]);
    }

    public final void showCustomDialog(DialogSettings settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        if (isFinishing()) {
            return;
        }
        View viewFindViewById = findViewById(R.id.content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        DialogsKt.createCustomDialog((ViewGroup) viewFindViewById, settings).show();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent ev) {
        IDashboardConnector dashboardConnector = DataManager.INSTANCE.getDashboardConnector();
        boolean zIsConnected = dashboardConnector != null ? dashboardConnector.isConnected() : false;
        BaseVehicleData vehicleData = DataManager.INSTANCE.getVehicleDataManager().getVehicleData();
        double speedometerKmHFiltered = vehicleData != null ? vehicleData.getSpeedometerKmHFiltered() : 0.0d;
        PMP4Manager pMP4Manager = DataManager.INSTANCE.getPMP4Manager();
        boolean liveTrackingState = pMP4Manager != null ? pMP4Manager.getLiveTrackingState() : true;
        if (ev != null && ev.getAction() == 0 && zIsConnected && speedometerKmHFiltered > 3.0d && PersistentPreferences.INSTANCE.isSecureDrivingEnabled() && liveTrackingState) {
            showTouchDisabledDialog();
            return true;
        }
        return super.dispatchTouchEvent(ev);
    }

    private final void showTouchDisabledDialog() {
        DialogSettings dialogSettings = new DialogSettings();
        dialogSettings.setType(DialogSettings.Type.WARNING);
        String string = getString(com.piaggio.bike.R.string.dialog_title_warning);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        dialogSettings.setTitle(string);
        String string2 = getString(com.piaggio.bike.R.string.secure_driving_message);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        dialogSettings.setMessage(string2);
        String string3 = getString(com.piaggio.bike.R.string.common_ok);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        dialogSettings.setPositiveButtonLabel(string3);
        dialogSettings.setAutoHideAfterDelay(3000L);
        showCustomDialog(dialogSettings);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onAppNotificationReceived(AppNotificationEvent.Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.isActive) {
            AppAlertManager.INSTANCE.scheduleAlert((ViewGroup) findViewById(R.id.content), event.getType());
        }
    }

    public final void updateFragment(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag(tag);
        BaseFragment baseFragment = fragmentFindFragmentByTag instanceof BaseFragment ? (BaseFragment) fragmentFindFragmentByTag : null;
        if (baseFragment != null) {
            baseFragment.reloadView();
        }
    }
}
