package com.here.odnp.util;

import android.os.Looper;

/* JADX INFO: loaded from: classes4.dex */
public class MasterThread {
    private static final String TAG = "MasterThread";
    private static final boolean WORKER = true;
    private static MasterThread mInstance;

    public static synchronized MasterThread getInstance() {
        if (mInstance == null) {
            mInstance = new WorkerMasterThread();
        }
        return mInstance;
    }

    MasterThread() {
        Log.v(TAG, TAG, new Object[0]);
    }

    public void start() {
        Log.v(TAG, "start", new Object[0]);
    }

    public void stop() {
        Log.v(TAG, "stop", new Object[0]);
    }

    public Looper getLooper() {
        return Looper.getMainLooper();
    }
}
