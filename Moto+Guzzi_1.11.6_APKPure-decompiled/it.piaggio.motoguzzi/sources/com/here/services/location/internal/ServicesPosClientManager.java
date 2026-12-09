package com.here.services.location.internal;

import android.location.Location;
import android.os.Handler;
import com.here.odnp.posclient.IPosClientManager;
import com.here.odnp.posclient.pos.IPositioningSession;
import com.here.odnp.util.DeviceMonitor;
import com.here.odnp.util.Log;
import com.here.odnp.util.MasterThread;
import com.here.posclient.PositioningFeature;
import com.here.posclient.Status;
import com.here.posclient.UpdateOptions;
import com.here.posclient.sensors.GeneralActivityResult;
import com.here.services.common.PositioningError;
import com.here.services.common.Types;
import com.here.services.location.util.LocationHelper;
import com.here.services.util.HereServicesUtil;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public class ServicesPosClientManager implements ISdkPosClientManager {
    private static final long MONITOR_CHANGE_BATCH_DELAY = 1000;
    private static final String TAG = "services.location.internal.ServicesPosClientManager";
    private final ListenerProxy mListenerProxy;
    private final IPosClientManager mPosClientManager;
    private IPositioningSession mPositioning;

    private static class Request implements IPositioningSession.StatusListener {
        private static final AtomicInteger mLatestRequestId = new AtomicInteger();

        void onRequestFailed(Status status) {
        }

        private Request() {
        }

        @Override // com.here.odnp.posclient.pos.IPositioningSession.StatusListener
        public synchronized void onRequestCompleted(int i, Status status) {
            if (mLatestRequestId.get() != i) {
                return;
            }
            if (status != Status.Ok) {
                onRequestFailed(status);
            }
        }

        public synchronized boolean make(IPositioningSession iPositioningSession, UpdateOptions updateOptions) {
            int updateOptions2 = iPositioningSession.setUpdateOptions(updateOptions, this);
            if (updateOptions2 == Integer.MIN_VALUE) {
                return false;
            }
            mLatestRequestId.set(updateOptions2);
            return true;
        }

        public synchronized void makeForced(IPositioningSession iPositioningSession, UpdateOptions updateOptions) {
            mLatestRequestId.set(iPositioningSession.setUpdateOptions(updateOptions));
        }
    }

    class ListenerProxy implements IPositioningSession.ILocationListener, DeviceMonitor.Listener {
        UpdateOptions mEffectiveOptions;
        final IPositioningSession.ILocationListener mListener;
        DeviceMonitor mMonitor;
        UpdateOptions mReducedRequestedOptions;
        UpdateOptions mRequestedOptions;
        Runnable mOnCompletedCallback = new Runnable() { // from class: com.here.services.location.internal.ServicesPosClientManager.ListenerProxy.1
            @Override // java.lang.Runnable
            public void run() {
            }
        };
        final Handler mHandler = new Handler(MasterThread.getInstance().getLooper());
        Runnable mOptionsChangedTask = new OptionsChangedTask();

        @Override // com.here.odnp.util.DeviceMonitor.Listener
        public void onMonitoringStarted(DeviceMonitor.Listener.MonitorType monitorType, boolean z) {
        }

        @Override // com.here.odnp.util.DeviceMonitor.Listener
        public void onMonitoringStopped(DeviceMonitor.Listener.MonitorType monitorType) {
        }

        class OptionsChangedTask implements Runnable {
            UpdateOptions mPreviousEffectiveOptions;
            UpdateOptions mPreviousReducedRequestOptions;

            OptionsChangedTask() {
            }

            @Override // java.lang.Runnable
            public void run() {
                IPositioningSession iPositioningSession;
                Log.v(ServicesPosClientManager.TAG, "OptionsChangedTask.run", new Object[0]);
                if (!ListenerProxy.this.mEffectiveOptions.isEqual(this.mPreviousEffectiveOptions)) {
                    this.mPreviousEffectiveOptions = new UpdateOptions(ListenerProxy.this.mEffectiveOptions);
                    ListenerProxy listenerProxy = ListenerProxy.this;
                    listenerProxy.onOptionsChanged(listenerProxy.mRequestedOptions, ListenerProxy.this.mEffectiveOptions);
                } else {
                    Log.v(ServicesPosClientManager.TAG, "OptionsChangedTask.run: No change in effective options", new Object[0]);
                }
                if (!ListenerProxy.this.mReducedRequestedOptions.isEqual(this.mPreviousReducedRequestOptions)) {
                    this.mPreviousReducedRequestOptions = new UpdateOptions(ListenerProxy.this.mReducedRequestedOptions);
                    synchronized (ServicesPosClientManager.this) {
                        iPositioningSession = ServicesPosClientManager.this.mPositioning;
                    }
                    ServicesPosClientManager.this.onSetUpdateOptions(iPositioningSession, ListenerProxy.this.mReducedRequestedOptions);
                    return;
                }
                Log.v(ServicesPosClientManager.TAG, "OptionsChangedTask.run: No change in request options", new Object[0]);
            }
        }

        ListenerProxy(IPositioningSession.ILocationListener iLocationListener) {
            this.mListener = iLocationListener;
        }

        void setRequestedOptions(UpdateOptions updateOptions) {
            stopMonitoring();
            this.mOptionsChangedTask = new OptionsChangedTask();
            UpdateOptions updateOptions2 = new UpdateOptions(updateOptions);
            this.mRequestedOptions = updateOptions2;
            this.mReducedRequestedOptions = buildReducedOptions(updateOptions2);
            this.mEffectiveOptions = buildEffectiveOptions(this.mRequestedOptions);
            this.mMonitor = createDeviceMonitor(this.mRequestedOptions);
            startMonitoring();
            if (this.mRequestedOptions.isEqual(this.mEffectiveOptions)) {
                return;
            }
            onOptionsChanged(this.mRequestedOptions, this.mEffectiveOptions);
        }

        void close() {
            this.mHandler.removeCallbacks(this.mOptionsChangedTask);
            this.mOptionsChangedTask = null;
            stopMonitoring();
        }

        void setOnCompletedCallback(Runnable runnable) {
            this.mOnCompletedCallback = runnable;
        }

        @Override // com.here.odnp.posclient.pos.IPositioningSession.ILocationListener
        public void onLocationInfoChanged(PositioningError positioningError) {
            this.mListener.onLocationInfoChanged(positioningError);
        }

        @Override // com.here.odnp.posclient.pos.IPositioningSession.ILocationListener
        public void onLocationChanged(Location location) {
            this.mListener.onLocationChanged(location);
            reportRequestCompleted();
        }

        @Override // com.here.odnp.posclient.pos.IPositioningSession.ILocationListener
        public void onOptionsChanged(UpdateOptions updateOptions, UpdateOptions updateOptions2) {
            this.mListener.onOptionsChanged(updateOptions, updateOptions2);
        }

        @Override // com.here.odnp.posclient.pos.IPositioningSession.ILocationListener
        public void onLocationResolvingFailed(PositioningError positioningError) {
            this.mListener.onLocationResolvingFailed(positioningError);
            reportRequestCompleted();
        }

        @Override // com.here.odnp.posclient.pos.IPositioningSession.ILocationListener
        public void onClosed() {
            synchronized (ServicesPosClientManager.this) {
                ServicesPosClientManager.this.mPositioning = null;
            }
            this.mListener.onClosed();
        }

        @Override // com.here.odnp.util.DeviceMonitor.Listener
        public void onMonitorStateChanged(DeviceMonitor.Listener.MonitorType monitorType, boolean z) {
            UpdateOptions updateOptionsBuildEffectiveOptions = buildEffectiveOptions(this.mRequestedOptions);
            UpdateOptions updateOptionsBuildReducedOptions = buildReducedOptions(this.mRequestedOptions);
            if (updateOptionsBuildEffectiveOptions.isEqual(this.mEffectiveOptions) && updateOptionsBuildReducedOptions.isEqual(this.mReducedRequestedOptions)) {
                Log.v(ServicesPosClientManager.TAG, "onMonitorStateChanged: No change in effective or reduced request options -> ignored", new Object[0]);
                return;
            }
            this.mHandler.removeCallbacks(this.mOptionsChangedTask);
            this.mEffectiveOptions = updateOptionsBuildEffectiveOptions;
            this.mReducedRequestedOptions = updateOptionsBuildReducedOptions;
            this.mHandler.postDelayed(this.mOptionsChangedTask, 1000L);
        }

        private void reportRequestCompleted() {
            Log.v(ServicesPosClientManager.TAG, "reportRequestCompleted", new Object[0]);
            Runnable runnable = this.mOnCompletedCallback;
            this.mOnCompletedCallback = null;
            if (runnable != null) {
                runnable.run();
            }
        }

        private DeviceMonitor createDeviceMonitor(UpdateOptions updateOptions) {
            DeviceMonitor.Builder builder = new DeviceMonitor.Builder(ServicesPosClientManager.this.mPosClientManager.getContext(), this);
            if (updateOptions.isSourceAllowed(2L) || updateOptions.isSourceAllowed(16L)) {
                builder.setMonitorNetworkLocation(true);
                builder.setMonitorWifi(updateOptions.isTechnologyAllowed(2L));
            }
            if (updateOptions.isSourceAllowed(2L) || updateOptions.isSourceAllowed(16L)) {
                builder.setMonitorCell(updateOptions.isTechnologyAllowed(12L));
            }
            if (updateOptions.isSourceAllowed(64L) || updateOptions.isSourceAllowed(1024L)) {
                builder.setMonitorGps(updateOptions.isTechnologyAllowed(1L));
            }
            return builder.build();
        }

        private void startMonitoring() {
            DeviceMonitor deviceMonitor = this.mMonitor;
            if (deviceMonitor == null) {
                return;
            }
            deviceMonitor.startMonitoring();
        }

        private void stopMonitoring() {
            DeviceMonitor deviceMonitor = this.mMonitor;
            if (deviceMonitor == null) {
                return;
            }
            deviceMonitor.stopMonitoring();
            this.mMonitor = null;
        }

        private UpdateOptions buildEffectiveOptions(UpdateOptions updateOptions) {
            UpdateOptions updateOptions2 = new UpdateOptions(updateOptions);
            if (!HereServicesUtil.isNetworkLocationEnabled(ServicesPosClientManager.this.mPosClientManager.getContext())) {
                updateOptions2.disableSources(18L);
            }
            if (!HereServicesUtil.isGpsLocationEnabled(ServicesPosClientManager.this.mPosClientManager.getContext())) {
                updateOptions2.disableSources(64L);
                updateOptions2.disableSources(1024L);
                updateOptions2.disableTechnologies(1L);
            }
            if (!HereServicesUtil.isPhoneEnabled(ServicesPosClientManager.this.mPosClientManager.getContext())) {
                updateOptions2.disableTechnologies(12L);
            }
            if (!HereServicesUtil.isWifiScanEnabled(ServicesPosClientManager.this.mPosClientManager.getContext())) {
                updateOptions2.disableTechnologies(2L);
            }
            return updateOptions2;
        }

        private UpdateOptions buildReducedOptions(UpdateOptions updateOptions) {
            UpdateOptions updateOptions2 = new UpdateOptions(updateOptions);
            if (!HereServicesUtil.isNetworkLocationEnabled(ServicesPosClientManager.this.mPosClientManager.getContext())) {
                updateOptions2.disableSources(18L);
            }
            if (!HereServicesUtil.isGpsLocationEnabled(ServicesPosClientManager.this.mPosClientManager.getContext())) {
                updateOptions2.disableSources(64L);
                updateOptions2.disableSources(1024L);
                updateOptions2.disableTechnologies(1L);
            }
            return updateOptions2;
        }

        UpdateOptions getEffectiveOptions() {
            return this.mEffectiveOptions;
        }

        UpdateOptions getRequestedOptions() {
            UpdateOptions updateOptions = this.mRequestedOptions;
            return (updateOptions == null || !updateOptions.alwaysUseRequestedOptions) ? this.mReducedRequestedOptions : this.mRequestedOptions;
        }
    }

    private ServicesPosClientManager(IPosClientManager iPosClientManager, IPositioningSession.ILocationListener iLocationListener) {
        this.mListenerProxy = new ListenerProxy(iLocationListener);
        this.mPosClientManager = iPosClientManager;
    }

    public static ISdkPosClientManager create(IPosClientManager iPosClientManager, IPositioningSession.ILocationListener iLocationListener) {
        return new ServicesPosClientManager(iPosClientManager, iLocationListener);
    }

    @Override // com.here.services.location.internal.ISdkPosClientManager
    public boolean requestSingleUpdate(UpdateOptions updateOptions, IPositioningSession.ILocationListener iLocationListener) {
        Log.v(TAG, "requestSingleUpdate: %s", updateOptions);
        ListenerProxy listenerProxy = new ListenerProxy(iLocationListener);
        listenerProxy.setRequestedOptions(updateOptions);
        final IPositioningSession iPositioningSessionCreateOpenedPositioningSession = createOpenedPositioningSession(listenerProxy);
        if (iPositioningSessionCreateOpenedPositioningSession == null) {
            listenerProxy.onLocationResolvingFailed(new PositioningError(Status.GeneralError));
            return false;
        }
        listenerProxy.setOnCompletedCallback(new Runnable() { // from class: com.here.services.location.internal.ServicesPosClientManager.1
            @Override // java.lang.Runnable
            public void run() {
                Log.v(ServicesPosClientManager.TAG, "requestSingleUpdate: setOnCompletedCallback", new Object[0]);
                iPositioningSessionCreateOpenedPositioningSession.close();
            }
        });
        if (updateOptions.clearDataItemsSet) {
            iPositioningSessionCreateOpenedPositioningSession.clearData(updateOptions.clearDataItems);
        }
        return iPositioningSessionCreateOpenedPositioningSession.requestSingleUpdate(listenerProxy.getRequestedOptions());
    }

    @Override // com.here.services.location.internal.ISdkPosClientManager
    public synchronized boolean startLocationUpdates(UpdateOptions updateOptions) {
        Log.v(TAG, "startLocationUpdates: %s", updateOptions);
        if (this.mPositioning == null) {
            IPositioningSession iPositioningSessionCreateOpenedPositioningSession = createOpenedPositioningSession(this.mListenerProxy);
            this.mPositioning = iPositioningSessionCreateOpenedPositioningSession;
            if (iPositioningSessionCreateOpenedPositioningSession == null) {
                Log.e(TAG, "startLocationUpdates: Failed to create positioner", new Object[0]);
                return false;
            }
        }
        if (updateOptions.clearDataItemsSet) {
            Log.v(TAG, "startLocationUpdates: clear data item: %d", Integer.valueOf(updateOptions.clearDataItems));
            this.mPositioning.clearData(updateOptions.clearDataItems);
        }
        this.mListenerProxy.setRequestedOptions(updateOptions);
        onSetUpdateOptions(this.mPositioning, this.mListenerProxy.getRequestedOptions());
        return this.mPositioning.startPositionUpdates();
    }

    @Override // com.here.services.location.internal.ISdkPosClientManager
    public synchronized boolean startInjectionUpdates() {
        Log.v(TAG, "startInjectionUpdates", new Object[0]);
        if (this.mPositioning == null) {
            IPositioningSession iPositioningSessionCreateOpenedPositioningSession = createOpenedPositioningSession(this.mListenerProxy);
            this.mPositioning = iPositioningSessionCreateOpenedPositioningSession;
            if (iPositioningSessionCreateOpenedPositioningSession == null) {
                Log.e(TAG, "startLocationUpdates: Failed to create positioner", new Object[0]);
                return false;
            }
        }
        return this.mPositioning.startInjectionUpdates();
    }

    @Override // com.here.services.location.internal.ISdkPosClientManager
    public synchronized boolean injectLocation(Location location) {
        Log.v(TAG, "injectLocation: %s", location);
        IPositioningSession iPositioningSession = this.mPositioning;
        if (iPositioningSession == null) {
            return false;
        }
        return iPositioningSession.injectLocation(location);
    }

    @Override // com.here.services.location.internal.ISdkPosClientManager
    public synchronized boolean injectActivity(GeneralActivityResult generalActivityResult) {
        Log.v(TAG, "injectActivity: %s", generalActivityResult);
        IPositioningSession iPositioningSession = this.mPositioning;
        if (iPositioningSession == null) {
            return false;
        }
        return iPositioningSession.injectActivity(generalActivityResult);
    }

    @Override // com.here.services.location.internal.ISdkPosClientManager
    public synchronized void stopLocationUpdates() {
        Log.v(TAG, "stopLocationUpdates", new Object[0]);
        if (this.mPositioning == null) {
            return;
        }
        this.mListenerProxy.close();
        this.mPositioning.stopPositionUpdates();
        new Request().makeForced(this.mPositioning, new UpdateOptions().setDisabledPowerOptions());
        this.mPositioning.close();
        this.mPositioning = null;
    }

    @Override // com.here.services.location.internal.ISdkPosClientManager
    public synchronized Location getLastPosition() {
        Location lastPosition;
        Log.v(TAG, "getLastPosition", new Object[0]);
        IPositioningSession iPositioningSession = this.mPositioning;
        if (iPositioningSession == null) {
            IPositioningSession iPositioningSessionCreateOpenedPositioningSession = createOpenedPositioningSession(this.mListenerProxy);
            if (iPositioningSessionCreateOpenedPositioningSession != null) {
                try {
                    lastPosition = iPositioningSessionCreateOpenedPositioningSession.getLastPosition();
                    iPositioningSessionCreateOpenedPositioningSession.close();
                } catch (Throwable th) {
                    iPositioningSessionCreateOpenedPositioningSession.close();
                    throw th;
                }
            } else {
                lastPosition = null;
            }
        } else {
            lastPosition = iPositioningSession.getLastPosition();
        }
        return isValidLocation(lastPosition) ? lastPosition : null;
    }

    @Override // com.here.services.location.internal.ISdkPosClientManager
    public synchronized void positioningConsentRevoked() {
        Log.v(TAG, "positioningConsentRevoked", new Object[0]);
        IPositioningSession iPositioningSession = this.mPositioning;
        if (iPositioningSession == null) {
            return;
        }
        iPositioningSession.positioningConsentRevoked();
        this.mPositioning = null;
    }

    @Override // com.here.services.location.internal.ISdkPosClientManager
    public synchronized void toggleFeature(String str, boolean z) {
        IPositioningSession iPositioningSession = this.mPositioning;
        if (iPositioningSession == null) {
            return;
        }
        try {
            iPositioningSession.toggleFeature(PositioningFeature.valueOf(str), z);
        } catch (Exception unused) {
            Log.e(TAG, "toggleFeature: unknown feature: '%s' -> ignored", str);
        }
    }

    @Override // com.here.services.location.internal.ISdkPosClientManager
    public synchronized int availableFeatures() {
        IPositioningSession iPositioningSession = this.mPositioning;
        if (iPositioningSession == null) {
            return (int) PositioningFeature.None.value;
        }
        return iPositioningSession.availableFeatures();
    }

    @Override // com.here.services.location.internal.ISdkPosClientManager
    public synchronized int enabledFeatures() {
        IPositioningSession iPositioningSession = this.mPositioning;
        if (iPositioningSession == null) {
            return (int) PositioningFeature.None.value;
        }
        return iPositioningSession.enabledFeatures();
    }

    IPositioningSession createOpenedPositioningSession(IPositioningSession.ILocationListener iLocationListener) {
        Log.v(TAG, "createOpenedPositioningSession", new Object[0]);
        IPositioningSession iPositioningSessionCreatePositionerSession = this.mPosClientManager.createPositionerSession(iLocationListener);
        if (iPositioningSessionCreatePositionerSession == null) {
            Log.e(TAG, "createOpenedPositioner: Failed to create positioner", new Object[0]);
            return iPositioningSessionCreatePositionerSession;
        }
        if (iPositioningSessionCreatePositionerSession.open()) {
            return iPositioningSessionCreatePositionerSession;
        }
        Log.e(TAG, "createOpenedPositioner: Failed to open positioner", new Object[0]);
        return null;
    }

    boolean isValidLocation(Location location) {
        if (location == null) {
            return false;
        }
        boolean zContains = LocationHelper.getTechnologies(location).contains(Types.Technology.Gnss);
        boolean zIsNetworkLocationEnabled = HereServicesUtil.isNetworkLocationEnabled(this.mPosClientManager.getContext());
        boolean zIsGpsLocationEnabled = HereServicesUtil.isGpsLocationEnabled(this.mPosClientManager.getContext());
        if (!zIsGpsLocationEnabled && !zIsNetworkLocationEnabled) {
            return false;
        }
        if (!zIsNetworkLocationEnabled || zContains) {
            return zIsGpsLocationEnabled && zContains;
        }
        return true;
    }

    void onSetUpdateOptions(final IPositioningSession iPositioningSession, UpdateOptions updateOptions) {
        if (iPositioningSession == null) {
            Log.e(TAG, "onSetUpdateOptions: unable to set new options, session is null", new Object[0]);
        } else {
            if (new Request() { // from class: com.here.services.location.internal.ServicesPosClientManager.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super();
                }

                @Override // com.here.services.location.internal.ServicesPosClientManager.Request
                void onRequestFailed(Status status) {
                    if (status == Status.InvalidArgumentError) {
                        Log.i(ServicesPosClientManager.TAG, "onRequestFailed: invalid argument error, setting disabled options", new Object[0]);
                        makeForced(iPositioningSession, new UpdateOptions().setDisabledPowerOptions());
                    }
                }
            }.make(iPositioningSession, updateOptions)) {
                return;
            }
            Log.e(TAG, "onSetUpdateOptions: request.make() failed", new Object[0]);
        }
    }
}
