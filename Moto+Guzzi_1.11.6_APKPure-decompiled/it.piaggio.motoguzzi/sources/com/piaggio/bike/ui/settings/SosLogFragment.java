package com.piaggio.bike.ui.settings;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.app.NotificationManagerCompat;
import androidx.fragment.app.Fragment;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.gigya.android.sdk.account.models.Profile;
import com.piaggio.bike.R;
import com.piaggio.bike.data.authentication.GigyaManager;
import com.piaggio.bike.data.preferences.PersistentPreferences;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SosLogFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u001a\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/piaggio/bike/ui/settings/SosLogFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "textView", "Landroid/widget/TextView;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", ViewHierarchyConstants.VIEW_KEY, "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SosLogFragment extends Fragment {
    private TextView textView;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.fragment_sos_log, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Profile profile;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.textView = (TextView) view.findViewById(R.id.tv_text);
        GigyaManager.PiaggioGigyaAccount accountData = GigyaManager.INSTANCE.getAccountData();
        String email = null;
        String str = "UserId: \n" + (accountData != null ? accountData.getUID() : null) + "\n\n";
        GigyaManager.PiaggioGigyaAccount accountData2 = GigyaManager.INSTANCE.getAccountData();
        if (accountData2 != null && (profile = accountData2.getProfile()) != null) {
            email = profile.getEmail();
        }
        String str2 = "UserEmail: \n" + email + "\n\n";
        String str3 = "Firebase device token: \n" + PersistentPreferences.INSTANCE.getFirebaseDeviceToken() + "\n\n";
        String str4 = "Has notification permisison: \n" + NotificationManagerCompat.from(requireContext()).areNotificationsEnabled() + "\n\n";
        TextView textView = this.textView;
        if (textView != null) {
            textView.setText(str + str2 + str3 + str4);
        }
    }
}
