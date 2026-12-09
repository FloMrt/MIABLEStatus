package com.gigya.android.sdk.utils;

import com.gigya.android.sdk.Config;
import com.gigya.android.sdk.ui.Presenter;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import javax.ws.rs.core.MediaType;
import kotlin.text.Typography;
import org.apache.olingo.odata2.api.edm.Edm;

/* JADX INFO: loaded from: classes3.dex */
public class UrlUtils {
    public static String buildEncodedQuery(Map<String, Object> map) {
        if (map.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            Object value = entry.getValue();
            String key = entry.getKey();
            if (value != null) {
                sb.append(key);
                sb.append('=');
                sb.append(urlEncode(String.valueOf(entry.getValue())));
                sb.append(Typography.amp);
            }
        }
        if (sb.length() > 0) {
            sb.deleteCharAt(sb.length() - 1);
        }
        return sb.toString();
    }

    public static String urlEncode(String str) {
        try {
            return URLEncoder.encode(str, "UTF-8").replace("+", "%20").replace(MediaType.MEDIA_TYPE_WILDCARD, "%2A").replace("%7E", "~");
        } catch (Exception unused) {
            return null;
        }
    }

    public static String gzipDecode(byte[] bArr) throws IOException {
        StringBuilder sb = new StringBuilder();
        GZIPInputStream gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(bArr));
        InputStreamReader inputStreamReader = new InputStreamReader(gZIPInputStream);
        BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
        while (true) {
            String line = bufferedReader.readLine();
            if (line != null) {
                sb.append(line);
                sb.append("\n");
            } else {
                inputStreamReader.close();
                bufferedReader.close();
                gZIPInputStream.close();
                return sb.toString();
            }
        }
    }

    public static Map<String, Object> parseUrlParameters(String str) {
        HashMap map = new HashMap();
        if (str != null) {
            String[] strArrSplit = str.split("\\?");
            String[] strArrSplit2 = str.split("#");
            if (strArrSplit.length > 1) {
                parseUrlParameters(map, strArrSplit[1]);
                return map;
            }
            if (strArrSplit2.length > 1) {
                parseUrlParameters(map, strArrSplit2[1]);
            }
        }
        return map;
    }

    public static void parseUrlParameters(Map<String, Object> map, String str) {
        if (str == null) {
            return;
        }
        for (String str2 : str.split("&")) {
            String[] strArrSplit = str2.split(Constants.compare);
            try {
                if (strArrSplit.length > 1) {
                    map.put(strArrSplit[0], URLDecoder.decode(strArrSplit[1], "UTF8"));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static String getBaseUrl(String str, Config config) {
        StringBuilder sb = new StringBuilder();
        String[] strArrSplit = str.split("\\.");
        if (config.isCnameEnabled()) {
            sb.append("https://");
            sb.append(config.getCname());
            sb.append("/");
            sb.append(str);
            return sb.toString();
        }
        sb.append("https://");
        sb.append(strArrSplit[0]);
        sb.append(Edm.DELIMITER);
        sb.append(config.getApiDomain());
        sb.append("/");
        sb.append(str);
        return sb.toString();
    }

    public static boolean isGigyaScheme(String str) {
        return ObjectUtils.safeEquals(str, Presenter.Consts.REDIRECT_URL_SCHEME);
    }

    public static boolean checkUrl(String str) {
        try {
            new URL(str).toURI();
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
