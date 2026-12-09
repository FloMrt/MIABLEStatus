package com.piaggio.bike;

import com.piaggio.bike.base.BaseActivity;
import com.piaggio.bike.connection.event.AssociationEvent;
import com.piaggio.bike.connection.event.ConnectionEvent;
import com.piaggio.bike.connection.event.InquiryEvent;
import com.piaggio.bike.connection.event.ReplyEvent;
import com.piaggio.bike.connection.event.VehicleInfoEvent;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.events.AppNotificationEvent;
import com.piaggio.bike.data.events.AppStatusEvent;
import com.piaggio.bike.data.events.ChangeAppThemeEvent;
import com.piaggio.bike.data.events.DashboardStatusEvent;
import com.piaggio.bike.data.events.HomeTabsEvent;
import com.piaggio.bike.data.events.NavigatorVehicleConnect;
import com.piaggio.bike.data.events.VehicleManagerEvent;
import com.piaggio.bike.data.service.VehicleService;
import com.piaggio.bike.data.sos.SosObserverManager;
import com.piaggio.bike.ui.community.CommunityFragment;
import com.piaggio.bike.ui.device.detail.DeviceConfigurationPresenter;
import com.piaggio.bike.ui.device.list.DeviceListPresenter;
import com.piaggio.bike.ui.home.HomeActivity;
import com.piaggio.bike.ui.home.HomeFragment;
import com.piaggio.bike.ui.navigator.main.NavigatorActivity;
import com.piaggio.bike.ui.user.UserProfileFragment;
import com.piaggio.bike.ui.vehicle.configuration.VehicleListFragment;
import com.piaggio.bike.ui.vehicle.livetracking.LiveTrackingBaseFragment;
import com.piaggio.bike.ui.vehicle.livetracking.LiveTrackingFragment;
import com.piaggio.bike.ui.vehicle.pairing.discover.ConnectionPairingPresenter;
import com.piaggio.bike.ui.vehicle.statistics.StatisticsFragment;
import com.piaggio.bike.ui.vehicle.statistics.tabs.graphs.TabStatisticsPresenter;
import java.util.HashMap;
import java.util.Map;
import org.greenrobot.eventbus.ThreadMode;
import org.greenrobot.eventbus.meta.SimpleSubscriberInfo;
import org.greenrobot.eventbus.meta.SubscriberInfo;
import org.greenrobot.eventbus.meta.SubscriberInfoIndex;
import org.greenrobot.eventbus.meta.SubscriberMethodInfo;

/* JADX INFO: loaded from: classes4.dex */
public class MyEventBusIndex implements SubscriberInfoIndex {
    private static final Map<Class<?>, SubscriberInfo> SUBSCRIBER_INDEX = new HashMap();

