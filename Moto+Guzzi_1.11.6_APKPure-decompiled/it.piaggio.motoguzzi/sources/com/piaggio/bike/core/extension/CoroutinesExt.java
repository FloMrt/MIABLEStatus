package com.piaggio.bike.core.extension;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: CoroutinesExt.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"com/piaggio/bike/core/extension/CoroutinesExt__CoroutinesExtKt"}, k = 4, mv = {2, 3, 0}, xi = 48)
public final class CoroutinesExt {
    public static final ExecutorService getIO_EXECUTOR() {
        return CoroutinesExt__CoroutinesExtKt.getIO_EXECUTOR();
    }

    public static final CoroutineScope getIoContext() {
        return CoroutinesExt__CoroutinesExtKt.getIoContext();
    }

    public static final MainThreadExecutor getMAIN_THREAD() {
        return CoroutinesExt__CoroutinesExtKt.getMAIN_THREAD();
    }

    public static final CoroutineScope getMainScope() {
        return CoroutinesExt__CoroutinesExtKt.getMainScope();
    }

    public static final void ioThread(Function0<Unit> function0) {
        CoroutinesExt__CoroutinesExtKt.ioThread(function0);
    }

    public static final Job launchAnyIOScope(Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return CoroutinesExt__CoroutinesExtKt.launchAnyIOScope(function2);
    }

    public static final Job launchAnyMainScope(Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return CoroutinesExt__CoroutinesExtKt.launchAnyMainScope(function2);
    }

    public static final Job launchIOScope(Fragment fragment, Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return CoroutinesExt__CoroutinesExtKt.launchIOScope(fragment, function2);
    }

    public static final Job launchIOScope(ViewModel viewModel, Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return CoroutinesExt__CoroutinesExtKt.launchIOScope(viewModel, function2);
    }

    public static final Job launchMainScope(Fragment fragment, Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return CoroutinesExt__CoroutinesExtKt.launchMainScope(fragment, function2);
    }

    public static final Job launchMainScope(ViewModel viewModel, Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return CoroutinesExt__CoroutinesExtKt.launchMainScope(viewModel, function2);
    }

    public static final void mainThread(Function0<Unit> function0) {
        CoroutinesExt__CoroutinesExtKt.mainThread(function0);
    }
}
