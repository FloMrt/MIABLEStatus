package com.gigya.android.sdk;

import android.content.Context;
import android.os.Environment;
import android.util.Log;
import androidx.core.content.ContextCompat;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: classes3.dex */
public class GigyaLogger {
    private static boolean DEBUG = false;
    public static boolean IOC = false;
    private static final String LOG_TAG = "GigyaSDK";
    private static String _smartLoggerPath;

    public static void setDebugMode(boolean z) {
        DEBUG = z;
    }

    public static boolean isDebug() {
        return DEBUG;
    }

    public static void debug(String str, String str2) {
        if (DEBUG) {
            String strLogMessage = logMessage(str, str2);
            Log.d(LOG_TAG, strLogMessage);
            if (smartLogEnabled()) {
                appendLog(strLogMessage);
            }
        }
    }

    public static void error(String str, String str2) {
        if (DEBUG) {
            String strLogMessage = logMessage(str, str2);
            Log.e(LOG_TAG, strLogMessage);
            if (smartLogEnabled()) {
                appendLog(strLogMessage);
            }
        }
    }

    public static void info(String str, String str2) {
        if (DEBUG) {
            String strLogMessage = logMessage(str, str2);
            Log.i(LOG_TAG, strLogMessage);
            if (smartLogEnabled()) {
                appendLog(strLogMessage);
            }
        }
    }

    public static void ioc(String str, String str2) {
        if (DEBUG && IOC) {
            Log.d(LOG_TAG, logMessage(str, str2));
        }
    }

    private static String logMessage(String str, String str2) {
        return "<< " + str + " *** " + str2 + " >>";
    }

    public static void enableSmartLog(Context context) {
        _smartLoggerPath = context.getCacheDir().getAbsolutePath() + "/gsLog.file";
    }

    private static boolean smartLogEnabled() {
        return _smartLoggerPath != null;
    }

    private static void appendLog(String str) {
        File file = new File(_smartLoggerPath);
        try {
            if (!file.exists()) {
                file.createNewFile();
            }
            if (Integer.parseInt(String.valueOf(file.length() / 1024)) > 35) {
                file.delete();
                file.createNewFile();
            }
        } catch (IOException e) {
            e.printStackTrace();
            Log.e("GigyaLogger", "Failed to create new Gigya log file");
        }
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file, true));
            bufferedWriter.append((CharSequence) str);
            bufferedWriter.newLine();
            bufferedWriter.close();
        } catch (IOException e2) {
            Log.e("GigyaLogger", "Failed to write to Gigya log file");
            e2.printStackTrace();
        }
    }

    public static void exportSmartLog(Context context) {
        if (ContextCompat.checkSelfPermission(context, "android.permission.WRITE_EXTERNAL_STORAGE") != 0 || _smartLoggerPath == null) {
            return;
        }
        File file = new File(Environment.getExternalStorageDirectory().getAbsolutePath() + "/gsLog.txt");
        try {
            FileInputStream fileInputStream = new FileInputStream(new File(_smartLoggerPath));
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            FileChannel channel = fileInputStream.getChannel();
            channel.transferTo(0L, channel.size(), fileOutputStream.getChannel());
            fileInputStream.close();
            fileOutputStream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
