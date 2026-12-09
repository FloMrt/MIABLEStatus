package com.piaggio.bike.core.extension;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* JADX INFO: compiled from: CoroutinesExt.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0014\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b\u001a\u0014\u0010\f\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b\u001a4\u0010\u0011\u001a\u00020\u00122'\u0010\n\u001a#\b\u0001\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0013¢\u0006\u0002\b\u0016¢\u0006\u0002\u0010\u0017\u001a4\u0010\u001a\u001a\u00020\u00122'\u0010\u001b\u001a#\b\u0001\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0013¢\u0006\u0002\b\u0016¢\u0006\u0002\u0010\u0017\u001a8\u0010\u001c\u001a\u00020\u0012*\u00020\u001d2'\u0010\u001b\u001a#\b\u0001\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0013¢\u0006\u0002\b\u0016¢\u0006\u0002\u0010\u001e\u001a8\u0010\u001f\u001a\u00020\u0012*\u00020\u001d2'\u0010\u001b\u001a#\b\u0001\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0013¢\u0006\u0002\b\u0016¢\u0006\u0002\u0010\u001e\u001a8\u0010\u001c\u001a\u00020\u0012*\u00020 2'\u0010\u001b\u001a#\b\u0001\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0013¢\u0006\u0002\b\u0016¢\u0006\u0002\u0010!\u001a8\u0010\u001f\u001a\u00020\u0012*\u00020 2'\u0010\u001b\u001a#\b\u0001\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0013¢\u0006\u0002\b\u0016¢\u0006\u0002\u0010!\"\u0011\u0010\u0000\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0011\u0010\u0018\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006\""}, d2 = {"IO_EXECUTOR", "Ljava/util/concurrent/ExecutorService;", "getIO_EXECUTOR", "()Ljava/util/concurrent/ExecutorService;", "MAIN_THREAD", "Lcom/piaggio/bike/core/extension/MainThreadExecutor;", "getMAIN_THREAD", "()Lcom/piaggio/bike/core/extension/MainThreadExecutor;", "mainThread", "", "f", "Lkotlin/Function0;", "ioThread", "mainScope", "Lkotlinx/coroutines/CoroutineScope;", "getMainScope", "()Lkotlinx/coroutines/CoroutineScope;", "launchAnyMainScope", "Lkotlinx/coroutines/Job;", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/Job;", "ioContext", "getIoContext", "launchAnyIOScope", "function", "launchMainScope", "Landroidx/fragment/app/Fragment;", "(Landroidx/fragment/app/Fragment;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/Job;", "launchIOScope", "Landroidx/lifecycle/ViewModel;", "(Landroidx/lifecycle/ViewModel;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/Job;", "app_motoguzziRelease"}, k = 5, mv = {2, 3, 0}, xi = 48, xs = "com/piaggio/bike/core/extension/CoroutinesExt")
final /* synthetic */ class CoroutinesExt__CoroutinesExtKt {
    private static final ExecutorService IO_EXECUTOR;
    private static final MainThreadExecutor MAIN_THREAD;
    private static final CoroutineScope ioContext;
    private static final CoroutineScope mainScope;

    static {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        IO_EXECUTOR = executorServiceNewSingleThreadExecutor;
        MAIN_THREAD = new MainThreadExecutor();
        mainScope = CoroutineScopeKt.CoroutineScope(JobKt__JobKt.Job$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain()));
        ioContext = CoroutineScopeKt.CoroutineScope(JobKt__JobKt.Job$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
    }

    public static final ExecutorService getIO_EXECUTOR() {
        return IO_EXECUTOR;
    }

    public static final MainThreadExecutor getMAIN_THREAD() {
        return MAIN_THREAD;
    }

    public static final void mainThread(final Function0<Unit> f) {
        Intrinsics.checkNotNullParameter(f, "f");
        MAIN_THREAD.execute(new Runnable() { // from class: com.piaggio.bike.core.extension.CoroutinesExt__CoroutinesExtKt$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                f.invoke();
            }
        });
    }

    public static final void ioThread(final Function0<Unit> f) {
        Intrinsics.checkNotNullParameter(f, "f");
        IO_EXECUTOR.execute(new Runnable() { // from class: com.piaggio.bike.core.extension.CoroutinesExt__CoroutinesExtKt$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                f.invoke();
            }
        });
    }

    public static final CoroutineScope getMainScope() {
        return mainScope;
    }

    public static final Job launchAnyMainScope(Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> f) {
        Intrinsics.checkNotNullParameter(f, "f");
        return BuildersKt__Builders_commonKt.launch$default(mainScope, null, null, f, 3, null);
    }

    public static final CoroutineScope getIoContext() {
        return ioContext;
    }

    public static final Job launchAnyIOScope(Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> function) {
        Intrinsics.checkNotNullParameter(function, "function");
        return BuildersKt__Builders_commonKt.launch$default(ioContext, null, null, function, 3, null);
    }

    public static final Job launchMainScope(Fragment fragment, Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> function) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(function, "function");
        return BuildersKt.launch(LifecycleOwnerKt.getLifecycleScope(fragment), Dispatchers.getMain(), CoroutineStart.DEFAULT, function);
    }

    public static final Job launchIOScope(Fragment fragment, Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> function) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(function, "function");
        return BuildersKt.launch(LifecycleOwnerKt.getLifecycleScope(fragment), Dispatchers.getIO(), CoroutineStart.DEFAULT, function);
    }

    public static final Job launchMainScope(ViewModel viewModel, Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> function) {
        Intrinsics.checkNotNullParameter(viewModel, "<this>");
        Intrinsics.checkNotNullParameter(function, "function");
        return BuildersKt.launch(ViewModelKt.getViewModelScope(viewModel), Dispatchers.getMain(), CoroutineStart.DEFAULT, function);
    }

    public static final Job launchIOScope(ViewModel viewModel, Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> function) {
        Intrinsics.checkNotNullParameter(viewModel, "<this>");
        Intrinsics.checkNotNullParameter(function, "function");
        return BuildersKt.launch(ViewModelKt.getViewModelScope(viewModel), Dispatchers.getIO(), CoroutineStart.DEFAULT, function);
    }
}
