package com.here.odnp.wifi;

import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.Pair;
import com.here.odnp.util.Log;
import com.here.odnp.util.OdnpPreferences;
import com.here.odnp.util.SafeHandler;
import com.here.odnp.wifi.util.WifiScanLock;
import com.here.odnp.wifi.util.WifiUtils;
import com.here.posclient.WifiMeasurement;
import com.here.posclient.WifiStatus;
import com.onesignal.location.internal.common.LocationConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class PlatformWifiManager implements IWifiManager {
    private static final String ANDROID_PERMISSION_NETWORK_SETTINGS = "android.permission.NETWORK_SETTINGS";
    private static final String KEY_WIFI_WHITE_LISTED = ".wifi_whitelisted";
    private static final long MIN_SCAN_INTERVAL = TimeUnit.SECONDS.toMillis(30);
    private static final String TAG = "odnp.wifi.PlatformWifiManager";
    private static final int VALUE_NO = 0;
    private static final String WIFI_SCAN_THROTTLE_ENABLED = "wifi_scan_throttle_enabled";
    private final Context mContext;
    private final SafeHandler mHandler;
    private volatile IWifiManager.IWifiListener mListener;
    private final PackageManager mPackageManager;
    private final OdnpPreferences mPreferences;
    private final ContentResolver mResolver;
    private final WifiManager mWifiManager;
    private final IWifiScanLock mWifiScanLock;
    private WifiStatus mWifiStatus;
    private WifiThrottleStatusObserver mWifiThrottleStatusObserver;
    private final BroadcastReceiver mWifiReceiver = new BroadcastReceiver() { // from class: com.here.odnp.wifi.PlatformWifiManager.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.net.wifi.SCAN_RESULTS".equals(intent.getAction())) {
                PlatformWifiManager.this.handleWifiScanResultsAvailable();
                return;
            }
            if ("android.net.wifi.WIFI_STATE_CHANGED".equals(intent.getAction())) {
                PlatformWifiManager.this.pushWifiState();
            } else if ("android.net.wifi.STATE_CHANGE".equals(intent.getAction())) {
                PlatformWifiManager.this.pushWifiState();
            } else if ("android.intent.action.AIRPLANE_MODE".equals(intent.getAction())) {
                PlatformWifiManager.this.pushWifiState();
            }
        }
    };
    private boolean mWifiThrottlingEnabled = true;
    private final ContentObserver mWifiThrottleObserver = new ContentObserver(null) { // from class: com.here.odnp.wifi.PlatformWifiManager.2
        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            onChange(z, null);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z, Uri uri) {
            PlatformWifiManager.this.mHandler.post(new Runnable() { // from class: com.here.odnp.wifi.PlatformWifiManager.2.1
                @Override // java.lang.Runnable
                public void run() {
                    if (PlatformWifiManager.this.mWifiThrottleStatusObserver != null) {
                        PlatformWifiManager.this.mWifiThrottlingEnabled = PlatformWifiManager.this.isWifiThrottled();
                        PlatformWifiManager.this.mWifiThrottleStatusObserver.onThrottleStatusChanged(PlatformWifiManager.this.mWifiThrottlingEnabled);
                    }
                }
            });
        }
    };

    private interface IWifiScanLock {
        void acquire();

        void release();
    }

    public interface WifiThrottleStatusObserver {
        void onThrottleStatusChanged(boolean z);
    }

    public PlatformWifiManager(Context context, SafeHandler safeHandler, WifiThrottleStatusObserver wifiThrottleStatusObserver) {
        if (context == null) {
            throw new IllegalArgumentException("context is null");
        }
        this.mContext = context;
        this.mHandler = safeHandler;
        this.mResolver = context.getContentResolver();
        this.mWifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
        this.mPackageManager = context.getPackageManager();
        this.mWifiScanLock = createWifiScanLock();
        this.mPreferences = new OdnpPreferences(context);
        this.mWifiThrottleStatusObserver = wifiThrottleStatusObserver;
        ensureScanTimeNotInFuture();
    }

    @Override // com.here.odnp.wifi.IWifiManager
    public synchronized void open(IWifiManager.IWifiListener iWifiListener) {
        close();
        if (iWifiListener == null) {
            throw new IllegalArgumentException("listener is null");
        }
        this.mWifiStatus = null;
        this.mListener = iWifiListener;
        registerWifiThrottleObserver();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.wifi.SCAN_RESULTS");
        intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
        intentFilter.addAction("android.net.wifi.STATE_CHANGE");
        intentFilter.addAction("android.intent.action.AIRPLANE_MODE");
        this.mContext.registerReceiver(this.mWifiReceiver, intentFilter);
        pushWifiState();
    }

    @Override // com.here.odnp.wifi.IWifiManager
    public synchronized void close() {
        if (this.mListener == null) {
            return;
        }
        try {
            this.mContext.unregisterReceiver(this.mWifiReceiver);
            this.mContext.getContentResolver().unregisterContentObserver(this.mWifiThrottleObserver);
            this.mListener = null;
            releaseWifiLock();
        } catch (Throwable th) {
            this.mListener = null;
            releaseWifiLock();
            throw th;
        }
    }

    @Override // com.here.odnp.wifi.IWifiManager
    public Pair<Long, List<WifiMeasurement>> getLastScanResult() {
        return new Pair<>(0L, WifiUtils.toWifiMeasurements(getWifiScanResults()));
    }

    @Override // com.here.odnp.wifi.IWifiManager
    public boolean startWifiScan() {
        if (!canGetWifiScanResults()) {
            Log.w(TAG, "startWifiScan: not able to access WiFi scan results", new Object[0]);
            return false;
        }
        boolean zIsWifiEnabled = isWifiEnabled();
        boolean zIsFlightModeOn = isFlightModeOn();
        boolean zIsScanAlwaysAvailable = isScanAlwaysAvailable();
        Log.v(TAG, "startWifiScan: isWifiEnabled: %b isScanAlwaysAvailable: %b isFlightModeOn: %b", Boolean.valueOf(zIsWifiEnabled), Boolean.valueOf(zIsScanAlwaysAvailable), Boolean.valueOf(zIsFlightModeOn));
        if (!zIsWifiEnabled && (zIsFlightModeOn || !zIsScanAlwaysAvailable)) {
            return false;
        }
        if (hasEnoughTimePassed()) {
            acquireWifiLock();
            scanStarted();
            if (this.mWifiManager.startScan()) {
                return true;
            }
            releaseWifiLock();
            Log.w(TAG, "startWifiScan: startScan failed, returning cached scan", new Object[0]);
        }
        return this.mHandler.post(new Runnable() { // from class: com.here.odnp.wifi.PlatformWifiManager$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m822lambda$startWifiScan$0$comhereodnpwifiPlatformWifiManager();
            }
        });
    }

    @Override // com.here.odnp.wifi.IWifiManager
    public void cancelWifiScan() {
        releaseWifiLock();
    }

    @Override // com.here.odnp.wifi.IWifiManager
    public boolean isWifiSupported() {
        boolean zHasSystemFeature = this.mPackageManager.hasSystemFeature("android.hardware.wifi");
        Log.v(TAG, "isWifiSupported: %b", Boolean.valueOf(zHasSystemFeature));
        return zHasSystemFeature;
    }

    @Override // com.here.odnp.wifi.IWifiManager
    public boolean isWifiThrottled() {
        if (checkPermission(this.mContext, ANDROID_PERMISSION_NETWORK_SETTINGS)) {
            Log.v(TAG, "isWifiThrottled: disabled because has NETWORK_SETTINGS permission", new Object[0]);
            return false;
        }
        if (isWhiteListedPackage()) {
            Log.v(TAG, "isWifiThrottled: disabled because WiFi scan white listed", new Object[0]);
            return false;
        }
        boolean zIsScanThrottleEnabled = true;
        if (Build.VERSION.SDK_INT >= 30) {
            if (!hasAccessWifiStatePermission()) {
                Log.v(TAG, "Missing ACCESS_WIFI_STATE permission", new Object[0]);
            } else {
                zIsScanThrottleEnabled = this.mWifiManager.isScanThrottleEnabled();
            }
            Log.v(TAG, "isWifiThrottled: enabled: %b", Boolean.valueOf(zIsScanThrottleEnabled));
            return zIsScanThrottleEnabled;
        }
        if (Settings.Global.getInt(this.mContext.getContentResolver(), "development_settings_enabled", 0) != 1) {
            Log.v(TAG, "isWifiThrottled: enabled, since developer settings are disabled", new Object[0]);
            return true;
        }
        if (Settings.Global.getInt(this.mContext.getContentResolver(), WIFI_SCAN_THROTTLE_ENABLED, 1) == 1) {
            Log.v(TAG, "isWifiThrottled: enabled by global setting", new Object[0]);
            return true;
        }
        Log.v(TAG, "isWifiThrottled: disabled", new Object[0]);
        return false;
    }

    public static void resetLastScanTime(Context context) {
        if (new OdnpPreferences(context).reset(OdnpPreferences.KEY_WIFI_SCAN_TIME)) {
            return;
        }
        Log.w(TAG, "resetLastScanTime: failed", new Object[0]);
    }

    private void acquireWifiLock() {
        this.mWifiScanLock.acquire();
    }

    private void releaseWifiLock() {
        this.mWifiScanLock.release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void handleWifiScanResultsAvailable() {
        Log.v(TAG, "handleWifiScanResultsAvailable", new Object[0]);
        releaseWifiLock();
        if (this.mListener != null) {
            this.mListener.onScanResultsAvailable(new IWifiManager.WifiScanResultContainer(WifiUtils.toWifiMeasurements(getWifiScanResults())), false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: sendCachedScanResults, reason: merged with bridge method [inline-methods] */
    public synchronized void m822lambda$startWifiScan$0$comhereodnpwifiPlatformWifiManager() {
        Log.v(TAG, "sendCachedScanResult", new Object[0]);
        if (this.mListener != null) {
            this.mListener.onScanResultsAvailable(new IWifiManager.WifiScanResultContainer(WifiUtils.toWifiMeasurements(getWifiScanResults())), true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void pushWifiState() {
        WifiStatus wifiStatus;
        WifiStatus wifiStatus2 = WifiStatus.Unknown;
        if (!isWifiEnabled()) {
            wifiStatus = WifiStatus.Disabled;
            if (isScanAlwaysAvailable() && !isFlightModeOn()) {
                wifiStatus = WifiStatus.Disconnected;
            }
        } else {
            NetworkInfo networkInfo = ((ConnectivityManager) this.mContext.getSystemService("connectivity")).getNetworkInfo(1);
            wifiStatus = (networkInfo == null || !networkInfo.isConnected()) ? WifiStatus.Disconnected : WifiStatus.Connected;
        }
        WifiStatus wifiStatus3 = this.mWifiStatus;
        if ((wifiStatus3 == null || wifiStatus3 != wifiStatus) && this.mListener != null) {
            this.mListener.onWifiStateChanged(wifiStatus);
            this.mWifiStatus = wifiStatus;
        }
    }

    private boolean isFlightModeOn() {
        return Settings.Global.getInt(this.mContext.getContentResolver(), "airplane_mode_on", 0) != 0;
    }

    private boolean hasEnoughTimePassed() {
        boolean zIsWifiThrottled = isWifiThrottled();
        if (this.mWifiThrottlingEnabled != zIsWifiThrottled) {
            this.mWifiThrottlingEnabled = zIsWifiThrottled;
            if (Build.VERSION.SDK_INT >= 30) {
                this.mWifiThrottleStatusObserver.onThrottleStatusChanged(this.mWifiThrottlingEnabled);
            }
        }
        if (!this.mWifiThrottlingEnabled) {
            return true;
        }
        long j = this.mPreferences.getLong(OdnpPreferences.KEY_WIFI_SCAN_TIME);
        if (j == Long.MIN_VALUE || SystemClock.elapsedRealtime() - j > MIN_SCAN_INTERVAL) {
            return true;
        }
        Log.v(TAG, "hasEnoughTimePassed: false", new Object[0]);
        return false;
    }

    private void scanStarted() {
        if (!isWifiThrottled() || this.mPreferences.put(OdnpPreferences.KEY_WIFI_SCAN_TIME, SystemClock.elapsedRealtime())) {
            return;
        }
        Log.w(TAG, "scanStarted: failed to put scan start time", new Object[0]);
    }

    private void ensureScanTimeNotInFuture() {
        long bootCount = getBootCount();
        long j = this.mPreferences.getLong(OdnpPreferences.KEY_LAST_USE_BOOT_COUNT);
        if (j == Long.MIN_VALUE || bootCount != j) {
            if (j == Long.MIN_VALUE) {
                Log.v(TAG, "ensureScanTimeNotInFuture: setting boot count for the first time", new Object[0]);
            } else {
                Log.v(TAG, "ensureScanTimeNotInFuture: update boot count", new Object[0]);
            }
            this.mPreferences.put(OdnpPreferences.KEY_LAST_USE_BOOT_COUNT, bootCount);
            this.mPreferences.reset(OdnpPreferences.KEY_WIFI_SCAN_TIME);
        }
        long j2 = this.mPreferences.getLong(OdnpPreferences.KEY_WIFI_SCAN_TIME);
        if (j2 != Long.MIN_VALUE && j2 > SystemClock.elapsedRealtime()) {
            Log.v(TAG, "ensureScanTimeNotInFuture: scan time in the future, reset scan time", new Object[0]);
            this.mPreferences.reset(OdnpPreferences.KEY_WIFI_SCAN_TIME);
        }
    }

    private long getBootCount() {
        try {
            return Settings.Global.getInt(this.mContext.getContentResolver(), "boot_count");
        } catch (Settings.SettingNotFoundException unused) {
            Log.w(TAG, "getBootCount: %s not found", "boot_count");
            return Long.MIN_VALUE;
        }
    }

    private void registerWifiThrottleObserver() {
        Uri uriFor = Settings.Global.getUriFor("development_settings_enabled");
        Uri uriFor2 = Settings.Global.getUriFor(WIFI_SCAN_THROTTLE_ENABLED);
        if (uriFor == null || uriFor2 == null) {
            return;
        }
        this.mContext.getContentResolver().registerContentObserver(uriFor, false, this.mWifiThrottleObserver);
        this.mContext.getContentResolver().registerContentObserver(uriFor2, false, this.mWifiThrottleObserver);
    }

    private static boolean checkPermission(Context context, String str) {
        boolean z = context.getPackageManager().checkPermission(str, context.getPackageName()) == 0;
        Log.v(TAG, String.format("checkPermissions: %s: %b", str, Boolean.valueOf(z)), new Object[0]);
        return z;
    }

    private boolean hasAccessWifiStatePermission() {
        return checkPermission(this.mContext, "android.permission.ACCESS_WIFI_STATE");
    }

    private boolean hasAccessFineLocationPermission() {
        return checkPermission(this.mContext, LocationConstants.ANDROID_FINE_LOCATION_PERMISSION_STRING);
    }

    private boolean canGetWifiScanResults() {
        return hasAccessWifiStatePermission() && hasAccessFineLocationPermission();
    }

    private List<ScanResult> getWifiScanResults() {
        if (canGetWifiScanResults()) {
            List<ScanResult> scanResults = this.mWifiManager.getScanResults();
            Log.v(TAG, "getWifiScanResults: " + scanResults, new Object[0]);
            return scanResults;
        }
        return new ArrayList();
    }

    private boolean isWifiEnabled() {
        if (hasAccessWifiStatePermission()) {
            return this.mWifiManager.isWifiEnabled();
        }
        return false;
    }

    private boolean isScanAlwaysAvailable() {
        if (hasAccessWifiStatePermission()) {
            return this.mWifiManager.isScanAlwaysAvailable();
        }
        return false;
    }

    private IWifiScanLock createWifiScanLock() {
        if (checkPermission(this.mContext, "android.permission.WAKE_LOCK")) {
            Log.v(TAG, "createWifiScanLock: using WifiScanLock", new Object[0]);
            return new IWifiScanLock() { // from class: com.here.odnp.wifi.PlatformWifiManager.3
                private final WifiScanLock mWifiScanLock;

                {
                    this.mWifiScanLock = new WifiScanLock(PlatformWifiManager.this.mWifiManager);
                }

                @Override // com.here.odnp.wifi.PlatformWifiManager.IWifiScanLock
                public void acquire() {
                    this.mWifiScanLock.acquire();
                }

                @Override // com.here.odnp.wifi.PlatformWifiManager.IWifiScanLock
                public void release() {
                    this.mWifiScanLock.release();
                }
            };
        }
        Log.v(TAG, "createWifiScanLock: disabling WifiScanLock", new Object[0]);
        return new IWifiScanLock() { // from class: com.here.odnp.wifi.PlatformWifiManager.4
            @Override // com.here.odnp.wifi.PlatformWifiManager.IWifiScanLock
            public void acquire() {
            }

            @Override // com.here.odnp.wifi.PlatformWifiManager.IWifiScanLock
            public void release() {
            }
        };
    }

    private boolean getSettingBoolean(String str) {
        boolean z = Settings.Secure.getInt(this.mResolver, str, 0) != 0;
        Log.v(TAG, "getSettingBoolean: " + str + ": " + z, new Object[0]);
        return z;
    }

    private boolean isWhiteListedPackage() {
        return getSettingBoolean(this.mContext.getPackageName() + KEY_WIFI_WHITE_LISTED);
    }
}
