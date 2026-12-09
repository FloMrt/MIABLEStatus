package com.here.odnp.gnss;

import android.content.Context;
import android.location.GnssStatus;
import com.here.odnp.util.Log;
import com.here.odnp.util.SafeHandler;

/* JADX INFO: loaded from: classes4.dex */
public class PlatformGnssManagerApi24 extends PlatformGnssManager {
    private GnssStatus.Callback mStatusCallback;

    @Override // com.here.odnp.gnss.PlatformGnssManager
    protected void startGnssTracing() {
    }

    PlatformGnssManagerApi24(Context context, SafeHandler safeHandler) {
        super(context, safeHandler);
    }

    @Override // com.here.odnp.gnss.PlatformGnssManager
    protected void stopGnssTracing() {
        if (this.mGnssMeasurementsStarted) {
            try {
                if (this.mStatusCallback == null) {
                    return;
                }
                this.mLocationManager.unregisterGnssStatusCallback(this.mStatusCallback);
                this.mStatusHandler.removeCallbacks(null);
                Log.d("odnp.gnss.PlatformGnssManager", "stopGnssTracing: tracing stopped", new Object[0]);
            } catch (Exception unused) {
            }
            this.mStatusCallback = null;
        }
    }

    protected void handleStartGnssTracing(GnssStatus.Callback callback) {
        if (this.mStatusCallback != null) {
            return;
        }
        try {
            this.mStatusCallback = callback;
            if (!this.mLocationManager.registerGnssStatusCallback(this.mStatusCallback, this.mStatusHandler)) {
                Log.w("odnp.gnss.PlatformGnssManager", "startGnssTracing: registerGnssStatusCallback failed", new Object[0]);
            } else {
                Log.d("odnp.gnss.PlatformGnssManager", "startGnssTracing: tracing started", new Object[0]);
            }
        } catch (Exception unused) {
        }
    }
}
