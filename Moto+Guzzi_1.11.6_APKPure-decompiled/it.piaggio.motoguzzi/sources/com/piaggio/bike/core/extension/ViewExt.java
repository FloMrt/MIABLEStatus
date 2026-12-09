package com.piaggio.bike.core.extension;

import android.animation.ObjectAnimator;
import android.view.View;
import android.webkit.WebView;
import android.widget.EditText;
import android.widget.ProgressBar;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: ViewExt.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"com/piaggio/bike/core/extension/ViewExt__ViewExtKt"}, k = 4, mv = {2, 3, 0}, xi = 48)
public final class ViewExt {
    public static final ObjectAnimator animateProgress(ProgressBar progressBar, int i, int i2, long j) {
        return ViewExt__ViewExtKt.animateProgress(progressBar, i, i2, j);
    }

    public static final void destroyView(WebView webView) {
        ViewExt__ViewExtKt.destroyView(webView);
    }

    public static final void singleClick(View view, boolean z, Function1<? super View, Unit> function1) {
        ViewExt__ViewExtKt.singleClick(view, z, function1);
    }

    public static final Flow<CharSequence> textChanges(EditText editText) {
        return ViewExt__ViewExtKt.textChanges(editText);
    }
}
