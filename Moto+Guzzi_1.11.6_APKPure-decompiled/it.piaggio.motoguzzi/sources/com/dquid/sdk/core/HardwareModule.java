package com.dquid.sdk.core;

/* JADX INFO: loaded from: classes.dex */
public abstract class HardwareModule {
    public HardwareModuleListener listener;

    public abstract boolean connect(DQUnit dQUnit);

    public abstract boolean disconnect(DQUnit dQUnit);

    public abstract DQConnectivityType getDQConnectivityType();

    public abstract Integer getIdentifier();

    public abstract boolean isAvailable();

    public abstract boolean sendData(DQUnit dQUnit, byte[] bArr);

    void setListener(HardwareModuleListener hardwareModuleListener) {
        this.listener = hardwareModuleListener;
    }
}
