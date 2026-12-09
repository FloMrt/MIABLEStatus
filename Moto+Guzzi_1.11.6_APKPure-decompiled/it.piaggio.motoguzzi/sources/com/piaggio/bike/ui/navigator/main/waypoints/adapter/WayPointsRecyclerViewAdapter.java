package com.piaggio.bike.ui.navigator.main.waypoints.adapter;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.piaggio.bike.R;
import com.piaggio.bike.ui.navigator.main.waypoints.ItemMoveCallbackListener;
import com.piaggio.bike.utils.extension.LayoutInflateExtensionsKt;
import it.dtales.aprilia.navigator.places.model.SearchResult;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import timber.log.Timber;

/* JADX INFO: compiled from: WayPointsRecyclerViewAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001)B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0012H\u0016J\b\u0010\u0017\u001a\u00020\u0012H\u0016J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u0012H\u0016J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0016\u001a\u00020\u0012J\u0018\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u0012H\u0016J\u0010\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u0002H\u0016J\u0010\u0010 \u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u0002H\u0016J\u000e\u0010!\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\rJ\u0014\u0010#\u001a\u00020\u00142\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\b0%J\u0006\u0010&\u001a\u00020\u0014J\u000e\u0010'\u001a\u00020\u00142\u0006\u0010(\u001a\u00020\u000bR\u001e\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/piaggio/bike/ui/navigator/main/waypoints/adapter/WayPointsRecyclerViewAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/piaggio/bike/ui/navigator/main/waypoints/adapter/WayPointViewHolder;", "Lcom/piaggio/bike/ui/navigator/main/waypoints/ItemMoveCallbackListener$Listener;", "<init>", "()V", "mValues", "Ljava/util/ArrayList;", "Lit/dtales/aprilia/navigator/places/model/SearchResult;", "Lkotlin/collections/ArrayList;", "mListener", "Lcom/piaggio/bike/ui/navigator/main/waypoints/adapter/WayPointsRecyclerViewAdapter$OnWaypointActionListener;", "canModify", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "", "holder", "position", "getItemCount", "getItemId", "", "getItem", "onRowMoved", "fromPosition", "toPosition", "onRowSelected", "itemViewHolder", "onRowClear", "setModifyItemEnabled", "enabled", "setData", FirebaseAnalytics.Param.ITEMS, "", "clearData", "setItemTouchListener", "callback", "OnWaypointActionListener", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WayPointsRecyclerViewAdapter extends RecyclerView.Adapter<WayPointViewHolder> implements ItemMoveCallbackListener.Listener {
    private OnWaypointActionListener mListener;
    private final ArrayList<SearchResult> mValues = new ArrayList<>();
    private boolean canModify = true;

    /* JADX INFO: compiled from: WayPointsRecyclerViewAdapter.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H&J\b\u0010\f\u001a\u00020\u0003H&J\u0018\u0010\r\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fH&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u000fH&¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/ui/navigator/main/waypoints/adapter/WayPointsRecyclerViewAdapter$OnWaypointActionListener;", "", "onDelete", "", "itemPosition", "", "onStartDrag", "viewHolder", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onItemMoved", "fromPosition", "toPosition", "onDragCompleted", "onItemTap", "editMode", "", "onRoundTripChanged", "isRoundTrip", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface OnWaypointActionListener {
        void onDelete(int itemPosition);

        void onDragCompleted();

        void onItemMoved(int fromPosition, int toPosition);

        void onItemTap(int itemPosition, boolean editMode);

        void onRoundTripChanged(boolean isRoundTrip);

        void onStartDrag(RecyclerView.ViewHolder viewHolder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public WayPointViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new WayPointViewHolder(LayoutInflateExtensionsKt.inflate(parent, R.layout.fragment_navigator_waypoint_item), this.mListener);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(WayPointViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        SearchResult searchResult = this.mValues.get(position);
        Intrinsics.checkNotNullExpressionValue(searchResult, "get(...)");
        holder.bindData(searchResult, (SearchResult) CollectionsKt.first((List) this.mValues), (SearchResult) CollectionsKt.last((List) this.mValues), this.mValues.size(), this.canModify);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mValues.size();
    }

    public final SearchResult getItem(int position) {
        return (SearchResult) CollectionsKt.getOrNull(this.mValues, position);
    }

    @Override // com.piaggio.bike.ui.navigator.main.waypoints.ItemMoveCallbackListener.Listener
    public void onRowMoved(int fromPosition, int toPosition) {
        Timber.INSTANCE.d("onRowMoved", new Object[0]);
        OnWaypointActionListener onWaypointActionListener = this.mListener;
        if (onWaypointActionListener != null) {
            onWaypointActionListener.onItemMoved(fromPosition, toPosition);
        }
    }

    @Override // com.piaggio.bike.ui.navigator.main.waypoints.ItemMoveCallbackListener.Listener
    public void onRowSelected(WayPointViewHolder itemViewHolder) {
        Intrinsics.checkNotNullParameter(itemViewHolder, "itemViewHolder");
        Timber.INSTANCE.d("onRowSelected", new Object[0]);
    }

    @Override // com.piaggio.bike.ui.navigator.main.waypoints.ItemMoveCallbackListener.Listener
    public void onRowClear(WayPointViewHolder itemViewHolder) {
        Intrinsics.checkNotNullParameter(itemViewHolder, "itemViewHolder");
        Timber.INSTANCE.d("onRowClear", new Object[0]);
        OnWaypointActionListener onWaypointActionListener = this.mListener;
        if (onWaypointActionListener != null) {
            onWaypointActionListener.onDragCompleted();
        }
    }

    public final void setModifyItemEnabled(boolean enabled) {
        this.canModify = enabled;
    }

    public final void setData(List<SearchResult> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.mValues.clear();
        this.mValues.addAll(items);
        notifyDataSetChanged();
    }

    public final void clearData() {
        this.mValues.clear();
        notifyDataSetChanged();
    }

    public final void setItemTouchListener(OnWaypointActionListener callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.mListener = callback;
    }
}
