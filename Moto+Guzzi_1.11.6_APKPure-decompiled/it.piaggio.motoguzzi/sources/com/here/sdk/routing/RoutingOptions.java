package com.here.sdk.routing;

import com.here.sdk.transport.TransportMode;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class RoutingOptions {
    public TransportMode transportMode = TransportMode.CAR;
    public int occupantsNumber = 1;
    public CommonRouteOptions commonRouteOptions = new CommonRouteOptions();
    public VehicleSpecification vehicle = null;
    public ElectricVehicleOptions evOptions = null;
    public TransportedCargo transportedCargo = null;
    public double walkSpeedInMetersPerSecond = 1.0d;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RoutingOptions)) {
            return false;
        }
        RoutingOptions routingOptions = (RoutingOptions) obj;
        return Objects.equals(this.transportMode, routingOptions.transportMode) && this.occupantsNumber == routingOptions.occupantsNumber && Objects.equals(this.commonRouteOptions, routingOptions.commonRouteOptions) && Objects.equals(this.vehicle, routingOptions.vehicle) && Objects.equals(this.evOptions, routingOptions.evOptions) && Objects.equals(this.transportedCargo, routingOptions.transportedCargo) && Double.compare(this.walkSpeedInMetersPerSecond, routingOptions.walkSpeedInMetersPerSecond) == 0;
    }

    public int hashCode() {
        TransportMode transportMode = this.transportMode;
        int iHashCode = (((217 + (transportMode != null ? transportMode.hashCode() : 0)) * 31) + this.occupantsNumber) * 31;
        CommonRouteOptions commonRouteOptions = this.commonRouteOptions;
        int iHashCode2 = (iHashCode + (commonRouteOptions != null ? commonRouteOptions.hashCode() : 0)) * 31;
        VehicleSpecification vehicleSpecification = this.vehicle;
        int iHashCode3 = (iHashCode2 + (vehicleSpecification != null ? vehicleSpecification.hashCode() : 0)) * 31;
        ElectricVehicleOptions electricVehicleOptions = this.evOptions;
        int iHashCode4 = (iHashCode3 + (electricVehicleOptions != null ? electricVehicleOptions.hashCode() : 0)) * 31;
        TransportedCargo transportedCargo = this.transportedCargo;
        return ((iHashCode4 + (transportedCargo != null ? transportedCargo.hashCode() : 0)) * 31) + ((int) (Double.doubleToLongBits(this.walkSpeedInMetersPerSecond) ^ (Double.doubleToLongBits(this.walkSpeedInMetersPerSecond) >>> 32)));
    }
}
