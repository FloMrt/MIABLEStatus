package com.piaggio.bike.ui.settings;

import android.os.Bundle;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BasePreferenceFragment;
import kotlin.Metadata;

/* JADX INFO: compiled from: StartStopNaviPreferenceFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"Lcom/piaggio/bike/ui/settings/StartStopNaviPreferenceFragment;", "Lcom/piaggio/bike/base/BasePreferenceFragment;", "<init>", "()V", "onCreatePreferences", "", "savedInstanceState", "Landroid/os/Bundle;", "rootKey", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class StartStopNaviPreferenceFragment extends BasePreferenceFragment {
    @Override // androidx.preference.PreferenceFragmentCompat
    public void onCreatePreferences(Bundle savedInstanceState, String rootKey) {
        setPreferencesFromResource(R.xml.start_stop_navi_preferences, rootKey);
    }
}
