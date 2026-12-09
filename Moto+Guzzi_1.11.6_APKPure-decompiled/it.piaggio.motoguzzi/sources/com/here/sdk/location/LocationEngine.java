package com.here.sdk.location;

import android.os.Build;
import com.facebook.internal.security.CertificateUtil;
import com.here.posclient.auth.AuthData;
import com.here.sdk.core.Authentication;
import com.here.sdk.core.AuthenticationCallback;
import com.here.sdk.core.AuthenticationData;
import com.here.sdk.core.AuthenticationError;
import com.here.sdk.core.AuthenticationException;
import com.here.sdk.core.GeoCoordinates;
import com.here.sdk.core.Location;
import com.here.sdk.core.LocationListener;
import com.here.sdk.core.LocationTechnology;
import com.here.sdk.core.engine.SDKLogger;
import com.here.sdk.core.engine.SDKNativeEngine;
import com.here.sdk.core.errors.InstantiationErrorCode;
import com.here.sdk.core.errors.InstantiationErrorException;
import com.here.sdk.core.threading.Runnable;
import com.here.sdk.core.threading.Threading;
import com.here.sdk.core.utilities.Preconditions;
import com.here.services.common.Types;
import com.here.services.location.util.LocationHelper;
import com.here.time.Duration;
import java.util.ArrayList;
import java.util.Date;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class LocationEngine implements LocationEngineBase, AppConfigListener {
    private static final int AUTHENTICATION_FAILED = 3;
    private static final String LOG_TAG = "LocationEngine";
    private static final int NETWORK_ERROR = 2;
    private static final String PROPERTY_VALUE_EXPECTED = "excepted";
    private static final String PROPERTY_VALUE_REQUIRED = "required";
    private static final double WIFI_MIN_ACCURACY = 300.0d;
    static FutureTask<Void> sInitTask;
    private static final Executor sThreadExecutor = new Executor() { // from class: com.here.sdk.location.LocationEngine.1
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            new Thread(runnable).start();
        }
    };
    private final Set<LocationIssueType> mAddedLocationIssues;
    private AppConfigManager mAppConfigManager;
    private boolean mCallListenerFromMainThreadEnabled;
    private PositioningClient mHerePositioningClient;
    private Optional<ConfirmationStatus> mHerePrivacyNoticeConfirmationStatus;
    private final Object mInstanceLock;
    private boolean mIsRestarted;
    private boolean mIsStarted;
    private final ArrayList<LocationIssueListener> mIssueListeners;
    private final ArrayList<LocationListener> mLocationListeners;
    private final ArrayList<LocationFeature> mLocationNonAvailableFeatures;
    private List<LocationIssueType> mNativeLocationIssues;
    private final PositioningClientListener mPositioningClientListener;
    private final SatellitePositioningOptions mRequestedSatelliteOptions;
    private final SDKNativeEngine mSDKEngine;
    private final ArrayList<LocationStatusListener> mStatusListeners;

    static Location locationFromAndroidLocation(android.location.Location location) {
        GeoCoordinates geoCoordinates;
        if (location.hasAltitude()) {
            geoCoordinates = new GeoCoordinates(location.getLatitude(), location.getLongitude(), location.getAltitude());
        } else {
            geoCoordinates = new GeoCoordinates(location.getLatitude(), location.getLongitude());
        }
        Duration durationOfMillis = Duration.ofMillis(TimeUnit.NANOSECONDS.toMillis(location.getElapsedRealtimeNanos()));
        Location location2 = new Location(geoCoordinates);
        location2.time = new Date(location.getTime());
        location2.timestampSinceBoot = durationOfMillis;
        if (location.hasBearing()) {
            location2.bearingInDegrees = Double.valueOf(location.getBearing());
        }
        if (location.hasSpeed()) {
            location2.speedInMetersPerSecond = Double.valueOf(location.getSpeed());
        }
        if (location.hasAccuracy()) {
            location2.horizontalAccuracyInMeters = Double.valueOf(location.getAccuracy());
        }
        if (location.hasVerticalAccuracy()) {
            location2.verticalAccuracyInMeters = Double.valueOf(location.getVerticalAccuracyMeters());
        }
        if (location.hasBearingAccuracy()) {
            location2.bearingAccuracyInDegrees = Double.valueOf(location.getBearingAccuracyDegrees());
        }
        if (location.hasSpeedAccuracy()) {
            location2.speedAccuracyInMetersPerSecond = Double.valueOf(location.getSpeedAccuracyMetersPerSecond());
        }
        LocationTechnology technology = getTechnology(location);
        if (technology != null) {
            location2.locationTechnology = technology;
        }
        Long gnssTime = LocationHelper.getGnssTime(location);
        if (gnssTime != null) {
            location2.gnssTime = Duration.ofMillis(gnssTime.longValue());
        }
        return location2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateStatus(final LocationEngineStatus locationEngineStatus, boolean z) {
        SDKLogger.info(LOG_TAG, "updateStatus: " + locationEngineStatus.toString() + " isStarted: " + z);
        final ArrayList<LocationStatusListener> arrayList = new ArrayList<>();
        synchronized (this.mInstanceLock) {
            this.mIsStarted = z;
            arrayList.addAll(this.mStatusListeners);
        }
        if (this.mCallListenerFromMainThreadEnabled) {
            Threading.getPlatformThreading().runOnMainThread(new Runnable() { // from class: com.here.sdk.location.LocationEngine$$ExternalSyntheticLambda1
                @Override // com.here.sdk.core.threading.Runnable
                public final void run() {
                    this.f$0.m838lambda$updateStatus$0$comheresdklocationLocationEngine(locationEngineStatus, arrayList);
                }
            });
        } else {
            m838lambda$updateStatus$0$comheresdklocationLocationEngine(locationEngineStatus, arrayList);
        }
    }

    private void updateFeatureStatus(LocationFeature locationFeature, boolean z) {
        SDKLogger.info(LOG_TAG, "updateFeatureStatus: " + locationFeature.toString());
        final ArrayList<LocationStatusListener> arrayList = new ArrayList<>();
        new ArrayList().add(locationFeature);
        synchronized (this.mInstanceLock) {
            try {
                if (z) {
                    this.mLocationNonAvailableFeatures.add(locationFeature);
                } else if (this.mLocationNonAvailableFeatures.contains(locationFeature)) {
                    this.mLocationNonAvailableFeatures.remove(locationFeature);
                }
                arrayList.addAll(this.mStatusListeners);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.mCallListenerFromMainThreadEnabled) {
            Threading.getPlatformThreading().runOnMainThread(new Runnable() { // from class: com.here.sdk.location.LocationEngine$$ExternalSyntheticLambda0
                @Override // com.here.sdk.core.threading.Runnable
                public final void run() {
                    this.f$0.m837xefe4a900(arrayList);
                }
            });
        } else {
            updateFeatureNotAvailableStatus(this.mLocationNonAvailableFeatures, arrayList);
        }
    }

    /* JADX INFO: renamed from: lambda$updateFeatureStatus$1$com-here-sdk-location-LocationEngine, reason: not valid java name */
    /* synthetic */ void m837xefe4a900(ArrayList arrayList) {
        updateFeatureNotAvailableStatus(this.mLocationNonAvailableFeatures, arrayList);
    }

    private void addLocationIssue(LocationIssueType locationIssueType) {
        SDKLogger.info(LOG_TAG, "addLocationIssue: " + locationIssueType.toString());
        final ArrayList arrayList = new ArrayList();
        synchronized (this.mInstanceLock) {
            arrayList.addAll(this.mIssueListeners);
            this.mAddedLocationIssues.add(locationIssueType);
        }
        Threading.getPlatformThreading().runOnMainThread(new Runnable() { // from class: com.here.sdk.location.LocationEngine$$ExternalSyntheticLambda2
            @Override // com.here.sdk.core.threading.Runnable
            public final void run() {
                this.f$0.m834lambda$addLocationIssue$2$comheresdklocationLocationEngine(arrayList);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    class HerePositioningClientCallbacks implements PositioningClientListener {
        private LocationAccuracy mDesiredLocationAccuracy;
        private LocationOptions mDesiredLocationOptions;

        private HerePositioningClientCallbacks() {
            this.mDesiredLocationAccuracy = null;
            this.mDesiredLocationOptions = null;
        }

        @Override // com.here.sdk.location.PositioningClientListener
        public LocationAccuracy getDesiredLocationAccuracy() {
            return this.mDesiredLocationAccuracy;
        }

        @Override // com.here.sdk.location.PositioningClientListener
        public void setDesiredLocationAccuracy(LocationAccuracy locationAccuracy) {
            this.mDesiredLocationAccuracy = locationAccuracy;
        }

        @Override // com.here.sdk.location.PositioningClientListener
        public LocationOptions getDesiredLocationOptions() {
            return this.mDesiredLocationOptions;
        }

        @Override // com.here.sdk.location.PositioningClientListener
        public void setDesiredLocationOptions(LocationOptions locationOptions) {
            this.mDesiredLocationOptions = locationOptions;
        }

        @Override // com.here.sdk.location.PositioningClientListener
        public void onClientSuccessfullyStarted() {
            SDKLogger.info(LocationEngine.LOG_TAG, "onClientSuccessfullyStarted");
            LocationEngine.this.updateStatus(LocationEngineStatus.ENGINE_STARTED, true);
        }

        @Override // com.here.sdk.location.PositioningClientListener
        public void onClientFailedToStart(LocationEngineStatus locationEngineStatus) {
            SDKLogger.info(LocationEngine.LOG_TAG, "onClientFailedToStart (" + locationEngineStatus + "): setting back to not started");
            LocationEngine.this.updateStatus(locationEngineStatus, false);
        }

        @Override // com.here.sdk.location.PositioningClientListener
        public void onClientDisconnected() {
            SDKLogger.info(LocationEngine.LOG_TAG, "onClientDisconnected");
            LocationEngine.this.updateStatus(LocationEngineStatus.ENGINE_STOPPED, false);
        }

        @Override // com.here.sdk.location.PositioningClientListener
        public void onLocationChanged(android.location.Location location) {
            final ArrayList arrayList;
            final Location locationLocationFromAndroidLocation = LocationEngine.locationFromAndroidLocation(location);
            synchronized (LocationEngine.this.mInstanceLock) {
                arrayList = new ArrayList(LocationEngine.this.mLocationListeners);
            }
            if (!LocationEngine.this.mCallListenerFromMainThreadEnabled) {
                LocationEngine.this.updateLocation(locationLocationFromAndroidLocation, arrayList);
            } else {
                Threading.getPlatformThreading().runOnMainThread(new Runnable() { // from class: com.here.sdk.location.LocationEngine$HerePositioningClientCallbacks$$ExternalSyntheticLambda3
                    @Override // com.here.sdk.core.threading.Runnable
                    public final void run() {
                        this.f$0.m840x65a9f7de(locationLocationFromAndroidLocation, arrayList);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: lambda$onLocationChanged$0$com-here-sdk-location-LocationEngine$HerePositioningClientCallbacks, reason: not valid java name */
        /* synthetic */ void m840x65a9f7de(Location location, ArrayList arrayList) {
            LocationEngine.this.updateLocation(location, arrayList);
        }

        @Override // com.here.sdk.location.PositioningClientListener
        public void onLocationRequestFailed() {
            SDKLogger.info(LocationEngine.LOG_TAG, "onLocationRequestFailed: one-time failure on the location request");
        }

        @Override // com.here.sdk.location.PositioningClientListener
        public void onOptionsChanged(PositioningClientListener.deviceSetting devicesetting, boolean z) {
            LocationOptions desiredLocationOptions;
            if (devicesetting == PositioningClientListener.deviceSetting.DATACONNECTION && z && LocationEngine.this.mAddedLocationIssues.contains(LocationIssueType.HDGNSS_CONNECTION_NOT_AVAILABLE)) {
                if (LocationEngine.this.mRequestedSatelliteOptions != null && LocationEngine.this.mRequestedSatelliteOptions.hdEnabled) {
                    synchronized (LocationEngine.this.mInstanceLock) {
                        desiredLocationOptions = LocationEngine.this.mPositioningClientListener.getDesiredLocationOptions();
                    }
                    if (desiredLocationOptions == null) {
                        SDKLogger.error(LocationEngine.LOG_TAG, "Failed to retrieve desired location options");
                        return;
                    } else if (!desiredLocationOptions.satellitePositioningOptions.hdEnabled) {
                        desiredLocationOptions.satellitePositioningOptions.hdEnabled = true;
                        synchronized (LocationEngine.this.mInstanceLock) {
                            LocationEngine.this.mPositioningClientListener.setDesiredLocationOptions(desiredLocationOptions);
                        }
                        LocationEngine.this.mHerePositioningClient.getFeatureChecker().checkFeatureAuthorization(LocationFeature.HD_GNSS_POSITIONING, LocationEngine.this.makeAuthorizationListener(true));
                    }
                }
                final ArrayList arrayList = new ArrayList();
                synchronized (LocationEngine.this.mInstanceLock) {
                    arrayList.addAll(LocationEngine.this.mIssueListeners);
                    LocationEngine.this.mAddedLocationIssues.remove(LocationIssueType.HDGNSS_CONNECTION_NOT_AVAILABLE);
                }
                if (!LocationEngine.this.mCallListenerFromMainThreadEnabled) {
                    LocationEngine.this.m834lambda$addLocationIssue$2$comheresdklocationLocationEngine(arrayList);
                } else {
                    Threading.getPlatformThreading().runOnMainThread(new Runnable() { // from class: com.here.sdk.location.LocationEngine$HerePositioningClientCallbacks$$ExternalSyntheticLambda4
                        @Override // com.here.sdk.core.threading.Runnable
                        public final void run() {
                            this.f$0.m842x278c378e(arrayList);
                        }
                    });
                }
            }
        }

        /* JADX INFO: renamed from: lambda$onOptionsChanged$1$com-here-sdk-location-LocationEngine$HerePositioningClientCallbacks, reason: not valid java name */
        /* synthetic */ void m842x278c378e(ArrayList arrayList) {
            LocationEngine.this.m834lambda$addLocationIssue$2$comheresdklocationLocationEngine(arrayList);
        }

        @Override // com.here.sdk.location.PositioningClientListener
        public void updateAuthentication(final PositioningClientListener.OnAuthDataReceivedListener onAuthDataReceivedListener) {
            Authentication.authenticate(LocationEngine.this.mSDKEngine, new AuthenticationCallback() { // from class: com.here.sdk.location.LocationEngine$HerePositioningClientCallbacks$$ExternalSyntheticLambda2
                @Override // com.here.sdk.core.AuthenticationCallback
                public final void onTokenReceived(AuthenticationError authenticationError, AuthenticationData authenticationData) {
                    this.f$0.m843x98b4b53b(onAuthDataReceivedListener, authenticationError, authenticationData);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$updateAuthentication$2$com-here-sdk-location-LocationEngine$HerePositioningClientCallbacks, reason: not valid java name */
        /* synthetic */ void m843x98b4b53b(PositioningClientListener.OnAuthDataReceivedListener onAuthDataReceivedListener, AuthenticationError authenticationError, AuthenticationData authenticationData) {
            if (authenticationError == null) {
                Preconditions.checkArgumentNotNull(authenticationData, "Failed to retrieve authentication data");
                if (authenticationData.token.isEmpty()) {
                    onAuthDataReceivedListener.onAuthDataReceived(new AuthData());
                    LocationEngine.this.stop();
                    LocationEngine.this.updateStatus(LocationEngineStatus.AUTHENTICATION_FAILED, false);
                    return;
                }
                AuthData authData = new AuthData();
                authData.setAccessToken(authenticationData.token);
                authData.setExpiryTime(authenticationData.expiryTime.getSeconds());
                SDKLogger.info(LocationEngine.LOG_TAG, "updateAuthentication: No error! Next token valid for: " + authenticationData.expiryTime.getSeconds());
                onAuthDataReceivedListener.onAuthDataReceived(authData);
                return;
            }
            onAuthDataReceivedListener.onAuthDataReceived(new AuthData());
            int i = AnonymousClass2.$SwitchMap$com$here$sdk$core$AuthenticationError[authenticationError.ordinal()];
            if (i == 1) {
                SDKLogger.info(LocationEngine.LOG_TAG, "updateAuthentication: INVALID_PARAMETER");
            } else if (i != 2) {
                if (i == 3) {
                    SDKLogger.info(LocationEngine.LOG_TAG, "updateAuthentication: NO_CONNECTION");
                    return;
                }
                SDKLogger.info(LocationEngine.LOG_TAG, "updateAuthentication: unknown error code: " + authenticationError.toString());
                return;
            }
            SDKLogger.info(LocationEngine.LOG_TAG, "updateAuthentication: AUTHENTICATION_FAILED");
            LocationEngine.this.stop();
            LocationEngine.this.updateStatus(LocationEngineStatus.AUTHENTICATION_FAILED, false);
        }

        @Override // com.here.sdk.location.PositioningClientListener
        public AuthData getAuthenticationData() throws AuthenticationException {
            SDKLogger.info(LocationEngine.LOG_TAG, "getAuthenticationData");
            AuthenticationData authenticationDataAuthenticate = Authentication.authenticate(LocationEngine.this.mSDKEngine);
            if (authenticationDataAuthenticate.token.isEmpty()) {
                throw new AuthenticationException(AuthenticationError.AUTHENTICATION_FAILED);
            }
            return new AuthData(authenticationDataAuthenticate.token, authenticationDataAuthenticate.expiryTime.getSeconds());
        }

        @Override // com.here.sdk.location.PositioningClientListener
        public void onFeaturesNotAvailable(List<LocationFeature> list) {
            final ArrayList arrayList;
            SDKLogger.info(LocationEngine.LOG_TAG, "onFeaturesNotAvailable: " + list);
            synchronized (LocationEngine.this.mInstanceLock) {
                arrayList = new ArrayList(LocationEngine.this.mStatusListeners);
                for (LocationFeature locationFeature : list) {
                    if (!LocationEngine.this.mLocationNonAvailableFeatures.contains(locationFeature)) {
                        LocationEngine.this.mLocationNonAvailableFeatures.add(locationFeature);
                    }
                }
            }
            if (LocationEngine.this.mCallListenerFromMainThreadEnabled) {
                Threading.getPlatformThreading().runOnMainThread(new Runnable() { // from class: com.here.sdk.location.LocationEngine$HerePositioningClientCallbacks$$ExternalSyntheticLambda1
                    @Override // com.here.sdk.core.threading.Runnable
                    public final void run() {
                        this.f$0.m839xcc9343ad(arrayList);
                    }
                });
            } else {
                LocationEngine locationEngine = LocationEngine.this;
                locationEngine.updateFeatureNotAvailableStatus(locationEngine.mLocationNonAvailableFeatures, arrayList);
            }
        }

        /* JADX INFO: renamed from: lambda$onFeaturesNotAvailable$3$com-here-sdk-location-LocationEngine$HerePositioningClientCallbacks, reason: not valid java name */
        /* synthetic */ void m839xcc9343ad(ArrayList arrayList) {
            LocationEngine locationEngine = LocationEngine.this;
            locationEngine.updateFeatureNotAvailableStatus(locationEngine.mLocationNonAvailableFeatures, arrayList);
        }

        @Override // com.here.sdk.location.PositioningClientListener
        public void onLocationIssueChanged(List<LocationIssueType> list) {
            final ArrayList arrayList;
            SDKLogger.info(LocationEngine.LOG_TAG, "onLocationIssueChanged: " + list);
            synchronized (LocationEngine.this.mInstanceLock) {
                LocationEngine.this.mNativeLocationIssues = list;
                arrayList = new ArrayList(LocationEngine.this.mIssueListeners);
            }
            if (!LocationEngine.this.mCallListenerFromMainThreadEnabled) {
                LocationEngine.this.m834lambda$addLocationIssue$2$comheresdklocationLocationEngine(arrayList);
            } else {
                Threading.getPlatformThreading().runOnMainThread(new Runnable() { // from class: com.here.sdk.location.LocationEngine$HerePositioningClientCallbacks$$ExternalSyntheticLambda0
                    @Override // com.here.sdk.core.threading.Runnable
                    public final void run() {
                        this.f$0.m841x40d2f74b(arrayList);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: lambda$onLocationIssueChanged$4$com-here-sdk-location-LocationEngine$HerePositioningClientCallbacks, reason: not valid java name */
        /* synthetic */ void m841x40d2f74b(ArrayList arrayList) {
            LocationEngine.this.m834lambda$addLocationIssue$2$comheresdklocationLocationEngine(arrayList);
        }

        @Override // com.here.sdk.location.PositioningClientListener
        public void onPositioningIssueChanged(final List<LocationIssueType> list) {
            final ArrayList arrayList;
            SDKLogger.info(LocationEngine.LOG_TAG, "onPositioningIssueChanged: " + list);
            synchronized (LocationEngine.this.mInstanceLock) {
                arrayList = new ArrayList(LocationEngine.this.mIssueListeners);
            }
            final Runnable runnable = new Runnable() { // from class: com.here.sdk.location.LocationEngine$HerePositioningClientCallbacks$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    LocationEngine.HerePositioningClientCallbacks.lambda$onPositioningIssueChanged$5(arrayList, list);
                }
            };
            if (LocationEngine.this.mCallListenerFromMainThreadEnabled) {
                Threading.getPlatformThreading().runOnMainThread(new Runnable() { // from class: com.here.sdk.location.LocationEngine$HerePositioningClientCallbacks$$ExternalSyntheticLambda6
                    @Override // com.here.sdk.core.threading.Runnable
                    public final void run() {
                        runnable.run();
                    }
                });
            } else {
                runnable.run();
            }
        }

        static /* synthetic */ void lambda$onPositioningIssueChanged$5(List list, List list2) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                ((LocationIssueListener) it2.next()).onLocationIssueChanged(list2);
            }
        }

        @Override // com.here.sdk.location.PositioningClientListener
        public void onLocationServicesStateChanged(boolean z) {
            if (z) {
                LocationEngine.this.updateStatus(LocationEngineStatus.ENGINE_STARTED, LocationEngine.this.mIsStarted);
            } else {
                LocationEngine.this.updateStatus(LocationEngineStatus.LOCATION_SERVICES_DISABLED, LocationEngine.this.mIsStarted);
            }
        }
    }

    /* JADX INFO: renamed from: com.here.sdk.location.LocationEngine$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$here$sdk$core$AuthenticationError;

        static {
            int[] iArr = new int[AuthenticationError.values().length];
            $SwitchMap$com$here$sdk$core$AuthenticationError = iArr;
            try {
                iArr[AuthenticationError.INVALID_PARAMETER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$here$sdk$core$AuthenticationError[AuthenticationError.AUTHENTICATION_FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$here$sdk$core$AuthenticationError[AuthenticationError.NO_CONNECTION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public LocationEngine() throws InstantiationErrorException {
        this(sharedSdkEngineOrException());
    }

    public LocationEngine(SDKNativeEngine sDKNativeEngine) throws InstantiationErrorException {
        this.mLocationListeners = new ArrayList<>();
        this.mStatusListeners = new ArrayList<>();
        this.mIssueListeners = new ArrayList<>();
        this.mNativeLocationIssues = new ArrayList();
        this.mAddedLocationIssues = new HashSet();
        this.mLocationNonAvailableFeatures = new ArrayList<>();
        this.mPositioningClientListener = new HerePositioningClientCallbacks();
        this.mInstanceLock = new Object();
        this.mIsStarted = false;
        this.mIsRestarted = false;
        this.mCallListenerFromMainThreadEnabled = true;
        this.mRequestedSatelliteOptions = new SatellitePositioningOptions();
        this.mHerePrivacyNoticeConfirmationStatus = Optional.empty();
        if (sDKNativeEngine == null) {
            throw new InstantiationErrorException(InstantiationErrorCode.SHARED_SDK_ENGINE_NOT_INSTANTIATED);
        }
        this.mHerePositioningClient = HerePositioningClient.fromSdkNativeEngine(sDKNativeEngine);
        this.mSDKEngine = sDKNativeEngine;
    }

    @Override // com.here.sdk.location.LocationEngineBase
    public LocationEngineStatus start(LocationAccuracy locationAccuracy) {
        Preconditions.checkArgumentNotNull(locationAccuracy, "locationAccuracy cannot be null");
        String str = LOG_TAG;
        SDKLogger.info(str, "start, locationAccuracy is: " + locationAccuracy);
        LocationEngineStatus locationEngineStatusStartPositioning = startPositioning(new LocationOptions(locationAccuracy), locationAccuracy);
        SDKLogger.info(str, "start, status is: " + locationEngineStatusStartPositioning);
        return locationEngineStatusStartPositioning;
    }

    @Override // com.here.sdk.location.LocationEngineBase
    public LocationEngineStatus start(LocationOptions locationOptions) {
        Preconditions.checkArgumentNotNull(locationOptions, "locationOptions cannot be null");
        SDKLogger.info(LOG_TAG, "start, locationOptions is: " + locationOptions);
        return startPositioning(locationOptions, null);
    }

    @Override // com.here.sdk.location.LocationEngineBase
    public LocationEngineStatus updateLocationAccuracy(LocationAccuracy locationAccuracy) {
        Preconditions.checkArgumentNotNull(locationAccuracy, "locationAccuracy cannot be null");
        SDKLogger.info(LOG_TAG, "updateLocationAccuracy: locationAccuracy is: " + locationAccuracy);
        return restartPositioning(new LocationOptions(locationAccuracy), locationAccuracy);
    }

    @Override // com.here.sdk.location.LocationEngineBase
    public LocationEngineStatus updateLocationOptions(LocationOptions locationOptions) {
        Preconditions.checkArgumentNotNull(locationOptions, "locationAccuracy cannot be null");
        SDKLogger.info(LOG_TAG, "updateLocationOptions: locationOptions is: " + locationOptions);
        return restartPositioning(locationOptions, null);
    }

    private static SDKNativeEngine sharedSdkEngineOrException() throws InstantiationErrorException {
        SDKNativeEngine sharedInstance = SDKNativeEngine.getSharedInstance();
        if (sharedInstance != null) {
            return sharedInstance;
        }
        throw new InstantiationErrorException(InstantiationErrorCode.SHARED_SDK_ENGINE_NOT_INSTANTIATED);
    }

    private LocationEngineStatus startPositioning(LocationOptions locationOptions, LocationAccuracy locationAccuracy) {
        if (!ensurePrivacyNoticeHandled()) {
            SDKLogger.info(LOG_TAG, "start: privacy notice unconfirmed");
            return LocationEngineStatus.PRIVACY_NOTICE_UNCONFIRMED;
        }
        synchronized (this.mInstanceLock) {
            this.mRequestedSatelliteOptions.hdEnabled = locationOptions.satellitePositioningOptions.hdEnabled;
            if (this.mIsStarted) {
                SDKLogger.info(LOG_TAG, "start: engine is already started");
                updateStatus(LocationEngineStatus.ALREADY_STARTED, true);
                return LocationEngineStatus.ALREADY_STARTED;
            }
            if (!this.mHerePositioningClient.isReady()) {
                SDKLogger.info(LOG_TAG, "start: here positioning client still fetching last known location");
                updateStatus(LocationEngineStatus.START_FAILED, false);
                return LocationEngineStatus.START_FAILED;
            }
            this.mPositioningClientListener.setDesiredLocationAccuracy(locationAccuracy);
            this.mPositioningClientListener.setDesiredLocationOptions(locationOptions);
            if (locationAccuracy == LocationAccuracy.SUB_METER_NAVIGATION || locationOptions.satellitePositioningOptions.hdEnabled) {
                if (Build.VERSION.SDK_INT < 31) {
                    addLocationIssue(LocationIssueType.HDGNSS_OS_VERSION_NOT_SUPPORTED);
                }
                this.mHerePositioningClient.getFeatureChecker().checkFeatureAuthorization(LocationFeature.HD_GNSS_POSITIONING, makeAuthorizationListener(false));
                return LocationEngineStatus.ENGINE_STARTED;
            }
            return startClient(false);
        }
    }

    private LocationEngineStatus restartPositioning(LocationOptions locationOptions, LocationAccuracy locationAccuracy) {
        if (!ensurePrivacyNoticeHandled()) {
            return LocationEngineStatus.PRIVACY_NOTICE_UNCONFIRMED;
        }
        synchronized (this.mInstanceLock) {
            this.mAddedLocationIssues.clear();
            this.mRequestedSatelliteOptions.hdEnabled = locationOptions.satellitePositioningOptions.hdEnabled;
            if (!this.mIsStarted) {
                SDKLogger.info(LOG_TAG, "restartPositioning: not ready, engine not started");
                updateStatus(LocationEngineStatus.NOT_READY, false);
                return LocationEngineStatus.NOT_READY;
            }
            if (!this.mHerePositioningClient.isReady()) {
                SDKLogger.info(LOG_TAG, "restartPositioning: here positioning client still fetching last known location");
                updateStatus(LocationEngineStatus.START_FAILED, false);
                return LocationEngineStatus.START_FAILED;
            }
            this.mPositioningClientListener.setDesiredLocationAccuracy(locationAccuracy);
            this.mPositioningClientListener.setDesiredLocationOptions(locationOptions);
            if (locationAccuracy == LocationAccuracy.SUB_METER_NAVIGATION || locationOptions.satellitePositioningOptions.hdEnabled) {
                if (Build.VERSION.SDK_INT < 31) {
                    addLocationIssue(LocationIssueType.HDGNSS_OS_VERSION_NOT_SUPPORTED);
                }
                this.mHerePositioningClient.getFeatureChecker().checkFeatureAuthorization(LocationFeature.HD_GNSS_POSITIONING, makeAuthorizationListener(true));
            } else {
                this.mHerePositioningClient.restart();
            }
            updateStatus(LocationEngineStatus.OK, true);
            return LocationEngineStatus.OK;
        }
    }

    @Override // com.here.sdk.location.LocationEngineBase
    public void stop() {
        String str = LOG_TAG;
        SDKLogger.info(str, "stop");
        synchronized (this.mInstanceLock) {
            if (!this.mIsStarted) {
                SDKLogger.info(str, "stop: Stop called, but engine was not started");
                return;
            }
            this.mIsStarted = false;
            this.mNativeLocationIssues.clear();
            this.mAddedLocationIssues.clear();
            this.mLocationNonAvailableFeatures.clear();
            AppConfigManager appConfigManager = this.mAppConfigManager;
            if (appConfigManager != null) {
                appConfigManager.cancelRequests();
            }
            this.mHerePositioningClient.stop();
        }
    }

    @Override // com.here.sdk.location.LocationEngineBase
    public boolean isStarted() {
        boolean z;
        synchronized (this.mInstanceLock) {
            z = this.mIsStarted;
        }
        return z;
    }

    @Override // com.here.sdk.location.LocationEngineBase
    public ConfirmationStatus confirmHEREPrivacyNoticeInclusion() {
        SDKLogger.info(LOG_TAG, "confirmHEREPrivacyNoticeInclusion");
        synchronized (this.mInstanceLock) {
            this.mHerePrivacyNoticeConfirmationStatus = Optional.of(ConfirmationStatus.OK);
        }
        this.mHerePositioningClient.setHerePrivacyNoticeConfirmed(true);
        return ConfirmationStatus.OK;
    }

    @Override // com.here.sdk.location.LocationEngineBase
    public ConfirmationStatus confirmHEREPrivacyNoticeException() {
        SDKLogger.info(LOG_TAG, "confirmHEREPrivacyNoticeException");
        synchronized (this.mInstanceLock) {
            this.mHerePrivacyNoticeConfirmationStatus = Optional.of(ConfirmationStatus.PENDING);
        }
        this.mHerePositioningClient.setHerePrivacyNoticeConfirmed(false);
        FutureTask<Void> futureTask = new FutureTask<>(new Callable() { // from class: com.here.sdk.location.LocationEngine$$ExternalSyntheticLambda3
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.m835xe765d13e();
            }
        });
        sInitTask = futureTask;
        sThreadExecutor.execute(futureTask);
        return ConfirmationStatus.PENDING;
    }

    /* JADX INFO: renamed from: lambda$confirmHEREPrivacyNoticeException$3$com-here-sdk-location-LocationEngine, reason: not valid java name */
    /* synthetic */ Void m835xe765d13e() throws Exception {
        synchronized (this.mInstanceLock) {
            if (this.mAppConfigManager == null) {
                try {
                    AppConfigManager appConfigManagerFromSdkEngine = AppConfigManager.fromSdkEngine(this.mSDKEngine);
                    this.mAppConfigManager = appConfigManagerFromSdkEngine;
                    appConfigManagerFromSdkEngine.addListener(this);
                } catch (InstantiationErrorException unused) {
                    SDKLogger.error(LOG_TAG, "Failed to instantiate config manager");
                    onRequestPropertyReady(false, AppConfigProperty.HERE_PRIVACY_NOTICE, "");
                    return null;
                }
            }
            this.mAppConfigManager.requestProperty(AppConfigProperty.HERE_PRIVACY_NOTICE);
        }
        return null;
    }

    @Override // com.here.sdk.location.AppConfigListener
    public void onRequestPropertyReady(boolean z, AppConfigProperty appConfigProperty, String str) {
        boolean z2;
        String str2 = LOG_TAG;
        SDKLogger.info(str2, "onRequestPropertyReady: succeed: " + z + " property: " + appConfigProperty + " value: " + str);
        if (appConfigProperty.equals(AppConfigProperty.HERE_PRIVACY_NOTICE)) {
            synchronized (this.mInstanceLock) {
                if (this.mHerePrivacyNoticeConfirmationStatus.isPresent() && this.mHerePrivacyNoticeConfirmationStatus.get() == ConfirmationStatus.PENDING) {
                    if (!z) {
                        str = PROPERTY_VALUE_REQUIRED;
                    }
                    int iHashCode = str.hashCode();
                    if (iHashCode == -393139297) {
                        str.equals(PROPERTY_VALUE_REQUIRED);
                    } else if (iHashCode == 1987456888 && str.equals(PROPERTY_VALUE_EXPECTED)) {
                        synchronized (this.mInstanceLock) {
                            this.mHerePrivacyNoticeConfirmationStatus = Optional.of(ConfirmationStatus.OK);
                        }
                        return;
                    }
                    synchronized (this.mInstanceLock) {
                        this.mHerePrivacyNoticeConfirmationStatus = Optional.of(ConfirmationStatus.NOT_ALLOWED);
                        z2 = this.mIsStarted;
                    }
                    updateStatus(LocationEngineStatus.PRIVACY_NOTICE_UNCONFIRMED, z2);
                    stop();
                    return;
                }
                SDKLogger.info(str2, "onRequestPropertyReady: unexpected confirmation status: " + this.mHerePrivacyNoticeConfirmationStatus);
            }
        }
    }

    @Override // com.here.sdk.location.LocationEngineBase
    public void setCallListenerFromMainThreadEnabled(boolean z) {
        SDKLogger.info(LOG_TAG, "setCallListenerFromMainThreadEnabled: " + z);
        this.mCallListenerFromMainThreadEnabled = z;
        PositioningClient positioningClient = this.mHerePositioningClient;
        if (positioningClient != null) {
            positioningClient.setCallListenerFromMainThreadEnabled(z);
        }
    }

    @Override // com.here.sdk.location.LocationEngineBase
    public Location getLastKnownLocation() {
        android.location.Location lastKnownLocation = this.mHerePositioningClient.getLastKnownLocation();
        if (lastKnownLocation != null) {
            return locationFromAndroidLocation(lastKnownLocation);
        }
        return null;
    }

    @Override // com.here.sdk.location.LocationEngineBase
    public void addLocationListener(LocationListener locationListener) {
        Preconditions.checkArgumentNotNull(locationListener, "listener cannot be null");
        synchronized (this.mInstanceLock) {
            if (!this.mLocationListeners.contains(locationListener)) {
                this.mLocationListeners.add(locationListener);
                SDKLogger.info(LOG_TAG, "addLocationListener: listener added, total: " + this.mLocationListeners.size());
            }
        }
    }

    @Override // com.here.sdk.location.LocationEngineBase
    public void removeLocationListener(LocationListener locationListener) {
        Preconditions.checkArgumentNotNull(locationListener, "listener cannot be null");
        synchronized (this.mInstanceLock) {
            this.mLocationListeners.remove(locationListener);
            SDKLogger.info(LOG_TAG, "removeLocationListener: listener removed, total: " + this.mLocationListeners.size());
        }
    }

    @Override // com.here.sdk.location.LocationEngineBase
    public void addLocationStatusListener(LocationStatusListener locationStatusListener) {
        Preconditions.checkArgumentNotNull(locationStatusListener, "listener cannot be null");
        synchronized (this.mInstanceLock) {
            if (!this.mStatusListeners.contains(locationStatusListener)) {
                this.mStatusListeners.add(locationStatusListener);
            }
        }
    }

    @Override // com.here.sdk.location.LocationEngineBase
    public void removeLocationStatusListener(LocationStatusListener locationStatusListener) {
        Preconditions.checkArgumentNotNull(locationStatusListener, "listener cannot be null");
        synchronized (this.mInstanceLock) {
            this.mStatusListeners.remove(locationStatusListener);
        }
    }

    @Override // com.here.sdk.location.LocationEngineBase
    public void addLocationIssueListener(LocationIssueListener locationIssueListener) {
        Preconditions.checkArgumentNotNull(locationIssueListener, "listener cannot be null");
        synchronized (this.mInstanceLock) {
            if (!this.mIssueListeners.contains(locationIssueListener)) {
                this.mIssueListeners.add(locationIssueListener);
            }
        }
    }

    @Override // com.here.sdk.location.LocationEngineBase
    public void removeLocationIssueListener(LocationIssueListener locationIssueListener) {
        Preconditions.checkArgumentNotNull(locationIssueListener, "listener cannot be null");
        synchronized (this.mInstanceLock) {
            this.mIssueListeners.remove(locationIssueListener);
        }
    }

    @Override // com.here.sdk.location.LocationEngineBase
    public LocationEngineStatus setLastKnownLocationPersistent(boolean z) {
        this.mHerePositioningClient.setLastKnownLocationPersistent(z);
        return LocationEngineStatus.OK;
    }

    synchronized void setHerePositioningClient(PositioningClient positioningClient) {
        Preconditions.checkArgumentNotNull(positioningClient, "Specified client cannot be null");
        this.mHerePositioningClient = positioningClient;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public FeatureChecker.AuthorizationCallback makeAuthorizationListener(final boolean z) {
        return new FeatureChecker.AuthorizationCallback() { // from class: com.here.sdk.location.LocationEngine$$ExternalSyntheticLambda4
            @Override // com.here.sdk.location.FeatureChecker.AuthorizationCallback
            public final void apply(LocationFeature locationFeature, boolean z2, int i) {
                this.f$0.m836xaad8f65d(z, locationFeature, z2, i);
            }
        };
    }

    /* JADX INFO: renamed from: lambda$makeAuthorizationListener$4$com-here-sdk-location-LocationEngine, reason: not valid java name */
    /* synthetic */ void m836xaad8f65d(boolean z, LocationFeature locationFeature, boolean z2, int i) {
        String str = LOG_TAG;
        SDKLogger.info(str, "Authorization for feature " + locationFeature + CertificateUtil.DELIMITER + z2 + ", restart:" + z);
        if (locationFeature == LocationFeature.HD_GNSS_POSITIONING) {
            if (z2) {
                startClient(z);
                updateFeatureStatus(LocationFeature.HD_GNSS_POSITIONING, false);
                return;
            }
            synchronized (this.mInstanceLock) {
                LocationOptions desiredLocationOptions = this.mPositioningClientListener.getDesiredLocationOptions();
                if (desiredLocationOptions == null) {
                    SDKLogger.error(str, "Failed to retrieve desired location options");
                    throw new IllegalStateException();
                }
                updateFeatureStatus(LocationFeature.HD_GNSS_POSITIONING, true);
                desiredLocationOptions.satellitePositioningOptions.hdEnabled = false;
                this.mPositioningClientListener.setDesiredLocationOptions(desiredLocationOptions);
                startClient(z);
                if (i == 2 || i == 3) {
                    addLocationIssue(LocationIssueType.HDGNSS_CONNECTION_NOT_AVAILABLE);
                } else {
                    addLocationIssue(LocationIssueType.FEATURE_NOT_LICENSED);
                }
            }
        }
    }

    private boolean ensurePrivacyNoticeHandled() {
        synchronized (this.mInstanceLock) {
            if (this.mHerePrivacyNoticeConfirmationStatus.isPresent()) {
                ConfirmationStatus confirmationStatus = this.mHerePrivacyNoticeConfirmationStatus.get();
                SDKLogger.info(LOG_TAG, "ensureHerePrivacyNoticeConfirmed: status: " + confirmationStatus);
                if (confirmationStatus == ConfirmationStatus.OK || confirmationStatus == ConfirmationStatus.PENDING) {
                    return true;
                }
            }
            SDKLogger.info(LOG_TAG, "ensureHerePrivacyNoticeConfirmed: privacy notice unconfirmed");
            updateStatus(LocationEngineStatus.PRIVACY_NOTICE_UNCONFIRMED, false);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateLocation(Location location, ArrayList<LocationListener> arrayList) {
        Iterator<LocationListener> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            it2.next().onLocationUpdated(location);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: updateLocationEngineStatus, reason: merged with bridge method [inline-methods] */
    public void m838lambda$updateStatus$0$comheresdklocationLocationEngine(LocationEngineStatus locationEngineStatus, ArrayList<LocationStatusListener> arrayList) {
        for (LocationStatusListener locationStatusListener : arrayList) {
            String str = LOG_TAG;
            SDKLogger.info(str, "updateLocationEngineStatus: " + locationEngineStatus);
            locationStatusListener.onStatusChanged(locationEngineStatus);
            SDKLogger.info(str, "updateLocationEngineStatus complete");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateFeatureNotAvailableStatus(List<LocationFeature> list, ArrayList<LocationStatusListener> arrayList) {
        for (LocationStatusListener locationStatusListener : arrayList) {
            SDKLogger.info(LOG_TAG, "updateFeatureNotAvailableStatus");
            locationStatusListener.onFeaturesNotAvailable(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: updateLocationIssues, reason: merged with bridge method [inline-methods] */
    public void m834lambda$addLocationIssue$2$comheresdklocationLocationEngine(ArrayList<LocationIssueListener> arrayList) {
        ArrayList arrayList2 = new ArrayList();
        synchronized (this.mInstanceLock) {
            arrayList2.addAll(this.mNativeLocationIssues);
            for (LocationIssueType locationIssueType : this.mAddedLocationIssues) {
                if (!arrayList2.contains(locationIssueType)) {
                    arrayList2.add(locationIssueType);
                }
            }
        }
        Iterator<LocationIssueListener> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            it2.next().onLocationIssueChanged(arrayList2);
        }
    }

    private static LocationTechnology getTechnology(android.location.Location location) {
        if (location == null) {
            return null;
        }
        EnumSet<Types.Source> sources = LocationHelper.getSources(location);
        EnumSet<Types.Technology> technologies = LocationHelper.getTechnologies(location);
        boolean z = technologies.contains(Types.Technology.Cell) || technologies.contains(Types.Technology.Cellular) || technologies.contains(Types.Technology.ECell) || technologies.contains(Types.Technology.Country) || technologies.contains(Types.Technology.System) || technologies.contains(Types.Technology.Network) || technologies.contains(Types.Technology.LocationArea) || technologies.contains(Types.Technology.Rnc) || technologies.contains(Types.Technology.ENodeB) || technologies.contains(Types.Technology.TrackingArea);
        if (sources.contains(Types.Source.HDGnss)) {
            if (technologies.contains(Types.Technology.Sensors)) {
                return LocationTechnology.DEAD_RECKONING;
            }
            return LocationTechnology.HD_GNSS;
        }
        if (sources.contains(Types.Source.Hardware)) {
            return LocationTechnology.GNSS;
        }
        if (technologies.contains(Types.Technology.Wlan) && !z) {
            return LocationTechnology.WIFI;
        }
        if (technologies.contains(Types.Technology.Wlan) && location.hasAccuracy() && location.getAccuracy() < WIFI_MIN_ACCURACY) {
            return LocationTechnology.WIFI;
        }
        if (z) {
            return LocationTechnology.CELLULAR;
        }
        return null;
    }

    private synchronized LocationEngineStatus startClient(boolean z) {
        boolean z2;
        synchronized (this.mInstanceLock) {
            z2 = this.mIsStarted;
        }
        if (z) {
            if (!z2) {
                SDKLogger.info(LOG_TAG, "restart: not ready, engine not started");
                updateStatus(LocationEngineStatus.NOT_READY, false);
                return LocationEngineStatus.NOT_READY;
            }
            if (!this.mHerePositioningClient.isReady()) {
                SDKLogger.info(LOG_TAG, "restart: here positioning client still fetching last known location");
                updateStatus(LocationEngineStatus.START_FAILED, false);
                return LocationEngineStatus.START_FAILED;
            }
            SDKLogger.info(LOG_TAG, "restart: engine restarted");
            this.mHerePositioningClient.restart();
            return LocationEngineStatus.OK;
        }
        if (z2) {
            SDKLogger.info(LOG_TAG, "start: engine is already started");
            updateStatus(LocationEngineStatus.ALREADY_STARTED, true);
            return LocationEngineStatus.ALREADY_STARTED;
        }
        boolean zStart = this.mHerePositioningClient.start(this.mPositioningClientListener);
        synchronized (this.mInstanceLock) {
            this.mIsStarted = zStart;
        }
        if (!zStart) {
            SDKLogger.info(LOG_TAG, "start: engine start failed");
            return LocationEngineStatus.START_FAILED;
        }
        SDKLogger.info(LOG_TAG, "start: engine started");
        return LocationEngineStatus.OK;
    }
}
