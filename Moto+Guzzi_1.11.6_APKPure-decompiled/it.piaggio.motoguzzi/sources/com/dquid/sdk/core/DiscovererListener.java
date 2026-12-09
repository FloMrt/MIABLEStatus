package com.dquid.sdk.core;

/* JADX INFO: loaded from: classes.dex */
public interface DiscovererListener {
    void onDQUnitDiscovered(String str, HardwareIdentifier hardwareIdentifier);

    void onDiscoveryError(DQError dQError);
}
