package com.piaggio.bike.core.extension;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: FlowExt.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"com/piaggio/bike/core/extension/FlowExt__FlowExtKt"}, k = 4, mv = {2, 3, 0}, xi = 48)
public final class FlowExt {
    public static final <T> void collectIn(Flow<? extends T> flow, LifecycleOwner lifecycleOwner, Lifecycle.State state, Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> function2) {
        FlowExt__FlowExtKt.collectIn(flow, lifecycleOwner, state, function2);
    }

    public static final <T> void collectInFragment(Flow<? extends T> flow, Fragment fragment, Lifecycle.State state, Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> function2) {
        FlowExt__FlowExtKt.collectInFragment(flow, fragment, state, function2);
    }
}
