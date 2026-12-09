package com.here.sdk.mapmatcher;

import com.here.sdk.core.Location;
import com.here.sdk.navigation.MapMatchedLocation;

/* JADX INFO: loaded from: classes4.dex */
public final class MatchedLocation {
    public MapMatchedLocation mapMatchedLocation = null;
    public Location originalLocation;

    public MatchedLocation(Location location) {
        this.originalLocation = location;
    }
}
