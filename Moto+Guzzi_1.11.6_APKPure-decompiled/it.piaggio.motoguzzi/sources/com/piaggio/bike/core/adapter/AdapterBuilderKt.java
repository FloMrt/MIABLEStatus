package com.piaggio.bike.core.adapter;

import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import com.piaggio.bike.core.annotation.BuilderDSL;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AdapterBuilder.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\u008b\u0001\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\b\b\u0001\u0010\u0003*\u00020\u00042\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u0002H\u00030\u0006¢\u0006\u0002\b\b20\u0010\t\u001a,\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u000b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\u0012\u0004\u0012\u00020\f0\n2\u001a\b\u0002\u0010\r\u001a\u0014\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u000e0\nH\u0007¨\u0006\u000f"}, d2 = {"adapterOf", "Lcom/piaggio/bike/core/adapter/TemplateAdapter;", "Data", "VB", "Landroidx/viewbinding/ViewBinding;", "onCreate", "Lkotlin/Function1;", "Landroid/view/ViewGroup;", "Lkotlin/ExtensionFunctionType;", "onBind", "Lkotlin/Function2;", "Lcom/piaggio/bike/core/adapter/RowView;", "", "onCompare", "", "app_motoguzziRelease"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class AdapterBuilderKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean adapterOf$lambda$0(Object obj, Object obj2) {
        return false;
    }

    public static /* synthetic */ TemplateAdapter adapterOf$default(Function1 function1, Function2 function2, Function2 function3, int i, Object obj) {
        if ((i & 4) != 0) {
            function3 = new Function2() { // from class: com.piaggio.bike.core.adapter.AdapterBuilderKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return Boolean.valueOf(AdapterBuilderKt.adapterOf$lambda$0(obj2, obj3));
                }
            };
        }
        return adapterOf(function1, function2, function3);
    }

    @BuilderDSL
    public static final <Data, VB extends ViewBinding> TemplateAdapter<Data, VB> adapterOf(Function1<? super ViewGroup, ? extends VB> onCreate, Function2<? super RowView<Data, VB>, ? super TemplateAdapter<Data, VB>, Unit> onBind, Function2<? super Data, ? super Data, Boolean> onCompare) {
        Intrinsics.checkNotNullParameter(onCreate, "onCreate");
        Intrinsics.checkNotNullParameter(onBind, "onBind");
        Intrinsics.checkNotNullParameter(onCompare, "onCompare");
        return new TemplateAdapter<>(onCreate, onBind, onCompare);
    }
}
