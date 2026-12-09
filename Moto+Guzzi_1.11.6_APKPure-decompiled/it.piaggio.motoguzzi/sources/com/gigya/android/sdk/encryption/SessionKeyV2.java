package com.gigya.android.sdk.encryption;

import android.security.keystore.KeyGenParameterSpec;
import com.gigya.android.sdk.Gigya;
import com.gigya.android.sdk.reporting.ReportingManager;
import com.google.android.gms.stats.CodePackage;
import java.security.KeyStore;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

/* JADX INFO: loaded from: classes3.dex */
public class SessionKeyV2 {
    private String getAlias() {
        return "GS_ALIAS_V2";
    }

    public static boolean isUsed() {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            if (!keyStore.containsAlias("GS_ALIAS_V2")) {
                return false;
            }
            if (!keyStore.containsAlias("GS_ALIAS")) {
                return true;
            }
            keyStore.deleteEntry("GS_ALIAS");
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public SecretKey getKey() throws EncryptionException {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            if (!keyStore.containsAlias(getAlias())) {
                KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
                keyGenerator.init(new KeyGenParameterSpec.Builder(getAlias(), 3).setBlockModes(CodePackage.GCM).setEncryptionPaddings("NoPadding").build());
                return keyGenerator.generateKey();
            }
            return ((KeyStore.SecretKeyEntry) keyStore.getEntry(getAlias(), null)).getSecretKey();
        } catch (Exception e) {
            e.printStackTrace();
            ReportingManager.get().error(Gigya.VERSION, "core", "EncryptionException: unable to get/generate encryption key");
            throw new EncryptionException("GetKey: exception" + e.getMessage(), e.getCause());
        }
    }
}
