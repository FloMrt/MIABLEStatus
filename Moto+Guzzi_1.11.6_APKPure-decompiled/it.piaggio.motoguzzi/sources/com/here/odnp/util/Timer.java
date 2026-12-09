package com.here.odnp.util;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes4.dex */
public class Timer {
    private Handler mHandler;
    private final Object mToken = new Object();

    public static abstract class Task implements Runnable {
        private final Timer mTimer;

        public void beforeSchedule() {
        }

        public Task(Timer timer) {
            this.mTimer = timer;
        }

        public void cancel() {
            if (this.mTimer.mHandler != null) {
                this.mTimer.mHandler.removeCallbacks(this);
                return;
            }
            throw new IllegalStateException("Timer start not called");
        }
    }

    public synchronized void start() {
        if (this.mHandler == null) {
            this.mHandler = new Handler(MasterThread.getInstance().getLooper());
        }
    }

    public synchronized void start(Looper looper) {
        if (this.mHandler == null) {
            this.mHandler = new Handler(looper);
        }
    }

    public synchronized void stop() {
        cancel();
        this.mHandler = null;
    }

    public boolean schedule(Task task, long j) {
        task.beforeSchedule();
        return this.mHandler.postAtTime(task, this.mToken, SystemClock.uptimeMillis() + j);
    }

    public void cancel() {
        this.mHandler.removeCallbacksAndMessages(this.mToken);
    }
}
