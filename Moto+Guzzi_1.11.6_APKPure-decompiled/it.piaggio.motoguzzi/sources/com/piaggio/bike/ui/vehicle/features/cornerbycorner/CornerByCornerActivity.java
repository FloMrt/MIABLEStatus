package com.piaggio.bike.ui.vehicle.features.cornerbycorner;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.FragmentContainerView;
import androidx.lifecycle.FlowExtKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.PolylineOptions;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.textfield.TextInputEditText;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseActivity;
import com.piaggio.bike.connection.pmp4.PMP4Command;
import com.piaggio.bike.connection.pmp4.PMP4Manager;
import com.piaggio.bike.core.extension.MapsExt;
import com.piaggio.bike.core.extension.MapsExt__CXCMapsExtKt;
import com.piaggio.bike.core.extension.ViewExt__ViewExtKt;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.model.CircuitDetail;
import com.piaggio.bike.data.model.CircuitWaypoint;
import com.piaggio.bike.data.model.CornerByCornerSettingMarkerType;
import com.piaggio.bike.databinding.ActivityCornerByCornerBinding;
import com.piaggio.bike.databinding.DialogCxcEditNameBinding;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.circuits.CircuitsFragment;
import com.piaggio.bike.utils.extension.ActivityExtensionKt;
import com.piaggio.bike.utils.extension.ViewExtensionKt;
import dagger.hilt.android.AndroidEntryPoint;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;
import kotlinx.coroutines.flow.FlowKt;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;
import timber.log.Timber;

