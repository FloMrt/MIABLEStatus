package com.here.sdk.core.threading;

/* JADX INFO: loaded from: classes4.dex */
public interface TaskHandle {
    boolean cancel();

    boolean isCancelled();

    boolean isFinished();
}
