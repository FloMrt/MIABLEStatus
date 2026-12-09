package com.here.posclient;

import android.location.Location;
import android.os.Bundle;
import android.os.SystemClock;
import android.support.v4.media.session.PlaybackStateCompat;
import com.here.odnp.util.Log;
import com.here.services.common.Types;
import com.here.services.location.util.LocationHelper;
import com.piaggio.bike.data.model.request.CheckDashboardStatusRequest;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class PositionEstimate {
    public static final String ANDROID_AUTO_LOCATION_PROVIDER = "Car-GPS";
    private static final String EXTRA_KEY_LOCATION_TYPE = "networkLocationType";
    private static final String EXTRA_KEY_LOCATION_TYPE_VALUE_CELL = "cell";
    private static final String EXTRA_KEY_LOCATION_TYPE_VALUE_WIFI = "wifi";
    public static final String EXTRA_NO_GPS_LOCATION = "noGPSLocation";
    public static final String KEY_ACTIVITY_CONFIDENCE = "com.here.services.location:activityConfidence";
    public static final String KEY_ACTIVITY_TYPE = "com.here.services.location:activityType";
    public static final String KEY_BUILDING_ID = "com.here.services.location:buildingId";
    public static final String KEY_BUILDING_NAME = "com.here.services.location:buildingName";
    public static final String KEY_CELL_NETWORK_TYPE = "com.here.services.location:cellNwType";
    public static final String KEY_FLOOR_ID = "com.here.services.location:floorId";
    public static final String KEY_GNSS_TIME = "com.here.services.location:gnssTime";
    public static final String KEY_IS_RELIABLE_FIX = "com.here.services.location:isReliableFix";
    public static final String KEY_MEASUREMENT_ID = "com.here.services.location:measurementId";
    private static final String KEY_NAMESPACE = "com.here.services.location";
    public static final String KEY_ORIGIN = "com.here.services.location:origin";
    private static final String KEY_QUICK_GPS = "QUICKGPS";
    private static final String KEY_SATELLITES = "satellites";
    public static final String KEY_SITUATION = "com.here.services.location:situation";
    public static final String KEY_SOURCE = "com.here.services.location:positionSource";
    public static final String KEY_TECHNOLOGY = "com.here.services.location:positionTechnology";
    public static final String KEY_TIME_SINCE_BOOT = "com.here.services.location:timeSinceBoot";
    public static final String KEY_WLAN_AP_COUNT = "com.here.services.location:wlanApCount";
    public static final String KEY_WLAN_AP_TIMESTAMP_SINCE_BOOT = "com.here.services.location:wlanApSinceBoot";
    public static final String KEY_WLAN_AP_TIMESTAMP_UTC = "com.here.services.location:wlanApUtc";
    private static final int MIN_SATELLITES_REQUIRED_FOR_TECH_SATELLITE = 4;
    public static final int ORIGIN_CAR = 2;
    public static final int ORIGIN_DEVICE = 1;
    public static final int ORIGIN_UNSPECIFIED = 0;
    private static final String TAG = "posclient.PositionEstimate";
    public double activityConfidence;
    public int activityType;
    public double altitude;
    public double altitudeUncertainty;
    public String buildingId;
    public String buildingName;
    public long cellNetworkType;
    public double course;
    public double courseUncertainty;
    public int floorId;
    public long gnssTime;
    public long gnssUsedSatelliteCount;
    public double horizontalCepUncertainty;
    public boolean isReliableFix;
    public double latitude;
    public double longitude;
    public long measurementId;
    public int origin;
    public long source;
    public double speed;
    public double speedUncertainty;
    public long technology;
    public long timeSinceBoot;
    public long timestamp;
    public long valueMask;
    public long wlanApCount;
    public long wlanApSinceBootTimeStamp;
    public long wlanApUtcTimeStamp;

    public interface Value {
        public static final int ACTIVITY = 8388608;
        public static final int ALTITUDE = 128;
        public static final int ALTITUDE_UNCERTAINTY = 256;
        public static final int BUILDING_ID = 65536;
        public static final int BUILDING_NAME = 262144;
        public static final int CELL_NETWORK_TYPE = 536870912;
        public static final int COURSE = 2048;
        public static final int COURSE_UNCERTAINTY = 4096;
        public static final int FLOOR_ID = 32768;
        public static final int GNSS_OBSERVATION = 67108864;
        public static final int GNSS_QUALITY = 268435456;
        public static final int GNSS_TIME = 33554432;
        public static final int GNSS_USED_SATELLITE_COUNT = 16777216;
        public static final int HORIZONTAL_CEP_UNCERTAINTY = 8;
        public static final int LATITUDE = 2;
        public static final int LONGITUDE = 4;
        public static final int MEASUREMENT_ID = 131072;
        public static final int NONE = 0;
        public static final int ORIGIN = 134217728;
        public static final int SITUATION = 1048576;
        public static final int SOURCE = 16384;
        public static final int SPEED = 512;
        public static final int SPEED_UNCERTAINTY = 1024;
        public static final int TECHNOLOGY = 8192;
        public static final int TIMESTAMP = 1;
        public static final int TIME_SINCE_BOOT = 524288;
        public static final int WLAN_AP_COUNT = 2097152;
        public static final int WLAN_AP_TIMESTAMPS = 4194304;
    }

    public static PositionEstimate fromAndroidLocation(Location location) {
        return new PositionEstimate(location);
    }

    public static Location toAndroidLocation(PositionEstimate positionEstimate) {
        if (positionEstimate == null) {
            return null;
        }
        Location location = new Location("network");
        if (positionEstimate.isValueSet(2)) {
            location.setLatitude(positionEstimate.latitude);
            if (positionEstimate.isValueSet(4)) {
                location.setLongitude(positionEstimate.longitude);
                if (positionEstimate.isValueSet(8)) {
                    location.setAccuracy((float) positionEstimate.horizontalCepUncertainty);
                    if (positionEstimate.isValueSet(1)) {
                        location.setTime(positionEstimate.timestamp);
                    }
                    if (positionEstimate.isValueSet(128)) {
                        location.setAltitude(positionEstimate.altitude);
                    }
                    if ((positionEstimate.source & 1) == 0 && positionEstimate.isValueSet(524288)) {
                        location.setElapsedRealtimeNanos(TimeUnit.MILLISECONDS.toNanos(positionEstimate.timeSinceBoot));
                    } else if (positionEstimate.isValueSet(1)) {
                        Log.w(TAG, "estimating timeSinceBoot using timeStamp", new Object[0]);
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        location.setElapsedRealtimeNanos(TimeUnit.MILLISECONDS.toNanos(Math.min(Math.max(jElapsedRealtime - (System.currentTimeMillis() - positionEstimate.timestamp), 0L), jElapsedRealtime)));
                    } else {
                        Log.w(TAG, "setting timeSinceBoot to current time", new Object[0]);
                        location.setElapsedRealtimeNanos(SystemClock.elapsedRealtimeNanos());
                    }
                    if (positionEstimate.isValueSet(512)) {
                        location.setSpeed((float) positionEstimate.speed);
                    }
                    if (positionEstimate.isValueSet(2048)) {
                        double d = positionEstimate.course;
                        if (d < 0.0d) {
                            d += 360.0d;
                        }
                        location.setBearing((float) d);
                    }
                    if (positionEstimate.isValueSet(1024)) {
                        location.setSpeedAccuracyMetersPerSecond((float) positionEstimate.speedUncertainty);
                    }
                    if (positionEstimate.isValueSet(4096)) {
                        location.setBearingAccuracyDegrees((float) positionEstimate.courseUncertainty);
                    }
                    if (positionEstimate.isValueSet(256)) {
                        location.setVerticalAccuracyMeters((float) positionEstimate.altitudeUncertainty);
                    }
                    location.setExtras(getExtras(location, positionEstimate));
                    return location;
                }
            }
        }
        return null;
    }

    public PositionEstimate() {
        this.valueMask = 0L;
        this.floorId = 0;
        this.source = 0L;
        this.technology = 0L;
        this.isReliableFix = true;
        this.cellNetworkType = CellNetworkType.CELL_NW_TYPE_UNKNOWN.value;
        Log.v(TAG, "PositionEstimate", new Object[0]);
    }

    public static void addNoGpsLocationExtras(Location location) {
        if (location == null || LocationHelper.getTechnologies(location).contains(Types.Technology.Gnss)) {
            return;
        }
        if (location.getExtras() == null) {
            location.setExtras(new Bundle());
        }
        location.getExtras().putParcelable(EXTRA_NO_GPS_LOCATION, new Location(location));
    }

    private PositionEstimate(Location location) {
        this.valueMask = 0L;
        this.floorId = 0;
        this.source = 0L;
        this.technology = 0L;
        this.isReliableFix = true;
        this.cellNetworkType = CellNetworkType.CELL_NW_TYPE_UNKNOWN.value;
        Log.v(TAG, "PositionEstimate", new Object[0]);
        if (location == null) {
            Log.w(TAG, "PositionEstimate: location is null", new Object[0]);
            return;
        }
        this.timeSinceBoot = TimeUnit.NANOSECONDS.toMillis(location.getElapsedRealtimeNanos());
        this.timeSinceBoot = Math.min(SystemClock.elapsedRealtime(), this.timeSinceBoot);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.timeSinceBoot;
        if (j == 0) {
            this.timestamp = Math.min(location.getTime(), jCurrentTimeMillis);
            this.timeSinceBoot = SystemClock.elapsedRealtime();
        } else {
            this.timestamp = (jCurrentTimeMillis + j) - SystemClock.elapsedRealtime();
        }
        this.valueMask = PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED | 1;
        boolean zEquals = ANDROID_AUTO_LOCATION_PROVIDER.equals(location.getProvider());
        boolean z = CheckDashboardStatusRequest.GPS.equals(location.getProvider()) || zEquals;
        if (z) {
            this.gnssTime = location.getTime();
            this.valueMask |= 33554432;
        }
        this.longitude = location.getLongitude();
        this.valueMask |= 4;
        this.latitude = location.getLatitude();
        this.valueMask |= 2;
        if (location.hasAccuracy()) {
            this.horizontalCepUncertainty = location.getAccuracy();
            this.valueMask |= 8;
        }
        if (location.hasAltitude()) {
            this.altitude = location.getAltitude();
            this.valueMask |= 128;
        }
        if (location.hasSpeed()) {
            this.speed = location.getSpeed();
            this.valueMask |= 512;
        }
        if (location.hasBearing()) {
            double bearing = location.getBearing() > 180.0f ? location.getBearing() - 360.0f : location.getBearing();
            this.course = bearing;
            Log.v(TAG, "PositionEstimate: course: %.1f", Double.valueOf(bearing));
            this.valueMask |= 2048;
        }
        if (location.hasVerticalAccuracy()) {
            this.altitudeUncertainty = location.getVerticalAccuracyMeters();
            this.valueMask |= 256;
        }
        if (location.hasBearingAccuracy()) {
            double bearingAccuracyDegrees = location.getBearingAccuracyDegrees();
            this.courseUncertainty = bearingAccuracyDegrees;
            Log.v(TAG, "PositionEstimate: courseUncertainty: %.1f", Double.valueOf(bearingAccuracyDegrees));
            this.valueMask |= 4096;
        }
        if (location.hasSpeedAccuracy()) {
            double speedAccuracyMetersPerSecond = location.getSpeedAccuracyMetersPerSecond();
            this.speedUncertainty = speedAccuracyMetersPerSecond;
            Log.v(TAG, "PositionEstimate: speedUncertainty: %.1f", Double.valueOf(speedAccuracyMetersPerSecond));
            this.valueMask |= 1024;
        }
        Log.v(TAG, "PositionEstimate: provider: %s", location.getProvider());
        if (z) {
            Log.v(TAG, "PositionEstimate: GNSS", new Object[0]);
            this.technology = 1L;
            long j2 = this.valueMask;
            this.valueMask = j2 | 8192;
            if (zEquals) {
                this.origin = 2;
            } else {
                this.origin = 1;
            }
            this.valueMask = j2 | 134225920;
            Bundle extras = location.getExtras();
            if (extras != null) {
                int i = extras.getInt(KEY_SATELLITES, -1);
                if (i >= 0) {
                    this.gnssUsedSatelliteCount = i;
                    this.valueMask |= 16777216;
                }
                if (this.gnssUsedSatelliteCount >= 4) {
                    Log.v(TAG, "PositionEstimate: Adding technology SATELLITES", new Object[0]);
                    this.technology |= 32768;
                }
            }
        } else if ("network".equals(location.getProvider())) {
            this.technology = 6L;
            long j3 = this.valueMask;
            this.origin = 1;
            this.valueMask = j3 | 134225920;
        } else {
            Log.v(TAG, "PositionEstimate: unspecified technology", new Object[0]);
            this.technology = 0L;
            this.valueMask |= 8192;
        }
        Bundle extras2 = location.getExtras();
        if (extras2 == null || !extras2.containsKey("com.here.services.location:measurementId")) {
            return;
        }
        this.measurementId = extras2.getLong("com.here.services.location:measurementId");
        this.valueMask |= PlaybackStateCompat.ACTION_PREPARE_FROM_URI;
    }

    private boolean isValueSet(int i) {
        return (((long) i) & this.valueMask) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0080  */
    /* JADX WARN: Code duplicated, block: B:33:0x008e  */
    /* JADX WARN: Code duplicated, block: B:36:0x009b  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:51:0x00db  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:60:0x0101  */
    /* JADX WARN: Code duplicated, block: B:63:0x0110  */
    /* JADX WARN: Code duplicated, block: B:66:0x011f  */
    /* JADX WARN: Code duplicated, block: B:69:0x012e  */
    /* JADX WARN: Code duplicated, block: B:72:0x013d  */
    /* JADX WARN: Code duplicated, block: B:75:0x014c  */
    /* JADX WARN: Code duplicated, block: B:78:0x0162  */
    /* JADX WARN: Code duplicated, block: B:81:0x017f  */
    /* JADX WARN: Code duplicated, block: B:84:0x018e  */
    /* JADX WARN: Code duplicated, block: B:87:0x019d  */
    private static Bundle getExtras(Location location, PositionEstimate positionEstimate) {
        long j;
        long j2;
        long j3;
        Bundle bundle = new Bundle();
        long j4 = positionEstimate.source;
        if ((j4 & 1) != 0) {
            bundle.putLong(KEY_SOURCE, 1L);
        } else if ((j4 & 16) != 0) {
            bundle.putLong(KEY_SOURCE, 16L);
        } else if ((j4 & 2) != 0) {
            bundle.putLong(KEY_SOURCE, 2L);
        } else {
            if ((j4 & 16) != 0) {
                bundle.putLong(KEY_SOURCE, 16L);
            } else {
                j = 1;
                if ((j4 & 64) != 0) {
                    bundle.putLong(KEY_SOURCE, 64L);
                } else if ((j4 & 128) != 0) {
                    bundle.putLong(KEY_SOURCE, 128L);
                } else if ((j4 & 256) != 0) {
                    bundle.putLong(KEY_SOURCE, 256L);
                } else if ((j4 & 1024) != 0) {
                    bundle.putLong(KEY_SOURCE, 1024L);
                }
            }
            j2 = 4;
            if ((positionEstimate.technology & 4) != 0) {
                bundle.putString(EXTRA_KEY_LOCATION_TYPE, EXTRA_KEY_LOCATION_TYPE_VALUE_CELL);
            } else {
                j2 = 0;
            }
            if ((positionEstimate.technology & 8) != 0) {
                j2 |= 8;
                bundle.putString(EXTRA_KEY_LOCATION_TYPE, EXTRA_KEY_LOCATION_TYPE_VALUE_CELL);
            }
            if ((positionEstimate.technology & 16) != 0) {
                j2 |= 16;
                bundle.putString(EXTRA_KEY_LOCATION_TYPE, EXTRA_KEY_LOCATION_TYPE_VALUE_CELL);
            }
            if ((positionEstimate.technology & 1024) != 0) {
                j2 |= 1024;
                bundle.putString(EXTRA_KEY_LOCATION_TYPE, EXTRA_KEY_LOCATION_TYPE_VALUE_CELL);
            }
            if ((positionEstimate.technology & 2048) != 0) {
                j2 |= 2048;
                bundle.putString(EXTRA_KEY_LOCATION_TYPE, EXTRA_KEY_LOCATION_TYPE_VALUE_CELL);
            }
            if ((positionEstimate.technology & 4096) != 0) {
                j2 |= 4096;
                bundle.putString(EXTRA_KEY_LOCATION_TYPE, EXTRA_KEY_LOCATION_TYPE_VALUE_CELL);
            }
            if ((positionEstimate.technology & 2) != 0) {
                j2 |= 2;
                bundle.putString(EXTRA_KEY_LOCATION_TYPE, EXTRA_KEY_LOCATION_TYPE_VALUE_WIFI);
            }
            j3 = positionEstimate.technology;
            if ((j3 & 256) != 0) {
                j2 |= 256;
            }
            if ((j3 & j) != 0) {
                j2 |= j;
            }
            bundle.putLong(KEY_TECHNOLOGY, j2);
            if (positionEstimate.isValueSet(65536)) {
                bundle.putString(KEY_BUILDING_ID, positionEstimate.buildingId);
            }
            if (positionEstimate.isValueSet(32768)) {
                bundle.putInt(KEY_FLOOR_ID, positionEstimate.floorId);
            }
            if (positionEstimate.isValueSet(524288)) {
                bundle.putLong(KEY_TIME_SINCE_BOOT, positionEstimate.timeSinceBoot);
            }
            if (positionEstimate.isValueSet(131072)) {
                bundle.putLong("com.here.services.location:measurementId", positionEstimate.measurementId);
            }
            if (positionEstimate.isValueSet(262144)) {
                bundle.putString(KEY_BUILDING_NAME, positionEstimate.buildingName);
            }
            if (positionEstimate.isValueSet(2097152)) {
                bundle.putLong(KEY_WLAN_AP_COUNT, positionEstimate.wlanApCount);
            }
            if (positionEstimate.isValueSet(4194304)) {
                bundle.putLong(KEY_WLAN_AP_TIMESTAMP_UTC, positionEstimate.wlanApUtcTimeStamp);
                bundle.putLong(KEY_WLAN_AP_TIMESTAMP_SINCE_BOOT, positionEstimate.wlanApSinceBootTimeStamp);
            }
            if (positionEstimate.isValueSet(8388608)) {
                bundle.putInt(KEY_ACTIVITY_TYPE, positionEstimate.activityType);
                bundle.putDouble(KEY_ACTIVITY_CONFIDENCE, positionEstimate.activityConfidence);
            }
            bundle.putBoolean(KEY_IS_RELIABLE_FIX, positionEstimate.isReliableFix);
            if (positionEstimate.isValueSet(Value.GNSS_TIME)) {
                bundle.putLong(KEY_GNSS_TIME, positionEstimate.gnssTime);
            }
            if (positionEstimate.isValueSet(Value.ORIGIN)) {
                bundle.putInt(KEY_ORIGIN, positionEstimate.origin);
            }
            if (positionEstimate.isValueSet(Value.CELL_NETWORK_TYPE)) {
                bundle.putLong(KEY_CELL_NETWORK_TYPE, positionEstimate.cellNetworkType);
            }
            return bundle;
        }
        j = 1;
        j2 = 4;
        if ((positionEstimate.technology & 4) != 0) {
            bundle.putString(EXTRA_KEY_LOCATION_TYPE, EXTRA_KEY_LOCATION_TYPE_VALUE_CELL);
        } else {
            j2 = 0;
        }
        if ((positionEstimate.technology & 8) != 0) {
            j2 |= 8;
            bundle.putString(EXTRA_KEY_LOCATION_TYPE, EXTRA_KEY_LOCATION_TYPE_VALUE_CELL);
        }
        if ((positionEstimate.technology & 16) != 0) {
            j2 |= 16;
            bundle.putString(EXTRA_KEY_LOCATION_TYPE, EXTRA_KEY_LOCATION_TYPE_VALUE_CELL);
        }
        if ((positionEstimate.technology & 1024) != 0) {
            j2 |= 1024;
            bundle.putString(EXTRA_KEY_LOCATION_TYPE, EXTRA_KEY_LOCATION_TYPE_VALUE_CELL);
        }
        if ((positionEstimate.technology & 2048) != 0) {
            j2 |= 2048;
            bundle.putString(EXTRA_KEY_LOCATION_TYPE, EXTRA_KEY_LOCATION_TYPE_VALUE_CELL);
        }
        if ((positionEstimate.technology & 4096) != 0) {
            j2 |= 4096;
            bundle.putString(EXTRA_KEY_LOCATION_TYPE, EXTRA_KEY_LOCATION_TYPE_VALUE_CELL);
        }
        if ((positionEstimate.technology & 2) != 0) {
            j2 |= 2;
            bundle.putString(EXTRA_KEY_LOCATION_TYPE, EXTRA_KEY_LOCATION_TYPE_VALUE_WIFI);
        }
        j3 = positionEstimate.technology;
        if ((j3 & 256) != 0) {
            j2 |= 256;
        }
        if ((j3 & j) != 0) {
            j2 |= j;
        }
        bundle.putLong(KEY_TECHNOLOGY, j2);
        if (positionEstimate.isValueSet(65536)) {
            bundle.putString(KEY_BUILDING_ID, positionEstimate.buildingId);
        }
        if (positionEstimate.isValueSet(32768)) {
            bundle.putInt(KEY_FLOOR_ID, positionEstimate.floorId);
        }
        if (positionEstimate.isValueSet(524288)) {
            bundle.putLong(KEY_TIME_SINCE_BOOT, positionEstimate.timeSinceBoot);
        }
        if (positionEstimate.isValueSet(131072)) {
            bundle.putLong("com.here.services.location:measurementId", positionEstimate.measurementId);
        }
        if (positionEstimate.isValueSet(262144)) {
            bundle.putString(KEY_BUILDING_NAME, positionEstimate.buildingName);
        }
        if (positionEstimate.isValueSet(2097152)) {
            bundle.putLong(KEY_WLAN_AP_COUNT, positionEstimate.wlanApCount);
        }
        if (positionEstimate.isValueSet(4194304)) {
            bundle.putLong(KEY_WLAN_AP_TIMESTAMP_UTC, positionEstimate.wlanApUtcTimeStamp);
            bundle.putLong(KEY_WLAN_AP_TIMESTAMP_SINCE_BOOT, positionEstimate.wlanApSinceBootTimeStamp);
        }
        if (positionEstimate.isValueSet(8388608)) {
            bundle.putInt(KEY_ACTIVITY_TYPE, positionEstimate.activityType);
            bundle.putDouble(KEY_ACTIVITY_CONFIDENCE, positionEstimate.activityConfidence);
        }
        bundle.putBoolean(KEY_IS_RELIABLE_FIX, positionEstimate.isReliableFix);
        if (positionEstimate.isValueSet(Value.GNSS_TIME)) {
            bundle.putLong(KEY_GNSS_TIME, positionEstimate.gnssTime);
        }
        if (positionEstimate.isValueSet(Value.ORIGIN)) {
            bundle.putInt(KEY_ORIGIN, positionEstimate.origin);
        }
        if (positionEstimate.isValueSet(Value.CELL_NETWORK_TYPE)) {
            bundle.putLong(KEY_CELL_NETWORK_TYPE, positionEstimate.cellNetworkType);
        }
        return bundle;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PositionEstimate[");
        sb.append(String.format(Locale.US, "%.7f,%.7f", Double.valueOf(this.latitude), Double.valueOf(this.longitude)));
        sb.append(String.format(Locale.US, " acc=%.2f", Double.valueOf(this.horizontalCepUncertainty)));
        if (this.timestamp == 0) {
            sb.append(" ts=?!?");
        } else {
            sb.append(" ts=");
            sb.append(this.timestamp);
            sb.append("ms");
        }
        if (this.timeSinceBoot == 0) {
            sb.append(" tsb=?!?");
        } else {
            sb.append(" tsb=");
            sb.append(this.timeSinceBoot);
            sb.append("ms");
        }
        String str = this.buildingId;
        if (str != null) {
            sb.append(String.format(" bldngId=%s", str));
            if (this.floorId > 0) {
                sb.append(String.format(Locale.US, " flrId=%d", Integer.valueOf(this.floorId)));
            }
        }
        sb.append(']');
        return sb.toString();
    }
}
