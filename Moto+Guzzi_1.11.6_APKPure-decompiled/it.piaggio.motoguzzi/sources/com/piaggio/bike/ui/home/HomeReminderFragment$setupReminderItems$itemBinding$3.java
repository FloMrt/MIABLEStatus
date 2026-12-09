package com.piaggio.bike.ui.home;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.piaggio.bike.databinding.FragmentReminderListItemBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HomeReminderFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final /* synthetic */ class HomeReminderFragment$setupReminderItems$itemBinding$3 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentReminderListItemBinding> {
    public static final HomeReminderFragment$setupReminderItems$itemBinding$3 INSTANCE = new HomeReminderFragment$setupReminderItems$itemBinding$3();

    HomeReminderFragment$setupReminderItems$itemBinding$3() {
        super(3, FragmentReminderListItemBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentReminderListItemBinding;", 0);
    }

    public final FragmentReminderListItemBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return FragmentReminderListItemBinding.inflate(p0, viewGroup, z);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ FragmentReminderListItemBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
        return invoke(layoutInflater, viewGroup, bool.booleanValue());
    }
}
