package com.dquid.sdk.core;

import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
abstract class DriverModule {
    protected DriverModuleListener listener;

    abstract boolean fastSubscribeToProperties(DQUnit dQUnit, Collection<? extends DQProperty> collection, int i, boolean z);

    abstract boolean fastUnsubscribeFromProperties(DQUnit dQUnit, Collection<? extends DQProperty> collection, boolean z);

    abstract Integer getIdentifier();

    abstract void onAuthorizationDenied();

    abstract void onAuthorizationGranted();

    abstract void onConnection(DQUnit dQUnit);

    abstract void onDQUnitAvailable(DQUnit dQUnit);

    abstract void onDataReceivedFromUnit(DQUnit dQUnit, byte[] bArr);

    abstract void onDisconnection(DQUnit dQUnit);

    abstract boolean readProperties(DQUnit dQUnit, Collection<? extends DQProperty> collection, boolean z);

    abstract boolean readProperty(DQUnit dQUnit, DQProperty dQProperty, boolean z);

    abstract boolean subscribeToProperties(DQUnit dQUnit, Collection<? extends DQProperty> collection, boolean z);

    abstract boolean subscribeToProperty(DQUnit dQUnit, DQProperty dQProperty, boolean z);

    abstract boolean unsubscribeFromProperties(DQUnit dQUnit, Collection<? extends DQProperty> collection, boolean z);

    abstract boolean unsubscribeFromProperty(DQUnit dQUnit, DQProperty dQProperty, boolean z);

    abstract boolean writeToProperties(DQUnit dQUnit, Map<DQProperty, DQData> map, boolean z);

    abstract boolean writeToProperty(DQProperty dQProperty, DQData dQData, boolean z);

    DriverModule() {
    }

    void setListener(DriverModuleListener driverModuleListener) {
        this.listener = driverModuleListener;
    }
}
