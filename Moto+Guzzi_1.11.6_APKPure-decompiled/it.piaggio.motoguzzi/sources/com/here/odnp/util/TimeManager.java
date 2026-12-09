package com.here.odnp.util;

/* JADX INFO: loaded from: classes4.dex */
public class TimeManager {
    private static final String TAG = "odnp.util.TimeManager";
    private static ITimeManager mTimeManager;

    private TimeManager() {
    }

    public static long timeSinceBoot() {
        return getTimeManager().timeSinceBoot();
    }

    public static long currentTimeMillis() {
        return getTimeManager().currentTimeMillis();
    }

    public static long uptimeMillis() {
        return getTimeManager().uptimeMillis();
    }

    public static synchronized void setTimeManager(ITimeManager iTimeManager) {
        Log.i(TAG, "setTimeManager", new Object[0]);
        mTimeManager = iTimeManager;
    }

    private static synchronized ITimeManager getTimeManager() {
        if (mTimeManager == null) {
            setTimeManager(new PlatformTimeManager());
        }
        return mTimeManager;
    }
}
