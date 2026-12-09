package com.here.odnp.util;

import android.content.Context;
import android.os.PowerManager;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes4.dex */
public class WakeLock {
    private static final String TAG = "odnp.util.WakeLock";
    private static final String WAKELOCK_TAG = "odnp:WakeLock";
    private long mAcquiredTime;
    private final PowerManager.WakeLock mWakeLock;

    public WakeLock(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("context is null");
        }
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) context.getSystemService("power")).newWakeLock(1, WAKELOCK_TAG);
        this.mWakeLock = wakeLockNewWakeLock;
        wakeLockNewWakeLock.setReferenceCounted(false);
    }

    public void acquire() {
        if (this.mWakeLock.isHeld()) {
            return;
        }
        this.mWakeLock.acquire();
        this.mAcquiredTime = SystemClock.elapsedRealtime();
    }

    public void release() {
        if (this.mWakeLock.isHeld()) {
            Log.v(TAG, "WakeLock held for: %d ms", Long.valueOf(SystemClock.elapsedRealtime() - this.mAcquiredTime));
            this.mWakeLock.release();
        }
    }
}
