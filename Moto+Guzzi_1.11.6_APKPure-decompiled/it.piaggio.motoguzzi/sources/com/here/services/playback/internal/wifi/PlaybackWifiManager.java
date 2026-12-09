package com.here.services.playback.internal.wifi;

import android.util.Pair;
import com.here.odnp.util.Log;
import com.here.odnp.wifi.IWifiManager;
import com.here.posclient.WifiMeasurement;
import com.here.services.playback.internal.util.PlaybackReader;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class PlaybackWifiManager implements IWifiManager {
    private static final String TAG = "services.playback.internal.wifi.PlaybackWifiManager";
    private final PlaybackReader mPlaybackReader;
    private IWifiManager.IWifiListener mWifiListener;

    @Override // com.here.odnp.wifi.IWifiManager
    public boolean isWifiSupported() {
        return true;
    }

    @Override // com.here.odnp.wifi.IWifiManager
    public boolean isWifiThrottled() {
        return false;
    }

    public PlaybackWifiManager(PlaybackReader playbackReader) {
        this.mPlaybackReader = playbackReader;
    }

    @Override // com.here.odnp.wifi.IWifiManager
    public void open(IWifiManager.IWifiListener iWifiListener) {
        Log.v(TAG, "open: listener: %s", iWifiListener);
        this.mWifiListener = iWifiListener;
        this.mPlaybackReader.addWifiListener(iWifiListener);
    }

    @Override // com.here.odnp.wifi.IWifiManager
    public void close() {
        Log.v(TAG, "close: listener: %s", this.mWifiListener);
        this.mPlaybackReader.removeWifiListener(this.mWifiListener);
        this.mWifiListener = null;
    }

    @Override // com.here.odnp.wifi.IWifiManager
    public Pair<Long, List<WifiMeasurement>> getLastScanResult() {
        Log.v(TAG, "getLastScanResult", new Object[0]);
        return this.mPlaybackReader.getLastWifiScanResult();
    }

    @Override // com.here.odnp.wifi.IWifiManager
    public boolean startWifiScan() {
        Log.v(TAG, "startWifiScan", new Object[0]);
        return this.mPlaybackReader.startWifiScan();
    }

    @Override // com.here.odnp.wifi.IWifiManager
    public void cancelWifiScan() {
        Log.v(TAG, "cancelWifiScan", new Object[0]);
        this.mPlaybackReader.cancelWifiScan();
    }
}
