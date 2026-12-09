package com.piaggio.bike.ui.navigator.gpx.importroute.adapter;

import io.ticofab.androidgpxparser.parser.domain.WayPoint;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.joda.time.DateTime;

/* JADX INFO: compiled from: WaypointDiffItemCallback.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u0016\u0010\u0005\u001a\u00020\u0006*\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0002\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\b"}, d2 = {"id", "", "Lio/ticofab/androidgpxparser/parser/domain/WayPoint;", "getId", "(Lio/ticofab/androidgpxparser/parser/domain/WayPoint;)Ljava/lang/String;", "equalsObject", "", "other", "app_motoguzziRelease"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class WaypointDiffItemCallbackKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final String getId(WayPoint wayPoint) {
        return wayPoint.getLatitude() + "-" + wayPoint.getLongitude() + "-" + wayPoint.getElevation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean equalsObject(WayPoint wayPoint, WayPoint wayPoint2) {
        DateTime time;
        Long lValueOf = null;
        if (!Intrinsics.areEqual(wayPoint.getLatitude(), wayPoint2 != null ? wayPoint2.getLongitude() : null)) {
            return false;
        }
        if (!Intrinsics.areEqual(wayPoint.getLongitude(), wayPoint2 != null ? wayPoint2.getLongitude() : null)) {
            return false;
        }
        if (!Intrinsics.areEqual(wayPoint.getElevation(), wayPoint2 != null ? wayPoint2.getElevation() : null)) {
            return false;
        }
        if (!Intrinsics.areEqual(wayPoint.getName(), wayPoint2 != null ? wayPoint2.getName() : null)) {
            return false;
        }
        if (!Intrinsics.areEqual(wayPoint.getDesc(), wayPoint2 != null ? wayPoint2.getDesc() : null)) {
            return false;
        }
        if (!Intrinsics.areEqual(wayPoint.getType(), wayPoint2 != null ? wayPoint2.getType() : null)) {
            return false;
        }
        DateTime time2 = wayPoint.getTime();
        Long lValueOf2 = time2 != null ? Long.valueOf(time2.getMillis()) : null;
        if (wayPoint2 != null && (time = wayPoint2.getTime()) != null) {
            lValueOf = Long.valueOf(time.getMillis());
        }
        return Intrinsics.areEqual(lValueOf2, lValueOf);
    }
}
