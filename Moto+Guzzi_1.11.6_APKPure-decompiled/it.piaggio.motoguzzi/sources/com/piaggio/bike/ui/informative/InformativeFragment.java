package com.piaggio.bike.ui.informative;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.preference.Preference;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BasePreferenceFragment;
import com.piaggio.bike.data.analytics.PiaggioAnalyticsKt;
import com.piaggio.bike.data.featureflag.NavigatorLicenseFeatureFlag;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: InformativeFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u000bH\u0016J\u001c\u0010\u000f\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u001a\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u001c"}, d2 = {"Lcom/piaggio/bike/ui/informative/InformativeFragment;", "Lcom/piaggio/bike/base/BasePreferenceFragment;", "<init>", "()V", "mListener", "Lcom/piaggio/bike/ui/informative/InformativeFragment$ActionListener;", "getMListener", "()Lcom/piaggio/bike/ui/informative/InformativeFragment$ActionListener;", "setMListener", "(Lcom/piaggio/bike/ui/informative/InformativeFragment$ActionListener;)V", "onAttach", "", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "onDetach", "onCreatePreferences", "savedInstanceState", "Landroid/os/Bundle;", "rootKey", "", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "onPreferenceTreeClick", "", "preference", "Landroidx/preference/Preference;", "ActionListener", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InformativeFragment extends BasePreferenceFragment {
    private ActionListener mListener;

    /* JADX INFO: compiled from: InformativeFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/ui/informative/InformativeFragment$ActionListener;", "", "onPreferenceClicked", "", "preference", "Landroidx/preference/Preference;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface ActionListener {
        boolean onPreferenceClicked(Preference preference);
    }

    public final ActionListener getMListener() {
        return this.mListener;
    }

    public final void setMListener(ActionListener actionListener) {
        this.mListener = actionListener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        ActionListener actionListener = context instanceof ActionListener ? (ActionListener) context : null;
        if (actionListener != null) {
            this.mListener = actionListener;
            return;
        }
        throw new IllegalStateException(context + " must implement " + ActionListener.class.getName());
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.mListener = null;
    }

    @Override // androidx.preference.PreferenceFragmentCompat
    public void onCreatePreferences(Bundle savedInstanceState, String rootKey) {
        setPreferencesFromResource(R.xml.informative_preferences, rootKey);
        setHasOptionsMenu(true);
    }

    @Override // com.piaggio.bike.base.BasePreferenceFragment, androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Preference preferenceFindPreference;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        if (!NavigatorLicenseFeatureFlag.INSTANCE.getInstance().isEnabled() && (preferenceFindPreference = findPreference(getString(R.string.KEY_PREF_INFORMATIVE_NAVIGATOR))) != null) {
            preferenceFindPreference.setVisible(false);
        }
        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(requireActivity());
        Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        PiaggioAnalyticsKt.setScreen(firebaseAnalytics, fragmentActivityRequireActivity, "informative");
    }

    @Override // androidx.preference.PreferenceFragmentCompat, androidx.preference.PreferenceManager.OnPreferenceTreeClickListener
    public boolean onPreferenceTreeClick(Preference preference) {
        Intrinsics.checkNotNullParameter(preference, "preference");
        ActionListener actionListener = this.mListener;
        return actionListener != null ? actionListener.onPreferenceClicked(preference) : super.onPreferenceTreeClick(preference);
    }
}
