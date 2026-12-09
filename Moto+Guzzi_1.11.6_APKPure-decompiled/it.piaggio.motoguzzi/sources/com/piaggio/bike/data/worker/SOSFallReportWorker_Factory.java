package com.piaggio.bike.data.worker;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.piaggio.bike.data.repository.SosRepository;
import com.piaggio.bike.data.sos.SosManager;
import com.piaggio.bike.data.sos.SosNotificationManager;
import com.piaggio.bike.utils.LocationHelper;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class SOSFallReportWorker_Factory {
    private final Provider<String> brandProvider;
    private final Provider<LocationHelper> locationHelperProvider;
    private final Provider<SosManager> sosManagerProvider;
    private final Provider<SosNotificationManager> sosNotificationManagerProvider;
    private final Provider<SosRepository> sosRepositoryProvider;

    private SOSFallReportWorker_Factory(Provider<SosRepository> sosRepositoryProvider, Provider<LocationHelper> locationHelperProvider, Provider<String> brandProvider, Provider<SosManager> sosManagerProvider, Provider<SosNotificationManager> sosNotificationManagerProvider) {
        this.sosRepositoryProvider = sosRepositoryProvider;
        this.locationHelperProvider = locationHelperProvider;
        this.brandProvider = brandProvider;
        this.sosManagerProvider = sosManagerProvider;
        this.sosNotificationManagerProvider = sosNotificationManagerProvider;
    }

    public SOSFallReportWorker get(Context appContext, WorkerParameters workerParams) {
        return newInstance(appContext, workerParams, this.sosRepositoryProvider.get(), this.locationHelperProvider.get(), this.brandProvider.get(), this.sosManagerProvider.get(), this.sosNotificationManagerProvider.get());
    }

    public static SOSFallReportWorker_Factory create(Provider<SosRepository> sosRepositoryProvider, Provider<LocationHelper> locationHelperProvider, Provider<String> brandProvider, Provider<SosManager> sosManagerProvider, Provider<SosNotificationManager> sosNotificationManagerProvider) {
        return new SOSFallReportWorker_Factory(sosRepositoryProvider, locationHelperProvider, brandProvider, sosManagerProvider, sosNotificationManagerProvider);
    }

    public static SOSFallReportWorker newInstance(Context appContext, WorkerParameters workerParams, SosRepository sosRepository, LocationHelper locationHelper, String brand, SosManager sosManager, SosNotificationManager sosNotificationManager) {
        return new SOSFallReportWorker(appContext, workerParams, sosRepository, locationHelper, brand, sosManager, sosNotificationManager);
    }
}
