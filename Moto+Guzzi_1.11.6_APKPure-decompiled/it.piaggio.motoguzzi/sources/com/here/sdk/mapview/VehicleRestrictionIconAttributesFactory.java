package com.here.sdk.mapview;

import com.here.NativeBase;
import com.here.sdk.core.CountryCode;
import com.here.sdk.transport.VehicleRestriction;

/* JADX INFO: loaded from: classes4.dex */
final class VehicleRestrictionIconAttributesFactory extends NativeBase {
    public static native IconProviderInternal.VehicleRestrictionIconAttributes createVehicleRestrictionIconAttributes(VehicleRestriction vehicleRestriction, CountryCode countryCode);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    protected VehicleRestrictionIconAttributesFactory(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.VehicleRestrictionIconAttributesFactory.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                VehicleRestrictionIconAttributesFactory.disposeNativeHandle(j2);
            }
        });
    }
}
