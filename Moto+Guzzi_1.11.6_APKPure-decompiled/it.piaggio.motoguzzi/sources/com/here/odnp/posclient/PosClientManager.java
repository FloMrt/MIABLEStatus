package com.here.odnp.posclient;

import android.content.Context;
import android.location.GnssMeasurementsEvent;
import android.location.Location;
import android.os.Bundle;
import android.os.HandlerThread;
import com.here.odnp.adaptations.BatteryManager;
import com.here.odnp.adaptations.IMeasurementResultHandler;
import com.here.odnp.adaptations.MeasurementProvider;
import com.here.odnp.adaptations.NetworkManager;
import com.here.odnp.adaptations.ScreenManager;
import com.here.odnp.cell.ICellManager;
import com.here.odnp.cell.PlatformCellManager;
import com.here.odnp.config.OdnpConfigStatic;
import com.here.odnp.gnss.GnssObservationConverter;
import com.here.odnp.gnss.IGnssManager;
import com.here.odnp.gnss.PlatformGnssManager;
import com.here.odnp.net.IConnectivityManager;
import com.here.odnp.net.PlatformConnectivityManager;
import com.here.odnp.posclient.analytics.IUsageTrackingSession;
import com.here.odnp.posclient.analytics.UsageTrackingSession;
import com.here.odnp.posclient.auth.AuthSession;
import com.here.odnp.posclient.auth.IAuthSession;
import com.here.odnp.posclient.consent.ConsentSession;
import com.here.odnp.posclient.consent.IConsentSession;
import com.here.odnp.posclient.crowdsource.hd.HdCrowdsourceSession;
import com.here.odnp.posclient.hd.IHdCrowdsourceSession;
import com.here.odnp.posclient.pos.IPositioningSession;
import com.here.odnp.posclient.pos.PositioningSession;
import com.here.odnp.posclient.simulation.ISimulationSession;
import com.here.odnp.posclient.simulation.SimulationSession;
import com.here.odnp.posclient.test.IPosClientTesterSession;
import com.here.odnp.posclient.test.PosClientTesterSession;
import com.here.odnp.posclient.upload.IUploadSession;
import com.here.odnp.posclient.upload.UploadProxy;
import com.here.odnp.posclient.upload.UploadSession;
import com.here.odnp.posclient.usb.UsbDeviceFd;
import com.here.odnp.sensors.InjectionSensorManager;
import com.here.odnp.util.DeviceMonitor;
import com.here.odnp.util.HandlerTask;
import com.here.odnp.util.Log;
import com.here.odnp.util.OdnpFileManager;
import com.here.odnp.util.SafeHandler;
import com.here.odnp.util.SyncHandlerTask;
import com.here.odnp.util.TrafficMonitor;
import com.here.odnp.util.WakeLock;
import com.here.odnp.wifi.IWifiManager;
import com.here.odnp.wifi.PlatformWifiManager;
import com.here.odnp.wifi.WifiFilter;
import com.here.posclient.CellMeasurement;
import com.here.posclient.CellularStatus;
import com.here.posclient.ClientConfiguration;
import com.here.posclient.ConsentState;
import com.here.posclient.GnssStatus;
import com.here.posclient.INetworkManager;
import com.here.posclient.IPosClientObserver;
import com.here.posclient.InitOptions;
import com.here.posclient.MeasurementType;
import com.here.posclient.PosApplicationInfo;
import com.here.posclient.PosClientLib;
import com.here.posclient.PositionEstimate;
import com.here.posclient.PositioningFeature;
import com.here.posclient.Status;
import com.here.posclient.StatusCallback;
import com.here.posclient.UpdateOptions;
import com.here.posclient.WifiMeasurement;
import com.here.posclient.WifiStatus;
import com.here.posclient.analytics.Tracker;
import com.here.posclient.analytics.UsageTrackingListener;
import com.here.posclient.auth.AuthData;
import com.here.posclient.auth.AuthListener;
import com.here.posclient.auth.AuthUtils;
import com.here.posclient.crowdsource.hd.ControlEvent;
import com.here.posclient.crowdsource.hd.IActivityEventDispatcher;
import com.here.posclient.ext.Auth;
import com.here.posclient.ext.Consent;
import com.here.posclient.ext.HdWifiControl;
import com.here.posclient.ext.PositioningControl;
import com.here.posclient.ext.RndExtension;
import com.here.posclient.ext.TestTrackSimulation;
import com.here.posclient.ext.Upload;
import com.here.posclient.ext.UsageTracking;
import com.here.posclient.sensors.ActivityResult;
import com.here.posclient.sensors.GeneralActivityResult;
import com.here.posclient.sensors.ISensorManager;
import com.here.posclient.upload.UploadListener;
import com.here.posclient.upload.UploadOptions;
import com.here.services.common.PositioningError;
import com.here.services.util.HereServicesUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public class PosClientManager implements IPosClientObserver, IPosClientManager, BatteryManager.IListener, DeviceMonitor.Listener, IMeasurementResultHandler, IConnectivityManager.IConnectivityListener, ISensorManager.Listener, ScreenManager.IListener {
    private static final int DEFAULT_CLEAR_DATA_FLAGS = 6153;
    private static final String METADATA_TEST_LIBRARY = "com.here.sdk.use_testing_library";
    private static final String TAG = "odnp.posclient.PosClientManager";
    private String mAndroidAppId;
    private AuthData mAuthData;
    private final Set<AuthSession> mAuths;
    private final BatteryManager mBatteryManager;
    private Long mCellularLimit;
    private boolean mCleanBeforeStart;
    private ClientConfiguration mClientConfiguration;
    private final Set<ConsentSession> mConsents;
    private final Context mContext;
    private String mDataDir;
    private final DeviceMonitor mDeviceMonitor;
    private boolean mDontStartEngines;
    private boolean mEnableDirectBootMode;
    private boolean mEnableInstantCrowdsourcing;
    private boolean mEnableSubprocessorEndpoint;
    private final AtomicBoolean mEnginesStopped;
    private Long mFeatures;
    private final SafeHandler mHandler;
    private final HandlerThread mHandlerThread;
    private final Set<HdCrowdsourceSession> mHdCrowdsourceSessions;
    private long mHttpAdaptationPointer;
    private boolean mIsBlacklistedMcc;
    private boolean mKeepCollectorFiles;
    private boolean mKeepHdWifiCollectorFiles;
    private final Object mLogCapture;
    private String mLogDir;
    private final MeasurementProvider mMeasurementProvider;
    private final NetworkManager mNetworkManager;
    private boolean mOfflineMode;
    private final AtomicBoolean mPosClientInitialized;
    private final Set<PositioningSession> mPositioners;
    private final AtomicInteger mRequestId;
    private final ScreenManager mScreenManager;
    private final InjectionSensorManager mSensorManager;
    private final Set<SimulationSession> mSimulators;
    private boolean mStoreLastKnownLocation;
    private final Set<PosClientTesterSession> mTesters;
    private TrafficMonitor mTrafficMonitor;
    private UpdateOptions mUpdateOptions;
    private final UploadProxy mUploadProxy;
    private final Set<UploadSession> mUploadSessions;
    private final Set<UsageTrackingSession> mUsageTrackers;
    private final IWakeLock mWakeLock;
    private final PlatformWifiManager.WifiThrottleStatusObserver mWifiThrottleObserver;
    private boolean mWithoutConsent;
    private String mWorkingDir;

    private interface IWakeLock {
        void acquire();

        void release();
    }

    public void dumpFingerprints() {
    }

    public void overrideConfiguration(String str) {
    }

    public void sendFingerprints() {
    }

    public void setUsername(String str) {
    }

    public void stopHDWifiStateMonitoring(IPosClientTesterSession.HDWifiStateListener hDWifiStateListener) {
    }

    private static String getPosLibraryName(Context context) {
        return "";
    }

    private static void loadNativeLibraries(Context context) {
        String posLibraryName = getPosLibraryName(context);
        if (posLibraryName.isEmpty()) {
            return;
        }
        Log.v(TAG, "loadNativeLibraries: Loading %s", posLibraryName);
        System.loadLibrary(posLibraryName);
    }

    private PosClientManager(Context context, Bundle bundle) {
        HandlerThread handlerThread = new HandlerThread("PosClientManager.Handler");
        this.mHandlerThread = handlerThread;
        this.mStoreLastKnownLocation = true;
        this.mUpdateOptions = new UpdateOptions().setDisabledPowerOptions();
        this.mPositioners = new HashSet();
        this.mTesters = new HashSet();
        this.mSimulators = new HashSet();
        this.mUsageTrackers = new HashSet();
        this.mAuths = new HashSet();
        this.mConsents = new HashSet();
        this.mUploadSessions = new HashSet();
        this.mHdCrowdsourceSessions = new HashSet();
        this.mEnginesStopped = new AtomicBoolean();
        this.mPosClientInitialized = new AtomicBoolean();
        this.mRequestId = new AtomicInteger();
        this.mWifiThrottleObserver = new PlatformWifiManager.WifiThrottleStatusObserver() { // from class: com.here.odnp.posclient.PosClientManager.1
            @Override // com.here.odnp.wifi.PlatformWifiManager.WifiThrottleStatusObserver
            public void onThrottleStatusChanged(final boolean z) {
                if (PosClientManager.this.isPosclientInitialized()) {
                    PosClientManager.this.mHandler.post(new Runnable() { // from class: com.here.odnp.posclient.PosClientManager.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            PositioningControl.setWifiThrottleEnabled(z);
                        }
                    });
                }
            }
        };
        Log.v(TAG, "PosClientManager: version: %s", OdnpConfigStatic.SW_VERSION);
        loadNativeLibraries(context);
        this.mLogCapture = null;
        this.mContext = context;
        this.mWakeLock = createWakeLock(context);
        this.mMeasurementProvider = new MeasurementProvider(this);
        this.mNetworkManager = new NetworkManager(this);
        this.mSensorManager = new InjectionSensorManager(this);
        this.mBatteryManager = new BatteryManager(context, this);
        this.mUploadProxy = new UploadProxy(context, this);
        this.mScreenManager = new ScreenManager(context, this);
        fetchArguments(context, bundle);
        handlerThread.start();
        this.mHandler = new SafeHandler(handlerThread.getLooper());
        DeviceMonitor.Builder builder = new DeviceMonitor.Builder(context, this);
        builder.setMonitorCountryCode(true, OdnpConfigStatic.MCC_BLACKLIST);
        DeviceMonitor deviceMonitorBuild = builder.build();
        this.mDeviceMonitor = deviceMonitorBuild;
        deviceMonitorBuild.startMonitoring();
    }

    public static IPosClientManager open(Context context, Bundle bundle) {
        PosClientManager posClientManager = new PosClientManager(context, bundle);
        if (posClientManager.initialize()) {
            return posClientManager;
        }
        posClientManager.close();
        return null;
    }

    @Override // com.here.odnp.posclient.IPosClientManager
    public void close() {
        uninitialize();
    }

    @Override // com.here.odnp.posclient.IPosClientManager
    public boolean updateOptions(Bundle bundle) {
        if (bundle.containsKey(InitOptions.KEY_OPTION_OFFLINE_MODE)) {
            setOfflineMode(bundle.getBoolean(InitOptions.KEY_OPTION_OFFLINE_MODE, false));
            bundle.remove(InitOptions.KEY_OPTION_OFFLINE_MODE);
        }
        Log.v(TAG, "updateOptions: options now: " + bundle, new Object[0]);
        if (bundle.containsKey(InitOptions.KEY_OPTION_SUBPROCESSOR_ENDPOINT)) {
            setSubprocessorEndpointEnabled(bundle.getBoolean(InitOptions.KEY_OPTION_SUBPROCESSOR_ENDPOINT, false));
            bundle.remove(InitOptions.KEY_OPTION_SUBPROCESSOR_ENDPOINT);
        }
        if (bundle.isEmpty()) {
            return true;
        }
        Log.v(TAG, "updateOptions: these option can't be updated on the fly: " + bundle, new Object[0]);
        return true;
    }

    @Override // com.here.odnp.posclient.IPosClientManager
    public Context getContext() {
        return this.mContext;
    }

    @Override // com.here.odnp.posclient.IPosClientManager
    public ClientConfiguration getClientConfiguration() {
        return this.mClientConfiguration;
    }

    @Override // com.here.odnp.util.DeviceMonitor.Listener
    public void onMonitoringStarted(DeviceMonitor.Listener.MonitorType monitorType, boolean z) {
        this.mIsBlacklistedMcc = z;
    }

    @Override // com.here.odnp.util.DeviceMonitor.Listener
    public void onMonitorStateChanged(DeviceMonitor.Listener.MonitorType monitorType, boolean z) {
        this.mIsBlacklistedMcc = z;
        Log.v(TAG, "onMonitorStateChanged: blacklisted MCC change detected, state: " + Boolean.toString(z), new Object[0]);
        this.mHandler.post(new Runnable() { // from class: com.here.odnp.posclient.PosClientManager.2
            @Override // java.lang.Runnable
            public void run() {
                if (PosClientManager.this.mIsBlacklistedMcc) {
                    PosClientManager.this.setAllPositioningFeatures(Long.valueOf(PositioningFeature.All.value), false);
                } else {
                    PosClientManager posClientManager = PosClientManager.this;
                    posClientManager.setAllPositioningFeatures(posClientManager.mFeatures, true);
                }
            }
        });
    }

    @Override // com.here.odnp.util.DeviceMonitor.Listener
    public void onMonitoringStopped(DeviceMonitor.Listener.MonitorType monitorType) {
        this.mIsBlacklistedMcc = false;
    }

    public void logLta(final String str) {
        if (isPosclientInitialized()) {
            this.mHandler.post(new Runnable() { // from class: com.here.odnp.posclient.PosClientManager.3
                @Override // java.lang.Runnable
                public void run() {
                    PosClientLib.logLta(str);
                }
            });
        }
    }

    public void refreshRemoteConfiguration() {
        if (isPosclientInitialized()) {
            this.mHandler.post(new Runnable() { // from class: com.here.odnp.posclient.PosClientManager.4
                @Override // java.lang.Runnable
                public void run() {
                    RndExtension.refreshRemoteConfiguration();
                }
            });
        }
    }

    public void dumpRemoteConfiguration() {
        if (isPosclientInitialized()) {
            this.mHandler.post(new Runnable() { // from class: com.here.odnp.posclient.PosClientManager.5
                @Override // java.lang.Runnable
                public void run() {
                    RndExtension.dumpRemoteConfiguration();
                }
            });
        }
    }

    @Override // com.here.odnp.adaptations.IMeasurementResultHandler
    public void handleGnssStatus(final GnssStatus gnssStatus) {
        if (!isPosclientInitialized()) {
            Log.w(TAG, "handleGnssStatus: posclient not initialized -> ignored", new Object[0]);
        } else {
            Log.v(TAG, "handleGnssStatus: %s", gnssStatus);
            this.mHandler.post(new Runnable() { // from class: com.here.odnp.posclient.PosClientManager.6
                @Override // java.lang.Runnable
                public void run() {
                    PosClientLib.handleGnssStatusChanged(gnssStatus.toInt());
                }
            });
        }
    }

    @Override // com.here.odnp.adaptations.IMeasurementResultHandler
    public void handleGnssMeasurements(final Object obj) {
        if (!isPosclientInitialized()) {
            Log.w(TAG, "handleGnssMeasurements: posclient not initialized -> ignored", new Object[0]);
        } else {
            this.mHandler.post(new Runnable() { // from class: com.here.odnp.posclient.PosClientManager.7
                @Override // java.lang.Runnable
                public void run() {
                    GnssObservationConverter.resetCapabilitiesChecks();
                    PosClientLib.handleGnssMeasurements(GnssObservationConverter.createObservationHeader((GnssMeasurementsEvent) obj), GnssObservationConverter.createObservationDataArray((GnssMeasurementsEvent) obj));
                }
            });
        }
    }

    @Override // com.here.odnp.adaptations.IMeasurementResultHandler
    public void handleAndroidGnssStatus(final long j, final Object obj) {
        if (!isPosclientInitialized()) {
            Log.w(TAG, "handleAndroidGnssStatus: posclient not initialized -> ignored", new Object[0]);
        } else {
            Log.v(TAG, "handleAndroidGnssStatus: %s", obj);
            this.mHandler.post(new Runnable() { // from class: com.here.odnp.posclient.PosClientManager.8
                @Override // java.lang.Runnable
                public void run() {
                    PosClientLib.handleAndroidGnssStatusChanged(j, (android.location.GnssStatus) obj);
                }
            });
        }
    }

    @Override // com.here.odnp.adaptations.IMeasurementResultHandler
    public void handleCellularScanResult(final CellMeasurement cellMeasurement, final boolean z) {
        if (!isPosclientInitialized()) {
            Log.w(TAG, "handleCellularScanResult: posclient not initialized -> ignored", new Object[0]);
        } else {
            Log.v(TAG, "handleCellularScanResult", new Object[0]);
            this.mHandler.post(new Runnable() { // from class: com.here.odnp.posclient.PosClientManager.9
                @Override // java.lang.Runnable
                public void run() {
                    PosClientLib.handleCellularScanResult(cellMeasurement, z);
                }
            });
        }
    }

    @Override // com.here.odnp.adaptations.IMeasurementResultHandler
    public void handleWifiScanResult(final long j, final WifiMeasurement[] wifiMeasurementArr, final boolean z, final boolean z2) {
        if (!isPosclientInitialized()) {
            Log.w(TAG, "handleWifiScanResult: posclient not initialized -> ignored", new Object[0]);
        } else {
            Log.v(TAG, "handleWifiScanResult", new Object[0]);
            this.mHandler.post(new Runnable() { // from class: com.here.odnp.posclient.PosClientManager.10
                @Override // java.lang.Runnable
                public void run() {
                    PosClientLib.handleWifiScanResult(j, wifiMeasurementArr, z, z2);
                }
            });
        }
    }

    @Override // com.here.odnp.adaptations.IMeasurementResultHandler
    public void handleWifiStateChanged(final WifiStatus wifiStatus) {
        if (!isPosclientInitialized()) {
            Log.w(TAG, "handleWifiStateChanged: posclient not initialized -> ignored", new Object[0]);
        } else {
            Log.v(TAG, "handleWifiStateChanged", new Object[0]);
            this.mHandler.post(new Runnable() { // from class: com.here.odnp.posclient.PosClientManager.11
                @Override // java.lang.Runnable
                public void run() {
                    PosClientLib.handleWifiStatusChanged(wifiStatus.value);
                }
            });
        }
    }

    @Override // com.here.odnp.adaptations.IMeasurementResultHandler
    public void handleGnssLocationUpdate(final PositionEstimate positionEstimate, final boolean z) {
        if (!isPosclientInitialized()) {
            Log.w(TAG, "handleGnssLocationUpdate: posclient not initialized -> ignored", new Object[0]);
        } else {
            Log.v(TAG, "handleGnssLocationUpdate", new Object[0]);
            this.mHandler.post(new Runnable() { // from class: com.here.odnp.posclient.PosClientManager.12
                @Override // java.lang.Runnable
                public void run() {
                    PosClientLib.handleGnssLocationUpdate(positionEstimate, z);
                }
            });
        }
    }

    @Override // com.here.odnp.adaptations.IMeasurementResultHandler
    public void handleRequestError(final MeasurementType measurementType, final Status status) {
        if (!isPosclientInitialized()) {
            Log.w(TAG, "handleRequestError: posclient not initialized -> ignored", new Object[0]);
        } else {
            Log.v(TAG, "handleRequestError", new Object[0]);
            this.mHandler.post(new Runnable() { // from class: com.here.odnp.posclient.PosClientManager.13
                @Override // java.lang.Runnable
                public void run() {
                    PosClientLib.handleRequestError(measurementType.value, status.toInt());
                }
            });
        }
    }

    @Override // com.here.odnp.net.IConnectivityManager.IConnectivityListener
    public void onConnectionStateChanged(final PosClientLib.ConnectionChangeAction connectionChangeAction, final INetworkManager.Connection connection) {
        if (!isPosclientInitialized()) {
            Log.w(TAG, "onConnectionStateChanged: posclient not initialized -> ignored", new Object[0]);
        } else {
            Log.v(TAG, "onConnectionStateChanged action: %s", connectionChangeAction.name());
            this.mHandler.post(new Runnable() { // from class: com.here.odnp.posclient.PosClientManager.14
                @Override // java.lang.Runnable
                public void run() {
                    PosClientLib.handleConnectionChange(connectionChangeAction, connection);
                }
            });
        }
    }

    @Override // com.here.posclient.sensors.ISensorManager.Listener
    public void onHandleActivityResult(final ActivityResult activityResult) {
        if (!isPosclientInitialized()) {
            Log.w(TAG, "onHandleActivityResult: posclient not initialized -> ignored", new Object[0]);
        } else {
            Log.v(TAG, "onHandleActivityResult: %s", activityResult.toString());
            this.mHandler.post(new Runnable() { // from class: com.here.odnp.posclient.PosClientManager.15
                @Override // java.lang.Runnable
                public void run() {
                    PosClientLib.handleActivityResult(activityResult);
                }
            });
        }
    }

    @Override // com.here.odnp.adaptations.IMeasurementResultHandler
    public void handleCellularStatusChange(final CellularStatus cellularStatus) {
        if (!isPosclientInitialized()) {
            Log.w(TAG, "handleCellularStatusChange: posclient not initialized -> ignored", new Object[0]);
        } else {
            Log.v(TAG, "handleCellularStatusChange", new Object[0]);
            this.mHandler.post(new Runnable() { // from class: com.here.odnp.posclient.PosClientManager.16
                @Override // java.lang.Runnable
                public void run() {
                    PosClientLib.handleCellularStatusChanged(cellularStatus);
                }
            });
        }
    }

    @Override // com.here.posclient.IPosClientObserver
    public synchronized void positionUpdate(PositionEstimate positionEstimate) {
        try {
            Log.v(TAG, "positionUpdate: " + positionEstimate, new Object[0]);
            if (this.mPositioners.isEmpty()) {
                Log.w(TAG, "positionUpdate: no positioners -> ignored", new Object[0]);
                this.mWakeLock.release();
                return;
            }
            if (!validatePositionEstimate(positionEstimate, this.mUpdateOptions)) {
                this.mWakeLock.release();
                return;
            }
            Location locationConvertToAndroidLocation = convertToAndroidLocation(positionEstimate);
            if (locationConvertToAndroidLocation == null) {
                this.mWakeLock.release();
                return;
            }
            Iterator<PositioningSession> it2 = this.mPositioners.iterator();
            while (it2.hasNext()) {
                it2.next().locationChanged(locationConvertToAndroidLocation);
            }
            this.mWakeLock.release();
        } catch (Throwable th) {
            this.mWakeLock.release();
            throw th;
        }
    }

    @Override // com.here.posclient.IPosClientObserver
    public synchronized void positioningError(int i, int i2) {
        PositioningError positioningError = new PositioningError(i, i2);
        Log.v(TAG, "positioningError: %s", positioningError);
        try {
            Iterator<PositioningSession> it2 = this.mPositioners.iterator();
            while (it2.hasNext()) {
                it2.next().locationCalculationFailed(positioningError);
            }
            this.mWakeLock.release();
        } catch (Throwable th) {
            this.mWakeLock.release();
            throw th;
        }
    }

    @Override // com.here.posclient.IPosClientObserver
    public synchronized void positioningInfo(int i) {
        PositioningError positioningError = new PositioningError(0, i);
        Log.v(TAG, "positioninginfo: %s", Integer.valueOf(i));
        try {
            Iterator<PositioningSession> it2 = this.mPositioners.iterator();
            while (it2.hasNext()) {
                it2.next().locationInfoChanged(positioningError);
            }
            this.mWakeLock.release();
        } catch (Throwable th) {
            this.mWakeLock.release();
            throw th;
        }
    }

    @Override // com.here.odnp.posclient.IPosClientManager
    public IPositioningSession createPositionerSession(IPositioningSession.ILocationListener iLocationListener) {
        return new PositioningSession(this, iLocationListener);
    }

    public synchronized void addPositioner(PositioningSession positioningSession) {
        Log.v(TAG, "addPositioner: %s", positioningSession);
        this.mPositioners.add(positioningSession);
        startEngines();
    }

    public synchronized boolean removePositioner(PositioningSession positioningSession) {
        return this.mPositioners.remove(positioningSession);
    }

    @Override // com.here.odnp.posclient.IPosClientManager
    public IUsageTrackingSession createUsageTrackingSession() {
        return new UsageTrackingSession(this) { // from class: com.here.odnp.posclient.PosClientManager.17
            @Override // com.here.odnp.posclient.analytics.IUsageTrackingSession
            public Status unsubscribe() {
                if (!PosClientManager.this.mPosClientInitialized.get()) {
                    Log.w(PosClientManager.TAG, "unsubscribe: posclient not initialized -> ignored", new Object[0]);
                    return Status.GeneralError;
                }
                if (PosClientManager.this.mHandler.post(new Runnable() { // from class: com.here.odnp.posclient.PosClientManager.17.1
                    @Override // java.lang.Runnable
                    public void run() {
                        UsageTracking.unsubscribe();
                    }
                })) {
                    return Status.Ok;
                }
                return Status.InternalError;
            }

            @Override // com.here.odnp.posclient.analytics.IUsageTrackingSession
            public Status subscribe(final UsageTrackingListener usageTrackingListener, final Tracker... trackerArr) {
                if (!PosClientManager.this.mPosClientInitialized.get()) {
                    Log.w(PosClientManager.TAG, "subscribe: posclient not initialized -> ignored", new Object[0]);
                    return Status.GeneralError;
                }
                SyncHandlerTask<Status> syncHandlerTask = new SyncHandlerTask<Status>() { // from class: com.here.odnp.posclient.PosClientManager.17.2
                    @Override // com.here.odnp.util.HandlerTask
                    public Status onRun() {
                        Log.i(PosClientManager.TAG, "subscribe: onRun", new Object[0]);
                        return UsageTracking.subscribe(usageTrackingListener, trackerArr);
                    }

                    @Override // com.here.odnp.util.HandlerTask
                    protected void onException(Exception exc) {
                        Log.e(PosClientManager.TAG, "subscribe: onException", new Object[0]);
                        setResult(Status.InternalError);
                    }
                };
                if (PosClientManager.this.mHandler.post(syncHandlerTask)) {
                    return syncHandlerTask.getResult();
                }
                return Status.InternalError;
            }

            @Override // com.here.odnp.posclient.analytics.IUsageTrackingSession
            public EnumSet<Tracker> getSupportedTrackers() {
                if (!PosClientManager.this.mPosClientInitialized.get()) {
                    Log.w(PosClientManager.TAG, "getSupportedTrackers: posclient not initialized -> ignored", new Object[0]);
                    return EnumSet.noneOf(Tracker.class);
                }
                SyncHandlerTask<EnumSet<Tracker>> syncHandlerTask = new SyncHandlerTask<EnumSet<Tracker>>() { // from class: com.here.odnp.posclient.PosClientManager.17.3
                    @Override // com.here.odnp.util.HandlerTask
                    public EnumSet<Tracker> onRun() {
                        Log.i(PosClientManager.TAG, "getSupportedTrackers: onRun", new Object[0]);
                        return UsageTracking.getSupportedTrackers();
                    }

                    @Override // com.here.odnp.util.HandlerTask
                    protected void onException(Exception exc) {
                        Log.e(PosClientManager.TAG, "getSupportedTrackers: onException", new Object[0]);
                        setResult(EnumSet.noneOf(Tracker.class));
                    }
                };
                if (PosClientManager.this.mHandler.post(syncHandlerTask)) {
                    return syncHandlerTask.getResult();
                }
                return EnumSet.noneOf(Tracker.class);
            }
        };
    }

    public synchronized void addUsageTrackingSession(UsageTrackingSession usageTrackingSession) {
        Log.v(TAG, "addUsageTrackingSession: " + usageTrackingSession, new Object[0]);
        this.mUsageTrackers.add(usageTrackingSession);
        startEngines();
    }

    public synchronized boolean removeUsageTrackingSession(UsageTrackingSession usageTrackingSession) {
        return this.mUsageTrackers.remove(usageTrackingSession);
    }

    @Override // com.here.odnp.posclient.IPosClientManager
    public IAuthSession createAuthSession() {
        return new AuthSession(this) { // from class: com.here.odnp.posclient.PosClientManager.18
            @Override // com.here.odnp.posclient.auth.IAuthSession
            public Status unsubscribe() {
                if (!PosClientManager.this.mPosClientInitialized.get()) {
                    Log.w(PosClientManager.TAG, "unsubscribe: posclient not initialized -> ignored", new Object[0]);
                    return Status.GeneralError;
                }
                if (PosClientManager.this.mHandler.post(new Runnable() { // from class: com.here.odnp.posclient.PosClientManager.18.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Auth.unsubscribe();
                    }
                })) {
                    return Status.Ok;
                }
                return Status.InternalError;
            }

            @Override // com.here.odnp.posclient.auth.IAuthSession
            public Status subscribe(final AuthListener authListener) {
                if (!PosClientManager.this.mPosClientInitialized.get()) {
                    Log.w(PosClientManager.TAG, "subscribe: posclient not initialized -> ignored", new Object[0]);
                    return Status.GeneralError;
                }
                if (PosClientManager.this.mHandler.post(new HandlerTask<Status>() { // from class: com.here.odnp.posclient.PosClientManager.18.2
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // com.here.odnp.util.HandlerTask
                    public Status onRun() {
                        Log.i(PosClientManager.TAG, "subscribe: onRun", new Object[0]);
                        return Status.fromInt(Auth.subscribe(authListener));
                    }

                    @Override // com.here.odnp.util.HandlerTask
                    protected void onException(Exception exc) {
                        Log.e(PosClientManager.TAG, "subscribe: onException", new Object[0]);
                        setResult(Status.InternalError);
                    }
                })) {
                    return Status.Ok;
                }
                return Status.InternalError;
            }

            @Override // com.here.odnp.posclient.auth.IAuthSession
            public Status setAuthData(final AuthData authData) {
                if (!PosClientManager.this.mPosClientInitialized.get()) {
                    Log.w(PosClientManager.TAG, "setAuthData: posclient not initialized -> ignored", new Object[0]);
                    return Status.GeneralError;
                }
                if (!PosClientManager.this.mHandler.post(new Runnable() { // from class: com.here.odnp.posclient.PosClientManager.18.3
                    @Override // java.lang.Runnable
                    public void run() {
                        Log.i(PosClientManager.TAG, "setAuthData: onRun", new Object[0]);
                        Auth.setAuthData(authData);
                    }
                })) {
                    return Status.InternalError;
                }
                return Status.Ok;
            }
        };
    }

    public synchronized void addAuthSession(AuthSession authSession) {
        Log.v(TAG, "addAuthSession: " + authSession, new Object[0]);
        this.mAuths.add(authSession);
        startEngines();
    }

    public synchronized boolean removeAuthSession(AuthSession authSession) {
        return this.mAuths.remove(authSession);
    }

    @Override // com.here.odnp.posclient.IPosClientManager
    public IConsentSession createConsentSession() {
        return new ConsentSession(this) { // from class: com.here.odnp.posclient.PosClientManager.19
            @Override // com.here.odnp.posclient.consent.IConsentSession
            public void onConsentUpdated(ConsentState consentState) {
                if (!PosClientManager.this.mPosClientInitialized.get()) {
                    Log.w(PosClientManager.TAG, "IConsentSession.onConsentUpdated: posclient not initialized -> ignored", new Object[0]);
                }
                Log.v(PosClientManager.TAG, "IConsentSession.onConsentUpdated: %s", consentState.name());
                Consent.onConsentUpdated(consentState.stateCode);
            }
        };
    }

    public synchronized void addConsentSession(ConsentSession consentSession) {
        Log.v(TAG, "addConsentSession: " + consentSession, new Object[0]);
        this.mConsents.add(consentSession);
        startEngines();
    }

    public synchronized boolean removeConsentSession(ConsentSession consentSession) {
        return this.mConsents.remove(consentSession);
    }

    @Override // com.here.odnp.posclient.IPosClientManager
    public IPosClientTesterSession createTesterSession() {
        return new PosClientTesterSession(this);
    }

    public synchronized void addTesterSession(PosClientTesterSession posClientTesterSession) {
        Log.v(TAG, "addTesterSession: %s", posClientTesterSession);
        this.mTesters.add(posClientTesterSession);
        startEngines();
    }

    public synchronized boolean removeTesterSession(PosClientTesterSession posClientTesterSession) {
        return this.mTesters.remove(posClientTesterSession);
    }

    @Override // com.here.odnp.posclient.IPosClientManager
    public ISimulationSession createSimulationSession() {
        return new SimulationSession(this);
    }

    public synchronized void addSimulationSession(SimulationSession simulationSession) {
        Log.v(TAG, "addSimulationSession: %s", simulationSession);
        this.mSimulators.add(simulationSession);
        startEngines();
    }

    public synchronized boolean removeSimulationSession(SimulationSession simulationSession) {
        return this.mSimulators.remove(simulationSession);
    }

    @Override // com.here.odnp.posclient.IPosClientManager
    public IUploadSession createUploadSession() {
        return new UploadSession(this) { // from class: com.here.odnp.posclient.PosClientManager.20
            @Override // com.here.odnp.posclient.upload.IUploadSession
            public Status upload(final UploadOptions uploadOptions) {
                if (!PosClientManager.this.mPosClientInitialized.get()) {
                    Log.w(PosClientManager.TAG, "upload: posclient not initialized -> ignored", new Object[0]);
                    return Status.GeneralError;
                }
                SyncHandlerTask<Status> syncHandlerTask = new SyncHandlerTask<Status>() { // from class: com.here.odnp.posclient.PosClientManager.20.1
                    @Override // com.here.odnp.util.HandlerTask
                    public Status onRun() {
                        Log.i(PosClientManager.TAG, "upload: onRun", new Object[0]);
                        return Status.fromInt(Upload.upload(uploadOptions));
                    }

                    @Override // com.here.odnp.util.HandlerTask
                    protected void onException(Exception exc) {
                        Log.e(PosClientManager.TAG, "upload: onException", new Object[0]);
                        setResult(Status.InternalError);
                    }
                };
                if (PosClientManager.this.mHandler.post(syncHandlerTask)) {
                    return syncHandlerTask.getResult();
                }
                return Status.InternalError;
            }

            @Override // com.here.odnp.posclient.upload.IUploadSession
            public void cancelUpload() {
                if (!PosClientManager.this.mPosClientInitialized.get()) {
                    Log.w(PosClientManager.TAG, "cancelUpload: posclient not initialized -> ignored", new Object[0]);
                }
                PosClientManager.this.mHandler.post(new Runnable() { // from class: com.here.odnp.posclient.PosClientManager.20.2
                    @Override // java.lang.Runnable
                    public void run() {
                        Upload.cancelUpload();
                    }
                });
            }

            @Override // com.here.odnp.posclient.upload.IUploadSession
            public Status subscribe(UploadListener uploadListener) {
                PosClientManager.this.mUploadProxy.subscribe(uploadListener);
                return Status.Ok;
            }

            @Override // com.here.odnp.posclient.upload.IUploadSession
            public Status unsubscribe(UploadListener uploadListener) {
                PosClientManager.this.mUploadProxy.unsubscribe(uploadListener);
                return Status.Ok;
            }
        };
    }

    public synchronized void addUploadSession(UploadSession uploadSession) {
        Log.v(TAG, "addUploadSession: %s", uploadSession);
        this.mUploadSessions.add(uploadSession);
        startEngines();
    }

    public synchronized boolean removeUploadSession(UploadSession uploadSession) {
        return this.mUploadSessions.remove(uploadSession);
    }

    @Override // com.here.odnp.posclient.IPosClientManager
    public IHdCrowdsourceSession createHdCrowdsourceSession() {
        return new HdCrowdsourceSession(this) { // from class: com.here.odnp.posclient.PosClientManager.21
            @Override // com.here.odnp.posclient.hd.IHdCrowdsourceSession
            public boolean sendEvent(ControlEvent controlEvent) {
                if (!PosClientManager.this.mPosClientInitialized.get()) {
                    Log.w(PosClientManager.TAG, "IHdCrowdsourceSession.sendEvent: posclient not initialized -> ignored", new Object[0]);
                    return false;
                }
                Log.v(PosClientManager.TAG, "IHdCrowdsourceSession.sendEvent: %s (%d)", controlEvent.name(), Integer.valueOf(controlEvent.code));
                return Status.fromInt(HdWifiControl.sendEvent(controlEvent.code)) == Status.Ok;
            }

            @Override // com.here.odnp.posclient.hd.IHdCrowdsourceSession
            public boolean setWifiIntervals(int i, int i2) {
                if (!PosClientManager.this.mPosClientInitialized.get()) {
                    Log.w(PosClientManager.TAG, "IHdCrowdsourceSession.setWifiIntervals: posclient not initialized -> ignored", new Object[0]);
                    return false;
                }
                Log.v(PosClientManager.TAG, "IHdCrowdsourceSession.setWifiIntervals: normal: %ds, gnssShadow: %ds", Integer.valueOf(i), Integer.valueOf(i2));
                return Status.fromInt(HdWifiControl.setWifiIntervals(i, i2)) == Status.Ok;
            }

            @Override // com.here.odnp.posclient.hd.IHdCrowdsourceSession
            public boolean startActivityEventListening(IActivityEventDispatcher iActivityEventDispatcher) {
                if (!PosClientManager.this.mPosClientInitialized.get()) {
                    Log.w(PosClientManager.TAG, "IHdCrowdsourceSession.startActivityEventListening: posclient not initialized -> ignored", new Object[0]);
                    return false;
                }
                Log.v(PosClientManager.TAG, "IHdCrowdsourceSession.startActivityEventListening", new Object[0]);
                return Status.fromInt(HdWifiControl.startActivityEventListening(iActivityEventDispatcher)) == Status.Ok;
            }

            @Override // com.here.odnp.posclient.hd.IHdCrowdsourceSession
            public void stopActivityEventListening(IActivityEventDispatcher iActivityEventDispatcher) {
                if (!PosClientManager.this.mPosClientInitialized.get()) {
                    Log.w(PosClientManager.TAG, "IHdCrowdsourceSession.stopActivityEventListening: posclient not initialized -> ignored", new Object[0]);
                } else {
                    Log.v(PosClientManager.TAG, "IHdCrowdsourceSession.stopActivityEventListening", new Object[0]);
                    HdWifiControl.stopActivityEventListening(iActivityEventDispatcher);
                }
            }
        };
    }

    public synchronized void addHdCrowdsourceSession(HdCrowdsourceSession hdCrowdsourceSession) {
        Log.v(TAG, "addHdCrowdsourceSession: %s", hdCrowdsourceSession);
        this.mHdCrowdsourceSessions.add(hdCrowdsourceSession);
        startEngines();
    }

    public synchronized boolean removeHdCrowdsourceSession(HdCrowdsourceSession hdCrowdsourceSession) {
        return this.mHdCrowdsourceSessions.remove(hdCrowdsourceSession);
    }

    @Override // com.here.odnp.posclient.IPosClientManager
    public void positioningConsentRevoked() {
        Log.v(TAG, "positioningConsentRevoked", new Object[0]);
        clearData(Integer.MAX_VALUE);
        this.mEnginesStopped.set(true);
        shutdown();
    }

    private boolean initialize() {
        Log.v(TAG, "initialize: begin", new Object[0]);
        this.mRequestId.set(0);
        SyncHandlerTask<Boolean> syncHandlerTask = new SyncHandlerTask<Boolean>() { // from class: com.here.odnp.posclient.PosClientManager.22
            @Override // com.here.odnp.util.HandlerTask
            public Boolean onRun() {
                Log.v(PosClientManager.TAG, "initialize: onRun", new Object[0]);
                if (PosClientManager.this.mWorkingDir == null) {
                    PosClientManager posClientManager = PosClientManager.this;
                    posClientManager.mWorkingDir = OdnpFileManager.getPrivateDir(posClientManager.mContext).getAbsolutePath();
                    Log.v(PosClientManager.TAG, "Using private directory: '%s'", PosClientManager.this.mWorkingDir);
                }
                if (PosClientManager.this.mDataDir == null) {
                    PosClientManager posClientManager2 = PosClientManager.this;
                    posClientManager2.mDataDir = OdnpFileManager.getDataDir(posClientManager2.mContext).getAbsolutePath();
                    Log.v(PosClientManager.TAG, "Using data directory: '%s'", PosClientManager.this.mDataDir);
                }
                if (PosClientManager.this.mLogDir == null) {
                    PosClientManager posClientManager3 = PosClientManager.this;
                    posClientManager3.mLogDir = OdnpFileManager.getLogDir(posClientManager3.mContext).getAbsolutePath();
                    Log.v(PosClientManager.TAG, "Using log dir: '%s'", PosClientManager.this.mLogDir);
                }
                PosClientManager.this.mUploadProxy.open();
                PosClientManager.this.mMeasurementProvider.setWifiFilter(WifiFilter.create()).setWifiManager(new PlatformWifiManager(PosClientManager.this.mContext, PosClientManager.this.mHandler, PosClientManager.this.mWifiThrottleObserver)).setGnssManager(PlatformGnssManager.create(PosClientManager.this.mContext, PosClientManager.this.mHandler)).setCellManager(PlatformCellManager.create(PosClientManager.this.mContext));
                PosClientManager.this.mNetworkManager.setConnectivityManager(new PlatformConnectivityManager(PosClientManager.this.mContext)).open();
                PosClientManager.this.mSensorManager.open();
                PosClientManager.this.mBatteryManager.start();
                PosClientManager.this.mScreenManager.start();
                InitOptions wifiThrottleEnabled = new InitOptions().setPosClientObserver(PosClientManager.this).setMeasurementProvider(PosClientManager.this.mMeasurementProvider).setNetworkManager(PosClientManager.this.mNetworkManager).setSensorManager(PosClientManager.this.mSensorManager).setWorkingDir(PosClientManager.this.mWorkingDir).setDataDir(PosClientManager.this.mDataDir).setLogDir(PosClientManager.this.mLogDir).setAndroidAppId(PosClientManager.this.mAndroidAppId).setContext(PosClientManager.this.mContext).setAuthData(PosClientManager.this.mAuthData).setBatteryLevel(PosClientManager.this.mBatteryManager.getLevel()).setScreenOnState(PosClientManager.this.mScreenManager.getScreenOnState()).setWifiThrottleEnabled(PosClientManager.this.mMeasurementProvider.getWifiManager().isWifiThrottled());
                if (PosClientManager.this.mFeatures != null) {
                    wifiThrottleEnabled.setFeatures(PosClientManager.this.mFeatures.longValue());
                }
                if (PosClientManager.this.mIsBlacklistedMcc) {
                    Log.v(PosClientManager.TAG, "blacklisted MCC detected -> all features disabled", new Object[0]);
                    wifiThrottleEnabled.setFeatures(PositioningFeature.None.value);
                }
                if (PosClientManager.this.mEnableInstantCrowdsourcing) {
                    Log.v(PosClientManager.TAG, "Enabling instant crowdsourcing", new Object[0]);
                    wifiThrottleEnabled.setUseInstantCrowdsourcing();
                }
                if (PosClientManager.this.mKeepCollectorFiles) {
                    Log.v(PosClientManager.TAG, "Enabling keep collector files", new Object[0]);
                    wifiThrottleEnabled.setKeepCollectorFiles();
                }
                if (PosClientManager.this.mKeepHdWifiCollectorFiles) {
                    Log.v(PosClientManager.TAG, "Enabling keep HD collector files", new Object[0]);
                    wifiThrottleEnabled.setKeepHdWiFiCollectorFiles();
                }
                if (PosClientManager.this.mEnableDirectBootMode) {
                    wifiThrottleEnabled.setFeatures(wifiThrottleEnabled.getFeatures() & (~PositioningFeature.Cache.value));
                    wifiThrottleEnabled.setFeatures(wifiThrottleEnabled.getFeatures() & (~PositioningFeature.ActiveStorage.value));
                    wifiThrottleEnabled.setDontStoreLastKnownPosition();
                    Log.w(PosClientManager.TAG, "PosClientLib.init: direct boot enabled", new Object[0]);
                }
                if (PosClientManager.this.mOfflineMode) {
                    Log.v(PosClientManager.TAG, "Enabling offline mode", new Object[0]);
                    wifiThrottleEnabled.setDontUserNetwork();
                }
                if (PosClientManager.this.mEnableSubprocessorEndpoint) {
                    Log.v(PosClientManager.TAG, "Enabling subprocessor end-point support", new Object[0]);
                    wifiThrottleEnabled.setUseSubprocessorEndpoint();
                }
                if (PosClientManager.this.mHttpAdaptationPointer != 0) {
                    Log.v(PosClientManager.TAG, "Setting C++ HTTP adaptation raw pointer", new Object[0]);
                    wifiThrottleEnabled.setHttpAdaptation(PosClientManager.this.mHttpAdaptationPointer);
                }
                if (PosClientManager.this.mCellularLimit != null) {
                    Log.v(PosClientManager.TAG, "Setting cellular limit: %d", PosClientManager.this.mCellularLimit);
                    wifiThrottleEnabled.setCellularLimit(PosClientManager.this.mCellularLimit.longValue());
                }
                if (PosClientManager.this.mDontStartEngines || PosClientManager.this.mWithoutConsent) {
                    PosClientManager.this.mEnginesStopped.set(true);
                    wifiThrottleEnabled.setDontStartEngines();
                }
                if (PosClientManager.this.mCleanBeforeStart) {
                    Log.v(PosClientManager.TAG, "Removing persistent data before start", new Object[0]);
                    wifiThrottleEnabled.setRemovePersistentData();
                }
                if (!PosClientManager.this.mStoreLastKnownLocation) {
                    Log.v(PosClientManager.TAG, "Do not store last known location", new Object[0]);
                    wifiThrottleEnabled.setDontStoreLastKnownPosition();
                }
                PosClientManager.this.mPosClientInitialized.set(true);
                PosClientManager.this.mPosClientInitialized.set(PosClientLib.init(wifiThrottleEnabled));
                if (!PosClientManager.this.mPosClientInitialized.get()) {
                    Log.w(PosClientManager.TAG, "PosClientLib.init failed -> closing adaptations.", new Object[0]);
                    PosClientManager.this.mScreenManager.stop();
                    PosClientManager.this.mBatteryManager.stop();
                    PosClientManager.this.mMeasurementProvider.close();
                    PosClientManager.this.mNetworkManager.close();
                    PosClientManager.this.mSensorManager.close();
                } else {
                    Log.v(PosClientManager.TAG, "PosClientLib.init succeeded.", new Object[0]);
                    PosClientManager.this.mClientConfiguration = PosClientLib.getClientConfiguration();
                    if (PosClientManager.this.mClientConfiguration != null) {
                        Log.i(PosClientManager.TAG, "Active configuration: %s", PosClientManager.this.mClientConfiguration);
                    } else {
                        Log.e(PosClientManager.TAG, "Could not fetch client configuration", new Object[0]);
                    }
                    if (Status.fromInt(Upload.subscribe(PosClientManager.this.mUploadProxy)) != Status.Ok) {
                        Log.e(PosClientManager.TAG, "Could not register upload listener", new Object[0]);
                    }
                }
                return Boolean.valueOf(PosClientManager.this.mPosClientInitialized.get());
            }

            @Override // com.here.odnp.util.HandlerTask
            protected void onException(Exception exc) {
                setResult(false);
            }

            @Override // com.here.odnp.util.HandlerTask
            protected void onError(Error error) {
                setResult(false);
            }
        };
        if (this.mHandler.post(syncHandlerTask)) {
            this.mPosClientInitialized.set(syncHandlerTask.getResult().booleanValue());
        } else {
            Log.e(TAG, "initialize: Handler.post failed -> false", new Object[0]);
            this.mPosClientInitialized.set(false);
        }
        Log.v(TAG, "initialize: end, result: %s", this.mPosClientInitialized);
        return isPosclientInitialized();
    }

    private void uninitialize() {
        Log.v(TAG, "uninitialize: begin", new Object[0]);
        try {
            SyncHandlerTask<Void> syncHandlerTask = new SyncHandlerTask<Void>() { // from class: com.here.odnp.posclient.PosClientManager.23
                @Override // com.here.odnp.util.HandlerTask
                public Void onRun() {
                    Log.v(PosClientManager.TAG, "uninitialize: onRun", new Object[0]);
                    if (!PosClientManager.this.mPosClientInitialized.get()) {
                        return null;
                    }
                    PosClientLib.uninit();
                    PosClientManager.this.mNetworkManager.close();
                    PosClientManager.this.mMeasurementProvider.close();
                    PosClientManager.this.mBatteryManager.stop();
                    PosClientManager.this.mSensorManager.close();
                    PosClientManager.this.mScreenManager.stop();
                    Upload.unsubscribe();
                    return null;
                }
            };
            this.mHandler.removeCallbacksAndMessages(null);
            if (this.mHandler.post(syncHandlerTask)) {
                syncHandlerTask.getResult();
            } else {
                Log.e(TAG, "uninitialize: Handler.post failed", new Object[0]);
                this.mNetworkManager.close();
                this.mMeasurementProvider.close();
                this.mBatteryManager.stop();
                this.mScreenManager.stop();
                this.mSensorManager.close();
                Upload.unsubscribe();
            }
            this.mUploadProxy.close();
            this.mDeviceMonitor.stopMonitoring();
            this.mWakeLock.release();
            this.mHandler.post(new Runnable() { // from class: com.here.odnp.posclient.PosClientManager.24
                @Override // java.lang.Runnable
                public void run() {
                    PosClientManager.this.mHandlerThread.quit();
                }
            });
            this.mPosClientInitialized.set(false);
            Log.v(TAG, "uninitialize: end", new Object[0]);
        } catch (Throwable th) {
            this.mDeviceMonitor.stopMonitoring();
            this.mWakeLock.release();
            this.mHandler.post(new Runnable() { // from class: com.here.odnp.posclient.PosClientManager.24
                @Override // java.lang.Runnable
                public void run() {
                    PosClientManager.this.mHandlerThread.quit();
                }
            });
            this.mPosClientInitialized.set(false);
            throw th;
        }
    }

    public void onHandleGlobalLocationSettingChanged(final boolean z) {
        if (!isPosclientInitialized()) {
            Log.w(TAG, "onHandleGlobalLocationSettingChanged: posclient not initialized -> ignored", new Object[0]);
        } else {
            Log.v(TAG, "onHandleGlobalLocationSettingChanged enabled: %b", Boolean.valueOf(z));
            this.mHandler.post(new Runnable() { // from class: com.here.odnp.posclient.PosClientManager.25
                @Override // java.lang.Runnable
                public void run() {
                    if (!z) {
                        PosClientLib.clearData(PosClientManager.DEFAULT_CLEAR_DATA_FLAGS);
                    }
                    PositioningControl.handleGlobalLocationSettingChanged(z);
                    PosClientManager.this.mEnginesStopped.set(!z);
                }
            });
        }
    }

    public void onNetworkLocationEnabled() {
        if (!isPosclientInitialized()) {
            Log.w(TAG, "onNetworkLocationEnabled: posclient not initialized -> ignored", new Object[0]);
        } else {
            Log.v(TAG, "onNetworkLocationEnabled", new Object[0]);
            this.mHandler.post(new Runnable() { // from class: com.here.odnp.posclient.PosClientManager.26
                @Override // java.lang.Runnable
                public void run() {
                    PositioningControl.handleGlobalLocationSettingChanged(true);
                    PosClientManager.this.mEnginesStopped.set(false);
                }
            });
        }
    }

    public void onNetworkLocationDisabled(final boolean z) {
        if (!isPosclientInitialized()) {
            Log.w(TAG, "onNetworkLocationDisabled: posclient not initialized -> ignored", new Object[0]);
        } else {
            Log.v(TAG, "onNetworkLocationDisabled: userChanged: %b", Boolean.valueOf(z));
            this.mHandler.post(new Runnable() { // from class: com.here.odnp.posclient.PosClientManager.27
                @Override // java.lang.Runnable
                public void run() {
                    int i = !z ? PosClientManager.DEFAULT_CLEAR_DATA_FLAGS : 9;
                    PositioningControl.handleGlobalLocationSettingChanged(false);
                    PosClientLib.clearData(i);
                    PosClientManager.this.mEnginesStopped.set(true);
                }
            });
        }
    }

    void onRefreshRemoteConfiguration() {
        if (!isPosclientInitialized()) {
            Log.w(TAG, "onRefreshRemoteConfiguration: posclient not initialized -> ignored", new Object[0]);
        } else {
            this.mHandler.post(new Runnable() { // from class: com.here.odnp.posclient.PosClientManager.28
                @Override // java.lang.Runnable
                public void run() {
                    RndExtension.refreshRemoteConfiguration();
                }
            });
        }
    }

    public void setOfflineMode(final boolean z) {
        if (!isPosclientInitialized()) {
            Log.w(TAG, "setOfflineMode: posclient not initialized -> ignored", new Object[0]);
            return;
        }
        if (this.mHandler.post(new Runnable() { // from class: com.here.odnp.posclient.PosClientManager.29
            @Override // java.lang.Runnable
            public void run() {
                PositioningControl.setNetworkingEnabled(!z);
            }
        })) {
            return;
        }
        Log.e(TAG, "setOfflineMode: Handler.post() failed", new Object[0]);
    }

    public boolean isOfflineModeSet() {
        if (!isPosclientInitialized()) {
            Log.w(TAG, "isOfflineModeSet: posclient not initialized -> ignored", new Object[0]);
            return false;
        }
        SyncHandlerTask<Boolean> syncHandlerTask = new SyncHandlerTask<Boolean>() { // from class: com.here.odnp.posclient.PosClientManager.30
            @Override // com.here.odnp.util.HandlerTask
            public Boolean onRun() {
                return Boolean.valueOf(!PositioningControl.isNetworkingEnabled());
            }

            @Override // com.here.odnp.util.HandlerTask
            protected void onException(Exception exc) {
                setResult(false);
            }
        };
        if (!this.mHandler.post(syncHandlerTask)) {
            Log.e(TAG, "isOfflineModeSet: Handler.post() failed", new Object[0]);
            return false;
        }
        return syncHandlerTask.getResult().booleanValue();
    }

    public void setSubprocessorEndpointEnabled(final boolean z) {
        Log.v(TAG, "setSubprocessorEndpointEnabled: enabled: " + z, new Object[0]);
        if (!isPosclientInitialized()) {
            Log.w(TAG, "setSubprocessorEndpointEnabled: posclient not initialized -> ignored", new Object[0]);
            return;
        }
        if (this.mHandler.post(new Runnable() { // from class: com.here.odnp.posclient.PosClientManager.31
            @Override // java.lang.Runnable
            public void run() {
                PositioningControl.setSubprocessorEndpointEnabled(z);
            }
        })) {
            return;
        }
        Log.e(TAG, "setSubprocessorEndpointEnabled: Handler.post() failed", new Object[0]);
    }

    public Location onGetLastLocation() {
        if (!isPosclientInitialized()) {
            Log.w(TAG, "onGetLastLocation: posclient not initialized -> ignored", new Object[0]);
            return null;
        }
        this.mWakeLock.acquire();
        try {
            SyncHandlerTask<Location> syncHandlerTask = new SyncHandlerTask<Location>() { // from class: com.here.odnp.posclient.PosClientManager.32
                @Override // com.here.odnp.util.HandlerTask
                public Location onRun() {
                    return PositionEstimate.toAndroidLocation(PosClientLib.getLastPosition());
                }
            };
            if (!this.mHandler.post(syncHandlerTask)) {
                Log.e(TAG, "onGetLastPosition: Handler.post() failed", new Object[0]);
                return null;
            }
            return syncHandlerTask.getResult();
        } finally {
            this.mWakeLock.release();
        }
    }

    public void onRequestLastPosition() {
        if (!isPosclientInitialized()) {
            Log.w(TAG, "onRequestLastPosition: posclient not initialized -> ignored", new Object[0]);
            return;
        }
        if (!this.mHandler.post(new Runnable() { // from class: com.here.odnp.posclient.PosClientManager.33
            @Override // java.lang.Runnable
            public void run() {
                PosClientManager.this.positionUpdate(PosClientLib.getLastPosition());
            }
        })) {
            Log.e(TAG, "onRequestLastPosition: Handler.post() failed", new Object[0]);
        } else {
            this.mWakeLock.acquire();
        }
    }

    public Status onRequestSingleUpdate(final UpdateOptions updateOptions, final IPositioningSession.ILocationListener iLocationListener) {
        if (!isPosclientInitialized()) {
            Log.w(TAG, "onRequestSingleUpdate: posclient not initialized -> ignored", new Object[0]);
            return Status.UsageError;
        }
        Log.v(TAG, "onRequestSingleUpdate", new Object[0]);
        SyncHandlerTask<Status> syncHandlerTask = new SyncHandlerTask<Status>() { // from class: com.here.odnp.posclient.PosClientManager.34
            @Override // com.here.odnp.util.HandlerTask
            public Status onRun() {
                Status statusFromInt = Status.fromInt(PosClientLib.requestSinglePosition(updateOptions, new IPosClientObserver() { // from class: com.here.odnp.posclient.PosClientManager.34.1
                    @Override // com.here.posclient.IPosClientObserver
                    public void positionUpdate(PositionEstimate positionEstimate) {
                        Log.v(PosClientManager.TAG, "onRequestSingleUpdate.positionUpdate: " + positionEstimate, new Object[0]);
                        if (PosClientManager.this.validatePositionEstimate(positionEstimate, updateOptions)) {
                            Location locationConvertToAndroidLocation = PosClientManager.this.convertToAndroidLocation(positionEstimate);
                            if (locationConvertToAndroidLocation == null) {
                                positioningError(Status.ConversionError.toInt(), 0);
                                return;
                            } else {
                                iLocationListener.onLocationChanged(locationConvertToAndroidLocation);
                                return;
                            }
                        }
                        positioningError(Status.GeneralError.toInt(), 0);
                    }

                    @Override // com.here.posclient.IPosClientObserver
                    public void positioningError(int i, int i2) {
                        iLocationListener.onLocationResolvingFailed(new PositioningError(i, i2));
                    }

                    @Override // com.here.posclient.IPosClientObserver
                    public void positioningInfo(int i) {
                        iLocationListener.onLocationInfoChanged(new PositioningError(0, i));
                    }
                }));
                Log.v(PosClientManager.TAG, "onRequestSingleUpdate: %s", statusFromInt.name());
                return statusFromInt;
            }
        };
        if (!this.mHandler.post(syncHandlerTask)) {
            Log.e(TAG, "onRequestSingleUpdate: Handler.post() failed -> GeneralError", new Object[0]);
            return Status.GeneralError;
        }
        return syncHandlerTask.getResult();
    }

    public Status onStartPositionUpdates() {
        if (!isPosclientInitialized()) {
            Log.w(TAG, "onStartPositionUpdates: posclient not initialized -> ignored", new Object[0]);
            return Status.UsageError;
        }
        Log.v(TAG, "onStartPositionUpdates", new Object[0]);
        SyncHandlerTask<Status> syncHandlerTask = new SyncHandlerTask<Status>() { // from class: com.here.odnp.posclient.PosClientManager.35
            @Override // com.here.odnp.util.HandlerTask
            public Status onRun() {
                Status statusFromInt = Status.fromInt(PosClientLib.startPositionUpdates());
                Log.v(PosClientManager.TAG, "startPositionUpdates: %s", statusFromInt.name());
                return statusFromInt;
            }
        };
        if (!this.mHandler.post(syncHandlerTask)) {
            Log.e(TAG, "onStartPositionUpdates: Handler.post() failed -> GeneralError", new Object[0]);
            return Status.GeneralError;
        }
        return syncHandlerTask.getResult();
    }

    public Status onStartInjectionUpdates() {
        if (!isPosclientInitialized()) {
            Log.w(TAG, "onStartInjectionUpdates: posclient not initialized -> ignored", new Object[0]);
            return Status.UsageError;
        }
        Log.v(TAG, "onStartInjectionUpdates", new Object[0]);
        SyncHandlerTask<Status> syncHandlerTask = new SyncHandlerTask<Status>() { // from class: com.here.odnp.posclient.PosClientManager.36
            @Override // com.here.odnp.util.HandlerTask
            public Status onRun() {
                Status statusFromInt = Status.fromInt(PosClientLib.startInjectionUpdates());
                Log.v(PosClientManager.TAG, "onStartInjectionUpdates: %s", statusFromInt.name());
                if (Status.Ok.equals(statusFromInt)) {
                    PosClientManager.this.mUpdateOptions = new UpdateOptions();
                    PosClientManager.this.mUpdateOptions.setAllowedSources(2147483647L);
                }
                return statusFromInt;
            }
        };
        if (!this.mHandler.post(syncHandlerTask)) {
            Log.e(TAG, "onStartInjectionUpdates: Handler.post() failed -> GeneralError", new Object[0]);
            return Status.GeneralError;
        }
        return syncHandlerTask.getResult();
    }

    public boolean onInjectLocation(final Location location) {
        if (!isPosclientInitialized()) {
            Log.w(TAG, "onInjectLocation: posclient not initialized -> ignored", new Object[0]);
            return false;
        }
        Log.v(TAG, "onInjectLocation", new Object[0]);
        SyncHandlerTask<Boolean> syncHandlerTask = new SyncHandlerTask<Boolean>() { // from class: com.here.odnp.posclient.PosClientManager.37
            @Override // com.here.odnp.util.HandlerTask
            public Boolean onRun() {
                Status statusFromInt = Status.fromInt(PosClientLib.injectLocation(PositionEstimate.fromAndroidLocation(location)));
                Log.v(PosClientManager.TAG, "onInjectLocation: %s", statusFromInt.name());
                return Boolean.valueOf(Status.Ok.equals(statusFromInt));
            }
        };
        if (!this.mHandler.post(syncHandlerTask)) {
            Log.e(TAG, "onInjectLocation: Handler.post() failed -> GeneralError", new Object[0]);
            return false;
        }
        return syncHandlerTask.getResult().booleanValue();
    }

    public boolean onInjectActivity(final GeneralActivityResult generalActivityResult) {
        if (!isPosclientInitialized()) {
            Log.w(TAG, "onInjectActivity: posclient not initialized -> ignored", new Object[0]);
            return false;
        }
        if (this.mSensorManager == null) {
            Log.w(TAG, "onInjectActivity: sensor manager not initialized -> ignored", new Object[0]);
            return false;
        }
        Log.v(TAG, "onInjectActivity", new Object[0]);
        this.mHandler.post(new Runnable() { // from class: com.here.odnp.posclient.PosClientManager.38
            @Override // java.lang.Runnable
            public void run() {
                PosClientManager.this.mSensorManager.onHandleActivityResult(generalActivityResult);
            }
        });
        return true;
    }

    public void onStopPositionUpdates() {
        if (!isPosclientInitialized()) {
            Log.w(TAG, "onStopPositionUpdates: posclient not initialized -> ignored", new Object[0]);
            return;
        }
        Log.v(TAG, "onStopPositionUpdates", new Object[0]);
        cancelLocationRequest();
        this.mHandler.post(new Runnable() { // from class: com.here.odnp.posclient.PosClientManager.39
            @Override // java.lang.Runnable
            public void run() {
                PosClientLib.stopPositionUpdates();
            }
        });
    }

    public UpdateOptions onGetUpdateOptions() {
        return this.mUpdateOptions;
    }

    public int onSetUpdateOptions(UpdateOptions updateOptions, IPositioningSession.StatusListener statusListener) {
        Log.v(TAG, "onSetUpdateOptions: %s was: %s", updateOptions, this.mUpdateOptions);
        this.mUpdateOptions = updateOptions;
        final UsbDeviceFd usbDeviceFd = UsbDeviceFd.getInstance();
        if (updateOptions.isTechnologyAllowed(256L) && updateOptions.isSourceAllowed(1024L)) {
            UsbDeviceFd.PermissionState permissionStateAskPermissionIfConnected = usbDeviceFd.askPermissionIfConnected(this.mContext);
            if (permissionStateAskPermissionIfConnected == UsbDeviceFd.PermissionState.YES) {
                this.mHandler.post(new Runnable() { // from class: com.here.odnp.posclient.PosClientManager.40
                    @Override // java.lang.Runnable
                    public void run() {
                        PosClientLib.setUsbDeviceFd(usbDeviceFd.getFd());
                    }
                });
            } else if (permissionStateAskPermissionIfConnected != UsbDeviceFd.PermissionState.ASKING) {
                this.mHandler.post(new Runnable() { // from class: com.here.odnp.posclient.PosClientManager.41
                    @Override // java.lang.Runnable
                    public void run() {
                        PosClientLib.setUsbDeviceFd(-1);
                    }
                });
            }
        } else {
            UsbDeviceFd.destroy(this.mContext);
        }
        return onUpdateOptions(this.mUpdateOptions, statusListener);
    }

    public void onResetMeasurements() {
        MeasurementProvider measurementProvider = this.mMeasurementProvider;
        if (measurementProvider == null) {
            return;
        }
        measurementProvider.reset();
    }

    private int onUpdateOptions(final UpdateOptions updateOptions, final IPositioningSession.StatusListener statusListener) {
        if (!isPosclientInitialized()) {
            Log.w(TAG, "onUpdateOptions: posclient not initialized -> ignored", new Object[0]);
            return Integer.MIN_VALUE;
        }
        Log.v(TAG, "onUpdateOptions", new Object[0]);
        final int iIncrementAndGet = this.mRequestId.incrementAndGet();
        if (this.mHandler.post(new Runnable() { // from class: com.here.odnp.posclient.PosClientManager.42
            @Override // java.lang.Runnable
            public void run() {
                Status statusFromInt = Status.fromInt(PosClientLib.setUpdateOptions(updateOptions));
                if (Status.Ok != statusFromInt) {
                    Log.w(PosClientManager.TAG, "onUpdateOptions: error: %s", statusFromInt);
                }
                IPositioningSession.StatusListener statusListener2 = statusListener;
                if (statusListener2 != null) {
                    statusListener2.onRequestCompleted(iIncrementAndGet, statusFromInt);
                }
            }
        })) {
            return iIncrementAndGet;
        }
        return Integer.MIN_VALUE;
    }

    public void onRequestPosition() {
        if (!isPosclientInitialized()) {
            Log.w(TAG, "onRequestPosition: posclient not initialized -> ignored", new Object[0]);
        } else {
            Log.v(TAG, "onRequestPosition", new Object[0]);
            this.mHandler.post(new Runnable() { // from class: com.here.odnp.posclient.PosClientManager.43
                @Override // java.lang.Runnable
                public void run() {
                    UpdateOptions updateOptions = new UpdateOptions(PosClientManager.this.mUpdateOptions);
                    updateOptions.setSmallestUpdateInterval(0L);
                    if (PosClientLib.requestPosition(updateOptions) != Status.Ok.toInt()) {
                        Log.e(PosClientManager.TAG, "onRequestPosition: failed to request position!", new Object[0]);
                    }
                }
            });
        }
    }

    private void cancelLocationRequest() {
        Log.v(TAG, "cancelLocationRequest: ignored", new Object[0]);
    }

    public void resetPositioningFilter() {
        if (!isPosclientInitialized()) {
            Log.w(TAG, "resetPositioningFilter: posclient not initialized -> ignored", new Object[0]);
            return;
        }
        SyncHandlerTask<Void> syncHandlerTask = new SyncHandlerTask<Void>() { // from class: com.here.odnp.posclient.PosClientManager.44
            @Override // com.here.odnp.util.HandlerTask
            public Void onRun() {
                PosClientLib.clearData(265);
                return null;
            }
        };
        if (this.mHandler.post(syncHandlerTask)) {
            syncHandlerTask.getResult();
        } else {
            Log.e(TAG, "resetPositioningFilter: Handler.post failed", new Object[0]);
        }
    }

    public Status getCollectionStats(IPosClientTesterSession.FingerprintStatsListener fingerprintStatsListener) {
        return Status.NotSupportedError;
    }

    public boolean getCollectionStatus() {
        Log.v(TAG, "getCollectionStatus: %b", false);
        return false;
    }

    public boolean startHDWifiStateMonitoring(IPosClientTesterSession.HDWifiStateListener hDWifiStateListener) {
        Log.v(TAG, "startHDWifiStateMonitoring: %b", false);
        return false;
    }

    public boolean getActiveCollection() {
        Log.v(TAG, "getActiveCollection: %b", false);
        return false;
    }

    public boolean setActiveCollection(boolean z) {
        Log.v(TAG, "setActiveCollection: result: %b", false);
        return false;
    }

    public boolean getAutoUpload() {
        Log.v(TAG, "getAutoUpload: %b", false);
        return false;
    }

    public boolean setAutoUpload(boolean z) {
        Log.v(TAG, "setAutoUpload: result: %b", false);
        return false;
    }

    public long getGnssFingerprintCount() {
        Log.v(TAG, "getGnssFingerprintCount: count: %d", 0L);
        return 0L;
    }

    public long getNonGnssFingerprintCount() {
        Log.v(TAG, "getNonGnssFingerprintCount: count: %d", 0L);
        return 0L;
    }

    public boolean startSimulation(final ISimulationSession.Listener listener, final PositionEstimate positionEstimate, final Object[] objArr, final UpdateOptions updateOptions) {
        if (!isPosclientInitialized()) {
            Log.w(TAG, "startSimulation: posclient not initialized -> ignored", new Object[0]);
            return false;
        }
        if (objArr == null || objArr.length < 1) {
            Log.w(TAG, "startSimulation: no measurements -> ignored", new Object[0]);
            return false;
        }
        Log.v(TAG, "startSimulation: %d measurements", Integer.valueOf(objArr.length));
        SyncHandlerTask<Boolean> syncHandlerTask = new SyncHandlerTask<Boolean>() { // from class: com.here.odnp.posclient.PosClientManager.55
            @Override // com.here.odnp.util.HandlerTask
            public Boolean onRun() {
                return Boolean.valueOf(Status.Ok.toInt() == TestTrackSimulation.startSimulation(listener, positionEstimate, objArr, updateOptions));
            }

            @Override // com.here.odnp.util.HandlerTask
            protected void onException(Exception exc) {
                setResult(false);
            }
        };
        if (this.mHandler.post(syncHandlerTask)) {
            return syncHandlerTask.getResult().booleanValue();
        }
        Log.e(TAG, "startSimulation: Handler.post failed", new Object[0]);
        return false;
    }

    public boolean continueSimulation(final Object[] objArr, final StatusCallback statusCallback) {
        if (!isPosclientInitialized()) {
            Log.w(TAG, "continueSimulation: posclient not initialized -> ignored", new Object[0]);
            return false;
        }
        if (objArr == null || objArr.length < 1) {
            Log.w(TAG, "continueSimulation: no measurements -> ignored", new Object[0]);
            return false;
        }
        Log.v(TAG, "continueSimulation: %d measurements", Integer.valueOf(objArr.length));
        return this.mHandler.post(new Runnable() { // from class: com.here.odnp.posclient.PosClientManager.56
            @Override // java.lang.Runnable
            public void run() {
                statusCallback.onStatus(Status.fromInt(TestTrackSimulation.continueSimulation(objArr)));
            }
        });
    }

    public void stopSimulation() {
        if (!isPosclientInitialized()) {
            Log.w(TAG, "stopSimulation: posclient not initialized -> ignored", new Object[0]);
            return;
        }
        Log.v(TAG, "stopSimulation", new Object[0]);
        if (this.mHandler.post(new Runnable() { // from class: com.here.odnp.posclient.PosClientManager.57
            @Override // java.lang.Runnable
            public void run() {
                TestTrackSimulation.stopSimulation();
            }
        })) {
            return;
        }
        Log.e(TAG, "stopSimulation: Handler.post failed", new Object[0]);
    }

    public boolean setWifiManager(final IWifiManager iWifiManager) {
        if (iWifiManager == null) {
            throw new IllegalArgumentException("wifiManager is null");
        }
        if (!isPosclientInitialized()) {
            return false;
        }
        SyncHandlerTask<Boolean> syncHandlerTask = new SyncHandlerTask<Boolean>() { // from class: com.here.odnp.posclient.PosClientManager.58
            @Override // com.here.odnp.util.HandlerTask
            public Boolean onRun() {
                PosClientManager.this.mMeasurementProvider.setWifiManager(iWifiManager, true);
                return true;
            }

            @Override // com.here.odnp.util.HandlerTask
            protected void onException(Exception exc) {
                setResult(false);
            }
        };
        if (this.mHandler.post(syncHandlerTask)) {
            return syncHandlerTask.getResult().booleanValue();
        }
        return false;
    }

    public IWifiManager getWifiManager() {
        return this.mMeasurementProvider.getWifiManager();
    }

    public boolean setCellManager(final ICellManager iCellManager) {
        if (iCellManager == null) {
            throw new IllegalArgumentException("cellManager is null");
        }
        if (!isPosclientInitialized()) {
            return false;
        }
        SyncHandlerTask<Boolean> syncHandlerTask = new SyncHandlerTask<Boolean>() { // from class: com.here.odnp.posclient.PosClientManager.59
            @Override // com.here.odnp.util.HandlerTask
            public Boolean onRun() {
                PosClientManager.this.mMeasurementProvider.setCellManager(iCellManager, true);
                return true;
            }

            @Override // com.here.odnp.util.HandlerTask
            protected void onException(Exception exc) {
                setResult(false);
            }
        };
        if (this.mHandler.post(syncHandlerTask)) {
            return syncHandlerTask.getResult().booleanValue();
        }
        return false;
    }

    public ICellManager getCellManager() {
        return this.mMeasurementProvider.getCellManager();
    }

    public boolean setGnssManager(final IGnssManager iGnssManager) {
        if (iGnssManager == null) {
            throw new IllegalArgumentException("gnssManager is null");
        }
        if (!isPosclientInitialized()) {
            return false;
        }
        SyncHandlerTask<Boolean> syncHandlerTask = new SyncHandlerTask<Boolean>() { // from class: com.here.odnp.posclient.PosClientManager.60
            @Override // com.here.odnp.util.HandlerTask
            public Boolean onRun() {
                PosClientManager.this.mMeasurementProvider.setGnssManager(iGnssManager, true);
                return true;
            }

            @Override // com.here.odnp.util.HandlerTask
            protected void onException(Exception exc) {
                setResult(false);
            }
        };
        if (this.mHandler.post(syncHandlerTask)) {
            return syncHandlerTask.getResult().booleanValue();
        }
        return false;
    }

    public IGnssManager getGnssManager() {
        return this.mMeasurementProvider.getGnssManager();
    }

    public void clearData(final int i) {
        if (!isPosclientInitialized()) {
            Log.w(TAG, "clearData: posclient not initialized -> ignored", new Object[0]);
            return;
        }
        if (this.mHandler.post(new Runnable() { // from class: com.here.odnp.posclient.PosClientManager.61
            @Override // java.lang.Runnable
            public void run() {
                PosClientLib.clearData(i);
            }
        })) {
            return;
        }
        Log.w(TAG, "clearData: Handler.post failed", new Object[0]);
    }

    @Override // com.here.odnp.posclient.IPosClientManager
    public Status toggleFeature(final PositioningFeature positioningFeature, final boolean z) {
        if (!isPosclientInitialized()) {
            Log.w(TAG, "toggleFeature: posclient not initialized -> ignored", new Object[0]);
            return Status.GeneralError;
        }
        Log.v(TAG, "toggleFeature feature: %s enabled: %b", positioningFeature, Boolean.valueOf(z));
        if (z && this.mIsBlacklistedMcc) {
            Log.v(TAG, "toggleFeature: %s enable denied due to blacklisted MCC", positioningFeature);
            return Status.TemporarilyNotAllowedError;
        }
        SyncHandlerTask<Status> syncHandlerTask = new SyncHandlerTask<Status>() { // from class: com.here.odnp.posclient.PosClientManager.64
            @Override // com.here.odnp.util.HandlerTask
            public Status onRun() {
                Status statusFromInt = Status.fromInt(PositioningControl.toggleFeature(positioningFeature.value, z));
                if (statusFromInt == Status.Ok) {
                    if (z) {
                        PosClientManager posClientManager = PosClientManager.this;
                        posClientManager.mFeatures = Long.valueOf(posClientManager.mFeatures.longValue() | positioningFeature.value);
                        return statusFromInt;
                    }
                    PosClientManager posClientManager2 = PosClientManager.this;
                    posClientManager2.mFeatures = Long.valueOf(posClientManager2.mFeatures.longValue() & (~positioningFeature.value));
                }
                return statusFromInt;
            }

            @Override // com.here.odnp.util.HandlerTask
            protected void onException(Exception exc) {
                setResult(Status.GeneralError);
            }
        };
        if (this.mHandler.post(syncHandlerTask)) {
            return syncHandlerTask.getResult();
        }
        Log.w(TAG, "toggleFeature: Handler.post failed", new Object[0]);
        return Status.GeneralError;
    }

    public int availableFeatures() {
        if (!isPosclientInitialized()) {
            Log.w(TAG, "availableFeatures: posclient not initialized -> ignored", new Object[0]);
            return 0;
        }
        SyncHandlerTask<Long> syncHandlerTask = new SyncHandlerTask<Long>() { // from class: com.here.odnp.posclient.PosClientManager.65
            @Override // com.here.odnp.util.HandlerTask
            public Long onRun() {
                return Long.valueOf(PositioningControl.availableFeatures());
            }

            @Override // com.here.odnp.util.HandlerTask
            protected void onException(Exception exc) {
                setResult(0L);
            }
        };
        if (this.mHandler.post(syncHandlerTask)) {
            return syncHandlerTask.getResult().intValue();
        }
        Log.w(TAG, "availableFeatures: Handler.post failed", new Object[0]);
        return 0;
    }

    public int enabledFeatures() {
        if (!isPosclientInitialized()) {
            Log.w(TAG, "enabledFeatures: posclient not initialized -> ignored", new Object[0]);
            return 0;
        }
        SyncHandlerTask<Long> syncHandlerTask = new SyncHandlerTask<Long>() { // from class: com.here.odnp.posclient.PosClientManager.66
            @Override // com.here.odnp.util.HandlerTask
            public Long onRun() {
                return Long.valueOf(PositioningControl.enabledFeatures());
            }

            @Override // com.here.odnp.util.HandlerTask
            protected void onException(Exception exc) {
                setResult(0L);
            }
        };
        if (this.mHandler.post(syncHandlerTask)) {
            return syncHandlerTask.getResult().intValue();
        }
        Log.w(TAG, "enabledFeatures: Handler.post failed", new Object[0]);
        return 0;
    }

    public void dumpCachedData() {
        if (!isPosclientInitialized()) {
            Log.w(TAG, "dumpCachedData: posclient not initialized -> ignored", new Object[0]);
            return;
        }
        Log.v(TAG, "dumpCachedData", new Object[0]);
        if (this.mHandler.post(new Runnable() { // from class: com.here.odnp.posclient.PosClientManager.67
            @Override // java.lang.Runnable
            public void run() {
                PositioningControl.dumpCachedData();
            }
        })) {
            return;
        }
        Log.w(TAG, "dumpCachedData: Handler.post failed", new Object[0]);
    }

    public void handleGlobalLocationSettingChanged(final boolean z) {
        if (!isPosclientInitialized()) {
            Log.w(TAG, "handleGlobalLocationSettingChanged: posclient not initialized -> ignored", new Object[0]);
            return;
        }
        Log.v(TAG, "handleGlobalLocationSettingChanged enabled: %b", Boolean.valueOf(z));
        if (this.mHandler.post(new Runnable() { // from class: com.here.odnp.posclient.PosClientManager.68
            @Override // java.lang.Runnable
            public void run() {
                PositioningControl.handleGlobalLocationSettingChanged(z);
            }
        })) {
            return;
        }
        Log.w(TAG, "handleGlobalLocationSettingChanged: Handler.post failed", new Object[0]);
    }

    private void shutdown() {
        Log.v(TAG, "shutdown", new Object[0]);
        Runnable runnable = new Runnable() { // from class: com.here.odnp.posclient.PosClientManager.69
            @Override // java.lang.Runnable
            public void run() {
                synchronized (PosClientManager.this) {
                    Log.i(PosClientManager.TAG, "shutdown: begin", new Object[0]);
                    Iterator it2 = new ArrayList(PosClientManager.this.mTesters).iterator();
                    while (it2.hasNext()) {
                        ((PosClientTesterSession) it2.next()).close();
                    }
                    Iterator it3 = new ArrayList(PosClientManager.this.mPositioners).iterator();
                    while (it3.hasNext()) {
                        ((PositioningSession) it3.next()).close();
                    }
                    Log.i(PosClientManager.TAG, "shutdown: end", new Object[0]);
                }
            }
        };
        this.mHandler.removeCallbacks();
        if (this.mHandler.post(runnable)) {
            return;
        }
        Log.e(TAG, "shutdown: error posting task", new Object[0]);
    }

    private void startEngines() {
        Log.v(TAG, "startEngines", new Object[0]);
        if (this.mEnginesStopped.get()) {
            onHandleGlobalLocationSettingChanged(true);
        }
    }

    @Override // com.here.odnp.adaptations.BatteryManager.IListener
    public void onBatteryLevelChanged(final int i) {
        if (!isPosclientInitialized()) {
            Log.w(TAG, "onBatteryLevelChanged: posclient not initialized -> ignored", new Object[0]);
            return;
        }
        Log.v(TAG, "onBatteryLevelChanged: level: %d%%", Integer.valueOf(i));
        if (this.mHandler.post(new Runnable() { // from class: com.here.odnp.posclient.PosClientManager.70
            @Override // java.lang.Runnable
            public void run() {
                PosClientLib.setBatteryLevel(i);
            }
        })) {
            return;
        }
        Log.e(TAG, "onBatteryLevelChanged: error posting task", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isPosclientInitialized() {
        return this.mPosClientInitialized.get();
    }

    private void fetchArguments(Context context, Bundle bundle) {
        long j;
        if (bundle == null) {
            return;
        }
        this.mOfflineMode = bundle.getBoolean(InitOptions.KEY_OPTION_OFFLINE_MODE, false);
        if (bundle.containsKey(InitOptions.KEY_OPTION_FEATURES)) {
            j = bundle.getLong(InitOptions.KEY_OPTION_FEATURES);
        } else {
            j = PositioningFeature.All.value;
        }
        this.mFeatures = Long.valueOf(j);
        this.mLogDir = bundle.getString(InitOptions.KEY_OPTION_LOG_PATH);
        this.mCellularLimit = bundle.containsKey(InitOptions.KEY_OPTION_CELLULAR_LIMIT) ? Long.valueOf(bundle.getLong(InitOptions.KEY_OPTION_CELLULAR_LIMIT)) : null;
        this.mAndroidAppId = PosApplicationInfo.getPackageName(context);
        this.mDontStartEngines = bundle.getBoolean(InitOptions.KEY_OPTION_STOPPED, false);
        this.mWithoutConsent = bundle.getBoolean(InitOptions.KEY_OPTION_WITHOUT_CONSENT, false);
        this.mCleanBeforeStart = bundle.getBoolean(InitOptions.KEY_OPTION_CLEAN, false);
        this.mEnableInstantCrowdsourcing = bundle.getBoolean(InitOptions.KEY_OPTION_INSTANT_CROWDSOURCING, false);
        this.mKeepCollectorFiles = bundle.getBoolean(InitOptions.KEY_OPTION_KEEP_COLLECTOR_FILES, false);
        this.mKeepHdWifiCollectorFiles = bundle.getBoolean(InitOptions.KEY_OPTION_KEEP_HDWIFI_COLLECTOR_FILES, false);
        this.mEnableDirectBootMode = bundle.getBoolean(InitOptions.KEY_OPTION_DIRECT_BOOT, false);
        this.mEnableSubprocessorEndpoint = bundle.getBoolean(InitOptions.KEY_OPTION_SUBPROCESSOR_ENDPOINT, true);
        this.mHttpAdaptationPointer = bundle.getLong(InitOptions.KEY_OPTION_HTTP_ADAPTATION_PTR, 0L);
        this.mAuthData = AuthUtils.authDataFromBundle(bundle);
        this.mStoreLastKnownLocation = bundle.getBoolean(InitOptions.KEY_OPTION_STORE_LAST_KNOWN_LOCATION, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean validatePositionEstimate(PositionEstimate positionEstimate, UpdateOptions updateOptions) {
        if (positionEstimate == null) {
            Log.w(TAG, "validatePositionEstimate: estimate is null -> ignored", new Object[0]);
            return false;
        }
        if ((positionEstimate.source & updateOptions.allowedSources) == 0) {
            Log.v(TAG, "validatePositionEstimate: estimate source not allowed (%d&%d = %d) -> ignored", Long.valueOf(positionEstimate.source), Long.valueOf(updateOptions.allowedSources), Long.valueOf(updateOptions.allowedSources & positionEstimate.source));
            return false;
        }
        if (HereServicesUtil.isNetworkLocationEnabled(this.mContext) || HereServicesUtil.isGpsLocationEnabled(this.mContext)) {
            return true;
        }
        Log.v(TAG, "validatePositionEstimate: Location providers disabled -> ignored", new Object[0]);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Location convertToAndroidLocation(PositionEstimate positionEstimate) {
        Location androidLocation = PositionEstimate.toAndroidLocation(positionEstimate);
        if (androidLocation == null) {
            Log.w(TAG, "convertToAndroidLocation: location is null -> rejected", new Object[0]);
            return null;
        }
        Log.d(TAG, "", new Object[0]);
        Log.d(TAG, "", new Object[0]);
        Log.d(TAG, "", new Object[0]);
        return androidLocation;
    }

    private static boolean appendExternalFilesDir(Context context, StringBuilder sb) {
        File externalFilesDir;
        if (!HereServicesUtil.hasExternalWritableStorage() || (externalFilesDir = context.getExternalFilesDir(null)) == null) {
            return false;
        }
        sb.append(externalFilesDir.getAbsolutePath());
        return true;
    }

    @Override // com.here.odnp.adaptations.ScreenManager.IListener
    public void onScreenOn() {
        pushScreenState(true);
    }

    @Override // com.here.odnp.adaptations.ScreenManager.IListener
    public void onScreenOff() {
        pushScreenState(false);
    }

    private void pushScreenState(final boolean z) {
        if (isPosclientInitialized()) {
            Log.v(TAG, "pushScreenState: %s", Boolean.valueOf(z));
            if (this.mHandler.post(new Runnable() { // from class: com.here.odnp.posclient.PosClientManager.71
                @Override // java.lang.Runnable
                public void run() {
                    PosClientLib.setScreenState(z);
                }
            })) {
                return;
            }
            Log.e(TAG, "pushScreenState: error posting task", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAllPositioningFeatures(Long l, boolean z) {
        for (PositioningFeature positioningFeature : PositioningFeature.values()) {
            if (positioningFeature != PositioningFeature.None && positioningFeature != PositioningFeature.All && PositioningFeature.isFeatureSet(l.longValue(), positioningFeature)) {
                PositioningControl.toggleFeature(positioningFeature.value, z);
            }
        }
    }

    private static boolean checkPermission(Context context, String str) {
        boolean z = context.getPackageManager().checkPermission(str, context.getPackageName()) == 0;
        Log.v(TAG, String.format("checkPermissions: %s: %b", str, Boolean.valueOf(z)), new Object[0]);
        return z;
    }

    private static IWakeLock createWakeLock(Context context) {
        if (checkPermission(context, "android.permission.WAKE_LOCK")) {
            return new IWakeLock(context) { // from class: com.here.odnp.posclient.PosClientManager.72
                final WakeLock mWakeLock;
                final /* synthetic */ Context val$context;

                {
                    this.val$context = context;
                    this.mWakeLock = new WakeLock(context);
                }

                @Override // com.here.odnp.posclient.PosClientManager.IWakeLock
                public void acquire() {
                    this.mWakeLock.acquire();
                }

                @Override // com.here.odnp.posclient.PosClientManager.IWakeLock
                public void release() {
                    this.mWakeLock.release();
                }
            };
        }
        Log.w(TAG, "No WAKE_LOCK permission, wake locks disabled.", new Object[0]);
        return new IWakeLock() { // from class: com.here.odnp.posclient.PosClientManager.73
            @Override // com.here.odnp.posclient.PosClientManager.IWakeLock
            public void acquire() {
            }

            @Override // com.here.odnp.posclient.PosClientManager.IWakeLock
            public void release() {
            }
        };
    }
}
