package com.piaggio.bike.ui.vehicle.statistics.tabs.activities.trip;

import com.github.mikephil.charting.data.Entry;
import com.onesignal.session.internal.influence.impl.InfluenceConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: GGChartEntry.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/statistics/tabs/activities/trip/GGChartEntry;", "Lcom/github/mikephil/charting/data/Entry;", "x", "", "y", InfluenceConstants.TIME, "<init>", "(FFF)V", "getTime", "()F", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GGChartEntry extends Entry {
    private final float time;

    public GGChartEntry(float f, float f2, float f3) {
        super(f, f2);
        this.time = f3;
    }

    public final float getTime() {
        return this.time;
    }
}
