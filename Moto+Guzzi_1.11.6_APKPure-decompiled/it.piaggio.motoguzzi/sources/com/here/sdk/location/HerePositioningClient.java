package com.here.sdk.location;

import android.content.Context;
import android.location.Location;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import androidx.car.app.hardware.CarHardwareManager;
import androidx.car.app.hardware.common.CarValue;
import androidx.car.app.hardware.common.OnCarDataAvailableListener;
import androidx.car.app.hardware.info.CarHardwareLocation;
import androidx.car.app.hardware.info.Model;
import com.facebook.appevents.AppEventsConstants;
import com.here.posclient.ConsentState;
import com.here.posclient.PositionEstimate;
import com.here.posclient.Status;
import com.here.posclient.auth.AuthData;
import com.here.posclient.ext.AndroidAuto;
import com.here.sdk.core.engine.SDKLogger;
import com.here.sdk.core.engine.SDKNativeEngine;
import com.here.sdk.core.errors.InstantiationErrorException;
import com.here.sdk.core.utilities.Preconditions;
import com.here.services.Api;
import com.here.services.HereLocationApiClient;
import com.here.services.common.PositioningError;
import com.here.services.location.LocationListener;
import com.here.services.location.LocationServices;
import com.here.services.location.OptionsChangedEvent;
import com.here.services.location.hybrid.HybridLocationApi;
import com.here.services.location.util.LocationHelper;
import com.here.services.location.util.OptionsChangeHelper;
import com.here.services.positioning.auth.AuthApi;
import com.here.services.positioning.auth.AuthServices;
import com.here.services.positioning.consent.ConsentApi;
import com.here.services.positioning.consent.ConsentServices;
import com.here.services.util.HereServicesUtil;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.StringTokenizer;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
class HerePositioningClient implements PositioningClient {
    private static final float DEFAULT_AUTO_LOCATION_ACCURACY = 12.0f;
    private static final String LOG_TAG = "HerePositioningClient";
    private final Context mApplicationContext;
    private HandlerThread mCallbackThread;
    private OnCarDataAvailableListener<CarHardwareLocation> mCarHardwareLocationListener;
    private CarHardwareManager mCarHardwareManager;
    private OnCarDataAvailableListener<Model> mCarModelListener;
    private final HereLocationApiClient.ConnectionCallbacks mConnectionCallbacksListener;
    private LocationAccuracy mCurrentLocationAccuracy;
    private LocationOptions mCurrentLocationOptions;
    private FeatureChecker mFeatureChecker;
    private boolean mHasLastKnownLocationBeenInit;
    private HereLocationApiClient mHereLocationApiClient;
    private boolean mIsConnecting;
    private boolean mIsDisconnecting;
    private boolean mIsStopRequested;
    private String mLastKnowLocationFilePath;
    private Location mLastKnownLocation;
    private Handler mLastKnownLocationHandler;
    private long mLastKnownLocationSaveTimeInNanos;
    private HandlerThread mLastKnownLocationThread;
    private final LocationListener mLocationListener;
    private boolean mLocationServicesEnabled;
    private ConnectivityManager.NetworkCallback mNetworkCallback;
    private NetworkHolder mNetworkHolder;
    private boolean mOfflineMode;
    private PositioningClientListener mPositioningClientListener;
    private final long MIN_LAST_KNOWN_LOCATION_SAVE_INTERVAL = TimeUnit.SECONDS.toNanos(58);
    private ConsentState mConsentState = ConsentState.Unknown;
    private final HereLocationApiClient.Options mGlobalOptions = new HereLocationApiClient.Options();
    private final HybridLocationApi.Options mHybridPositioningOptions = new HybridLocationApi.Options();
    private boolean mCallListenerFromMainThreadEnabled = true;
    private boolean mSaveLastKnownLocationPersistently = true;
    private Optional<Boolean> mIsHerePrivacyNoticeConfirmed = Optional.empty();
    private final Executor mCarLocationExecutor = new Executor() { // from class: com.here.sdk.location.HerePositioningClient$$ExternalSyntheticLambda3
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            runnable.run();
        }
    };
    private LocationProvider mLocationProvider = new LocationProvider() { // from class: com.here.sdk.location.HerePositioningClient.1
        @Override // com.here.sdk.location.LocationProvider
        public boolean startLocationUpdates(LocationOptions locationOptions) {
            HerePositioningClient.sdkCheckThat(HerePositioningClient.this.isConnected(), "Client must be non-null and connected");
            if (!HerePositioningClient.this.mCallListenerFromMainThreadEnabled && HerePositioningClient.this.mCallbackThread == null) {
                HerePositioningClient.this.mCallbackThread = new HandlerThread("HerePositioningCallbackHandler");
                HerePositioningClient.this.mCallbackThread.start();
            }
            HerePositioningClient.this.lazyInitLastKnownLocationHandler();
            HerePositioningClient.this.initPositioningOptions(locationOptions);
            boolean zStartLocationUpdates = getHybridLocationProvider().startLocationUpdates(HerePositioningClient.this.mHereLocationApiClient, HerePositioningClient.this.mHybridPositioningOptions, HerePositioningClient.this.mLocationListener, HerePositioningClient.this.mCallbackThread != null ? HerePositioningClient.this.mCallbackThread.getLooper() : null);
            SDKLogger.info(HerePositioningClient.LOG_TAG, "startLocationUpdates: successfully started: " + zStartLocationUpdates);
            return zStartLocationUpdates;
        }

        @Override // com.here.sdk.location.LocationProvider
        public void stopLocationUpdates() {
            getHybridLocationProvider().stopLocationUpdates(HerePositioningClient.this.mHereLocationApiClient, HerePositioningClient.this.mLocationListener);
            if (HerePositioningClient.this.mCallbackThread != null) {
                HerePositioningClient.this.mCallbackThread.quit();
                HerePositioningClient.this.mCallbackThread = null;
            }
            if (HerePositioningClient.this.mLastKnownLocationHandler != null) {
                HerePositioningClient.this.mLastKnownLocationHandler.removeCallbacksAndMessages(null);
                HerePositioningClient.this.mLastKnownLocationHandler = null;
            }
            if (HerePositioningClient.this.mLastKnownLocationThread != null) {
                HerePositioningClient.this.mLastKnownLocationThread.quit();
                HerePositioningClient.this.mLastKnownLocationThread = null;
            }
        }

        @Override // com.here.sdk.location.LocationProvider
        public HybridLocationApi getHybridLocationProvider() {
            return LocationServices.HybridLocationProvider;
        }

        @Override // com.here.sdk.location.LocationProvider
        public Location getLastKnownLocation() {
            return getHybridLocationProvider().getLastLocation(HerePositioningClient.this.mHereLocationApiClient);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isSet(int i, int i2) {
        return (i & i2) == i2;
    }

    @Override // com.here.sdk.location.PositioningClientAndroid
    public boolean isReady() {
        return true;
    }

    static void sdkCheckThat(boolean z, String str) {
        if (!z) {
            throw new RuntimeException(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class LocationListenerImpl implements LocationListener {
        private LocationListenerImpl() {
        }

        @Override // com.here.services.location.LocationListener
        public void onLocationChanged(final Location location) {
            if (HerePositioningClient.this.mSaveLastKnownLocationPersistently && HerePositioningClient.this.mLastKnownLocationHandler != null) {
                long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                if (HerePositioningClient.this.mLastKnownLocationSaveTimeInNanos == 0 || jElapsedRealtimeNanos > HerePositioningClient.this.mLastKnownLocationSaveTimeInNanos + HerePositioningClient.this.MIN_LAST_KNOWN_LOCATION_SAVE_INTERVAL) {
                    HerePositioningClient.this.mLastKnownLocationSaveTimeInNanos = jElapsedRealtimeNanos;
                    HerePositioningClient.this.mLastKnownLocationHandler.post(new Runnable() { // from class: com.here.sdk.location.HerePositioningClient$LocationListenerImpl$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m833xb1515062(location);
                        }
                    });
                }
            }
            HerePositioningClient.this.mHasLastKnownLocationBeenInit = true;
            HerePositioningClient.this.mLastKnownLocation = location;
            PositioningClientListener positioningClientListener = HerePositioningClient.this.mPositioningClientListener;
            if (positioningClientListener != null) {
                positioningClientListener.onLocationChanged(location);
            }
        }

        /* JADX INFO: renamed from: lambda$onLocationChanged$0$com-here-sdk-location-HerePositioningClient$LocationListenerImpl, reason: not valid java name */
        /* synthetic */ void m833xb1515062(Location location) {
            HerePositioningClient herePositioningClient = HerePositioningClient.this;
            herePositioningClient.saveLastKnownLocation(herePositioningClient.mLastKnowLocationFilePath, location);
        }

        @Override // com.here.services.location.LocationListener
        public void onLocationRequestFailed(PositioningError positioningError) {
            SDKLogger.info(HerePositioningClient.LOG_TAG, "onLocationRequestFailed: " + positioningError);
            PositioningClientListener positioningClientListener = HerePositioningClient.this.mPositioningClientListener;
            if (positioningClientListener != null) {
                positioningClientListener.onLocationRequestFailed();
                ArrayList arrayList = new ArrayList();
                if (positioningError.posClientStatus == Status.NotFoundError.toInt()) {
                    arrayList.add(LocationIssueType.POSITION_NOT_FOUND);
                }
                if (HerePositioningClient.isSet(positioningError.errorDetails, 1)) {
                    arrayList.add(LocationIssueType.POSITION_WLAN_SCAN_ERROR);
                }
                if (HerePositioningClient.isSet(positioningError.errorDetails, 2)) {
                    arrayList.add(LocationIssueType.POSITION_NO_WLAN_MEASUREMENTS);
                }
                if (HerePositioningClient.isSet(positioningError.errorDetails, 4)) {
                    arrayList.add(LocationIssueType.POSITION_CELL_SCAN_ERROR);
                }
                if (HerePositioningClient.isSet(positioningError.errorDetails, 8)) {
                    arrayList.add(LocationIssueType.POSITION_NO_CELL_MEASUREMENTS);
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                positioningClientListener.onPositioningIssueChanged(arrayList);
            }
        }

        @Override // com.here.services.location.LocationListener
        public void onLocationInfoChanged(PositioningError positioningError) {
            PositioningClientListener positioningClientListener = HerePositioningClient.this.mPositioningClientListener;
            if (positioningClientListener != null) {
                ArrayList arrayList = new ArrayList();
                if (HerePositioningClient.isSet(positioningError.errorDetails, 512)) {
                    arrayList.add(LocationIssueType.HDGNSS_DEVICE_NOT_SUPPORTED);
                }
                if (HerePositioningClient.isSet(positioningError.errorDetails, 1024)) {
                    arrayList.add(LocationIssueType.HDGNSS_OS_VERSION_NOT_SUPPORTED);
                }
                if (HerePositioningClient.isSet(positioningError.errorDetails, 2048)) {
                    arrayList.add(LocationIssueType.HDGNSS_CONNECTION_NOT_AVAILABLE);
                }
                if (HerePositioningClient.isSet(positioningError.errorDetails, 4096)) {
                    arrayList.add(LocationIssueType.HDGNSS_DEGRADED_MEASUREMENT_QUALITY);
                }
                if (HerePositioningClient.isSet(positioningError.errorDetails, 32768)) {
                    arrayList.add(LocationIssueType.HDGNSS_INSUFFICIENT_MEASUREMENT_QUALITY);
                }
                if (HerePositioningClient.isSet(positioningError.errorDetails, 65536)) {
                    arrayList.add(LocationIssueType.SENSOR_POSITIONING_NOT_AVAILABLE);
                }
                if (HerePositioningClient.isSet(positioningError.errorDetails, 262144)) {
                    arrayList.add(LocationIssueType.HDGNSS_POS_EXTRAPOLATED);
                }
                positioningClientListener.onLocationIssueChanged(arrayList);
            }
        }

        @Override // com.here.services.location.LocationListener
        public void onOptionsChanged(OptionsChangedEvent optionsChangedEvent) {
            SDKLogger.info(HerePositioningClient.LOG_TAG, "onOptionsChanged, requestedSources: " + optionsChangedEvent.getRequestedSources());
            SDKLogger.info(HerePositioningClient.LOG_TAG, "onOptionsChanged, disabledSources: " + optionsChangedEvent.getDisabledSources());
            SDKLogger.info(HerePositioningClient.LOG_TAG, "onOptionsChanged, requestedTechnologies: " + optionsChangedEvent.getRequestedTechnologies());
            SDKLogger.info(HerePositioningClient.LOG_TAG, "onOptionsChanged, disabledTechnologies: " + optionsChangedEvent.getDisabledTechnologies());
            boolean z = HerePositioningClient.this.mLocationServicesEnabled;
            HerePositioningClient herePositioningClient = HerePositioningClient.this;
            herePositioningClient.mLocationServicesEnabled = herePositioningClient.isLocationServicesEnabled();
            SDKLogger.info(HerePositioningClient.LOG_TAG, "onOptionsChanged, location services enabled: " + HerePositioningClient.this.mLocationServicesEnabled + " (was: " + z + Constants.CLOSER);
            final PositioningClientListener positioningClientListener = HerePositioningClient.this.mPositioningClientListener;
            OptionsChangeHelper.onOptionsChanged(HerePositioningClient.this.mApplicationContext, new OptionsChangeHelper.Callbacks() { // from class: com.here.sdk.location.HerePositioningClient.LocationListenerImpl.1
                @Override // com.here.services.location.util.OptionsChangeHelper.Callbacks
                public void onNetworkLocationDisabled() {
                    SDKLogger.info(HerePositioningClient.LOG_TAG, "onNetworkLocationDisabled");
                    PositioningClientListener positioningClientListener2 = positioningClientListener;
                    if (positioningClientListener2 != null) {
                        positioningClientListener2.onOptionsChanged(PositioningClientListener.deviceSetting.NWLOCATION, false);
                    }
                }

                @Override // com.here.services.location.util.OptionsChangeHelper.Callbacks
                public void onAirplaneModeEnabled() {
                    SDKLogger.info(HerePositioningClient.LOG_TAG, "onAirplaneModeEnabled");
                    PositioningClientListener positioningClientListener2 = positioningClientListener;
                    if (positioningClientListener2 != null) {
                        positioningClientListener2.onOptionsChanged(PositioningClientListener.deviceSetting.AIRPLANEMODE, true);
                    }
                }

                @Override // com.here.services.location.util.OptionsChangeHelper.Callbacks
                public void onBluetoothLEDisabled() {
                    SDKLogger.info(HerePositioningClient.LOG_TAG, "onBluetoothLEDisabled");
                }

                @Override // com.here.services.location.util.OptionsChangeHelper.Callbacks
                public void onCellDisabled() {
                    SDKLogger.info(HerePositioningClient.LOG_TAG, "onCellDisabled");
                    PositioningClientListener positioningClientListener2 = positioningClientListener;
                    if (positioningClientListener2 != null) {
                        positioningClientListener2.onOptionsChanged(PositioningClientListener.deviceSetting.CELL, false);
                    }
                }

                @Override // com.here.services.location.util.OptionsChangeHelper.Callbacks
                public void onGnssLocationDisabled() {
                    SDKLogger.info(HerePositioningClient.LOG_TAG, "onGnssLocationDisabled");
                    PositioningClientListener positioningClientListener2 = positioningClientListener;
                    if (positioningClientListener2 != null) {
                        positioningClientListener2.onOptionsChanged(PositioningClientListener.deviceSetting.GNSS, false);
                    }
                }

                @Override // com.here.services.location.util.OptionsChangeHelper.Callbacks
                public void onWifiScansDisabled() {
                    SDKLogger.info(HerePositioningClient.LOG_TAG, "onWifiScansDisabled");
                    PositioningClientListener positioningClientListener2 = positioningClientListener;
                    if (positioningClientListener2 != null) {
                        positioningClientListener2.onOptionsChanged(PositioningClientListener.deviceSetting.WIFI, false);
                    }
                }
            }, optionsChangedEvent);
            if (z == HerePositioningClient.this.mLocationServicesEnabled || positioningClientListener == null) {
                return;
            }
            positioningClientListener.onLocationServicesStateChanged(HerePositioningClient.this.mLocationServicesEnabled);
        }

        @Override // com.here.services.location.LocationListener
        public void onOptionsRestored() {
            boolean z = HerePositioningClient.this.mLocationServicesEnabled;
            HerePositioningClient herePositioningClient = HerePositioningClient.this;
            herePositioningClient.mLocationServicesEnabled = herePositioningClient.isLocationServicesEnabled();
            SDKLogger.info(HerePositioningClient.LOG_TAG, "onOptionsRestored, location services enabled: " + HerePositioningClient.this.mLocationServicesEnabled + " (was: " + z + Constants.CLOSER);
            PositioningClientListener positioningClientListener = HerePositioningClient.this.mPositioningClientListener;
            if (z == HerePositioningClient.this.mLocationServicesEnabled || positioningClientListener == null) {
                return;
            }
            positioningClientListener.onLocationServicesStateChanged(HerePositioningClient.this.mLocationServicesEnabled);
        }
    }

    private static class LocationSerializer {
        private final String FORMAT_VALUE_SEPARATOR;
        private final String FORMAT_VERSION;
        private String mSerializeString;
        StringTokenizer mTokenizer;

        public LocationSerializer() {
            this.FORMAT_VERSION = AppEventsConstants.EVENT_PARAM_VALUE_YES;
            this.FORMAT_VALUE_SEPARATOR = ",";
            this.mSerializeString = AppEventsConstants.EVENT_PARAM_VALUE_YES;
            addValueSeparator();
        }

        public LocationSerializer(String str) {
            this.FORMAT_VERSION = AppEventsConstants.EVENT_PARAM_VALUE_YES;
            this.FORMAT_VALUE_SEPARATOR = ",";
            this.mSerializeString = str;
            this.mTokenizer = new StringTokenizer(this.mSerializeString, ",");
        }

        public LocationSerializer addValue(double d) {
            this.mSerializeString += d;
            addValueSeparator();
            return this;
        }

        public LocationSerializer addValue(long j) {
            this.mSerializeString += j;
            addValueSeparator();
            return this;
        }

        public LocationSerializer addValue(boolean z) {
            this.mSerializeString += z;
            addValueSeparator();
            return this;
        }

        public String getString() {
            return this.mSerializeString;
        }

        private void addValueSeparator() {
            this.mSerializeString += ",";
        }

        public boolean formatVersionIsSupported() throws NoSuchElementException {
            return this.mTokenizer.nextToken().equals(AppEventsConstants.EVENT_PARAM_VALUE_YES);
        }

        public double getNextValueAsDouble() throws NoSuchElementException {
            return Double.parseDouble(this.mTokenizer.nextToken());
        }

        public long getNextValueAsLong() throws NoSuchElementException {
            return Long.parseLong(this.mTokenizer.nextToken());
        }

        public boolean getNextValueAsBoolean() throws NoSuchElementException {
            return Boolean.parseBoolean(this.mTokenizer.nextToken());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveLastKnownLocation(String str, Location location) {
        long j;
        long j2;
        if (location == null || str == null) {
            return;
        }
        SDKLogger.info(LOG_TAG, "Saving last known location");
        LocationSerializer locationSerializerAddValue = new LocationSerializer().addValue(location.getLatitude()).addValue(location.getLongitude()).addValue(location.getTime());
        locationSerializerAddValue.addValue(location.hasAltitude());
        if (location.hasAltitude()) {
            locationSerializerAddValue.addValue(location.getAltitude());
        }
        locationSerializerAddValue.addValue(location.hasBearing());
        if (location.hasBearing()) {
            locationSerializerAddValue.addValue(location.getBearing());
        }
        locationSerializerAddValue.addValue(location.hasSpeed());
        if (location.hasSpeed()) {
            locationSerializerAddValue.addValue(location.getSpeed());
        }
        locationSerializerAddValue.addValue(location.hasAccuracy());
        if (location.hasAccuracy()) {
            locationSerializerAddValue.addValue(location.getAccuracy());
        }
        locationSerializerAddValue.addValue(location.hasVerticalAccuracy());
        if (location.hasVerticalAccuracy()) {
            locationSerializerAddValue.addValue(location.getVerticalAccuracyMeters());
        }
        locationSerializerAddValue.addValue(location.hasBearingAccuracy());
        if (location.hasBearingAccuracy()) {
            locationSerializerAddValue.addValue(location.getBearingAccuracyDegrees());
        }
        locationSerializerAddValue.addValue(location.hasSpeedAccuracy());
        if (location.hasSpeedAccuracy()) {
            locationSerializerAddValue.addValue(location.getSpeedAccuracyMetersPerSecond());
        }
        Bundle extras = location.getExtras();
        if (extras != null) {
            j = extras.getLong(PositionEstimate.KEY_SOURCE);
            j2 = extras.getLong(PositionEstimate.KEY_TECHNOLOGY);
        } else {
            j = 0;
            j2 = 0;
        }
        locationSerializerAddValue.addValue(j);
        locationSerializerAddValue.addValue(j2);
        Long gnssTime = LocationHelper.getGnssTime(location);
        if (gnssTime != null) {
            locationSerializerAddValue.addValue(true);
            locationSerializerAddValue.addValue(gnssTime.longValue());
        } else {
            locationSerializerAddValue.addValue(false);
        }
        LocationEncryptFile.writeLocation(str, locationSerializerAddValue.getString());
    }

    private Location readLastKnownLocation() {
        SDKLogger.info(LOG_TAG, "Reading last known location");
        String str = this.mLastKnowLocationFilePath;
        Location location = null;
        String location2 = str != null ? LocationEncryptFile.readLocation(str) : null;
        if (location2 != null) {
            LocationSerializer locationSerializer = new LocationSerializer(location2);
            try {
                if (locationSerializer.formatVersionIsSupported()) {
                    Location location3 = new Location("network");
                    try {
                        location3.setLatitude(locationSerializer.getNextValueAsDouble());
                        location3.setLongitude(locationSerializer.getNextValueAsDouble());
                        location3.setTime(locationSerializer.getNextValueAsLong());
                        if (locationSerializer.getNextValueAsBoolean()) {
                            location3.setAltitude(locationSerializer.getNextValueAsDouble());
                        }
                        if (locationSerializer.getNextValueAsBoolean()) {
                            location3.setBearing((float) locationSerializer.getNextValueAsDouble());
                        }
                        if (locationSerializer.getNextValueAsBoolean()) {
                            location3.setSpeed((float) locationSerializer.getNextValueAsDouble());
                        }
                        if (locationSerializer.getNextValueAsBoolean()) {
                            location3.setAccuracy((float) locationSerializer.getNextValueAsDouble());
                        }
                        if (locationSerializer.getNextValueAsBoolean()) {
                            location3.setVerticalAccuracyMeters((float) locationSerializer.getNextValueAsDouble());
                        }
                        if (locationSerializer.getNextValueAsBoolean()) {
                            location3.setBearingAccuracyDegrees((float) locationSerializer.getNextValueAsDouble());
                        }
                        if (locationSerializer.getNextValueAsBoolean()) {
                            location3.setSpeedAccuracyMetersPerSecond((float) locationSerializer.getNextValueAsDouble());
                        }
                        Bundle bundle = new Bundle();
                        bundle.putLong(PositionEstimate.KEY_SOURCE, locationSerializer.getNextValueAsLong());
                        bundle.putLong(PositionEstimate.KEY_TECHNOLOGY, locationSerializer.getNextValueAsLong());
                        if (locationSerializer.getNextValueAsBoolean()) {
                            bundle.putLong(PositionEstimate.KEY_GNSS_TIME, locationSerializer.getNextValueAsLong());
                        }
                        location3.setExtras(bundle);
                        return location3;
                    } catch (NoSuchElementException unused) {
                        location = location3;
                        SDKLogger.info(LOG_TAG, "Failed to find LocationSerializeString value");
                        return location;
                    }
                }
            } catch (NoSuchElementException unused2) {
            }
        }
        return location;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: deleteLastKnownLocation, reason: merged with bridge method [inline-methods] */
    public void m831x7440719e() {
        if (this.mLastKnowLocationFilePath != null) {
            SDKLogger.info(LOG_TAG, "Deleting last known location file from " + this.mLastKnowLocationFilePath);
            LocationEncryptFile.deleteLocation(this.mLastKnowLocationFilePath);
        }
    }

    private final class ConnectionCallbacksListener implements HereLocationApiClient.ConnectionCallbacks {
        private ConnectionCallbacksListener() {
        }

        @Override // com.here.services.HereLocationApiClient.ConnectionCallbacks
        public void onConnected() {
            SDKLogger.info(HerePositioningClient.LOG_TAG, "onConnected - service version: " + HerePositioningClient.this.mHereLocationApiClient.getServiceVersion());
            HerePositioningClient.this.mIsConnecting = false;
            PositioningClientListener positioningClientListener = HerePositioningClient.this.mPositioningClientListener;
            if (HerePositioningClient.this.mIsStopRequested || positioningClientListener == null) {
                if (positioningClientListener != null) {
                    HerePositioningClient.this.mIsStopRequested = false;
                    SDKLogger.info(HerePositioningClient.LOG_TAG, "onConnected - mIsStopRequested is true!");
                } else {
                    SDKLogger.info(HerePositioningClient.LOG_TAG, "onConnected - PositioningClientListener is null, disconnecting");
                }
                HerePositioningClient.this.disconnect();
            } else if (!HerePositioningClient.this.mLocationProvider.startLocationUpdates((LocationOptions) Preconditions.checkNotNull(positioningClientListener.getDesiredLocationOptions()))) {
                positioningClientListener.onClientFailedToStart(LocationEngineStatus.START_FAILED);
                HerePositioningClient.this.disconnect();
            } else {
                HerePositioningClient.this.mCurrentLocationAccuracy = positioningClientListener.getDesiredLocationAccuracy();
                HerePositioningClient.this.mCurrentLocationOptions = positioningClientListener.getDesiredLocationOptions();
                if (HerePositioningClient.this.mOfflineMode) {
                    HerePositioningClient.this.handleSetOfflineModeConnected(true);
                }
                HerePositioningClient.this.subscribeForAuthenticationRequests();
                HerePositioningClient.this.addCarHardwareLocationListeners();
                positioningClientListener.onClientSuccessfullyStarted();
            }
            if (HerePositioningClient.this.mIsHerePrivacyNoticeConfirmed.isPresent()) {
                HerePositioningClient.this.handleCollectionStateUpdated();
            }
        }

        @Override // com.here.services.HereLocationApiClient.ConnectionCallbacks
        public void onConnectionFailed(HereLocationApiClient.Reason reason) {
            LocationEngineStatus locationEngineStatus;
            SDKLogger.info(HerePositioningClient.LOG_TAG, "onConnectionFailed - " + reason.toString());
            int i = AnonymousClass3.$SwitchMap$com$here$services$HereLocationApiClient$Reason[reason.ordinal()];
            if (i == 1) {
                locationEngineStatus = LocationEngineStatus.MISSING_PERMISSIONS;
            } else if (i == 2) {
                locationEngineStatus = LocationEngineStatus.NOT_ALLOWED;
            } else {
                locationEngineStatus = LocationEngineStatus.START_FAILED;
            }
            PositioningClientListener positioningClientListener = HerePositioningClient.this.mPositioningClientListener;
            if (positioningClientListener != null) {
                positioningClientListener.onClientFailedToStart(locationEngineStatus);
            }
            cleanup();
        }

        @Override // com.here.services.HereLocationApiClient.ConnectionCallbacks
        public void onDisconnected() {
            SDKLogger.info(HerePositioningClient.LOG_TAG, "onDisconnected");
            PositioningClientListener positioningClientListener = HerePositioningClient.this.mPositioningClientListener;
            if (positioningClientListener != null) {
                positioningClientListener.onClientDisconnected();
            }
            cleanup();
        }

        @Override // com.here.services.HereLocationApiClient.ConnectionCallbacks
        public void onInitializationFailed(Api<? extends Api.Options> api) {
            SDKLogger.info(HerePositioningClient.LOG_TAG, "onInitializationFailed. API token that failed: " + api.toString());
            PositioningClientListener positioningClientListener = HerePositioningClient.this.mPositioningClientListener;
            if (positioningClientListener != null) {
                positioningClientListener.onClientFailedToStart(LocationEngineStatus.START_FAILED);
            }
            cleanup();
        }

        private void cleanup() {
            HerePositioningClient.this.mPositioningClientListener = null;
            HerePositioningClient.this.mIsConnecting = false;
            HerePositioningClient.this.disconnect();
        }
    }

    /* JADX INFO: renamed from: com.here.sdk.location.HerePositioningClient$3, reason: invalid class name */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$com$here$services$HereLocationApiClient$Reason;

        static {
            int[] iArr = new int[HereLocationApiClient.Reason.values().length];
            $SwitchMap$com$here$services$HereLocationApiClient$Reason = iArr;
            try {
                iArr[HereLocationApiClient.Reason.MissingPermissions.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$here$services$HereLocationApiClient$Reason[HereLocationApiClient.Reason.ServiceUsageForbidden.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    static HerePositioningClient fromSdkNativeEngine(SDKNativeEngine sDKNativeEngine) throws InstantiationErrorException {
        return (HerePositioningClient) PositioningClientAndroid.fromSdkNativeEngine(sDKNativeEngine, new PositioningClientAndroid.PositionClientFactory() { // from class: com.here.sdk.location.HerePositioningClient$$ExternalSyntheticLambda5
            @Override // com.here.sdk.location.PositioningClientAndroid.PositionClientFactory
            public final PositioningClientAndroid apply(Context context, FeatureChecker featureChecker, NetworkHolder networkHolder, String str) {
                return HerePositioningClient.lambda$fromSdkNativeEngine$1(context, featureChecker, networkHolder, str);
            }
        });
    }

    static /* synthetic */ PositioningClientAndroid lambda$fromSdkNativeEngine$1(Context context, FeatureChecker featureChecker, NetworkHolder networkHolder, String str) {
        return new HerePositioningClient(context, featureChecker, networkHolder, str);
    }

    private HerePositioningClient(Context context, FeatureChecker featureChecker, NetworkHolder networkHolder, String str) {
        this.mConnectionCallbacksListener = new ConnectionCallbacksListener();
        this.mLocationListener = new LocationListenerImpl();
        this.mApplicationContext = context;
        this.mFeatureChecker = featureChecker;
        this.mNetworkHolder = networkHolder;
        this.mLastKnowLocationFilePath = str + "/lkl.enc";
    }

    @Override // com.here.sdk.location.PositioningClientAndroid
    public FeatureChecker getFeatureChecker() {
        return (FeatureChecker) Preconditions.checkNotNull(this.mFeatureChecker);
    }

    @Override // com.here.sdk.location.PositioningClientAndroid
    public void setHerePrivacyNoticeConfirmed(boolean z) {
        SDKLogger.info(LOG_TAG, "setHerePrivacyNoticeConfirmed: Confirmed: " + z);
        this.mIsHerePrivacyNoticeConfirmed = Optional.of(Boolean.valueOf(z));
        ConsentState consentState = this.mConsentState;
        if (z) {
            this.mConsentState = ConsentState.Granted;
        } else {
            this.mConsentState = ConsentState.Denied;
        }
        if (consentState != this.mConsentState) {
            handleCollectionStateUpdated();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isLocationServicesEnabled() {
        return HereServicesUtil.isGpsLocationEnabled(this.mApplicationContext) || HereServicesUtil.isNetworkLocationEnabled(this.mApplicationContext);
    }

    @Override // com.here.sdk.location.PositioningClient
    public synchronized boolean start(PositioningClientListener positioningClientListener) {
        String str = LOG_TAG;
        SDKLogger.info(str, "start");
        boolean zIsLocationServicesEnabled = isLocationServicesEnabled();
        this.mLocationServicesEnabled = zIsLocationServicesEnabled;
        if (!zIsLocationServicesEnabled) {
            positioningClientListener.onClientFailedToStart(LocationEngineStatus.LOCATION_SERVICES_DISABLED);
            return false;
        }
        boolean zIsConnected = isConnected();
        if (!zIsConnected && !isConnecting()) {
            this.mPositioningClientListener = positioningClientListener;
            if (this.mHereLocationApiClient == null) {
                SDKLogger.info(str, "start: mHereLocationApiClient is null, initializing client");
                initializeClient(new AuthData());
            }
            this.mNetworkCallback = new ConnectivityManager.NetworkCallback() { // from class: com.here.sdk.location.HerePositioningClient.2
                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onAvailable(Network network) {
                    PositioningClientListener positioningClientListener2 = HerePositioningClient.this.mPositioningClientListener;
                    if (positioningClientListener2 != null) {
                        positioningClientListener2.onOptionsChanged(PositioningClientListener.deviceSetting.DATACONNECTION, true);
                    }
                }

                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onLost(Network network) {
                    PositioningClientListener positioningClientListener2 = HerePositioningClient.this.mPositioningClientListener;
                    if (positioningClientListener2 != null) {
                        positioningClientListener2.onOptionsChanged(PositioningClientListener.deviceSetting.DATACONNECTION, false);
                    }
                }
            };
            ((ConnectivityManager) this.mApplicationContext.getSystemService("connectivity")).registerNetworkCallback(new NetworkRequest.Builder().build(), this.mNetworkCallback);
            connect();
            return true;
        }
        if (zIsConnected && positioningClientListener != this.mPositioningClientListener) {
            SDKLogger.info(str, "start: stale client, reconfiguring");
            this.mPositioningClientListener = positioningClientListener;
            restart();
        } else {
            positioningClientListener.onClientFailedToStart(LocationEngineStatus.ALREADY_STARTED);
        }
        return true;
    }

    @Override // com.here.sdk.location.PositioningClient
    public synchronized void restart() {
        String str = LOG_TAG;
        SDKLogger.info(str, "restart");
        PositioningClientListener positioningClientListener = this.mPositioningClientListener;
        if (positioningClientListener == null) {
            SDKLogger.info(str, "restart: PositioningClientListener is null");
            return;
        }
        if (isConnecting()) {
            SDKLogger.info(str, "Already connecting, options will be taken in use when connection completes");
        } else {
            if (!isConnected()) {
                SDKLogger.info(str, "Not connected, restart() ignored.");
                return;
            }
            removeCarHardwareLocationListeners();
            addCarHardwareLocationListeners();
            this.mLocationProvider.startLocationUpdates((LocationOptions) Preconditions.checkNotNull(positioningClientListener.getDesiredLocationOptions()));
        }
    }

    @Override // com.here.sdk.location.PositioningClient
    public synchronized void stop() {
        Location location;
        if (this.mIsConnecting) {
            this.mIsStopRequested = true;
        } else {
            if (isConnected()) {
                stopLocationUpdates();
            }
            disconnect();
        }
        if (this.mNetworkCallback != null) {
            ((ConnectivityManager) this.mApplicationContext.getSystemService("connectivity")).unregisterNetworkCallback(this.mNetworkCallback);
            this.mNetworkCallback = null;
        }
        if (this.mSaveLastKnownLocationPersistently && (location = this.mLastKnownLocation) != null) {
            saveLastKnownLocation(this.mLastKnowLocationFilePath, location);
            this.mLastKnownLocationSaveTimeInNanos = SystemClock.elapsedRealtimeNanos();
        }
    }

    @Override // com.here.sdk.location.PositioningClientAndroid
    public synchronized void setOfflineMode(boolean z) {
        String str = LOG_TAG;
        SDKLogger.info(str, "setOfflineMode: " + z);
        if (z == this.mOfflineMode) {
            SDKLogger.info(str, "setOfflineMode: requested mode already set, ignored");
            return;
        }
        this.mOfflineMode = z;
        if (isConnected()) {
            handleSetOfflineModeConnected(this.mOfflineMode);
        }
    }

    @Override // com.here.sdk.location.PositioningClientAndroid
    public LocationAccuracy getLocationAccuracy() {
        return this.mCurrentLocationAccuracy;
    }

    @Override // com.here.sdk.location.PositioningClientAndroid
    public LocationOptions getLocationOptions() {
        return this.mCurrentLocationOptions;
    }

    @Override // com.here.sdk.location.PositioningClient
    public Location getLastKnownLocation() {
        if (this.mSaveLastKnownLocationPersistently && !this.mHasLastKnownLocationBeenInit) {
            this.mHasLastKnownLocationBeenInit = true;
            this.mLastKnownLocation = readLastKnownLocation();
        }
        return this.mLastKnownLocation;
    }

    @Override // com.here.sdk.location.PositioningClientAndroid
    public void setCallListenerFromMainThreadEnabled(boolean z) {
        SDKLogger.info(LOG_TAG, "setCallListenerFromMainThreadEnabled: " + z);
        this.mCallListenerFromMainThreadEnabled = z;
    }

    @Override // com.here.sdk.location.PositioningClient
    public void setLastKnownLocationPersistent(boolean z) {
        if (this.mSaveLastKnownLocationPersistently != z) {
            SDKLogger.info(LOG_TAG, "setLastKnownLocationPersistent: " + z);
            this.mSaveLastKnownLocationPersistently = z;
            if (z) {
                return;
            }
            lazyInitLastKnownLocationHandler();
            this.mLastKnownLocationHandler.post(new Runnable() { // from class: com.here.sdk.location.HerePositioningClient$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m831x7440719e();
                }
            });
        }
    }

    @Override // com.here.sdk.location.PositioningClient, com.here.sdk.location.PositioningClientAndroid
    public void enableVehicleSensors(CarHardwareManager carHardwareManager) {
        removeCarHardwareLocationListeners();
        this.mCarHardwareManager = carHardwareManager;
        if (carHardwareManager != null && this.mCarHardwareManager.getCarInfo() != null) {
            if (this.mCarModelListener == null) {
                this.mCarModelListener = new OnCarDataAvailableListener() { // from class: com.here.sdk.location.HerePositioningClient$$ExternalSyntheticLambda1
                    public final void onCarDataAvailable(Object obj) {
                        Model model = (Model) obj;
                        SDKLogger.info(HerePositioningClient.LOG_TAG, "Car info: manufacturer: " + ((String) model.getManufacturer().getValue()) + " model: " + ((String) model.getName().getValue()) + " year: " + model.getYear().getValue());
                    }
                };
            }
            this.mCarHardwareManager.getCarInfo().fetchModel(this.mCarLocationExecutor, this.mCarModelListener);
        }
        addCarHardwareLocationListeners();
    }

    @Override // com.here.sdk.location.PositioningClient, com.here.sdk.location.PositioningClientAndroid
    public void disableVehicleSensors() {
        removeCarHardwareLocationListeners();
        this.mCarHardwareManager = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initPositioningOptions(LocationOptions locationOptions) {
        this.mHybridPositioningOptions.setSmallestInterval(locationOptions.notificationOptions.smallestIntervalMilliseconds);
        this.mHybridPositioningOptions.setDesiredInterval(locationOptions.notificationOptions.desiredIntervalMilliseconds);
        this.mHybridPositioningOptions.setIgnoreAllDisabledFreeTechnologies(true);
        HybridLocationApi.GnssOptions gnssOptions = new HybridLocationApi.GnssOptions();
        HybridLocationApi.NetworkLocationOptions networkLocationOptions = new HybridLocationApi.NetworkLocationOptions();
        HybridLocationApi.SensorOptions sensorOptions = new HybridLocationApi.SensorOptions();
        gnssOptions.setEnabled(locationOptions.satellitePositioningOptions.enabled);
        gnssOptions.setHDGnssEnabled(locationOptions.satellitePositioningOptions.hdEnabled);
        networkLocationOptions.setWifiEnabled(locationOptions.wifiPositioningOptions.enabled);
        networkLocationOptions.setCellEnabled(locationOptions.cellularPositioningOptions.enabled);
        sensorOptions.setEnabled(locationOptions.sensorOptions.enabled);
        this.mHybridPositioningOptions.setNetworkLocationOptions(networkLocationOptions);
        this.mHybridPositioningOptions.setGnnsOptions(gnssOptions);
        this.mHybridPositioningOptions.setSensorOptions(sensorOptions);
    }

    private void connect() {
        SDKLogger.info(LOG_TAG, "connect");
        sdkCheckThat((isConnected() || isConnecting()) ? false : true, "connect error, already connecting");
        if (!this.mIsHerePrivacyNoticeConfirmed.isPresent()) {
            this.mConsentState = ConsentState.Unknown;
        }
        this.mIsConnecting = true;
        this.mCurrentLocationAccuracy = null;
        this.mCurrentLocationOptions = null;
        this.mHereLocationApiClient.connect();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void disconnect() {
        String str = LOG_TAG;
        SDKLogger.info(str, "disconnect");
        if (isConnected() && !this.mIsDisconnecting) {
            SDKLogger.info(str, "disconnect: isConnected true");
            this.mIsDisconnecting = true;
            this.mHereLocationApiClient.disconnect();
            this.mIsDisconnecting = false;
        }
        this.mIsConnecting = false;
        this.mCurrentLocationAccuracy = null;
        this.mCurrentLocationOptions = null;
        this.mHereLocationApiClient = null;
        removeCarHardwareLocationListeners();
    }

    private boolean isConnecting() {
        return this.mIsConnecting;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isConnected() {
        HereLocationApiClient hereLocationApiClient = this.mHereLocationApiClient;
        if (hereLocationApiClient != null) {
            return hereLocationApiClient.isConnected();
        }
        return false;
    }

    private void initializeClient(AuthData authData) {
        SDKLogger.info(LOG_TAG, "initializeClient");
        this.mGlobalOptions.setOfflineMode(this.mOfflineMode);
        this.mGlobalOptions.setStoreLastKnownLocationEnabled(false);
        this.mHereLocationApiClient = new HereLocationApiClient.Builder(this.mApplicationContext, this.mConnectionCallbacksListener).setOptions(this.mGlobalOptions).setSdkOptions(this.mNetworkHolder == null ? null : new HereLocationApiClient.SdkOptions().setHttpAdaptation(this.mNetworkHolder.getNetwork())).addApi(LocationServices.API).addApi(AuthServices.API).addApi(ConsentServices.API).setAuthData(authData).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void subscribeForAuthenticationRequests() {
        if (AuthServices.AuthProvider != null) {
            SDKLogger.info(LOG_TAG, "subscribeForAuthenticationRequests");
            AuthServices.AuthProvider.subscribe(this.mHereLocationApiClient, new AuthApi.Listener() { // from class: com.here.sdk.location.HerePositioningClient$$ExternalSyntheticLambda2
                @Override // com.here.services.positioning.auth.AuthApi.Listener
                public final void onAuthDataRequested() {
                    this.f$0.m832x1c8d81e4();
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$subscribeForAuthenticationRequests$4$com-here-sdk-location-HerePositioningClient, reason: not valid java name */
    /* synthetic */ void m832x1c8d81e4() {
        SDKLogger.info(LOG_TAG, "subscribeForAuthenticationRequests: onAuthDataRequested listener. Calling refresh...");
        refreshAuthenticationData();
    }

    private void refreshAuthenticationData() {
        String str = LOG_TAG;
        SDKLogger.info(str, "refreshAuthenticationData");
        PositioningClientListener positioningClientListener = this.mPositioningClientListener;
        if (positioningClientListener == null) {
            SDKLogger.info(str, "refreshAuthenticationData: PositioningClientListener is null, ignored");
        } else {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            positioningClientListener.updateAuthentication(new PositioningClientListener.OnAuthDataReceivedListener() { // from class: com.here.sdk.location.HerePositioningClient$$ExternalSyntheticLambda0
                @Override // com.here.sdk.location.PositioningClientListener.OnAuthDataReceivedListener
                public final void onAuthDataReceived(AuthData authData) {
                    this.f$0.m830x5c345ded(atomicBoolean, authData);
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$refreshAuthenticationData$5$com-here-sdk-location-HerePositioningClient, reason: not valid java name */
    /* synthetic */ void m830x5c345ded(AtomicBoolean atomicBoolean, AuthData authData) {
        SDKLogger.info(LOG_TAG, "refreshAuthenticationData: refreshed");
        atomicBoolean.set(true);
        AuthServices.AuthProvider.setAuthData(this.mHereLocationApiClient, authData);
    }

    private void stopLocationUpdates() {
        sdkCheckThat(isConnected(), "Client must be non-null and connected");
        this.mLocationProvider.stopLocationUpdates();
        this.mCurrentLocationAccuracy = null;
        this.mCurrentLocationOptions = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addCarHardwareLocationListeners() {
        PositioningClientListener positioningClientListener;
        if (this.mCarHardwareManager == null || (positioningClientListener = this.mPositioningClientListener) == null || positioningClientListener.getDesiredLocationOptions() == null || !this.mPositioningClientListener.getDesiredLocationOptions().satellitePositioningOptions.enabled || !isConnected()) {
            return;
        }
        if (this.mCarHardwareLocationListener == null) {
            this.mCarHardwareLocationListener = new OnCarDataAvailableListener() { // from class: com.here.sdk.location.HerePositioningClient$$ExternalSyntheticLambda6
                public final void onCarDataAvailable(Object obj) {
                    HerePositioningClient.lambda$addCarHardwareLocationListeners$6((CarHardwareLocation) obj);
                }
            };
        }
        this.mCarHardwareManager.getCarSensors().addCarHardwareLocationListener(3, this.mCarLocationExecutor, this.mCarHardwareLocationListener);
        SDKLogger.info(LOG_TAG, "Car hardware location listener added.");
    }

    static /* synthetic */ void lambda$addCarHardwareLocationListeners$6(CarHardwareLocation carHardwareLocation) {
        CarValue location = carHardwareLocation.getLocation();
        if (location.getStatus() == 1) {
            Location location2 = (Location) location.getValue();
            if (isLocationValid(location2)) {
                location2.setProvider(PositionEstimate.ANDROID_AUTO_LOCATION_PROVIDER);
                if (!location2.hasAccuracy()) {
                    SDKLogger.info(LOG_TAG, "Accuracy missing. Using default accuracy.");
                    location2.setAccuracy(DEFAULT_AUTO_LOCATION_ACCURACY);
                }
                AndroidAuto.handleGnssLocationUpdate(PositionEstimate.fromAndroidLocation(location2));
                return;
            }
            SDKLogger.info(LOG_TAG, "Invalid location");
            return;
        }
        SDKLogger.info(LOG_TAG, "Invalid status: " + location.getStatus());
    }

    private void removeCarHardwareLocationListeners() {
        CarHardwareManager carHardwareManager = this.mCarHardwareManager;
        if (carHardwareManager == null || carHardwareManager.getCarSensors() == null || this.mCarHardwareLocationListener == null) {
            return;
        }
        this.mCarHardwareManager.getCarSensors().removeCarHardwareLocationListener(this.mCarHardwareLocationListener);
        SDKLogger.info(LOG_TAG, "Car hardware location listener removed.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleCollectionStateUpdated() {
        if (!isConnected()) {
            SDKLogger.info(LOG_TAG, "handleCollectionStateUpdated: not connected");
            return;
        }
        ConsentApi consentApi = ConsentServices.ConsentProvider;
        if (consentApi == null) {
            SDKLogger.error(LOG_TAG, "handleCollectionStateUpdated: consent API not available?");
            return;
        }
        SDKLogger.info(LOG_TAG, "handleCollectionStateUpdated:" + this.mConsentState);
        consentApi.onConsentUpdated(this.mHereLocationApiClient, this.mConsentState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleSetOfflineModeConnected(boolean z) {
        SDKLogger.info(LOG_TAG, "handleSetOfflineModeConnected: " + z);
        this.mHereLocationApiClient.changeOptions(this.mGlobalOptions.setOfflineMode(z));
    }

    HerePositioningClient(Context context) {
        this.mConnectionCallbacksListener = new ConnectionCallbacksListener();
        this.mLocationListener = new LocationListenerImpl();
        this.mApplicationContext = context;
    }

    void setHereLocationApiClient(HereLocationApiClient hereLocationApiClient) {
        this.mHereLocationApiClient = hereLocationApiClient;
    }

    void setLocationProvider(LocationProvider locationProvider) {
        this.mLocationProvider = locationProvider;
    }

    HereLocationApiClient.ConnectionCallbacks getConnectionCallbacksListener() {
        return this.mConnectionCallbacksListener;
    }

    LocationListener getLocationListener() {
        return this.mLocationListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lazyInitLastKnownLocationHandler() {
        if (this.mLastKnownLocationHandler == null) {
            HandlerThread handlerThread = new HandlerThread("HerePositioningLastKnownLocation");
            this.mLastKnownLocationThread = handlerThread;
            handlerThread.start();
            this.mLastKnownLocationHandler = new Handler(this.mLastKnownLocationThread.getLooper());
        }
    }

    private static boolean isLocationValid(Location location) {
        if (location == null) {
            return false;
        }
        double latitude = location.getLatitude();
        if (latitude >= -90.0d && latitude <= 90.0d) {
            double longitude = location.getLongitude();
            if (longitude >= -180.0d && longitude <= 180.0d) {
                return true;
            }
        }
        return false;
    }
}
