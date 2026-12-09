package com.piaggio.bike.data.service;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Looper;
import android.os.Process;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.onesignal.core.internal.database.impl.OneSignalDbContract;
import com.piaggio.bike.connection.R;
import com.piaggio.bike.connection.event.ConnectionEvent;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.sos.SosObserverManager;
import com.piaggio.bike.data.vehicle.IDashboardConnector;
import dagger.hilt.android.AndroidEntryPoint;
import it.dtales.aprilia.navigator.NavigatorMap;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import timber.log.Timber;

/* JADX INFO: compiled from: VehicleService.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 62\u00020\u0001:\u00016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u000e\u001a\u00020\u000fH\u0016J \u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0011H\u0016J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0019\u001a\u00020\u000fH\u0016J\u0010\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001cH\u0007J\u0010\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001eH\u0007J\u0010\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020 H\u0007J\u0010\u0010!\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\"H\u0007J\u0010\u0010#\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020$H\u0007J\u0010\u0010#\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020%H\u0007J\u0010\u0010&\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020'H\u0007J\u0010\u0010!\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020(H\u0007J\u0010\u0010&\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020)H\u0007J\u0010\u0010!\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020*H\u0007J\u0010\u0010&\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020+H\u0007J\u0012\u0010,\u001a\u00020\u000f2\b\u0010-\u001a\u0004\u0018\u00010\u0013H\u0016J\u0010\u0010.\u001a\u00020\u000f2\u0006\u0010/\u001a\u000200H\u0002J\u0010\u00101\u001a\u00020\u000f2\u0006\u00102\u001a\u000203H\u0002J\u0010\u00104\u001a\u0002052\u0006\u00102\u001a\u000203H\u0002R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/piaggio/bike/data/service/VehicleService;", "Landroid/app/Service;", "<init>", "()V", "sosObserverManager", "Lcom/piaggio/bike/data/sos/SosObserverManager;", "getSosObserverManager", "()Lcom/piaggio/bike/data/sos/SosObserverManager;", "setSosObserverManager", "(Lcom/piaggio/bike/data/sos/SosObserverManager;)V", "mBinder", "Landroid/os/IBinder;", "mAllowRebind", "", "onCreate", "", "onStartCommand", "", SDKConstants.PARAM_INTENT, "Landroid/content/Intent;", "flags", "startId", "onBind", "onUnbind", "onRebind", "onDestroy", "onConnecting", NotificationCompat.CATEGORY_EVENT, "Lcom/piaggio/bike/connection/event/ConnectionEvent$OnConnecting;", "onNotFoundError", "Lcom/piaggio/bike/connection/event/ConnectionEvent$NotFoundError;", "onPmp2VehicleFound", "Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp2$OnVehicleFound;", "onConnected", "Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp2$OnConnected;", "onConnectionError", "Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp2$OnConnectionError;", "Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp4$OnConnectionError;", "onDisconnection", "Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp2$OnDisconnected;", "Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp3$OnConnected;", "Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp3$OnDisconnected;", "Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp4$OnConnected;", "Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp4$OnDisconnected;", "onTaskRemoved", "rootIntent", "initChannels", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "updateNotification", "content", "", "buildNotification", "Landroid/app/Notification;", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class VehicleService extends Hilt_VehicleService {
    private static final String CHANNEL_DESCRIPTION = "Live Tracking Notification";
    private static final String CHANNEL_ID = "liveTrackingNotificationChannelId";
    private static final String CHANNEL_NAME = "Live Tracking";
    public static final String EXTRA_DBC_FILENAME = "dbcFilename";
    public static final String EXTRA_DBC_RESOURCE_ID = "dbcResourceId";
    public static final String EXTRA_VEHICLE_SERIAL = "serial";
    private static final int SERVICE_ID = 60;
    private static final int START_MODE = 2;
    private final boolean mAllowRebind;
    private final IBinder mBinder;

    @Inject
    public SosObserverManager sosObserverManager;

    public final SosObserverManager getSosObserverManager() {
        SosObserverManager sosObserverManager = this.sosObserverManager;
        if (sosObserverManager != null) {
            return sosObserverManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sosObserverManager");
        return null;
    }

    public final void setSosObserverManager(SosObserverManager sosObserverManager) {
        Intrinsics.checkNotNullParameter(sosObserverManager, "<set-?>");
        this.sosObserverManager = sosObserverManager;
    }

    @Override // com.piaggio.bike.data.service.Hilt_VehicleService, android.app.Service
    public void onCreate() {
        super.onCreate();
        Timber.INSTANCE.d("onCreate", new Object[0]);
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        initChannels(applicationContext);
        EventBus.getDefault().register(this);
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            Looper.prepare();
            Looper.loop();
            looperMyLooper = Looper.myLooper();
        }
        DataManager dataManager = DataManager.INSTANCE;
        Context baseContext = getBaseContext();
        Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
        dataManager.registerReceiver(baseContext);
        if (looperMyLooper != null) {
            DataManager.INSTANCE.setupConnectionLooper(looperMyLooper);
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onStartCommand(intent, flags, startId);
        Timber.INSTANCE.d("onStartCommand", new Object[0]);
        String string3 = getString(R.string.service_status_waiting);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        startForeground(60, buildNotification(string3));
        Bundle extras = intent.getExtras();
        if (extras == null) {
            throw new IllegalArgumentException("dbcRawResourceId is null");
        }
        int i = extras.getInt(EXTRA_DBC_RESOURCE_ID);
        Bundle extras2 = intent.getExtras();
        if (extras2 == null || (string = extras2.getString(EXTRA_DBC_FILENAME)) == null) {
            throw new IllegalArgumentException("dbcFilename is null");
        }
        Bundle extras3 = intent.getExtras();
        if (extras3 == null || (string2 = extras3.getString(EXTRA_VEHICLE_SERIAL)) == null) {
            throw new IllegalArgumentException("vehicleSerial is null");
        }
        long integer = getResources().getInteger(com.piaggio.bike.R.integer.btroutermanager_connection_tick_rate);
        IDashboardConnector dashboardConnector = DataManager.INSTANCE.getDashboardConnector();
        if (dashboardConnector == null) {
            return 2;
        }
        dashboardConnector.connect(i, string, string2, integer);
        return 2;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Timber.INSTANCE.d("onBind", new Object[0]);
        return this.mBinder;
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Timber.INSTANCE.d("onUnbind", new Object[0]);
        return this.mAllowRebind;
    }

    @Override // android.app.Service
    public void onRebind(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Timber.INSTANCE.d("onRebind", new Object[0]);
    }

    @Override // android.app.Service
    public void onDestroy() {
        Timber.INSTANCE.d("onDestroy", new Object[0]);
        getSosObserverManager().destroy();
        EventBus.getDefault().unregister(this);
        DataManager dataManager = DataManager.INSTANCE;
        Context baseContext = getBaseContext();
        Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
        dataManager.onServiceDestroyed(baseContext);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onConnecting(ConnectionEvent.OnConnecting event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String string = getString(R.string.service_status_connecting);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        updateNotification(string);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onNotFoundError(ConnectionEvent.NotFoundError event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String string = getString(R.string.service_status_discovery_empty);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        updateNotification(string);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onPmp2VehicleFound(ConnectionEvent.Pmp2.OnVehicleFound event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String string = getString(R.string.service_status_vehicle_found);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        updateNotification(string);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onConnected(ConnectionEvent.Pmp2.OnConnected event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String string = getString(R.string.service_status_connected);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        updateNotification(string);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onConnectionError(ConnectionEvent.Pmp2.OnConnectionError event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String string = getString(R.string.service_status_connection_error);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        updateNotification(string);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onConnectionError(ConnectionEvent.Pmp4.OnConnectionError event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String string = getString(R.string.service_status_connection_error);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        updateNotification(string);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDisconnection(ConnectionEvent.Pmp2.OnDisconnected event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String string = getString(R.string.service_status_disconnection);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        updateNotification(string);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onConnected(ConnectionEvent.Pmp3.OnConnected event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String string = getString(R.string.service_status_connected);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        updateNotification(string);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDisconnection(ConnectionEvent.Pmp3.OnDisconnected event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String string = getString(R.string.service_status_disconnection);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        updateNotification(string);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onConnected(ConnectionEvent.Pmp4.OnConnected event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String string = getString(R.string.service_status_connected);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        updateNotification(string);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDisconnection(ConnectionEvent.Pmp4.OnDisconnected event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String string = getString(R.string.service_status_disconnection);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        updateNotification(string);
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent rootIntent) {
        Timber.INSTANCE.d("onTaskRemoved", new Object[0]);
        NavigatorMap.INSTANCE.clearSharedInstance();
        stopForeground(1);
        stopSelf();
        Process.killProcess(Process.myPid());
    }

    private final void initChannels(Context context) {
        Object systemService = context.getSystemService(OneSignalDbContract.NotificationTable.TABLE_NAME);
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationChannel notificationChannel = new NotificationChannel(CHANNEL_ID, CHANNEL_NAME, 3);
        notificationChannel.setDescription(CHANNEL_DESCRIPTION);
        notificationChannel.setShowBadge(false);
        notificationChannel.setSound(null, null);
        ((NotificationManager) systemService).createNotificationChannel(notificationChannel);
    }

    private final void updateNotification(String content) {
        Notification notificationBuildNotification = buildNotification(content);
        Object systemService = getSystemService(OneSignalDbContract.NotificationTable.TABLE_NAME);
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        ((NotificationManager) systemService).notify(60, notificationBuildNotification);
    }

    private final Notification buildNotification(String content) {
        VehicleService vehicleService = this;
        Notification notificationBuild = new NotificationCompat.Builder(vehicleService, CHANNEL_ID).setContentTitle(getText(R.string.service_status_title)).setContentText(content).setChannelId(CHANNEL_ID).setSmallIcon(com.piaggio.bike.R.drawable.ic_stat_notify).setColor(ContextCompat.getColor(vehicleService, com.piaggio.bike.R.color.appColorAccent)).setLocalOnly(true).build();
        Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
        return notificationBuild;
    }
}
