package com.here.services.internal;

import android.content.Intent;
import android.os.IBinder;
import com.here.odnp.util.AssetCopyTask;
import com.here.odnp.util.Log;
import com.here.odnp.util.MasterThread;
import com.here.odnp.util.OdnpAssetManager;

/* JADX INFO: loaded from: classes4.dex */
public final class LocationService extends ServiceBase implements OdnpAssetManager.AsyncCopyListener {
    public static final /* synthetic */ int $r8$clinit = 0;
    private static final OdnpAssetManager.Asset[] ASSETS = {new OdnpAssetManager.Asset("config/publog.pem", false, true)};
    private static final String TAG = "services.internal.LocationService";
    private LocationServiceController mController;
    private AssetCopyTask mCopyTask;
    private MasterThread mMasterThread;

    static {
        try {
            Class.forName("android.os.AsyncTask");
        } catch (ClassNotFoundException unused) {
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        Log.v(TAG, "onCreate", new Object[0]);
        super.onCreate();
        MasterThread masterThread = MasterThread.getInstance();
        this.mMasterThread = masterThread;
        masterThread.start();
    }

    @Override // android.app.Service
    public void onDestroy() {
        Log.v(TAG, "onDestroy", new Object[0]);
        synchronized (this) {
            LocationServiceController locationServiceController = this.mController;
            if (locationServiceController != null) {
                locationServiceController.unBind();
            }
        }
        this.mMasterThread.stop();
        this.mMasterThread = null;
        super.onDestroy();
    }

    @Override // android.app.Service
    public synchronized IBinder onBind(Intent intent) {
        LocationServiceController locationServiceController = this.mController;
        if (locationServiceController == null) {
            if (!isLocationServiceControllerAction(intent)) {
                Log.e(TAG, "onBind: controller is null -> ignored", new Object[0]);
                return null;
            }
            Log.v(TAG, "onBind: creating new controller", new Object[0]);
            LocationServiceController locationServiceControllerOpenController = new LocationServiceController(this).openController(this.mCopyTask, intent.getExtras());
            this.mController = locationServiceControllerOpenController;
            if (locationServiceControllerOpenController == null) {
                Log.e(TAG, "onBind: openController failed -> service not usable", new Object[0]);
            }
            return this.mController;
        }
        return locationServiceController.onServiceBind(intent);
    }

    @Override // android.app.Service
    public synchronized boolean onUnbind(Intent intent) {
        if (this.mController == null) {
            return false;
        }
        if (isLocationServiceControllerAction(intent)) {
            Log.v(TAG, "onUnbind: controller unbind", new Object[0]);
            this.mController.unBind();
            return true;
        }
        return this.mController.onServiceUnbind(intent);
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public void onLowMemory() {
        Log.i(TAG, "onLowMemory", new Object[0]);
    }

    @Override // com.here.odnp.util.OdnpAssetManager.AsyncCopyListener
    public void asyncCopyFinished(boolean z) {
        if (z) {
            return;
        }
        Log.w(TAG, "asyncCopyFinished: Failed to copy assets to working directory!", new Object[0]);
    }

    synchronized void onAllBindingsClosed() {
        Log.v(TAG, "onAllBindingsClosed: All bound services have been closed -> stopping service", new Object[0]);
        LocationServiceController locationServiceController = this.mController;
        if (locationServiceController != null) {
            locationServiceController.close();
            this.mController = null;
        }
        stopSelf();
    }
}
