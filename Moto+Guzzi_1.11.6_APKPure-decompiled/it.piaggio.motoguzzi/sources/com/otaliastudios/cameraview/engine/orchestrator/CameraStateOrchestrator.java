package com.otaliastudios.cameraview.engine.orchestrator;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes4.dex */
public class CameraStateOrchestrator extends CameraOrchestrator {
    private CameraState mCurrentState;
    private int mStateChangeCount;
    private CameraState mTargetState;

    public CameraStateOrchestrator(CameraOrchestrator.Callback callback) {
        super(callback);
        this.mCurrentState = CameraState.OFF;
        this.mTargetState = CameraState.OFF;
        this.mStateChangeCount = 0;
    }

    public CameraState getCurrentState() {
        return this.mCurrentState;
    }

    public CameraState getTargetState() {
        return this.mTargetState;
    }

    public boolean hasPendingStateChange() {
        synchronized (this.mJobsLock) {
            for (CameraOrchestrator.Job<?> job : this.mJobs) {
                if (job.name.contains(" >> ") || job.name.contains(" << ")) {
                    if (!job.source.getTask().isComplete()) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    public <T> Task<T> scheduleStateChange(final CameraState cameraState, final CameraState cameraState2, boolean z, final Callable<Task<T>> callable) {
        String str;
        final int i = this.mStateChangeCount + 1;
        this.mStateChangeCount = i;
        this.mTargetState = cameraState2;
        boolean zIsAtLeast = cameraState2.isAtLeast(cameraState);
        final boolean z2 = !zIsAtLeast;
        if (!zIsAtLeast) {
            str = cameraState.name() + " << " + cameraState2.name();
        } else {
            str = cameraState.name() + " >> " + cameraState2.name();
        }
        final String str2 = str;
        return schedule(str2, z, new Callable<Task<T>>() { // from class: com.otaliastudios.cameraview.engine.orchestrator.CameraStateOrchestrator.2
            @Override // java.util.concurrent.Callable
            public Task<T> call() throws Exception {
                if (CameraStateOrchestrator.this.getCurrentState() != cameraState) {
                    CameraOrchestrator.LOG.w(str2.toUpperCase(), "- State mismatch, aborting. current:", CameraStateOrchestrator.this.getCurrentState(), "from:", cameraState, "to:", cameraState2);
                    return Tasks.forCanceled();
                }
                return ((Task) callable.call()).continueWithTask(CameraStateOrchestrator.this.mCallback.getJobWorker(str2).getExecutor(), new Continuation<T, Task<T>>() { // from class: com.otaliastudios.cameraview.engine.orchestrator.CameraStateOrchestrator.2.1
                    @Override // com.google.android.gms.tasks.Continuation
                    public Task<T> then(Task<T> task) {
                        if (!task.isSuccessful() && !z2) {
                            return task;
                        }
                        CameraStateOrchestrator.this.mCurrentState = cameraState2;
                        return task;
                    }
                });
            }
        }).addOnCompleteListener(new OnCompleteListener<T>() { // from class: com.otaliastudios.cameraview.engine.orchestrator.CameraStateOrchestrator.1
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public void onComplete(Task<T> task) {
                if (i == CameraStateOrchestrator.this.mStateChangeCount) {
                    CameraStateOrchestrator cameraStateOrchestrator = CameraStateOrchestrator.this;
                    cameraStateOrchestrator.mTargetState = cameraStateOrchestrator.mCurrentState;
                }
            }
        });
    }

    public Task<Void> scheduleStateful(String str, final CameraState cameraState, final Runnable runnable) {
        return schedule(str, true, new Runnable() { // from class: com.otaliastudios.cameraview.engine.orchestrator.CameraStateOrchestrator.3
            @Override // java.lang.Runnable
            public void run() {
                if (CameraStateOrchestrator.this.getCurrentState().isAtLeast(cameraState)) {
                    runnable.run();
                }
            }
        });
    }

    public void scheduleStatefulDelayed(String str, final CameraState cameraState, long j, final Runnable runnable) {
        scheduleDelayed(str, true, j, new Runnable() { // from class: com.otaliastudios.cameraview.engine.orchestrator.CameraStateOrchestrator.4
            @Override // java.lang.Runnable
            public void run() {
                if (CameraStateOrchestrator.this.getCurrentState().isAtLeast(cameraState)) {
                    runnable.run();
                }
            }
        });
    }
}
