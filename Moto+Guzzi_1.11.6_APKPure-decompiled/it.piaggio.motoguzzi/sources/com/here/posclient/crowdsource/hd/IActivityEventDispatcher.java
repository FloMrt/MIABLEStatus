package com.here.posclient.crowdsource.hd;

/* JADX INFO: loaded from: classes4.dex */
public interface IActivityEventDispatcher {
    void onDailyQuotaReached();

    void onDataUploadStarted();

    void onDataUploadStopped(long j);

    void onSensorUseStarted();

    void onSensorUseStopped();

    void onWifiScanStarted(long j);

    void onWifiScanStopped();
}
