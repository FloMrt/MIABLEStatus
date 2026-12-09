package com.here.odnp.util;

import android.os.ConditionVariable;

/* JADX INFO: loaded from: classes4.dex */
public abstract class SyncHandlerTask<T> extends HandlerTask<T> {
    private final ConditionVariable lock = new ConditionVariable();

    public class TimedResult {
        private final T mResult;
        private final boolean mTimedOut;

        TimedResult(T t, boolean z) {
            this.mResult = t;
            this.mTimedOut = z;
        }

        public boolean hasTimedOut() {
            return this.mTimedOut;
        }

        public T getResult() {
            return this.mResult;
        }
    }

    @Override // com.here.odnp.util.HandlerTask, java.lang.Runnable
    public void run() {
        try {
            super.run();
        } finally {
            this.lock.open();
        }
    }

    @Override // com.here.odnp.util.HandlerTask
    public T getResult() {
        this.lock.block();
        return (T) super.getResult();
    }

    public SyncHandlerTask<T>.TimedResult getResult(long j) {
        if (!this.lock.block(j)) {
            return new TimedResult(null, true);
        }
        return new TimedResult(super.getResult(), false);
    }
}
