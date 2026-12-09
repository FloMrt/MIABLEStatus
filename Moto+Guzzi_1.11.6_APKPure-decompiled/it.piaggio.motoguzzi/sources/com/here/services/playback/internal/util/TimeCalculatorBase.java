package com.here.services.playback.internal.util;

import com.here.odnp.util.TimeManager;

/* JADX INFO: loaded from: classes4.dex */
public abstract class TimeCalculatorBase {
    public abstract void doFastForwardAdjustments(long j);

    public abstract long getAdjustedCurrentTimeMillis(long j);

    public abstract long getAdjustedTimeSinceBoot(long j);

    public static long timeSinceBootDiff(long j) {
        return Math.max(0L, j - TimeManager.timeSinceBoot());
    }
}
