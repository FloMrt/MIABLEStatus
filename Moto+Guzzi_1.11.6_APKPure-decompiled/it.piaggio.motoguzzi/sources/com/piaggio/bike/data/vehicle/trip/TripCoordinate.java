package com.piaggio.bike.data.vehicle.trip;

import kotlin.Metadata;

/* JADX INFO: compiled from: Pojo.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/piaggio/bike/data/vehicle/trip/TripCoordinate;", "", "timestamp", "", "latitude", "longitude", "altitude", "<init>", "(DDDD)V", "getTimestamp", "()D", "getLatitude", "getLongitude", "getAltitude", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TripCoordinate {
    private final double altitude;
    private final double latitude;
    private final double longitude;
    private final double timestamp;

    public TripCoordinate(double d, double d2, double d3, double d4) {
        this.timestamp = d;
        this.latitude = d2;
        this.longitude = d3;
        this.altitude = d4;
    }

    public final double getTimestamp() {
        return this.timestamp;
    }

    public final double getLatitude() {
        return this.latitude;
    }

    public final double getLongitude() {
        return this.longitude;
    }

    public final double getAltitude() {
        return this.altitude;
    }
}
