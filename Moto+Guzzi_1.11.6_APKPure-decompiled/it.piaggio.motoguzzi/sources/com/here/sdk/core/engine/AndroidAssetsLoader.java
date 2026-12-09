package com.here.sdk.core.engine;

import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
class AndroidAssetsLoader implements AssetsLoader {
    private static final String LOG_TAG = "AndroidAssetsLoader";
    private final Context m_context;

    public AndroidAssetsLoader(Context context) {
        this.m_context = context;
    }

    @Override // com.here.sdk.core.engine.AssetsLoader
    public String loadAsset(String str) {
        try {
            return loadAssetStream(str).toString("UTF-8");
        } catch (Exception e) {
            SDKLogger.error(LOG_TAG, "Failed to load " + str + " Error:" + e.toString());
            return "";
        }
    }

    @Override // com.here.sdk.core.engine.AssetsLoader
    public byte[] loadAssetBlob(String str) {
        return loadAssetStream(str).toByteArray();
    }

    @Override // com.here.sdk.core.engine.AssetsLoader
    public List<String> getSubfolderNames(String str) {
        String[] list = new String[0];
        try {
            list = this.m_context.getAssets().list(str);
        } catch (IOException e) {
            SDKLogger.error(LOG_TAG, "Failed to list assets at " + str + " Error: " + e.toString());
        }
        return Arrays.asList(list);
    }

    @Override // com.here.sdk.core.engine.AssetsLoader
    public String getAssetsPath() {
        return this.m_context.getFilesDir().getAbsolutePath();
    }

    @Override // com.here.sdk.core.engine.AssetsLoader
    public boolean checkAssetAvailability(String str) {
        try {
            this.m_context.getAssets().open(str).close();
            return true;
        } catch (Exception e) {
            SDKLogger.info(LOG_TAG, "Asset with path - " + str + " could not been found Error:" + e.toString());
            return false;
        }
    }

    private ByteArrayOutputStream loadAssetStream(String str) {
        try {
            InputStream inputStreamOpen = this.m_context.getAssets().open(str);
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = inputStreamOpen.read(bArr);
                    if (i != -1) {
                        byteArrayOutputStream.write(bArr, 0, i);
                    } else {
                        inputStreamOpen.close();
                        return byteArrayOutputStream;
                    }
                    SDKLogger.error(LOG_TAG, "Failed to load asset stream " + str + " Error:" + e.toString());
                    return new ByteArrayOutputStream();
                }
            } catch (Throwable th) {
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (Exception e) {
            SDKLogger.error(LOG_TAG, "Failed to load asset stream " + str + " Error:" + e.toString());
            return new ByteArrayOutputStream();
        }
    }
}
