package com.piaggio.bike.core.extension;

import android.os.Handler;
import android.os.Looper;
import com.hella.pmp3lib.BLE;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CoroutinesExt.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0006\u001a\u00020\u00072\n\u0010\b\u001a\u00060\tj\u0002`\nH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/piaggio/bike/core/extension/MainThreadExecutor;", "Ljava/util/concurrent/Executor;", "<init>", "()V", "mainThreadHandler", "Landroid/os/Handler;", "execute", "", BLE.MusicManagement.NAME, "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MainThreadExecutor implements Executor {
    private final Handler mainThreadHandler = new Handler(Looper.getMainLooper());

    @Override // java.util.concurrent.Executor
    public void execute(Runnable command) {
        Intrinsics.checkNotNullParameter(command, "command");
        this.mainThreadHandler.post(command);
    }
}
