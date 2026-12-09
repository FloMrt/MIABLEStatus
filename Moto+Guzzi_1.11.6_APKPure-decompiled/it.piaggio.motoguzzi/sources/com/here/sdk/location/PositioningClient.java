package com.here.sdk.location;

import android.location.Location;
import androidx.car.app.hardware.CarHardwareManager;

/* JADX INFO: loaded from: classes4.dex */
interface PositioningClient extends PositioningClientAndroid {
    @Override // com.here.sdk.location.PositioningClientAndroid
    void disableVehicleSensors();

    @Override // com.here.sdk.location.PositioningClientAndroid
    void enableVehicleSensors(CarHardwareManager carHardwareManager);

    Location getLastKnownLocation();

    void restart();

    void setLastKnownLocationPersistent(boolean z);

    boolean start(PositioningClientListener positioningClientListener);

    void stop();
}
