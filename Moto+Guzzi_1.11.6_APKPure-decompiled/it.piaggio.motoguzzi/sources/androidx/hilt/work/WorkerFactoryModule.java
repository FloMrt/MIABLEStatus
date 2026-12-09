package androidx.hilt.work;

import androidx.work.ListenableWorker;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.Multibinds;
import java.util.Map;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
@Module
abstract class WorkerFactoryModule {
    @Multibinds
    abstract Map<String, WorkerAssistedFactory<? extends ListenableWorker>> workerFactoriesMap();

    WorkerFactoryModule() {
    }

    @Provides
    static HiltWorkerFactory provideFactory(Map<String, Provider<WorkerAssistedFactory<? extends ListenableWorker>>> workerFactories) {
        return new HiltWorkerFactory(workerFactories);
    }
}
