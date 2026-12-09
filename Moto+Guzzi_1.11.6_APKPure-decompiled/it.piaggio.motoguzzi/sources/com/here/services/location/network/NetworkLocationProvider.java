package com.here.services.location.network;

import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import com.here.odnp.util.Log;
import com.here.posclient.ActivityType;
import com.here.posclient.sensors.GeneralActivityResult;
import com.here.services.HereLocationApiClient;
import com.here.services.activity.RecognizedActivity;
import com.here.services.location.LocationListener;
import com.here.services.location.LocationProviderBase;
import com.here.services.location.internal.IPositioning;
import com.here.services.location.internal.ListenerProxy;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class NetworkLocationProvider extends LocationProviderBase implements NetworkLocationApi {
    private static final String TAG = "services.location.network.NetworkLocationProvider";

    public NetworkLocationProvider(Context context) {
    }

    @Override // com.here.services.location.network.NetworkLocationApi
    public boolean requestSingleUpdate(HereLocationApiClient hereLocationApiClient, NetworkLocationApi.Options options, LocationListener locationListener) {
        IPositioning positioning = getPositioning(hereLocationApiClient);
        if (positioning == null) {
            Log.e(TAG, "requestSingleUpdate: IPositioning is null", new Object[0]);
            return false;
        }
        return positioning.requestSingleUpdate(options.build(), new ListenerProxy(locationListener));
    }

    @Override // com.here.services.location.network.NetworkLocationApi
    public synchronized boolean startLocationUpdates(HereLocationApiClient hereLocationApiClient, NetworkLocationApi.Options options, LocationListener locationListener) {
        return startLocationUpdates(hereLocationApiClient, options, locationListener, null);
    }

    @Override // com.here.services.location.network.NetworkLocationApi
    public synchronized boolean startLocationUpdates(HereLocationApiClient hereLocationApiClient, NetworkLocationApi.Options options, LocationListener locationListener, Looper looper) {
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

    @Override // com.here.services.location.network.NetworkLocationApi
    public boolean injectActivityRecognition(HereLocationApiClient hereLocationApiClient, List<RecognizedActivity> list) {
        IPositioning positioning = getPositioning(hereLocationApiClient);
        if (positioning == null) {
            Log.e(TAG, "injectActivityRecognition: IPositioning is null", new Object[0]);
            return false;
        }
        return positioning.injectActivity(getMostProbableActivity(list));
    }

    private GeneralActivityResult getMostProbableActivity(List<RecognizedActivity> list) {
        if (list != null && list.size() > 0) {
            RecognizedActivity recognizedActivity = null;
            for (RecognizedActivity recognizedActivity2 : list) {
                if (recognizedActivity == null || recognizedActivity.getConfidence() < recognizedActivity2.getConfidence()) {
                    recognizedActivity = recognizedActivity2;
                }
            }
            return new GeneralActivityResult(recognizedActivity.getActivityType() == RecognizedActivity.ActivityType.Stationary ? ActivityType.Stationary : ActivityType.Unknown, recognizedActivity.getConfidence(), recognizedActivity.getElapsedRealTimeMs());
        }
        return new GeneralActivityResult(ActivityType.Unknown, 1.0f, SystemClock.elapsedRealtime());
    }
}
