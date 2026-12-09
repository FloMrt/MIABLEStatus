package com.here.odnp.gnss;

import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.provider.Settings;
import com.here.odnp.util.Log;
import com.here.odnp.util.SafeHandler;
import com.here.odnp.util.Timer;
import com.here.posclient.GnssStatus;
import com.here.posclient.Status;
import com.piaggio.bike.data.model.request.CheckDashboardStatusRequest;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public abstract class PlatformGnssManager implements IGnssManager {
    private static final int INIT_GNSS_LOCATION_REREQUEST_TIMEOUT_SEC = 6;
    private static final double LATITUDE_MAX = 90.0d;
    private static final double LATITUDE_MIN = -90.0d;
    private static final double LONGITUDE_MAX = 180.0d;
    private static final double LONGITUDE_MIN = -180.0d;
    private static final int MAX_GNSS_LOCATION_REREQUEST_TIMEOUT_SEC = 128;
    protected static final String TAG = "odnp.gnss.PlatformGnssManager";
    protected boolean mActiveGnssStarted;
    private LocationListener mActiveLocationListener;
    protected final Context mContext;
    private long mDesiredInterval;
    private Timer.Task mGnssLocationReRequestTask;
    private int mGnssLocationReRequestTimeoutInSeconds = 6;
    private Timer mGnssLocationReRequestTimer;
    protected boolean mGnssMeasurementsStarted;
    private boolean mGnssTsProblemActive;
    protected final SafeHandler mHandler;
    protected IGnssManager.IGnnsListener mListener;
    protected final LocationManager mLocationManager;
    private LocationListener mPassiveLocationListener;
    private long mPreviousLocationTime;
    private Location mPreviousReceivedLocation;
    protected final Handler mStatusHandler;

    protected abstract void startGnssTracing();

    protected abstract void stopGnssTracing();

    private class PassiveLocationListener implements LocationListener {
        private PassiveLocationListener() {
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(String str) {
            Log.v(PlatformGnssManager.TAG, "onProviderDisabled: passive listener, provider: '%s'", str);
            if (PlatformGnssManager.this.mActiveGnssStarted || !CheckDashboardStatusRequest.GPS.equals(str)) {
                return;
            }
            PlatformGnssManager.this.onGnssDisabled();
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(String str) {
            Log.v(PlatformGnssManager.TAG, "onProviderEnabled: passive listener, provider: '%s'", str);
            if (PlatformGnssManager.this.mActiveGnssStarted || !CheckDashboardStatusRequest.GPS.equals(str)) {
                return;
            }
            PlatformGnssManager.this.onGnssEnabled();
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String str, int i, Bundle bundle) {
            Log.v(PlatformGnssManager.TAG, "onStatusChanged: passive listener, provider: '%s'' status: %d", str, Integer.valueOf(i));
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
            Log.v(PlatformGnssManager.TAG, "onLocationChanged: passive listener, %s", location);
            if ((!PlatformGnssManager.this.mActiveGnssStarted || PlatformGnssManager.this.isGnssTsProblemActive()) && location != null && CheckDashboardStatusRequest.GPS.equals(location.getProvider())) {
                PlatformGnssManager.this.onUpdateLocation(location);
            }
        }
    }

    private class GnssLocationListener implements LocationListener {
        private GnssLocationListener() {
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(String str) {
            Log.v(PlatformGnssManager.TAG, "onProviderDisabled: active listener, provider: '%s'", str);
            if (PlatformGnssManager.this.mActiveGnssStarted && CheckDashboardStatusRequest.GPS.equals(str)) {
                PlatformGnssManager.this.onGnssDisabled();
            }
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(String str) {
            Log.v(PlatformGnssManager.TAG, "onProviderEnabled: active listener, provider: '%s'", str);
            if (PlatformGnssManager.this.mActiveGnssStarted && CheckDashboardStatusRequest.GPS.equals(str)) {
                PlatformGnssManager.this.onGnssEnabled();
                if (PlatformGnssManager.this.mActiveGnssStarted) {
                    Log.v(PlatformGnssManager.TAG, "onProviderEnabled: restarting active position updates", new Object[0]);
                    PlatformGnssManager.this.stopGnss();
                    PlatformGnssManager.this.startGnss();
                }
            }
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String str, int i, Bundle bundle) {
            Log.v(PlatformGnssManager.TAG, "onStatusChanged: active listener, provider: '%s'' status: %d", str, Integer.valueOf(i));
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
            if (PlatformGnssManager.this.mActiveGnssStarted && location != null && CheckDashboardStatusRequest.GPS.equals(location.getProvider())) {
                Log.v(PlatformGnssManager.TAG, "onLocationChanged: active listener, %s", location);
                PlatformGnssManager.this.onUpdateLocation(location);
            }
        }
    }

    protected PlatformGnssManager(Context context, SafeHandler safeHandler) {
        this.mContext = context;
        this.mHandler = safeHandler;
        this.mStatusHandler = new Handler(safeHandler.getLooper());
        this.mLocationManager = (LocationManager) context.getSystemService("location");
    }

    @Override // com.here.odnp.gnss.IGnssManager
    public void close() {
        Log.v(TAG, "close", new Object[0]);
        stopGnss();
        stopListening();
    }

    public static PlatformGnssManager create(Context context, SafeHandler safeHandler) {
        if (Build.VERSION.SDK_INT > 30) {
            Log.v(TAG, "Using PlatformGnssManagerApi31", new Object[0]);
            return new PlatformGnssManagerApi31(context, safeHandler);
        }
        Log.v(TAG, "Using PlatformGnssManagerApi28", new Object[0]);
        return new PlatformGnssManagerApi28(context, safeHandler);
    }

    @Override // com.here.odnp.gnss.IGnssManager
    public boolean isGnssSupported() {
        return this.mContext.getPackageManager().hasSystemFeature("android.hardware.location.gps");
    }

    @Override // com.here.odnp.gnss.IGnssManager
    public Location getLastKnownGnssLocation() {
        return this.mLocationManager.getLastKnownLocation(CheckDashboardStatusRequest.GPS);
    }

    @Override // com.here.odnp.gnss.IGnssManager
    public Location getLastKnownLocation() {
        try {
            return this.mLocationManager.getLastKnownLocation("passive");
        } catch (SecurityException e) {
            Log.e(TAG, "getLastKnownLocation: access denied:" + e.getMessage(), new Object[0]);
            return null;
        }
    }

    @Override // com.here.odnp.gnss.IGnssManager
    public synchronized boolean startListening(IGnssManager.IGnnsListener iGnnsListener, long j) {
        try {
            if (iGnnsListener == null) {
                throw new IllegalArgumentException("listener is null");
            }
            if (!isGnssSupported()) {
                Log.w(TAG, "startListening: GNSS not supported by device", new Object[0]);
                return false;
            }
            stopListening();
            this.mListener = iGnnsListener;
            PassiveLocationListener passiveLocationListener = new PassiveLocationListener();
            this.mPassiveLocationListener = passiveLocationListener;
            this.mLocationManager.requestLocationUpdates("passive", j, 0.0f, passiveLocationListener, this.mHandler.getLooper());
            Log.v(TAG, "startListening - passive GPS started", new Object[0]);
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.here.odnp.gnss.IGnssManager
    public synchronized void stopListening() {
        if (this.mListener == null) {
            return;
        }
        LocationListener locationListener = this.mPassiveLocationListener;
        if (locationListener != null) {
            this.mLocationManager.removeUpdates(locationListener);
            this.mPassiveLocationListener = null;
            Log.v(TAG, "stopListening - passive GPS stopped", new Object[0]);
        }
        this.mListener = null;
    }

    @Override // com.here.odnp.gnss.IGnssManager
    public Status startGnss() {
        return startGnss(getDesiredInterval());
    }

    @Override // com.here.odnp.gnss.IGnssManager
    public synchronized Status startGnss(long j) {
        Log.d(TAG, "startGnss: " + j + "ms", new Object[0]);
        if (!isGnssSupported()) {
            return Status.NotSupportedError;
        }
        if (this.mActiveLocationListener != null) {
            return Status.Ok;
        }
        GnssLocationListener gnssLocationListener = new GnssLocationListener();
        this.mActiveLocationListener = gnssLocationListener;
        try {
            this.mLocationManager.requestLocationUpdates(CheckDashboardStatusRequest.GPS, j, 0.0f, gnssLocationListener, this.mHandler.getLooper());
            Log.v(TAG, "startGnss - active GPS started - interval: %dms", Long.valueOf(j));
            this.mActiveGnssStarted = true;
            this.mDesiredInterval = j;
            startGnssTracing();
            scheduleGnssReRequest();
            return Status.Ok;
        } catch (Exception unused) {
            return Status.GeneralError;
        }
    }

    @Override // com.here.odnp.gnss.IGnssManager
    public synchronized void stopGnss() {
        if (this.mActiveLocationListener == null) {
            return;
        }
        stopGnssMeasurements();
        stopGnssTracing();
        this.mLocationManager.removeUpdates(this.mActiveLocationListener);
        this.mActiveLocationListener = null;
        this.mActiveGnssStarted = false;
        setGnssTsProblemActive(false);
        this.mPreviousReceivedLocation = null;
        Log.v(TAG, "stopGnss - active GPS stopped", new Object[0]);
        Timer timer = this.mGnssLocationReRequestTimer;
        if (timer != null) {
            timer.stop();
            this.mGnssLocationReRequestTimer = null;
            this.mGnssLocationReRequestTask = null;
        }
        this.mDesiredInterval = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void onUpdateLocation(Location location) {
        Log.v(TAG, "onUpdateLocation: %s", location);
        if (this.mListener == null) {
            Log.w(TAG, "onUpdateLocation: listener is null => ignored", new Object[0]);
            return;
        }
        if (!isLocationValid(location)) {
            Log.w(TAG, "onUpdateLocation: Invalid GNSS location update detected", new Object[0]);
            return;
        }
        Location locationFixLocationTimestamp = fixLocationTimestamp(location);
        this.mPreviousReceivedLocation = location;
        this.mListener.onGnssLocationChanged(locationFixLocationTimestamp, isSimulated(locationFixLocationTimestamp));
        rescheduleGnssReRequestIfNeeded(locationFixLocationTimestamp);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void onGnssDisabled() {
        Log.v(TAG, "onGnssDisabled", new Object[0]);
        IGnssManager.IGnnsListener iGnnsListener = this.mListener;
        if (iGnnsListener == null) {
            Log.w(TAG, "onGnssDisabled: listener is null => ignored", new Object[0]);
        } else {
            iGnnsListener.onGnssStatusChanged(GnssStatus.Disabled);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void onGnssEnabled() {
        Log.v(TAG, "onGnssEnabled", new Object[0]);
        IGnssManager.IGnnsListener iGnnsListener = this.mListener;
        if (iGnnsListener == null) {
            Log.w(TAG, "onGnssEnabled: listener is null => ignored", new Object[0]);
        } else {
            iGnnsListener.onGnssStatusChanged(GnssStatus.Active);
        }
    }

    private boolean isSimulated(Location location) {
        return location.isFromMockProvider();
    }

    private boolean isMockingAllowed() {
        return Settings.Secure.getInt(this.mContext.getContentResolver(), "mock_location", 1) != 0;
    }

    private static boolean isLocationValid(Location location) {
        double latitude = location.getLatitude();
        if (latitude >= LATITUDE_MIN && latitude <= LATITUDE_MAX) {
            double longitude = location.getLongitude();
            if (longitude >= LONGITUDE_MIN && longitude <= LONGITUDE_MAX) {
                return true;
            }
        }
        return false;
    }

    @Override // com.here.odnp.gnss.IGnssManager
    public Status startGnssMeasurements() {
        return Status.NotSupportedError;
    }

    @Override // com.here.odnp.gnss.IGnssManager
    public void stopGnssMeasurements() {
        this.mGnssMeasurementsStarted = false;
    }

    private synchronized void rescheduleGnssReRequestIfNeeded(Location location) {
        if (!this.mActiveGnssStarted) {
            Log.d(TAG, "GNSS re-request not done on passive only", new Object[0]);
            Timer timer = this.mGnssLocationReRequestTimer;
            if (timer != null) {
                timer.cancel();
            }
            return;
        }
        if (this.mPreviousLocationTime != location.getTime()) {
            this.mPreviousLocationTime = location.getTime();
            setupGnssReRequestTimer();
            if (this.mGnssLocationReRequestTimeoutInSeconds != 6) {
                Log.d(TAG, "GNSS re-request timeout reset", new Object[0]);
                this.mGnssLocationReRequestTimeoutInSeconds = 6;
            }
            rescheduleGnssReRequest();
        } else {
            Log.d(TAG, "GNSS re-request cancelled due to cached location ", new Object[0]);
            Timer timer2 = this.mGnssLocationReRequestTimer;
            if (timer2 != null) {
                timer2.cancel();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void rescheduleGnssReRequest() {
        long millis = TimeUnit.SECONDS.toMillis(this.mGnssLocationReRequestTimeoutInSeconds) + this.mDesiredInterval;
        Log.d(TAG, "GNSS re-request scheduled after ~" + TimeUnit.MILLISECONDS.toSeconds(millis) + " seconds", new Object[0]);
        this.mGnssLocationReRequestTimer.schedule(this.mGnssLocationReRequestTask, millis);
    }

    private synchronized void scheduleGnssReRequest() {
        Log.d(TAG, "scheduleGnssReRequest", new Object[0]);
        setupGnssReRequestTimer();
        rescheduleGnssReRequest();
    }

    private synchronized void setupGnssReRequestTimer() {
        Timer timer = this.mGnssLocationReRequestTimer;
        if (timer != null) {
            timer.cancel();
            return;
        }
        Timer timer2 = new Timer();
        this.mGnssLocationReRequestTimer = timer2;
        timer2.start(this.mHandler.getLooper());
        this.mGnssLocationReRequestTask = new Timer.Task(this.mGnssLocationReRequestTimer) { // from class: com.here.odnp.gnss.PlatformGnssManager.1
            @Override // java.lang.Runnable
            public void run() {
                boolean z;
                synchronized (PlatformGnssManager.this) {
                    Log.d(PlatformGnssManager.TAG, "GNSS re-request starting.", new Object[0]);
                    if (PlatformGnssManager.this.mActiveGnssStarted) {
                        if (PlatformGnssManager.this.mGnssMeasurementsStarted) {
                            PlatformGnssManager.this.stopGnssMeasurements();
                            z = true;
                        } else {
                            z = false;
                        }
                        PlatformGnssManager.this.stopGnssTracing();
                        PlatformGnssManager.this.mLocationManager.removeUpdates(PlatformGnssManager.this.mActiveLocationListener);
                        PlatformGnssManager.this.mActiveLocationListener = null;
                        PlatformGnssManager.this.mActiveGnssStarted = false;
                        Log.v(PlatformGnssManager.TAG, "rescheduleGnssReRequestIfNeeded - active GPS stopped", new Object[0]);
                        PlatformGnssManager.this.startGnss();
                        if (z && PlatformGnssManager.this.startGnssMeasurements() != Status.Ok) {
                            Log.d(PlatformGnssManager.TAG, "Failed to re-request GNSS measurements", new Object[0]);
                        }
                        Log.d(PlatformGnssManager.TAG, "GNSS re-request done.", new Object[0]);
                        if (PlatformGnssManager.this.mGnssLocationReRequestTimeoutInSeconds < TimeUnit.SECONDS.toMillis(128L)) {
                            PlatformGnssManager platformGnssManager = PlatformGnssManager.this;
                            platformGnssManager.mGnssLocationReRequestTimeoutInSeconds = Math.min(platformGnssManager.mGnssLocationReRequestTimeoutInSeconds * 2, 128);
                            PlatformGnssManager.this.rescheduleGnssReRequest();
                        } else {
                            Log.d(PlatformGnssManager.TAG, "GNSS re-request stopped due to reaching maximum timeout.", new Object[0]);
                        }
                    } else {
                        Log.d(PlatformGnssManager.TAG, "No active request, GNSS re-request not done.", new Object[0]);
                    }
                }
            }
        };
    }

    private synchronized long getDesiredInterval() {
        return this.mDesiredInterval;
    }

    private Location fixLocationTimestamp(Location location) {
        boolean zIsGnssTsProblemActive = isGnssTsProblemActive();
        setGnssTsProblemActive(false);
        if (this.mPreviousReceivedLocation != null && location != null) {
            Log.w(TAG, "fixLocationElapsedTimestamp: Previous location:" + this.mPreviousReceivedLocation, new Object[0]);
            if (this.mPreviousReceivedLocation.getElapsedRealtimeNanos() == location.getElapsedRealtimeNanos()) {
                if (zIsGnssTsProblemActive || !this.mPreviousReceivedLocation.equals(location)) {
                    setGnssTsProblemActive(true);
                    Location location2 = new Location(location);
                    location2.setElapsedRealtimeNanos(SystemClock.elapsedRealtimeNanos());
                    location2.setTime(System.currentTimeMillis());
                    Log.w(TAG, "fixLocationElapsedTimestamp: Fixed stuck GNSS location timestamp:" + location2, new Object[0]);
                    return location2;
                }
                Log.d(TAG, "fixLocationElapsedTimestamp: Identical GNSS location to previous location received", new Object[0]);
                return location;
            }
        }
        return location;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean isGnssTsProblemActive() {
        return this.mGnssTsProblemActive;
    }

    private synchronized void setGnssTsProblemActive(boolean z) {
        this.mGnssTsProblemActive = z;
    }
}
