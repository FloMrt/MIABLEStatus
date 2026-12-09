package com.piaggio.bike.ui.device.list;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.dquid.dquidpmp2.btrouter.event.InquiryEntry;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.piaggio.bike.R;
import com.piaggio.bike.connection.event.ConnectionEvent;
import com.piaggio.bike.connection.event.InquiryEvent;
import com.piaggio.bike.connection.event.ReplyEvent;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.vehicle.IDashboardConnector;
import com.piaggio.bike.ui.device.adapters.DeviceItem;
import com.piaggio.bike.ui.device.adapters.HeaderItem;
import com.piaggio.bike.ui.device.base.BaseConfigurationPresenter;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.olingo.odata2.core.ep.util.FormatXml;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: compiled from: DeviceListPresenter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0019\u001a\u00020\u001aJ\u0006\u0010\u001b\u001a\u00020\u001aJ\u0006\u0010\u001c\u001a\u00020\u001aJ\u0006\u0010\u001d\u001a\u00020\u001aJ\b\u0010\u001e\u001a\u00020\u001aH\u0016J\b\u0010\u001f\u001a\u00020\u001aH\u0016J\u0006\u0010 \u001a\u00020\u001aJ\u0006\u0010!\u001a\u00020\u001aJ\u000e\u0010\"\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\u000fJ\u000e\u0010$\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\u000fJ\u000e\u0010%\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\u000fJ\u0010\u0010&\u001a\u00020\u001a2\u0006\u0010'\u001a\u00020(H\u0007J\u0010\u0010)\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020+H\u0007J\u0010\u0010,\u001a\u00020\u001a2\u0006\u0010-\u001a\u00020.H\u0007J\u0010\u0010/\u001a\u00020\u001a2\u0006\u0010-\u001a\u000200H\u0007J\u0010\u00101\u001a\u00020\u001a2\u0006\u0010*\u001a\u000202H\u0007J\u0010\u00103\u001a\u00020\u001a2\u0006\u00104\u001a\u000205H\u0007J\b\u00106\u001a\u00020\u001aH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0013X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082D¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/piaggio/bike/ui/device/list/DeviceListPresenter;", "Lcom/piaggio/bike/ui/device/base/BaseConfigurationPresenter;", ViewHierarchyConstants.VIEW_KEY, "Lcom/piaggio/bike/ui/device/list/DeviceListFragment;", "<init>", "(Lcom/piaggio/bike/ui/device/list/DeviceListFragment;)V", "TAG", "", "kotlin.jvm.PlatformType", "expandConnected", "Lcom/piaggio/bike/ui/device/adapters/HeaderItem;", "expandPaired", "expandOther", "connected", "Ljava/util/ArrayList;", "Lcom/piaggio/bike/ui/device/adapters/DeviceItem;", "paired", "other", "isRequestedConnectedDevice", "", "isRequestedAssociatedDevice", "isInquiring", "isWaitingForAssociatedTableRow", "DELAY", "", "start", "", "stop", "registerEvents", "unregisterEvents", "afterChangingMode", "onRetryFailed", "onSearchClick", "stopSearchingNotAssociated", "onConnectedDeviceClick", "item", "onPairedDeviceClick", "onOtherDeviceClick", "onDisconnection", "disconnectionEvent", "Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp2$OnDisconnected;", "onTimeout", NotificationCompat.CATEGORY_EVENT, "Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp2$BtCommandTimeoutEvent;", "onInquiryEntry", FormatXml.ATOM_ENTRY, "Lcom/piaggio/bike/connection/event/InquiryEvent$Entry;", "onInquiryEnd", "Lcom/piaggio/bike/connection/event/InquiryEvent$End;", "onDeviceList", "Lcom/piaggio/bike/connection/event/ReplyEvent$DeviceList;", "onReadAssociatedTableRow", "reply", "Lcom/piaggio/bike/connection/event/ReplyEvent$ReadAssociatedTableRow;", "retryOperations", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DeviceListPresenter extends BaseConfigurationPresenter {
    private final long DELAY;
    private final String TAG;
    private final ArrayList<DeviceItem> connected;
    private final HeaderItem expandConnected;
    private final HeaderItem expandOther;
    private final HeaderItem expandPaired;
    private boolean isInquiring;
    private boolean isRequestedAssociatedDevice;
    private boolean isRequestedConnectedDevice;
    private final boolean isWaitingForAssociatedTableRow;
    private final ArrayList<DeviceItem> other;
    private final ArrayList<DeviceItem> paired;
    private final DeviceListFragment view;

    public DeviceListPresenter(DeviceListFragment view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
        this.TAG = "DeviceListPresenter";
        this.connected = new ArrayList<>();
        this.paired = new ArrayList<>();
        this.other = new ArrayList<>();
        this.DELAY = 3000L;
        String string = view.getString(R.string.device_config_list_connected_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.expandConnected = new HeaderItem(string);
        String string2 = view.getString(R.string.device_config_list_paired_title);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.expandPaired = new HeaderItem(string2);
        String string3 = view.getString(R.string.device_config_list_other_title);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        this.expandOther = new HeaderItem(string3);
    }

    public final void start() {
        this.isRequestedConnectedDevice = true;
        this.isRequestedAssociatedDevice = false;
        this.isInquiring = false;
        setToOperationalMode();
    }

    public final void stop() {
        this.isRequestedConnectedDevice = false;
        this.isRequestedAssociatedDevice = false;
        this.isInquiring = false;
        setToOperationalMode();
    }

    public final void registerEvents() {
        EventBus.getDefault().register(this);
    }

    public final void unregisterEvents() {
        EventBus.getDefault().unregister(this);
    }

    @Override // com.piaggio.bike.ui.device.base.BaseConfigurationPresenter
    public void afterChangingMode() {
        if (getRetries() <= getMAX_RETRIES()) {
            Log.d(this.TAG, "afterChangingMode. isRequestedConnectedDevice = " + this.isRequestedConnectedDevice + " isRequestedAssociatedDevice: " + this.isRequestedAssociatedDevice + ", isInquiring = " + this.isInquiring);
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.piaggio.bike.ui.device.list.DeviceListPresenter$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    DeviceListPresenter.afterChangingMode$lambda$0(this.f$0);
                }
            }, this.DELAY);
            return;
        }
        onRetryFailed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void afterChangingMode$lambda$0(DeviceListPresenter deviceListPresenter) {
        if (deviceListPresenter.isRequestedConnectedDevice) {
            deviceListPresenter.view.showProgressbar();
            IDashboardConnector dashboardConnector = DataManager.INSTANCE.getDashboardConnector();
            if (dashboardConnector != null) {
                dashboardConnector.getDevicesList(1);
                return;
            }
            return;
        }
        if (deviceListPresenter.isRequestedAssociatedDevice) {
            deviceListPresenter.view.showProgressbar();
            IDashboardConnector dashboardConnector2 = DataManager.INSTANCE.getDashboardConnector();
            if (dashboardConnector2 != null) {
                dashboardConnector2.getDevicesList(0);
                return;
            }
            return;
        }
        if (deviceListPresenter.isInquiring) {
            deviceListPresenter.other.clear();
            IDashboardConnector dashboardConnector3 = DataManager.INSTANCE.getDashboardConnector();
            if (dashboardConnector3 != null) {
                dashboardConnector3.startInquiry();
            }
        }
    }

    @Override // com.piaggio.bike.ui.device.base.BaseConfigurationPresenter
    public void onRetryFailed() {
        Log.d(this.TAG, "onRetryFailed");
        this.view.onRetryFailed();
    }

    public final void onSearchClick() {
        Log.d(this.TAG, "onSearchClick");
        this.view.showInquiringAlert$app_motoguzziRelease();
        this.isInquiring = true;
        setToConfigurationMode();
    }

    public final void stopSearchingNotAssociated() {
        Log.d(this.TAG, "stopSearchingNotAssociated");
        this.isInquiring = false;
        IDashboardConnector dashboardConnector = DataManager.INSTANCE.getDashboardConnector();
        if (dashboardConnector != null) {
            dashboardConnector.stopInquiry();
        }
        setToOperationalMode();
        this.view.dismissInquiringAlert$app_motoguzziRelease();
    }

    public final void onConnectedDeviceClick(DeviceItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.view.openConnectedDevice(item.getText(), item.getTableRow());
    }

    public final void onPairedDeviceClick(DeviceItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.view.openPairedDevice(item.getText(), item.getTableRow());
    }

    public final void onOtherDeviceClick(DeviceItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        DeviceListFragment deviceListFragment = this.view;
        InquiryEntry inquiryEntry = item.getInquiryEntry();
        Intrinsics.checkNotNull(inquiryEntry);
        deviceListFragment.openOtherDevice(inquiryEntry);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDisconnection(ConnectionEvent.Pmp2.OnDisconnected disconnectionEvent) {
        Intrinsics.checkNotNullParameter(disconnectionEvent, "disconnectionEvent");
        Log.d(this.TAG, "onDisconnection");
        this.view.onDisconnection();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onTimeout(ConnectionEvent.Pmp2.BtCommandTimeoutEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Log.d(this.TAG, "onTimeout: command " + event.getBtRouterCommand().getCommandId());
        if (event.getBtRouterCommand().getCommandId() != 65024) {
            setRetries(getRetries() + 1);
            retryOperations();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onInquiryEntry(InquiryEvent.Entry entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        Log.d(this.TAG, "onInquiryEntry: " + entry.getInquiryEntry().getName());
        setRetries(0);
        DeviceItem deviceItem = new DeviceItem(entry.getInquiryEntry());
        deviceItem.setOther(true);
        if (!this.other.contains(deviceItem)) {
            this.other.add(deviceItem);
        }
        this.view.updateOtherDevices(this.other);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onInquiryEnd(InquiryEvent.End entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        Log.d(this.TAG, "onInquiryEnd: " + entry.getInquiryEnd().getName());
        setRetries(0);
        this.isInquiring = false;
        this.view.updateList$app_motoguzziRelease(this.expandConnected, this.connected, this.expandPaired, this.paired, this.expandOther, this.other);
        this.view.dismissInquiringAlert$app_motoguzziRelease();
        setToOperationalMode();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDeviceList(ReplyEvent.DeviceList event) {
        Intrinsics.checkNotNullParameter(event, "event");
        setRetries(0);
        if (this.isRequestedConnectedDevice) {
            this.connected.clear();
            Map<Integer, String> devices = event.getReply().getDevices();
            Log.d(this.TAG, "onDeviceList connected: " + devices);
            Intrinsics.checkNotNull(devices);
            for (Map.Entry<Integer, String> entry : devices.entrySet()) {
                Integer key = entry.getKey();
                String value = entry.getValue();
                Intrinsics.checkNotNull(value);
                Intrinsics.checkNotNull(key);
                DeviceItem deviceItem = new DeviceItem(value, key.intValue());
                deviceItem.setConnected(true);
                this.connected.add(deviceItem);
            }
            this.isRequestedConnectedDevice = false;
            this.isRequestedAssociatedDevice = true;
            this.view.updateList$app_motoguzziRelease(this.expandConnected, this.connected, this.expandPaired, this.paired, this.expandOther, this.other);
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.piaggio.bike.ui.device.list.DeviceListPresenter$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    DeviceListPresenter.onDeviceList$lambda$0();
                }
            }, this.DELAY);
            return;
        }
        if (this.isRequestedAssociatedDevice) {
            this.paired.clear();
            Map<Integer, String> devices2 = event.getReply().getDevices();
            Log.d(this.TAG, "onDeviceList associated: " + devices2);
            Intrinsics.checkNotNull(devices2);
            for (Map.Entry<Integer, String> entry2 : devices2.entrySet()) {
                Integer key2 = entry2.getKey();
                String value2 = entry2.getValue();
                Intrinsics.checkNotNull(value2);
                Intrinsics.checkNotNull(key2);
                DeviceItem deviceItem2 = new DeviceItem(value2, key2.intValue());
                deviceItem2.setPaired(true);
                if (!this.connected.contains(deviceItem2)) {
                    this.paired.add(deviceItem2);
                }
            }
            this.view.updateList$app_motoguzziRelease(this.expandConnected, this.connected, this.expandPaired, this.paired, this.expandOther, this.other);
            this.isRequestedAssociatedDevice = false;
            this.view.hideProgressbar();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onDeviceList$lambda$0() {
        IDashboardConnector dashboardConnector = DataManager.INSTANCE.getDashboardConnector();
        if (dashboardConnector != null) {
            dashboardConnector.getDevicesList(0);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onReadAssociatedTableRow(ReplyEvent.ReadAssociatedTableRow reply) {
        Intrinsics.checkNotNullParameter(reply, "reply");
        Log.d(this.TAG, "onReadAssociatedTableRow: " + reply.getReply().getName());
        setRetries(0);
    }

    private final void retryOperations() {
        Log.d(this.TAG, "retryOperations");
        afterChangingMode();
    }
}
