package com.here.odnp.util;

import android.content.Context;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes4.dex */
public class OdnpAssetManager {
    private static final String TAG = "odnp.util.OdnpAssetManager";

    public interface AsyncCopyListener {
        void asyncCopyFinished(boolean z);
    }

    public static class Asset {
        private final String mName;
        private final boolean mOverwrite;
        private final boolean mRequired;

        public Asset(String str, boolean z, boolean z2) {
            this.mName = str;
            this.mRequired = z;
            this.mOverwrite = z2;
        }

        public String getName() {
            return this.mName;
        }

        public boolean getRequired() {
            return this.mRequired;
        }

        public boolean getOverwrite() {
            return this.mOverwrite;
        }
    }

    public static AssetCopyTask asyncCopyAssets(Context context, Asset[] assetArr, AsyncCopyListener asyncCopyListener) {
        return new AssetCopyTask(context, asyncCopyListener).start(assetArr);
    }

    public static boolean copyAssets(Context context, Asset[] assetArr) {
        boolean zCopyAsset = true;
        for (Asset asset : assetArr) {
            zCopyAsset &= copyAsset(context, asset);
        }
        return zCopyAsset;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v11, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v6 */
    public static boolean copyAsset(Context context, Asset asset) throws Throwable {
        ?? r8;
        Throwable th;
        BufferedOutputStream bufferedOutputStream;
        IOException e;
        FileNotFoundException e2;
        boolean zMkdirs;
        File file = new File(OdnpFileManager.getPrivateDir(context), asset.getName());
        Log.v(TAG, "copyAsset: Copying '%s'' => '%s'", asset.getName(), file.getAbsolutePath());
        boolean z = true;
        if (file.exists() && !asset.getOverwrite()) {
            Log.v(TAG, "copyAsset: The file '%s'' already exists and overwrite disabled -> ignored", file.getAbsolutePath());
            return true;
        }
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(context.getAssets().open(asset.getName()));
            File parentFile = file.getParentFile();
            if (parentFile == null) {
                Log.e(TAG, "copyAsset: getParentFile is null", new Object[0]);
                OdnpIOUtils.close((InputStream) bufferedInputStream);
                return false;
            }
            boolean zExists = parentFile.exists();
            if (!zExists && !(zMkdirs = parentFile.mkdirs())) {
                r8 = zExists;
                r8 = zMkdirs;
                Log.e(TAG, "copyAsset: Could not create path '%s'", parentFile.getAbsolutePath());
                OdnpIOUtils.close((InputStream) bufferedInputStream);
                return false;
            }
            r8 = zExists;
            r8 = zMkdirs;
            r8 = zExists;
            try {
                try {
                    bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
                    try {
                        OdnpIOUtils.copy(bufferedInputStream, bufferedOutputStream);
                    } catch (FileNotFoundException e3) {
                        e2 = e3;
                        Log.w(TAG, "copyAsset: Unable to create file, error: %s", Log.getStackTraceString(e2));
                        z = false;
                    } catch (IOException e4) {
                        e = e4;
                        Log.w(TAG, "copyAsset: Unable to copy, error: %s", Log.getStackTraceString(e));
                        z = false;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    OdnpIOUtils.close((InputStream) bufferedInputStream);
                    OdnpIOUtils.close((OutputStream) r8);
                    throw th;
                }
            } catch (FileNotFoundException e5) {
                bufferedOutputStream = null;
                e2 = e5;
            } catch (IOException e6) {
                bufferedOutputStream = null;
                e = e6;
            } catch (Throwable th3) {
                r8 = 0;
                th = th3;
                OdnpIOUtils.close((InputStream) bufferedInputStream);
                OdnpIOUtils.close((OutputStream) r8);
                throw th;
            }
            return OdnpIOUtils.close((InputStream) bufferedInputStream) & z & OdnpIOUtils.close((OutputStream) bufferedOutputStream);
        } catch (IOException e7) {
            if (!asset.getRequired()) {
                return true;
            }
            Log.e(TAG, "copyAsset: Unable to find mandatory asset: '%s': %s", asset.getName(), Log.getStackTraceString(e7));
            return false;
        }
    }
}
