package com.sap.cec.marketing.ymkt.mobile.util;

import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: classes4.dex */
public class TimeStampFormatterUtil {
    public static String formatTimestamp(String str) {
        return "\\/Date(" + str + ")\\/";
    }

    public static String formatCuanTimestamp(Date date) {
        return new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss").format(date);
    }
}
