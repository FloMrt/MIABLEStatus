package com.here.services.util;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;
import android.location.LocationManager;
import android.net.wifi.WifiManager;
import android.os.Environment;
import android.os.UserHandle;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import com.here.odnp.util.Log;
import com.here.odnp.util.OdnpUserHandle;

/* JADX INFO: loaded from: classes4.dex */
public class HereServicesUtil {
    private static final String HERE_NLP_PACKAGE_NAME = "com.here.network.location.provider";
    private static final String TAG = "services.util.HereServicesUtil";

    private HereServicesUtil() {
    }

    public static boolean hasWifi(Context context) {
        return hasSystemFeature(context, "android.hardware.wifi");
    }

    public static boolean isWifiScanEnabled(Context context) {
        if (!hasWifi(context)) {
            Log.v(TAG, "no wifi", new Object[0]);
            return false;
        }
        if (!hasAccessWifiStatePermission(context)) {
            Log.v(TAG, "no permissions", new Object[0]);
            return false;
        }
        WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
        boolean zIsWifiEnabled = wifiManager.isWifiEnabled();
        if (zIsWifiEnabled) {
            return zIsWifiEnabled;
        }
        return wifiManager.isScanAlwaysAvailable() && !isAirplaneModeEnabled(context);
    }

    public static boolean hasBluetoothLe(Context context) {
        return hasSystemFeature(context, "android.hardware.bluetooth_le");
    }

    public static boolean isBluetoothLeEnabled(Context context) {
        if (!hasBluetoothLe(context)) {
            return false;
        }
        if (!hasBluetoothPermissions(context)) {
            Log.i(TAG, "isBluetoothLeEnabled: Bluetooth permissions are missing", new Object[0]);
            return false;
        }
        BluetoothAdapter adapter = ((BluetoothManager) context.getSystemService("bluetooth")).getAdapter();
        return adapter != null && adapter.getState() == 12;
    }

    private static boolean hasBluetoothPermissions(Context context) {
        PackageManager packageManager = context.getPackageManager();
        return packageManager.checkPermission("android.permission.BLUETOOTH", context.getPackageName()) == 0 && packageManager.checkPermission("android.permission.BLUETOOTH_ADMIN", context.getPackageName()) == 0;
    }

    public static boolean hasGsmPhone(Context context) {
        return hasSystemFeature(context, "android.hardware.telephony.gsm");
    }

    public static boolean hasCdmaPhone(Context context) {
        return hasSystemFeature(context, "android.hardware.telephony.cdma");
    }

    public static boolean hasCellularData(Context context) {
        return hasSystemFeature(context, "android.hardware.telephony");
    }

    public static boolean hasPhone(Context context) {
        return hasGsmPhone(context) || hasCdmaPhone(context);
    }

    public static boolean hasCell(Context context) {
        return hasPhone(context) || hasCellularData(context);
    }

    public static boolean isPhoneEnabled(Context context) {
        return hasPhone(context) && !isAirplaneModeEnabled(context);
    }

    public static boolean isCellEnabled(Context context) {
        return hasCell(context) && !isAirplaneModeEnabled(context);
    }

    public static boolean hasGps(Context context) {
        return hasSystemFeature(context, "android.hardware.location.gps");
    }

    public static boolean isGpsLocationEnabled(Context context) {
        boolean zIsLocationEnabled = hasGps(context) ? ((LocationManager) context.getSystemService("location")).isLocationEnabled() : false;
        Log.i(TAG, "isGpsLocationEnabled: %b", Boolean.valueOf(zIsLocationEnabled));
        return zIsLocationEnabled;
    }

    public static boolean isNetworkLocationEnabled(Context context) {
        boolean zIsLocationEnabled = ((LocationManager) context.getSystemService("location")).isLocationEnabled();
        Log.i(TAG, "isNetworkLocationEnabled: %b", Boolean.valueOf(zIsLocationEnabled));
        return zIsLocationEnabled;
    }

    public static boolean isNetworkLocationEnabledForUser(Context context, int i) {
        return isLocationProviderEnabledForUser(context, "network", i);
    }

    public static boolean isLocationProviderEnabledForUser(Context context, String str, int i) {
        return isLocationEnabledForUser(context, i);
    }

    private static boolean isLocationEnabledForUser(Context context, int i) {
        boolean zBooleanValue;
        try {
            zBooleanValue = ((Boolean) LocationManager.class.getDeclaredMethod("isLocationEnabledForUser", UserHandle.class).invoke((LocationManager) context.getSystemService("location"), OdnpUserHandle.createUserHandle(i))).booleanValue();
        } catch (Exception unused) {
            zBooleanValue = false;
        }
        Log.i(TAG, "isLocationEnabledForUser: userId: %d, enabled: %b", Integer.valueOf(i), Boolean.valueOf(zBooleanValue));
        return zBooleanValue;
    }

    private static boolean isLocationProviderEnabledForUserApi17(Context context, String str, int i) {
        boolean zBooleanValue;
        try {
            zBooleanValue = ((Boolean) Settings.Secure.class.getDeclaredMethod("isLocationProviderEnabledForUser", ContentResolver.class, String.class, Integer.TYPE).invoke(null, context.getContentResolver(), str, Integer.valueOf(i))).booleanValue();
        } catch (Exception unused) {
            zBooleanValue = false;
        }
        Log.i(TAG, "isLocationProviderEnabledForUserApi17: userId: %d, provider: %s, enabled: %b", Integer.valueOf(i), str, Boolean.valueOf(zBooleanValue));
        return zBooleanValue;
    }

    public static boolean isAirplaneModeEnabled(Context context) {
        return Settings.Global.getInt(context.getContentResolver(), "airplane_mode_on", 0) != 0;
    }

    public static boolean hasExternalWritableStorage() {
        return "mounted".equals(Environment.getExternalStorageState());
    }

    public static String getMobileCountryCode(Context context) {
        String networkOperator = ((TelephonyManager) context.getSystemService("phone")).getNetworkOperator();
        if (networkOperator == null || networkOperator.length() < 5 || networkOperator.length() > 6) {
            return null;
        }
        return networkOperator.substring(0, 3);
    }

    public static boolean isRunningInNlpContext(Context context) {
        boolean zEquals = HERE_NLP_PACKAGE_NAME.equals(context.getPackageName());
        Log.i(TAG, "isRunningInNlpContext: %b", Boolean.valueOf(zEquals));
        return zEquals;
    }

    private static boolean hasSystemFeature(Context context, String str) {
        try {
            return context.getPackageManager().hasSystemFeature(str);
        } catch (Exception unused) {
            return false;
        }
    }

    private static boolean isLocationProviderEnabled(Context context, String str) {
        LocationManager locationManager = (LocationManager) context.getSystemService("location");
        Log.i(TAG, "isLocationProviderEnabled: %s: %b", str, Boolean.valueOf(locationManager.isProviderEnabled(str)));
        return locationManager.isProviderEnabled(str);
    }

    private static boolean checkPermission(Context context, String str) {
        boolean z = context.getPackageManager().checkPermission(str, context.getPackageName()) == 0;
        Log.v(TAG, String.format("checkPermissions: %s: %b", str, Boolean.valueOf(z)), new Object[0]);
        return z;
    }

    private static boolean hasAccessWifiStatePermission(Context context) {
        return checkPermission(context, "android.permission.ACCESS_WIFI_STATE");
    }
}
