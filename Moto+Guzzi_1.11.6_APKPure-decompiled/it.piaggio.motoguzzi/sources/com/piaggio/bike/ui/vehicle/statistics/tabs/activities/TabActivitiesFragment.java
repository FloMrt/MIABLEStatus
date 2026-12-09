package com.piaggio.bike.ui.vehicle.statistics.tabs.activities;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.RecyclerView;
import com.appdoit.utils.view.recyclerView.XRRecyclerViewSimpleItemClickListener;
import com.piaggio.bike.base.BaseViewBindingFragment;
import com.piaggio.bike.database.entities.Activity;
import com.piaggio.bike.databinding.FragmentTabActivitiesBinding;
import com.piaggio.bike.ui.vehicle.statistics.tabs.activities.trip.TripActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TabActivitiesFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\t\u001a\u00020\nH\u0016J\u0006\u0010\u000b\u001a\u00020\nJ\u0014\u0010\f\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/statistics/tabs/activities/TabActivitiesFragment;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentTabActivitiesBinding;", "<init>", "()V", "presenter", "Lcom/piaggio/bike/ui/vehicle/statistics/tabs/activities/TabActivitiesPresenter;", "adapter", "Lcom/piaggio/bike/ui/vehicle/statistics/tabs/activities/ActivitiesAdapter;", "bindView", "", "setupViews", "updateActivities", "activityList", "", "Lcom/piaggio/bike/database/entities/Activity;", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TabActivitiesFragment extends BaseViewBindingFragment<FragmentTabActivitiesBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private ActivitiesAdapter adapter;
    private TabActivitiesPresenter presenter;

    @JvmStatic
    public static final TabActivitiesFragment newInstance() {
        return INSTANCE.newInstance();
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.statistics.tabs.activities.TabActivitiesFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: TabActivitiesFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentTabActivitiesBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentTabActivitiesBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentTabActivitiesBinding;", 0);
        }

        public final FragmentTabActivitiesBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentTabActivitiesBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentTabActivitiesBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public static final /* synthetic */ FragmentTabActivitiesBinding access$getViewBinding(TabActivitiesFragment tabActivitiesFragment) {
        return tabActivitiesFragment.getViewBinding();
    }

    public TabActivitiesFragment() {
        super(AnonymousClass1.INSTANCE);
    }

    /* JADX INFO: compiled from: TabActivitiesFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/statistics/tabs/activities/TabActivitiesFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/piaggio/bike/ui/vehicle/statistics/tabs/activities/TabActivitiesFragment;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final TabActivitiesFragment newInstance() {
            return new TabActivitiesFragment();
        }
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void bindView() {
        super.bindView();
        TabActivitiesPresenter tabActivitiesPresenter = new TabActivitiesPresenter(this);
        this.presenter = tabActivitiesPresenter;
        tabActivitiesPresenter.start();
    }

    public final void setupViews() {
        getViewBinding().recyclerView.addItemDecoration(new DividerItemDecoration(getContext(), 1));
        this.adapter = new ActivitiesAdapter();
        getViewBinding().recyclerView.setAdapter(this.adapter);
        getViewBinding().recyclerView.addOnItemTouchListener(new XRRecyclerViewSimpleItemClickListener() { // from class: com.piaggio.bike.ui.vehicle.statistics.tabs.activities.TabActivitiesFragment.setupViews.1
            @Override // com.appdoit.utils.view.recyclerView.XRRecyclerViewSimpleItemClickListener, com.appdoit.utils.view.recyclerView.XRRecyclerViewItemClickListener
            public boolean onItemClick(RecyclerView recyclerView, View view, int position) {
                Activity itemAt;
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                Intrinsics.checkNotNullParameter(view, "view");
                RecyclerView.Adapter adapter = TabActivitiesFragment.access$getViewBinding(TabActivitiesFragment.this).recyclerView.getAdapter();
                ActivitiesAdapter activitiesAdapter = adapter instanceof ActivitiesAdapter ? (ActivitiesAdapter) adapter : null;
                if (activitiesAdapter == null || (itemAt = activitiesAdapter.getItemAt(position)) == null) {
                    return true;
                }
                TabActivitiesFragment tabActivitiesFragment = TabActivitiesFragment.this;
                if (itemAt.getType() != Activity.Type.TRIP) {
                    return true;
                }
                TripActivity.Companion companion = TripActivity.INSTANCE;
                Context contextRequireContext = tabActivitiesFragment.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                companion.start(contextRequireContext, itemAt, itemAt.getFormattedTimeStamp());
                return true;
            }
        });
    }

    public final void updateActivities(List<Activity> activityList) {
        Intrinsics.checkNotNullParameter(activityList, "activityList");
        ActivitiesAdapter activitiesAdapter = this.adapter;
        if (activitiesAdapter != null) {
            activitiesAdapter.updateActivities(activityList);
        }
    }
}
