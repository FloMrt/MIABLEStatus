package com.piaggio.bike.data.permissions;

import android.app.Activity;
import androidx.activity.result.ActivityResultLauncher;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: AppPermissionManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0016\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000bH&J4\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\u000bH&J\b\u0010\u0015\u001a\u00020\u0003H&J\b\u0010\u0016\u001a\u00020\u0003H&R\u0018\u0010\u0002\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006\u0017À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/data/permissions/AppPermissionManager;", "", "needRequestPermissionAfterBikeRegister", "", "getNeedRequestPermissionAfterBikeRegister", "()Z", "setNeedRequestPermissionAfterBikeRegister", "(Z)V", "requestBikePermissionIfNeeded", "", "callback", "Lkotlin/Function0;", "requestPermission", "activity", "Landroid/app/Activity;", "launcher", "Landroidx/activity/result/ActivityResultLauncher;", "", "permission", "Lcom/piaggio/bike/data/permissions/PermissionType;", "onGranted", "locationPermissionIsGranted", "areAllPermissionsGranted", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface AppPermissionManager {
    boolean areAllPermissionsGranted();

    boolean getNeedRequestPermissionAfterBikeRegister();

    boolean locationPermissionIsGranted();

    void requestBikePermissionIfNeeded(Function0<Unit> callback);

    void requestPermission(Activity activity, ActivityResultLauncher<String> launcher, PermissionType permission, Function0<Unit> onGranted);

    void setNeedRequestPermissionAfterBikeRegister(boolean z);
}
