package com.dquid.dquidpmp2.utils;

import com.dquid.sdk.utils.DQLog;

/* JADX INFO: loaded from: classes.dex */
public class DQPMP2Log {
    public static final int DQLOG_CATEGORY_PMP2 = 4;

    public static void info(String str, String str2, Object... objArr) {
        DQLog.i(4, str, str2, objArr);
    }

    public static void error(String str, String str2, Object... objArr) {
        DQLog.e(4, str, str2, objArr);
    }

    public static void debug(String str, String str2, Object... objArr) {
        DQLog.d(4, str, str2, objArr);
    }

    public static void verbose(String str, String str2, Object... objArr) {
        DQLog.v(4, str, str2, objArr);
    }

    public static void warn(String str, String str2, Object... objArr) {
        DQLog.w(4, str, str2, objArr);
    }

    public static void wtf(String str, String str2, Object... objArr) {
        DQLog.wtf(str, str2, objArr);
    }
}
