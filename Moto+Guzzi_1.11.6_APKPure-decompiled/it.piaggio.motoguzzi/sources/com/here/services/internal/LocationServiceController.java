package com.here.services.internal;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import com.here.odnp.posclient.IPosClientManager;
import com.here.odnp.posclient.PosClientManager;
import com.here.odnp.util.AssetCopyTask;
import com.here.odnp.util.DeviceMonitor;
import com.here.odnp.util.Log;
import com.here.posclient.InitOptions;
import com.here.posclient.PosClientLib;
import com.here.posclient.PositioningFeature;

/* JADX INFO: loaded from: classes4.dex */
class LocationServiceController extends ILocationServiceController.Stub implements IBoundService, DeviceMonitor.Listener {
    private static final long ASSET_COPY_TASK_MAX_WAIT_TIME = 10000;
    private static final String TAG = "here.services.internal.LocationServiceController";
    private IBoundService mAuthClientService;
    private IBoundService mConsentClientService;
    private IBoundService mCrowdsourceService;
    private boolean mIsActiveStorageFeatureAllowed;
    private boolean mIsCollectorFeatureAllowed;
    private boolean mIsHdWifiCollectorFeatureAllowed;
    private boolean mIsUserConsentGranted = false;
    private IBoundService mLocationClientService;
    private IBoundService mLocationTestClientService;
    private IBoundService mMeasurementPlaybackClientService;
    private DeviceMonitor mMonitor;
    private volatile IPosClientManager mPosClientManager;
    private LocationService mService;
    private IBoundService mUploadClientService;
    private IBoundService mUsageTrackingClientService;

    @Override // com.here.odnp.util.DeviceMonitor.Listener
    public void onMonitoringStopped(DeviceMonitor.Listener.MonitorType monitorType) {
    }

    LocationServiceController(LocationService locationService) {
        Log.v(TAG, "LocationServiceController", new Object[0]);
        this.mService = locationService;
        DeviceMonitor.Builder builder = new DeviceMonitor.Builder(this.mService, this);
        builder.setMonitorNetworkLocation(true);
        this.mMonitor = builder.build();
    }

    LocationServiceController openController(AssetCopyTask assetCopyTask, Bundle bundle) {
        if (assetCopyTask != null && !assetCopyTask.waitForCompletion(10000L)) {
            return null;
        }
        boolean zIsGranted = UserConsent.isGranted(this.mService);
        this.mIsUserConsentGranted = zIsGranted;
        if (!zIsGranted) {
            Log.e(TAG, "openController: user consent missing", new Object[0]);
            bundle.putBoolean(InitOptions.KEY_OPTION_WITHOUT_CONSENT, true);
        }
        this.mPosClientManager = PosClientManager.open(this.mService.getApplicationContext(), bundle);
        if (!this.mIsUserConsentGranted && this.mPosClientManager != null) {
            this.mPosClientManager.positioningConsentRevoked();
        }
        if (bundle != null && bundle.containsKey(InitOptions.KEY_OPTION_FEATURES)) {
            long j = bundle.getLong(InitOptions.KEY_OPTION_FEATURES, 0L);
            this.mIsCollectorFeatureAllowed = (PositioningFeature.Collector.value & j) != 0;
            this.mIsHdWifiCollectorFeatureAllowed = (PositioningFeature.HDWifiCollector.value & j) != 0;
            this.mIsActiveStorageFeatureAllowed = (j & PositioningFeature.ActiveStorage.value) != 0;
        } else {
            this.mIsCollectorFeatureAllowed = true;
            this.mIsHdWifiCollectorFeatureAllowed = true;
            this.mIsActiveStorageFeatureAllowed = true;
        }
        Log.v(TAG, "openController: isCollectorFeatureAllowed: %b", Boolean.valueOf(this.mIsCollectorFeatureAllowed));
        Log.v(TAG, "openController: isHdWifiCollectorFeatureAllowed: %b", Boolean.valueOf(this.mIsHdWifiCollectorFeatureAllowed));
        Log.v(TAG, "openController: isActiveStorageFeatureAllowed: %b", Boolean.valueOf(this.mIsActiveStorageFeatureAllowed));
        this.mMonitor.startMonitoring();
        return this;
    }

