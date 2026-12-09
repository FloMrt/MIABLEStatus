package com.here.services.positioning.upload.internal;

import com.here.services.internal.Manager;
import com.here.services.internal.ServiceController;
import com.here.services.positioning.upload.UploadServices;

/* JADX INFO: loaded from: classes4.dex */
public class UploadServicesController implements ServiceController {
    private final UploadClient mClient;

    public UploadServicesController(UploadClient uploadClient) {
        this.mClient = uploadClient;
    }

    @Override // com.here.services.internal.ServiceController
    public void connect(final ServiceController.ConnectionListener connectionListener) {
        this.mClient.connect(new Manager.ConnectionListener() { // from class: com.here.services.positioning.upload.internal.UploadServicesController.1
            @Override // com.here.services.internal.Manager.ConnectionListener
            public void onDisconnected() {
                connectionListener.onServiceDisconnect(UploadServices.API);
            }

            @Override // com.here.services.internal.Manager.ConnectionListener
            public void onConnectionFailed() {
                connectionListener.onServiceConnectionFailed(UploadServices.API);
            }

            @Override // com.here.services.internal.Manager.ConnectionListener
            public void onConnected() {
                connectionListener.onServiceConnected(UploadServices.API);
            }
        });
    }

    @Override // com.here.services.internal.ServiceController
    public void disconnect() {
        this.mClient.disconnect();
    }

    public UploadClient getUploadClient() {
        return this.mClient;
    }
}
