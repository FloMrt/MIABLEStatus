package com.here.services.positioning.consent.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import com.here.odnp.util.Log;
import com.here.posclient.ConsentState;
import com.here.services.internal.IBoundService;
import com.here.services.internal.Manager;
import com.here.services.internal.ServiceUtil;

/* JADX INFO: loaded from: classes4.dex */
public class ConsentClient implements Manager {
    private static final String TAG = "services.positioning.internal.ConsentManagerClient";
    private IConsentClient mClient;
    private Connection mConnection;
    private final Context mContext;

    class Connection implements ServiceConnection {
        final Manager.ConnectionListener mListener;
        private IConsentClient mService;

        Connection(Manager.ConnectionListener connectionListener) {
            this.mListener = connectionListener;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                if (ServiceUtil.isServiceNotAvailableBinder(iBinder)) {
                    throw new RemoteException("service is not available");
                }
                Log.v(ConsentClient.TAG, "onServiceConnected: %s", iBinder.getInterfaceDescriptor());
                IConsentClient iConsentClientAsInterface = IConsentClient.Stub.asInterface(iBinder);
                this.mService = iConsentClientAsInterface;
                ConsentClient.this.handleServiceConnected(iConsentClientAsInterface);
                Manager.ConnectionListener connectionListener = this.mListener;
                if (connectionListener != null) {
                    connectionListener.onConnected();
                }
            } catch (RemoteException e) {
                Log.e(ConsentClient.TAG, "onServiceConnected: error: %s", e);
                synchronized (ConsentClient.this) {
                    if (ConsentClient.this.mConnection != null) {
                        ConsentClient.this.mContext.unbindService(this);
                        ConsentClient.this.mConnection = null;
                    }
                    Manager.ConnectionListener connectionListener2 = this.mListener;
                    if (connectionListener2 != null) {
                        connectionListener2.onConnectionFailed();
                    }
                }
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            Log.v(ConsentClient.TAG, "onServiceDisconnected: %s", this.mService);
            IConsentClient iConsentClient = this.mService;
            if (iConsentClient == null) {
                return;
            }
            ConsentClient.this.handleServiceDisconnected(iConsentClient);
            this.mService = null;
            Manager.ConnectionListener connectionListener = this.mListener;
            if (connectionListener != null) {
                connectionListener.onDisconnected();
            }
        }
    }

    public static ConsentClient open(Context context) {
        Log.v(TAG, "ConsentClient.open", new Object[0]);
        return new ConsentClient(context);
    }

    public synchronized void onConsentUpdated(ConsentState consentState) {
        Log.v(TAG, "ConsentClient.onConsentUpdated: state: %d", Integer.valueOf(consentState.stateCode));
        try {
            IConsentClient iConsentClient = this.mClient;
            if (iConsentClient != null) {
                iConsentClient.onConsentUpdated(consentState.stateCode);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "onConsentUpdated: error: %s", e);
        }
    }

    @Override // com.here.services.internal.Manager
    public void connect(Manager.ConnectionListener connectionListener) {
        bindService(connectionListener);
    }

    @Override // com.here.services.internal.Manager
    public synchronized void disconnect() {
        try {
            try {
                Connection connection = this.mConnection;
                if (connection != null) {
                    this.mContext.unbindService(connection);
                }
            } catch (Exception unused) {
                Log.w(TAG, "disconnect: unbindService error, service already disconnected?", new Object[0]);
            }
            this.mConnection = null;
        } catch (Throwable th) {
            this.mConnection = null;
            throw th;
        }
    }

    private synchronized void bindService(Manager.ConnectionListener connectionListener) {
        Log.v(TAG, "bindService", new Object[0]);
        if (this.mConnection == null) {
            try {
                Intent intent = ServiceUtil.getServiceInfo(this.mContext).getIntent();
                intent.setAction(IBoundService.ACTION_BIND_CONSENT_SERVICE);
                Connection connection = new Connection(connectionListener);
                this.mConnection = connection;
                if (!this.mContext.bindService(intent, connection, 64)) {
                    throw new RuntimeException();
                }
            } catch (Exception e) {
                Log.e(TAG, "bindService: error: %s", e);
                this.mConnection = null;
                connectionListener.onConnectionFailed();
            }
        } else {
            connectionListener.onConnected();
        }
    }

    private ConsentClient(Context context) {
        this.mContext = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void handleServiceConnected(IConsentClient iConsentClient) {
        Log.v(TAG, "handleServiceConnected", new Object[0]);
        this.mClient = iConsentClient;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void handleServiceDisconnected(IConsentClient iConsentClient) {
        if (iConsentClient != null) {
            if (iConsentClient.equals(this.mClient)) {
                this.mClient = null;
            }
        }
        disconnect();
    }
}