    public void close() {
        this.mService = null;
        this.mMonitor = null;
    }

    @Override // com.here.services.internal.ILocationServiceController
    public boolean updateOptions(Bundle bundle) throws RemoteException {
        if (this.mPosClientManager == null) {
            Log.e(TAG, "updateOptions: posclient manager is null -> ignored", new Object[0]);
            return false;
        }
        return this.mPosClientManager.updateOptions(bundle);
    }

    @Override // com.here.services.internal.ILocationServiceController
    public boolean updateUserConsentState(boolean z) throws RemoteException {
        if (this.mPosClientManager == null) {
            Log.e(TAG, "updateOptions: posclient manager is null -> ignored", new Object[0]);
            return false;
        }
        if (z) {
            return true;
        }
        this.mPosClientManager.positioningConsentRevoked();
        return true;
    }

    @Override // com.here.services.internal.IBoundService
    public void unBind() {
        unbindServices();
    }

    @Override // com.here.odnp.util.DeviceMonitor.Listener
    public void onMonitoringStarted(DeviceMonitor.Listener.MonitorType monitorType, boolean z) {
        handleMonitorState(monitorType, z);
    }

    @Override // com.here.odnp.util.DeviceMonitor.Listener
    public void onMonitorStateChanged(DeviceMonitor.Listener.MonitorType monitorType, boolean z) {
        handleMonitorState(monitorType, z);
    }

    IBinder onServiceBind(Intent intent) {
        if (!this.mIsUserConsentGranted) {
            Log.e(TAG, "onServiceBind: no service allowed without user consent", new Object[0]);
            return this.mService.serviceNotAvailable();
        }
        if (this.mService.isLocationServiceAction(intent)) {
            if (this.mLocationClientService == null) {
                this.mLocationClientService = this.mService.createLocationService(this.mPosClientManager, intent);
            }
            return this.mLocationClientService;
        }
        if (this.mService.isMeasurementPlaybackServiceAction(intent)) {
            if (this.mMeasurementPlaybackClientService == null) {
                this.mMeasurementPlaybackClientService = this.mService.createMeasurementPlaybackService(this.mPosClientManager, intent);
            }
            return this.mMeasurementPlaybackClientService;
        }
        if (this.mService.isAuthServiceAction(intent)) {
            if (this.mAuthClientService == null) {
                this.mAuthClientService = this.mService.createAuthService(this.mPosClientManager, intent);
            }
            return this.mAuthClientService;
        }
        if (this.mService.isConsentServiceAction(intent)) {
            if (this.mConsentClientService == null) {
                this.mConsentClientService = this.mService.createConsentService(this.mPosClientManager, intent);
            }
            return this.mConsentClientService;
        }
        if (this.mService.isUploadServiceAction(intent)) {
            if (this.mUploadClientService == null) {
                this.mUploadClientService = this.mService.createUploadService(this.mPosClientManager, intent);
            }
            return this.mUploadClientService;
        }
        return this.mService.serviceNotAvailable();
    }

    boolean onServiceUnbind(Intent intent) {
        try {
            if (this.mService.isLocationServiceAction(intent)) {
                IBoundService iBoundService = this.mLocationClientService;
                if (iBoundService != null) {
                    iBoundService.unBind();
                    this.mLocationClientService = null;
                }
                return false;
            }
            if (this.mService.isAuthServiceAction(intent)) {
                IBoundService iBoundService2 = this.mAuthClientService;
                if (iBoundService2 != null) {
                    iBoundService2.unBind();
                    this.mAuthClientService = null;
                }
                return false;
            }
            if (this.mService.isConsentServiceAction(intent)) {
                IBoundService iBoundService3 = this.mConsentClientService;
                if (iBoundService3 != null) {
                    iBoundService3.unBind();
                    this.mConsentClientService = null;
                }
                return false;
            }
            if (this.mService.isUploadServiceAction(intent)) {
                IBoundService iBoundService4 = this.mUploadClientService;
                if (iBoundService4 != null) {
                    iBoundService4.unBind();
                    this.mUploadClientService = null;
                }
                return false;
            }
            if (this.mService.isCrowdsourceServiceAction(intent)) {
                IBoundService iBoundService5 = this.mCrowdsourceService;
                if (iBoundService5 != null) {
                    iBoundService5.unBind();
                    this.mCrowdsourceService = null;
                }
                return false;
            }
            if (!this.mService.isMeasurementPlaybackServiceAction(intent)) {
                Log.w(TAG, "onUnbind: Unknown action '%s'", intent.getAction());
                return false;
            }
            IBoundService iBoundService6 = this.mMeasurementPlaybackClientService;
            if (iBoundService6 != null) {
                iBoundService6.unBind();
                this.mMeasurementPlaybackClientService = null;
            }
            return false;
        } finally {
            checkIfAllBindingsClosed();
        }
    }

