package com.here.odnp.gnss;

import android.content.Context;
import android.location.GnssMeasurementsEvent;
import android.location.GnssStatus;
import android.os.Handler;
import android.os.SystemClock;
import com.here.odnp.util.Log;
import com.here.odnp.util.SafeHandler;
import com.here.posclient.Status;

/* JADX INFO: loaded from: classes4.dex */
public class PlatformGnssManagerApi28 extends PlatformGnssManagerApi24 {
    private final Handler mGnssMeasurementHandler;
    protected GnssMeasurementsEvent.Callback mGnssMeasurementsListener;

    private class GnssStatusCallback extends GnssStatusCallbackAdapter {
        private GnssStatusCallback() {
        }

        @Override // com.here.odnp.gnss.GnssStatusCallbackAdapter, android.location.GnssStatus.Callback
        public void onSatelliteStatusChanged(GnssStatus gnssStatus) {
            super.onSatelliteStatusChanged(gnssStatus);
            if (PlatformGnssManagerApi28.this.mGnssMeasurementsStarted) {
                PlatformGnssManagerApi28.this.onUpdateStatus(SystemClock.elapsedRealtime(), gnssStatus);
            }
        }
    }

    PlatformGnssManagerApi28(Context context, SafeHandler safeHandler) {
        super(context, safeHandler);
        this.mGnssMeasurementHandler = new Handler(this.mHandler.getLooper());
    }

    @Override // com.here.odnp.gnss.PlatformGnssManager, com.here.odnp.gnss.IGnssManager
    public Status startGnssMeasurements() {
        if (!this.mActiveGnssStarted) {
            Log.w("odnp.gnss.PlatformGnssManager", "startGnssMeasurements: Cannot start measurements without active GNSS.", new Object[0]);
            return Status.GeneralError;
        }
        ensureGnssMeasurementCallbackExists();
        try {
            registerGnssMeasurementsCallback();
            Log.d("odnp.gnss.PlatformGnssManager", "startGnssMeasurements: gnss measurements started", new Object[0]);
            this.mGnssMeasurementsStarted = true;
            startGnssTracing();
            return Status.Ok;
        } catch (Exception unused) {
            return Status.GeneralError;
        }
    }

    @Override // com.here.odnp.gnss.PlatformGnssManager, com.here.odnp.gnss.IGnssManager
    public void stopGnssMeasurements() {
        super.stopGnssMeasurements();
        if (this.mGnssMeasurementsListener == null) {
            return;
        }
        try {
            unregisterGnssMeasurementsCallback();
            Log.d("odnp.gnss.PlatformGnssManager", "startGnssMeasurements: gnss measurements stopped", new Object[0]);
        } catch (Exception unused) {
        } finally {
            this.mGnssMeasurementsListener = null;
        }
    }

    @Override // com.here.odnp.gnss.PlatformGnssManagerApi24, com.here.odnp.gnss.PlatformGnssManager
    protected void startGnssTracing() {
        if (this.mGnssMeasurementsStarted) {
            handleStartGnssTracing(new GnssStatusCallback());
        }
    }

    private void ensureGnssMeasurementCallbackExists() {
        if (this.mGnssMeasurementsListener == null) {
            this.mGnssMeasurementsListener = new GnssMeasurementsEvent.Callback() { // from class: com.here.odnp.gnss.PlatformGnssManagerApi28.1
                @Override // android.location.GnssMeasurementsEvent.Callback
                public void onGnssMeasurementsReceived(GnssMeasurementsEvent gnssMeasurementsEvent) {
                    if (gnssMeasurementsEvent != null && PlatformGnssManagerApi28.this.mActiveGnssStarted) {
                        Log.v("odnp.gnss.PlatformGnssManager", "onGnssMeasurementsReceived: %s", gnssMeasurementsEvent);
                        PlatformGnssManagerApi28.this.onUpdateMeasurements(gnssMeasurementsEvent);
                    }
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void onUpdateMeasurements(GnssMeasurementsEvent gnssMeasurementsEvent) {
        if (this.mListener != null) {
            this.mListener.onGnssMeasurementsReceived(gnssMeasurementsEvent);
        }
    }

    protected void registerGnssMeasurementsCallback() {
        this.mLocationManager.registerGnssMeasurementsCallback(this.mGnssMeasurementsListener, this.mGnssMeasurementHandler);
    }

    protected void unregisterGnssMeasurementsCallback() {
        this.mLocationManager.unregisterGnssMeasurementsCallback(this.mGnssMeasurementsListener);
        this.mGnssMeasurementHandler.removeCallbacks(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void onUpdateStatus(long j, GnssStatus gnssStatus) {
        if (this.mListener != null) {
            this.mListener.onGnssStatusReceived(j, gnssStatus);
        }
    }
}
