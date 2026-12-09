package com.here.services.common;

/* JADX INFO: loaded from: classes4.dex */
public interface Types {

    public enum Source {
        Unspecified,
        LastKnown,
        Online,
        Cache,
        Hardware,
        Fusion,
        SensorFusion,
        HDGnss
    }

    public enum Storage {
        Internal,
        External,
        SecondaryExternal
    }

    public enum Technology {
        Gnss,
        Wlan,
        Cell,
        Cellular,
        ECell,
        LocationArea,
        Network,
        Country,
        Ip,
        Sensors,
        Map,
        TrackingArea,
        Rnc,
        ENodeB,
        System
    }
}
