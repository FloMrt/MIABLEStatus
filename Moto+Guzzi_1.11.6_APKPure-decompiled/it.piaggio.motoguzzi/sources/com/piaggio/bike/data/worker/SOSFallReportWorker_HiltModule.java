package com.piaggio.bike.data.worker;

import androidx.hilt.work.WorkerAssistedFactory;
import androidx.work.ListenableWorker;
import dagger.Binds;
import dagger.Module;
import dagger.multibindings.IntoMap;
import dagger.multibindings.StringKey;

/* JADX INFO: loaded from: classes4.dex */
@Module
public interface SOSFallReportWorker_HiltModule {
    @Binds
    @StringKey("com.piaggio.bike.data.worker.SOSFallReportWorker")
    @IntoMap
    WorkerAssistedFactory<? extends ListenableWorker> bind(SOSFallReportWorker_AssistedFactory factory);
}
