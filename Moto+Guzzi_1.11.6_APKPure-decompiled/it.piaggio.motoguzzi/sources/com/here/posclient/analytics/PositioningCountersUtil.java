package com.here.posclient.analytics;

import android.os.Bundle;
import com.here.odnp.util.Log;

/* JADX INFO: loaded from: classes4.dex */
public class PositioningCountersUtil {
    static final String POS_MODE_HYBRID = "hybrid";
    static final String POS_MODE_OFFLINE = "offline";
    static final String POS_MODE_ONLINE = "online";
    static final String POS_NAMESPACE = "positioning";
    static final String POS_SEPARATOR = "-";
    static final String POS_SESSION_OUTDOOR = "outdoor";
    static final String POS_VALUE_BUILDING_AWARE = "buildingAwareCount";
    static final String POS_VALUE_CELL_BASED = "cellBasedCount";
    static final String POS_VALUE_ERRORS = "errorCount";
    static final String POS_VALUE_ESTIMATES = "estimates";
    static final String POS_VALUE_EXTERNALS = "externals";
    static final String POS_VALUE_FALLBACKS = "fallbacks";
    static final String POS_VALUE_FLOOR_AWARE = "floorAwareCount";
    static final String POS_VALUE_ONLINES = "onlineCount";
    static final String POS_VALUE_UPDATES = "updates";
    static final String POS_VALUE_WLAN_BASED = "wlanBasedCount";
    private static final String TAG = "posclient.analytics.PositioningCountersUtil";

    public static String getSessionName(PositioningCounters positioningCounters) {
        if (positioningCounters == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder("positioning-");
        int i = positioningCounters.event;
        if (i == 111) {
            sb.append("online-outdoor");
        } else if (i == 121) {
            sb.append("hybrid-outdoor");
        } else if (i == 131) {
            sb.append("offline-outdoor");
        } else {
            Log.e(TAG, "getSessionName: unknown pos event type: %d", Integer.valueOf(positioningCounters.event));
            return null;
        }
        return sb.toString();
    }

    public static Bundle convertToAnalyticsBundle(PositioningCounters positioningCounters) {
        if (positioningCounters == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        if (positioningCounters.updates > 0) {
            bundle.putLong(POS_VALUE_UPDATES, positioningCounters.updates);
        }
        if (positioningCounters.updateErrors > 0) {
            bundle.putLong(POS_VALUE_ERRORS, positioningCounters.updateErrors);
        }
        if (positioningCounters.fallbacks > 0) {
            bundle.putLong(POS_VALUE_FALLBACKS, positioningCounters.fallbacks);
        }
        if (positioningCounters.estimates > 0) {
            bundle.putLong(POS_VALUE_ESTIMATES, positioningCounters.estimates);
        }
        if (positioningCounters.externals > 0) {
            bundle.putLong(POS_VALUE_EXTERNALS, positioningCounters.externals);
        }
        if (positioningCounters.withBuilding > 0) {
            bundle.putLong(POS_VALUE_BUILDING_AWARE, positioningCounters.withBuilding);
        }
        if (positioningCounters.withFloor > 0) {
            bundle.putLong(POS_VALUE_FLOOR_AWARE, positioningCounters.withFloor);
        }
        if (positioningCounters.byCell > 0) {
            bundle.putLong(POS_VALUE_CELL_BASED, positioningCounters.byCell);
        }
        if (positioningCounters.byWlan > 0) {
            bundle.putLong(POS_VALUE_WLAN_BASED, positioningCounters.byWlan);
        }
        if (positioningCounters.onlines > 0) {
            bundle.putLong(POS_VALUE_ONLINES, positioningCounters.onlines);
        }
        return bundle;
    }
}
