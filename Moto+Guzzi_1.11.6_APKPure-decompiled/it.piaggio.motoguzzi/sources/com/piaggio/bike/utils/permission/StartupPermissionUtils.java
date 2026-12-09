package com.piaggio.bike.utils.permission;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.onesignal.location.internal.common.LocationConstants;
import com.piaggio.bike.R;
import com.piaggio.bike.ui.commons.dialog.MessageDialogKt;
import com.piaggio.bike.ui.splash.PostNotificationPermissionExplainActivity;
import com.piaggio.bike.ui.splash.SplashActivity;
import com.piaggio.bike.utils.extension.ContextExtensionKt;
import com.piaggio.bike.utils.extension.FlowExtensionKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;
import timber.log.Timber;

/* JADX INFO: compiled from: StartupPermissionUtils.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 .2\u00020\u0001:\u0001.B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\r\u001a\u00020\u000eJ+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u000e\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00140\u00132\u0006\u0010\u0015\u001a\u00020\u0016¢\u0006\u0002\u0010\u0017J\u0016\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0011J\u0010\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\b\u0010\u001d\u001a\u00020\u000eH\u0002J\b\u0010\u001e\u001a\u00020\u000eH\u0002J\b\u0010\u001f\u001a\u00020\u000eH\u0002J\b\u0010 \u001a\u00020\u000eH\u0002J\b\u0010!\u001a\u00020\u000eH\u0002J\b\u0010\"\u001a\u00020\u000eH\u0002J\b\u0010#\u001a\u00020\u000eH\u0002J9\u0010$\u001a\u00020\u000e2\u000e\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00140\u00132\u0006\u0010\u0010\u001a\u00020\u00112\b\b\u0003\u0010%\u001a\u00020\u00112\b\b\u0003\u0010&\u001a\u00020\u0011H\u0002¢\u0006\u0002\u0010'J5\u0010(\u001a\u00020\u000e2\u000e\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00140\u00132\u0006\u0010\u0015\u001a\u00020\u00162\u000e\b\u0002\u0010)\u001a\b\u0012\u0004\u0012\u00020\u000e0*H\u0002¢\u0006\u0002\u0010+J%\u0010,\u001a\u00020\b2\u000e\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00140\u00132\u0006\u0010\u0015\u001a\u00020\u0016H\u0002¢\u0006\u0002\u0010-R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006/"}, d2 = {"Lcom/piaggio/bike/utils/permission/StartupPermissionUtils;", "", "activity", "Lcom/piaggio/bike/ui/splash/SplashActivity;", "<init>", "(Lcom/piaggio/bike/ui/splash/SplashActivity;)V", "_grantPermissionResultFlow", "Lkotlinx/coroutines/channels/Channel;", "", "grantPermissionResultFlow", "Lkotlinx/coroutines/flow/Flow;", "getGrantPermissionResultFlow", "()Lkotlinx/coroutines/flow/Flow;", "checkRequiredPermissions", "", "onRequestPermissionResults", "requestCode", "", "permissions", "", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "onActivityResult", "resultCode", "isRequiredLocationPermissionGranted", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "requestForegroundLocationAndroidTiramisu", "requestBackgroundLocationPermissionAndroidTiramisu", "requestNotificationPermissionAndroidTiramisu", "requestForegroundLocationAndroidR", "requestBackgroundLocationPermissionAndroidR", "requestLocationPermissionAndroidQ", "requestLocationPermissionBelowQ", "requestLocationPermissions", "titleId", "messageId", "([Ljava/lang/String;III)V", "handlePermissionResult", "grantedBlock", "Lkotlin/Function0;", "([Ljava/lang/String;[ILkotlin/jvm/functions/Function0;)V", "isPermissionRequestSuccessfully", "([Ljava/lang/String;[I)Z", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class StartupPermissionUtils {
    private static final int REQUEST_CODE_BACKGROUND_LOCATION_PERMISSION_FROM_R = 31;
    private static final int REQUEST_CODE_BACKGROUND_LOCATION_PERMISSION_FROM_TIRAMISU = 33;
    private static final int REQUEST_CODE_FOREGROUND_LOCATION_PERMISSION_FROM_R = 30;
    private static final int REQUEST_CODE_FOREGROUND_LOCATION_PERMISSION_FROM_TIRAMISU = 32;
    private static final int REQUEST_CODE_LOCATION_PERMISSION_BELLOW_Q = 28;
    private static final int REQUEST_CODE_LOCATION_PERMISSION_Q = 29;
    private static final int REQUEST_CODE_NOTIFICATION_PERMISSION_FROM_TIRAMISU = 33;
    private final Channel<Boolean> _grantPermissionResultFlow;
    private final SplashActivity activity;
    private final Flow<Boolean> grantPermissionResultFlow;

    public StartupPermissionUtils(SplashActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
        Channel<Boolean> channelChannel$default = ChannelKt.Channel$default(1, null, null, 6, null);
        this._grantPermissionResultFlow = channelChannel$default;
        this.grantPermissionResultFlow = FlowKt.receiveAsFlow(channelChannel$default);
    }

    public final Flow<Boolean> getGrantPermissionResultFlow() {
        return this.grantPermissionResultFlow;
    }

    public final void checkRequiredPermissions() {
        if (isRequiredLocationPermissionGranted(this.activity)) {
            FlowExtensionKt.safeOffer(this._grantPermissionResultFlow, true);
            return;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            requestForegroundLocationAndroidTiramisu();
        } else if (Build.VERSION.SDK_INT >= 30) {
            requestForegroundLocationAndroidR();
        } else {
            requestLocationPermissionAndroidQ();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onRequestPermissionResults$lambda$0(StartupPermissionUtils startupPermissionUtils) {
        startupPermissionUtils.requestBackgroundLocationPermissionAndroidR();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onRequestPermissionResults$lambda$1(StartupPermissionUtils startupPermissionUtils) {
        startupPermissionUtils.requestBackgroundLocationPermissionAndroidTiramisu();
        return Unit.INSTANCE;
    }

    public final void onRequestPermissionResults(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        switch (requestCode) {
            case 28:
            case 29:
                handlePermissionResult$default(this, permissions, grantResults, null, 4, null);
                break;
            case 30:
                handlePermissionResult(permissions, grantResults, new Function0() { // from class: com.piaggio.bike.utils.permission.StartupPermissionUtils$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return StartupPermissionUtils.onRequestPermissionResults$lambda$0(this.f$0);
                    }
                });
                break;
            case 31:
                handlePermissionResult$default(this, permissions, grantResults, null, 4, null);
                break;
            case 32:
                handlePermissionResult(permissions, grantResults, new Function0() { // from class: com.piaggio.bike.utils.permission.StartupPermissionUtils$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return StartupPermissionUtils.onRequestPermissionResults$lambda$1(this.f$0);
                    }
                });
                break;
            case 33:
                handlePermissionResult(permissions, grantResults, new Function0() { // from class: com.piaggio.bike.utils.permission.StartupPermissionUtils$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return StartupPermissionUtils.onRequestPermissionResults$lambda$2(this.f$0);
                    }
                });
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onRequestPermissionResults$lambda$2(StartupPermissionUtils startupPermissionUtils) {
        startupPermissionUtils.requestNotificationPermissionAndroidTiramisu();
        return Unit.INSTANCE;
    }

    public final void onActivityResult(int requestCode, int resultCode) {
        if (requestCode != 33) {
            return;
        }
        FlowExtensionKt.safeOffer(this._grantPermissionResultFlow, Boolean.valueOf(resultCode == -1));
    }

    private final boolean isRequiredLocationPermissionGranted(Context context) {
        String[] strArr;
        if (Build.VERSION.SDK_INT >= 33) {
            strArr = new String[]{LocationConstants.ANDROID_FINE_LOCATION_PERMISSION_STRING, LocationConstants.ANDROID_COARSE_LOCATION_PERMISSION_STRING, LocationConstants.ANDROID_BACKGROUND_LOCATION_PERMISSION_STRING, "android.permission.POST_NOTIFICATIONS"};
        } else if (Build.VERSION.SDK_INT >= 30) {
            strArr = new String[]{LocationConstants.ANDROID_FINE_LOCATION_PERMISSION_STRING, LocationConstants.ANDROID_COARSE_LOCATION_PERMISSION_STRING, LocationConstants.ANDROID_BACKGROUND_LOCATION_PERMISSION_STRING};
        } else {
            strArr = new String[]{LocationConstants.ANDROID_FINE_LOCATION_PERMISSION_STRING, LocationConstants.ANDROID_COARSE_LOCATION_PERMISSION_STRING, LocationConstants.ANDROID_BACKGROUND_LOCATION_PERMISSION_STRING};
        }
        return ContextExtensionKt.isPermissionGranted(context, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    private final void requestForegroundLocationAndroidTiramisu() {
        Timber.INSTANCE.d("Request foreground location permission Tiramisu", new Object[0]);
        String[] strArr = {LocationConstants.ANDROID_COARSE_LOCATION_PERMISSION_STRING, LocationConstants.ANDROID_FINE_LOCATION_PERMISSION_STRING};
        if (ContextExtensionKt.isPermissionGranted(this.activity, (String[]) Arrays.copyOf(strArr, 2))) {
            requestBackgroundLocationPermissionAndroidTiramisu();
        } else {
            requestLocationPermissions$default(this, strArr, 32, 0, 0, 12, null);
        }
    }

    private final void requestBackgroundLocationPermissionAndroidTiramisu() {
        Timber.INSTANCE.d("Request background location permission Tiramisu", new Object[0]);
        String[] strArr = {LocationConstants.ANDROID_BACKGROUND_LOCATION_PERMISSION_STRING};
        if (ContextExtensionKt.isPermissionGranted(this.activity, (String[]) Arrays.copyOf(strArr, 1))) {
            requestNotificationPermissionAndroidTiramisu();
        } else {
            requestLocationPermissions(strArr, 33, R.string.permission_background_location_explain_dialog_title, R.string.permission_background_location_explain_dialog_message);
        }
    }

    private final void requestNotificationPermissionAndroidTiramisu() {
        Timber.INSTANCE.d("Request post notification permission Tiramisu", new Object[0]);
        if (ContextExtensionKt.isPermissionGranted(this.activity, (String[]) Arrays.copyOf(new String[]{"android.permission.POST_NOTIFICATIONS"}, 1))) {
            FlowExtensionKt.safeOffer(this._grantPermissionResultFlow, true);
        } else {
            this.activity.startActivityForResult(new Intent(this.activity, (Class<?>) PostNotificationPermissionExplainActivity.class), 33);
        }
    }

    private final void requestForegroundLocationAndroidR() {
        Timber.INSTANCE.d("Request foreground location permission from R", new Object[0]);
        String[] strArr = {LocationConstants.ANDROID_COARSE_LOCATION_PERMISSION_STRING, LocationConstants.ANDROID_FINE_LOCATION_PERMISSION_STRING};
        if (ContextExtensionKt.isPermissionGranted(this.activity, (String[]) Arrays.copyOf(strArr, 2))) {
            requestBackgroundLocationPermissionAndroidR();
        } else {
            requestLocationPermissions$default(this, strArr, 30, 0, 0, 12, null);
        }
    }

    private final void requestBackgroundLocationPermissionAndroidR() {
        Timber.INSTANCE.d("Request background location permission from R", new Object[0]);
        String[] strArr = {LocationConstants.ANDROID_BACKGROUND_LOCATION_PERMISSION_STRING};
        if (ContextExtensionKt.isPermissionGranted(this.activity, (String[]) Arrays.copyOf(strArr, 1))) {
            FlowExtensionKt.safeOffer(this._grantPermissionResultFlow, true);
        } else {
            requestLocationPermissions(strArr, 31, R.string.permission_background_location_explain_dialog_title, R.string.permission_background_location_explain_dialog_message);
        }
    }

    private final void requestLocationPermissionAndroidQ() {
        Timber.INSTANCE.d("Request location permission Q", new Object[0]);
        requestLocationPermissions$default(this, new String[]{LocationConstants.ANDROID_COARSE_LOCATION_PERMISSION_STRING, LocationConstants.ANDROID_FINE_LOCATION_PERMISSION_STRING, LocationConstants.ANDROID_BACKGROUND_LOCATION_PERMISSION_STRING}, 29, 0, 0, 12, null);
    }

    private final void requestLocationPermissionBelowQ() {
        Timber.INSTANCE.d("Request location permission below Q", new Object[0]);
        requestLocationPermissions$default(this, new String[]{LocationConstants.ANDROID_COARSE_LOCATION_PERMISSION_STRING, LocationConstants.ANDROID_FINE_LOCATION_PERMISSION_STRING}, 28, 0, 0, 12, null);
    }

    static /* synthetic */ void requestLocationPermissions$default(StartupPermissionUtils startupPermissionUtils, String[] strArr, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i2 = R.string.permission_location_explain_dialog_title;
        }
        if ((i4 & 8) != 0) {
            i3 = R.string.permission_location_explain_dialog_message;
        }
        startupPermissionUtils.requestLocationPermissions(strArr, i, i2, i3);
    }

    private final void requestLocationPermissions(final String[] permissions, final int requestCode, int titleId, int messageId) {
        String string = this.activity.getString(titleId);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = this.activity.getString(messageId);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        MessageDialogKt.createMessageDialog(this.activity, string, string2, (Function0<Unit>) new Function0() { // from class: com.piaggio.bike.utils.permission.StartupPermissionUtils$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StartupPermissionUtils.requestLocationPermissions$lambda$0(this.f$0, permissions, requestCode);
            }
        }, (Function0<Unit>) new Function0() { // from class: com.piaggio.bike.utils.permission.StartupPermissionUtils$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StartupPermissionUtils.requestLocationPermissions$lambda$1(this.f$0);
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit requestLocationPermissions$lambda$0(StartupPermissionUtils startupPermissionUtils, String[] strArr, int i) {
        startupPermissionUtils.activity.requestPermissions(strArr, i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit requestLocationPermissions$lambda$1(StartupPermissionUtils startupPermissionUtils) {
        FlowExtensionKt.safeOffer(startupPermissionUtils._grantPermissionResultFlow, false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void handlePermissionResult$default(final StartupPermissionUtils startupPermissionUtils, String[] strArr, int[] iArr, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            function0 = new Function0() { // from class: com.piaggio.bike.utils.permission.StartupPermissionUtils$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return StartupPermissionUtils.handlePermissionResult$lambda$0(this.f$0);
                }
            };
        }
        startupPermissionUtils.handlePermissionResult(strArr, iArr, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handlePermissionResult$lambda$0(StartupPermissionUtils startupPermissionUtils) {
        FlowExtensionKt.safeOffer(startupPermissionUtils._grantPermissionResultFlow, true);
        return Unit.INSTANCE;
    }

    private final void handlePermissionResult(String[] permissions, int[] grantResults, Function0<Unit> grantedBlock) {
        if (isPermissionRequestSuccessfully(permissions, grantResults)) {
            grantedBlock.invoke();
        } else {
            FlowExtensionKt.safeOffer(this._grantPermissionResultFlow, false);
        }
    }

    private final boolean isPermissionRequestSuccessfully(String[] permissions, int[] grantResults) {
        if (!(permissions.length == 0)) {
            for (int i : grantResults) {
                if (i == 0) {
                }
            }
            return true;
        }
        return false;
    }
}
