package com.dquid.sdk.core;

import java.nio.ByteBuffer;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
class DQuidBLECrypter implements Crypter {
    private static final int BLOCK_SIZE = 16;
    Cipher localCipher;
    IvParameterSpec localIvParameterSpec;
    SecretKeySpec localSecretKeySpec;
    private byte[] mIv;
    private byte[] mKey;
    private boolean ready;

    @Override // com.dquid.sdk.core.Crypter
    public int paddingSize() {
        return 16;
    }

    public DQuidBLECrypter(byte[] bArr, byte[] bArr2) {
        this.ready = false;
        this.localIvParameterSpec = null;
        this.localSecretKeySpec = null;
        this.localCipher = null;
        if (bArr == null || bArr2 == null || bArr.length != 32 || bArr2.length != 16) {
            return;
        }
        this.mKey = ByteBuffer.wrap(bArr).array();
        this.mIv = ByteBuffer.wrap(bArr2).array();
        this.ready = true;
        this.localIvParameterSpec = new IvParameterSpec(this.mIv);
        this.localSecretKeySpec = new SecretKeySpec(this.mKey, "AES");
        try {
            this.localCipher = Cipher.getInstance("AES/CBC/NoPadding");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.dquid.sdk.core.Crypter
    public synchronized byte[] encrypt(byte[] bArr) {
        try {
            this.localCipher.init(1, this.localSecretKeySpec, this.localIvParameterSpec);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
        return this.localCipher.doFinal(fillArray(bArr, (byte) 0, 16));
    }

    @Override // com.dquid.sdk.core.Crypter
    public synchronized byte[] decrypt(byte[] bArr) {
        try {
            this.localCipher.init(2, this.localSecretKeySpec, this.localIvParameterSpec);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
        return this.localCipher.doFinal(bArr);
    }

    @Override // com.dquid.sdk.core.Crypter
    public boolean isReady() {
        return this.ready;
    }

    private static byte[] fillArray(byte[] bArr, byte b, int i) {
        if (bArr.length % i != 0) {
            int length = bArr.length + (i - (bArr.length % i));
            byte[] bArr2 = new byte[length];
            for (int i2 = 0; i2 < length; i2++) {
                if (i2 < bArr.length) {
                    bArr2[i2] = bArr[i2];
                } else {
                    bArr2[i2] = 0;
                }
            }
            return bArr2;
        }
        byte[] bArr3 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        return bArr3;
    }
}
