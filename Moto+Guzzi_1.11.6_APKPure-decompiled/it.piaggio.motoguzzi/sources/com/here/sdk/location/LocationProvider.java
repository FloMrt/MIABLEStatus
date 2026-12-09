package com.here.sdk.location;

import android.location.Location;
import com.here.services.location.hybrid.HybridLocationApi;

/* JADX INFO: loaded from: classes4.dex */
interface LocationProvider {
    HybridLocationApi getHybridLocationProvider();

    Location getLastKnownLocation();

    boolean startLocationUpdates(LocationOptions locationOptions);

    void stopLocationUpdates();
}
