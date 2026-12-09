package com.here.sdk.venue.routing;

import androidx.constraintlayout.core.motion.utils.TypedValues;

/* JADX INFO: loaded from: classes4.dex */
public enum IndoorRoutingError {
    NO_NETWORK(1),
    NO_ROUTE_FOUND(2),
    COULD_NOT_MATCH_ORIGIN(3),
    COULD_NOT_MATCH_DESTINATION(4),
    MAP_NOT_FOUND(5),
    PARSING_ERROR(6),
    UNKNOWN_ERROR(7),
    BAD_REQUEST(400),
    UNAUTHORIZED_ACCESS(TypedValues.CycleType.TYPE_CURVE_FIT),
    FORBIDDEN(TypedValues.CycleType.TYPE_ALPHA),
    NOT_FOUND(404),
    TOO_MANY_REQUESTS(429),
    INTERNAL_SERVER_ERROR(500),
    BAD_GATEWAY(TypedValues.PositionType.TYPE_DRAWPATH),
    SERVICE_UNAVAILABLE(TypedValues.PositionType.TYPE_PERCENT_WIDTH);

    public final int value;

    IndoorRoutingError(int i) {
        this.value = i;
    }
}