    private void checkIfAllBindingsClosed() {
        if (((this.mLocationClientService == null) & (this.mMeasurementPlaybackClientService == null) & (this.mAuthClientService == null) & (this.mConsentClientService == null) & (this.mCrowdsourceService == null)) && (this.mUploadClientService == null)) {
            this.mMonitor.stopMonitoring();
            if (this.mPosClientManager != null) {
                this.mPosClientManager.close();
                this.mPosClientManager = null;
            }
            this.mService.onAllBindingsClosed();
        }
    }

    private void unbindServices() {
        try {
            IBoundService iBoundService = this.mLocationClientService;
            if (iBoundService != null) {
                iBoundService.unBind();
                this.mLocationClientService = null;
            }
            IBoundService iBoundService2 = this.mMeasurementPlaybackClientService;
            if (iBoundService2 != null) {
                iBoundService2.unBind();
                this.mMeasurementPlaybackClientService = null;
            }
            IBoundService iBoundService3 = this.mAuthClientService;
            if (iBoundService3 != null) {
                iBoundService3.unBind();
                this.mAuthClientService = null;
            }
            IBoundService iBoundService4 = this.mConsentClientService;
            if (iBoundService4 != null) {
                iBoundService4.unBind();
                this.mConsentClientService = null;
            }
            IBoundService iBoundService5 = this.mUploadClientService;
            if (iBoundService5 != null) {
                iBoundService5.unBind();
                this.mUploadClientService = null;
            }
            IBoundService iBoundService6 = this.mCrowdsourceService;
            if (iBoundService6 != null) {
                iBoundService6.unBind();
                this.mCrowdsourceService = null;
            }
        } finally {
            checkIfAllBindingsClosed();
        }
    }

    private void handleMonitorState(DeviceMonitor.Listener.MonitorType monitorType, boolean z) {
        if (this.mPosClientManager == null) {
            Log.v(TAG, "handleMonitorState: posclient manager is null -> ignored", new Object[0]);
            return;
        }
        Log.v(TAG, "handleMonitorState: monitor change: " + monitorType.toString() + " enabled: " + z, new Object[0]);
        if (AnonymousClass1.$SwitchMap$com$here$odnp$util$DeviceMonitor$Listener$MonitorType[monitorType.ordinal()] == 1) {
            this.mPosClientManager.toggleFeature(PositioningFeature.Collector, z && this.mIsCollectorFeatureAllowed);
            this.mPosClientManager.toggleFeature(PositioningFeature.ActiveStorage, z && this.mIsActiveStorageFeatureAllowed);
            this.mPosClientManager.toggleFeature(PositioningFeature.HDWifiCollector, z && this.mIsHdWifiCollectorFeatureAllowed);
            if (z) {
                return;
            }
            Log.v(TAG, "handleMonitorState: clearing persistent data", new Object[0]);
            PosClientLib.clearData(6287);
            return;
        }
        Log.w(TAG, "handleMonitorState: unhandled monitor change: " + monitorType.toString(), new Object[0]);
    }

    /* JADX INFO: renamed from: com.here.services.internal.LocationServiceController$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$here$odnp$util$DeviceMonitor$Listener$MonitorType;

        static {
            int[] iArr = new int[DeviceMonitor.Listener.MonitorType.values().length];
            $SwitchMap$com$here$odnp$util$DeviceMonitor$Listener$MonitorType = iArr;
            try {
                iArr[DeviceMonitor.Listener.MonitorType.NetworkLocation.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }
}
