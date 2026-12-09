package com.here.odnp.gnss;

import android.content.Context;
import android.location.GnssMeasurementRequest;
import com.here.odnp.util.SafeHandler;
import com.here.posclient.CellInfoParser$$ExternalSyntheticApiModelOutline0;

/* JADX INFO: loaded from: classes4.dex */
public class PlatformGnssManagerApi31 extends PlatformGnssManagerApi28 {
    PlatformGnssManagerApi31(Context context, SafeHandler safeHandler) {
        super(context, safeHandler);
    }

    @Override // com.here.odnp.gnss.PlatformGnssManagerApi28
    protected void registerGnssMeasurementsCallback() {
        GnssMeasurementRequest.Builder builderM = CellInfoParser$$ExternalSyntheticApiModelOutline0.m();
        builderM.setFullTracking(true);
        this.mLocationManager.registerGnssMeasurementsCallback(builderM.build(), this.mContext.getMainExecutor(), this.mGnssMeasurementsListener);
    }

    @Override // com.here.odnp.gnss.PlatformGnssManagerApi28
    protected void unregisterGnssMeasurementsCallback() {
        this.mLocationManager.unregisterGnssMeasurementsCallback(this.mGnssMeasurementsListener);
    }
}
