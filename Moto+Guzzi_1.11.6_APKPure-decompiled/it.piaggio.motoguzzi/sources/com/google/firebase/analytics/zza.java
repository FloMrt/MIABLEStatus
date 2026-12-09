package com.google.firebase.analytics;

import androidx.activity.OnBackPressedCallback$$ExternalSyntheticThrowIAE2;
import com.google.android.gms.internal.measurement.zzcv;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@22.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class zza extends ThreadPoolExecutor implements AutoCloseable {
    zza(FirebaseAnalytics firebaseAnalytics, int i, int i2, long j, TimeUnit timeUnit, BlockingQueue blockingQueue) {
        super(0, 1, 30L, timeUnit, blockingQueue);
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        OnBackPressedCallback$$ExternalSyntheticThrowIAE2.m((ExecutorService) this);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        super.execute(zzcv.zza().zza(runnable));
    }
}
