package com.dquid.cobolibrary.interfaces;

/* JADX INFO: loaded from: classes.dex */
public interface CoboHardwareModuleListener {
    void onCoboHardwareModuleConnection();

    void onCoboHardwareModuleDisconnection();

    void onCoboHardwareModuleError(Error error);

    void onCoboHardwareModuleReceiveData(byte[] bArr);
}
