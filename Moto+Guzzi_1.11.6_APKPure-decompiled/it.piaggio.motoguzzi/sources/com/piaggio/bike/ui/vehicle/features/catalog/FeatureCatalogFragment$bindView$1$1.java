package com.piaggio.bike.ui.vehicle.features.catalog;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.piaggio.bike.databinding.ItemAdvancedFeatureBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeatureCatalogFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final /* synthetic */ class FeatureCatalogFragment$bindView$1$1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, ItemAdvancedFeatureBinding> {
    public static final FeatureCatalogFragment$bindView$1$1 INSTANCE = new FeatureCatalogFragment$bindView$1$1();

    FeatureCatalogFragment$bindView$1$1() {
        super(3, ItemAdvancedFeatureBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/ItemAdvancedFeatureBinding;", 0);
    }

    public final ItemAdvancedFeatureBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ItemAdvancedFeatureBinding.inflate(p0, viewGroup, z);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ ItemAdvancedFeatureBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
        return invoke(layoutInflater, viewGroup, bool.booleanValue());
    }
}
