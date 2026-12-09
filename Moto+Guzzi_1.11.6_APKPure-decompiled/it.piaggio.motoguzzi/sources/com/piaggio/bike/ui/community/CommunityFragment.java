package com.piaggio.bike.ui.community;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.tabs.TabLayout;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseFragment;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.analytics.PiaggioAnalyticsKt;
import com.piaggio.bike.data.events.AppStatusEvent;
import com.piaggio.bike.data.permissions.AppPermissionManager;
import com.piaggio.bike.databinding.FragmentCommunityBinding;
import com.piaggio.bike.databinding.FragmentEmptyStateBinding;
import com.piaggio.bike.ui.authentication.activity.AuthenticationActivity;
import com.piaggio.bike.ui.community.tabs.my_feed.MyFeedFragment;
import com.piaggio.bike.ui.community.tabs.stickers.MyStickersFragment;
import dagger.hilt.android.AndroidEntryPoint;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: compiled from: CommunityFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 )2\u00020\u0001:\u0001)B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J$\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u001a\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u00172\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u001e\u001a\u00020\u0013H\u0016J\b\u0010\u001f\u001a\u00020\u0013H\u0016J\b\u0010 \u001a\u00020\u0013H\u0016J\u0010\u0010!\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020#H\u0007J\r\u0010$\u001a\u00020\u0013H\u0000¢\u0006\u0002\b%J\b\u0010&\u001a\u00020\u0013H\u0002J\b\u0010'\u001a\u00020\u0013H\u0002J\b\u0010(\u001a\u00020\u0013H\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u001e\u0010\f\u001a\u00020\r8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006*"}, d2 = {"Lcom/piaggio/bike/ui/community/CommunityFragment;", "Lcom/piaggio/bike/base/BaseFragment;", "<init>", "()V", "viewBinding", "Lcom/piaggio/bike/databinding/FragmentCommunityBinding;", "emptyBinding", "Lcom/piaggio/bike/databinding/FragmentEmptyStateBinding;", "presenter", "Lcom/piaggio/bike/ui/community/CommunityPresenter;", "appStatus", "Lcom/piaggio/bike/data/DataManager$AppStatus;", "appPermissionManager", "Lcom/piaggio/bike/data/permissions/AppPermissionManager;", "getAppPermissionManager", "()Lcom/piaggio/bike/data/permissions/AppPermissionManager;", "setAppPermissionManager", "(Lcom/piaggio/bike/data/permissions/AppPermissionManager;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "onDestroyView", "onDestroy", "internalReload", "onAppStatusChange", "appStatusEvent", "Lcom/piaggio/bike/data/events/AppStatusEvent;", "setupViews", "setupViews$app_motoguzziRelease", "showMyFeed", "showStickers", "requestPermissionIfNeeded", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class CommunityFragment extends Hilt_CommunityFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Inject
    public AppPermissionManager appPermissionManager;
    private DataManager.AppStatus appStatus;
    private FragmentEmptyStateBinding emptyBinding;
    private CommunityPresenter presenter;
    private FragmentCommunityBinding viewBinding;

    /* JADX INFO: compiled from: CommunityFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DataManager.AppStatus.values().length];
            try {
                iArr[DataManager.AppStatus.GUEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @JvmStatic
    public static final CommunityFragment newInstance() {
        return INSTANCE.newInstance();
    }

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

    /* JADX INFO: compiled from: CommunityFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/piaggio/bike/ui/community/CommunityFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/piaggio/bike/ui/community/CommunityFragment;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final CommunityFragment newInstance() {
            return new CommunityFragment();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EventBus.getDefault().register(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        DataManager.AppStatus appStatus = DataManager.INSTANCE.getAppStatus();
        this.appStatus = appStatus;
        if (appStatus == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appStatus");
            appStatus = null;
        }
        if (WhenMappings.$EnumSwitchMapping$0[appStatus.ordinal()] == 1) {
            FragmentEmptyStateBinding fragmentEmptyStateBindingInflate = FragmentEmptyStateBinding.inflate(LayoutInflater.from(container != null ? container.getContext() : null), container, false);
            fragmentEmptyStateBindingInflate.emptyStateTitle.setText(getString(R.string.empty_state_profile_guest_title));
            fragmentEmptyStateBindingInflate.emptyStateDescription.setText(getString(R.string.empty_state_profile_guest_description));
            fragmentEmptyStateBindingInflate.emptyStateAction.setText(getString(R.string.empty_state_profile_guest_action_button));
            fragmentEmptyStateBindingInflate.emptyStateAction.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.community.CommunityFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CommunityFragment.onCreateView$lambda$0$0(this.f$0, view);
                }
            });
            AppBarLayout root = fragmentEmptyStateBindingInflate.toolbarLayout.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            BaseFragment.spacingWithStatusBar$default(this, root, false, 0, 6, null);
            this.emptyBinding = fragmentEmptyStateBindingInflate;
            Intrinsics.checkNotNull(fragmentEmptyStateBindingInflate);
            LinearLayout root2 = fragmentEmptyStateBindingInflate.getRoot();
            Intrinsics.checkNotNull(root2);
            return root2;
        }
        FragmentCommunityBinding fragmentCommunityBindingInflate = FragmentCommunityBinding.inflate(LayoutInflater.from(container != null ? container.getContext() : null), container, false);
        this.viewBinding = fragmentCommunityBindingInflate;
        Intrinsics.checkNotNull(fragmentCommunityBindingInflate);
        AppBarLayout root3 = fragmentCommunityBindingInflate.actionBar.getRoot();
        Intrinsics.checkNotNullExpressionValue(root3, "getRoot(...)");
        BaseFragment.spacingWithStatusBar$default(this, root3, false, 0, 6, null);
        this.presenter = new CommunityPresenter(this);
        FragmentCommunityBinding fragmentCommunityBinding = this.viewBinding;
        Intrinsics.checkNotNull(fragmentCommunityBinding);
        RelativeLayout root4 = fragmentCommunityBinding.getRoot();
        Intrinsics.checkNotNull(root4);
        return root4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$0$0(CommunityFragment communityFragment, View view) {
        AuthenticationActivity.Companion companion = AuthenticationActivity.INSTANCE;
        Context contextRequireContext = communityFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        companion.start(contextRequireContext);
    }

    @Override // com.piaggio.bike.base.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        DataManager.AppStatus appStatus = this.appStatus;
        CommunityPresenter communityPresenter = null;
        if (appStatus == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appStatus");
            appStatus = null;
        }
        if (appStatus != DataManager.AppStatus.GUEST) {
            CommunityPresenter communityPresenter2 = this.presenter;
            if (communityPresenter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("presenter");
            } else {
                communityPresenter = communityPresenter2;
            }
            communityPresenter.start();
        }
        FirebaseAnalytics firebaseAnalytics = getFirebaseAnalytics();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        PiaggioAnalyticsKt.setScreen(firebaseAnalytics, fragmentActivityRequireActivity, "fun");
        requestPermissionIfNeeded();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.viewBinding = null;
        this.emptyBinding = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        EventBus.getDefault().unregister(this);
        super.onDestroy();
    }

    @Override // com.piaggio.bike.base.BaseFragment
    public void internalReload() {
        FragmentActivity activity = getActivity();
        AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
        if (appCompatActivity != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = appCompatActivity.getSupportFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.remove(this);
            fragmentTransactionBeginTransaction.commit();
            FragmentTransaction fragmentTransactionBeginTransaction2 = appCompatActivity.getSupportFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction2.add(R.id.home_content, INSTANCE.newInstance());
            fragmentTransactionBeginTransaction2.commit();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onAppStatusChange(AppStatusEvent appStatusEvent) {
        Intrinsics.checkNotNullParameter(appStatusEvent, "appStatusEvent");
        reloadView();
    }

    public final void setupViews$app_motoguzziRelease() {
        FragmentCommunityBinding fragmentCommunityBinding = this.viewBinding;
        if (fragmentCommunityBinding != null) {
            fragmentCommunityBinding.communityTabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() { // from class: com.piaggio.bike.ui.community.CommunityFragment$setupViews$1$1
                @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                public void onTabReselected(TabLayout.Tab tab) {
                }

                @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                public void onTabUnselected(TabLayout.Tab tab) {
                }

                @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                public void onTabSelected(TabLayout.Tab tab) {
                    Integer numValueOf = tab != null ? Integer.valueOf(tab.getPosition()) : null;
                    if (numValueOf != null && numValueOf.intValue() == 0) {
                        this.this$0.showMyFeed();
                    } else if (numValueOf != null && numValueOf.intValue() == 1) {
                        this.this$0.showStickers();
                    }
                }
            });
            showMyFeed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showMyFeed() {
        getChildFragmentManager().beginTransaction().replace(R.id.container, MyFeedFragment.INSTANCE.newInstance(), "").commit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showStickers() {
        getChildFragmentManager().beginTransaction().replace(R.id.container, MyStickersFragment.INSTANCE.newInstance(), "").commit();
    }

    private final void requestPermissionIfNeeded() {
        getAppPermissionManager().requestBikePermissionIfNeeded(new Function0() { // from class: com.piaggio.bike.ui.community.CommunityFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CommunityFragment.requestPermissionIfNeeded$lambda$0(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit requestPermissionIfNeeded$lambda$0(CommunityFragment communityFragment) {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(communityFragment), null, null, new CommunityFragment$requestPermissionIfNeeded$1$1(communityFragment, null), 3, null);
        return Unit.INSTANCE;
    }
}
