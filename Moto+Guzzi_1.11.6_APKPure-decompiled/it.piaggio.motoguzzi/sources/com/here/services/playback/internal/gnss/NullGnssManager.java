package com.here.services.playback.internal.gnss;

import android.location.Location;
import com.here.odnp.gnss.IGnssManager;
import com.here.odnp.util.Log;
import com.here.posclient.Status;

/* JADX INFO: loaded from: classes4.dex */
public class NullGnssManager implements IGnssManager {
    private static final String TAG = "services.playback.internal.gnss.NullGnssManager";

    @Override // com.here.odnp.gnss.IGnssManager
    public void close() {
    }

    @Override // com.here.odnp.gnss.IGnssManager
    public Location getLastKnownGnssLocation() {
        return null;
    }

    @Override // com.here.odnp.gnss.IGnssManager
    public Location getLastKnownLocation() {
        return null;
    }

    @Override // com.here.odnp.gnss.IGnssManager
    public boolean isGnssSupported() {
        return true;
    }

    @Override // com.here.odnp.gnss.IGnssManager
    public void stopGnss() {
    }

    @Override // com.here.odnp.gnss.IGnssManager
    public void stopGnssMeasurements() {
    }

    public NullGnssManager() {
        Log.v(TAG, "NullGnssManager", new Object[0]);
    }

    @Override // com.here.odnp.gnss.IGnssManager
    public synchronized boolean startListening(IGnssManager.IGnnsListener iGnnsListener, long j) {
        return true;
    }

    @Override // com.here.odnp.gnss.IGnssManager
    public synchronized void stopListening() {
    }

    @Override // com.here.odnp.gnss.IGnssManager
    public Status startGnss() {
        return Status.Ok;
    }

    @Override // com.here.odnp.gnss.IGnssManager
    public Status startGnss(long j) {
        return Status.Ok;
    }

    @Override // com.here.odnp.gnss.IGnssManager
    public Status startGnssMeasurements() {
        return Status.Ok;
    }
}
