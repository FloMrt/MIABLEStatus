package com.here.sdk.routing;

/* JADX INFO: loaded from: classes4.dex */
public enum StreetAttributes {
    RIGHT_DRIVING_SIDE(0),
    DIRT_ROAD(1),
    TUNNEL(2),
    BRIDGE(3),
    RAMP(4),
    ROUNDABOUT(5),
    UNDER_CONSTRUCTION(6),
    DIVIDED_ROAD(7),
    MOTORWAY(8),
    PRIVATE_ROAD(9),
    BUILT_UP_AREA(10),
    CONTROLLED_ACCESS_HIGHWAY(11);

    public final int value;

    StreetAttributes(int i) {
        this.value = i;
    }
}
