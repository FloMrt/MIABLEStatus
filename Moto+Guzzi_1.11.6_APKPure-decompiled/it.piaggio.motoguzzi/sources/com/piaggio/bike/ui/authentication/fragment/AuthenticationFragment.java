package com.piaggio.bike.ui.authentication.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.widget.ViewPager2;
import com.appdoit.utils.view.FragmentPagerAdapter;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.material.tabs.TabLayout;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseFragment;
import com.piaggio.bike.data.analytics.PiaggioAnalyticsKt;
import com.piaggio.bike.databinding.FragmentAuthenticationBinding;
import dagger.hilt.android.AndroidEntryPoint;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.apache.olingo.odata2.core.ep.util.XmlMetadataConstants;

/* JADX INFO: compiled from: AuthenticationFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u0012\u0010\u000b\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0002¨\u0006\u000f"}, d2 = {"Lcom/piaggio/bike/ui/authentication/fragment/AuthenticationFragment;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentAuthenticationBinding;", "<init>", "()V", "onViewCreated", "", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "buildLayout", AuthenticationFragment.KEY_MODE, "Lcom/piaggio/bike/ui/authentication/fragment/AuthenticationFragment$Companion$Mode;", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class AuthenticationFragment extends Hilt_AuthenticationFragment<FragmentAuthenticationBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String KEY_MODE = "mode";

    /* JADX INFO: renamed from: com.piaggio.bike.ui.authentication.fragment.AuthenticationFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: AuthenticationFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentAuthenticationBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentAuthenticationBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentAuthenticationBinding;", 0);
        }

        public final FragmentAuthenticationBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentAuthenticationBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentAuthenticationBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public AuthenticationFragment() {
        super(AnonymousClass1.INSTANCE);
    }

    /* JADX INFO: compiled from: AuthenticationFragment.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\rB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0006\u0010\u0006\u001a\u00020\u0007J\u0014\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/piaggio/bike/ui/authentication/fragment/AuthenticationFragment$Companion;", "", "<init>", "()V", "KEY_MODE", "", "create", "Lcom/piaggio/bike/ui/authentication/fragment/AuthenticationFragment;", AuthenticationFragment.KEY_MODE, "Lcom/piaggio/bike/ui/authentication/fragment/AuthenticationFragment$Companion$Mode;", "getMode", "arguments", "Landroid/os/Bundle;", XmlMetadataConstants.EDM_FUNCTION_PARAMETER_MODE, "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: AuthenticationFragment.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/piaggio/bike/ui/authentication/fragment/AuthenticationFragment$Companion$Mode;", "", "<init>", "(Ljava/lang/String;I)V", "SIGN_IN", "SIGN_UP", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public enum Mode {
            SIGN_IN,
            SIGN_UP;

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

            public static EnumEntries<Mode> getEntries() {
                return $ENTRIES;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final AuthenticationFragment create(Mode mode) {
            AuthenticationFragment authenticationFragment = new AuthenticationFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable(AuthenticationFragment.KEY_MODE, mode);
            authenticationFragment.setArguments(bundle);
            return authenticationFragment;
        }

        public final AuthenticationFragment create() {
            return create(Mode.SIGN_IN);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Mode getMode(Bundle arguments) {
            Serializable serializable = arguments != null ? arguments.getSerializable(AuthenticationFragment.KEY_MODE) : null;
            if (serializable instanceof Mode) {
                return (Mode) serializable;
            }
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseViewBindingFragment, com.piaggio.bike.base.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        buildLayout(INSTANCE.getMode(getArguments()));
        TabLayout loginTabLayout = ((FragmentAuthenticationBinding) getViewBinding()).loginTabLayout;
        Intrinsics.checkNotNullExpressionValue(loginTabLayout, "loginTabLayout");
        BaseFragment.spacingWithStatusBar$default(this, loginTabLayout, false, 0, 6, null);
        FirebaseAnalytics firebaseAnalytics = getFirebaseAnalytics();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        PiaggioAnalyticsKt.setScreen(firebaseAnalytics, fragmentActivityRequireActivity, "authentication");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void buildLayout(Companion.Mode mode) {
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        FragmentPagerAdapter fragmentPagerAdapter = new FragmentPagerAdapter(childFragmentManager, lifecycle);
        SignInFragment signInFragment = new SignInFragment();
        String string = getString(R.string.authentication_sign_in);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        fragmentPagerAdapter.addFragment(signInFragment, string);
        SignUpFragment signUpFragmentNewInstance = SignUpFragment.INSTANCE.newInstance();
        String string2 = getString(R.string.authentication_sign_up);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        fragmentPagerAdapter.addFragment(signUpFragmentNewInstance, string2);
        ((FragmentAuthenticationBinding) getViewBinding()).loginViewPager.setAdapter(fragmentPagerAdapter);
        TabLayout loginTabLayout = ((FragmentAuthenticationBinding) getViewBinding()).loginTabLayout;
        Intrinsics.checkNotNullExpressionValue(loginTabLayout, "loginTabLayout");
        ViewPager2 loginViewPager = ((FragmentAuthenticationBinding) getViewBinding()).loginViewPager;
        Intrinsics.checkNotNullExpressionValue(loginViewPager, "loginViewPager");
        fragmentPagerAdapter.getTabLayoutMediator(loginTabLayout, loginViewPager).attach();
        if (mode == Companion.Mode.SIGN_UP) {
            ((FragmentAuthenticationBinding) getViewBinding()).loginViewPager.setCurrentItem(1);
        }
    }
}
