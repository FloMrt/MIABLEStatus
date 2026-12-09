package com.here.services.positioning.analytics;

import com.here.posclient.Status;
import com.here.posclient.analytics.PositioningCounters;
import com.here.posclient.analytics.Tracker;
import com.here.services.HereLocationApiClient;
import java.util.EnumSet;

/* JADX INFO: loaded from: classes4.dex */
public interface UsageTrackingApi {

    public interface Listener {
        void onPositioningCountersUpdated(PositioningCounters positioningCounters);
    }

    EnumSet<Tracker> getSupportedTrackers(HereLocationApiClient hereLocationApiClient);

    Status subscribe(HereLocationApiClient hereLocationApiClient, Listener listener, Tracker... trackerArr);
}
