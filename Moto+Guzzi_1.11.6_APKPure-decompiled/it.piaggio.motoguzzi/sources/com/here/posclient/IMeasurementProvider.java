package com.here.posclient;

/* JADX INFO: loaded from: classes4.dex */
public interface IMeasurementProvider {
    void cancelCellularScan();

    void cancelWifiScan();

    PositionEstimate getLastKnownPosition();

    int requestCurrentWlanList();

    boolean startCellularScan();

    int startGnss(long j);

    int startGnssMeasurements();

    boolean startWifiScan();

    void stopGnss();

    void stopGnssMeasurements();

    int subscribe(int i);

    int supportedCellMeasurementTypes();

    int supportedMeasurementTypes();

    void unsubscribe(int i);
}
