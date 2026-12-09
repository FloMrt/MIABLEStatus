package com.piaggio.bike.ui.navigator.gpx.importroute.adapter;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.piaggio.bike.databinding.ItemImportRouteWaypointBinding;
import io.ticofab.androidgpxparser.parser.domain.WayPoint;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WaypointViewHolder.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/piaggio/bike/ui/navigator/gpx/importroute/adapter/WaypointViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "viewBinding", "Lcom/piaggio/bike/databinding/ItemImportRouteWaypointBinding;", "bindData", "", "waypoint", "Lio/ticofab/androidgpxparser/parser/domain/WayPoint;", "position", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WaypointViewHolder extends RecyclerView.ViewHolder {
    private final ItemImportRouteWaypointBinding viewBinding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WaypointViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        ItemImportRouteWaypointBinding itemImportRouteWaypointBindingBind = ItemImportRouteWaypointBinding.bind(itemView);
        Intrinsics.checkNotNullExpressionValue(itemImportRouteWaypointBindingBind, "bind(...)");
        this.viewBinding = itemImportRouteWaypointBindingBind;
    }

    public final void bindData(WayPoint waypoint, int position) {
        Intrinsics.checkNotNullParameter(waypoint, "waypoint");
        this.viewBinding.tvNo.setText(String.valueOf(position + 1));
        this.viewBinding.tvName.setText(waypoint.getDesc());
        this.viewBinding.tvCoordinate.setText(waypoint.getLatitude() + ", " + waypoint.getLongitude());
    }
}
