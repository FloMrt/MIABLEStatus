package com.piaggio.bike.ui.home;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.piaggio.bike.databinding.FragmentServiceBottomsheetIntroBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HomeActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final /* synthetic */ class HomeActivity$showServiceFirstAccessBottomSheet$bottomSheetInfoBinding$1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentServiceBottomsheetIntroBinding> {
    public static final HomeActivity$showServiceFirstAccessBottomSheet$bottomSheetInfoBinding$1 INSTANCE = new HomeActivity$showServiceFirstAccessBottomSheet$bottomSheetInfoBinding$1();

    HomeActivity$showServiceFirstAccessBottomSheet$bottomSheetInfoBinding$1() {
        super(3, FragmentServiceBottomsheetIntroBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentServiceBottomsheetIntroBinding;", 0);
    }

    public final FragmentServiceBottomsheetIntroBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return FragmentServiceBottomsheetIntroBinding.inflate(p0, viewGroup, z);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ FragmentServiceBottomsheetIntroBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
        return invoke(layoutInflater, viewGroup, bool.booleanValue());
    }
}
