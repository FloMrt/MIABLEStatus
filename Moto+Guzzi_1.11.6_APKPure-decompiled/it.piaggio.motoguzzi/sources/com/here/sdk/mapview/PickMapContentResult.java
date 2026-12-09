package com.here.sdk.mapview;

import com.here.NativeBase;
import com.here.sdk.core.CountryCode;
import com.here.sdk.core.GeoCoordinates;
import com.here.sdk.core.LocalizedText;
import com.here.sdk.core.PickedPlace;
import com.here.sdk.traffic.TrafficIncidentBase;
import com.here.sdk.traffic.TrafficIncidentImpact;
import com.here.sdk.traffic.TrafficIncidentType;
import com.here.sdk.transport.VehicleRestriction;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class PickMapContentResult extends NativeBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public native List<PickedPlace> getPickedPlaces();

    public native List<TrafficIncidentResult> getTrafficIncidents();

    public native List<VehicleRestrictionResult> getVehicleRestrictions();

    public static final class VehicleRestrictionResult {
        public GeoCoordinates coordinates;
        public CountryCode countryCode;
        public VehicleRestriction vehicleRestriction;

        public VehicleRestrictionResult(GeoCoordinates geoCoordinates, VehicleRestriction vehicleRestriction) {
            this.coordinates = geoCoordinates;
            this.vehicleRestriction = vehicleRestriction;
            this.countryCode = null;
        }

        public VehicleRestrictionResult(GeoCoordinates geoCoordinates, CountryCode countryCode, VehicleRestriction vehicleRestriction) {
            this.coordinates = geoCoordinates;
            this.countryCode = countryCode;
            this.vehicleRestriction = vehicleRestriction;
        }
    }

    public static final class TrafficIncidentResult extends NativeBase implements TrafficIncidentBase {
        /* JADX INFO: Access modifiers changed from: private */
        public static native void disposeNativeHandle(long j);

        public native GeoCoordinates getCoordinates();

        @Override // com.here.sdk.traffic.TrafficIncidentBase
        public native LocalizedText getDescription();

        @Override // com.here.sdk.traffic.TrafficIncidentBase
        public native Date getEndTime();

        @Override // com.here.sdk.traffic.TrafficIncidentBase
        public native TrafficIncidentImpact getImpact();

        public native String getOriginalId();

        @Override // com.here.sdk.traffic.TrafficIncidentBase
        public native Date getStartTime();

        @Override // com.here.sdk.traffic.TrafficIncidentBase
        public native TrafficIncidentType getType();

        protected TrafficIncidentResult(long j, Object obj) {
            super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.PickMapContentResult.TrafficIncidentResult.1
                @Override // com.here.NativeBase.Disposer
                public void disposeNative(long j2) {
                    TrafficIncidentResult.disposeNativeHandle(j2);
                }
            });
        }
    }

    protected PickMapContentResult(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.PickMapContentResult.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                PickMapContentResult.disposeNativeHandle(j2);
            }
        });
    }
}
