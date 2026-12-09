package com.piaggio.bike.ui.settings;

import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.preference.Preference;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BasePreferenceFragment;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.vehicle.VehicleModel;
import com.piaggio.bike.utils.extension.ActivityExtensionKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UserSettingsFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u001a\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\tH\u0016J\b\u0010\u000e\u001a\u00020\u0005H\u0002J\b\u0010\u000f\u001a\u00020\u0005H\u0002J\b\u0010\u0010\u001a\u00020\u0005H\u0002¨\u0006\u0011"}, d2 = {"Lcom/piaggio/bike/ui/settings/UserSettingsFragment;", "Lcom/piaggio/bike/base/BasePreferenceFragment;", "<init>", "()V", "onCreatePreferences", "", "savedInstanceState", "Landroid/os/Bundle;", "rootKey", "", "onSharedPreferenceChanged", "sharedPreferences", "Landroid/content/SharedPreferences;", SDKConstants.PARAM_KEY, "navigateToSecureDrivingScreen", "navigateToStartStopNaviScreen", "navigateToTripRecordingScreen", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UserSettingsFragment extends BasePreferenceFragment {
    @Override // androidx.preference.PreferenceFragmentCompat
    public void onCreatePreferences(Bundle savedInstanceState, String rootKey) {
        setPreferencesFromResource(R.xml.user_settings_preferences, rootKey);
        Preference preferenceFindPreference = findPreference(getString(R.string.KEY_PREF_SECURE_DRIVING));
        if (preferenceFindPreference != null) {
            preferenceFindPreference.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: com.piaggio.bike.ui.settings.UserSettingsFragment$$ExternalSyntheticLambda0
                @Override // androidx.preference.Preference.OnPreferenceClickListener
                public final boolean onPreferenceClick(Preference preference) {
                    return UserSettingsFragment.onCreatePreferences$lambda$0(this.f$0, preference);
                }
            });
        }
        Preference preferenceFindPreference2 = findPreference(getString(R.string.KEY_PREF_TRIP_RECORDING));
        if (preferenceFindPreference2 != null) {
            preferenceFindPreference2.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: com.piaggio.bike.ui.settings.UserSettingsFragment$$ExternalSyntheticLambda1
                @Override // androidx.preference.Preference.OnPreferenceClickListener
                public final boolean onPreferenceClick(Preference preference) {
                    return UserSettingsFragment.onCreatePreferences$lambda$1(this.f$0, preference);
                }
            });
        }
        VehicleModel associatedVehicleModel = DataManager.INSTANCE.getAssociatedVehicleModel();
        if (associatedVehicleModel != null) {
            boolean zDataUnitsFromAppSettings = associatedVehicleModel.dataUnitsFromAppSettings();
            Preference preferenceFindPreference3 = findPreference(getString(R.string.KEY_PREF_DISTANCE_UNIT));
            if (preferenceFindPreference3 != null) {
                preferenceFindPreference3.setVisible(zDataUnitsFromAppSettings);
            }
            Preference preferenceFindPreference4 = findPreference(getString(R.string.KEY_PREF_TEMPERATURE_UNIT));
            if (preferenceFindPreference4 != null) {
                preferenceFindPreference4.setVisible(zDataUnitsFromAppSettings);
            }
        }
        Preference preferenceFindPreference5 = findPreference(getString(R.string.KEY_PREF_CLOCK_SYNC));
        boolean z = false;
        if (preferenceFindPreference5 != null) {
            VehicleModel associatedVehicleModel2 = DataManager.INSTANCE.getAssociatedVehicleModel();
            preferenceFindPreference5.setVisible(associatedVehicleModel2 != null ? associatedVehicleModel2.enableClockSync() : false);
        }
        Preference preferenceFindPreference6 = findPreference(getString(R.string.KEY_PREF_FOLLOW_ME));
        if (preferenceFindPreference6 != null) {
            VehicleModel associatedVehicleModel3 = DataManager.INSTANCE.getAssociatedVehicleModel();
            preferenceFindPreference6.setVisible(associatedVehicleModel3 != null ? associatedVehicleModel3.enableFollowMe() : false);
        }
        Preference preferenceFindPreference7 = findPreference(getString(R.string.KEY_PREF_START_STOP_NAVI));
        if (preferenceFindPreference7 != null) {
            VehicleModel associatedVehicleModel4 = DataManager.INSTANCE.getAssociatedVehicleModel();
            if (associatedVehicleModel4 != null && associatedVehicleModel4.getSupportHandlebarNavi()) {
                z = true;
            }
            preferenceFindPreference7.setVisible(z);
            preferenceFindPreference7.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: com.piaggio.bike.ui.settings.UserSettingsFragment$$ExternalSyntheticLambda2
                @Override // androidx.preference.Preference.OnPreferenceClickListener
                public final boolean onPreferenceClick(Preference preference) {
                    return UserSettingsFragment.onCreatePreferences$lambda$3$0(this.f$0, preference);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onCreatePreferences$lambda$0(UserSettingsFragment userSettingsFragment, Preference it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        userSettingsFragment.navigateToSecureDrivingScreen();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onCreatePreferences$lambda$1(UserSettingsFragment userSettingsFragment, Preference it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        userSettingsFragment.navigateToTripRecordingScreen();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onCreatePreferences$lambda$3$0(UserSettingsFragment userSettingsFragment, Preference it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        userSettingsFragment.navigateToStartStopNaviScreen();
        return true;
    }

    @Override // com.piaggio.bike.base.BasePreferenceFragment, android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String key) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        if (Intrinsics.areEqual(key, getString(R.string.KEY_PREF_CLOCK_SYNC)) && sharedPreferences.getBoolean(getString(R.string.KEY_PREF_CLOCK_SYNC), false)) {
            DataManager.INSTANCE.setClockSyncComplete(false);
        }
        super.onSharedPreferenceChanged(sharedPreferences, key);
    }

    private final void navigateToSecureDrivingScreen() {
        FragmentActivity activity = getActivity();
        AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
        if (appCompatActivity != null) {
            ActivityExtensionKt.replaceFragmentWithAnimation$default(appCompatActivity, R.id.container, new SecureDrivingPreferenceFragment(), null, true, 4, null);
        }
    }

    private final void navigateToStartStopNaviScreen() {
        FragmentActivity activity = getActivity();
        AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
        if (appCompatActivity != null) {
            ActivityExtensionKt.replaceFragmentWithAnimation$default(appCompatActivity, R.id.container, new StartStopNaviPreferenceFragment(), null, true, 4, null);
        }
    }

    private final void navigateToTripRecordingScreen() {
        FragmentActivity activity = getActivity();
        AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
        if (appCompatActivity != null) {
            ActivityExtensionKt.replaceFragmentWithAnimation$default(appCompatActivity, R.id.container, new TripRecordPreferenceFragment(), null, true, 4, null);
        }
    }
}
