package com.piaggio.bike.ui.navigator.gpx.importroute.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.ListAdapter;
import com.piaggio.bike.R;
import io.ticofab.androidgpxparser.parser.domain.WayPoint;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WaypointAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\nH\u0016¨\u0006\u000f"}, d2 = {"Lcom/piaggio/bike/ui/navigator/gpx/importroute/adapter/WaypointAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lio/ticofab/androidgpxparser/parser/domain/WayPoint;", "Lcom/piaggio/bike/ui/navigator/gpx/importroute/adapter/WaypointViewHolder;", "<init>", "()V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "", "holder", "position", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WaypointAdapter extends ListAdapter<WayPoint, WaypointViewHolder> {
    public WaypointAdapter() {
        super(WaypointDiffItemCallback.INSTANCE);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public WaypointViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_import_route_waypoint, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new WaypointViewHolder(viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(WaypointViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        WayPoint item = getItem(position);
        Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
        holder.bindData(item, position);
    }
}
