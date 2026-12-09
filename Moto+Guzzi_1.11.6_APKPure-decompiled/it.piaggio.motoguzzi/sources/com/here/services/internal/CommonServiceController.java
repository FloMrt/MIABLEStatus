package com.here.services.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Process;
import android.os.RemoteException;
import com.here.odnp.config.OdnpConfigStatic;
import com.here.odnp.util.ClientLooper;
import com.here.odnp.util.Log;
import com.here.services.Api;
import com.here.services.HereLocationApiClient;
import com.onesignal.location.internal.common.LocationConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class CommonServiceController {
    private static final String TAG = "services.internal.CommonServiceController";
    private boolean mAutoDisconnect;
    private final HereLocationApiClient.ConnectionCallbacks mCallbacks;
    private final Context mContext;
    private final Handler mHandler;
    private ILocationServiceController mServiceController;
    private final Map<Api<? extends Api.Options>, ServiceController> mServices = new HashMap();
    private final Set<Api.ServiceOptions> mServiceOptions = new HashSet();
    private final ServiceConnection mConnection = new ServiceConnection() { // from class: com.here.services.internal.CommonServiceController.1
        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            Log.w(CommonServiceController.TAG, "onServiceDisconnected", new Object[0]);
            synchronized (CommonServiceController.this) {
                if (CommonServiceController.this.mServiceController == null) {
                    return;
                }
                CommonServiceController.this.mServiceController = null;
                CommonServiceController.this.onControllerDisconnected();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            Log.w(CommonServiceController.TAG, "onServiceConnected", new Object[0]);
            synchronized (CommonServiceController.this) {
                CommonServiceController.this.mServiceController = ILocationServiceController.Stub.asInterface(iBinder);
                CommonServiceController.this.onControllerConnected();
            }
        }
    };

    public CommonServiceController(Context context, List<Api.ServiceOptions> list, HereLocationApiClient.ConnectionCallbacks connectionCallbacks, Map<Api<? extends Api.Options>, Api.Options> map) {
        Log.v(TAG, "CommonServiceController", new Object[0]);
        if (context == null) {
            throw new IllegalArgumentException("context is null");
        }
        if (connectionCallbacks == null) {
            throw new IllegalArgumentException("callbacks is null");
        }
        this.mHandler = new Handler(ClientLooper.getLooper());
        this.mContext = context;
        this.mCallbacks = connectionCallbacks;
        if (Looper.myLooper() == null) {
            Looper.prepare();
        }
        for (Api.ServiceOptions serviceOptions : list) {
            if (serviceOptions != null) {
                this.mServiceOptions.add(serviceOptions);
            }
        }
        for (Map.Entry<Api<? extends Api.Options>, Api.Options> entry : map.entrySet()) {
            ServiceController serviceControllerCreateController = entry.getKey().createController(this.mContext, entry.getValue());
            if (serviceControllerCreateController != null) {
                if (entry.getValue() instanceof Api.ServiceOptions) {
                    this.mServiceOptions.add((Api.ServiceOptions) entry.getValue());
                }
                this.mServices.put(entry.getKey(), serviceControllerCreateController);
            }
        }
    }

    public synchronized void startServiceAndConnect() {
        if (isConnected()) {
            Log.v(TAG, "startServiceAndConnect: already connected -> ignored", new Object[0]);
            return;
        }
        if (this.mServices.isEmpty()) {
            Log.e(TAG, "startServiceAndConnect: no services defined -> ServiceConfigurationError", new Object[0]);
            this.mCallbacks.onConnectionFailed(HereLocationApiClient.Reason.ServiceConfigurationError);
            return;
        }
        Bundle serviceOptions = getServiceOptions();
        if (!validatePermissions(serviceOptions)) {
            Log.e(TAG, "startServiceAndConnect: Missing permissions", new Object[0]);
            this.mCallbacks.onConnectionFailed(HereLocationApiClient.Reason.MissingPermissions);
            return;
        }
        if (!UserConsent.isGranted(this.mContext)) {
            Log.e(TAG, "startServiceAndConnect: Missing user consent -> auto-disconnect", new Object[0]);
            this.mAutoDisconnect = true;
        }
        try {
            if (!ServiceUtil.bindLocationService(this.mContext, this.mConnection, serviceOptions)) {
                this.mCallbacks.onConnectionFailed(HereLocationApiClient.Reason.ServiceInitializationError);
            }
        } catch (ServiceNotFoundException unused) {
            this.mCallbacks.onConnectionFailed(HereLocationApiClient.Reason.ServiceNotFound);
        } catch (SecurityException unused2) {
            this.mCallbacks.onConnectionFailed(HereLocationApiClient.Reason.PermissionDenied);
        }
    }

    public void stopServiceAndDisconnect() {
        if (!isConnected()) {
            Log.v(TAG, "stopServiceAndDisconnect: not connected -> ignored", new Object[0]);
            return;
        }
        try {
            Log.i(TAG, "onControllerDisconnected: unbindService", new Object[0]);
            this.mContext.unbindService(this.mConnection);
            onControllerDisconnected();
        } catch (Exception unused) {
        }
    }

    public synchronized boolean isConnected() {
        return this.mServiceController != null;
    }

    public synchronized boolean changeServiceOptions(HereLocationApiClient.Options options) {
        try {
            if (options == null) {
                throw new IllegalArgumentException("options is null");
            }
            if (!isConnected()) {
                Log.w(TAG, "changeServiceOptions: not connected, ignored", new Object[0]);
                return false;
            }
            try {
                Bundle bundle = new Bundle();
                options.put(this.mContext, bundle);
                return this.mServiceController.updateOptions(bundle);
            } catch (RemoteException unused) {
                return false;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public boolean updateUserConsentState(boolean z) {
        if (UserConsent.update(this.mContext, z)) {
            Log.v(TAG, "updateUserConsentState: user consent has been ".concat(z ? "granted" : "revoked"), new Object[0]);
            if (z || !isConnected()) {
                return true;
            }
            processUserConsentStateChange(z);
            this.mHandler.post(new Runnable() { // from class: com.here.services.internal.CommonServiceController.2
                @Override // java.lang.Runnable
                public void run() {
                    CommonServiceController.this.stopServiceAndDisconnect();
                }
            });
            return true;
        }
        Log.v(TAG, "updateUserConsentState: user consent cannot be changed", new Object[0]);
        return false;
    }

    private boolean processUserConsentStateChange(boolean z) {
        try {
            return this.mServiceController.updateUserConsentState(z);
        } catch (RemoteException unused) {
            return false;
        }
    }

    public synchronized ServiceController getServiceController(Api<? extends Api.Options> api) {
        return this.mServices.get(api);
    }

    public String getServiceVersion() {
        return OdnpConfigStatic.SW_VERSION;
    }

    private Bundle getServiceOptions() {
        Bundle bundle = new Bundle();
        for (Api.ServiceOptions serviceOptions : this.mServiceOptions) {
            if (serviceOptions != null) {
                serviceOptions.put(this.mContext, bundle);
            }
        }
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onControllerDisconnected() {
        boolean z = false;
        try {
            synchronized (this) {
                z = this.mAutoDisconnect;
                Iterator it2 = new ArrayList(this.mServices.values()).iterator();
                while (it2.hasNext()) {
                    ((ServiceController) it2.next()).disconnect();
                }
                this.mServices.clear();
            }
            if (!z) {
                try {
                    this.mCallbacks.onDisconnected();
                } catch (Exception unused) {
                }
            }
            synchronized (this) {
                this.mServiceController = null;
            }
        } catch (Throwable th) {
            if (!z) {
                try {
                    this.mCallbacks.onDisconnected();
                } catch (Exception unused2) {
                }
            }
            synchronized (this) {
                this.mServiceController = null;
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void onControllerConnected() {
        if (this.mAutoDisconnect) {
            Log.e(TAG, "onControllerConnected: no service allowed without user consent", new Object[0]);
            processUserConsentStateChange(false);
            this.mHandler.post(new Runnable() { // from class: com.here.services.internal.CommonServiceController.3
                @Override // java.lang.Runnable
                public void run() {
                    CommonServiceController.this.stopServiceAndDisconnect();
                    CommonServiceController.this.mCallbacks.onConnectionFailed(HereLocationApiClient.Reason.UserConsentNotGranted);
                }
            });
        } else {
            Log.v(TAG, "onControllerConnected", new Object[0]);
            ServiceController.ConnectionListener connectionListener = new ServiceController.ConnectionListener() { // from class: com.here.services.internal.CommonServiceController.4
                final Set<Api<? extends Api.Options>> mConnectedApis = new HashSet();
                boolean mOnConnectedCalled = false;
                final Set<Api<? extends Api.Options>> mPendingApis;

                {
                    this.mPendingApis = new HashSet(CommonServiceController.this.mServices.keySet());
                }

                @Override // com.here.services.internal.ServiceController.ConnectionListener
                public void onServiceDisconnect(Api<? extends Api.Options> api) {
                    Log.i(CommonServiceController.TAG, "onServiceDisconnect: %s", api);
                    this.mConnectedApis.remove(api);
                    if (this.mPendingApis.isEmpty() && this.mConnectedApis.isEmpty()) {
                        CommonServiceController.this.mHandler.post(new Runnable() { // from class: com.here.services.internal.CommonServiceController.4.1
                            @Override // java.lang.Runnable
                            public void run() {
                                CommonServiceController.this.stopServiceAndDisconnect();
                            }
                        });
                    } else {
                        checkAndReportOnConnected();
                    }
                }

                @Override // com.here.services.internal.ServiceController.ConnectionListener
                public void onServiceConnectionFailed(Api<? extends Api.Options> api) {
                    Log.i(CommonServiceController.TAG, "onServiceConnectionFailed: %s", api);
                    this.mPendingApis.remove(api);
                    CommonServiceController.this.mCallbacks.onInitializationFailed(api);
                    if (this.mPendingApis.isEmpty() && this.mConnectedApis.isEmpty()) {
                        CommonServiceController.this.mHandler.post(new Runnable() { // from class: com.here.services.internal.CommonServiceController.4.2
                            @Override // java.lang.Runnable
                            public void run() {
                                CommonServiceController.this.stopServiceAndDisconnect();
                            }
                        });
                    } else {
                        checkAndReportOnConnected();
                    }
                }

                @Override // com.here.services.internal.ServiceController.ConnectionListener
                public void onServiceConnected(Api<? extends Api.Options> api) {
                    Log.i(CommonServiceController.TAG, "onServiceConnected: %s", api);
                    this.mConnectedApis.add(api);
                    this.mPendingApis.remove(api);
                    checkAndReportOnConnected();
                }

                synchronized void checkAndReportOnConnected() {
                    if (this.mOnConnectedCalled) {
                        return;
                    }
                    if (this.mPendingApis.isEmpty()) {
                        this.mOnConnectedCalled = CommonServiceController.this.mHandler.post(new Runnable() { // from class: com.here.services.internal.CommonServiceController.4.3
                            @Override // java.lang.Runnable
                            public void run() {
                                CommonServiceController.this.mCallbacks.onConnected();
                            }
                        });
                    }
                }
            };
            Iterator it2 = new ArrayList(this.mServices.values()).iterator();
            while (it2.hasNext()) {
                ((ServiceController) it2.next()).connect(connectionListener);
            }
        }
    }

    private boolean validatePermissions(Bundle bundle) {
        ArrayList<String> arrayList = new ArrayList();
        arrayList.add(LocationConstants.ANDROID_COARSE_LOCATION_PERMISSION_STRING);
        arrayList.add(LocationConstants.ANDROID_FINE_LOCATION_PERMISSION_STRING);
        boolean z = true;
        for (String str : arrayList) {
            if (this.mContext.checkPermission(str, Process.myPid(), Process.myUid()) != 0) {
                Log.e(TAG, "validatePermissions: Missing permission: %s", str);
                z = false;
            }
        }
        return z;
    }
}
