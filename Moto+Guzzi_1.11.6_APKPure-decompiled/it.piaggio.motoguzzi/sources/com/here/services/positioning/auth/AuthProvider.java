package com.here.services.positioning.auth;

import android.content.Context;
import android.os.RemoteException;
import com.here.odnp.util.Log;
import com.here.posclient.Status;
import com.here.posclient.auth.AuthData;
import com.here.services.HereLocationApiClient;
import com.here.services.internal.ServiceController;
import com.here.services.positioning.auth.internal.AuthClient;
import com.here.services.positioning.auth.internal.AuthListener;
import com.here.services.positioning.auth.internal.AuthServicesController;

/* JADX INFO: loaded from: classes4.dex */
public class AuthProvider implements AuthApi {
    private static final String TAG = "services.positioning.auth.AuthProvider";
    private final ServiceController.Provider<AuthServicesController> mProvider;

    static class ListenerBridge extends AuthListener.Stub {
        final AuthApi.Listener mListener;

        ListenerBridge(AuthApi.Listener listener) {
            this.mListener = listener;
        }

        @Override // com.here.services.positioning.auth.internal.AuthListener
        public void onAuthDataRequested() throws RemoteException {
            AuthApi.Listener listener = this.mListener;
            if (listener == null) {
                return;
            }
            listener.onAuthDataRequested();
        }
    }

    public AuthProvider(Context context, ServiceController.Provider<AuthServicesController> provider) {
        if (provider == null) {
            throw new IllegalArgumentException("provider is null");
        }
        this.mProvider = provider;
    }

    @Override // com.here.services.positioning.auth.AuthApi
    public Status setAuthData(HereLocationApiClient hereLocationApiClient, AuthData authData) {
        AuthClient client = getClient(hereLocationApiClient);
        if (client == null) {
            return Status.UsageError;
        }
        return client.setAuthData(authData);
    }

    @Override // com.here.services.positioning.auth.AuthApi
    public Status subscribe(HereLocationApiClient hereLocationApiClient, AuthApi.Listener listener) {
        AuthClient client = getClient(hereLocationApiClient);
        if (client == null) {
            return Status.UsageError;
        }
        return client.subscribe(new ListenerBridge(listener));
    }

    AuthClient getClient(HereLocationApiClient hereLocationApiClient) {
        AuthServicesController controller = this.mProvider.getController(hereLocationApiClient);
        if (controller == null) {
            Log.e(TAG, "getClient: controller is null, auth client instance not available", new Object[0]);
            return null;
        }
        return controller.getAuthClient();
    }
}
