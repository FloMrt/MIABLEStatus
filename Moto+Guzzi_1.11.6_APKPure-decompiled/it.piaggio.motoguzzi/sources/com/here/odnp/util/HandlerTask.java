package com.here.odnp.util;

/* JADX INFO: loaded from: classes4.dex */
public abstract class HandlerTask<T> implements Runnable {
    private static final String TAG = "odnp.util.HandlerTask";
    private T mResult;

    protected void onError(Error error) {
    }

    protected void onException(Exception exc) {
    }

    public abstract T onRun();

    @Override // java.lang.Runnable
    public void run() {
        try {
            setResult(onRun());
        } catch (Error e) {
            onError(e);
        } catch (Exception e2) {
            onException(e2);
        }
    }

    public T getResult() {
        return this.mResult;
    }

    protected void setResult(T t) {
        this.mResult = t;
    }
}
