package com.here.services.crowdsource.internal;

import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import com.here.odnp.posclient.IPosClientManager;
import com.here.odnp.posclient.hd.IHdCrowdsourceSession;
import com.here.odnp.util.Log;
import com.here.posclient.crowdsource.hd.ActivityEvent;
import com.here.posclient.crowdsource.hd.ControlEvent;
import com.here.posclient.crowdsource.hd.IActivityEventDispatcher;
import com.here.services.crowdsource.hd.internal.IHdWifiCollectionActivityListener;
import com.here.services.crowdsource.hd.internal.IHdWifiCollectionController;
import com.here.services.internal.IBoundService;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class CrowdsourceClientService extends IHdWifiCollectionController.Stub implements IBoundService {
    private static final String TAG = "services.crowdsource.internal.CrowdsourceClientService";
    private final Map<IBinder, IActivityEventDispatcher> mDispatchers = new ConcurrentHashMap();
    private final IHdCrowdsourceSession mSession;

    @Override // com.here.services.internal.IBoundService
    public void unBind() {
    }

    public CrowdsourceClientService(IPosClientManager iPosClientManager, Intent intent) {
        Log.i(TAG, "CrowdsourceClientService", new Object[0]);
        if (iPosClientManager == null) {
            throw new IllegalArgumentException("posClientManager is null");
        }
        this.mSession = iPosClientManager.createHdCrowdsourceSession();
    }

    @Override // com.here.services.crowdsource.hd.internal.IHdWifiCollectionController
    public boolean sendEvent(String str) {
        ControlEvent controlEventValueOf = ControlEvent.valueOf(str);
        if (controlEventValueOf != null) {
            return this.mSession.sendEvent(controlEventValueOf);
        }
        Log.e(TAG, "sendEvent: unknown event %s", str);
        return false;
    }

    @Override // com.here.services.crowdsource.hd.internal.IHdWifiCollectionController
    public boolean setWifiIntervals(int i, int i2) {
        return this.mSession.setWifiIntervals(i, i2);
    }

    @Override // com.here.services.crowdsource.hd.internal.IHdWifiCollectionController
    public boolean registerActivityEvents(final IHdWifiCollectionActivityListener iHdWifiCollectionActivityListener) {
        if (this.mDispatchers.containsKey(iHdWifiCollectionActivityListener)) {
            return true;
        }
        IActivityEventDispatcher iActivityEventDispatcher = new IActivityEventDispatcher() { // from class: com.here.services.crowdsource.internal.CrowdsourceClientService.1
            @Override // com.here.posclient.crowdsource.hd.IActivityEventDispatcher
            public void onDataUploadStarted() {
                try {
                    ActivityEvent.Builder builder = new ActivityEvent.Builder();
                    builder.setType(ActivityEvent.Type.DataUploadStarted);
                    iHdWifiCollectionActivityListener.onActivityEvent(builder.build());
                } catch (RemoteException e) {
                    Log.e(CrowdsourceClientService.TAG, "onDataUploadStarted: error", e);
                }
            }

            @Override // com.here.posclient.crowdsource.hd.IActivityEventDispatcher
            public void onDataUploadStopped(long j) {
                try {
                    ActivityEvent.Builder builder = new ActivityEvent.Builder();
                    builder.setType(ActivityEvent.Type.DataUploadStopped);
                    builder.setUploadSize(j);
                    iHdWifiCollectionActivityListener.onActivityEvent(builder.build());
                } catch (RemoteException e) {
                    Log.e(CrowdsourceClientService.TAG, "onDataUploadStopped: error", e);
                }
            }

            @Override // com.here.posclient.crowdsource.hd.IActivityEventDispatcher
            public void onWifiScanStarted(long j) {
                try {
                    ActivityEvent.Builder builder = new ActivityEvent.Builder();
                    builder.setType(ActivityEvent.Type.WifiScanStarted);
                    builder.setWifiScanInterval(j);
                    iHdWifiCollectionActivityListener.onActivityEvent(builder.build());
                } catch (RemoteException e) {
                    Log.e(CrowdsourceClientService.TAG, "onWifiScanStarted: error", e);
                }
            }

            @Override // com.here.posclient.crowdsource.hd.IActivityEventDispatcher
            public void onWifiScanStopped() {
                try {
                    ActivityEvent.Builder builder = new ActivityEvent.Builder();
                    builder.setType(ActivityEvent.Type.WifiScanStopped);
                    iHdWifiCollectionActivityListener.onActivityEvent(builder.build());
                } catch (RemoteException e) {
                    Log.e(CrowdsourceClientService.TAG, "onWifiScanStopped: error", e);
                }
            }

            @Override // com.here.posclient.crowdsource.hd.IActivityEventDispatcher
            public void onSensorUseStarted() {
                try {
                    ActivityEvent.Builder builder = new ActivityEvent.Builder();
                    builder.setType(ActivityEvent.Type.SensorUseStarted);
                    iHdWifiCollectionActivityListener.onActivityEvent(builder.build());
                } catch (RemoteException e) {
                    Log.e(CrowdsourceClientService.TAG, "onSensorUseStarted: error", e);
                }
            }

            @Override // com.here.posclient.crowdsource.hd.IActivityEventDispatcher
            public void onSensorUseStopped() {
                try {
                    ActivityEvent.Builder builder = new ActivityEvent.Builder();
                    builder.setType(ActivityEvent.Type.SensorUseStopped);
                    iHdWifiCollectionActivityListener.onActivityEvent(builder.build());
                } catch (RemoteException e) {
                    Log.e(CrowdsourceClientService.TAG, "onSensorUseStopped: error", e);
                }
            }

            @Override // com.here.posclient.crowdsource.hd.IActivityEventDispatcher
            public void onDailyQuotaReached() {
                try {
                    ActivityEvent.Builder builder = new ActivityEvent.Builder();
                    builder.setType(ActivityEvent.Type.DailyQuotaReached);
                    iHdWifiCollectionActivityListener.onActivityEvent(builder.build());
                } catch (RemoteException e) {
                    Log.e(CrowdsourceClientService.TAG, "onDailyQuotaReached: error", e);
                }
            }
        };
        boolean zStartActivityEventListening = this.mSession.startActivityEventListening(iActivityEventDispatcher);
        if (zStartActivityEventListening) {
            this.mDispatchers.put(iHdWifiCollectionActivityListener.asBinder(), iActivityEventDispatcher);
        }
        return zStartActivityEventListening;
    }

    @Override // com.here.services.crowdsource.hd.internal.IHdWifiCollectionController
    public void unregisterActivityEvents(IHdWifiCollectionActivityListener iHdWifiCollectionActivityListener) {
        IActivityEventDispatcher iActivityEventDispatcherRemove = this.mDispatchers.remove(iHdWifiCollectionActivityListener.asBinder());
        if (iActivityEventDispatcherRemove == null) {
            return;
        }
        this.mSession.stopActivityEventListening(iActivityEventDispatcherRemove);
    }
}
