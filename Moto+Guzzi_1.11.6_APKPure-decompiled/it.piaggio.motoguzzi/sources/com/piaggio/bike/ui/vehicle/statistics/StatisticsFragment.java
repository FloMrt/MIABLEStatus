package com.piaggio.bike.ui.vehicle.statistics;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.viewpager2.widget.ViewPager2;
import com.appdoit.utils.view.FragmentPagerAdapter;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.tabs.TabLayout;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseFragment;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.analytics.PiaggioAnalyticsKt;
import com.piaggio.bike.data.events.AppStatusEvent;
import com.piaggio.bike.data.permissions.AppPermissionManager;
import com.piaggio.bike.databinding.FragmentEmptyStateBinding;
import com.piaggio.bike.databinding.FragmentStatisticsBinding;
import com.piaggio.bike.ui.authentication.activity.AuthenticationActivity;
import com.piaggio.bike.ui.vehicle.pairing.PairingActivity;
import com.piaggio.bike.ui.vehicle.statistics.tabs.activities.TabActivitiesFragment;
import com.piaggio.bike.ui.vehicle.statistics.tabs.graphs.TabStatisticsFragment;
import com.piaggio.bike.ui.vehicle.statistics.tabs.maintenance.TabMaintenanceFragment;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.Arrays;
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

