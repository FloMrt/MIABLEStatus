package com.piaggio.bike.ui.vehicle.statistics.tabs.activities.trip;

import com.piaggio.bike.data.vehicle.trip.TripPoint;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;

/* JADX INFO: compiled from: TripDataHelpers.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¨\u0006\u0005"}, d2 = {"shouldHideLean", "", "dataSamplingList", "", "Lcom/piaggio/bike/data/vehicle/trip/TripPoint;", "app_motoguzziRelease"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TripDataHelpersKt {
    public static final boolean shouldHideLean(List<TripPoint> list) {
        if (list == null || list.size() < 11) {
            return false;
        }
        List<TripPoint> listSubList = CollectionsKt.sortedWith(list, new Comparator() { // from class: com.piaggio.bike.ui.vehicle.statistics.tabs.activities.trip.TripDataHelpersKt$shouldHideLean$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Long.valueOf(((TripPoint) t2).getTripData().getTimestamp()), Long.valueOf(((TripPoint) t).getTripData().getTimestamp()));
            }
        }).subList(5, 10);
        if (listSubList.isEmpty()) {
            return false;
        }
        for (TripPoint tripPoint : listSubList) {
            if (tripPoint.getTripData().getRoll() <= 60.0d && tripPoint.getTripData().getRoll() >= -60.0d) {
                return false;
            }
        }
        return true;
    }
}
