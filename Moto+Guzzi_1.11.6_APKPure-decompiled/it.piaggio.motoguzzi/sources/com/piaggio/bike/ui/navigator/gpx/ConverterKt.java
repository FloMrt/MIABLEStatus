package com.piaggio.bike.ui.navigator.gpx;

import com.here.sdk.core.GeoCoordinates;
import com.here.sdk.core.Location;
import io.ticofab.androidgpxparser.parser.domain.RoutePoint;
import io.ticofab.androidgpxparser.parser.domain.TrackPoint;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Converter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u001a\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00040\u0001\u001a\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0001¨\u0006\b"}, d2 = {"convertTrackPointToLocation", "", "Lcom/here/sdk/core/Location;", "tracks", "Lio/ticofab/androidgpxparser/parser/domain/TrackPoint;", "convertRoutePointToLocation", "routes", "Lio/ticofab/androidgpxparser/parser/domain/RoutePoint;", "app_motoguzziRelease"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ConverterKt {
    public static final List<Location> convertTrackPointToLocation(List<? extends TrackPoint> tracks) {
        Intrinsics.checkNotNullParameter(tracks, "tracks");
        List<? extends TrackPoint> list = tracks;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (TrackPoint trackPoint : list) {
            Double latitude = trackPoint.getLatitude();
            Intrinsics.checkNotNullExpressionValue(latitude, "getLatitude(...)");
            double dDoubleValue = latitude.doubleValue();
            Double longitude = trackPoint.getLongitude();
            Intrinsics.checkNotNullExpressionValue(longitude, "getLongitude(...)");
            arrayList.add(new Location(new GeoCoordinates(dDoubleValue, longitude.doubleValue())));
        }
        return arrayList;
    }

    public static final List<Location> convertRoutePointToLocation(List<? extends RoutePoint> routes) {
        Intrinsics.checkNotNullParameter(routes, "routes");
        List<? extends RoutePoint> list = routes;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (RoutePoint routePoint : list) {
            Double latitude = routePoint.getLatitude();
            Intrinsics.checkNotNullExpressionValue(latitude, "getLatitude(...)");
            double dDoubleValue = latitude.doubleValue();
            Double longitude = routePoint.getLongitude();
            Intrinsics.checkNotNullExpressionValue(longitude, "getLongitude(...)");
            arrayList.add(new Location(new GeoCoordinates(dDoubleValue, longitude.doubleValue())));
        }
        return arrayList;
    }
}
