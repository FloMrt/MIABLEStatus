package com.here.sdk.mapdata;

import com.here.sdk.routing.TravelDirection;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class TrafficSignal {
    public int offsetInMeters;
    public List<TrafficSignalLocation> signalLocations = new ArrayList();
    public TravelDirection travelDirection;

    public TrafficSignal(int i, TravelDirection travelDirection) {
        this.offsetInMeters = i;
        this.travelDirection = travelDirection;
    }
}
