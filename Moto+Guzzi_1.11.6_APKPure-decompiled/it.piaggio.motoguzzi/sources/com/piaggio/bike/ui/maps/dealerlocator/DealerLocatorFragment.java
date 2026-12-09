package com.piaggio.bike.ui.maps.dealerlocator;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.location.Location;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.core.content.ContextCompat;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.BitmapDescriptor;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.google.maps.android.clustering.ClusterManager;
import com.google.maps.android.clustering.view.DefaultClusterRenderer;
import com.onesignal.location.internal.common.LocationConstants;
import com.piaggio.bike.R;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.entities.Country;
import com.piaggio.bike.data.model.Dealer;
import com.piaggio.bike.data.preferences.PersistentPreferences;
import com.piaggio.bike.databinding.FragmentDealerLocatorBinding;
import com.piaggio.bike.databinding.ViewBottomInfoDealerLocatorBinding;
import com.piaggio.bike.utils.extension.ContextExtensionKt;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;
import timber.log.Timber;

/* JADX INFO: compiled from: DealerLocatorFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 D2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\b\u0012\u0004\u0012\u00020\u00050\u0004:\u0003DEFB\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\b\u0010'\u001a\u00020\"H\u0016J\b\u0010(\u001a\u00020\"H\u0016J\b\u0010)\u001a\u00020\"H\u0002J\u0010\u0010*\u001a\u00020\"2\u0006\u0010+\u001a\u00020\u000bH\u0016J-\u0010,\u001a\u00020\"2\u0006\u0010-\u001a\u00020.2\u000e\u0010/\u001a\n\u0012\u0006\b\u0001\u0012\u000201002\u0006\u00102\u001a\u000203H\u0017¢\u0006\u0002\u00104J\u0010\u00105\u001a\u0002062\u0006\u00107\u001a\u00020\u0005H\u0016J\u0016\u00108\u001a\u00020\"2\f\u00109\u001a\b\u0012\u0004\u0012\u00020;0:H\u0002J\b\u0010<\u001a\u00020\"H\u0002J\u0010\u0010=\u001a\u00020\"2\u0006\u0010+\u001a\u00020\u000bH\u0002J\u0010\u0010>\u001a\u00020\"2\u0006\u0010+\u001a\u00020\u000bH\u0002J\b\u0010?\u001a\u00020\"H\u0003J\b\u0010@\u001a\u000206H\u0002J\b\u0010A\u001a\u000206H\u0002J\u001a\u0010B\u001a\u00020\"2\b\u0010+\u001a\u0004\u0018\u00010\u000b2\u0006\u0010C\u001a\u00020\u0015H\u0002R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0011\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001b\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0011\u001a\u0004\b\u001c\u0010\u0019R\u001b\u0010\u001e\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u0011\u001a\u0004\b\u001f\u0010\u0019¨\u0006G"}, d2 = {"Lcom/piaggio/bike/ui/maps/dealerlocator/DealerLocatorFragment;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentDealerLocatorBinding;", "Lcom/google/android/gms/maps/OnMapReadyCallback;", "Lcom/google/maps/android/clustering/ClusterManager$OnClusterItemClickListener;", "Lcom/piaggio/bike/ui/maps/dealerlocator/DealerCluster;", "<init>", "()V", "mMapFragment", "Lcom/google/android/gms/maps/SupportMapFragment;", "mGoogleMap", "Lcom/google/android/gms/maps/GoogleMap;", "viewModel", "Lcom/piaggio/bike/ui/maps/dealerlocator/DealerLocatorViewModel;", "getViewModel", "()Lcom/piaggio/bike/ui/maps/dealerlocator/DealerLocatorViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "mClusterManager", "Lcom/google/maps/android/clustering/ClusterManager;", "defaultPosition", "Lcom/google/android/gms/maps/model/LatLng;", "dealerIcon", "Lcom/google/android/gms/maps/model/BitmapDescriptor;", "getDealerIcon", "()Lcom/google/android/gms/maps/model/BitmapDescriptor;", "dealerIcon$delegate", "assistanceIcon", "getAssistanceIcon", "assistanceIcon$delegate", "favoriteDealerIcon", "getFavoriteDealerIcon", "favoriteDealerIcon$delegate", "onFragmentCreated", "", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "bindView", "bindState", "reFetchDealers", "onMapReady", "googleMap", "onRequestPermissionsResult", "requestCode", "", "permissions", "", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "onClusterItemClick", "", "dealerCluster", "showDealersMarkers", "dealerList", "", "Lcom/piaggio/bike/data/model/Dealer;", "showInfoBottomSheetDialog", "setupMap", "setUpClusterer", "getPosition", "checkLocationPermission", "checkLocationPermissionBackground", "updateCamera", "latLng", "Companion", "DealerClusterRender", "MapInterface", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class DealerLocatorFragment extends Hilt_DealerLocatorFragment<FragmentDealerLocatorBinding> implements OnMapReadyCallback, ClusterManager.OnClusterItemClickListener<DealerCluster> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int MY_PERMISSIONS_BG_LOCATION = 100;
    private static final int MY_PERMISSIONS_REQUEST_LOCATION = 99;

    /* JADX INFO: renamed from: assistanceIcon$delegate, reason: from kotlin metadata */
    private final Lazy assistanceIcon;

    /* JADX INFO: renamed from: dealerIcon$delegate, reason: from kotlin metadata */
    private final Lazy dealerIcon;
    private final LatLng defaultPosition;

    /* JADX INFO: renamed from: favoriteDealerIcon$delegate, reason: from kotlin metadata */
    private final Lazy favoriteDealerIcon;
    private ClusterManager<DealerCluster> mClusterManager;
    private GoogleMap mGoogleMap;
    private SupportMapFragment mMapFragment;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    /* JADX INFO: compiled from: DealerLocatorFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/ui/maps/dealerlocator/DealerLocatorFragment$MapInterface;", "", "openDetails", "", DealerLocatorActivity.RESULT_EXTRA_DEALER, "Lcom/piaggio/bike/data/model/Dealer;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface MapInterface {
        void openDetails(Dealer dealer);
    }

    @JvmStatic
    public static final DealerLocatorFragment newInstance() {
        return INSTANCE.newInstance();
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.maps.dealerlocator.DealerLocatorFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: DealerLocatorFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentDealerLocatorBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentDealerLocatorBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentDealerLocatorBinding;", 0);
        }

        public final FragmentDealerLocatorBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentDealerLocatorBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentDealerLocatorBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public DealerLocatorFragment() {
        super(AnonymousClass1.INSTANCE);
        final DealerLocatorFragment dealerLocatorFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.piaggio.bike.ui.maps.dealerlocator.DealerLocatorFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return dealerLocatorFragment;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.piaggio.bike.ui.maps.dealerlocator.DealerLocatorFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) function0.invoke();
            }
        });
        final Function0 function1 = null;
        this.viewModel = FragmentViewModelLazyKt.createViewModelLazy(dealerLocatorFragment, Reflection.getOrCreateKotlinClass(DealerLocatorViewModel.class), new Function0<ViewModelStore>() { // from class: com.piaggio.bike.ui.maps.dealerlocator.DealerLocatorFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return FragmentViewModelLazyKt.m178viewModels$lambda1(lazy).getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.piaggio.bike.ui.maps.dealerlocator.DealerLocatorFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function2 = function1;
                if (function2 != null && (creationExtras = (CreationExtras) function2.invoke()) != null) {
                    return creationExtras;
                }
                ViewModelStoreOwner viewModelStoreOwnerM178viewModels$lambda1 = FragmentViewModelLazyKt.m178viewModels$lambda1(lazy);
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM178viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM178viewModels$lambda1 : null;
                return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.piaggio.bike.ui.maps.dealerlocator.DealerLocatorFragment$special$$inlined$viewModels$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory;
                ViewModelStoreOwner viewModelStoreOwnerM178viewModels$lambda1 = FragmentViewModelLazyKt.m178viewModels$lambda1(lazy);
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM178viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM178viewModels$lambda1 : null;
                return (hasDefaultViewModelProviderFactory == null || (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory()) == null) ? dealerLocatorFragment.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
            }
        });
        this.defaultPosition = new LatLng(41.893056d, 12.482778d);
        this.dealerIcon = LazyKt.lazy(new Function0() { // from class: com.piaggio.bike.ui.maps.dealerlocator.DealerLocatorFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DealerLocatorFragment.dealerIcon_delegate$lambda$0(this.f$0);
            }
        });
        this.assistanceIcon = LazyKt.lazy(new Function0() { // from class: com.piaggio.bike.ui.maps.dealerlocator.DealerLocatorFragment$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DealerLocatorFragment.assistanceIcon_delegate$lambda$0(this.f$0);
            }
        });
        this.favoriteDealerIcon = LazyKt.lazy(new Function0() { // from class: com.piaggio.bike.ui.maps.dealerlocator.DealerLocatorFragment$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DealerLocatorFragment.favoriteDealerIcon_delegate$lambda$0(this.f$0);
            }
        });
    }

    /* JADX INFO: compiled from: DealerLocatorFragment.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0007\u001a\u00020\bH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/piaggio/bike/ui/maps/dealerlocator/DealerLocatorFragment$Companion;", "", "<init>", "()V", "MY_PERMISSIONS_REQUEST_LOCATION", "", "MY_PERMISSIONS_BG_LOCATION", "newInstance", "Lcom/piaggio/bike/ui/maps/dealerlocator/DealerLocatorFragment;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final DealerLocatorFragment newInstance() {
            return new DealerLocatorFragment();
        }
    }

    private final DealerLocatorViewModel getViewModel() {
        return (DealerLocatorViewModel) this.viewModel.getValue();
    }

    private final BitmapDescriptor getDealerIcon() {
        return (BitmapDescriptor) this.dealerIcon.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BitmapDescriptor dealerIcon_delegate$lambda$0(DealerLocatorFragment dealerLocatorFragment) {
        Context contextRequireContext = dealerLocatorFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        BitmapDescriptor bitmapDescriptorFromBitmap = BitmapDescriptorFactory.fromBitmap(ContextExtensionKt.getBitmapFromDrawable(contextRequireContext, R.drawable.ic_poi_stores_on));
        Intrinsics.checkNotNullExpressionValue(bitmapDescriptorFromBitmap, "fromBitmap(...)");
        return bitmapDescriptorFromBitmap;
    }

    private final BitmapDescriptor getAssistanceIcon() {
        return (BitmapDescriptor) this.assistanceIcon.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BitmapDescriptor assistanceIcon_delegate$lambda$0(DealerLocatorFragment dealerLocatorFragment) {
        Context contextRequireContext = dealerLocatorFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        BitmapDescriptor bitmapDescriptorFromBitmap = BitmapDescriptorFactory.fromBitmap(ContextExtensionKt.getBitmapFromDrawable(contextRequireContext, R.drawable.ic_poi_mechanical_on));
        Intrinsics.checkNotNullExpressionValue(bitmapDescriptorFromBitmap, "fromBitmap(...)");
        return bitmapDescriptorFromBitmap;
    }

    private final BitmapDescriptor getFavoriteDealerIcon() {
        return (BitmapDescriptor) this.favoriteDealerIcon.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BitmapDescriptor favoriteDealerIcon_delegate$lambda$0(DealerLocatorFragment dealerLocatorFragment) {
        Context contextRequireContext = dealerLocatorFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        BitmapDescriptor bitmapDescriptorFromBitmap = BitmapDescriptorFactory.fromBitmap(ContextExtensionKt.getBitmapFromDrawable(contextRequireContext, R.drawable.ic_poi_mechanical_on_pref));
        Intrinsics.checkNotNullExpressionValue(bitmapDescriptorFromBitmap, "fromBitmap(...)");
        return bitmapDescriptorFromBitmap;
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void onFragmentCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        bindView();
        bindIndicatorEvent(getViewModel());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void bindView() {
        super.bindView();
        ((FragmentDealerLocatorBinding) getViewBinding()).dealerStoresButton.setChecked(false);
        ((FragmentDealerLocatorBinding) getViewBinding()).dealerStoresButton.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.piaggio.bike.ui.maps.dealerlocator.DealerLocatorFragment$$ExternalSyntheticLambda7
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                DealerLocatorFragment.bindView$lambda$0(this.f$0, compoundButton, z);
            }
        });
        ((FragmentDealerLocatorBinding) getViewBinding()).dealerAssistanceButton.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.piaggio.bike.ui.maps.dealerlocator.DealerLocatorFragment$$ExternalSyntheticLambda8
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                DealerLocatorFragment.bindView$lambda$1(this.f$0, compoundButton, z);
            }
        });
        SupportMapFragment supportMapFragmentNewInstance = SupportMapFragment.newInstance();
        getChildFragmentManager().beginTransaction().replace(R.id.container, supportMapFragmentNewInstance).commit();
        supportMapFragmentNewInstance.getMapAsync(this);
        this.mMapFragment = supportMapFragmentNewInstance;
        ((FragmentDealerLocatorBinding) getViewBinding()).dealerInfo.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.maps.dealerlocator.DealerLocatorFragment$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.showInfoBottomSheetDialog();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void bindView$lambda$0(DealerLocatorFragment dealerLocatorFragment, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
        ((FragmentDealerLocatorBinding) dealerLocatorFragment.getViewBinding()).dealerAssistanceButton.setChecked(!z);
        dealerLocatorFragment.reFetchDealers();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void bindView$lambda$1(DealerLocatorFragment dealerLocatorFragment, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
        ((FragmentDealerLocatorBinding) dealerLocatorFragment.getViewBinding()).dealerStoresButton.setChecked(!z);
        dealerLocatorFragment.reFetchDealers();
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void bindState() {
        final StateFlow<DealerLocatorViewModel.UiState> uiState = getViewModel().getUiState();
        FlowKt.launchIn(FlowKt.onEach(FlowKt.distinctUntilChanged(new Flow<List<? extends Dealer>>() { // from class: com.piaggio.bike.ui.maps.dealerlocator.DealerLocatorFragment$bindState$$inlined$mapNotNull$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super List<? extends Dealer>> flowCollector, Continuation continuation) {
                Object objCollect = uiState.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.maps.dealerlocator.DealerLocatorFragment$bindState$$inlined$mapNotNull$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.maps.dealerlocator.DealerLocatorFragment$bindState$$inlined$mapNotNull$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.maps.dealerlocator.DealerLocatorFragment$bindState$$inlined$mapNotNull$1$2", f = "DealerLocatorFragment.kt", i = {0, 0, 0, 0, 0, 0}, l = {52}, m = "emit", n = {"value", "$completion", "value", "$this$mapNotNull_u24lambda_u246", "transformed", "$i$a$-unsafeTransform-FlowKt__TransformKt$mapNotNull$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0"}, v = 2)
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = anonymousClass1.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        List<Dealer> filteredDealerList = ((DealerLocatorViewModel.UiState) obj).getFilteredDealerList();
                        if (filteredDealerList != null) {
                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                            anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(filteredDealerList);
                            anonymousClass1.I$0 = 0;
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(filteredDealerList, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        int i2 = anonymousClass1.I$0;
                        Object obj3 = anonymousClass1.L$2;
                        Object obj4 = anonymousClass1.L$0;
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }
        }), new AnonymousClass2(this)), LifecycleOwnerKt.getLifecycleScope(this));
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.maps.dealerlocator.DealerLocatorFragment$bindState$2, reason: invalid class name */
    /* JADX INFO: compiled from: DealerLocatorFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass2 extends AdaptedFunctionReference implements Function2<List<? extends Dealer>, Continuation<? super Unit>, Object>, SuspendFunction {
        AnonymousClass2(Object obj) {
            super(2, obj, DealerLocatorFragment.class, "showDealersMarkers", "showDealersMarkers(Ljava/util/List;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(List<? extends Dealer> list, Continuation<? super Unit> continuation) {
            return invoke2((List<Dealer>) list, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(List<Dealer> list, Continuation<? super Unit> continuation) {
            return DealerLocatorFragment.bindState$showDealersMarkers((DealerLocatorFragment) this.receiver, list, continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object bindState$showDealersMarkers(DealerLocatorFragment dealerLocatorFragment, List list, Continuation continuation) {
        dealerLocatorFragment.showDealersMarkers(list);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void reFetchDealers() {
        String code;
        boolean zIsChecked = ((FragmentDealerLocatorBinding) getViewBinding()).dealerStoresButton.isChecked();
        boolean zIsChecked2 = ((FragmentDealerLocatorBinding) getViewBinding()).dealerAssistanceButton.isChecked();
        Country country = DataManager.INSTANCE.getCountry();
        if (country == null || (code = country.getCode()) == null) {
            code = "";
        }
        String string = requireContext().getString(R.string.dealer_locator_brand);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        getViewModel().action(new DealerLocatorViewModel.UiAction.GetDealer(zIsChecked, zIsChecked2, code, string));
    }

    @Override // com.google.android.gms.maps.OnMapReadyCallback
    public void onMapReady(GoogleMap googleMap) {
        Intrinsics.checkNotNullParameter(googleMap, "googleMap");
        setupMap(googleMap);
        reFetchDealers();
        bindState();
    }

    @Override // androidx.fragment.app.Fragment
    @Deprecated(message = "Deprecated in Java")
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode != MY_PERMISSIONS_REQUEST_LOCATION) {
            return;
        }
        if (!(grantResults.length == 0) && grantResults[0] == 0) {
            if (ContextCompat.checkSelfPermission(requireContext(), LocationConstants.ANDROID_FINE_LOCATION_PERMISSION_STRING) == 0) {
                getPosition();
                return;
            }
            return;
        }
        updateCamera(this.mGoogleMap, this.defaultPosition);
    }

    @Override // com.google.maps.android.clustering.ClusterManager.OnClusterItemClickListener
    public boolean onClusterItemClick(DealerCluster dealerCluster) {
        Intrinsics.checkNotNullParameter(dealerCluster, "dealerCluster");
        updateCamera(this.mGoogleMap, dealerCluster.getMPosition());
        KeyEventDispatcher.Component activity = getActivity();
        MapInterface mapInterface = activity instanceof MapInterface ? (MapInterface) activity : null;
        if (mapInterface == null) {
            return true;
        }
        mapInterface.openDetails(dealerCluster.getDealer());
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showDealersMarkers(List<Dealer> dealerList) {
        String companyName;
        BitmapDescriptor dealerIcon;
        Timber.INSTANCE.d("showDealersMarkers: " + dealerList.size(), new Object[0]);
        if (this.mClusterManager == null) {
            return;
        }
        GoogleMap googleMap = this.mGoogleMap;
        if (googleMap != null) {
            googleMap.clear();
        }
        String preferredDealer = PersistentPreferences.INSTANCE.getPreferredDealer();
        if (preferredDealer.length() > 0) {
            Gson gsonCreate = new GsonBuilder().create();
            Intrinsics.checkNotNullExpressionValue(gsonCreate, "create(...)");
            companyName = ((Dealer) gsonCreate.fromJson(preferredDealer, new TypeToken<Dealer>() { // from class: com.piaggio.bike.ui.maps.dealerlocator.DealerLocatorFragment$showDealersMarkers$$inlined$fromJson$1
            }.getType())).getProperties().getCompanyName();
        } else {
            companyName = null;
        }
        ClusterManager<DealerCluster> clusterManager = this.mClusterManager;
        Intrinsics.checkNotNull(clusterManager);
        clusterManager.clearItems();
        for (Dealer dealer : dealerList) {
            if (Intrinsics.areEqual(companyName, dealer.getProperties().getCompanyName())) {
                dealerIcon = getFavoriteDealerIcon();
            } else if (((FragmentDealerLocatorBinding) getViewBinding()).dealerAssistanceButton.isChecked()) {
                dealerIcon = getAssistanceIcon();
            } else {
                dealerIcon = getDealerIcon();
            }
            ClusterManager<DealerCluster> clusterManager2 = this.mClusterManager;
            Intrinsics.checkNotNull(clusterManager2);
            clusterManager2.addItem(new DealerCluster(dealer, dealerIcon));
        }
        ClusterManager<DealerCluster> clusterManager3 = this.mClusterManager;
        Intrinsics.checkNotNull(clusterManager3);
        clusterManager3.cluster();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showInfoBottomSheetDialog() {
        ViewBottomInfoDealerLocatorBinding viewBottomInfoDealerLocatorBindingInflate = ViewBottomInfoDealerLocatorBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(viewBottomInfoDealerLocatorBindingInflate, "inflate(...)");
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(requireContext());
        bottomSheetDialog.setContentView(viewBottomInfoDealerLocatorBindingInflate.getRoot());
        bottomSheetDialog.show();
    }

    private final void setupMap(GoogleMap googleMap) {
        this.mGoogleMap = googleMap;
        googleMap.getUiSettings().setMyLocationButtonEnabled(true);
        googleMap.getUiSettings().setTiltGesturesEnabled(false);
        googleMap.getUiSettings().setMapToolbarEnabled(true);
        googleMap.getUiSettings().setRotateGesturesEnabled(false);
        setUpClusterer(googleMap);
        checkLocationPermissionBackground();
        if (checkLocationPermission()) {
            getPosition();
        }
    }

    private final void setUpClusterer(GoogleMap googleMap) {
        ClusterManager<DealerCluster> clusterManager = new ClusterManager<>(getContext(), googleMap);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        clusterManager.setRenderer(new DealerClusterRender(contextRequireContext, googleMap, clusterManager));
        clusterManager.setOnClusterItemClickListener(this);
        googleMap.setOnCameraIdleListener(clusterManager);
        googleMap.setOnMarkerClickListener(clusterManager);
        this.mClusterManager = clusterManager;
    }

    private final void getPosition() {
        FusedLocationProviderClient fusedLocationProviderClient = LocationServices.getFusedLocationProviderClient((Activity) requireActivity());
        Intrinsics.checkNotNullExpressionValue(fusedLocationProviderClient, "getFusedLocationProviderClient(...)");
        fusedLocationProviderClient.getLastLocation().addOnCompleteListener(new OnCompleteListener() { // from class: com.piaggio.bike.ui.maps.dealerlocator.DealerLocatorFragment$$ExternalSyntheticLambda6
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                DealerLocatorFragment.getPosition$lambda$0(this.f$0, task);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getPosition$lambda$0(DealerLocatorFragment dealerLocatorFragment, Task task) {
        LatLng latLng;
        Intrinsics.checkNotNullParameter(task, "task");
        if (task.isSuccessful() && task.getResult() != null) {
            Timber.INSTANCE.d("Position acquired", new Object[0]);
            GoogleMap googleMap = dealerLocatorFragment.mGoogleMap;
            if (googleMap != null) {
                googleMap.setMyLocationEnabled(true);
            }
            Object result = task.getResult();
            Intrinsics.checkNotNull(result);
            double latitude = ((Location) result).getLatitude();
            Object result2 = task.getResult();
            Intrinsics.checkNotNull(result2);
            latLng = new LatLng(latitude, ((Location) result2).getLongitude());
        } else {
            Timber.INSTANCE.d("location not found", new Object[0]);
            latLng = dealerLocatorFragment.defaultPosition;
        }
        dealerLocatorFragment.updateCamera(dealerLocatorFragment.mGoogleMap, latLng);
    }

    private final boolean checkLocationPermission() {
        if (ContextCompat.checkSelfPermission(requireContext(), LocationConstants.ANDROID_FINE_LOCATION_PERMISSION_STRING) == 0) {
            return true;
        }
        String string = getString(R.string.brand);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (shouldShowRequestPermissionRationale(LocationConstants.ANDROID_FINE_LOCATION_PERMISSION_STRING)) {
            new AlertDialog.Builder(requireContext()).setTitle(R.string.permission_location_explain_dialog_title).setMessage(getString(R.string.permission_location_explain_dialog_message, string)).setPositiveButton(R.string.common_ok, new DialogInterface.OnClickListener() { // from class: com.piaggio.bike.ui.maps.dealerlocator.DealerLocatorFragment$$ExternalSyntheticLambda0
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    DealerLocatorFragment.checkLocationPermission$lambda$0(this.f$0, dialogInterface, i);
                }
            }).setNegativeButton(R.string.cancel, (DialogInterface.OnClickListener) null).show();
            return false;
        }
        new AlertDialog.Builder(requireContext()).setTitle(R.string.permission_location_explain_dialog_title).setMessage(getString(R.string.permission_location_explain_dialog_message, string)).setPositiveButton(R.string.common_ok, new DialogInterface.OnClickListener() { // from class: com.piaggio.bike.ui.maps.dealerlocator.DealerLocatorFragment$$ExternalSyntheticLambda2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                DealerLocatorFragment.checkLocationPermission$lambda$1(this.f$0, dialogInterface, i);
            }
        }).setNegativeButton("Cancel", (DialogInterface.OnClickListener) null).show();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkLocationPermission$lambda$0(DealerLocatorFragment dealerLocatorFragment, DialogInterface dialogInterface, int i) {
        dealerLocatorFragment.requestPermissions(new String[]{LocationConstants.ANDROID_FINE_LOCATION_PERMISSION_STRING}, MY_PERMISSIONS_REQUEST_LOCATION);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkLocationPermission$lambda$1(DealerLocatorFragment dealerLocatorFragment, DialogInterface dialogInterface, int i) {
        dealerLocatorFragment.requestPermissions(new String[]{LocationConstants.ANDROID_FINE_LOCATION_PERMISSION_STRING}, MY_PERMISSIONS_REQUEST_LOCATION);
    }

    private final boolean checkLocationPermissionBackground() {
        if (ContextCompat.checkSelfPermission(requireContext(), LocationConstants.ANDROID_BACKGROUND_LOCATION_PERMISSION_STRING) == 0) {
            return true;
        }
        if (shouldShowRequestPermissionRationale(LocationConstants.ANDROID_BACKGROUND_LOCATION_PERMISSION_STRING)) {
            new AlertDialog.Builder(requireContext()).setTitle(R.string.permission_background_location_explain_dialog_title).setMessage(R.string.permission_background_location_explain_dialog_message).setPositiveButton(R.string.common_ok, new DialogInterface.OnClickListener() { // from class: com.piaggio.bike.ui.maps.dealerlocator.DealerLocatorFragment$$ExternalSyntheticLambda10
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    DealerLocatorFragment.checkLocationPermissionBackground$lambda$0(this.f$0, dialogInterface, i);
                }
            }).setNegativeButton(R.string.cancel, (DialogInterface.OnClickListener) null).show();
            return false;
        }
        new AlertDialog.Builder(requireContext()).setTitle(R.string.permission_background_location_explain_dialog_title).setMessage(R.string.permission_background_location_explain_dialog_message).setPositiveButton(R.string.common_ok, new DialogInterface.OnClickListener() { // from class: com.piaggio.bike.ui.maps.dealerlocator.DealerLocatorFragment$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                DealerLocatorFragment.checkLocationPermissionBackground$lambda$1(this.f$0, dialogInterface, i);
            }
        }).setNegativeButton("Cancel", (DialogInterface.OnClickListener) null).show();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkLocationPermissionBackground$lambda$0(DealerLocatorFragment dealerLocatorFragment, DialogInterface dialogInterface, int i) {
        dealerLocatorFragment.requestPermissions(new String[]{LocationConstants.ANDROID_BACKGROUND_LOCATION_PERMISSION_STRING}, 100);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkLocationPermissionBackground$lambda$1(DealerLocatorFragment dealerLocatorFragment, DialogInterface dialogInterface, int i) {
        dealerLocatorFragment.requestPermissions(new String[]{LocationConstants.ANDROID_BACKGROUND_LOCATION_PERMISSION_STRING}, 100);
    }

    private final void updateCamera(GoogleMap googleMap, LatLng latLng) {
        if (googleMap != null) {
            googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(latLng, 10.0f));
        }
    }

    /* JADX INFO: compiled from: DealerLocatorFragment.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u001c\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0014¨\u0006\u0010"}, d2 = {"Lcom/piaggio/bike/ui/maps/dealerlocator/DealerLocatorFragment$DealerClusterRender;", "Lcom/google/maps/android/clustering/view/DefaultClusterRenderer;", "Lcom/piaggio/bike/ui/maps/dealerlocator/DealerCluster;", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "map", "Lcom/google/android/gms/maps/GoogleMap;", "clusterManager", "Lcom/google/maps/android/clustering/ClusterManager;", "<init>", "(Landroid/content/Context;Lcom/google/android/gms/maps/GoogleMap;Lcom/google/maps/android/clustering/ClusterManager;)V", "onBeforeClusterItemRendered", "", "item", "markerOptions", "Lcom/google/android/gms/maps/model/MarkerOptions;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    private static final class DealerClusterRender extends DefaultClusterRenderer<DealerCluster> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DealerClusterRender(Context context, GoogleMap map, ClusterManager<DealerCluster> clusterManager) {
            super(context, map, clusterManager);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(map, "map");
            Intrinsics.checkNotNullParameter(clusterManager, "clusterManager");
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.maps.android.clustering.view.DefaultClusterRenderer
        public void onBeforeClusterItemRendered(DealerCluster item, MarkerOptions markerOptions) {
            super.onBeforeClusterItemRendered(item, markerOptions);
            if (markerOptions != null) {
                markerOptions.icon(item != null ? item.getIcon() : null);
            }
        }
    }
}
