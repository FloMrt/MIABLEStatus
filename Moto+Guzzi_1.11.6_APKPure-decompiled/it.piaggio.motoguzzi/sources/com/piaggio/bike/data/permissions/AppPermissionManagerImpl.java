package com.piaggio.bike.data.permissions;

import android.app.Activity;
import android.content.Context;
import android.os.PowerManager;
import androidx.activity.result.ActivityResultLauncher;
import androidx.core.content.ContextCompat;
import com.onesignal.location.internal.common.LocationConstants;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.vehicle.IVehicleModel;
import com.piaggio.bike.data.vehicle.VehicleModel;
import dagger.hilt.android.qualifiers.ApplicationContext;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: AppPermissionManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0012\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013H\u0016J4\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013H\u0016J\b\u0010\u001c\u001a\u00020\u000bH\u0016J\b\u0010*\u001a\u00020\u000bH\u0016J!\u0010+\u001a\u00020\u000b2\u0012\u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u001e0\u001eH\u0002¢\u0006\u0002\u0010-J\b\u0010.\u001a\u00020\u000bH\u0002J\u0010\u0010/\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\tH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u00020\u000bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0016\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\t0\u001eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001fR\u0016\u0010 \u001a\b\u0012\u0004\u0012\u00020\t0\u001eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001fR\u0016\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0\u001eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001fR\u0016\u0010\"\u001a\b\u0012\u0004\u0012\u00020\t0\u001eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001fR\u0016\u0010#\u001a\b\u0012\u0004\u0012\u00020\t0\u001eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001fR\u0016\u0010$\u001a\b\u0012\u0004\u0012\u00020\t0\u001eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001fR\u0016\u0010%\u001a\b\u0012\u0004\u0012\u00020\t0\u001eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001fR\u001c\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u001e0\u001eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010'R\u001c\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u001e0\u001eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010'R\u001c\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u001e0\u001eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010'¨\u00060"}, d2 = {"Lcom/piaggio/bike/data/permissions/AppPermissionManagerImpl;", "Lcom/piaggio/bike/data/permissions/AppPermissionManager;", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "TAG", "", "needRequestPermissionAfterBikeRegister", "", "getNeedRequestPermissionAfterBikeRegister", "()Z", "setNeedRequestPermissionAfterBikeRegister", "(Z)V", "requestBikePermissionIfNeeded", "", "callback", "Lkotlin/Function0;", "requestPermission", "activity", "Landroid/app/Activity;", "launcher", "Landroidx/activity/result/ActivityResultLauncher;", "permission", "Lcom/piaggio/bike/data/permissions/PermissionType;", "onGranted", "locationPermissionIsGranted", "locationPermissionsGroup", "", "[Ljava/lang/String;", "locationPermissionGroupApi29", "backgroundLocationPermissionGroup", "postNotificationLocationPermissionGroup", "callLogsPermissionsGroup", "callPhonePermissionsGroup", "contactsPermissionsGroup", "allPMP3PermissionGroups", "[[Ljava/lang/String;", "allPMP2PermissionGroups", "allSosPermissionGroups", "areAllPermissionsGranted", "arePermissionsGranted", "permissionGroup", "([[Ljava/lang/String;)Z", "isBatteryOptimizationWhitelisted", "isPermissionGranted", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AppPermissionManagerImpl implements AppPermissionManager {
    private final String TAG;
    private final String[][] allPMP2PermissionGroups;
    private final String[][] allPMP3PermissionGroups;
    private final String[][] allSosPermissionGroups;
    private final String[] backgroundLocationPermissionGroup;
    private final String[] callLogsPermissionsGroup;
    private final String[] callPhonePermissionsGroup;
    private final String[] contactsPermissionsGroup;
    private final Context context;
    private final String[] locationPermissionGroupApi29;
    private final String[] locationPermissionsGroup;
    private boolean needRequestPermissionAfterBikeRegister;
    private final String[] postNotificationLocationPermissionGroup;

    @Inject
    public AppPermissionManagerImpl(@ApplicationContext Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.TAG = Reflection.getOrCreateKotlinClass(AppPermissionManager.class).getSimpleName();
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
    }

    public final Context getContext() {
        return this.context;
    }

    @Override // com.piaggio.bike.data.permissions.AppPermissionManager
    public boolean getNeedRequestPermissionAfterBikeRegister() {
        return this.needRequestPermissionAfterBikeRegister;
    }

    @Override // com.piaggio.bike.data.permissions.AppPermissionManager
    public void setNeedRequestPermissionAfterBikeRegister(boolean z) {
        this.needRequestPermissionAfterBikeRegister = z;
    }

    @Override // com.piaggio.bike.data.permissions.AppPermissionManager
    public void requestBikePermissionIfNeeded(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if ((DataManager.INSTANCE.getAppStatus().isVehicleAssociatedState() || DataManager.INSTANCE.getAppStatus().isVehicleConnectedState()) && getNeedRequestPermissionAfterBikeRegister()) {
            setNeedRequestPermissionAfterBikeRegister(false);
            callback.invoke();
        }
    }

    @Override // com.piaggio.bike.data.permissions.AppPermissionManager
    public void requestPermission(Activity activity, ActivityResultLauncher<String> launcher, PermissionType permission, Function0<Unit> onGranted) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        Intrinsics.checkNotNullParameter(permission, "permission");
        Intrinsics.checkNotNullParameter(onGranted, "onGranted");
        if (ContextCompat.checkSelfPermission(this.context, permission.getValue()) == 0) {
            onGranted.invoke();
        } else {
            launcher.launch(permission.getValue());
        }
    }

    @Override // com.piaggio.bike.data.permissions.AppPermissionManager
    public boolean locationPermissionIsGranted() {
        for (String str : new String[]{LocationConstants.ANDROID_COARSE_LOCATION_PERMISSION_STRING, LocationConstants.ANDROID_FINE_LOCATION_PERMISSION_STRING, LocationConstants.ANDROID_BACKGROUND_LOCATION_PERMISSION_STRING}) {
            if (ContextCompat.checkSelfPermission(this.context, str) != 0) {
                return false;
            }
        }
        return true;
    }

    @Override // com.piaggio.bike.data.permissions.AppPermissionManager
    public boolean areAllPermissionsGranted() {
        VehicleModel associatedVehicleModel = DataManager.INSTANCE.getAssociatedVehicleModel();
        IVehicleModel.DashboardModel dashboardModel = associatedVehicleModel != null ? associatedVehicleModel.getDashboardModel() : null;
        if (!isBatteryOptimizationWhitelisted() || !isPermissionGranted("android.permission.BLUETOOTH_CONNECT")) {
            return false;
        }
        if (dashboardModel == null && arePermissionsGranted(this.allSosPermissionGroups)) {
            return true;
        }
        if (dashboardModel == IVehicleModel.DashboardModel.PMP3 && arePermissionsGranted(this.allPMP3PermissionGroups)) {
            return true;
        }
        if (dashboardModel == IVehicleModel.DashboardModel.PMP2 && arePermissionsGranted(this.allPMP2PermissionGroups)) {
            return true;
        }
        return dashboardModel == IVehicleModel.DashboardModel.PMP4 && arePermissionsGranted(this.allPMP2PermissionGroups);
    }

    private final boolean arePermissionsGranted(String[][] permissionGroup) {
        for (String[] strArr : permissionGroup) {
            for (String str : strArr) {
                if (ContextCompat.checkSelfPermission(this.context, str) != 0) {
                    return false;
                }
            }
        }
        return true;
    }

    private final boolean isBatteryOptimizationWhitelisted() {
        Object systemService = this.context.getSystemService("power");
        PowerManager powerManager = systemService instanceof PowerManager ? (PowerManager) systemService : null;
        String packageName = this.context.getPackageName();
        if (powerManager != null) {
            return powerManager.isIgnoringBatteryOptimizations(packageName);
        }
        return false;
    }

    private final boolean isPermissionGranted(String permission) {
        return ContextCompat.checkSelfPermission(this.context, permission) == 0;
    }
}
