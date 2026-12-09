package com.piaggio.bike.ui.navigator.main.waypoints;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.piaggio.bike.ui.navigator.main.waypoints.adapter.WayPointsRecyclerViewAdapter;
import it.dtales.aprilia.navigator.places.model.SearchResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: WaypointView.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u0014\u0010\u0012\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014J\u000e\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u001bR\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/piaggio/bike/ui/navigator/main/waypoints/WaypointView;", "Landroidx/recyclerview/widget/RecyclerView;", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "waypointsAdapter", "Lcom/piaggio/bike/ui/navigator/main/waypoints/adapter/WayPointsRecyclerViewAdapter;", "waypointsTouchHelper", "Landroidx/recyclerview/widget/ItemTouchHelper;", "setModifyItemEnabled", "", "enabled", "", "setData", FirebaseAnalytics.Param.ITEMS, "", "Lit/dtales/aprilia/navigator/places/model/SearchResult;", "setItemTouchCallback", "callback", "Lcom/piaggio/bike/ui/navigator/main/waypoints/adapter/WayPointsRecyclerViewAdapter$OnWaypointActionListener;", "startDrag", "viewHolder", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WaypointView extends RecyclerView {
    private WayPointsRecyclerViewAdapter waypointsAdapter;
    private ItemTouchHelper waypointsTouchHelper;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WaypointView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WaypointView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WaypointView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        WayPointsRecyclerViewAdapter wayPointsRecyclerViewAdapter = new WayPointsRecyclerViewAdapter();
        this.waypointsAdapter = wayPointsRecyclerViewAdapter;
        setAdapter(wayPointsRecyclerViewAdapter);
        setLayoutManager(new LinearLayoutManager(context));
        WayPointsRecyclerViewAdapter wayPointsRecyclerViewAdapter2 = this.waypointsAdapter;
        Intrinsics.checkNotNull(wayPointsRecyclerViewAdapter2);
        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(new ItemMoveCallbackListener(wayPointsRecyclerViewAdapter2));
        itemTouchHelper.attachToRecyclerView(this);
        this.waypointsTouchHelper = itemTouchHelper;
    }

    public /* synthetic */ WaypointView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final void setModifyItemEnabled(boolean enabled) {
        WayPointsRecyclerViewAdapter wayPointsRecyclerViewAdapter = this.waypointsAdapter;
        if (wayPointsRecyclerViewAdapter != null) {
            wayPointsRecyclerViewAdapter.setModifyItemEnabled(enabled);
        }
    }

    public final void setData(List<SearchResult> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        WayPointsRecyclerViewAdapter wayPointsRecyclerViewAdapter = this.waypointsAdapter;
        if (wayPointsRecyclerViewAdapter != null) {
            wayPointsRecyclerViewAdapter.setData(items);
        }
    }

    public final void setItemTouchCallback(WayPointsRecyclerViewAdapter.OnWaypointActionListener callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        WayPointsRecyclerViewAdapter wayPointsRecyclerViewAdapter = this.waypointsAdapter;
        if (wayPointsRecyclerViewAdapter != null) {
            wayPointsRecyclerViewAdapter.setItemTouchListener(callback);
        }
    }

    public final void startDrag(RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        ItemTouchHelper itemTouchHelper = this.waypointsTouchHelper;
        if (itemTouchHelper != null) {
            itemTouchHelper.startDrag(viewHolder);
        }
    }
}
