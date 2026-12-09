package com.piaggio.bike.core.utils;

import android.os.SystemClock;
import android.view.View;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OnSingleClickListener.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004B%\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\u0003\u0010\nJ\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\bH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/piaggio/bike/core/utils/OnSingleClickListener;", "Landroid/view/View$OnClickListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Landroid/view/View$OnClickListener;)V", "isCheckDelay", "", "Lkotlin/Function1;", "Landroid/view/View;", "", "(ZLkotlin/jvm/functions/Function1;)V", "onClickListener", "onClick", "v", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class OnSingleClickListener implements View.OnClickListener {
    private static final long DELAY_MILLIS = 200;
    private static long previousClickTimeMillis;
    private boolean isCheckDelay;
    private final View.OnClickListener onClickListener;

    public OnSingleClickListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.isCheckDelay = true;
        this.onClickListener = listener;
    }

    public OnSingleClickListener(boolean z, final Function1<? super View, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.isCheckDelay = z;
        this.onClickListener = new View.OnClickListener() { // from class: com.piaggio.bike.core.utils.OnSingleClickListener$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OnSingleClickListener._init_$lambda$0(listener, view);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(Function1 function1, View view) {
        Intrinsics.checkNotNull(view);
        function1.invoke(view);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (this.isCheckDelay && SystemClock.elapsedRealtime() - previousClickTimeMillis > 200) {
            previousClickTimeMillis = SystemClock.elapsedRealtime();
            v.performHapticFeedback(1);
            this.onClickListener.onClick(v);
        } else {
            if (this.isCheckDelay) {
                return;
            }
            v.performHapticFeedback(1);
            this.onClickListener.onClick(v);
        }
    }
}
