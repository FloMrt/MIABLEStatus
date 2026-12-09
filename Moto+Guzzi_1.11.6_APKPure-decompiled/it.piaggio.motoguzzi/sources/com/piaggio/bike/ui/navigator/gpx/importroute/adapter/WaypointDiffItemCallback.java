package com.piaggio.bike.ui.navigator.gpx.importroute.adapter;

import androidx.recyclerview.widget.DiffUtil;
import io.ticofab.androidgpxparser.parser.domain.WayPoint;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WaypointDiffItemCallback.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/piaggio/bike/ui/navigator/gpx/importroute/adapter/WaypointDiffItemCallback;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lio/ticofab/androidgpxparser/parser/domain/WayPoint;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WaypointDiffItemCallback extends DiffUtil.ItemCallback<WayPoint> {
    public static final WaypointDiffItemCallback INSTANCE = new WaypointDiffItemCallback();

    private WaypointDiffItemCallback() {
    }

    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
    public boolean areItemsTheSame(WayPoint oldItem, WayPoint newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return Intrinsics.areEqual(WaypointDiffItemCallbackKt.getId(oldItem), WaypointDiffItemCallbackKt.getId(newItem));
    }

    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
    public boolean areContentsTheSame(WayPoint oldItem, WayPoint newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return WaypointDiffItemCallbackKt.equalsObject(oldItem, newItem);
    }
}
