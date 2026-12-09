package com.here.services.positioning.auth.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import com.here.odnp.util.Log;
import com.here.posclient.Status;
import com.here.posclient.auth.AuthData;
import com.here.posclient.auth.AuthUtils;
import com.here.services.internal.IBoundService;
import com.here.services.internal.Manager;
import com.here.services.internal.ServiceUtil;

/* JADX INFO: loaded from: classes4.dex */
public class AuthClient implements Manager {
    private static final String TAG = "services.positioning.internal.AuthManagerClient";
    private IAuthClient mClient;
    private Connection mConnection;
    private final Context mContext;

    class Connection implements ServiceConnection {
        final Manager.ConnectionListener mListener;
        private IAuthClient mService;

        Connection(Manager.ConnectionListener connectionListener) {
            this.mListener = connectionListener;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                if (ServiceUtil.isServiceNotAvailableBinder(iBinder)) {
                    throw new RemoteException("service is not available");
                }
                Log.v(AuthClient.TAG, "onServiceConnected: %s", iBinder.getInterfaceDescriptor());
                IAuthClient iAuthClientAsInterface = IAuthClient.Stub.asInterface(iBinder);
                this.mService = iAuthClientAsInterface;
                AuthClient.this.handleServiceConnected(iAuthClientAsInterface);
                Manager.ConnectionListener connectionListener = this.mListener;
                if (connectionListener != null) {
                    connectionListener.onConnected();
                }
            } catch (RemoteException e) {
                Log.e(AuthClient.TAG, "onServiceConnected: error: %s", e);
                synchronized (AuthClient.this) {
                    if (AuthClient.this.mConnection != null) {
                        AuthClient.this.mContext.unbindService(this);
                        AuthClient.this.mConnection = null;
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
            Log.v(AuthClient.TAG, "onServiceDisconnected: %s", this.mService);
            IAuthClient iAuthClient = this.mService;
            if (iAuthClient == null) {
                return;
            }
            AuthClient.this.handleServiceDisconnected(iAuthClient);
            this.mService = null;
            Manager.ConnectionListener connectionListener = this.mListener;
            if (connectionListener != null) {
                connectionListener.onDisconnected();
            }
        }
    }

    public static AuthClient open(Context context) {
        Log.v(TAG, "AuthClient.open", new Object[0]);
        return new AuthClient(context);
    }

    public synchronized Status setAuthData(AuthData authData) {
        try {
            IAuthClient iAuthClient = this.mClient;
            if (iAuthClient != null) {
                Bundle bundle = new Bundle();
                AuthUtils.authDataToBundle(bundle, authData);
                return Status.fromInt(iAuthClient.setAuthData(bundle));
            }
        } catch (RemoteException e) {
            Log.e(TAG, "setAuthData: error: %s", e);
        }
        return Status.InternalError;
    }

    public synchronized Status subscribe(AuthListener authListener) {
        try {
            IAuthClient iAuthClient = this.mClient;
            if (iAuthClient != null) {
                return Status.fromInt(iAuthClient.subscribe(authListener));
            }
            return Status.GeneralError;
        } catch (RemoteException e) {
            Log.e(TAG, "subscribe: error: %s", Log.getStackTraceString(e));
        }
        throw th;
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
                intent.setAction(IBoundService.ACTION_BIND_AUTH_SERVICE);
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

    private AuthClient(Context context) {
        this.mContext = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void handleServiceConnected(IAuthClient iAuthClient) {
        Log.v(TAG, "handleServiceConnected", new Object[0]);
        this.mClient = iAuthClient;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void handleServiceDisconnected(IAuthClient iAuthClient) {
        if (iAuthClient != null) {
            if (iAuthClient.equals(this.mClient)) {
                this.mClient = null;
            }
        }
        disconnect();
    }
}
