package com.piaggio.bike.ui.device.detail;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.piaggio.bike.base.BaseFragment;
import com.piaggio.bike.connection.event.AssociationEvent;
import com.piaggio.bike.connection.event.ConnectionEvent;
import com.piaggio.bike.connection.event.ReplyEvent;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.vehicle.IDashboardConnector;
import com.piaggio.bike.ui.device.base.BaseConfigurationPresenter;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: compiled from: DeviceConfigurationPresenter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B)\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u0018\u001a\u00020\u0019H\u0000¢\u0006\u0002\b\u001aJ\b\u0010\u001b\u001a\u00020\u0019H\u0002J\r\u0010\u001c\u001a\u00020\u0019H\u0000¢\u0006\u0002\b\u001dJ\r\u0010\u001e\u001a\u00020\u0019H\u0000¢\u0006\u0002\b\u001fJ#\u0010 \u001a\u00020\u00192\u0014\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\"H\u0000¢\u0006\u0002\b#J\r\u0010$\u001a\u00020\u0019H\u0000¢\u0006\u0002\b%J\r\u0010&\u001a\u00020\u0019H\u0000¢\u0006\u0002\b'J\r\u0010(\u001a\u00020\u0019H\u0000¢\u0006\u0002\b)J\b\u0010*\u001a\u00020\u0019H\u0016J\b\u0010+\u001a\u00020\u0019H\u0016J\u0010\u0010,\u001a\u00020\u00192\u0006\u0010-\u001a\u00020.H\u0007J\u0010\u0010/\u001a\u00020\u00192\u0006\u00100\u001a\u000201H\u0007J\u0010\u00102\u001a\u00020\u00192\u0006\u00100\u001a\u000203H\u0007J\u0010\u00104\u001a\u00020\u00192\u0006\u00100\u001a\u000205H\u0007J\u0010\u00106\u001a\u00020\u00192\u0006\u00100\u001a\u000207H\u0007J\u0010\u00108\u001a\u00020\u00192\u0006\u00100\u001a\u000209H\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u000b\u001a\n \f*\u0004\u0018\u00010\u00050\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082D¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/piaggio/bike/ui/device/detail/DeviceConfigurationPresenter;", "Lcom/piaggio/bike/ui/device/base/BaseConfigurationPresenter;", ViewHierarchyConstants.VIEW_KEY, "Lcom/piaggio/bike/ui/device/detail/DeviceConfigurationFragment;", "deviceName", "", "notAssociatedEntry", "", "associatedTableRow", "<init>", "(Lcom/piaggio/bike/ui/device/detail/DeviceConfigurationFragment;Ljava/lang/String;II)V", "TAG", "kotlin.jvm.PlatformType", "getTAG", "()Ljava/lang/String;", "currentDriver", "currentRole", "isReading", "", "isEditing", "isPairing", "isUnpairing", "DELAY", "", "start", "", "start$app_motoguzziRelease", "initialize", "registerEvents", "registerEvents$app_motoguzziRelease", "unregisterEvents", "unregisterEvents$app_motoguzziRelease", "onOptionChanged", "profile", "Lkotlin/Pair;", "onOptionChanged$app_motoguzziRelease", "onEditClick", "onEditClick$app_motoguzziRelease", "onPairClick", "onPairClick$app_motoguzziRelease", "onUnpairClick", "onUnpairClick$app_motoguzziRelease", "afterChangingMode", "onRetryFailed", "onDisconnection", "disconnectionEvent", "Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp2$OnDisconnected;", "onBTRouterCommandTimeoutEvent", NotificationCompat.CATEGORY_EVENT, "Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp2$BtCommandTimeoutEvent;", "onAssociatedTableReading", "Lcom/piaggio/bike/connection/event/ReplyEvent$ReadAssociatedTableRow;", "onAssociatedModified", "Lcom/piaggio/bike/connection/event/ReplyEvent$EditAssociatedDevice;", "onAssociatedDelete", "Lcom/piaggio/bike/connection/event/ReplyEvent$DeleteAssociatedDevice;", "onAssociationEnd", "Lcom/piaggio/bike/connection/event/AssociationEvent$OnAssociationEnd;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DeviceConfigurationPresenter extends BaseConfigurationPresenter {
    private final long DELAY;
    private final String TAG;
    private final int associatedTableRow;
    private int currentDriver;
    private int currentRole;
    private final String deviceName;
    private boolean isEditing;
    private boolean isPairing;
    private boolean isReading;
    private boolean isUnpairing;
    private final int notAssociatedEntry;
    private final DeviceConfigurationFragment view;

    public DeviceConfigurationPresenter(DeviceConfigurationFragment view, String deviceName, int i, int i2) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(deviceName, "deviceName");
        this.view = view;
        this.deviceName = deviceName;
        this.notAssociatedEntry = i;
        this.associatedTableRow = i2;
        this.TAG = "DeviceConfigurationPresenter";
        this.currentDriver = -1;
        this.currentRole = -1;
        this.DELAY = 3000L;
    }

    public final String getTAG() {
        return this.TAG;
    }

    public final void start$app_motoguzziRelease() {
        this.view.setupViews$app_motoguzziRelease(this.deviceName);
        initialize();
        setToOperationalMode();
    }

    private final void initialize() {
        if (this.associatedTableRow != -1) {
            this.isReading = true;
            return;
        }
        this.currentDriver = 0;
        this.currentRole = 0;
        this.view.showUnpaired$app_motoguzziRelease();
        this.view.setStartingRole$app_motoguzziRelease(this.currentRole, this.currentDriver);
    }

    public final void registerEvents$app_motoguzziRelease() {
        EventBus.getDefault().register(this);
    }

    public final void unregisterEvents$app_motoguzziRelease() {
        EventBus.getDefault().unregister(this);
    }

    public final void onOptionChanged$app_motoguzziRelease(Pair<Integer, Integer> profile) {
        Log.d(this.TAG, "onOptionChanged: " + profile);
        if (profile != null) {
            this.currentRole = profile.getFirst().intValue();
            this.currentDriver = profile.getSecond().intValue();
        }
    }

    public final void onEditClick$app_motoguzziRelease() {
        this.isEditing = true;
        setToConfigurationMode();
        this.view.showWaitDialog();
    }

    public final void onPairClick$app_motoguzziRelease() {
        this.isPairing = true;
        setToConfigurationMode();
        this.view.showWaitDialog();
    }

    public final void onUnpairClick$app_motoguzziRelease() {
        this.isUnpairing = true;
        setToConfigurationMode();
        this.view.showWaitDialog();
    }

    @Override // com.piaggio.bike.ui.device.base.BaseConfigurationPresenter
    public void afterChangingMode() {
        if (getRetries() <= getMAX_RETRIES()) {
            Log.d(this.TAG, "afterChangingMode: role: " + this.currentRole + ", driver: " + this.currentDriver + " isReading: " + this.isReading + ", isPairing: " + this.isPairing + ", isUnpairing: " + this.isUnpairing);
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.piaggio.bike.ui.device.detail.DeviceConfigurationPresenter$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    DeviceConfigurationPresenter.afterChangingMode$lambda$0(this.f$0);
                }
            }, this.DELAY);
            return;
        }
        onRetryFailed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void afterChangingMode$lambda$0(DeviceConfigurationPresenter deviceConfigurationPresenter) {
        IDashboardConnector dashboardConnector;
        if (deviceConfigurationPresenter.isReading) {
            IDashboardConnector dashboardConnector2 = DataManager.INSTANCE.getDashboardConnector();
            if (dashboardConnector2 != null) {
                dashboardConnector2.readPmp2TableRow(deviceConfigurationPresenter.associatedTableRow);
                return;
            }
            return;
        }
        if (deviceConfigurationPresenter.isEditing) {
            IDashboardConnector dashboardConnector3 = DataManager.INSTANCE.getDashboardConnector();
            if (dashboardConnector3 != null) {
                dashboardConnector3.editAssociation(deviceConfigurationPresenter.associatedTableRow, deviceConfigurationPresenter.currentRole, deviceConfigurationPresenter.currentDriver);
                return;
            }
            return;
        }
        if (deviceConfigurationPresenter.isPairing) {
            IDashboardConnector dashboardConnector4 = DataManager.INSTANCE.getDashboardConnector();
            if (dashboardConnector4 != null) {
                dashboardConnector4.pair(deviceConfigurationPresenter.notAssociatedEntry, deviceConfigurationPresenter.currentRole, deviceConfigurationPresenter.currentDriver);
                return;
            }
            return;
        }
        if (!deviceConfigurationPresenter.isUnpairing || (dashboardConnector = DataManager.INSTANCE.getDashboardConnector()) == null) {
            return;
        }
        dashboardConnector.unpair(deviceConfigurationPresenter.associatedTableRow);
    }

    @Override // com.piaggio.bike.ui.device.base.BaseConfigurationPresenter
    public void onRetryFailed() {
        Log.d(this.TAG, "onRetryFailed");
        BaseFragment.dismissWaitDialog$default(this.view, 0L, 1, null);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDisconnection(ConnectionEvent.Pmp2.OnDisconnected disconnectionEvent) {
        Intrinsics.checkNotNullParameter(disconnectionEvent, "disconnectionEvent");
        Log.d(this.TAG, "onDisconnection");
        this.view.onDisconnection$app_motoguzziRelease();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onBTRouterCommandTimeoutEvent(ConnectionEvent.Pmp2.BtCommandTimeoutEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Log.d(this.TAG, "onBTRouterCommandTimeoutEvent");
        if (event.getBtRouterCommand().getCommandId() != 65024) {
            setRetries(getRetries() + 1);
            afterChangingMode();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onAssociatedTableReading(ReplyEvent.ReadAssociatedTableRow event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Log.d(this.TAG, "onAssociatedTableReading");
        setRetries(0);
        BaseFragment.dismissWaitDialog$default(this.view, 0L, 1, null);
        this.view.showPaired$app_motoguzziRelease();
        this.isReading = false;
        this.currentRole = event.getReply().getRole();
        int driver = event.getReply().getDriver();
        this.currentDriver = driver;
        this.view.setStartingRole$app_motoguzziRelease(this.currentRole, driver);
        setToOperationalMode();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onAssociatedModified(ReplyEvent.EditAssociatedDevice event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Log.d(this.TAG, "onAssociatedModified");
        setRetries(0);
        BaseFragment.dismissWaitDialog$default(this.view, 0L, 1, null);
        if (event.getReply().isResultOk()) {
            this.view.onOkEvent$app_motoguzziRelease();
        } else {
            this.view.onErrorEvent$app_motoguzziRelease();
        }
        setToOperationalMode();
        this.isEditing = false;
        this.isPairing = false;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onAssociatedDelete(ReplyEvent.DeleteAssociatedDevice event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Log.d(this.TAG, "onAssociatedDelete");
        setRetries(0);
        BaseFragment.dismissWaitDialog$default(this.view, 0L, 1, null);
        if (event.getReply().isResultOk()) {
            this.view.onOkEvent$app_motoguzziRelease();
        } else {
            this.view.onErrorEvent$app_motoguzziRelease();
        }
        setToOperationalMode();
        this.isUnpairing = false;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onAssociationEnd(AssociationEvent.OnAssociationEnd event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Log.d(this.TAG, "onAssociationEnd");
        setRetries(0);
        BaseFragment.dismissWaitDialog$default(this.view, 0L, 1, null);
        if (event.getDeviceAssociationEnd().isSuccess()) {
            this.view.onOkEvent$app_motoguzziRelease();
        } else {
            this.view.onErrorEvent$app_motoguzziRelease();
        }
        setToOperationalMode();
        this.isUnpairing = false;
    }
}
