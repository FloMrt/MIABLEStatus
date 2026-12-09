package com.piaggio.bike.data.local;

import com.piaggio.bike.data.gpx.model.Route;
import com.piaggio.bike.database.entities.RouteEntity;
import kotlin.Metadata;

/* JADX INFO: compiled from: RouteLocalDataSource.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\f\u0010\u0003\u001a\u00020\u0002*\u00020\u0001H\u0002¨\u0006\u0004"}, d2 = {"toEntity", "Lcom/piaggio/bike/database/entities/RouteEntity;", "Lcom/piaggio/bike/data/gpx/model/Route;", "toDomain", "app_motoguzziRelease"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class RouteLocalDataSourceKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final RouteEntity toEntity(Route route) {
        return new RouteEntity(route.getId(), route.getUserId(), route.getTitle(), route.getWaypointCount(), route.getDuration(), route.getDistance(), route.getThumbnailPath(), route.getGpxPath(), route.getStatus().getValue(), route.getRemainingPoints(), route.getDisplayOrderIndex(), route.getCreatedAt());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Route toDomain(RouteEntity routeEntity) {
        return new Route(routeEntity.get_id(), routeEntity.getUserId(), routeEntity.getTitle(), routeEntity.getWaypointCount(), routeEntity.getDuration(), routeEntity.getDistance(), routeEntity.getThumbnailPath(), routeEntity.getGpxPath(), Route.Status.INSTANCE.convertFromValue(routeEntity.getStatus()), routeEntity.getRemainingPoints(), routeEntity.getDisplayOrderIndex(), routeEntity.getCreatedAt());
    }
}
