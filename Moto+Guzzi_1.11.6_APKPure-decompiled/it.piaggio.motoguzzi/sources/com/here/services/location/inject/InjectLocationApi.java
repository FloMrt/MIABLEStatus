package com.here.services.location.inject;

import android.location.Location;
import com.here.services.HereLocationApiClient;
import com.here.services.location.LocationApi;
import com.here.services.location.LocationListener;

/* JADX INFO: loaded from: classes4.dex */
public interface InjectLocationApi extends LocationApi {
    boolean injectLocation(HereLocationApiClient hereLocationApiClient, Location location);

    boolean startInjectionUpdates(HereLocationApiClient hereLocationApiClient, LocationListener locationListener);

    void stopInjectionUpdates(HereLocationApiClient hereLocationApiClient, LocationListener locationListener);
}
