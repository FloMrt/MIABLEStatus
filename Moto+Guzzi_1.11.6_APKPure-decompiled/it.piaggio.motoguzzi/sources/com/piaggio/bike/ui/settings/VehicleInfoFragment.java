package com.piaggio.bike.ui.settings;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;
import androidx.preference.EditTextPreference;
import androidx.preference.Preference;
import androidx.preference.PreferenceCategory;
import com.piaggio.bike.R;
import com.piaggio.bike.connection.event.VehicleInfoEvent;
import com.piaggio.bike.connection.pmp4.PMP4Command;
import com.piaggio.bike.connection.pmp4.PMP4Error;
import com.piaggio.bike.connection.pmp4.PMP4Manager;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.permissions.AppPermissionManager;
import com.piaggio.bike.data.preferences.PersistentPreferences;
import com.piaggio.bike.data.vehicle.VehicleModel;
import com.piaggio.bike.database.entities.Vehicle;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import dagger.hilt.android.AndroidEntryPoint;
import java.io.InputStream;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.ByteStreamsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import org.greenrobot.eventbus.EventBus;
import timber.log.Timber;

/* JADX INFO: compiled from: VehicleInfoFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0010"}, d2 = {"Lcom/piaggio/bike/ui/settings/VehicleInfoFragment;", "Lcom/piaggio/bike/base/BasePreferenceFragment;", "<init>", "()V", "appPermissionManager", "Lcom/piaggio/bike/data/permissions/AppPermissionManager;", "getAppPermissionManager", "()Lcom/piaggio/bike/data/permissions/AppPermissionManager;", "setAppPermissionManager", "(Lcom/piaggio/bike/data/permissions/AppPermissionManager;)V", "onCreatePreferences", "", "savedInstanceState", "Landroid/os/Bundle;", "rootKey", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class VehicleInfoFragment extends Hilt_VehicleInfoFragment {

    @Inject
    public AppPermissionManager appPermissionManager;

    public final AppPermissionManager getAppPermissionManager() {
        AppPermissionManager appPermissionManager = this.appPermissionManager;
        if (appPermissionManager != null) {
            return appPermissionManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appPermissionManager");
        return null;
    }

    public final void setAppPermissionManager(AppPermissionManager appPermissionManager) {
        Intrinsics.checkNotNullParameter(appPermissionManager, "<set-?>");
        this.appPermissionManager = appPermissionManager;
    }

    @Override // androidx.preference.PreferenceFragmentCompat
    public void onCreatePreferences(Bundle savedInstanceState, String rootKey) {
        setPreferencesFromResource(R.xml.settings_vehicle_info, rootKey);
        PreferenceCategory preferenceCategory = (PreferenceCategory) findPreference(getString(R.string.KEY_PREF_VEHICLE_INFO_TITLE));
        if (getAppPermissionManager().areAllPermissionsGranted()) {
            if (preferenceCategory != null) {
                preferenceCategory.setTitle(getString(R.string.settings_vehicle_info_title));
            }
        } else if (preferenceCategory != null) {
            preferenceCategory.setTitle(getString(R.string.settings_vehicle_info_title) + " *");
        }
        Preference preferenceFindPreference = findPreference(getString(R.string.KEY_PREF_VEHICLE_INFO_VID));
        if (preferenceFindPreference != null) {
            Vehicle associatedVehicle = DataManager.INSTANCE.getAssociatedVehicle();
            preferenceFindPreference.setSummary(associatedVehicle != null ? associatedVehicle.getSerial() : null);
        }
        CharSequence summary = preferenceFindPreference != null ? preferenceFindPreference.getSummary() : null;
        if ((summary == null || StringsKt.isBlank(summary)) && preferenceFindPreference != null) {
            preferenceFindPreference.setVisible(false);
        }
        Preference preferenceFindPreference2 = findPreference(getString(R.string.KEY_PREF_VEHICLE_INFO_REAL_VIN));
        if (preferenceFindPreference2 != null) {
            Vehicle associatedVehicle2 = DataManager.INSTANCE.getAssociatedVehicle();
            preferenceFindPreference2.setSummary(associatedVehicle2 != null ? associatedVehicle2.getRealVin() : null);
        }
        CharSequence summary2 = preferenceFindPreference2 != null ? preferenceFindPreference2.getSummary() : null;
        if ((summary2 == null || StringsKt.isBlank(summary2)) && preferenceFindPreference2 != null) {
            preferenceFindPreference2.setVisible(false);
        }
        Preference preferenceFindPreference3 = findPreference(getString(R.string.KEY_PREF_VEHICLE_INFO_MODEL_ID));
        if (preferenceFindPreference3 != null) {
            preferenceFindPreference3.setSummary(PersistentPreferences.INSTANCE.getIdmodelv());
        }
        CharSequence summary3 = preferenceFindPreference3 != null ? preferenceFindPreference3.getSummary() : null;
        if (summary3 == null || StringsKt.isBlank(summary3)) {
            Vehicle associatedVehicle3 = DataManager.INSTANCE.getAssociatedVehicle();
            if (StringsKt.isBlank(String.valueOf(associatedVehicle3 != null ? associatedVehicle3.getIdModelV() : null))) {
                if (preferenceFindPreference3 != null) {
                    preferenceFindPreference3.setVisible(false);
                }
            } else if (preferenceFindPreference3 != null) {
                Vehicle associatedVehicle4 = DataManager.INSTANCE.getAssociatedVehicle();
                preferenceFindPreference3.setSummary(String.valueOf(associatedVehicle4 != null ? associatedVehicle4.getIdModelV() : null));
            }
        }
        Preference preferenceFindPreference4 = findPreference(getString(R.string.KEY_PREF_VEHICLE_MODEL_NAME));
        if (preferenceFindPreference4 != null) {
            VehicleModel associatedVehicleModel = DataManager.INSTANCE.getAssociatedVehicleModel();
            preferenceFindPreference4.setSummary(associatedVehicleModel != null ? associatedVehicleModel.getModelName() : null);
        }
        CharSequence summary4 = preferenceFindPreference4 != null ? preferenceFindPreference4.getSummary() : null;
        if ((summary4 == null || StringsKt.isBlank(summary4)) && preferenceFindPreference4 != null) {
            preferenceFindPreference4.setVisible(false);
        }
        Preference preferenceFindPreference5 = findPreference(getString(R.string.KEY_PREF_VEHICLE_INFO_PHONE_MODEL));
        if (preferenceFindPreference5 != null) {
            preferenceFindPreference5.setSummary(Build.MANUFACTURER + " " + Build.MODEL);
        }
        Preference preferenceFindPreference6 = findPreference(getString(R.string.KEY_PREF_VEHICLE_INFO_PHONE_OS));
        if (preferenceFindPreference6 != null) {
            preferenceFindPreference6.setSummary("Android " + Build.VERSION.RELEASE + " (API " + Build.VERSION.SDK_INT + Constants.CLOSER);
        }
        Preference preferenceFindPreference7 = findPreference(getString(R.string.KEY_PREF_VEHICLE_INFO_PMP));
        if (preferenceFindPreference7 != null) {
            preferenceFindPreference7.setSummary(PersistentPreferences.INSTANCE.getPmp2SoftwareVersion());
        }
        CharSequence summary5 = preferenceFindPreference7 != null ? preferenceFindPreference7.getSummary() : null;
        if ((summary5 == null || StringsKt.isBlank(summary5)) && preferenceFindPreference7 != null) {
            preferenceFindPreference7.setVisible(false);
        }
        Preference preferenceFindPreference8 = findPreference(getString(R.string.KEY_PREF_VEHICLE_INFO_APP_VERSION));
        if (preferenceFindPreference8 != null) {
            preferenceFindPreference8.setSummary("v1.11.6 code10242124");
        }
    }

    private static final void onCreatePreferences$lambda$1$0(EditText it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        it2.setInputType(2);
    }

    private static final void onCreatePreferences$lambda$2$0(EditText it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        it2.setInputType(2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final boolean onCreatePreferences$lambda$3$0(Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, Context context, Preference it2) {
        EditTextPreference editTextPreference;
        Integer intOrNull;
        Integer intOrNull2;
        Intrinsics.checkNotNullParameter(it2, "it");
        EditTextPreference editTextPreference2 = null;
        if (objectRef.element == 0) {
            Intrinsics.throwUninitializedPropertyAccessException("veicfg2Pref");
            editTextPreference = null;
        } else {
            editTextPreference = (EditTextPreference) objectRef.element;
        }
        String text = editTextPreference.getText();
        int iIntValue = (text == null || (intOrNull2 = StringsKt.toIntOrNull(text)) == null) ? 0 : intOrNull2.intValue();
        if (objectRef2.element == 0) {
            Intrinsics.throwUninitializedPropertyAccessException("gpsPresentPref");
        } else {
            editTextPreference2 = (EditTextPreference) objectRef2.element;
        }
        String text2 = editTextPreference2.getText();
        int iIntValue2 = (text2 == null || (intOrNull = StringsKt.toIntOrNull(text2)) == null) ? 0 : intOrNull.intValue();
        Vehicle associatedVehicle = DataManager.INSTANCE.getAssociatedVehicle();
        if (associatedVehicle != null) {
            associatedVehicle.setVeicfg2(Integer.valueOf(iIntValue));
        }
        Vehicle associatedVehicle2 = DataManager.INSTANCE.getAssociatedVehicle();
        if (associatedVehicle2 != null) {
            associatedVehicle2.setGpsPresent(Integer.valueOf(iIntValue2));
        }
        DataManager.INSTANCE.updateCurrentVehicle();
        EventBus.getDefault().post(new VehicleInfoEvent.OnVehicleInfoUpdated());
        Toast.makeText(context, "Submitted: Veicfg2=" + iIntValue + ", GpsPresent=" + iIntValue2, 0).show();
        return true;
    }

    private static final boolean onCreatePreferences$lambda$4$0(Context context, Preference it2) {
        byte[] bytes;
        Intrinsics.checkNotNullParameter(it2, "it");
        final PMP4Manager pMP4Manager = DataManager.INSTANCE.getPMP4Manager();
        InputStream inputStreamOpenRawResource = context.getResources().openRawResource(com.piaggio.bike.connection.R.raw.pmp4_default);
        Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "openRawResource(...)");
        try {
            bytes = ByteStreamsKt.readBytes(inputStreamOpenRawResource);
        } catch (Exception e) {
            Timber.INSTANCE.e("Failed to read the logCfg file: " + e.getLocalizedMessage(), new Object[0]);
            bytes = null;
        }
        if (bytes != null && pMP4Manager != null) {
            pMP4Manager.storeFile("pmp4_default.dbc", bytes, true, new Function2() { // from class: com.piaggio.bike.ui.settings.VehicleInfoFragment$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VehicleInfoFragment.onCreatePreferences$lambda$4$0$0$0(pMP4Manager, (PMP4Error) obj, (String) obj2);
                }
            });
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreatePreferences$lambda$4$0$0$0(PMP4Manager pMP4Manager, PMP4Error error, String str) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (error == PMP4Error.NO_ERROR) {
            Timber.INSTANCE.d("Successfully sent dbc", new Object[0]);
        }
        if (pMP4Manager != null) {
            PMP4Manager.sendCommand$default(pMP4Manager, PMP4Command.QUIT_FTP, null, null, false, null, 30, null);
        }
        return Unit.INSTANCE;
    }
}