/* JADX INFO: compiled from: CornerByCornerActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0006\b\u0007\u0018\u0000 :2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001:B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u001d\u001a\u00020\u000e2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\b\u0010 \u001a\u00020\u000eH\u0014J\b\u0010!\u001a\u00020\u000eH\u0014J\b\u0010\"\u001a\u00020\u000eH\u0014J\b\u0010#\u001a\u00020\u000eH\u0016J\b\u0010$\u001a\u00020\u000eH\u0016J2\u0010%\u001a\u00020\u000e2\b\u0010&\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010'\u001a\u00020\u001a2\u0016\b\u0002\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\fJ\u000e\u0010)\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020\u001aJ\b\u0010+\u001a\u00020\u000eH\u0002J\u0010\u0010,\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020.H\u0002J\u000e\u0010/\u001a\u00020\u000e2\u0006\u00100\u001a\u00020\u001cJ\u0010\u00101\u001a\u00020\u000e2\u0006\u00102\u001a\u00020\u001cH\u0002J\u0010\u00103\u001a\u00020\r2\u0006\u00104\u001a\u000205H\u0002J\u000e\u00106\u001a\u00020\u000e2\u0006\u00107\u001a\u00020\rJ\u0010\u00108\u001a\u00020\u001a2\u0006\u00109\u001a\u00020\rH\u0002R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006;"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/CornerByCornerActivity;", "Lcom/piaggio/bike/base/BaseViewBindingActivity;", "Lcom/piaggio/bike/databinding/ActivityCornerByCornerBinding;", "<init>", "()V", "viewModel", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/CornerByCornerViewModel;", "getViewModel", "()Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/CornerByCornerViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "titleEditCallback", "Lkotlin/Function1;", "", "", "dateFormatter", "Ljava/text/SimpleDateFormat;", "mapFragment", "Lcom/google/android/gms/maps/SupportMapFragment;", "googleMap", "Lcom/google/android/gms/maps/GoogleMap;", "sectionMarkers", "", "Lcom/google/android/gms/maps/model/Marker;", "debugSectionMarkers", "isDrawnCircuit", "", "selectedIndex", "", "onActivityCreated", "savedInstanceState", "Landroid/os/Bundle;", "onPause", "onResume", "onDestroy", "bindView", "bindState", "setToolbarTitle", "title", "editable", "onEdit", "showFullScreen", "isShown", "initGoogleMap", "drawCircuit", "circuitDetail", "Lcom/piaggio/bike/data/model/CircuitDetail;", "selectSectionSettingAt", "position", "showTabInfo", "tabIndex", "formatLapTime", "milliseconds", "", "showEditTitleDialog", "oldTitle", "isValidName", "name", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class CornerByCornerActivity extends Hilt_CornerByCornerActivity<ActivityCornerByCornerBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final SimpleDateFormat dateFormatter;
    private final List<Marker> debugSectionMarkers;
    private GoogleMap googleMap;
    private boolean isDrawnCircuit;
    private SupportMapFragment mapFragment;
    private final List<Marker> sectionMarkers;
    private int selectedIndex;
    private Function1<? super String, Unit> titleEditCallback;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    /* JADX INFO: compiled from: CornerByCornerActivity.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CornerByCornerSettingMarkerType.values().length];
            try {
                iArr[CornerByCornerSettingMarkerType.FL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CornerByCornerSettingMarkerType.I1.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CornerByCornerSettingMarkerType.I2.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CornerByCornerSettingMarkerType.I3.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @JvmStatic
    public static final Intent newInstance(Context context) {
        return INSTANCE.newInstance(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ ActivityCornerByCornerBinding access$getViewBinding(CornerByCornerActivity cornerByCornerActivity) {
        return (ActivityCornerByCornerBinding) cornerByCornerActivity.getViewBinding();
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.cornerbycorner.CornerByCornerActivity$1, reason: invalid class name */
    /* JADX INFO: compiled from: CornerByCornerActivity.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<LayoutInflater, ActivityCornerByCornerBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(1, ActivityCornerByCornerBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;)Lcom/piaggio/bike/databinding/ActivityCornerByCornerBinding;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final ActivityCornerByCornerBinding invoke(LayoutInflater p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ActivityCornerByCornerBinding.inflate(p0);
        }
    }

    public CornerByCornerActivity() {
        super(AnonymousClass1.INSTANCE);
        final CornerByCornerActivity cornerByCornerActivity = this;
        final Function0 function0 = null;
        this.viewModel = new ViewModelLazy(Reflection.getOrCreateKotlinClass(CornerByCornerViewModel.class), new Function0<ViewModelStore>() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.CornerByCornerActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return cornerByCornerActivity.getViewModelStore();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.CornerByCornerActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return cornerByCornerActivity.getDefaultViewModelProviderFactory();
            }
        }, new Function0<CreationExtras>() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.CornerByCornerActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function1 = function0;
                return (function1 == null || (creationExtras = (CreationExtras) function1.invoke()) == null) ? cornerByCornerActivity.getDefaultViewModelCreationExtras() : creationExtras;
            }
        });
        this.dateFormatter = new SimpleDateFormat("MMMM dd, yyyy 'at' hh:mm a", Locale.getDefault());
        this.sectionMarkers = new ArrayList();
        this.debugSectionMarkers = new ArrayList();
    }

    private final CornerByCornerViewModel getViewModel() {
        return (CornerByCornerViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: compiled from: CornerByCornerActivity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/CornerByCornerActivity$Companion;", "", "<init>", "()V", "newInstance", "Landroid/content/Intent;", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final Intent newInstance(Context context) {
            return new Intent(context, (Class<?>) CornerByCornerActivity.class);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseViewBindingActivity
    public void onActivityCreated(Bundle savedInstanceState) {
        if (savedInstanceState == null) {
            ActivityExtensionKt.replaceFragment$default(this, R.id.container, CircuitsFragment.INSTANCE.newInstance(), null, 0, 0, 0, 0, false, 252, null);
        }
        setSupportActionBar(((ActivityCornerByCornerBinding) getViewBinding()).toolbarLayout.toolbarWithLabel);
        enableHomeAsUpNavigation(true);
        super.onActivityCreated(savedInstanceState);
        MaterialToolbar toolbarWithLabel = ((ActivityCornerByCornerBinding) getViewBinding()).toolbarLayout.toolbarWithLabel;
        Intrinsics.checkNotNullExpressionValue(toolbarWithLabel, "toolbarWithLabel");
        spacingWithStatusBar(toolbarWithLabel, true);
        FragmentContainerView container = ((ActivityCornerByCornerBinding) getViewBinding()).container;
        Intrinsics.checkNotNullExpressionValue(container, "container");
        BaseActivity.spacingWithNavigationBar$default(this, container, false, 2, null);
        initGoogleMap();
        final PMP4Manager pMP4Manager = DataManager.INSTANCE.getPMP4Manager();
        new Timer().schedule(new TimerTask() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.CornerByCornerActivity.onActivityCreated.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                PMP4Manager pMP4Manager2 = pMP4Manager;
                if (pMP4Manager2 != null) {
                    PMP4Manager.sendCommand$default(pMP4Manager2, PMP4Command.REAL_OFF, null, null, false, null, 30, null);
                }
                PMP4Manager pMP4Manager3 = pMP4Manager;
                if (pMP4Manager3 != null) {
                    PMP4Manager.sendCommand$default(pMP4Manager3, PMP4Command.FTP, null, null, true, null, 16, null);
                }
            }
        }, 500L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        Timber.INSTANCE.d("[PMP4] Backed out of circuits page", new Object[0]);
        if (((ActivityCornerByCornerBinding) getViewBinding()).container.getFragment() instanceof CircuitsFragment) {
            Timber.INSTANCE.d("[PMP4] Turning live tracking back on", new Object[0]);
            PMP4Manager pMP4Manager = DataManager.INSTANCE.getPMP4Manager();
            if (pMP4Manager != null) {
                PMP4Manager.sendCommand$default(pMP4Manager, PMP4Command.QUIT_FTP, null, null, false, null, 30, null);
            }
            if (pMP4Manager != null) {
                PMP4Manager.sendCommand$default(pMP4Manager, PMP4Command.REAL_ON, null, null, true, null, 16, null);
            }
        }
        SupportMapFragment supportMapFragment = this.mapFragment;
        if (supportMapFragment != null) {
            supportMapFragment.onPause();
        }
    }

    @Override // com.piaggio.bike.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        SupportMapFragment supportMapFragment = this.mapFragment;
        if (supportMapFragment != null) {
            supportMapFragment.onResume();
        }
    }

    @Override // com.piaggio.bike.ui.vehicle.features.cornerbycorner.Hilt_CornerByCornerActivity, com.piaggio.bike.base.BaseViewBindingActivity, com.piaggio.bike.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        this.isDrawnCircuit = false;
        SupportMapFragment supportMapFragment = this.mapFragment;
        if (supportMapFragment != null) {
            supportMapFragment.onDestroyView();
        }
        this.googleMap = null;
        super.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseViewBindingActivity
    public void bindView() {
        ImageView ivEdit = ((ActivityCornerByCornerBinding) getViewBinding()).toolbarLayout.ivEdit;
        Intrinsics.checkNotNullExpressionValue(ivEdit, "ivEdit");
        ViewExt__ViewExtKt.singleClick$default(ivEdit, false, new Function1() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.CornerByCornerActivity$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CornerByCornerActivity.bindView$lambda$0(this.f$0, (View) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit bindView$lambda$0(CornerByCornerActivity cornerByCornerActivity, View it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        cornerByCornerActivity.showEditTitleDialog(((ActivityCornerByCornerBinding) cornerByCornerActivity.getViewBinding()).toolbarLayout.tvName.getText().toString());
        return Unit.INSTANCE;
    }

    @Override // com.piaggio.bike.base.BaseViewBindingActivity
    public void bindState() {
        super.bindState();
        CornerByCornerActivity cornerByCornerActivity = this;
        FlowKt.launchIn(FlowKt.onEach(FlowExtKt.flowWithLifecycle(getViewModel().getState(), cornerByCornerActivity.getLifecycle(), Lifecycle.State.RESUMED), new CornerByCornerActivity$bindState$$inlined$collectIn$default$1(null, this)), LifecycleOwnerKt.getLifecycleScope(cornerByCornerActivity));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void setToolbarTitle$default(CornerByCornerActivity cornerByCornerActivity, String str, boolean z, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            function1 = null;
        }
        cornerByCornerActivity.setToolbarTitle(str, z, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setToolbarTitle(String title, boolean editable, Function1<? super String, Unit> onEdit) {
        if (title == null) {
            ((ActivityCornerByCornerBinding) getViewBinding()).toolbarLayout.toolbarLogo.setVisibility(0);
            ((ActivityCornerByCornerBinding) getViewBinding()).toolbarLayout.toolbarTitle.setVisibility(8);
            ((ActivityCornerByCornerBinding) getViewBinding()).toolbarLayout.toolbarTitle.setText("");
            ((ActivityCornerByCornerBinding) getViewBinding()).toolbarLayout.clCircuitName.setVisibility(8);
        } else if (editable) {
            ((ActivityCornerByCornerBinding) getViewBinding()).toolbarLayout.toolbarLogo.setVisibility(8);
            ((ActivityCornerByCornerBinding) getViewBinding()).toolbarLayout.toolbarTitle.setVisibility(8);
            ((ActivityCornerByCornerBinding) getViewBinding()).toolbarLayout.clCircuitName.setVisibility(0);
            ((ActivityCornerByCornerBinding) getViewBinding()).toolbarLayout.tvName.setText(title);
        } else {
            ((ActivityCornerByCornerBinding) getViewBinding()).toolbarLayout.toolbarLogo.setVisibility(8);
            ((ActivityCornerByCornerBinding) getViewBinding()).toolbarLayout.toolbarTitle.setVisibility(0);
            ((ActivityCornerByCornerBinding) getViewBinding()).toolbarLayout.toolbarTitle.setText(title);
            ((ActivityCornerByCornerBinding) getViewBinding()).toolbarLayout.clCircuitName.setVisibility(8);
        }
        this.titleEditCallback = onEdit;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void showFullScreen(boolean isShown) {
        AppBarLayout root = ((ActivityCornerByCornerBinding) getViewBinding()).toolbarLayout.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setVisibility(isShown ? 0 : 8);
        FrameLayout tabInfoContainer = ((ActivityCornerByCornerBinding) getViewBinding()).tabInfoContainer;
        Intrinsics.checkNotNullExpressionValue(tabInfoContainer, "tabInfoContainer");
        tabInfoContainer.setVisibility(isShown ? 0 : 8);
    }

    private final void initGoogleMap() {
        SupportMapFragment supportMapFragmentNewInstance = SupportMapFragment.newInstance();
        getSupportFragmentManager().beginTransaction().replace(R.id.googleMapContainer, supportMapFragmentNewInstance).commit();
        supportMapFragmentNewInstance.getMapAsync(new OnMapReadyCallback() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.CornerByCornerActivity$$ExternalSyntheticLambda4
            @Override // com.google.android.gms.maps.OnMapReadyCallback
            public final void onMapReady(GoogleMap googleMap) {
                CornerByCornerActivity.initGoogleMap$lambda$0$0(this.f$0, googleMap);
            }
        });
        this.mapFragment = supportMapFragmentNewInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initGoogleMap$lambda$0$0(CornerByCornerActivity cornerByCornerActivity, GoogleMap googleMap) {
        Intrinsics.checkNotNullParameter(googleMap, "googleMap");
        googleMap.getUiSettings().setMyLocationButtonEnabled(false);
        googleMap.getUiSettings().setTiltGesturesEnabled(false);
        googleMap.getUiSettings().setMapToolbarEnabled(false);
        googleMap.getUiSettings().setCompassEnabled(false);
        googleMap.getUiSettings().setRotateGesturesEnabled(false);
        googleMap.setMapType(2);
        cornerByCornerActivity.googleMap = googleMap;
    }

    private static final void initGoogleMap$lambda$0$0$0(CornerByCornerActivity cornerByCornerActivity, LatLng it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        for (Marker marker : cornerByCornerActivity.sectionMarkers) {
            marker.setVisible(!marker.isVisible());
        }
        for (Marker marker2 : cornerByCornerActivity.debugSectionMarkers) {
            marker2.setVisible(!marker2.isVisible());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void drawCircuit(CircuitDetail circuitDetail) {
        Marker markerAddMarker;
        PolylineOptions polylineOptionsJointType = new PolylineOptions().width(10.0f).color(-1).geodesic(true).jointType(2);
        Intrinsics.checkNotNullExpressionValue(polylineOptionsJointType, "jointType(...)");
        LatLngBounds.Builder builder = new LatLngBounds.Builder();
        ArrayList<CircuitWaypoint> arrayList = new ArrayList();
        for (CircuitWaypoint circuitWaypoint : circuitDetail.getWaypoints()) {
            Integer type = circuitWaypoint.getType();
            if (type != null) {
                type.intValue();
            }
            arrayList.add(circuitWaypoint);
        }
        for (CircuitWaypoint circuitWaypoint2 : arrayList) {
            LatLng latLng = new LatLng(circuitWaypoint2.getLat(), circuitWaypoint2.getLong());
            builder.include(latLng);
            polylineOptionsJointType.add(latLng);
        }
        Iterator<T> it2 = circuitDetail.getWaypoints().iterator();
        int i = 0;
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            CircuitWaypoint circuitWaypoint3 = (CircuitWaypoint) it2.next();
            CornerByCornerSettingMarkerType.Companion companion = CornerByCornerSettingMarkerType.INSTANCE;
            Integer type2 = circuitWaypoint3.getType();
            Intrinsics.checkNotNull(type2);
            int i2 = WhenMappings.$EnumSwitchMapping$0[companion.fromValue(type2.intValue()).ordinal()];
            if (i2 == 1) {
                MarkerOptions markerOptionsIcon = new MarkerOptions().position(new LatLng(circuitWaypoint3.getLat(), circuitWaypoint3.getLong())).anchor(0.0f, 0.7f).icon(BitmapDescriptorFactory.fromBitmap(MapsExt.createCXCFlagMarkerIcon(this)));
                float heading = (float) circuitDetail.getHeading();
                Double heading2 = circuitWaypoint3.getHeading();
                MarkerOptions markerOptionsRotation = markerOptionsIcon.rotation(heading + (heading2 != null ? (float) heading2.doubleValue() : 0.0f) + 90.0f);
                Intrinsics.checkNotNullExpressionValue(markerOptionsRotation, "rotation(...)");
                GoogleMap googleMap = this.googleMap;
                if (googleMap != null) {
                    googleMap.addMarker(markerOptionsRotation);
                }
            } else if (i2 != 2 && i2 != 3 && i2 != 4 && DataManager.INSTANCE.checkCornerByCornerUIState().isCornerFeatureEnabled()) {
                i++;
                MarkerOptions markerOptionsVisible = new MarkerOptions().position(new LatLng(circuitWaypoint3.getLat(), circuitWaypoint3.getLong())).icon(BitmapDescriptorFactory.fromBitmap(MapsExt__CXCMapsExtKt.createCXCTextMarkerIcon$default(this, String.valueOf(i), false, 2, null))).visible(true);
                Intrinsics.checkNotNullExpressionValue(markerOptionsVisible, "visible(...)");
                GoogleMap googleMap2 = this.googleMap;
                if (googleMap2 != null && (markerAddMarker = googleMap2.addMarker(markerOptionsVisible)) != null) {
                    this.sectionMarkers.add(markerAddMarker);
                }
            }
        }
        LatLngBounds latLngBoundsBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(latLngBoundsBuild, "build(...)");
        CameraPosition cameraPosition = new CameraPosition(latLngBoundsBuild.getCenter(), 14.0f, 0.0f, (float) circuitDetail.getHeading());
        GoogleMap googleMap3 = this.googleMap;
        if (googleMap3 != null) {
            googleMap3.animateCamera(CameraUpdateFactory.newCameraPosition(cameraPosition));
        }
        this.isDrawnCircuit = true;
    }

    public final void selectSectionSettingAt(int position) {
        int i = this.selectedIndex;
        if (i != position) {
            if (i != -1) {
                this.sectionMarkers.get(this.selectedIndex).setIcon(BitmapDescriptorFactory.fromBitmap(MapsExt.createCXCTextMarkerIcon(this, String.valueOf(i + 1), false)));
            }
            this.selectedIndex = position;
        }
        int i2 = this.selectedIndex;
        if (i2 != -1) {
            this.sectionMarkers.get(this.selectedIndex).setIcon(BitmapDescriptorFactory.fromBitmap(MapsExt.createCXCTextMarkerIcon(this, String.valueOf(i2 + 1), true)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void showTabInfo(int tabIndex) {
        if (tabIndex == 0) {
            ((ActivityCornerByCornerBinding) getViewBinding()).googleMapContainer.setVisibility(0);
            ((ActivityCornerByCornerBinding) getViewBinding()).llBestLapTime.setVisibility(8);
            ((ActivityCornerByCornerBinding) getViewBinding()).llUpload.setVisibility(8);
        } else if (tabIndex == 1) {
            ((ActivityCornerByCornerBinding) getViewBinding()).googleMapContainer.setVisibility(8);
            ((ActivityCornerByCornerBinding) getViewBinding()).llBestLapTime.setVisibility(0);
            ((ActivityCornerByCornerBinding) getViewBinding()).llUpload.setVisibility(8);
        } else {
            if (tabIndex != 2) {
                return;
            }
            ((ActivityCornerByCornerBinding) getViewBinding()).googleMapContainer.setVisibility(8);
            ((ActivityCornerByCornerBinding) getViewBinding()).llBestLapTime.setVisibility(8);
            ((ActivityCornerByCornerBinding) getViewBinding()).llUpload.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String formatLapTime(long milliseconds) {
        long j = 1000;
        long j2 = milliseconds / j;
        long j3 = 60;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%02d:%02d.%03d", Arrays.copyOf(new Object[]{Long.valueOf(j2 / j3), Long.valueOf(j2 % j3), Long.valueOf(milliseconds % j)}, 3));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final void showEditTitleDialog(String oldTitle) {
        Intrinsics.checkNotNullParameter(oldTitle, "oldTitle");
        CornerByCornerActivity cornerByCornerActivity = this;
        final DialogCxcEditNameBinding dialogCxcEditNameBindingInflate = DialogCxcEditNameBinding.inflate(LayoutInflater.from(cornerByCornerActivity));
        Intrinsics.checkNotNullExpressionValue(dialogCxcEditNameBindingInflate, "inflate(...)");
        final AlertDialog alertDialogCreate = new MaterialAlertDialogBuilder(cornerByCornerActivity).setView((View) dialogCxcEditNameBindingInflate.getRoot()).setCancelable(false).create();
        Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
        if (Intrinsics.areEqual(oldTitle, "unnamed")) {
            dialogCxcEditNameBindingInflate.tvCounter.setText("3/3");
        } else {
            dialogCxcEditNameBindingInflate.tvCounter.setText(oldTitle.length() + "/3");
        }
        dialogCxcEditNameBindingInflate.etName.setText(oldTitle);
        TextInputEditText etName = dialogCxcEditNameBindingInflate.etName;
        Intrinsics.checkNotNullExpressionValue(etName, "etName");
        etName.addTextChangedListener(new TextWatcher() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.CornerByCornerActivity$showEditTitleDialog$$inlined$doAfterTextChanged$1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text, int start, int before, int count) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                dialogCxcEditNameBindingInflate.tvCounter.setText(String.valueOf(s).length() + "/3");
                if (!this.isValidName(String.valueOf(s)) || String.valueOf(s).length() == 0) {
                    dialogCxcEditNameBindingInflate.tvErrorMsg.setVisibility(0);
                    TextView tvConfirm = dialogCxcEditNameBindingInflate.tvConfirm;
                    Intrinsics.checkNotNullExpressionValue(tvConfirm, "tvConfirm");
                    ViewExtensionKt.disable(tvConfirm);
                    dialogCxcEditNameBindingInflate.tvConfirm.setAlpha(0.3f);
                    return;
                }
                if (String.valueOf(s).length() > 3) {
                    TextView tvConfirm2 = dialogCxcEditNameBindingInflate.tvConfirm;
                    Intrinsics.checkNotNullExpressionValue(tvConfirm2, "tvConfirm");
                    ViewExtensionKt.disable(tvConfirm2);
                    dialogCxcEditNameBindingInflate.tvConfirm.setAlpha(0.3f);
                    return;
                }
                dialogCxcEditNameBindingInflate.tvErrorMsg.setVisibility(8);
                TextView tvConfirm3 = dialogCxcEditNameBindingInflate.tvConfirm;
                Intrinsics.checkNotNullExpressionValue(tvConfirm3, "tvConfirm");
                ViewExtensionKt.enable(tvConfirm3);
                dialogCxcEditNameBindingInflate.tvConfirm.setAlpha(1.0f);
            }
        });
        TextView tvCancel = dialogCxcEditNameBindingInflate.tvCancel;
        Intrinsics.checkNotNullExpressionValue(tvCancel, "tvCancel");
        ViewExt__ViewExtKt.singleClick$default(tvCancel, false, new Function1() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.CornerByCornerActivity$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CornerByCornerActivity.showEditTitleDialog$lambda$1(alertDialogCreate, (View) obj);
            }
        }, 1, null);
        TextView tvConfirm = dialogCxcEditNameBindingInflate.tvConfirm;
        Intrinsics.checkNotNullExpressionValue(tvConfirm, "tvConfirm");
        ViewExt__ViewExtKt.singleClick$default(tvConfirm, false, new Function1() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.CornerByCornerActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CornerByCornerActivity.showEditTitleDialog$lambda$2(dialogCxcEditNameBindingInflate, this, alertDialogCreate, (View) obj);
            }
        }, 1, null);
        alertDialogCreate.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.CornerByCornerActivity$$ExternalSyntheticLambda2
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                CornerByCornerActivity.showEditTitleDialog$lambda$3(dialogCxcEditNameBindingInflate, dialogInterface);
            }
        });
        alertDialogCreate.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showEditTitleDialog$lambda$1(AlertDialog alertDialog, View it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        alertDialog.dismiss();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit showEditTitleDialog$lambda$2(DialogCxcEditNameBinding dialogCxcEditNameBinding, CornerByCornerActivity cornerByCornerActivity, AlertDialog alertDialog, View it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        ((ActivityCornerByCornerBinding) cornerByCornerActivity.getViewBinding()).toolbarLayout.tvName.setText(String.valueOf(dialogCxcEditNameBinding.etName.getText()));
        Function1<? super String, Unit> function1 = cornerByCornerActivity.titleEditCallback;
        if (function1 != null) {
            function1.invoke(((ActivityCornerByCornerBinding) cornerByCornerActivity.getViewBinding()).toolbarLayout.tvName.getText().toString());
        }
        alertDialog.dismiss();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showEditTitleDialog$lambda$3(DialogCxcEditNameBinding dialogCxcEditNameBinding, DialogInterface dialogInterface) {
        TextInputEditText etName = dialogCxcEditNameBinding.etName;
        Intrinsics.checkNotNullExpressionValue(etName, "etName");
        ViewExtensionKt.showKeyboard(etName);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isValidName(String name) {
        return new Regex("^[a-zA-Z0-9]+$").matches(name);
    }
}
