package com.piaggio.bike.base;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.appdoit.utils.UtilsKt;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.here.posclient.PositionEstimate;
import com.onesignal.location.internal.common.LocationConstants;
import com.piaggio.bike.R;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.vehicle.IVehicleModel;
import com.piaggio.bike.ui.ThemeUtils;
import com.piaggio.bike.ui.commons.DialogSettings;
import com.piaggio.bike.ui.commons.dialog.MessageDialogKt;
import java.util.Arrays;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;
import timber.log.Timber;

/* JADX INFO: compiled from: BaseFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000¥\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0011\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u001e\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u000eH\u0016J\b\u0010\u0017\u001a\u00020\u000eH\u0016J\b\u0010 \u001a\u00020\u000eH\u0002J$\u0010!\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\"\u001a\u00020\u00052\b\b\u0002\u0010#\u001a\u00020$H\u0005J\u001a\u0010%\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\"\u001a\u00020\u0005H\u0005J\u0006\u0010&\u001a\u00020\u000eJ\"\u0010&\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020(2\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\u000e0*J\u0010\u0010&\u001a\u00020\u000e2\b\b\u0001\u0010,\u001a\u00020$J\u0012\u0010-\u001a\u00020\u000e2\b\b\u0002\u0010.\u001a\u00020/H\u0007J\u000e\u00100\u001a\u00020\u000e2\u0006\u00101\u001a\u000202J\u0006\u00103\u001a\u00020\u000eJ\b\u00104\u001a\u00020\u000eH\u0016J\b\u0010M\u001a\u00020\u000eH\u0002J\b\u0010N\u001a\u00020\u0005H\u0004J\b\u0010O\u001a\u00020\u000eH\u0002J\u001a\u0010P\u001a\u00020\u000e2\u0006\u0010Q\u001a\u00020$2\b\b\u0002\u0010R\u001a\u00020\u0005H\u0002J\b\u0010S\u001a\u00020\u000eH\u0002J\b\u0010T\u001a\u00020\u000eH\u0002J\b\u0010U\u001a\u00020\u000eH\u0002J\u001e\u0010V\u001a\u00020\u000e2\b\u0010W\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010X\u001a\u0004\u0018\u00010YH\u0004J\b\u0010Z\u001a\u00020\u000eH\u0004J\u000e\u0010[\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0015J\b\u0010\\\u001a\u00020\u000eH\u0002J \u0010`\u001a\u00020\u000e2\u0006\u0010Q\u001a\u00020$2\u0006\u0010a\u001a\u00020(2\u0006\u0010b\u001a\u00020\u0005H\u0002J\b\u0010c\u001a\u00020\u000eH\u0014J\b\u0010d\u001a\u00020\u000eH\u0014J\b\u0010e\u001a\u00020\u000eH\u0014J\b\u0010f\u001a\u00020\u000eH\u0014J\b\u0010g\u001a\u00020\u000eH\u0014J\b\u0010h\u001a\u00020\u000eH\u0014J\b\u0010j\u001a\u00020\u000eH\u0004J\"\u0010k\u001a\u00020\u000e2\u0006\u0010Q\u001a\u00020$2\u0006\u0010l\u001a\u00020$2\b\u0010m\u001a\u0004\u0018\u00010nH\u0017J\b\u0010o\u001a\u00020\u000eH\u0014JH\u0010p\u001a2\u0012\u0013\u0012\u00110r¢\u0006\f\bs\u0012\b\bt\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\u0005¢\u0006\f\bs\u0012\b\bt\u0012\u0004\b\b(u\u0012\u0004\u0012\u00020\u000e0q2\u0006\u0010v\u001a\u00020w2\u0006\u0010x\u001a\u00020(H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t@BX\u0086.¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR$\u0010\u0018\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0010\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001fR\u000e\u00105\u001a\u00020$X\u0082D¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020$X\u0082D¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020$X\u0082D¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020$X\u0082D¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020$X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020$X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020$X\u0082D¢\u0006\u0002\n\u0000R\u0016\u0010<\u001a\b\u0012\u0004\u0012\u00020(0=X\u0082\u0004¢\u0006\u0004\n\u0002\u0010>R\u0016\u0010?\u001a\b\u0012\u0004\u0012\u00020(0=X\u0082\u0004¢\u0006\u0004\n\u0002\u0010>R\u0016\u0010@\u001a\b\u0012\u0004\u0012\u00020(0=X\u0082\u0004¢\u0006\u0004\n\u0002\u0010>R\u0016\u0010A\u001a\b\u0012\u0004\u0012\u00020(0=X\u0082\u0004¢\u0006\u0004\n\u0002\u0010>R\u0016\u0010B\u001a\b\u0012\u0004\u0012\u00020(0=X\u0082\u0004¢\u0006\u0004\n\u0002\u0010>R\u0016\u0010C\u001a\b\u0012\u0004\u0012\u00020(0=X\u0082\u0004¢\u0006\u0004\n\u0002\u0010>R\u0016\u0010D\u001a\b\u0012\u0004\u0012\u00020(0=X\u0082\u0004¢\u0006\u0004\n\u0002\u0010>R\u001c\u0010E\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0=0=X\u0082\u0004¢\u0006\u0004\n\u0002\u0010FR\u001c\u0010G\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0=0=X\u0082\u0004¢\u0006\u0004\n\u0002\u0010FR\u001c\u0010H\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0=0=X\u0082\u0004¢\u0006\u0004\n\u0002\u0010FR\u0016\u0010I\u001a\b\u0012\u0004\u0012\u00020$0=X\u0082\u0004¢\u0006\u0004\n\u0002\u0010JR\u0016\u0010K\u001a\b\u0012\u0004\u0012\u00020$0=X\u0082\u0004¢\u0006\u0004\n\u0002\u0010JR\u0016\u0010L\u001a\b\u0012\u0004\u0012\u00020$0=X\u0082\u0004¢\u0006\u0004\n\u0002\u0010JR(\u0010]\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020( _*\n\u0012\u0004\u0012\u00020(\u0018\u00010=0=0^X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010i\u001a\u00020$X\u0082D¢\u0006\u0002\n\u0000¨\u0006y"}, d2 = {"Lcom/piaggio/bike/base/BaseFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "pendingReloading", "", "dashboardModel", "Lcom/piaggio/bike/data/vehicle/IVehicleModel$DashboardModel;", "value", "Lcom/google/firebase/analytics/FirebaseAnalytics;", "firebaseAnalytics", "getFirebaseAnalytics", "()Lcom/google/firebase/analytics/FirebaseAnalytics;", "onViewCreated", "", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "onAttach", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "onResume", "onBackPressedFragment", "shouldOverrideOnBackPressed", "getShouldOverrideOnBackPressed", "()Z", "setShouldOverrideOnBackPressed", "(Z)V", "onBackPressedCallback", "com/piaggio/bike/base/BaseFragment$onBackPressedCallback$1", "Lcom/piaggio/bike/base/BaseFragment$onBackPressedCallback$1;", "handleBackDevice", "spacingWithStatusBar", "isMargin", "additionalMargins", "", "spacingWithNavigationBar", "showWaitDialog", "message", "", "onCancelListener", "Lkotlin/Function1;", "Landroid/content/DialogInterface;", "stringResId", "dismissWaitDialog", "delay", "", "showCustomDialog", "settings", "Lcom/piaggio/bike/ui/commons/DialogSettings;", "reloadView", "internalReload", "BLUETOOTH_PERMISSIONS_REQUEST_CODE", "PMP3_CALL_LOGS_PERMISSIONS_REQUEST_CODE", "PMP3_CONTACTS_PERMISSIONS_REQUEST_CODE", "PMP3_PHONE_PERMISSIONS_REQUEST_CODE", "LOCATION_PERMISSIONS_REQUEST_CODE", "BACKGROUND_LOCATION_PERMISSIONS_REQUEST_CODE", "POST_NOTIFICATION_PERMISSIONS_REQUEST_CODE", "locationPermissionsGroup", "", "[Ljava/lang/String;", "locationPermissionGroupApi29", "backgroundLocationPermissionGroup", "postNotificationLocationPermissionGroup", "callLogsPermissionsGroup", "callPhonePermissionsGroup", "contactsPermissionsGroup", "allPMP3PermissionGroups", "[[Ljava/lang/String;", "allPMP2PermissionGroups", "allSosPermissionGroups", "pmp3PermissionsResults", "[Ljava/lang/Integer;", "pmp2PermissionsResults", "sosPermissionsResults", "areAllPermissionsGranted", "areAllSosPermissionsGranted", "openAppSettings", "onPermissionDenied", "requestCode", "shouldShownPermissionRationale", "requestAllPMP3Permissions", "requestAllPMP2Permissions", "requestAllSosPermissions", "requestAllPermissions", DeviceRequestsHelper.DEVICE_INFO_MODEL, "appStatus", "Lcom/piaggio/bike/data/DataManager$AppStatus;", "requestBluetoothPermission", "showMissingBluetoothPermissionDialog", "requestPermissionGroup", "requestMultiplePermissions", "Landroidx/activity/result/ActivityResultLauncher;", "kotlin.jvm.PlatformType", "onRequestPermissionResult", "permission", "isGrant", "onAllPMP3PermissionsGranted", "onAllPMP2PermissionsGranted", "onAllSosPermissionsGranted", "onAllPMP3PermissionsRequested", "onAllPMP2PermissionsRequested", "onAllSosPermissionsRequested", "NOTIFICATION_LISTENER_SETTINGS_REQUEST_CODE", "tryDisplayNotificationAccessMessage", "onActivityResult", "resultCode", "data", "Landroid/content/Intent;", "onNotificationAccessGranted", "createOnValidationFn", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "isValid", "editText", "Lcom/google/android/material/textfield/TextInputLayout;", "errorMessage", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class BaseFragment extends Fragment {
    private final int BACKGROUND_LOCATION_PERMISSIONS_REQUEST_CODE;
    private final int BLUETOOTH_PERMISSIONS_REQUEST_CODE;
    private final int LOCATION_PERMISSIONS_REQUEST_CODE;
    private final int NOTIFICATION_LISTENER_SETTINGS_REQUEST_CODE;
    private final int PMP3_CALL_LOGS_PERMISSIONS_REQUEST_CODE;
    private final int PMP3_CONTACTS_PERMISSIONS_REQUEST_CODE;
    private final int PMP3_PHONE_PERMISSIONS_REQUEST_CODE;
    private final int POST_NOTIFICATION_PERMISSIONS_REQUEST_CODE;
    private final String[][] allPMP2PermissionGroups;
    private final String[][] allPMP3PermissionGroups;
    private final String[][] allSosPermissionGroups;
    private final String[] backgroundLocationPermissionGroup;
    private final String[] callLogsPermissionsGroup;
    private final String[] callPhonePermissionsGroup;
    private final String[] contactsPermissionsGroup;
    private IVehicleModel.DashboardModel dashboardModel;
    private FirebaseAnalytics firebaseAnalytics;
    private final String[] locationPermissionGroupApi29;
    private final String[] locationPermissionsGroup;
    private final BaseFragment$onBackPressedCallback$1 onBackPressedCallback;
    private boolean pendingReloading;
    private final Integer[] pmp2PermissionsResults;
    private final Integer[] pmp3PermissionsResults;
    private final String[] postNotificationLocationPermissionGroup;
    private final ActivityResultLauncher<String[]> requestMultiplePermissions;
    private boolean shouldOverrideOnBackPressed;
    private final Integer[] sosPermissionsResults;

    /* JADX INFO: compiled from: BaseFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[IVehicleModel.DashboardModel.values().length];
            try {
                iArr[IVehicleModel.DashboardModel.PMP3.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IVehicleModel.DashboardModel.PMP4.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IVehicleModel.DashboardModel.PMP2.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final void dismissWaitDialog() {
        dismissWaitDialog$default(this, 0L, 1, null);
    }

    public void onBackPressedFragment() {
    }

    protected void onNotificationAccessGranted() {
    }

    protected final void spacingWithNavigationBar(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        spacingWithNavigationBar$default(this, view, false, 2, null);
    }

    protected final void spacingWithStatusBar(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        spacingWithStatusBar$default(this, view, false, 0, 6, null);
    }

    protected final void spacingWithStatusBar(View view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        spacingWithStatusBar$default(this, view, z, 0, 4, null);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.piaggio.bike.base.BaseFragment$onBackPressedCallback$1] */
    public BaseFragment() {
        final boolean z = this.shouldOverrideOnBackPressed;
        this.onBackPressedCallback = new OnBackPressedCallback(z) { // from class: com.piaggio.bike.base.BaseFragment$onBackPressedCallback$1
            @Override // androidx.activity.OnBackPressedCallback
            public void handleOnBackPressed() {
                this.this$0.onBackPressedFragment();
            }
        };
        this.BLUETOOTH_PERMISSIONS_REQUEST_CODE = 792;
        this.PMP3_CALL_LOGS_PERMISSIONS_REQUEST_CODE = 787;
        this.PMP3_CONTACTS_PERMISSIONS_REQUEST_CODE = 788;
        this.PMP3_PHONE_PERMISSIONS_REQUEST_CODE = 789;
        this.LOCATION_PERMISSIONS_REQUEST_CODE = 790;
        this.BACKGROUND_LOCATION_PERMISSIONS_REQUEST_CODE = 791;
        this.POST_NOTIFICATION_PERMISSIONS_REQUEST_CODE = 786;
        String[] strArr = {LocationConstants.ANDROID_COARSE_LOCATION_PERMISSION_STRING, LocationConstants.ANDROID_FINE_LOCATION_PERMISSION_STRING};
        this.locationPermissionsGroup = strArr;
        this.locationPermissionGroupApi29 = new String[]{LocationConstants.ANDROID_COARSE_LOCATION_PERMISSION_STRING, LocationConstants.ANDROID_FINE_LOCATION_PERMISSION_STRING, LocationConstants.ANDROID_BACKGROUND_LOCATION_PERMISSION_STRING};
        String[] strArr2 = {LocationConstants.ANDROID_BACKGROUND_LOCATION_PERMISSION_STRING};
        this.backgroundLocationPermissionGroup = strArr2;
        String[] strArr3 = {"android.permission.POST_NOTIFICATIONS"};
        this.postNotificationLocationPermissionGroup = strArr3;
        String[] strArr4 = {"android.permission.READ_CALL_LOG"};
        this.callLogsPermissionsGroup = strArr4;
        String[] strArr5 = {"android.permission.CALL_PHONE", "android.permission.ANSWER_PHONE_CALLS", "android.permission.READ_PHONE_STATE"};
        this.callPhonePermissionsGroup = strArr5;
        String[] strArr6 = {"android.permission.READ_CONTACTS"};
        this.contactsPermissionsGroup = strArr6;
        this.allPMP3PermissionGroups = new String[][]{strArr4, strArr5, strArr6, strArr, strArr2};
        this.allPMP2PermissionGroups = new String[][]{strArr, strArr2};
        this.allSosPermissionGroups = new String[][]{strArr, strArr2, strArr3};
        this.pmp3PermissionsResults = new Integer[]{1, 1, 1, 1, 1};
        this.pmp2PermissionsResults = new Integer[]{1, 1};
        this.sosPermissionsResults = new Integer[]{1, 1, 1};
        ActivityResultLauncher<String[]> activityResultLauncherRegisterForActivityResult = registerForActivityResult(new ActivityResultContracts.RequestMultiplePermissions(), new ActivityResultCallback() { // from class: com.piaggio.bike.base.BaseFragment$$ExternalSyntheticLambda0
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                BaseFragment.requestMultiplePermissions$lambda$0(this.f$0, (Map) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.requestMultiplePermissions = activityResultLauncherRegisterForActivityResult;
        this.NOTIFICATION_LISTENER_SETTINGS_REQUEST_CODE = 6674;
    }

    public final FirebaseAnalytics getFirebaseAnalytics() {
        FirebaseAnalytics firebaseAnalytics = this.firebaseAnalytics;
        if (firebaseAnalytics != null) {
            return firebaseAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("firebaseAnalytics");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        handleBackDevice();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(context);
        Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
        this.firebaseAnalytics = firebaseAnalytics;
        ThemeUtils.INSTANCE.setupTheme(context);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.pendingReloading) {
            internalReload();
            this.pendingReloading = false;
        }
    }

    public final boolean getShouldOverrideOnBackPressed() {
        return this.shouldOverrideOnBackPressed;
    }

    public final void setShouldOverrideOnBackPressed(boolean z) {
        this.shouldOverrideOnBackPressed = z;
        setEnabled(z);
    }

    private final void handleBackDevice() {
        OnBackPressedDispatcher onBackPressedDispatcher = requireActivity().getOnBackPressedDispatcher();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        onBackPressedDispatcher.addCallback(viewLifecycleOwner, this.onBackPressedCallback);
    }

    public static /* synthetic */ void spacingWithStatusBar$default(BaseFragment baseFragment, View view, boolean z, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: spacingWithStatusBar");
        }
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        baseFragment.spacingWithStatusBar(view, z, i);
    }

    protected final void spacingWithStatusBar(View view, final boolean isMargin, final int additionalMargins) {
        Intrinsics.checkNotNullParameter(view, "view");
        ViewCompat.setOnApplyWindowInsetsListener(view, new OnApplyWindowInsetsListener() { // from class: com.piaggio.bike.base.BaseFragment$$ExternalSyntheticLambda9
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view2, WindowInsetsCompat windowInsetsCompat) {
                return BaseFragment.spacingWithStatusBar$lambda$0(isMargin, additionalMargins, view2, windowInsetsCompat);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat spacingWithStatusBar$lambda$0(boolean z, int i, View v, WindowInsetsCompat insets) {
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
                marginLayoutParams.topMargin = insets2.top + i;
                v.setLayoutParams(marginLayoutParams);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
        }
        return WindowInsetsCompat.CONSUMED;
    }

    public static /* synthetic */ void spacingWithNavigationBar$default(BaseFragment baseFragment, View view, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: spacingWithNavigationBar");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        baseFragment.spacingWithNavigationBar(view, z);
    }

    protected final void spacingWithNavigationBar(View view, final boolean isMargin) {
        Intrinsics.checkNotNullParameter(view, "view");
        ViewCompat.setOnApplyWindowInsetsListener(view, new OnApplyWindowInsetsListener() { // from class: com.piaggio.bike.base.BaseFragment$$ExternalSyntheticLambda10
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view2, WindowInsetsCompat windowInsetsCompat) {
                return BaseFragment.spacingWithNavigationBar$lambda$0(isMargin, view2, windowInsetsCompat);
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

    public final void showWaitDialog() {
        FragmentActivity activity = getActivity();
        BaseActivity baseActivity = activity instanceof BaseActivity ? (BaseActivity) activity : null;
        if (baseActivity != null) {
            BaseActivity.showWaitDialog$default(baseActivity, 0, false, null, null, false, 31, null);
        }
    }

    public final void showWaitDialog(String message, Function1<? super DialogInterface, Unit> onCancelListener) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(onCancelListener, "onCancelListener");
        FragmentActivity activity = getActivity();
        BaseActivity baseActivity = activity instanceof BaseActivity ? (BaseActivity) activity : null;
        if (baseActivity != null) {
            BaseActivity.showWaitDialog$default(baseActivity, 0, false, message, onCancelListener, true, 3, null);
        }
    }

    public final void showWaitDialog(int stringResId) {
        FragmentActivity activity = getActivity();
        BaseActivity baseActivity = activity instanceof BaseActivity ? (BaseActivity) activity : null;
        if (baseActivity != null) {
            BaseActivity.showWaitDialog$default(baseActivity, 0, false, getString(stringResId), null, false, 27, null);
        }
    }

    public static /* synthetic */ void dismissWaitDialog$default(BaseFragment baseFragment, long j, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dismissWaitDialog");
        }
        if ((i & 1) != 0) {
            j = 0;
        }
        baseFragment.dismissWaitDialog(j);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.base.BaseFragment$dismissWaitDialog$1, reason: invalid class name */
    /* JADX INFO: compiled from: BaseFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.base.BaseFragment$dismissWaitDialog$1", f = "BaseFragment.kt", i = {0}, l = {153}, m = "invokeSuspend", n = {"$this$launch"}, nl = {154}, s = {"L$0"}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $delay;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ BaseFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(long j, BaseFragment baseFragment, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$delay = j;
            this.this$0 = baseFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$delay, this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScopeKt.ensureActive(coroutineScope);
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.label = 1;
                if (DelayKt.delay(this.$delay, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            FragmentActivity activity = this.this$0.getActivity();
            BaseActivity baseActivity = activity instanceof BaseActivity ? (BaseActivity) activity : null;
            if (baseActivity != null) {
                baseActivity.dismissWaitDialog();
            }
            return Unit.INSTANCE;
        }
    }

    public final void dismissWaitDialog(long delay) {
        if (delay > 0) {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass1(delay, this, null), 3, null);
            return;
        }
        FragmentActivity activity = getActivity();
        BaseActivity baseActivity = activity instanceof BaseActivity ? (BaseActivity) activity : null;
        if (baseActivity != null) {
            baseActivity.dismissWaitDialog();
        }
    }

    public final void showCustomDialog(DialogSettings settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        FragmentActivity activity = getActivity();
        BaseActivity baseActivity = activity instanceof BaseActivity ? (BaseActivity) activity : null;
        if (baseActivity != null) {
            baseActivity.showCustomDialog(settings);
        }
    }

    public final void reloadView() {
        if (isInLayout()) {
            internalReload();
        } else {
            Timber.INSTANCE.d("reload view is pending.", new Object[0]);
            this.pendingReloading = true;
        }
    }

    public void internalReload() {
        FragmentManager supportFragmentManager;
        FragmentTransaction fragmentTransactionBeginTransaction;
        BaseFragment baseFragment;
        FragmentTransaction fragmentTransactionDetach;
        FragmentTransaction fragmentTransactionAttach;
        Timber.INSTANCE.d("[DEBUG]: Base internal reload", new Object[0]);
        FragmentActivity activity = getActivity();
        AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
        if (appCompatActivity == null || (supportFragmentManager = appCompatActivity.getSupportFragmentManager()) == null || (fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction()) == null || (fragmentTransactionDetach = fragmentTransactionBeginTransaction.detach((baseFragment = this))) == null || (fragmentTransactionAttach = fragmentTransactionDetach.attach(baseFragment)) == null) {
            return;
        }
        fragmentTransactionAttach.commit();
    }

    private final void areAllPermissionsGranted() {
        if (this.dashboardModel == null && ArraysKt.sumOfInt(this.sosPermissionsResults) == 3) {
            onAllSosPermissionsGranted();
            return;
        }
        if (this.dashboardModel == IVehicleModel.DashboardModel.PMP3 && ArraysKt.sumOfInt(this.pmp3PermissionsResults) == 5) {
            onAllPMP3PermissionsGranted();
        } else if (this.dashboardModel == IVehicleModel.DashboardModel.PMP2 && ArraysKt.sumOfInt(this.pmp3PermissionsResults) == 2) {
            onAllPMP2PermissionsGranted();
        }
    }

    protected final boolean areAllSosPermissionsGranted() {
        return ArraysKt.sumOfInt(this.sosPermissionsResults) == 3;
    }

    private final void openAppSettings() {
        Intent intent = new Intent();
        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        Uri uriFromParts = Uri.fromParts("package", requireContext().getPackageName(), null);
        Intrinsics.checkNotNullExpressionValue(uriFromParts, "fromParts(...)");
        intent.setData(uriFromParts);
        requireContext().startActivity(intent);
    }

    static /* synthetic */ void onPermissionDenied$default(BaseFragment baseFragment, int i, boolean z, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onPermissionDenied");
        }
        if ((i2 & 2) != 0) {
            z = true;
        }
        baseFragment.onPermissionDenied(i, z);
    }

    private final void onPermissionDenied(int requestCode, boolean shouldShownPermissionRationale) {
        String string;
        if (requestCode == this.PMP3_CALL_LOGS_PERMISSIONS_REQUEST_CODE) {
            this.pmp3PermissionsResults[0] = 0;
            string = getString(R.string.permission_call_log);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else if (requestCode == this.PMP3_PHONE_PERMISSIONS_REQUEST_CODE) {
            this.pmp3PermissionsResults[1] = 0;
            string = getString(R.string.permission_phone);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else if (requestCode == this.PMP3_CONTACTS_PERMISSIONS_REQUEST_CODE) {
            this.pmp3PermissionsResults[2] = 0;
            string = getString(R.string.permission_contact);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else if (requestCode == this.LOCATION_PERMISSIONS_REQUEST_CODE) {
            this.pmp3PermissionsResults[3] = 0;
            this.pmp3PermissionsResults[4] = 0;
            this.pmp2PermissionsResults[0] = 0;
            this.pmp2PermissionsResults[1] = 0;
            this.sosPermissionsResults[0] = 0;
            this.sosPermissionsResults[1] = 0;
            string = getString(R.string.permission_location);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else if (requestCode == this.BACKGROUND_LOCATION_PERMISSIONS_REQUEST_CODE) {
            this.pmp3PermissionsResults[4] = 0;
            this.pmp2PermissionsResults[1] = 0;
            this.sosPermissionsResults[1] = 0;
            string = getString(R.string.permission_background_location);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else if (requestCode == this.POST_NOTIFICATION_PERMISSIONS_REQUEST_CODE) {
            this.sosPermissionsResults[2] = 0;
            string = getString(R.string.permission_post_notification);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else {
            string = "";
        }
        Timber.INSTANCE.d("Permission is denied: " + string + ", show rationale: " + shouldShownPermissionRationale, new Object[0]);
        if (shouldShownPermissionRationale) {
            requestPermissionGroup();
            return;
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        String string2 = getString(R.string.permission_required);
        String string3 = getString(R.string.permission_denied_explain_message);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String str = String.format(string3, Arrays.copyOf(new Object[]{string}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        MessageDialogKt.createMessageDialog(contextRequireContext, string2, str, (Function0<Unit>) new Function0() { // from class: com.piaggio.bike.base.BaseFragment$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BaseFragment.onPermissionDenied$lambda$0(this.f$0);
            }
        }, (Function0<Unit>) new Function0() { // from class: com.piaggio.bike.base.BaseFragment$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onPermissionDenied$lambda$0(BaseFragment baseFragment) {
        baseFragment.openAppSettings();
        return Unit.INSTANCE;
    }

    private final void requestAllPMP3Permissions() {
        String[][] strArr = this.allPMP3PermissionGroups;
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            for (String str : strArr[i]) {
                if (ContextCompat.checkSelfPermission(requireContext(), str) != 0) {
                    this.pmp3PermissionsResults[i] = -1;
                    Intrinsics.areEqual(str, LocationConstants.ANDROID_BACKGROUND_LOCATION_PERMISSION_STRING);
                }
            }
        }
    }

    private final void requestAllPMP2Permissions() {
        Timber.INSTANCE.d("request all pmp2 permissions", new Object[0]);
        String[][] strArr = this.allPMP2PermissionGroups;
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            for (String str : strArr[i]) {
                if (ContextCompat.checkSelfPermission(requireContext(), str) != 0) {
                    this.pmp2PermissionsResults[i] = -1;
                    Intrinsics.areEqual(str, LocationConstants.ANDROID_BACKGROUND_LOCATION_PERMISSION_STRING);
                }
            }
        }
    }

    private final void requestAllSosPermissions() {
        Timber.INSTANCE.d("request all sos permissions", new Object[0]);
        String[][] strArr = this.allSosPermissionGroups;
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            for (String str : strArr[i]) {
                if (ContextCompat.checkSelfPermission(requireContext(), str) != 0) {
                    this.sosPermissionsResults[i] = -1;
                    Intrinsics.areEqual(str, LocationConstants.ANDROID_BACKGROUND_LOCATION_PERMISSION_STRING);
                    if (Intrinsics.areEqual(str, "android.permission.POST_NOTIFICATIONS") && Build.VERSION.SDK_INT < 33) {
                        this.sosPermissionsResults[i] = 1;
                    }
                }
            }
        }
    }

    public static /* synthetic */ void requestAllPermissions$default(BaseFragment baseFragment, IVehicleModel.DashboardModel dashboardModel, DataManager.AppStatus appStatus, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestAllPermissions");
        }
        if ((i & 2) != 0) {
            appStatus = null;
        }
        baseFragment.requestAllPermissions(dashboardModel, appStatus);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void requestAllPermissions(IVehicleModel.DashboardModel model, DataManager.AppStatus appStatus) {
        if (model != null) {
            Timber.INSTANCE.d("request all permissions", new Object[0]);
            this.dashboardModel = model;
            if (model == IVehicleModel.DashboardModel.PMP3) {
                requestAllPMP3Permissions();
            } else {
                requestAllPMP2Permissions();
            }
            requestPermissionGroup();
            return;
        }
        if (appStatus == DataManager.AppStatus.AUTHENTICATED || appStatus == DataManager.AppStatus.VEHICLE_ASSOCIATED || appStatus == DataManager.AppStatus.VEHICLE_CONNECTED) {
            Timber.INSTANCE.d("request sos permissions", new Object[0]);
            requestAllSosPermissions();
            requestPermissionGroup();
            return;
        }
        requestBluetoothPermission();
    }

    protected final void requestBluetoothPermission() {
        if (Build.VERSION.SDK_INT > 30) {
            final String[] strArr = {"android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH_CONNECT"};
            if (ContextCompat.checkSelfPermission(requireContext(), "android.permission.BLUETOOTH_SCAN") != 0) {
                new AlertDialog.Builder(requireContext()).setTitle(R.string.missingBluetoothPermissionTitle).setMessage(R.string.missingBluetoothPermissionText).setPositiveButton(R.string.common_ok, new DialogInterface.OnClickListener() { // from class: com.piaggio.bike.base.BaseFragment$$ExternalSyntheticLambda11
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        BaseFragment.requestBluetoothPermission$lambda$0(this.f$0, strArr, dialogInterface, i);
                    }
                }).setNegativeButton(R.string.cancel, (DialogInterface.OnClickListener) null).show();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestBluetoothPermission$lambda$0(BaseFragment baseFragment, String[] strArr, DialogInterface dialogInterface, int i) {
        baseFragment.requestPermissions(strArr, baseFragment.BLUETOOTH_PERMISSIONS_REQUEST_CODE);
    }

    public final boolean showMissingBluetoothPermissionDialog(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (Build.VERSION.SDK_INT <= 30 || ContextCompat.checkSelfPermission(context, "android.permission.BLUETOOTH_CONNECT") == 0) {
            return false;
        }
        MessageDialogKt.createMessageDialog$default(context, UtilsKt.getStringForId(context, "missingBluetoothPermissionTitle"), UtilsKt.getStringForId(context, "missingBluetoothPermissionText"), new Function0() { // from class: com.piaggio.bike.base.BaseFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BaseFragment.showMissingBluetoothPermissionDialog$lambda$0(this.f$0);
            }
        }, (Function0) null, 16, (Object) null).show();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showMissingBluetoothPermissionDialog$lambda$0(BaseFragment baseFragment) {
        baseFragment.openAppSettings();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x007f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [T, java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r1v15, types: [T, java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r1v26, types: [T, java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r1v37, types: [T, java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r1v47, types: [T, java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r1v49, types: [T, java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r1v5, types: [T, java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r6v0, types: [T, java.lang.String[]] */
    private final void requestPermissionGroup() {
        Integer[] numArr;
        int i;
        String string;
        T t;
        T t2;
        T t3;
        IVehicleModel.DashboardModel dashboardModel = this.dashboardModel;
        int i2 = dashboardModel == null ? -1 : WhenMappings.$EnumSwitchMapping$0[dashboardModel.ordinal()];
        if (i2 == 1) {
            numArr = this.pmp3PermissionsResults;
        } else if (i2 == 2 || i2 == 3) {
            numArr = this.pmp2PermissionsResults;
        } else {
            numArr = this.sosPermissionsResults;
        }
        int iIndexOf = ArraysKt.indexOf((int[]) numArr, -1);
        if (iIndexOf == -1) {
            IVehicleModel.DashboardModel dashboardModel2 = this.dashboardModel;
            i = dashboardModel2 != null ? WhenMappings.$EnumSwitchMapping$0[dashboardModel2.ordinal()] : -1;
            if (i == 1) {
                onAllPMP3PermissionsRequested();
                return;
            }
            if (i == 2) {
                onAllPMP2PermissionsRequested();
                return;
            } else if (i == 3) {
                onAllPMP2PermissionsRequested();
                return;
            } else {
                onAllSosPermissionsRequested();
                return;
            }
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = this.callLogsPermissionsGroup;
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = this.PMP3_CALL_LOGS_PERMISSIONS_REQUEST_CODE;
        IVehicleModel.DashboardModel dashboardModel3 = this.dashboardModel;
        i = dashboardModel3 != null ? WhenMappings.$EnumSwitchMapping$0[dashboardModel3.ordinal()] : -1;
        String string2 = "";
        if (i != 1) {
            if (i != 3) {
                if (iIndexOf == 0) {
                    string2 = getString(R.string.permission_location_explain_dialog_title);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    string = getString(R.string.permission_location_explain_dialog_message, getString(R.string.brand));
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    if (Build.VERSION.SDK_INT == 29) {
                        t3 = this.locationPermissionGroupApi29;
                    } else {
                        t3 = this.locationPermissionsGroup;
                    }
                    objectRef.element = t3;
                    intRef.element = this.LOCATION_PERMISSIONS_REQUEST_CODE;
                } else if (iIndexOf == 1) {
                    string2 = getString(R.string.permission_background_location_explain_dialog_title);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    string = getString(R.string.permission_background_location_explain_dialog_message);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    objectRef.element = this.backgroundLocationPermissionGroup;
                    intRef.element = this.BACKGROUND_LOCATION_PERMISSIONS_REQUEST_CODE;
                } else if (iIndexOf != 2) {
                    string = "";
                } else {
                    string2 = getString(R.string.sos_post_notification_text_title);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    string = getString(R.string.permission_post_notification_explain_message);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    objectRef.element = this.postNotificationLocationPermissionGroup;
                    intRef.element = this.POST_NOTIFICATION_PERMISSIONS_REQUEST_CODE;
                }
            } else if (iIndexOf == 0) {
                string2 = getString(R.string.permission_location_explain_dialog_title);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                string = getString(R.string.permission_location_explain_dialog_message, getString(R.string.brand));
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                if (Build.VERSION.SDK_INT == 29) {
                    t2 = this.locationPermissionGroupApi29;
                } else {
                    t2 = this.locationPermissionsGroup;
                }
                objectRef.element = t2;
                intRef.element = this.LOCATION_PERMISSIONS_REQUEST_CODE;
            } else if (iIndexOf != 1) {
                string = "";
            } else {
                string2 = getString(R.string.permission_background_location_explain_dialog_title);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                string = getString(R.string.permission_background_location_explain_dialog_message);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                objectRef.element = this.backgroundLocationPermissionGroup;
                intRef.element = this.BACKGROUND_LOCATION_PERMISSIONS_REQUEST_CODE;
            }
        } else if (iIndexOf == 0) {
            string2 = getString(R.string.pmp3PermissionCallLogRequestTitle);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            string = getString(R.string.pmp3PermissionCallLogsRequestText, getString(R.string.brand));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            objectRef.element = this.callLogsPermissionsGroup;
            intRef.element = this.PMP3_CALL_LOGS_PERMISSIONS_REQUEST_CODE;
        } else if (iIndexOf == 1) {
            string2 = getString(R.string.pmp3PermissionRequestTitle);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            string = getString(R.string.pmp3PermissionRequestText, getString(R.string.brand));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            objectRef.element = this.callPhonePermissionsGroup;
            intRef.element = this.PMP3_PHONE_PERMISSIONS_REQUEST_CODE;
        } else if (iIndexOf == 2) {
            string2 = getString(R.string.pmp3PermissionContactsRequestTitle);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            string = getString(R.string.pmp3PermissionContactsRequestText, getString(R.string.brand));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            objectRef.element = this.contactsPermissionsGroup;
            intRef.element = this.PMP3_CONTACTS_PERMISSIONS_REQUEST_CODE;
        } else if (iIndexOf == 3) {
            string2 = getString(R.string.permission_location_explain_dialog_title);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            string = getString(R.string.permission_location_explain_dialog_message, getString(R.string.brand));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            if (Build.VERSION.SDK_INT == 29) {
                t = this.locationPermissionGroupApi29;
            } else {
                t = this.locationPermissionsGroup;
            }
            objectRef.element = t;
            intRef.element = this.LOCATION_PERMISSIONS_REQUEST_CODE;
        } else if (iIndexOf != 4) {
            string = "";
        } else {
            string2 = getString(R.string.permission_background_location_explain_dialog_title);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            string = getString(R.string.permission_background_location_explain_dialog_message);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            objectRef.element = this.backgroundLocationPermissionGroup;
            intRef.element = this.BACKGROUND_LOCATION_PERMISSIONS_REQUEST_CODE;
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        MessageDialogKt.createMessageDialog(contextRequireContext, string2, string, (Function0<Unit>) new Function0() { // from class: com.piaggio.bike.base.BaseFragment$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BaseFragment.requestPermissionGroup$lambda$0(this.f$0, objectRef);
            }
        }, (Function0<Unit>) new Function0() { // from class: com.piaggio.bike.base.BaseFragment$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BaseFragment.requestPermissionGroup$lambda$1(this.f$0, intRef);
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final Unit requestPermissionGroup$lambda$0(BaseFragment baseFragment, Ref.ObjectRef objectRef) {
        if (baseFragment.isAdded() && baseFragment.getViewLifecycleOwner().getLifecycle().getState().isAtLeast(Lifecycle.State.STARTED)) {
            baseFragment.requestMultiplePermissions.launch(objectRef.element);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit requestPermissionGroup$lambda$1(BaseFragment baseFragment, Ref.IntRef intRef) {
        onPermissionDenied$default(baseFragment, intRef.element, false, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestMultiplePermissions$lambda$0(BaseFragment baseFragment, Map permissions) {
        String[] strArr;
        int i;
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Map.Entry entry = (Map.Entry) CollectionsKt.firstOrNull(permissions.entrySet());
        if (entry != null) {
            if (Build.VERSION.SDK_INT == 29) {
                strArr = baseFragment.locationPermissionGroupApi29;
            } else {
                strArr = baseFragment.locationPermissionsGroup;
            }
            if (ArraysKt.contains(baseFragment.callLogsPermissionsGroup, entry.getKey())) {
                i = baseFragment.PMP3_CALL_LOGS_PERMISSIONS_REQUEST_CODE;
            } else if (ArraysKt.contains(baseFragment.callPhonePermissionsGroup, entry.getKey())) {
                i = baseFragment.PMP3_PHONE_PERMISSIONS_REQUEST_CODE;
            } else if (ArraysKt.contains(baseFragment.contactsPermissionsGroup, entry.getKey())) {
                i = baseFragment.PMP3_CONTACTS_PERMISSIONS_REQUEST_CODE;
            } else if (ArraysKt.contains(strArr, entry.getKey())) {
                i = baseFragment.LOCATION_PERMISSIONS_REQUEST_CODE;
            } else if (ArraysKt.contains(baseFragment.backgroundLocationPermissionGroup, entry.getKey())) {
                i = baseFragment.BACKGROUND_LOCATION_PERMISSIONS_REQUEST_CODE;
            } else {
                i = ArraysKt.contains(baseFragment.postNotificationLocationPermissionGroup, entry.getKey()) ? baseFragment.POST_NOTIFICATION_PERMISSIONS_REQUEST_CODE : 0;
            }
            Timber.INSTANCE.d("requestMultiplePermissions " + entry.getKey() + " = " + entry.getValue() + ", with code " + i, new Object[0]);
            baseFragment.onRequestPermissionResult(i, (String) entry.getKey(), ((Boolean) entry.getValue()).booleanValue());
        }
    }

    private final void onRequestPermissionResult(int requestCode, String permission, boolean isGrant) {
        int i = this.POST_NOTIFICATION_PERMISSIONS_REQUEST_CODE;
        int i2 = this.BACKGROUND_LOCATION_PERMISSIONS_REQUEST_CODE;
        if (requestCode > i2 || i > requestCode) {
            return;
        }
        if (isGrant) {
            if (requestCode == this.PMP3_CALL_LOGS_PERMISSIONS_REQUEST_CODE) {
                this.pmp3PermissionsResults[0] = 1;
            } else if (requestCode == this.PMP3_PHONE_PERMISSIONS_REQUEST_CODE) {
                this.pmp3PermissionsResults[1] = 1;
            } else if (requestCode == this.PMP3_CONTACTS_PERMISSIONS_REQUEST_CODE) {
                this.pmp3PermissionsResults[2] = 1;
            } else if (requestCode == this.LOCATION_PERMISSIONS_REQUEST_CODE) {
                this.pmp3PermissionsResults[3] = 1;
                this.pmp2PermissionsResults[0] = 1;
                this.sosPermissionsResults[0] = 1;
                if (Build.VERSION.SDK_INT < 30) {
                    this.pmp3PermissionsResults[4] = 1;
                    this.pmp2PermissionsResults[1] = 1;
                    this.sosPermissionsResults[1] = 1;
                }
            } else if (requestCode == i2) {
                this.pmp3PermissionsResults[4] = 1;
                this.pmp2PermissionsResults[1] = 1;
                this.sosPermissionsResults[1] = 1;
            } else if (requestCode == i) {
                this.sosPermissionsResults[2] = 1;
            }
            areAllPermissionsGranted();
            requestPermissionGroup();
            return;
        }
        onPermissionDenied(requestCode, shouldShowRequestPermissionRationale(permission));
    }

    protected void onAllPMP3PermissionsGranted() {
        Timber.INSTANCE.d("All pmp3 permissions are granted.", new Object[0]);
    }

    protected void onAllPMP2PermissionsGranted() {
        Timber.INSTANCE.d("All pmp2 permissions are granted.", new Object[0]);
    }

    protected void onAllSosPermissionsGranted() {
        Timber.INSTANCE.d("All sos permissions are granted.", new Object[0]);
    }

    protected void onAllPMP3PermissionsRequested() {
        Timber.INSTANCE.d("All pmp3 permissions are requested.", new Object[0]);
    }

    protected void onAllPMP2PermissionsRequested() {
        Timber.INSTANCE.d("All pmp2 permissions are requested.", new Object[0]);
    }

    protected void onAllSosPermissionsRequested() {
        Timber.INSTANCE.d("All sos permissions are requested.", new Object[0]);
    }

    protected final void tryDisplayNotificationAccessMessage() {
        Timber.INSTANCE.d("tryDisplayNotificationAccessMessage...", new Object[0]);
        String string = Settings.Secure.getString(requireContext().getContentResolver(), "enabled_notification_listeners");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String packageName = requireContext().getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        if (StringsKt.contains$default((CharSequence) string, (CharSequence) packageName, false, 2, (Object) null)) {
            onNotificationAccessGranted();
            return;
        }
        Timber.INSTANCE.d("... OK", new Object[0]);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        MessageDialogKt.createMessageDialog(contextRequireContext, getString(R.string.permission_notifications_pmp3_dialog_title), getString(R.string.permission_notifications_pmp3_dialog_message), (Function0<Unit>) new Function0() { // from class: com.piaggio.bike.base.BaseFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BaseFragment.tryDisplayNotificationAccessMessage$lambda$0(this.f$0);
            }
        }, (Function0<Unit>) new Function0() { // from class: com.piaggio.bike.base.BaseFragment$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BaseFragment.tryDisplayNotificationAccessMessage$lambda$1(this.f$0);
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit tryDisplayNotificationAccessMessage$lambda$0(BaseFragment baseFragment) {
        Intent intent = new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS");
        intent.addFlags(PositionEstimate.Value.GNSS_QUALITY);
        baseFragment.startActivityForResult(intent, baseFragment.NOTIFICATION_LISTENER_SETTINGS_REQUEST_CODE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit tryDisplayNotificationAccessMessage$lambda$1(BaseFragment baseFragment) {
        baseFragment.onNotificationAccessGranted();
        return Unit.INSTANCE;
    }

    @Override // androidx.fragment.app.Fragment
    @Deprecated(message = "Deprecated in Java")
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
    }

    public Function2<Object, Boolean, Unit> createOnValidationFn(final TextInputLayout editText, final String errorMessage) {
        Intrinsics.checkNotNullParameter(editText, "editText");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        return new Function2() { // from class: com.piaggio.bike.base.BaseFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return BaseFragment.createOnValidationFn$lambda$0(errorMessage, editText, obj, ((Boolean) obj2).booleanValue());
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createOnValidationFn$lambda$0(String str, TextInputLayout textInputLayout, Object obj, boolean z) {
        Intrinsics.checkNotNullParameter(obj, "<unused var>");
        if (!z) {
            if (!Intrinsics.areEqual(str, textInputLayout.getError())) {
                textInputLayout.setError(str);
            }
        } else {
            textInputLayout.setError(null);
        }
        return Unit.INSTANCE;
    }
}
