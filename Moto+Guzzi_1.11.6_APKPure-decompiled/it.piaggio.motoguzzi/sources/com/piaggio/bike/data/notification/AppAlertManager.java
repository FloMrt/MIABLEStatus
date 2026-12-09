package com.piaggio.bike.data.notification;

import android.app.Dialog;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import android.view.ViewGroup;
import com.piaggio.bike.R;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.preferences.PersistentPreferences;
import com.piaggio.bike.ui.commons.DialogSettings;
import com.piaggio.bike.ui.commons.DialogsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppAlertManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0010B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0018\u0010\r\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/piaggio/bike/data/notification/AppAlertManager;", "", "<init>", "()V", "ALERT_AUTOHIDE_DELAY", "", "ALERT_SERVICE_AUTOHIDE_DELAY", "scheduleAlert", "", "rootView", "Landroid/view/ViewGroup;", "type", "Lcom/piaggio/bike/data/notification/AppAlertManager$NotificationType;", "showAlert", "isMainLooperAlive", "", "NotificationType", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AppAlertManager {
    private static final long ALERT_AUTOHIDE_DELAY = 3000;
    private static final long ALERT_SERVICE_AUTOHIDE_DELAY = 30000;
    public static final AppAlertManager INSTANCE = new AppAlertManager();

    /* JADX INFO: compiled from: AppAlertManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/piaggio/bike/data/notification/AppAlertManager$NotificationType;", "", "<init>", "(Ljava/lang/String;I)V", "BATTERY_ISSUE", "ENGINE_ISSUE", "SERVICE_CHECK", "CHARGE_NOW", "CHARGE_LATER", "LOW_SOC", "LOW_FUEL", "LOW_EXTERNAL_TEMP", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum NotificationType {
        BATTERY_ISSUE,
        ENGINE_ISSUE,
        SERVICE_CHECK,
        CHARGE_NOW,
        CHARGE_LATER,
        LOW_SOC,
        LOW_FUEL,
        LOW_EXTERNAL_TEMP;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<NotificationType> getEntries() {
            return $ENTRIES;
        }
    }

    private AppAlertManager() {
    }

    public final void scheduleAlert(final ViewGroup rootView, final NotificationType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.piaggio.bike.data.notification.AppAlertManager$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                AppAlertManager.scheduleAlert$lambda$0(rootView, type);
            }
        }, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scheduleAlert$lambda$0(ViewGroup viewGroup, NotificationType notificationType) {
        AppAlertManager appAlertManager = INSTANCE;
        if (!appAlertManager.isMainLooperAlive() || viewGroup == null) {
            return;
        }
        appAlertManager.showAlert(viewGroup, notificationType);
    }

    private final void showAlert(ViewGroup rootView, NotificationType type) {
        Dialog dialogCreateCustomDialog;
        Resources resources = rootView.getResources();
        NotificationType notificationType = NotificationType.BATTERY_ISSUE;
        Long lValueOf = Long.valueOf(ALERT_AUTOHIDE_DELAY);
        if (type == notificationType && PersistentPreferences.INSTANCE.getNotificationBatteryIssueEnabled()) {
            DialogSettings dialogSettings = new DialogSettings();
            dialogSettings.setType(DialogSettings.Type.ERROR);
            String string = resources.getString(R.string.vehicle_notification_battery_issue_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            dialogSettings.setTitle(string);
            String string2 = resources.getString(R.string.vehicle_notification_battery_issue_desc);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            dialogSettings.setMessage(string2);
            String string3 = resources.getString(R.string.common_ok);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            dialogSettings.setPositiveButtonLabel(string3);
            dialogSettings.setAutoHideAfterDelay(lValueOf);
            dialogCreateCustomDialog = DialogsKt.createCustomDialog(rootView, dialogSettings);
        } else if (type == NotificationType.ENGINE_ISSUE && PersistentPreferences.INSTANCE.getNotificationEngineIssueEnabled()) {
            DialogSettings dialogSettings2 = new DialogSettings();
            dialogSettings2.setType(DialogSettings.Type.ERROR);
            String string4 = resources.getString(R.string.vehicle_notification_engine_issue_title);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            dialogSettings2.setTitle(string4);
            String string5 = resources.getString(R.string.vehicle_notification_engine_issue_desc);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            dialogSettings2.setMessage(string5);
            String string6 = resources.getString(R.string.common_ok);
            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
            dialogSettings2.setPositiveButtonLabel(string6);
            dialogSettings2.setAutoHideAfterDelay(lValueOf);
            dialogCreateCustomDialog = DialogsKt.createCustomDialog(rootView, dialogSettings2);
        } else if (type == NotificationType.SERVICE_CHECK && PersistentPreferences.INSTANCE.getNotificationServiceCheckEnabled()) {
            DialogSettings dialogSettings3 = new DialogSettings();
            dialogSettings3.setType(DialogSettings.Type.INFO);
            String string7 = resources.getString(R.string.vehicle_notification_service_check_title);
            Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
            dialogSettings3.setTitle(string7);
            String string8 = resources.getString(R.string.vehicle_notification_service_check_desc);
            Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
            dialogSettings3.setMessage(string8);
            dialogSettings3.setPositiveButtonCallback(new Function0() { // from class: com.piaggio.bike.data.notification.AppAlertManager$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AppAlertManager.showAlert$lambda$2$0();
                }
            });
            String string9 = resources.getString(R.string.yes);
            Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
            dialogSettings3.setPositiveButtonLabel(string9);
            dialogSettings3.setNegativeButtonLabel(resources.getString(R.string.no));
            dialogSettings3.setAutoHideAfterDelay(30000L);
            dialogCreateCustomDialog = DialogsKt.createCustomDialog(rootView, dialogSettings3);
        } else if (type == NotificationType.CHARGE_NOW && PersistentPreferences.INSTANCE.getNotificationBatteryTipsEnabled()) {
            DialogSettings dialogSettings4 = new DialogSettings();
            dialogSettings4.setType(DialogSettings.Type.ERROR);
            String string10 = resources.getString(R.string.vehicle_notification_charge_now_title);
            Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
            dialogSettings4.setTitle(string10);
            String string11 = resources.getString(R.string.vehicle_notification_charge_now_desc);
            Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
            dialogSettings4.setMessage(string11);
            String string12 = resources.getString(R.string.common_ok);
            Intrinsics.checkNotNullExpressionValue(string12, "getString(...)");
            dialogSettings4.setPositiveButtonLabel(string12);
            dialogSettings4.setAutoHideAfterDelay(lValueOf);
            dialogCreateCustomDialog = DialogsKt.createCustomDialog(rootView, dialogSettings4);
        } else if (type == NotificationType.CHARGE_LATER && PersistentPreferences.INSTANCE.getNotificationBatteryTipsEnabled()) {
            DialogSettings dialogSettings5 = new DialogSettings();
            dialogSettings5.setType(DialogSettings.Type.ERROR);
            String string13 = resources.getString(R.string.vehicle_notification_charge_later_title);
            Intrinsics.checkNotNullExpressionValue(string13, "getString(...)");
            dialogSettings5.setTitle(string13);
            String string14 = resources.getString(R.string.vehicle_notification_charge_later_desc);
            Intrinsics.checkNotNullExpressionValue(string14, "getString(...)");
            dialogSettings5.setMessage(string14);
            String string15 = resources.getString(R.string.common_ok);
            Intrinsics.checkNotNullExpressionValue(string15, "getString(...)");
            dialogSettings5.setPositiveButtonLabel(string15);
            dialogSettings5.setAutoHideAfterDelay(lValueOf);
            dialogCreateCustomDialog = DialogsKt.createCustomDialog(rootView, dialogSettings5);
        } else if (type == NotificationType.LOW_SOC && PersistentPreferences.INSTANCE.getNotificationLowSocEnabled()) {
            DialogSettings dialogSettings6 = new DialogSettings();
            dialogSettings6.setType(DialogSettings.Type.WARNING);
            String string16 = resources.getString(R.string.vehicle_notification_low_soc_title);
            Intrinsics.checkNotNullExpressionValue(string16, "getString(...)");
            dialogSettings6.setTitle(string16);
            String string17 = resources.getString(R.string.vehicle_notification_low_soc_desc);
            Intrinsics.checkNotNullExpressionValue(string17, "getString(...)");
            dialogSettings6.setMessage(string17);
            String string18 = resources.getString(R.string.common_ok);
            Intrinsics.checkNotNullExpressionValue(string18, "getString(...)");
            dialogSettings6.setPositiveButtonLabel(string18);
            dialogSettings6.setAutoHideAfterDelay(lValueOf);
            dialogCreateCustomDialog = DialogsKt.createCustomDialog(rootView, dialogSettings6);
        } else if (type == NotificationType.LOW_FUEL && PersistentPreferences.INSTANCE.getNotificationLowFuelEnabled()) {
            DialogSettings dialogSettings7 = new DialogSettings();
            dialogSettings7.setType(DialogSettings.Type.WARNING);
            String string19 = resources.getString(R.string.vehicle_notification_low_fuel_title);
            Intrinsics.checkNotNullExpressionValue(string19, "getString(...)");
            dialogSettings7.setTitle(string19);
            String string20 = resources.getString(R.string.vehicle_notification_low_fuel_desc);
            Intrinsics.checkNotNullExpressionValue(string20, "getString(...)");
            dialogSettings7.setMessage(string20);
            String string21 = resources.getString(R.string.common_ok);
            Intrinsics.checkNotNullExpressionValue(string21, "getString(...)");
            dialogSettings7.setPositiveButtonLabel(string21);
            dialogSettings7.setAutoHideAfterDelay(lValueOf);
            dialogCreateCustomDialog = DialogsKt.createCustomDialog(rootView, dialogSettings7);
        } else if (type == NotificationType.LOW_EXTERNAL_TEMP && PersistentPreferences.INSTANCE.getNotificationLowExternalTempEnabled()) {
            DialogSettings dialogSettings8 = new DialogSettings();
            dialogSettings8.setType(DialogSettings.Type.WARNING);
            String string22 = resources.getString(R.string.vehicle_notification_low_external_temperature_title);
            Intrinsics.checkNotNullExpressionValue(string22, "getString(...)");
            dialogSettings8.setTitle(string22);
            String string23 = resources.getString(R.string.vehicle_notification_low_external_temperature_desc);
            Intrinsics.checkNotNullExpressionValue(string23, "getString(...)");
            dialogSettings8.setMessage(string23);
            String string24 = resources.getString(R.string.common_ok);
            Intrinsics.checkNotNullExpressionValue(string24, "getString(...)");
            dialogSettings8.setPositiveButtonLabel(string24);
            dialogSettings8.setAutoHideAfterDelay(lValueOf);
            dialogCreateCustomDialog = DialogsKt.createCustomDialog(rootView, dialogSettings8);
        } else {
            dialogCreateCustomDialog = null;
        }
        if (dialogCreateCustomDialog != null) {
            dialogCreateCustomDialog.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showAlert$lambda$2$0() {
        DataManager.setVehicleLastService$default(DataManager.INSTANCE, null, 1, null);
        return Unit.INSTANCE;
    }

    private final boolean isMainLooperAlive() {
        return (Looper.getMainLooper() == null || !Looper.getMainLooper().getThread().isAlive() || Looper.getMainLooper().getQueue().isIdle()) ? false : true;
    }
}
