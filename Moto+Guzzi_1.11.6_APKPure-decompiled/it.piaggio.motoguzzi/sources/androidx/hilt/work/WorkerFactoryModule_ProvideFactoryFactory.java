package androidx.hilt.work;

import androidx.work.ListenableWorker;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import java.util.Map;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class WorkerFactoryModule_ProvideFactoryFactory implements Factory<HiltWorkerFactory> {
    private final Provider<Map<String, Provider<WorkerAssistedFactory<? extends ListenableWorker>>>> workerFactoriesProvider;

    public WorkerFactoryModule_ProvideFactoryFactory(Provider<Map<String, Provider<WorkerAssistedFactory<? extends ListenableWorker>>>> workerFactoriesProvider) {
        this.workerFactoriesProvider = workerFactoriesProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public HiltWorkerFactory get() {
        return provideFactory(this.workerFactoriesProvider.get());
    }

    public static WorkerFactoryModule_ProvideFactoryFactory create(Provider<Map<String, Provider<WorkerAssistedFactory<? extends ListenableWorker>>>> workerFactoriesProvider) {
        return new WorkerFactoryModule_ProvideFactoryFactory(workerFactoriesProvider);
    }

    public static HiltWorkerFactory provideFactory(Map<String, Provider<WorkerAssistedFactory<? extends ListenableWorker>>> workerFactories) {
        return (HiltWorkerFactory) Preconditions.checkNotNullFromProvides(WorkerFactoryModule.provideFactory(workerFactories));
    }
}
