package com.here.services.location.hybrid;

import android.content.Context;
import android.os.Looper;
import com.here.odnp.util.Log;
import com.here.services.HereLocationApiClient;
import com.here.services.location.LocationListener;
import com.here.services.location.LocationProviderBase;
import com.here.services.location.internal.IPositioning;
import com.here.services.location.internal.ListenerProxy;

/* JADX INFO: loaded from: classes4.dex */
public class HybridLocationProvider extends LocationProviderBase implements HybridLocationApi {
    private static final String TAG = "services.location.hybrid.HybridLocationProvider";

    public HybridLocationProvider(Context context) {
    }

    @Override // com.here.services.location.hybrid.HybridLocationApi
    public boolean requestSingleUpdate(HereLocationApiClient hereLocationApiClient, HybridLocationApi.Options options, LocationListener locationListener) {
        IPositioning positioning = getPositioning(hereLocationApiClient);
        if (positioning == null) {
            Log.e(TAG, "requestSingleUpdate: IPositioning is null", new Object[0]);
            return false;
        }
        return positioning.requestSingleUpdate(options.build(), new ListenerProxy(locationListener));
    }

    @Override // com.here.services.location.hybrid.HybridLocationApi
    public boolean startLocationUpdates(HereLocationApiClient hereLocationApiClient, HybridLocationApi.Options options, LocationListener locationListener) {
        return startLocationUpdates(hereLocationApiClient, options, locationListener, null);
    }

    @Override // com.here.services.location.hybrid.HybridLocationApi
    public synchronized boolean startLocationUpdates(HereLocationApiClient hereLocationApiClient, HybridLocationApi.Options options, LocationListener locationListener, Looper looper) {
        IPositioning positioning = getPositioning(hereLocationApiClient);
        if (positioning == null) {
            Log.e(TAG, "startLocationUpdates: IPositioning is null", new Object[0]);
            return false;
        }
        ListenerProxy listenerProxy = this.mListenerProxies.get(locationListener);
        if (listenerProxy == null) {
            listenerProxy = new ListenerProxy(locationListener, looper);
            this.mListenerProxies.put(locationListener, listenerProxy);
        }
        if (positioning.startPositionUpdates(options.build(), listenerProxy)) {
            return true;
        }
        this.mListenerProxies.remove(locationListener);
        return false;
    }
}
