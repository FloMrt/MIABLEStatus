package com.piaggio.bike.ui.vehicle.configuration;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.appdoit.utils.image.XRImageUtils;
import com.appdoit.utils.resources.XRResourcesUtils;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.material.appbar.AppBarLayout;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseFragment;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.analytics.PiaggioAnalyticsKt;
import com.piaggio.bike.data.events.AppStatusEvent;
import com.piaggio.bike.data.permissions.AppPermissionManager;
import com.piaggio.bike.database.AppDatabase;
import com.piaggio.bike.database.dao.VehicleDao;
import com.piaggio.bike.database.entities.User;
import com.piaggio.bike.database.entities.Vehicle;
import com.piaggio.bike.database.livedata.VehicleLiveData;
import com.piaggio.bike.databinding.FragmentEmptyStateBinding;
import com.piaggio.bike.databinding.FragmentVehicleListBinding;
import com.piaggio.bike.databinding.FragmentVehicleListHeaderItemBinding;
import com.piaggio.bike.databinding.FragmentVehicleListItemBinding;
import com.piaggio.bike.ui.authentication.activity.AuthenticationActivity;
import com.piaggio.bike.utils.extension.ViewExtensionKt;
import dagger.hilt.android.AndroidEntryPoint;
import java.io.File;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.apache.olingo.odata2.core.ep.util.XmlMetadataConstants;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: compiled from: VehicleListFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 +2\u00020\u0001:\u0002+,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J$\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u001a\u0010 \u001a\u00020\u00172\u0006\u0010!\u001a\u00020\u001b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\b\u0010\"\u001a\u00020\u0017H\u0016J\b\u0010#\u001a\u00020\u0017H\u0016J\b\u0010$\u001a\u00020\u0017H\u0002J\u0016\u0010%\u001a\u00020\u00172\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002J\b\u0010'\u001a\u00020\u0017H\u0002J\u0010\u0010(\u001a\u00020\u00172\u0006\u0010)\u001a\u00020*H\u0007R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u001e\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006-"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/configuration/VehicleListFragment;", "Lcom/piaggio/bike/base/BaseFragment;", "<init>", "()V", "binding", "Lcom/piaggio/bike/databinding/FragmentVehicleListBinding;", "emptyBinding", "Lcom/piaggio/bike/databinding/FragmentEmptyStateBinding;", "vehicleDataProvider", "Lcom/piaggio/bike/database/livedata/VehicleLiveData;", "vehicleLiveData", "Landroidx/lifecycle/LiveData;", "", "Lcom/piaggio/bike/database/entities/Vehicle;", "appStatus", "Lcom/piaggio/bike/data/DataManager$AppStatus;", "appPermissionManager", "Lcom/piaggio/bike/data/permissions/AppPermissionManager;", "getAppPermissionManager", "()Lcom/piaggio/bike/data/permissions/AppPermissionManager;", "setAppPermissionManager", "(Lcom/piaggio/bike/data/permissions/AppPermissionManager;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "onDestroy", "internalReload", "setupLayout", "updateVehicleList", "vehicleList", "requestPermissionIfNeeded", "onAppStatusChange", "appStatusEvent", "Lcom/piaggio/bike/data/events/AppStatusEvent;", "Companion", "VehicleListRecyclerViewAdapter", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class VehicleListFragment extends Hilt_VehicleListFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Inject
    public AppPermissionManager appPermissionManager;
    private DataManager.AppStatus appStatus;
    private FragmentVehicleListBinding binding;
    private FragmentEmptyStateBinding emptyBinding;
    private VehicleLiveData vehicleDataProvider;
    private LiveData<List<Vehicle>> vehicleLiveData;

    /* JADX INFO: compiled from: VehicleListFragment.kt */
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
    public static final VehicleListFragment newInstance() {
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

    /* JADX INFO: compiled from: VehicleListFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/configuration/VehicleListFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/piaggio/bike/ui/vehicle/configuration/VehicleListFragment;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final VehicleListFragment newInstance() {
            return new VehicleListFragment();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EventBus.getDefault().register(this);
        this.vehicleDataProvider = (VehicleLiveData) new ViewModelProvider(this).get(VehicleLiveData.class);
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
            FragmentEmptyStateBinding fragmentEmptyStateBindingInflate = FragmentEmptyStateBinding.inflate(inflater, container, false);
            fragmentEmptyStateBindingInflate.emptyStateTitle.setText(getString(R.string.empty_state_vehicles_guest_title));
            fragmentEmptyStateBindingInflate.emptyStateDescription.setText(getString(R.string.empty_state_vehicles_guest_description));
            fragmentEmptyStateBindingInflate.emptyStateAction.setText(getString(R.string.empty_state_vehicles_guest_action_button));
            fragmentEmptyStateBindingInflate.emptyStateAction.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.vehicle.configuration.VehicleListFragment$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VehicleListFragment.onCreateView$lambda$0$0(this.f$0, view);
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
        FragmentVehicleListBinding fragmentVehicleListBindingInflate = FragmentVehicleListBinding.inflate(inflater, container, false);
        this.binding = fragmentVehicleListBindingInflate;
        Intrinsics.checkNotNull(fragmentVehicleListBindingInflate);
        AppBarLayout root3 = fragmentVehicleListBindingInflate.toolbarLayout.getRoot();
        Intrinsics.checkNotNullExpressionValue(root3, "getRoot(...)");
        BaseFragment.spacingWithStatusBar$default(this, root3, false, 0, 6, null);
        setupLayout();
        FragmentVehicleListBinding fragmentVehicleListBinding = this.binding;
        Intrinsics.checkNotNull(fragmentVehicleListBinding);
        RelativeLayout root4 = fragmentVehicleListBinding.getRoot();
        Intrinsics.checkNotNull(root4);
        return root4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$0$0(VehicleListFragment vehicleListFragment, View view) {
        AuthenticationActivity.Companion companion = AuthenticationActivity.INSTANCE;
        Context contextRequireContext = vehicleListFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        companion.start(contextRequireContext);
    }

    @Override // com.piaggio.bike.base.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        FirebaseAnalytics firebaseAnalytics = getFirebaseAnalytics();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        PiaggioAnalyticsKt.setScreen(firebaseAnalytics, fragmentActivityRequireActivity, "vehicles");
        requestPermissionIfNeeded();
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

    private final void setupLayout() {
        RecyclerView recyclerView;
        FragmentVehicleListBinding fragmentVehicleListBinding = this.binding;
        if (fragmentVehicleListBinding != null && (recyclerView = fragmentVehicleListBinding.vehicleListRecyclerView) != null) {
            recyclerView.setAdapter(new VehicleListRecyclerViewAdapter(CollectionsKt.emptyList(), new Function1() { // from class: com.piaggio.bike.ui.vehicle.configuration.VehicleListFragment$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return VehicleListFragment.setupLayout$lambda$0(this.f$0, (Vehicle) obj);
                }
            }, new Function0() { // from class: com.piaggio.bike.ui.vehicle.configuration.VehicleListFragment$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return VehicleListFragment.setupLayout$lambda$1(this.f$0);
                }
            }));
        }
        VehicleLiveData vehicleLiveData = this.vehicleDataProvider;
        if (vehicleLiveData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vehicleDataProvider");
            vehicleLiveData = null;
        }
        VehicleDao vehicleDaoVehicle = AppDatabase.INSTANCE.getINSTANCE().vehicle();
        User currentUser = DataManager.INSTANCE.getCurrentUser();
        LiveData<List<Vehicle>> all = vehicleLiveData.getAll(vehicleDaoVehicle, currentUser != null ? currentUser.getId() : null);
        all.observe(getViewLifecycleOwner(), new VehicleListFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.piaggio.bike.ui.vehicle.configuration.VehicleListFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VehicleListFragment.setupLayout$lambda$2$0(this.f$0, (List) obj);
            }
        }));
        this.vehicleLiveData = all;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupLayout$lambda$0(VehicleListFragment vehicleListFragment, Vehicle it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        VehicleDetailActivity.Companion companion = VehicleDetailActivity.INSTANCE;
        Context contextRequireContext = vehicleListFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        companion.start(contextRequireContext, it2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupLayout$lambda$1(VehicleListFragment vehicleListFragment) {
        VehicleDetailActivity.Companion companion = VehicleDetailActivity.INSTANCE;
        Context contextRequireContext = vehicleListFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        companion.start(contextRequireContext);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupLayout$lambda$2$0(VehicleListFragment vehicleListFragment, List list) {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(vehicleListFragment), null, null, new VehicleListFragment$setupLayout$3$1$1(vehicleListFragment, list, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateVehicleList(List<Vehicle> vehicleList) {
        RecyclerView recyclerView;
        FragmentVehicleListBinding fragmentVehicleListBinding = this.binding;
        RecyclerView.Adapter adapter = (fragmentVehicleListBinding == null || (recyclerView = fragmentVehicleListBinding.vehicleListRecyclerView) == null) ? null : recyclerView.getAdapter();
        VehicleListRecyclerViewAdapter vehicleListRecyclerViewAdapter = adapter instanceof VehicleListRecyclerViewAdapter ? (VehicleListRecyclerViewAdapter) adapter : null;
        if (vehicleListRecyclerViewAdapter != null) {
            vehicleListRecyclerViewAdapter.updateVehicleList(vehicleList);
        }
    }

    private final void requestPermissionIfNeeded() {
        getAppPermissionManager().requestBikePermissionIfNeeded(new Function0() { // from class: com.piaggio.bike.ui.vehicle.configuration.VehicleListFragment$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VehicleListFragment.requestPermissionIfNeeded$lambda$0(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit requestPermissionIfNeeded$lambda$0(VehicleListFragment vehicleListFragment) {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(vehicleListFragment), null, null, new VehicleListFragment$requestPermissionIfNeeded$1$1(vehicleListFragment, null), 3, null);
        return Unit.INSTANCE;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onAppStatusChange(AppStatusEvent appStatusEvent) {
        Intrinsics.checkNotNullParameter(appStatusEvent, "appStatusEvent");
        reloadView();
    }

    /* JADX INFO: compiled from: VehicleListFragment.kt */
    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003!\"#BF\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012!\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0007\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0018\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0016H\u0016J\u0010\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u001b\u001a\u00020\u0016H\u0016J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u0016H\u0016J\u0014\u0010\u001e\u001a\u00020\u000b2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004J\u0010\u0010 \u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0016H\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R)\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/configuration/VehicleListFragment$VehicleListRecyclerViewAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", FirebaseAnalytics.Param.ITEMS, "", "Lcom/piaggio/bike/database/entities/Vehicle;", "itemClickCallback", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "vehicle", "", "newClickCallback", "Lkotlin/Function0;", "<init>", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "holder", "position", "onAttachedToRecyclerView", "getItemCount", "getItemId", "", "updateVehicleList", "vehicleList", "getItemViewType", XmlMetadataConstants.EDM_TYPE, "ViewHolderHeader", "ViewHolderItem", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class VehicleListRecyclerViewAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
        private final Function1<Vehicle, Unit> itemClickCallback;
        private List<Vehicle> items;
        private final Function0<Unit> newClickCallback;
        private RecyclerView recyclerView;

        /* JADX INFO: compiled from: VehicleListFragment.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/configuration/VehicleListFragment$VehicleListRecyclerViewAdapter$Type;", "", "<init>", "(Ljava/lang/String;I)V", "HEADER", "ITEM", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public enum Type {
            HEADER,
            ITEM;

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

            public static EnumEntries<Type> getEntries() {
                return $ENTRIES;
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public long getItemId(int position) {
            return position;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public VehicleListRecyclerViewAdapter(List<Vehicle> items, Function1<? super Vehicle, Unit> itemClickCallback, Function0<Unit> newClickCallback) {
            Intrinsics.checkNotNullParameter(items, "items");
            Intrinsics.checkNotNullParameter(itemClickCallback, "itemClickCallback");
            Intrinsics.checkNotNullParameter(newClickCallback, "newClickCallback");
            this.items = items;
            this.itemClickCallback = itemClickCallback;
            this.newClickCallback = newClickCallback;
            setHasStableIds(true);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
            if (viewType == Type.HEADER.ordinal()) {
                FragmentVehicleListHeaderItemBinding fragmentVehicleListHeaderItemBindingInflate = FragmentVehicleListHeaderItemBinding.inflate(layoutInflaterFrom, parent, false);
                Intrinsics.checkNotNullExpressionValue(fragmentVehicleListHeaderItemBindingInflate, "inflate(...)");
                ViewHolderHeader viewHolderHeader = new ViewHolderHeader(this, fragmentVehicleListHeaderItemBindingInflate);
                viewHolderHeader.getItemBinding().vehicleListHeaderAddButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.vehicle.configuration.VehicleListFragment$VehicleListRecyclerViewAdapter$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        VehicleListFragment.VehicleListRecyclerViewAdapter.onCreateViewHolder$lambda$0$0(this.f$0, view);
                    }
                });
                return viewHolderHeader;
            }
            if (viewType == Type.ITEM.ordinal()) {
                FragmentVehicleListItemBinding fragmentVehicleListItemBindingInflate = FragmentVehicleListItemBinding.inflate(layoutInflaterFrom, parent, false);
                Intrinsics.checkNotNullExpressionValue(fragmentVehicleListItemBindingInflate, "inflate(...)");
                final ViewHolderItem viewHolderItem = new ViewHolderItem(this, fragmentVehicleListItemBindingInflate);
                View itemView = viewHolderItem.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                ViewExtensionKt.setOnSafeClickListener(itemView, new Function1() { // from class: com.piaggio.bike.ui.vehicle.configuration.VehicleListFragment$VehicleListRecyclerViewAdapter$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VehicleListFragment.VehicleListRecyclerViewAdapter.onCreateViewHolder$lambda$1$0(this.f$0, viewHolderItem, (View) obj);
                    }
                });
                return viewHolderItem;
            }
            throw new RuntimeException("Cannot inflate layout: unknown viewType");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onCreateViewHolder$lambda$0$0(VehicleListRecyclerViewAdapter vehicleListRecyclerViewAdapter, View view) {
            vehicleListRecyclerViewAdapter.newClickCallback.invoke();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onCreateViewHolder$lambda$1$0(VehicleListRecyclerViewAdapter vehicleListRecyclerViewAdapter, ViewHolderItem viewHolderItem, View it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            Vehicle vehicle = (Vehicle) CollectionsKt.getOrNull(vehicleListRecyclerViewAdapter.items, viewHolderItem.getAdapterPosition() - 1);
            if (vehicle != null) {
                vehicleListRecyclerViewAdapter.itemClickCallback.invoke(vehicle);
            }
            return Unit.INSTANCE;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
            int iIntValue;
            Intrinsics.checkNotNullParameter(holder, "holder");
            if (holder instanceof ViewHolderItem) {
                Vehicle vehicle = this.items.get(position - 1);
                ViewHolderItem viewHolderItem = (ViewHolderItem) holder;
                viewHolderItem.getItemBinding().vehicleListItemNameLabel.setText(vehicle.getName());
                File vehiclePhotoFile = DataManager.INSTANCE.getVehiclePhotoFile(vehicle);
                if (vehiclePhotoFile != null) {
                    ImageView imageView = viewHolderItem.getItemBinding().vehicleListItemImage;
                    imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    imageView.setAlpha(1.0f);
                    XRImageUtils xRImageUtils = XRImageUtils.INSTANCE;
                    RecyclerView recyclerView = this.recyclerView;
                    if (recyclerView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                        recyclerView = null;
                    }
                    imageView.setImageBitmap(xRImageUtils.decodeSampledBitmapFromFile(vehiclePhotoFile, recyclerView.getWidth()));
                    if (imageView != null) {
                        return;
                    }
                }
                XRResourcesUtils xRResourcesUtils = XRResourcesUtils.INSTANCE;
                Context context = holder.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                Integer numValueOf = Integer.valueOf(xRResourcesUtils.getDrawableResourceIdFromName(context, "ph_" + vehicle.getModelId()));
                Integer num = numValueOf.intValue() != 0 ? numValueOf : null;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = R.drawable.ph_vehicle;
                }
                ImageView imageView2 = viewHolderItem.getItemBinding().vehicleListItemImage;
                imageView2.setScaleType(ImageView.ScaleType.CENTER_CROP);
                imageView2.setAlpha(0.65f);
                imageView2.setImageResource(iIntValue);
                Intrinsics.checkNotNullExpressionValue(imageView2, "apply(...)");
                return;
            }
            Unit unit = Unit.INSTANCE;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onAttachedToRecyclerView(RecyclerView recyclerView) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            super.onAttachedToRecyclerView(recyclerView);
            this.recyclerView = recyclerView;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.items.size() + 1;
        }

        public final void updateVehicleList(List<Vehicle> vehicleList) {
            Intrinsics.checkNotNullParameter(vehicleList, "vehicleList");
            this.items = vehicleList;
            notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemViewType(int position) {
            if (position == 0) {
                return Type.HEADER.ordinal();
            }
            return Type.ITEM.ordinal();
        }

        /* JADX INFO: compiled from: VehicleListFragment.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/configuration/VehicleListFragment$VehicleListRecyclerViewAdapter$ViewHolderHeader;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemBinding", "Lcom/piaggio/bike/databinding/FragmentVehicleListHeaderItemBinding;", "<init>", "(Lcom/piaggio/bike/ui/vehicle/configuration/VehicleListFragment$VehicleListRecyclerViewAdapter;Lcom/piaggio/bike/databinding/FragmentVehicleListHeaderItemBinding;)V", "getItemBinding", "()Lcom/piaggio/bike/databinding/FragmentVehicleListHeaderItemBinding;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public final class ViewHolderHeader extends RecyclerView.ViewHolder {
            private final FragmentVehicleListHeaderItemBinding itemBinding;
            final /* synthetic */ VehicleListRecyclerViewAdapter this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ViewHolderHeader(VehicleListRecyclerViewAdapter vehicleListRecyclerViewAdapter, FragmentVehicleListHeaderItemBinding itemBinding) {
                super(itemBinding.getRoot());
                Intrinsics.checkNotNullParameter(itemBinding, "itemBinding");
                this.this$0 = vehicleListRecyclerViewAdapter;
                this.itemBinding = itemBinding;
            }

            public final FragmentVehicleListHeaderItemBinding getItemBinding() {
                return this.itemBinding;
            }
        }

        /* JADX INFO: compiled from: VehicleListFragment.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/configuration/VehicleListFragment$VehicleListRecyclerViewAdapter$ViewHolderItem;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemBinding", "Lcom/piaggio/bike/databinding/FragmentVehicleListItemBinding;", "<init>", "(Lcom/piaggio/bike/ui/vehicle/configuration/VehicleListFragment$VehicleListRecyclerViewAdapter;Lcom/piaggio/bike/databinding/FragmentVehicleListItemBinding;)V", "getItemBinding", "()Lcom/piaggio/bike/databinding/FragmentVehicleListItemBinding;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public final class ViewHolderItem extends RecyclerView.ViewHolder {
            private final FragmentVehicleListItemBinding itemBinding;
            final /* synthetic */ VehicleListRecyclerViewAdapter this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ViewHolderItem(VehicleListRecyclerViewAdapter vehicleListRecyclerViewAdapter, FragmentVehicleListItemBinding itemBinding) {
                super(itemBinding.getRoot());
                Intrinsics.checkNotNullParameter(itemBinding, "itemBinding");
                this.this$0 = vehicleListRecyclerViewAdapter;
                this.itemBinding = itemBinding;
            }

            public final FragmentVehicleListItemBinding getItemBinding() {
                return this.itemBinding;
            }
        }
    }
}
