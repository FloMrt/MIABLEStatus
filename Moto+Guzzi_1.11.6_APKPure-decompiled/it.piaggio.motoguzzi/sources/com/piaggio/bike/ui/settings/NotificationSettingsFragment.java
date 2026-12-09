package com.piaggio.bike.ui.settings;

import android.os.Bundle;
import androidx.preference.Preference;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BasePreferenceFragment;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.notification.AppAlertManager;
import com.piaggio.bike.data.vehicle.VehicleModel;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: NotificationSettingsFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"Lcom/piaggio/bike/ui/settings/NotificationSettingsFragment;", "Lcom/piaggio/bike/base/BasePreferenceFragment;", "<init>", "()V", "onCreatePreferences", "", "savedInstanceState", "Landroid/os/Bundle;", "rootKey", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NotificationSettingsFragment extends BasePreferenceFragment {
    @Override // androidx.preference.PreferenceFragmentCompat
    public void onCreatePreferences(Bundle savedInstanceState, String rootKey) {
        Preference preferenceFindPreference;
        Preference preferenceFindPreference2;
        Preference preferenceFindPreference3;
        Preference preferenceFindPreference4;
        Preference preferenceFindPreference5;
        Preference preferenceFindPreference6;
        Preference preferenceFindPreference7;
        setPreferencesFromResource(R.xml.notification_settings_preferences, rootKey);
        VehicleModel associatedVehicleModel = DataManager.INSTANCE.getAssociatedVehicleModel();
        List<AppAlertManager.NotificationType> notificationList = associatedVehicleModel != null ? associatedVehicleModel.getNotificationList() : null;
        if (notificationList == null) {
            getPreferenceScreen().removeAll();
            return;
        }
        if (!notificationList.contains(AppAlertManager.NotificationType.ENGINE_ISSUE) && (preferenceFindPreference7 = findPreference(getString(R.string.KEY_PREF_NOTIFICATION_ENGINE_ISSUE))) != null) {
            preferenceFindPreference7.setVisible(false);
        }
        if (!notificationList.contains(AppAlertManager.NotificationType.BATTERY_ISSUE) && (preferenceFindPreference6 = findPreference(getString(R.string.KEY_PREF_NOTIFICATION_BATTERY_ISSUE))) != null) {
            preferenceFindPreference6.setVisible(false);
        }
        if (!notificationList.contains(AppAlertManager.NotificationType.CHARGE_NOW) && !notificationList.contains(AppAlertManager.NotificationType.CHARGE_LATER) && (preferenceFindPreference5 = findPreference(getString(R.string.KEY_PREF_NOTIFICATION_BATTERY_TIPS))) != null) {
            preferenceFindPreference5.setVisible(false);
        }
        if (!notificationList.contains(AppAlertManager.NotificationType.LOW_FUEL) && (preferenceFindPreference4 = findPreference(getString(R.string.KEY_PREF_NOTIFICATION_LOW_FUEL))) != null) {
            preferenceFindPreference4.setVisible(false);
        }
        if (!notificationList.contains(AppAlertManager.NotificationType.LOW_SOC) && (preferenceFindPreference3 = findPreference(getString(R.string.KEY_PREF_NOTIFICATION_LOW_SOC))) != null) {
            preferenceFindPreference3.setVisible(false);
        }
        if (!notificationList.contains(AppAlertManager.NotificationType.LOW_EXTERNAL_TEMP) && (preferenceFindPreference2 = findPreference(getString(R.string.KEY_PREF_NOTIFICATION_LOW_EXTERNAL_TEMP))) != null) {
            preferenceFindPreference2.setVisible(false);
        }
        if (notificationList.contains(AppAlertManager.NotificationType.SERVICE_CHECK) || (preferenceFindPreference = findPreference(getString(R.string.KEY_PREF_NOTIFICATION_SERVICE_CHECK))) == null) {
            return;
        }
        preferenceFindPreference.setVisible(false);
    }
}
