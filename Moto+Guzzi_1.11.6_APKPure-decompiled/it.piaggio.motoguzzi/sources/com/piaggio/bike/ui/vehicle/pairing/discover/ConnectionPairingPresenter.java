package com.piaggio.bike.ui.vehicle.pairing.discover;

import android.bluetooth.le.ScanResult;
import android.content.Context;
import android.content.IntentSender;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.appdoit.utils.intent.IntentUtils;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.google.android.gms.common.api.ResolvableApiException;
import com.piaggio.bike.connection.event.ConnectionEvent;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.vehicle.IVehicleModel;
import com.piaggio.bike.data.vehicle.VehicleModel;
import com.piaggio.bike.database.entities.Vehicle;
import com.piaggio.bike.ui.commons.LocationUtilsKt;
import com.piaggio.bike.utils.extension.ContextExtensionKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: compiled from: ConnectionPairingPresenter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u000e\u001a\u00020\rJ\u0006\u0010\u000f\u001a\u00020\rJ\u0006\u0010\u0010\u001a\u00020\rJ\u0006\u0010\u0011\u001a\u00020\rJ\u0006\u0010\u0012\u001a\u00020\rJ\u0010\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0005H\u0002J\u0006\u0010\u0015\u001a\u00020\rJ\u0010\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J\u0010\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0019H\u0007J\u0010\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u001bH\u0007J\u0010\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u001cH\u0007J\u000e\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/piaggio/bike/ui/vehicle/pairing/discover/ConnectionPairingPresenter;", "", ViewHierarchyConstants.VIEW_KEY, "Lcom/piaggio/bike/ui/vehicle/pairing/discover/ConnectionPairingFragment;", DeviceRequestsHelper.DEVICE_INFO_MODEL, "Lcom/piaggio/bike/data/vehicle/VehicleModel;", "<init>", "(Lcom/piaggio/bike/ui/vehicle/pairing/discover/ConnectionPairingFragment;Lcom/piaggio/bike/data/vehicle/VehicleModel;)V", "getModel", "()Lcom/piaggio/bike/data/vehicle/VehicleModel;", "mVehicleSerial", "", "start", "", "onForwardClick", "onOpenBluetoothClick", "registerEvents", "unregisterEvents", "startDiscovery", "internalStartDiscovery", "vehicleModel", "stopDiscovery", "onVehicleFound", NotificationCompat.CATEGORY_EVENT, "Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp2$OnVehicleFound;", "Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp4$OnVehicleFound;", "onVehicleNotFound", "Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp4$OnVehicleNotFound;", "Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp3$OnVehicleFound;", "onVehicleSelected", "vehicle", "Landroid/bluetooth/le/ScanResult;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ConnectionPairingPresenter {
    private String mVehicleSerial;
    private final VehicleModel model;
    private final ConnectionPairingFragment view;

    public ConnectionPairingPresenter(ConnectionPairingFragment view, VehicleModel vehicleModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
        this.model = vehicleModel;
    }

    public final VehicleModel getModel() {
        return this.model;
    }

    public final void start() {
        this.view.setupViews$app_motoguzziRelease(String.valueOf(this.model));
    }

    public final void onForwardClick() {
        this.view.goToVehicleSave$app_motoguzziRelease(this.model, this.mVehicleSerial);
    }

    public final void onOpenBluetoothClick() {
        IntentUtils intentUtils = IntentUtils.INSTANCE;
        Context contextRequireContext = this.view.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        intentUtils.openBluetoothSettings(contextRequireContext);
    }

    public final void registerEvents() {
        EventBus.getDefault().register(this);
    }

    public final void unregisterEvents() {
        EventBus.getDefault().unregister(this);
    }

    public final void startDiscovery() {
        if (this.model == null) {
            return;
        }
        Log.d("[DEBUG]", "START DIS!");
        if (this.model.getDashboardModel() == IVehicleModel.DashboardModel.PMP3) {
            Context contextRequireContext = this.view.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            LocationUtilsKt.checkLocationSettings(contextRequireContext, new Function2() { // from class: com.piaggio.bike.ui.vehicle.pairing.discover.ConnectionPairingPresenter$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ConnectionPairingPresenter.startDiscovery$lambda$0(this.f$0, ((Boolean) obj).booleanValue(), (ResolvableApiException) obj2);
                }
            });
        } else {
            Context contextRequireContext2 = this.view.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            if (ContextExtensionKt.isRawResourceExists(contextRequireContext2, this.model.getDbcFileName())) {
                internalStartDiscovery(this.model);
            } else {
                this.view.showDBCNotFoundMessage$app_motoguzziRelease();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startDiscovery$lambda$0(ConnectionPairingPresenter connectionPairingPresenter, boolean z, ResolvableApiException resolvableApiException) throws IntentSender.SendIntentException {
        if (z) {
            Context contextRequireContext = connectionPairingPresenter.view.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            if (ContextExtensionKt.isFileInAssets(contextRequireContext, connectionPairingPresenter.model.getDbcFileName() + ".dbc")) {
                connectionPairingPresenter.internalStartDiscovery(connectionPairingPresenter.model);
            } else {
                connectionPairingPresenter.view.showDBCNotFoundMessage$app_motoguzziRelease();
            }
        } else {
            if (resolvableApiException != null) {
                resolvableApiException.startResolutionForResult(connectionPairingPresenter.view.requireActivity(), 4403);
            }
            connectionPairingPresenter.view.showConnectIssueDialog$app_motoguzziRelease();
        }
        return Unit.INSTANCE;
    }

    private final void internalStartDiscovery(VehicleModel vehicleModel) {
        DataManager.INSTANCE.setupDashboardConnector(vehicleModel);
        Context contextRequireContext = this.view.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        DataManager.INSTANCE.startDiscovery(vehicleModel.getDBCRawResourceId(contextRequireContext), vehicleModel.getDbcFileName());
        this.view.onDiscoveryStarted$app_motoguzziRelease();
    }

    public final void stopDiscovery() {
        DataManager.INSTANCE.stopDiscovery();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onVehicleFound(ConnectionEvent.Pmp2.OnVehicleFound event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.mVehicleSerial = event.getPmp2().getSerial();
        this.view.onVehicleFound$app_motoguzziRelease();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onVehicleFound(ConnectionEvent.Pmp4.OnVehicleFound event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.mVehicleSerial = Vehicle.INSTANCE.convertBluetoothAddressToSerialNumber(event.getAddress());
        this.view.onVehicleFound$app_motoguzziRelease();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onVehicleNotFound(ConnectionEvent.Pmp4.OnVehicleNotFound event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.view.onVehicleNotFound$app_motoguzziRelease();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onVehicleFound(ConnectionEvent.Pmp3.OnVehicleFound event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int size = event.getVehicleList().size();
        if (size == 0) {
            this.view.onVehicleNotFound$app_motoguzziRelease();
        } else if (size == 1) {
            onVehicleSelected((ScanResult) CollectionsKt.first((List) event.getVehicleList()));
        } else {
            this.view.onVehicleListFound$app_motoguzziRelease(event.getVehicleList());
        }
    }

    public final void onVehicleSelected(ScanResult vehicle) {
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        DataManager dataManager = DataManager.INSTANCE;
        String address = vehicle.getDevice().getAddress();
        Intrinsics.checkNotNullExpressionValue(address, "getAddress(...)");
        dataManager.setBluetoothDeviceAddress(address);
        Vehicle.Companion companion = Vehicle.INSTANCE;
        String address2 = vehicle.getDevice().getAddress();
        Intrinsics.checkNotNullExpressionValue(address2, "getAddress(...)");
        this.mVehicleSerial = companion.convertBluetoothAddressToSerialNumber(address2);
        this.view.onVehicleFound$app_motoguzziRelease();
    }
}
