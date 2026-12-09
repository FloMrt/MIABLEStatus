package com.piaggio.bike.ui.vehicle.statistics.tabs.maintenance;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.piaggio.bike.base.BaseViewBindingFragment;
import com.piaggio.bike.databinding.FragmentTabMaintenanceBinding;
import com.piaggio.bike.databinding.IncludeTabMaintenanceItemBinding;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TabMaintenanceFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \u001c2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010\u000f\u001a\u00020\fH\u0016J\b\u0010\u0010\u001a\u00020\fH\u0016J\b\u0010\u0011\u001a\u00020\fH\u0016J\b\u0010\u0012\u001a\u00020\fH\u0016J\u001d\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0000¢\u0006\u0002\b\u0018J\u001d\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u0017H\u0000¢\u0006\u0002\b\u001bR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u001e\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/statistics/tabs/maintenance/TabMaintenanceFragment;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentTabMaintenanceBinding;", "<init>", "()V", "presenter", "Lcom/piaggio/bike/ui/vehicle/statistics/tabs/maintenance/TabMaintenancePresenter;", "itemViewArray", "Ljava/util/ArrayList;", "Lcom/piaggio/bike/databinding/IncludeTabMaintenanceItemBinding;", "Lkotlin/collections/ArrayList;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "bindView", "onDestroyView", "onStart", "onStop", "setQuadrantLabel", "position", "", "label", "", "setQuadrantLabel$app_motoguzziRelease", "setQuadrantValue", "value", "setQuadrantValue$app_motoguzziRelease", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TabMaintenanceFragment extends BaseViewBindingFragment<FragmentTabMaintenanceBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final ArrayList<IncludeTabMaintenanceItemBinding> itemViewArray;
    private TabMaintenancePresenter presenter;

    @JvmStatic
    public static final TabMaintenanceFragment newInstance() {
        return INSTANCE.newInstance();
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.statistics.tabs.maintenance.TabMaintenanceFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: TabMaintenanceFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentTabMaintenanceBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentTabMaintenanceBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentTabMaintenanceBinding;", 0);
        }

        public final FragmentTabMaintenanceBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentTabMaintenanceBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentTabMaintenanceBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public TabMaintenanceFragment() {
        super(AnonymousClass1.INSTANCE);
        this.itemViewArray = new ArrayList<>();
    }

    /* JADX INFO: compiled from: TabMaintenanceFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/statistics/tabs/maintenance/TabMaintenanceFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/piaggio/bike/ui/vehicle/statistics/tabs/maintenance/TabMaintenanceFragment;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final TabMaintenanceFragment newInstance() {
            return new TabMaintenanceFragment();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.presenter = new TabMaintenancePresenter(this);
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void bindView() {
        super.bindView();
        TabMaintenancePresenter tabMaintenancePresenter = this.presenter;
        TabMaintenancePresenter tabMaintenancePresenter2 = null;
        if (tabMaintenancePresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            tabMaintenancePresenter = null;
        }
        int maintenanceBackgroundResId = tabMaintenancePresenter.getMaintenanceBackgroundResId();
        TabMaintenancePresenter tabMaintenancePresenter3 = this.presenter;
        if (tabMaintenancePresenter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            tabMaintenancePresenter3 = null;
        }
        int itemCount = tabMaintenancePresenter3.getItemCount();
        for (int i = 0; i < itemCount; i++) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
            View view = getView();
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
            IncludeTabMaintenanceItemBinding includeTabMaintenanceItemBindingInflate = IncludeTabMaintenanceItemBinding.inflate(layoutInflaterFrom, (ViewGroup) view, false);
            Intrinsics.checkNotNullExpressionValue(includeTabMaintenanceItemBindingInflate, "inflate(...)");
            if (maintenanceBackgroundResId != 0) {
                includeTabMaintenanceItemBindingInflate.getRoot().setBackgroundResource(maintenanceBackgroundResId);
            }
            this.itemViewArray.add(includeTabMaintenanceItemBindingInflate);
            getViewBinding().mainContainer.addView(includeTabMaintenanceItemBindingInflate.getRoot());
        }
        TabMaintenancePresenter tabMaintenancePresenter4 = this.presenter;
        if (tabMaintenancePresenter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
        } else {
            tabMaintenancePresenter2 = tabMaintenancePresenter4;
        }
        tabMaintenancePresenter2.start();
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.itemViewArray.clear();
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
    }

    public final void setQuadrantLabel$app_motoguzziRelease(int position, String label) {
        TextView textView;
        Intrinsics.checkNotNullParameter(label, "label");
        IncludeTabMaintenanceItemBinding includeTabMaintenanceItemBinding = (IncludeTabMaintenanceItemBinding) CollectionsKt.getOrNull(this.itemViewArray, position);
        if (includeTabMaintenanceItemBinding == null || (textView = includeTabMaintenanceItemBinding.maintenanceItemTitle) == null) {
            return;
        }
        textView.setText(label);
    }

    public final void setQuadrantValue$app_motoguzziRelease(int position, String value) {
        TextView textView;
        Intrinsics.checkNotNullParameter(value, "value");
        IncludeTabMaintenanceItemBinding includeTabMaintenanceItemBinding = (IncludeTabMaintenanceItemBinding) CollectionsKt.getOrNull(this.itemViewArray, position);
        if (includeTabMaintenanceItemBinding == null || (textView = includeTabMaintenanceItemBinding.maintenanceItemValue) == null) {
            return;
        }
        textView.setText(value);
    }
}
