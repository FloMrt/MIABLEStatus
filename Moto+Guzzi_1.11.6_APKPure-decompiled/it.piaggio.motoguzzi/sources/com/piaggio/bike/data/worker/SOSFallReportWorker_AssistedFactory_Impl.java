package com.piaggio.bike.data.worker;

import android.content.Context;
import androidx.work.WorkerParameters;
import dagger.internal.InstanceFactory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class SOSFallReportWorker_AssistedFactory_Impl implements SOSFallReportWorker_AssistedFactory {
    private final SOSFallReportWorker_Factory delegateFactory;

    SOSFallReportWorker_AssistedFactory_Impl(SOSFallReportWorker_Factory delegateFactory) {
        this.delegateFactory = delegateFactory;
    }

    @Override // androidx.hilt.work.WorkerAssistedFactory
    public SOSFallReportWorker create(Context context, WorkerParameters parameters) {
        return this.delegateFactory.get(context, parameters);
    }

    public static Provider<SOSFallReportWorker_AssistedFactory> create(SOSFallReportWorker_Factory delegateFactory) {
        return InstanceFactory.create(new SOSFallReportWorker_AssistedFactory_Impl(delegateFactory));
    }

    public static dagger.internal.Provider<SOSFallReportWorker_AssistedFactory> createFactoryProvider(SOSFallReportWorker_Factory delegateFactory) {
        return InstanceFactory.create(new SOSFallReportWorker_AssistedFactory_Impl(delegateFactory));
    }
}
