package com.here.services.positioning.upload;

import android.content.Context;
import android.os.RemoteException;
import com.here.odnp.util.Log;
import com.here.posclient.Status;
import com.here.posclient.upload.UploadOptions;
import com.here.services.HereLocationApiClient;
import com.here.services.internal.ServiceController;
import com.here.services.positioning.upload.internal.UploadClient;
import com.here.services.positioning.upload.internal.UploadListener;
import com.here.services.positioning.upload.internal.UploadServicesController;

/* JADX INFO: loaded from: classes4.dex */
public class UploadProvider implements UploadApi {
    private static final String TAG = "services.positioning.upload.UploadProvider";
    private final ServiceController.Provider<UploadServicesController> mProvider;

    static class ListenerBridge extends UploadListener.Stub {
        final UploadApi.Listener mListener;

        ListenerBridge(UploadApi.Listener listener) {
            this.mListener = listener;
        }

        @Override // com.here.services.positioning.upload.internal.UploadListener
        public void onUploaded() throws RemoteException {
            UploadApi.Listener listener = this.mListener;
            if (listener == null) {
                return;
            }
            listener.onUploaded();
        }

        @Override // com.here.services.positioning.upload.internal.UploadListener
        public void onUploadFailed() throws RemoteException {
            UploadApi.Listener listener = this.mListener;
            if (listener == null) {
                return;
            }
            listener.onUploadFailed();
        }
    }

    public UploadProvider(Context context, ServiceController.Provider<UploadServicesController> provider) {
        if (provider == null) {
            throw new IllegalArgumentException("provider is null");
        }
        this.mProvider = provider;
    }

    @Override // com.here.services.positioning.upload.UploadApi
    public Status upload(HereLocationApiClient hereLocationApiClient, UploadOptions uploadOptions) {
        UploadClient client = getClient(hereLocationApiClient);
        if (client == null) {
            return Status.UsageError;
        }
        return client.upload(uploadOptions);
    }

    @Override // com.here.services.positioning.upload.UploadApi
    public void cancelUpload(HereLocationApiClient hereLocationApiClient) {
        UploadClient client = getClient(hereLocationApiClient);
        if (client != null) {
            client.cancelUpload();
        }
    }

    @Override // com.here.services.positioning.upload.UploadApi
    public Status subscribe(HereLocationApiClient hereLocationApiClient, UploadApi.Listener listener) {
        UploadClient client = getClient(hereLocationApiClient);
        if (client == null) {
            return Status.UsageError;
        }
        return client.subscribe(new ListenerBridge(listener));
    }

    UploadClient getClient(HereLocationApiClient hereLocationApiClient) {
        UploadServicesController controller = this.mProvider.getController(hereLocationApiClient);
        if (controller == null) {
            Log.e(TAG, "getClient: controller is null, upload client instance not available", new Object[0]);
            return null;
        }
        return controller.getUploadClient();
    }
}
