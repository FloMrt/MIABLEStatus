package com.dquid.sdk.core;

/* JADX INFO: compiled from: ConfigurationRequest.java */
/* JADX INFO: loaded from: classes.dex */
interface ConfigurationRequestListener {
    void onConfigurationReceived(DQUnit dQUnit, String str);

    void onConfigurationRequestFailed(DQUnit dQUnit, DQError dQError);
}
