package com.piaggio.bike.ui.vehicle.features.cornerbycorner.circuits;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.piaggio.bike.databinding.ItemCircuitSuggestionSearchBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CircuitsFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final /* synthetic */ class CircuitsFragment$bindView$3$1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, ItemCircuitSuggestionSearchBinding> {
    public static final CircuitsFragment$bindView$3$1 INSTANCE = new CircuitsFragment$bindView$3$1();

    CircuitsFragment$bindView$3$1() {
        super(3, ItemCircuitSuggestionSearchBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/ItemCircuitSuggestionSearchBinding;", 0);
    }

    public final ItemCircuitSuggestionSearchBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ItemCircuitSuggestionSearchBinding.inflate(p0, viewGroup, z);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ ItemCircuitSuggestionSearchBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
        return invoke(layoutInflater, viewGroup, bool.booleanValue());
    }
}
