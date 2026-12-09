package com.piaggio.bike.core.extension;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.BindingAdapter;
import androidx.viewbinding.ViewBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: ViewInflateExt.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"com/piaggio/bike/core/extension/ViewInflateExt__ViewInflateExtKt"}, k = 4, mv = {2, 3, 0}, xi = 48)
public final class ViewInflateExt {
    @BindingAdapter({"goneUnless"})
    public static final void goneUnless(View view, Boolean bool) {
        ViewInflateExt__ViewInflateExtKt.goneUnless(view, bool);
    }

    public static final <V extends ViewBinding> V inflate(ViewGroup viewGroup, int i, boolean z) {
        return (V) ViewInflateExt__ViewInflateExtKt.inflate(viewGroup, i, z);
    }

    public static final <V extends ViewBinding> V inflate(ViewGroup viewGroup, Function3<? super LayoutInflater, ? super ViewGroup, ? super Boolean, ? extends V> function3, boolean z) {
        return (V) ViewInflateExt__ViewInflateExtKt.inflate(viewGroup, function3, z);
    }

    @BindingAdapter({"invisibleUnless"})
    public static final void invisibleUnless(View view, Boolean bool) {
        ViewInflateExt__ViewInflateExtKt.invisibleUnless(view, bool);
    }
}
