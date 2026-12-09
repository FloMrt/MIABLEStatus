package com.here.odnp.util;

import android.content.Context;
import android.os.Environment;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes4.dex */
public class OdnpFileManager {
    private static final String EXTERNALDATA_DIR = ".here-positioning";
    private static final String PRIVATE_DATA_DIR = "data";
    private static final String TAG = "odnp.util.FileManager";
    private static final String TRACE_DIR = "trace";

    public static File getPrivateDir(Context context) {
        File dir = context.getDir("data", 0);
        Log.v(TAG, "getPrivateDir: %s", dir);
        if (dir != null && !dir.exists()) {
            dir.mkdirs();
        }
        return dir;
    }

    public static File getDataDir(Context context) {
        if (Environment.isExternalStorageRemovable()) {
            return getPrivateDir(context);
        }
        return new File(Environment.getExternalStorageDirectory(), EXTERNALDATA_DIR);
    }

    public static File getLogDir(Context context) {
        if (!"mounted".equals(Environment.getExternalStorageState())) {
            return new File(context.getFilesDir(), TRACE_DIR);
        }
        return new File(context.getExternalFilesDir(null), TRACE_DIR);
    }

    public static boolean copy(File file, File file2) throws Throwable {
        File[] fileArrListFiles;
        if (file.isDirectory()) {
            if ((!file2.isDirectory() && !file2.mkdirs()) || (fileArrListFiles = file.listFiles()) == null) {
                return false;
            }
            for (File file3 : fileArrListFiles) {
                if (!copy(file3, new File(file2, file3.getName()))) {
                    return false;
                }
            }
            return true;
        }
        copyData(file, file2);
        return true;
    }

    private static boolean copyData(File file, File file2) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        BufferedInputStream bufferedInputStream = null;
        try {
            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file));
            try {
                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file2));
                try {
                    OdnpIOUtils.copy(bufferedInputStream2, bufferedOutputStream);
                    return OdnpIOUtils.close((OutputStream) bufferedOutputStream) & OdnpIOUtils.close((InputStream) bufferedInputStream2);
                } catch (Exception unused) {
                    bufferedInputStream = bufferedInputStream2;
                    OdnpIOUtils.close((InputStream) bufferedInputStream);
                    OdnpIOUtils.close((OutputStream) bufferedOutputStream);
                    return false;
                } catch (Throwable th) {
                    th = th;
                    bufferedInputStream = bufferedInputStream2;
                    OdnpIOUtils.close((InputStream) bufferedInputStream);
                    OdnpIOUtils.close((OutputStream) bufferedOutputStream);
                    throw th;
                }
            } catch (Exception unused2) {
                bufferedOutputStream = null;
            } catch (Throwable th2) {
                th = th2;
                bufferedOutputStream = null;
            }
        } catch (Exception unused3) {
            bufferedOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            bufferedOutputStream = null;
        }
    }
}
