package com.piaggio.bike.ui.vehicle.pairing.discover;

import android.bluetooth.le.ScanResult;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseFragment;
import com.piaggio.bike.base.BaseViewBindingFragment;
import com.piaggio.bike.data.service.VehicleService;
import com.piaggio.bike.data.vehicle.VehicleModel;
import com.piaggio.bike.databinding.FragmentVehiclePairingDiscoverBinding;
import com.piaggio.bike.ui.commons.DialogSettings;
import com.piaggio.bike.ui.commons.DialogsKt;
import com.piaggio.bike.ui.vehicle.pairing.PairingActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: ConnectionPairingFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 52\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003456B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\fH\u0016J\b\u0010\u0015\u001a\u00020\fH\u0016J\b\u0010\u0016\u001a\u00020\fH\u0016J\b\u0010\u0017\u001a\u00020\fH\u0016J\b\u0010\u0018\u001a\u00020\fH\u0016J\u0012\u0010\u0019\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\r\u0010\u001a\u001a\u00020\fH\u0000¢\u0006\u0002\b\u001bJ\r\u0010\u001c\u001a\u00020\fH\u0000¢\u0006\u0002\b\u001dJ\u0015\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020 H\u0000¢\u0006\u0002\b!J\r\u0010\"\u001a\u00020\fH\u0000¢\u0006\u0002\b#J\r\u0010$\u001a\u00020\fH\u0000¢\u0006\u0002\b%J\u001b\u0010&\u001a\u00020\f2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020)0(H\u0000¢\u0006\u0002\b*J\r\u0010+\u001a\u00020\fH\u0000¢\u0006\u0002\b,J!\u0010-\u001a\u00020\f2\b\u0010.\u001a\u0004\u0018\u00010/2\b\u00100\u001a\u0004\u0018\u00010 H\u0000¢\u0006\u0002\b1J\u0016\u00102\u001a\u00020\f2\f\u0010'\u001a\b\u0012\u0004\u0012\u0002030(H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/pairing/discover/ConnectionPairingFragment;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentVehiclePairingDiscoverBinding;", "<init>", "()V", "containerId", "", "presenter", "Lcom/piaggio/bike/ui/vehicle/pairing/discover/ConnectionPairingPresenter;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/piaggio/bike/ui/vehicle/pairing/discover/ConnectionPairingFragment$OnFragmentInterface;", "onViewCreated", "", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "onAttach", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "onDetach", "onStart", "onStop", "onResume", "onPause", "onCreate", "showConnectIssueDialog", "showConnectIssueDialog$app_motoguzziRelease", "showDBCNotFoundMessage", "showDBCNotFoundMessage$app_motoguzziRelease", "setupViews", "modelName", "", "setupViews$app_motoguzziRelease", "onDiscoveryStarted", "onDiscoveryStarted$app_motoguzziRelease", "onVehicleFound", "onVehicleFound$app_motoguzziRelease", "onVehicleListFound", "vehicleList", "", "Landroid/bluetooth/le/ScanResult;", "onVehicleListFound$app_motoguzziRelease", "onVehicleNotFound", "onVehicleNotFound$app_motoguzziRelease", "goToVehicleSave", DeviceRequestsHelper.DEVICE_INFO_MODEL, "Lcom/piaggio/bike/data/vehicle/VehicleModel;", "vehicleSerial", "goToVehicleSave$app_motoguzziRelease", "showVehicleSelectionDialog", "Lcom/piaggio/bike/ui/vehicle/pairing/discover/ConnectionPairingFragment$VehicleScanResult;", "OnFragmentInterface", "Companion", "VehicleScanResult", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ConnectionPairingFragment extends BaseViewBindingFragment<FragmentVehiclePairingDiscoverBinding> {
    private static final String ARG_SHOW_CLOSE = "arg_show_close";
    private static final String ARG_VEHICLE_CONNECTION_FROM_SCREEN = "vehicleConnectionFromScreen";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String KEY_MODEL = "MODEL";
    private int containerId;
    private OnFragmentInterface listener;
    private ConnectionPairingPresenter presenter;

    /* JADX INFO: compiled from: ConnectionPairingFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/pairing/discover/ConnectionPairingFragment$OnFragmentInterface;", "", "onVehicleFound", "", "vehicleModel", "Lcom/piaggio/bike/data/vehicle/VehicleModel;", VehicleService.EXTRA_VEHICLE_SERIAL, "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface OnFragmentInterface {
        void onVehicleFound(VehicleModel vehicleModel, String serial);
    }

    @JvmStatic
    public static final ConnectionPairingFragment newInstance(VehicleModel vehicleModel, int i, boolean z) {
        return INSTANCE.newInstance(vehicleModel, i, z);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.pairing.discover.ConnectionPairingFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: ConnectionPairingFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentVehiclePairingDiscoverBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentVehiclePairingDiscoverBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentVehiclePairingDiscoverBinding;", 0);
        }

        public final FragmentVehiclePairingDiscoverBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentVehiclePairingDiscoverBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentVehiclePairingDiscoverBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public ConnectionPairingFragment() {
        super(AnonymousClass1.INSTANCE);
    }

    /* JADX INFO: compiled from: ConnectionPairingFragment.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/pairing/discover/ConnectionPairingFragment$Companion;", "", "<init>", "()V", "KEY_MODEL", "", "ARG_VEHICLE_CONNECTION_FROM_SCREEN", "ARG_SHOW_CLOSE", "newInstance", "Lcom/piaggio/bike/ui/vehicle/pairing/discover/ConnectionPairingFragment;", "vehicleModel", "Lcom/piaggio/bike/data/vehicle/VehicleModel;", "container", "", "showCloseButton", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ ConnectionPairingFragment newInstance$default(Companion companion, VehicleModel vehicleModel, int i, boolean z, int i2, Object obj) {
            if ((i2 & 4) != 0) {
                z = false;
            }
            return companion.newInstance(vehicleModel, i, z);
        }

        @JvmStatic
        public final ConnectionPairingFragment newInstance(VehicleModel vehicleModel, int container, boolean showCloseButton) {
            Intrinsics.checkNotNullParameter(vehicleModel, "vehicleModel");
            ConnectionPairingFragment connectionPairingFragment = new ConnectionPairingFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(ConnectionPairingFragment.KEY_MODEL, vehicleModel);
            bundle.putInt(ConnectionPairingFragment.ARG_VEHICLE_CONNECTION_FROM_SCREEN, container);
            bundle.putBoolean(ConnectionPairingFragment.ARG_SHOW_CLOSE, showCloseButton);
            connectionPairingFragment.setArguments(bundle);
            return connectionPairingFragment;
        }
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment, com.piaggio.bike.base.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        ConnectionPairingPresenter connectionPairingPresenter = null;
        VehicleModel vehicleModel = arguments != null ? (VehicleModel) arguments.getParcelable(KEY_MODEL) : null;
        if (!(vehicleModel instanceof VehicleModel)) {
            vehicleModel = null;
        }
        this.presenter = new ConnectionPairingPresenter(this, vehicleModel);
        FragmentActivity activity = getActivity();
        PairingActivity pairingActivity = activity instanceof PairingActivity ? (PairingActivity) activity : null;
        if (pairingActivity != null) {
            pairingActivity.showToolbar(false);
        }
        ConnectionPairingPresenter connectionPairingPresenter2 = this.presenter;
        if (connectionPairingPresenter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
        } else {
            connectionPairingPresenter = connectionPairingPresenter2;
        }
        connectionPairingPresenter.start();
        requestBluetoothPermission();
        getViewBinding().vehiclePairingDiscoverNext.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.vehicle.pairing.discover.ConnectionPairingFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ConnectionPairingFragment.onViewCreated$lambda$0(this.f$0, view2);
            }
        });
        getViewBinding().vehiclePairingDiscoverOpenBluetooth.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.vehicle.pairing.discover.ConnectionPairingFragment$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ConnectionPairingFragment.onViewCreated$lambda$1(this.f$0, view2);
            }
        });
        getViewBinding().vehiclePairingDiscoverDiscover.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.vehicle.pairing.discover.ConnectionPairingFragment$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ConnectionPairingFragment.onViewCreated$lambda$2(this.f$0, view2);
            }
        });
        ImageView imageView = getViewBinding().ivClose;
        Bundle arguments2 = getArguments();
        if (arguments2 != null && arguments2.getBoolean(ARG_SHOW_CLOSE)) {
            getViewBinding().ivClose.setVisibility(0);
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.vehicle.pairing.discover.ConnectionPairingFragment$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ConnectionPairingFragment.onViewCreated$lambda$3$0(this.f$0, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$0(ConnectionPairingFragment connectionPairingFragment, View view) {
        ConnectionPairingPresenter connectionPairingPresenter = connectionPairingFragment.presenter;
        if (connectionPairingPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            connectionPairingPresenter = null;
        }
        connectionPairingPresenter.onForwardClick();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$1(ConnectionPairingFragment connectionPairingFragment, View view) {
        ConnectionPairingPresenter connectionPairingPresenter = connectionPairingFragment.presenter;
        if (connectionPairingPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            connectionPairingPresenter = null;
        }
        connectionPairingPresenter.onOpenBluetoothClick();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$2(ConnectionPairingFragment connectionPairingFragment, View view) {
        Context contextRequireContext = connectionPairingFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        if (connectionPairingFragment.showMissingBluetoothPermissionDialog(contextRequireContext)) {
            return;
        }
        ConnectionPairingPresenter connectionPairingPresenter = connectionPairingFragment.presenter;
        if (connectionPairingPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            connectionPairingPresenter = null;
        }
        connectionPairingPresenter.startDiscovery();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$3$0(ConnectionPairingFragment connectionPairingFragment, View view) {
        FragmentActivity activity = connectionPairingFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (context instanceof OnFragmentInterface) {
            this.listener = (OnFragmentInterface) context;
            return;
        }
        throw new RuntimeException(context + " must implement " + OnFragmentInterface.class.getName());
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.listener = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        ConnectionPairingPresenter connectionPairingPresenter = this.presenter;
        if (connectionPairingPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            connectionPairingPresenter = null;
        }
        connectionPairingPresenter.registerEvents();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        ConnectionPairingPresenter connectionPairingPresenter = this.presenter;
        if (connectionPairingPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            connectionPairingPresenter = null;
        }
        connectionPairingPresenter.unregisterEvents();
    }

    @Override // com.piaggio.bike.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        ConnectionPairingPresenter connectionPairingPresenter = this.presenter;
        if (connectionPairingPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            connectionPairingPresenter = null;
        }
        connectionPairingPresenter.stopDiscovery();
        super.onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.containerId = arguments.getInt(ARG_VEHICLE_CONNECTION_FROM_SCREEN);
        }
    }

    public final void showConnectIssueDialog$app_motoguzziRelease() {
        DialogSettings dialogSettings = new DialogSettings();
        dialogSettings.setType(DialogSettings.Type.WARNING);
        String string = getString(R.string.connect_vehicle_fail_title_alert);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        dialogSettings.setTitle(string);
        String string2 = getString(R.string.connect_vehicle_fail_message_alert);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        dialogSettings.setMessage(string2);
        dialogSettings.setNegativeButtonLabel(getString(R.string.add_vehicle_tutorial_close_button));
        String string3 = getString(R.string.connect_vehicle_fail_submit_title);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        dialogSettings.setPositiveButtonLabel(string3);
        dialogSettings.setPositiveButtonCallback(new Function0() { // from class: com.piaggio.bike.ui.vehicle.pairing.discover.ConnectionPairingFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ConnectionPairingFragment.showConnectIssueDialog$lambda$0$0(this.f$0);
            }
        });
        showCustomDialog(dialogSettings);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showConnectIssueDialog$lambda$0$0(ConnectionPairingFragment connectionPairingFragment) {
        int i = connectionPairingFragment.containerId;
        if (i == R.id.mainContainer) {
            ConnectionIssueFragment connectionIssueFragmentNewInstance = ConnectionIssueFragment.INSTANCE.newInstance();
            connectionPairingFragment.getParentFragmentManager().beginTransaction().replace(R.id.mainContainer, connectionIssueFragmentNewInstance, connectionIssueFragmentNewInstance.getClass().getName()).addToBackStack(connectionIssueFragmentNewInstance.getClass().getName()).commit();
        } else if (i == R.id.container) {
            ConnectionIssueFragment connectionIssueFragmentNewInstance2 = ConnectionIssueFragment.INSTANCE.newInstance();
            connectionPairingFragment.getParentFragmentManager().beginTransaction().replace(R.id.container, connectionIssueFragmentNewInstance2, connectionIssueFragmentNewInstance2.getClass().getName()).addToBackStack(connectionIssueFragmentNewInstance2.getClass().getName()).commit();
        }
        return Unit.INSTANCE;
    }

    public final void showDBCNotFoundMessage$app_motoguzziRelease() {
        Toast.makeText(requireContext(), "Bike DBC is not found", 0).show();
    }

    public final void setupViews$app_motoguzziRelease(String modelName) {
        Intrinsics.checkNotNullParameter(modelName, "modelName");
        getViewBinding().vehiclePairingDiscoverModelValue.setText(modelName);
    }

    public final void onDiscoveryStarted$app_motoguzziRelease() {
        String string = getString(R.string.vehicle_pairing_scan_for_devices);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        showWaitDialog(string, new Function1() { // from class: com.piaggio.bike.ui.vehicle.pairing.discover.ConnectionPairingFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectionPairingFragment.onDiscoveryStarted$lambda$0(this.f$0, (DialogInterface) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onDiscoveryStarted$lambda$0(ConnectionPairingFragment connectionPairingFragment, DialogInterface it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        ConnectionPairingPresenter connectionPairingPresenter = connectionPairingFragment.presenter;
        if (connectionPairingPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            connectionPairingPresenter = null;
        }
        connectionPairingPresenter.stopDiscovery();
        return Unit.INSTANCE;
    }

    public final void onVehicleFound$app_motoguzziRelease() {
        BaseFragment.dismissWaitDialog$default(this, 0L, 1, null);
        getViewBinding().discoverScrollView.setVisibility(8);
        getViewBinding().vehiclePairingDiscoveredTitle.setVisibility(0);
        getViewBinding().vehiclePairingDiscoverNext.setVisibility(0);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        DialogsKt.showToast$default(contextRequireContext, getString(R.string.vehicle_pairing_discover_vehicle_found), 0, 2, (Object) null);
    }

    public final void onVehicleListFound$app_motoguzziRelease(List<ScanResult> vehicleList) {
        Intrinsics.checkNotNullParameter(vehicleList, "vehicleList");
        BaseFragment.dismissWaitDialog$default(this, 0L, 1, null);
        List<ScanResult> list = vehicleList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(new VehicleScanResult((ScanResult) it2.next()));
        }
        showVehicleSelectionDialog(arrayList);
    }

    public final void onVehicleNotFound$app_motoguzziRelease() {
        BaseFragment.dismissWaitDialog$default(this, 0L, 1, null);
        showConnectIssueDialog$app_motoguzziRelease();
    }

    public final void goToVehicleSave$app_motoguzziRelease(VehicleModel model, String vehicleSerial) {
        OnFragmentInterface onFragmentInterface;
        if (model == null || vehicleSerial == null || (onFragmentInterface = this.listener) == null) {
            return;
        }
        onFragmentInterface.onVehicleFound(model, vehicleSerial);
    }

    /* JADX INFO: compiled from: ConnectionPairingFragment.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\n\u0010\b\u001a\u00020\tH\u0097\u0080\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/pairing/discover/ConnectionPairingFragment$VehicleScanResult;", "", "scanResult", "Landroid/bluetooth/le/ScanResult;", "<init>", "(Landroid/bluetooth/le/ScanResult;)V", "getScanResult", "()Landroid/bluetooth/le/ScanResult;", "toString", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    private static final class VehicleScanResult {
        private final ScanResult scanResult;

        public VehicleScanResult(ScanResult scanResult) {
            Intrinsics.checkNotNullParameter(scanResult, "scanResult");
            this.scanResult = scanResult;
        }

        public final ScanResult getScanResult() {
            return this.scanResult;
        }

        public String toString() {
            String name = this.scanResult.getDevice().getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            return name;
        }
    }

    private final void showVehicleSelectionDialog(List<VehicleScanResult> vehicleList) {
        MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(requireContext());
        materialAlertDialogBuilder.setTitle((CharSequence) getString(R.string.vehicle_pairing_vehicle_list_dialog_title));
        final ArrayAdapter arrayAdapter = new ArrayAdapter(requireContext(), R.layout.view_dialog_list_item);
        arrayAdapter.addAll(vehicleList);
        materialAlertDialogBuilder.setNegativeButton(R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.piaggio.bike.ui.vehicle.pairing.discover.ConnectionPairingFragment$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        materialAlertDialogBuilder.setAdapter((ListAdapter) arrayAdapter, new DialogInterface.OnClickListener() { // from class: com.piaggio.bike.ui.vehicle.pairing.discover.ConnectionPairingFragment$$ExternalSyntheticLambda2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ConnectionPairingFragment.showVehicleSelectionDialog$lambda$1(arrayAdapter, this, dialogInterface, i);
            }
        });
        materialAlertDialogBuilder.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showVehicleSelectionDialog$lambda$1(ArrayAdapter arrayAdapter, ConnectionPairingFragment connectionPairingFragment, DialogInterface dialogInterface, int i) {
        VehicleScanResult vehicleScanResult = (VehicleScanResult) arrayAdapter.getItem(i);
        if (vehicleScanResult != null) {
            dialogInterface.dismiss();
            ConnectionPairingPresenter connectionPairingPresenter = connectionPairingFragment.presenter;
            if (connectionPairingPresenter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("presenter");
                connectionPairingPresenter = null;
            }
            connectionPairingPresenter.onVehicleSelected(vehicleScanResult.getScanResult());
        }
    }
}
