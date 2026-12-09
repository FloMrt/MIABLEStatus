package com.here.posclient;

/* JADX INFO: loaded from: classes4.dex */
public interface IPosClientObserver {
    void positionUpdate(PositionEstimate positionEstimate);

    void positioningError(int i, int i2);

    void positioningInfo(int i);
}
