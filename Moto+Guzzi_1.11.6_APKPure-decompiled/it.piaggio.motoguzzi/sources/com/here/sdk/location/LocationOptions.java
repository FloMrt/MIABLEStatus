package com.here.sdk.location;

/* JADX INFO: loaded from: classes4.dex */
public final class LocationOptions {
    public CellularPositioningOptions cellularPositioningOptions;
    public NotificationOptions notificationOptions;
    public SatellitePositioningOptions satellitePositioningOptions;
    public SensorOptions sensorOptions;
    public WifiPositioningOptions wifiPositioningOptions;

    private static native LocationOptions make();

    private static native LocationOptions make(LocationAccuracy locationAccuracy);

    public LocationOptions() {
        LocationOptions locationOptionsMake = make();
        this.notificationOptions = locationOptionsMake.notificationOptions;
        this.sensorOptions = locationOptionsMake.sensorOptions;
        this.cellularPositioningOptions = locationOptionsMake.cellularPositioningOptions;
        this.satellitePositioningOptions = locationOptionsMake.satellitePositioningOptions;
        this.wifiPositioningOptions = locationOptionsMake.wifiPositioningOptions;
    }

    public LocationOptions(LocationAccuracy locationAccuracy) {
        LocationOptions locationOptionsMake = make(locationAccuracy);
        this.notificationOptions = locationOptionsMake.notificationOptions;
        this.sensorOptions = locationOptionsMake.sensorOptions;
        this.cellularPositioningOptions = locationOptionsMake.cellularPositioningOptions;
        this.satellitePositioningOptions = locationOptionsMake.satellitePositioningOptions;
        this.wifiPositioningOptions = locationOptionsMake.wifiPositioningOptions;
    }
}