/* JADX INFO: compiled from: StatisticsFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 #2\u00020\u0001:\u0001#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J$\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u001a\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u00152\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u001c\u001a\u00020\u0011H\u0002J\b\u0010\u001d\u001a\u00020\u0011H\u0016J\b\u0010\u001e\u001a\u00020\u0011H\u0016J\b\u0010\u001f\u001a\u00020\u0011H\u0002J\u0010\u0010 \u001a\u00020\u00112\u0006\u0010!\u001a\u00020\"H\u0007R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006$"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/statistics/StatisticsFragment;", "Lcom/piaggio/bike/base/BaseFragment;", "<init>", "()V", "binding", "Lcom/piaggio/bike/databinding/FragmentStatisticsBinding;", "emptyBinding", "Lcom/piaggio/bike/databinding/FragmentEmptyStateBinding;", "appStatus", "Lcom/piaggio/bike/data/DataManager$AppStatus;", "appPermissionManager", "Lcom/piaggio/bike/data/permissions/AppPermissionManager;", "getAppPermissionManager", "()Lcom/piaggio/bike/data/permissions/AppPermissionManager;", "setAppPermissionManager", "(Lcom/piaggio/bike/data/permissions/AppPermissionManager;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "setupView", "onDestroy", "internalReload", "requestPermissionIfNeeded", "onAppStatusChange", "appStatusEvent", "Lcom/piaggio/bike/data/events/AppStatusEvent;", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class StatisticsFragment extends Hilt_StatisticsFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Inject
    public AppPermissionManager appPermissionManager;
    private DataManager.AppStatus appStatus;
    private FragmentStatisticsBinding binding;
    private FragmentEmptyStateBinding emptyBinding;

    /* JADX INFO: compiled from: StatisticsFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DataManager.AppStatus.values().length];
            try {
                iArr[DataManager.AppStatus.GUEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DataManager.AppStatus.AUTHENTICATED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @JvmStatic
    public static final StatisticsFragment newInstance() {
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

    /* JADX INFO: compiled from: StatisticsFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/statistics/StatisticsFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/piaggio/bike/ui/vehicle/statistics/StatisticsFragment;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final StatisticsFragment newInstance() {
            return new StatisticsFragment();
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
        int i = WhenMappings.$EnumSwitchMapping$0[appStatus.ordinal()];
        if (i == 1) {
            FragmentEmptyStateBinding fragmentEmptyStateBindingInflate = FragmentEmptyStateBinding.inflate(inflater, container, false);
            fragmentEmptyStateBindingInflate.emptyStateTitle.setText(getString(R.string.empty_state_statistics_guest_title));
            TextView textView = fragmentEmptyStateBindingInflate.emptyStateDescription;
            String string = getString(R.string.empty_state_statistics_guest_description);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{getString(R.string.brand)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView.setText(str);
            fragmentEmptyStateBindingInflate.emptyStateAction.setText(getString(R.string.empty_state_statistics_guest_action_button));
            fragmentEmptyStateBindingInflate.emptyStateAction.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.vehicle.statistics.StatisticsFragment$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    StatisticsFragment.onCreateView$lambda$0$0(this.f$0, view);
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
        if (i == 2) {
            FragmentEmptyStateBinding fragmentEmptyStateBindingInflate2 = FragmentEmptyStateBinding.inflate(inflater, container, false);
            fragmentEmptyStateBindingInflate2.emptyStateTitle.setText(getString(R.string.empty_state_statistics_authenticated_title));
            TextView textView2 = fragmentEmptyStateBindingInflate2.emptyStateDescription;
            String string2 = getString(R.string.empty_state_statistics_authenticated_description);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String str2 = String.format(string2, Arrays.copyOf(new Object[]{getString(R.string.brand)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            textView2.setText(str2);
            MaterialButton materialButton = fragmentEmptyStateBindingInflate2.emptyStateAction;
            String string3 = getString(R.string.empty_state_statistics_authenticated_action_button);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            String str3 = String.format(string3, Arrays.copyOf(new Object[]{getString(R.string.brand)}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            materialButton.setText(str3);
            fragmentEmptyStateBindingInflate2.emptyStateAction.setVisibility(8);
            fragmentEmptyStateBindingInflate2.emptyStateAction.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.vehicle.statistics.StatisticsFragment$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    StatisticsFragment.onCreateView$lambda$1$0(this.f$0, view);
                }
            });
            AppBarLayout root3 = fragmentEmptyStateBindingInflate2.toolbarLayout.getRoot();
            Intrinsics.checkNotNullExpressionValue(root3, "getRoot(...)");
            BaseFragment.spacingWithStatusBar$default(this, root3, false, 0, 6, null);
            this.emptyBinding = fragmentEmptyStateBindingInflate2;
            Intrinsics.checkNotNull(fragmentEmptyStateBindingInflate2);
            LinearLayout root4 = fragmentEmptyStateBindingInflate2.getRoot();
            Intrinsics.checkNotNull(root4);
            return root4;
        }
        FragmentStatisticsBinding fragmentStatisticsBindingInflate = FragmentStatisticsBinding.inflate(inflater, container, false);
        this.binding = fragmentStatisticsBindingInflate;
        Intrinsics.checkNotNull(fragmentStatisticsBindingInflate);
        AppBarLayout appBarLayout = fragmentStatisticsBindingInflate.appBarLayout;
        Intrinsics.checkNotNullExpressionValue(appBarLayout, "appBarLayout");
        BaseFragment.spacingWithStatusBar$default(this, appBarLayout, false, 0, 6, null);
        setupView();
        FragmentStatisticsBinding fragmentStatisticsBinding = this.binding;
        Intrinsics.checkNotNull(fragmentStatisticsBinding);
        CoordinatorLayout root5 = fragmentStatisticsBinding.getRoot();
        Intrinsics.checkNotNull(root5);
        return root5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$0$0(StatisticsFragment statisticsFragment, View view) {
        AuthenticationActivity.Companion companion = AuthenticationActivity.INSTANCE;
        Context contextRequireContext = statisticsFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        companion.start(contextRequireContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$1$0(StatisticsFragment statisticsFragment, View view) {
        statisticsFragment.startActivity(new Intent(statisticsFragment.requireContext(), (Class<?>) PairingActivity.class));
    }

    @Override // com.piaggio.bike.base.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        FirebaseAnalytics firebaseAnalytics = getFirebaseAnalytics();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        PiaggioAnalyticsKt.setScreen(firebaseAnalytics, fragmentActivityRequireActivity, "statistics");
        requestPermissionIfNeeded();
    }

    private final void setupView() {
        getChildFragmentManager().beginTransaction().replace(R.id.headerContainer, StatisticsHeaderFragment.INSTANCE.newInstance()).commitNow();
        FragmentStatisticsBinding fragmentStatisticsBinding = this.binding;
        if (fragmentStatisticsBinding != null) {
            TabLayout statisticsTabLayout = fragmentStatisticsBinding.statisticsTabLayout;
            Intrinsics.checkNotNullExpressionValue(statisticsTabLayout, "statisticsTabLayout");
            BaseFragment.spacingWithStatusBar$default(this, statisticsTabLayout, false, 0, 6, null);
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            Lifecycle lifecycle = getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
            FragmentPagerAdapter fragmentPagerAdapter = new FragmentPagerAdapter(childFragmentManager, lifecycle);
            TabActivitiesFragment tabActivitiesFragmentNewInstance = TabActivitiesFragment.INSTANCE.newInstance();
            String string = getString(R.string.statistics_tab_activities_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            fragmentPagerAdapter.addFragment(tabActivitiesFragmentNewInstance, string);
            TabStatisticsFragment tabStatisticsFragmentNewInstance = TabStatisticsFragment.INSTANCE.newInstance();
            String string2 = getString(R.string.statistics_tab_statistics_title);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            fragmentPagerAdapter.addFragment(tabStatisticsFragmentNewInstance, string2);
            TabMaintenanceFragment tabMaintenanceFragmentNewInstance = TabMaintenanceFragment.INSTANCE.newInstance();
            String string3 = getString(R.string.statistics_tab_maintenance_title);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            fragmentPagerAdapter.addFragment(tabMaintenanceFragmentNewInstance, string3);
            fragmentStatisticsBinding.statisticsViewpager.setAdapter(fragmentPagerAdapter);
            TabLayout statisticsTabLayout2 = fragmentStatisticsBinding.statisticsTabLayout;
            Intrinsics.checkNotNullExpressionValue(statisticsTabLayout2, "statisticsTabLayout");
            ViewPager2 statisticsViewpager = fragmentStatisticsBinding.statisticsViewpager;
            Intrinsics.checkNotNullExpressionValue(statisticsViewpager, "statisticsViewpager");
            fragmentPagerAdapter.getTabLayoutMediator(statisticsTabLayout2, statisticsViewpager).attach();
        }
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

    private final void requestPermissionIfNeeded() {
        getAppPermissionManager().requestBikePermissionIfNeeded(new Function0() { // from class: com.piaggio.bike.ui.vehicle.statistics.StatisticsFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StatisticsFragment.requestPermissionIfNeeded$lambda$0(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit requestPermissionIfNeeded$lambda$0(StatisticsFragment statisticsFragment) {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(statisticsFragment), null, null, new StatisticsFragment$requestPermissionIfNeeded$1$1(statisticsFragment, null), 3, null);
        return Unit.INSTANCE;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onAppStatusChange(AppStatusEvent appStatusEvent) {
        Intrinsics.checkNotNullParameter(appStatusEvent, "appStatusEvent");
        reloadView();
    }
}
