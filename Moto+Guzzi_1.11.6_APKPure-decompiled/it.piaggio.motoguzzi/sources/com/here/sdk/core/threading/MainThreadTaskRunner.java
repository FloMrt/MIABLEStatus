package com.here.sdk.core.threading;

import android.os.Handler;
import android.os.Looper;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
class MainThreadTaskRunner implements TaskHandle {
    private Handler mHandler;
    private final java.lang.Runnable mRunnable;
    private final int PENDING = 0;
    private final int RUNNING = 1;
    private final int DONE = 2;
    private final int CANCELLED = 3;
    private AtomicInteger mState = new AtomicInteger(0);

    private MainThreadTaskRunner(final Runnable runnable) {
        this.mRunnable = new java.lang.Runnable() { // from class: com.here.sdk.core.threading.MainThreadTaskRunner$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m829lambda$new$0$comheresdkcorethreadingMainThreadTaskRunner(runnable);
            }
        };
    }

    /* JADX INFO: renamed from: lambda$new$0$com-here-sdk-core-threading-MainThreadTaskRunner, reason: not valid java name */
    /* synthetic */ void m829lambda$new$0$comheresdkcorethreadingMainThreadTaskRunner(Runnable runnable) {
        if (this.mState.compareAndSet(0, 1)) {
            runnable.run();
            this.mState.compareAndSet(1, 2);
        }
    }

    private void runTask() {
        this.mRunnable.run();
    }

    private void post(long j) {
        Handler handler = new Handler(Looper.getMainLooper());
        this.mHandler = handler;
        if (j != 0) {
            handler.postDelayed(this.mRunnable, j);
        } else {
            handler.post(this.mRunnable);
        }
    }

    public static MainThreadTaskRunner run(Runnable runnable) {
        if (Objects.equals(Looper.myLooper(), Looper.getMainLooper())) {
            MainThreadTaskRunner mainThreadTaskRunner = new MainThreadTaskRunner(runnable);
            mainThreadTaskRunner.runTask();
            return mainThreadTaskRunner;
        }
        return post(runnable, 0L);
    }

    public static MainThreadTaskRunner post(Runnable runnable, long j) {
        MainThreadTaskRunner mainThreadTaskRunner = new MainThreadTaskRunner(runnable);
        mainThreadTaskRunner.post(j);
        return mainThreadTaskRunner;
    }

    @Override // com.here.sdk.core.threading.TaskHandle
    public boolean cancel() {
        Handler handler;
        if (this.mState.get() == 3) {
            return false;
        }
        if (this.mState.compareAndSet(0, 3) && (handler = this.mHandler) != null) {
            handler.removeCallbacks(this.mRunnable);
        }
        this.mState.compareAndSet(1, 3);
        return isCancelled();
    }

    @Override // com.here.sdk.core.threading.TaskHandle
    public boolean isFinished() {
        return this.mState.get() == 2 || this.mState.get() == 3;
    }

    @Override // com.here.sdk.core.threading.TaskHandle
    public boolean isCancelled() {
        return this.mState.get() == 3;
    }
}
