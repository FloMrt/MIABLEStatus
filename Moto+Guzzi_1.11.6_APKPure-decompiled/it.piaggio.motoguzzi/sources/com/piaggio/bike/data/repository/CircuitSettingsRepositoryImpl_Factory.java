package com.piaggio.bike.data.repository;

import com.piaggio.bike.database.dao.CornerByCornerSettingDao;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class CircuitSettingsRepositoryImpl_Factory implements Factory<CircuitSettingsRepositoryImpl> {
    private final Provider<CornerByCornerSettingDao> cornerByCornerSettingDaoProvider;

    private CircuitSettingsRepositoryImpl_Factory(Provider<CornerByCornerSettingDao> cornerByCornerSettingDaoProvider) {
        this.cornerByCornerSettingDaoProvider = cornerByCornerSettingDaoProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public CircuitSettingsRepositoryImpl get() {
        return newInstance(this.cornerByCornerSettingDaoProvider.get());
    }

    public static CircuitSettingsRepositoryImpl_Factory create(Provider<CornerByCornerSettingDao> cornerByCornerSettingDaoProvider) {
        return new CircuitSettingsRepositoryImpl_Factory(cornerByCornerSettingDaoProvider);
    }

    public static CircuitSettingsRepositoryImpl newInstance(CornerByCornerSettingDao cornerByCornerSettingDao) {
        return new CircuitSettingsRepositoryImpl(cornerByCornerSettingDao);
    }
}
