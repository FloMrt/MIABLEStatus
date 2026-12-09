package com.sap.cec.marketing.ymkt.mobile.util;

import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Set;
import org.apache.olingo.odata2.core.ep.util.XmlMetadataConstants;

/* JADX INFO: loaded from: classes4.dex */
public class URLBuilder {
    public static String buildMarketingLocationURLQuery(String str, String str2) throws UnsupportedEncodingException {
        return str + "?" + encodeCharacters(Constants.DOLLAR) + "filter=PostalCode" + encodeCharacters(" ") + Constants.equalizer + encodeCharacters(Constants.QUOTES) + str2 + encodeCharacters(Constants.QUOTES);
    }

    public static String encodeCharacters(String str) throws UnsupportedEncodingException {
        return URLEncoder.encode(str, "UTF-8");
    }

    public static String buildOfferContentQuery(String str, Set<String> set, int i) throws UnsupportedEncodingException {
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        for (String str2 : set) {
            Log.d(XmlMetadataConstants.EDM_ENTITY_TYPE_KEY, str2);
            arrayList.add(str2);
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (i2 == arrayList.size() - 1) {
                sb.append(Constants.searchMarketingLocationKey);
                sb.append(encodeCharacters(" "));
                sb.append(Constants.equalizer);
                sb.append(encodeCharacters(" "));
                sb.append(encodeCharacters(Constants.QUOTES));
                sb.append((String) arrayList.get(i2));
                sb.append(encodeCharacters(Constants.QUOTES));
            } else {
                sb.append(Constants.searchMarketingLocationKey);
                sb.append(encodeCharacters(" "));
                sb.append(Constants.equalizer);
                sb.append(encodeCharacters(" "));
                sb.append(encodeCharacters(Constants.QUOTES));
                sb.append((String) arrayList.get(i2));
                sb.append(encodeCharacters(Constants.QUOTES));
                sb.append(Constants.COMBINER_OR);
            }
        }
        Log.d("dynamic query", sb.toString());
        String str3 = str + "?" + encodeCharacters(Constants.DOLLAR) + "top=" + i + "&" + encodeCharacters(" ") + encodeCharacters(Constants.DOLLAR) + "filter=" + encodeCharacters(Constants.INITIALIZER) + ((Object) sb) + encodeCharacters(Constants.CLOSER) + encodeCharacters(" ") + "&" + encodeCharacters(" ") + Constants.COMM_MEDIUM_ID + encodeCharacters(" ") + Constants.equalizer + encodeCharacters(" ") + encodeCharacters(Constants.QUOTES) + "MOBILE_APP" + encodeCharacters(Constants.QUOTES);
        Log.d("URL", str3);
        return str3.toString();
    }
}
