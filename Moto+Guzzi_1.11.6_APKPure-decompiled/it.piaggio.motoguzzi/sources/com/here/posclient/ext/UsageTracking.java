package com.here.posclient.ext;

import com.here.odnp.util.Log;
import com.here.posclient.Status;
import com.here.posclient.analytics.Tracker;
import com.here.posclient.analytics.UsageTrackingListener;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashSet;

/* JADX INFO: loaded from: classes4.dex */
public class UsageTracking {
    private static final String TAG = "posclient.ext.UsageTracking";

    private static native int subscribe(UsageTrackingListener usageTrackingListener, long j);

    private static native long supportedTrackers();

    public static native int unsubscribe();

    private UsageTracking() {
    }

    public static EnumSet<Tracker> getSupportedTrackers() {
        return trackersFromBitmask(supportedTrackers());
    }

    public static Status subscribe(UsageTrackingListener usageTrackingListener, Tracker... trackerArr) {
        long jTrackersToBitmask = trackersToBitmask(trackerArr);
        if (jTrackersToBitmask == 0) {
            return Status.UsageError;
        }
        return Status.fromInt(subscribe(usageTrackingListener, jTrackersToBitmask));
    }

    private static long trackersToBitmask(Tracker[] trackerArr) {
        Log.v(TAG, "trackersToBitmask: trackers.length: %d", Integer.valueOf(trackerArr.length));
        long j = 0;
        for (Tracker tracker : trackerArr) {
            if (tracker == null) {
                return 0L;
            }
            j |= tracker.mValue;
        }
        return j;
    }

    private static EnumSet<Tracker> trackersFromBitmask(long j) {
        Log.v(TAG, "trackersToBitmask: trackers: 0x%s", Long.toHexString(j));
        if (j == 0) {
            return EnumSet.noneOf(Tracker.class);
        }
        HashSet hashSet = new HashSet();
        for (Tracker tracker : Tracker.values()) {
            if ((tracker.mValue & j) == tracker.mValue) {
                hashSet.add(tracker);
            }
        }
        return EnumSet.copyOf((Collection) hashSet);
    }
}
