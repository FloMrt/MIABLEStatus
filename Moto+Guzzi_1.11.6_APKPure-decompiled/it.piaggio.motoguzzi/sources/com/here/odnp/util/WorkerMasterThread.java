package com.here.odnp.util;

import android.os.HandlerThread;
import android.os.Looper;

/* JADX INFO: loaded from: classes4.dex */
final class WorkerMasterThread extends MasterThread {
    private static final String TAG = "WorkerMasterThread";
    private HandlerThread mHandlerThread;

    private static class TraceHandlerThread extends HandlerThread {
        @Override // android.os.HandlerThread
        protected void onLooperPrepared() {
        }

        TraceHandlerThread(String str) {
            super(str);
        }

        TraceHandlerThread(String str, int i) {
            super(str, i);
        }
    }

    WorkerMasterThread() {
        Log.v(TAG, TAG, new Object[0]);
    }

    @Override // com.here.odnp.util.MasterThread
    public synchronized void start() {
        if (this.mHandlerThread == null) {
            Log.v(TAG, "start", new Object[0]);
            TraceHandlerThread traceHandlerThread = new TraceHandlerThread("MasterThread");
            this.mHandlerThread = traceHandlerThread;
            traceHandlerThread.start();
        }
    }

    @Override // com.here.odnp.util.MasterThread
    public synchronized void stop() {
        HandlerThread handlerThread = this.mHandlerThread;
        if (handlerThread != null) {
            handlerThread.quit();
            this.mHandlerThread = null;
        }
    }

    @Override // com.here.odnp.util.MasterThread
    public synchronized Looper getLooper() {
        HandlerThread handlerThread = this.mHandlerThread;
        if (handlerThread == null) {
            throw new IllegalStateException("WorkerMasterThread not initialized");
        }
        if (!handlerThread.isAlive()) {
            throw new IllegalStateException("WorkerMasterThread not alive");
        }
        return this.mHandlerThread.getLooper();
    }
}
