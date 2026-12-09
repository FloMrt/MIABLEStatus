package com.here.services.playback.internal.gnss;

import android.location.Location;
import com.here.odnp.gnss.IGnssManager;
import com.here.odnp.util.Log;
import com.here.posclient.GnssStatus;
import com.here.posclient.Status;
import com.here.services.playback.internal.util.PlaybackReader;

/* JADX INFO: loaded from: classes4.dex */
public class PlaybackGnssManager implements IGnssManager {
    private static final String TAG = "services.playback.internal.gnss.PlaybackGnssManager";
    private IGnssManager.IGnnsListener mGnssListener;
    private Location mLastKnownLocation;
    private final PlaybackReader mPlaybackReader;

    @Override // com.here.odnp.gnss.IGnssManager
    public void close() {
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
    public void stopGnssMeasurements() {
    }

    class GnssListenerProxy implements IGnssManager.IGnnsListener {
        private final IGnssManager.IGnnsListener mRealListener;

        GnssListenerProxy(IGnssManager.IGnnsListener iGnnsListener) {
            this.mRealListener = iGnnsListener;
        }

        @Override // com.here.odnp.gnss.IGnssManager.IGnnsListener
        public void onGnssLocationChanged(Location location, boolean z) {
            PlaybackGnssManager.this.mLastKnownLocation = location;
            this.mRealListener.onGnssLocationChanged(location, z);
        }

        @Override // com.here.odnp.gnss.IGnssManager.IGnnsListener
        public void onGnssStatusChanged(GnssStatus gnssStatus) {
            this.mRealListener.onGnssStatusChanged(gnssStatus);
        }

        @Override // com.here.odnp.gnss.IGnssManager.IGnnsListener
        public void onGnssMeasurementsReceived(Object obj) {
            this.mRealListener.onGnssMeasurementsReceived(obj);
        }

        @Override // com.here.odnp.gnss.IGnssManager.IGnnsListener
        public void onGnssStatusReceived(long j, Object obj) {
            this.mRealListener.onGnssStatusReceived(j, obj);
        }
    }

    public PlaybackGnssManager(PlaybackReader playbackReader) {
        this.mPlaybackReader = playbackReader;
    }

    @Override // com.here.odnp.gnss.IGnssManager
    public Location getLastKnownGnssLocation() {
        return this.mLastKnownLocation;
    }

    @Override // com.here.odnp.gnss.IGnssManager
    public synchronized boolean startListening(IGnssManager.IGnnsListener iGnnsListener, long j) {
        try {
            if (iGnnsListener == null) {
                Log.w(TAG, "startListening: listener is null -> ignored", new Object[0]);
                return false;
            }
            stopListening();
            GnssListenerProxy gnssListenerProxy = new GnssListenerProxy(iGnnsListener);
            this.mGnssListener = gnssListenerProxy;
            this.mPlaybackReader.addGnssListener(gnssListenerProxy);
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.here.odnp.gnss.IGnssManager
    public synchronized void stopListening() {
        IGnssManager.IGnnsListener iGnnsListener = this.mGnssListener;
        if (iGnnsListener == null) {
            return;
        }
        this.mPlaybackReader.removeGnssListener(iGnnsListener);
        this.mGnssListener = null;
    }

    @Override // com.here.odnp.gnss.IGnssManager
    public Status startGnss() {
        if (this.mPlaybackReader.startGnss()) {
            return Status.Ok;
        }
        return Status.GeneralError;
    }

    @Override // com.here.odnp.gnss.IGnssManager
    public Status startGnss(long j) {
        return startGnss();
    }

    @Override // com.here.odnp.gnss.IGnssManager
    public void stopGnss() {
        this.mPlaybackReader.stopGnss();
    }

    @Override // com.here.odnp.gnss.IGnssManager
    public Status startGnssMeasurements() {
        return Status.NotSupportedError;
    }
}
