package com.piaggio.bike.utils.extension;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FragmentExtension.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a0\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t\u001a0\u0010\n\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t\u001a\"\u0010\u000b\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u000e\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\r¨\u0006\u000e"}, d2 = {"addFragment", "", "Landroidx/fragment/app/Fragment;", "containerId", "", "fragment", "tag", "", "addToBackStack", "", "replaceFragment", "popFragment", "fragmentClass", "Ljava/lang/Class;", "app_motoguzziRelease"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class FragmentExtensionKt {
    public static /* synthetic */ void addFragment$default(Fragment fragment, int i, Fragment fragment2, String str, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str = fragment2.getClass().getName();
        }
        if ((i2 & 8) != 0) {
            z = false;
        }
        addFragment(fragment, i, fragment2, str, z);
    }

    public static final void addFragment(Fragment fragment, int i, Fragment fragment2, String str, boolean z) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(fragment2, "fragment");
        FragmentTransaction fragmentTransactionBeginTransaction = fragment.getChildFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        if (z) {
            fragmentTransactionBeginTransaction.addToBackStack(str);
        }
        fragmentTransactionBeginTransaction.add(i, fragment2, fragment2.getClass().getName()).commitNowAllowingStateLoss();
    }

    public static /* synthetic */ void replaceFragment$default(Fragment fragment, int i, Fragment fragment2, String str, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str = fragment2.getClass().getName();
        }
        if ((i2 & 8) != 0) {
            z = true;
        }
        replaceFragment(fragment, i, fragment2, str, z);
    }

    public static final void replaceFragment(Fragment fragment, int i, Fragment fragment2, String str, boolean z) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(fragment2, "fragment");
        FragmentTransaction fragmentTransactionBeginTransaction = fragment.getChildFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        if (z) {
            fragmentTransactionBeginTransaction.addToBackStack(str);
        }
        fragmentTransactionBeginTransaction.replace(i, fragment2, fragment2.getClass().getName()).commitNowAllowingStateLoss();
    }

    public static final void popFragment(Fragment fragment, int i, Class<? extends Fragment> fragmentClass) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(fragmentClass, "fragmentClass");
        if (fragmentClass.isInstance(fragment.getChildFragmentManager().findFragmentById(i))) {
            fragment.getChildFragmentManager().popBackStackImmediate(fragmentClass.getName(), 1);
        }
    }
}
