package org.apache.olingo.odata2.api;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
public class ODataServiceVersion {
    private static final Pattern DATASERVICEVERSIONPATTERN = Pattern.compile("(\\p{Digit}+\\.\\p{Digit}+)(:?;.*)?");
    public static final String V10 = "1.0";
    public static final String V20 = "2.0";
    public static final String V30 = "3.0";

    private ODataServiceVersion() {
    }

    public static boolean validateDataServiceVersion(String str) {
        Matcher matcher = DATASERVICEVERSIONPATTERN.matcher(str);
        if (matcher.matches()) {
            String strGroup = matcher.group(1);
            return "1.0".equals(strGroup) || V20.equals(strGroup) || V30.equals(strGroup);
        }
        throw new IllegalArgumentException(str);
    }

    public static boolean isBiggerThan(String str, String str2) {
        if (validateDataServiceVersion(str2) && validateDataServiceVersion(str)) {
            return Double.parseDouble(extractDataServiceVersionString(str)) > Double.parseDouble(extractDataServiceVersionString(str2));
        }
        throw new IllegalArgumentException("Illegal arguments: " + str2 + " and " + str);
    }

    private static String extractDataServiceVersionString(String str) {
        if (str != null) {
            return str.split(";")[0];
        }
        return null;
    }
}