    static {
        putIndex(new SimpleSubscriberInfo(NavigatorActivity.class, true, new SubscriberMethodInfo[]{new SubscriberMethodInfo("onDataReceived", VehicleManagerEvent.OnLowLatencyDataUpdated.class, ThreadMode.MAIN)}));
        putIndex(new SimpleSubscriberInfo(StatisticsFragment.class, true, new SubscriberMethodInfo[]{new SubscriberMethodInfo("onAppStatusChange", AppStatusEvent.class, ThreadMode.MAIN)}));
        putIndex(new SimpleSubscriberInfo(VehicleService.class, true, new SubscriberMethodInfo[]{new SubscriberMethodInfo("onConnecting", ConnectionEvent.OnConnecting.class, ThreadMode.MAIN), new SubscriberMethodInfo("onNotFoundError", ConnectionEvent.NotFoundError.class, ThreadMode.MAIN), new SubscriberMethodInfo("onPmp2VehicleFound", ConnectionEvent.Pmp2.OnVehicleFound.class, ThreadMode.MAIN), new SubscriberMethodInfo("onConnected", ConnectionEvent.Pmp2.OnConnected.class, ThreadMode.MAIN), new SubscriberMethodInfo("onConnectionError", ConnectionEvent.Pmp2.OnConnectionError.class, ThreadMode.MAIN), new SubscriberMethodInfo("onConnectionError", ConnectionEvent.Pmp4.OnConnectionError.class, ThreadMode.MAIN), new SubscriberMethodInfo("onDisconnection", ConnectionEvent.Pmp2.OnDisconnected.class, ThreadMode.MAIN), new SubscriberMethodInfo("onConnected", ConnectionEvent.Pmp3.OnConnected.class, ThreadMode.MAIN), new SubscriberMethodInfo("onDisconnection", ConnectionEvent.Pmp3.OnDisconnected.class, ThreadMode.MAIN), new SubscriberMethodInfo("onConnected", ConnectionEvent.Pmp4.OnConnected.class, ThreadMode.MAIN), new SubscriberMethodInfo("onDisconnection", ConnectionEvent.Pmp4.OnDisconnected.class, ThreadMode.MAIN)}));
        putIndex(new SimpleSubscriberInfo(CommunityFragment.class, true, new SubscriberMethodInfo[]{new SubscriberMethodInfo("onAppStatusChange", AppStatusEvent.class, ThreadMode.MAIN)}));
        putIndex(new SimpleSubscriberInfo(BaseActivity.class, true, new SubscriberMethodInfo[]{new SubscriberMethodInfo("onAppNotificationReceived", AppNotificationEvent.Event.class, ThreadMode.MAIN)}));
        putIndex(new SimpleSubscriberInfo(SosObserverManager.class, true, new SubscriberMethodInfo[]{new SubscriberMethodInfo("onVehicleFall", VehicleManagerEvent.OnVehicleFall.class, ThreadMode.MAIN)}));
        putIndex(new SimpleSubscriberInfo(TabStatisticsPresenter.class, true, new SubscriberMethodInfo[]{new SubscriberMethodInfo("onDisconnected", ConnectionEvent.Pmp2.OnDisconnected.class, ThreadMode.MAIN), new SubscriberMethodInfo("onConnected", ConnectionEvent.Pmp2.OnConnected.class, ThreadMode.MAIN)}));
        putIndex(new SimpleSubscriberInfo(LiveTrackingFragment.class, true, new SubscriberMethodInfo[]{new SubscriberMethodInfo("onDataReceived", VehicleManagerEvent.OnLowLatencyDataUpdated.class, ThreadMode.MAIN)}));
        putIndex(new SimpleSubscriberInfo(HomeActivity.class, true, new SubscriberMethodInfo[]{new SubscriberMethodInfo("onConnected", ConnectionEvent.Pmp2.OnConnected.class, ThreadMode.MAIN), new SubscriberMethodInfo("onConnected", ConnectionEvent.Pmp3.OnConnected.class, ThreadMode.MAIN), new SubscriberMethodInfo("onConnected", ConnectionEvent.Pmp4.OnConnected.class, ThreadMode.MAIN), new SubscriberMethodInfo("onDisconnected", ConnectionEvent.Pmp2.OnDisconnected.class, ThreadMode.MAIN), new SubscriberMethodInfo("onDisconnected", ConnectionEvent.Pmp3.OnDisconnected.class, ThreadMode.MAIN), new SubscriberMethodInfo("onDisconnected", ConnectionEvent.Pmp4.OnDisconnected.class, ThreadMode.MAIN), new SubscriberMethodInfo("onIgnitionStatusChange", ConnectionEvent.Pmp3.OnIgnitionStatusChanged.class, ThreadMode.MAIN), new SubscriberMethodInfo("onExcessiveAuthenticationFailures", ConnectionEvent.Pmp3.OnExcessiveAuthenticationFailures.class, ThreadMode.MAIN), new SubscriberMethodInfo("onConnectionError", ConnectionEvent.Pmp4.OnConnectionError.class, ThreadMode.MAIN), new SubscriberMethodInfo("onVehicleInfoInvalid", ConnectionEvent.Pmp4.OnVehicleInfoInvalid.class, ThreadMode.MAIN), new SubscriberMethodInfo("onVehicleInfoRetrying", ConnectionEvent.Pmp4.OnVehicleInfoRetrying.class, ThreadMode.MAIN), new SubscriberMethodInfo("onVehicleInfoRetrySucceeded", ConnectionEvent.Pmp4.OnVehicleInfoRetrySucceeded.class, ThreadMode.MAIN), new SubscriberMethodInfo("onAppStatusChange", AppStatusEvent.class, ThreadMode.MAIN), new SubscriberMethodInfo("onChangeAppTheme", ChangeAppThemeEvent.class, ThreadMode.MAIN), new SubscriberMethodInfo("onOpenHomeTab", HomeTabsEvent.class, ThreadMode.MAIN), new SubscriberMethodInfo("onVehicleInfoUpdated", VehicleInfoEvent.OnVehicleInfoUpdated.class, ThreadMode.MAIN), new SubscriberMethodInfo("onDashboardStatusChange", DashboardStatusEvent.class, ThreadMode.MAIN), new SubscriberMethodInfo("onNavigatorVehicleEvent", NavigatorVehicleConnect.class, ThreadMode.MAIN)}));
        putIndex(new SimpleSubscriberInfo(VehicleListFragment.class, true, new SubscriberMethodInfo[]{new SubscriberMethodInfo("onAppStatusChange", AppStatusEvent.class, ThreadMode.MAIN)}));
        putIndex(new SimpleSubscriberInfo(UserProfileFragment.class, true, new SubscriberMethodInfo[]{new SubscriberMethodInfo("onAppStatusChange", AppStatusEvent.class, ThreadMode.MAIN)}));
        putIndex(new SimpleSubscriberInfo(HomeFragment.class, true, new SubscriberMethodInfo[]{new SubscriberMethodInfo("onAppStatusChange", AppStatusEvent.class, ThreadMode.MAIN), new SubscriberMethodInfo("onDashboardStatusChange", DashboardStatusEvent.class, ThreadMode.MAIN), new SubscriberMethodInfo("onVehicleInfoUpdated", VehicleInfoEvent.OnVehicleInfoUpdated.class, ThreadMode.MAIN)}));
        putIndex(new SimpleSubscriberInfo(DeviceConfigurationPresenter.class, true, new SubscriberMethodInfo[]{new SubscriberMethodInfo("onDisconnection", ConnectionEvent.Pmp2.OnDisconnected.class, ThreadMode.MAIN), new SubscriberMethodInfo("onBTRouterCommandTimeoutEvent", ConnectionEvent.Pmp2.BtCommandTimeoutEvent.class, ThreadMode.MAIN), new SubscriberMethodInfo("onAssociatedTableReading", ReplyEvent.ReadAssociatedTableRow.class, ThreadMode.MAIN), new SubscriberMethodInfo("onAssociatedModified", ReplyEvent.EditAssociatedDevice.class, ThreadMode.MAIN), new SubscriberMethodInfo("onAssociatedDelete", ReplyEvent.DeleteAssociatedDevice.class, ThreadMode.MAIN), new SubscriberMethodInfo("onAssociationEnd", AssociationEvent.OnAssociationEnd.class, ThreadMode.MAIN)}));
        putIndex(new SimpleSubscriberInfo(ConnectionPairingPresenter.class, true, new SubscriberMethodInfo[]{new SubscriberMethodInfo("onVehicleFound", ConnectionEvent.Pmp2.OnVehicleFound.class, ThreadMode.MAIN), new SubscriberMethodInfo("onVehicleFound", ConnectionEvent.Pmp4.OnVehicleFound.class, ThreadMode.MAIN), new SubscriberMethodInfo("onVehicleNotFound", ConnectionEvent.Pmp4.OnVehicleNotFound.class, ThreadMode.MAIN), new SubscriberMethodInfo("onVehicleFound", ConnectionEvent.Pmp3.OnVehicleFound.class, ThreadMode.MAIN)}));
        putIndex(new SimpleSubscriberInfo(DataManager.class, true, new SubscriberMethodInfo[]{new SubscriberMethodInfo("onConnected", ConnectionEvent.Pmp2.OnConnected.class, ThreadMode.MAIN), new SubscriberMethodInfo("onDisconnect", ConnectionEvent.Pmp2.OnDisconnected.class, ThreadMode.MAIN), new SubscriberMethodInfo("onConnected", ConnectionEvent.Pmp3.OnConnected.class, ThreadMode.MAIN), new SubscriberMethodInfo("onIgnitionStatusChange", ConnectionEvent.Pmp3.OnIgnitionStatusChanged.class, ThreadMode.MAIN), new SubscriberMethodInfo("onDisconnect", ConnectionEvent.Pmp3.OnDisconnected.class, ThreadMode.MAIN), new SubscriberMethodInfo("onConnected", ConnectionEvent.Pmp4.OnConnected.class, ThreadMode.MAIN), new SubscriberMethodInfo("onDisconnect", ConnectionEvent.Pmp4.OnDisconnected.class, ThreadMode.MAIN), new SubscriberMethodInfo("forceDisconnect", ConnectionEvent.Pmp4.ForceDisconnect.class, ThreadMode.MAIN)}));
        putIndex(new SimpleSubscriberInfo(LiveTrackingBaseFragment.class, true, new SubscriberMethodInfo[]{new SubscriberMethodInfo("onDataReceived", VehicleManagerEvent.OnLowLatencyDataUpdated.class, ThreadMode.MAIN)}));
        putIndex(new SimpleSubscriberInfo(DeviceListPresenter.class, true, new SubscriberMethodInfo[]{new SubscriberMethodInfo("onDisconnection", ConnectionEvent.Pmp2.OnDisconnected.class, ThreadMode.MAIN), new SubscriberMethodInfo("onTimeout", ConnectionEvent.Pmp2.BtCommandTimeoutEvent.class, ThreadMode.MAIN), new SubscriberMethodInfo("onInquiryEntry", InquiryEvent.Entry.class, ThreadMode.MAIN), new SubscriberMethodInfo("onInquiryEnd", InquiryEvent.End.class, ThreadMode.MAIN), new SubscriberMethodInfo("onDeviceList", ReplyEvent.DeviceList.class, ThreadMode.MAIN), new SubscriberMethodInfo("onReadAssociatedTableRow", ReplyEvent.ReadAssociatedTableRow.class, ThreadMode.MAIN)}));
    }

    private static void putIndex(SubscriberInfo info) {
        SUBSCRIBER_INDEX.put(info.getSubscriberClass(), info);
    }

    @Override // org.greenrobot.eventbus.meta.SubscriberInfoIndex
    public SubscriberInfo getSubscriberInfo(Class<?> subscriberClass) {
        SubscriberInfo subscriberInfo = SUBSCRIBER_INDEX.get(subscriberClass);
        if (subscriberInfo != null) {
            return subscriberInfo;
        }
        return null;
    }
}
