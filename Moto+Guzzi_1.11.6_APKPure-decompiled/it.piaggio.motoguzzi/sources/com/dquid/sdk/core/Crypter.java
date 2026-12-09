package com.dquid.sdk.core;

/* JADX INFO: loaded from: classes.dex */
interface Crypter {
    byte[] decrypt(byte[] bArr);

    byte[] encrypt(byte[] bArr);

    boolean isReady();

    int paddingSize();
}
