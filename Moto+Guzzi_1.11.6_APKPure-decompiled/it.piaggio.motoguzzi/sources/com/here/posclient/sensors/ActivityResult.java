package com.here.posclient.sensors;

import android.os.SystemClock;
import com.here.posclient.ActivityType;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityResult {
    private final int mConfidence;
    private final long mElapsedRealtimeMs;
    private final int mRawType;

    public interface Listener {
        void onActivityDetected(ActivityResult activityResult);
    }

    protected static int clampConfidence(int i) {
        if (i < 0) {
            return 0;
        }
        if (i > 100) {
            return 100;
        }
        return i;
    }

    public abstract int getTypeValue();

    protected ActivityResult(int i, int i2, long j) {
        this.mRawType = i;
        this.mConfidence = clampConfidence(i2);
        this.mElapsedRealtimeMs = j;
    }

    public int getConfidence() {
        return this.mConfidence;
    }

    public ActivityType getType() {
        return ActivityType.fromInt(getTypeValue());
    }

    public long getElapsedRealtimeMillis() {
        return this.mElapsedRealtimeMs;
    }

    protected int getRawType() {
        return this.mRawType;
    }

    protected static String posClnTypeString(ActivityType activityType) {
        if (activityType == null) {
            return ActivityType.Unknown.name();
        }
        return activityType.name();
    }

    protected long getAgeInSeconds() {
        return TimeUnit.MILLISECONDS.toSeconds(SystemClock.elapsedRealtime() - this.mElapsedRealtimeMs);
    }

    public String toString() {
        return " type: " + getType() + " prb: " + getConfidence() + "% age: " + getAgeInSeconds() + "s";
    }
}
