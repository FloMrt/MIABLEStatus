package org.apache.olingo.odata2.core.commons;

import com.facebook.internal.AnalyticsEvents;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.regex.Pattern;
import org.apache.olingo.odata2.api.edm.Edm;
import org.apache.olingo.odata2.core.debug.ODataDebugResponseWrapper;
import org.apache.olingo.odata2.core.ep.util.FormatXml;

/* JADX INFO: loaded from: classes5.dex */
public class ContentType {
    public static final ContentType APPLICATION_ATOM_SVC;
    public static final ContentType APPLICATION_ATOM_SVC_CS_UTF_8;
    public static final ContentType APPLICATION_ATOM_XML;
    public static final ContentType APPLICATION_ATOM_XML_CS_UTF_8;
    public static final ContentType APPLICATION_ATOM_XML_ENTRY;
    public static final ContentType APPLICATION_ATOM_XML_ENTRY_CS_UTF_8;
    public static final ContentType APPLICATION_ATOM_XML_FEED;
    public static final ContentType APPLICATION_ATOM_XML_FEED_CS_UTF_8;
    public static final ContentType APPLICATION_JSON;
    public static final ContentType APPLICATION_JSON_CS_UTF_8;
    public static final ContentType APPLICATION_JSON_ODATA_VERBOSE;
    public static final ContentType APPLICATION_OCTET_STREAM;
    public static final ContentType APPLICATION_XML;
    public static final ContentType APPLICATION_XML_CS_UTF_8;
    public static final String CHARSET_UTF_8 = "utf-8";
    private static final Set<String> KNOWN_MIME_TYPES;
    private static final String MEDIA_TYPE_WILDCARD = "*";
    public static final ContentType MULTIPART_MIXED;
    public static final String PARAMETER_CHARSET = "charset";
    private static final String PARAMETER_KEY_VALUE_SEPARATOR = "=";
    public static final String PARAMETER_ODATA = "odata";
    public static final String PARAMETER_Q = "q";
    private static final String PARAMETER_SEPARATOR = ";";
    public static final String PARAMETER_TYPE = "type";
    private static final Comparator<String> Q_PARAMETER_COMPARATOR;
    private static final Pattern Q_PARAMETER_VALUE_PATTERN;
    public static final ContentType TEXT_PLAIN;
    public static final ContentType TEXT_PLAIN_CS_UTF_8;
    private static final String TYPE_SUBTYPE_SEPARATOR = "/";
    private static final String VERBOSE = "verbose";
    private static final char WHITESPACE_CHAR = ' ';
    public static final ContentType WILDCARD;
    private final ODataFormat odataFormat;
    private final Map<String, String> parameters;
    private final String subtype;
    private final String type;

    public enum ODataFormat {
        ATOM,
        XML,
        JSON,
        MIME,
        CUSTOM
    }

    private static boolean isLws(char c) {
        return c == '\t' || c == '\n' || c == '\r' || c == ' ';
    }

    public int hashCode() {
        return 1;
    }

    static {
        HashSet hashSet = new HashSet();
        KNOWN_MIME_TYPES = hashSet;
        hashSet.add("audio");
        hashSet.add("image");
        hashSet.add(AnalyticsEvents.PARAMETER_SHARE_DIALOG_CONTENT_VIDEO);
        hashSet.add("multipart");
        hashSet.add("text");
        Q_PARAMETER_COMPARATOR = new Comparator<String>() { // from class: org.apache.olingo.odata2.core.commons.ContentType.1
            @Override // java.util.Comparator
            public int compare(String str, String str2) {
                return ContentType.parseQParameterValue(str2).compareTo(ContentType.parseQParameterValue(str));
            }
        };
        Q_PARAMETER_VALUE_PATTERN = Pattern.compile("1|0|1\\.0{1,3}|0\\.\\d{1,3}");
        WILDCARD = new ContentType("*", "*");
        ContentType contentType = new ContentType("application", Edm.PREFIX_XML, ODataFormat.XML);
        APPLICATION_XML = contentType;
        APPLICATION_XML_CS_UTF_8 = create(contentType, "charset", CHARSET_UTF_8);
        ContentType contentType2 = new ContentType("application", "atom+xml", ODataFormat.ATOM);
        APPLICATION_ATOM_XML = contentType2;
        APPLICATION_ATOM_XML_CS_UTF_8 = create(contentType2, "charset", CHARSET_UTF_8);
        ContentType contentType3 = new ContentType("application", "atom+xml", ODataFormat.ATOM, parameterMap("type", FormatXml.ATOM_ENTRY));
        APPLICATION_ATOM_XML_ENTRY = contentType3;
        APPLICATION_ATOM_XML_ENTRY_CS_UTF_8 = create(contentType3, "charset", CHARSET_UTF_8);
        ContentType contentType4 = new ContentType("application", "atom+xml", ODataFormat.ATOM, parameterMap("type", FormatXml.ATOM_FEED));
        APPLICATION_ATOM_XML_FEED = contentType4;
        APPLICATION_ATOM_XML_FEED_CS_UTF_8 = create(contentType4, "charset", CHARSET_UTF_8);
        ContentType contentType5 = new ContentType("application", "atomsvc+xml", ODataFormat.ATOM);
        APPLICATION_ATOM_SVC = contentType5;
        APPLICATION_ATOM_SVC_CS_UTF_8 = create(contentType5, "charset", CHARSET_UTF_8);
        ContentType contentType6 = new ContentType("application", ODataDebugResponseWrapper.ODATA_DEBUG_JSON, ODataFormat.JSON);
        APPLICATION_JSON = contentType6;
        APPLICATION_JSON_ODATA_VERBOSE = create(contentType6, PARAMETER_ODATA, VERBOSE);
        APPLICATION_JSON_CS_UTF_8 = create(contentType6, "charset", CHARSET_UTF_8);
        APPLICATION_OCTET_STREAM = new ContentType("application", "octet-stream");
        ContentType contentType7 = new ContentType("text", "plain");
        TEXT_PLAIN = contentType7;
        TEXT_PLAIN_CS_UTF_8 = create(contentType7, "charset", CHARSET_UTF_8);
        MULTIPART_MIXED = new ContentType("multipart", "mixed");
    }

    private ContentType(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Type parameter MUST NOT be null.");
        }
        this.odataFormat = ODataFormat.CUSTOM;
        this.type = validateType(str);
        this.subtype = null;
        this.parameters = Collections.EMPTY_MAP;
    }

    private ContentType(String str, String str2) {
        this(str, str2, ODataFormat.CUSTOM, null);
    }

    private ContentType(String str, String str2, ODataFormat oDataFormat) {
        this(str, str2, oDataFormat, null);
    }

    private ContentType(String str, String str2, ODataFormat oDataFormat, Map<String, String> map) {
        if ((str == null || "*".equals(str)) && !"*".equals(str2)) {
            throw new IllegalArgumentException("Illegal combination of WILDCARD type with NONE WILDCARD subtype.");
        }
        this.odataFormat = oDataFormat;
        this.type = validateType(str);
        this.subtype = validateType(str2);
        if (map == null) {
            this.parameters = Collections.EMPTY_MAP;
            return;
        }
        TreeMap treeMap = new TreeMap(new Comparator<String>() { // from class: org.apache.olingo.odata2.core.commons.ContentType.2
            @Override // java.util.Comparator
            public int compare(String str3, String str4) {
                return str3.compareToIgnoreCase(str4);
            }
        });
        this.parameters = treeMap;
        treeMap.putAll(map);
        treeMap.remove(PARAMETER_Q);
    }

    private String validateType(String str) {
        if (str == null || str.isEmpty()) {
            return "*";
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (str.charAt(i) == ' ') {
                throw new IllegalArgumentException("Illegal whitespace found for type '" + str + "'.");
            }
        }
        return str;
    }

    public static boolean isParseable(String str) {
        try {
            return create(str) != null;
        } catch (IllegalArgumentException unused) {
        }
    }

    public static boolean isParseableAsCustom(String str) {
        try {
            return create(str) != null;
        } catch (IllegalArgumentException unused) {
        }
    }

    public static ContentType create(String str, String str2) {
        return new ContentType(str, str2, mapToODataFormat(str, str2), null);
    }

    public static ContentType create(String str, String str2, Map<String, String> map) {
        return new ContentType(str, str2, mapToODataFormat(str, str2), map);
    }

    public static ContentType create(ContentType contentType, String str, String str2) {
        ContentType contentType2 = new ContentType(contentType.type, contentType.subtype, contentType.odataFormat, contentType.parameters);
        contentType2.parameters.put(str, str2);
        return contentType2;
    }

    public static ContentType create(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Parameter format MUST NOT be NULL.");
        }
        String[] strArrSplit = str.split(PARAMETER_SEPARATOR, 2);
        String str2 = strArrSplit[0];
        Map<String, String> parameters = parseParameters(strArrSplit.length > 1 ? strArrSplit[1] : null);
        if (str2.contains("/")) {
            String[] strArrSplit2 = str2.split("/");
            if (strArrSplit2.length == 2) {
                String str3 = strArrSplit2[0];
                if (str3 == null || str3.isEmpty()) {
                    throw new IllegalArgumentException("No type found in format '" + str + "'.");
                }
                String str4 = strArrSplit2[1];
                if (str4 == null || str4.isEmpty()) {
                    throw new IllegalArgumentException("No subtype found in format '" + str + "'.");
                }
                return create(strArrSplit2[0], strArrSplit2[1], parameters);
            }
            throw new IllegalArgumentException("Too many '/' in format '" + str + "'.");
        }
        if ("*".equals(str2)) {
            return WILDCARD;
        }
        throw new IllegalArgumentException("No separator '/' was found in format '" + str + "'.");
    }

    public static ContentType createAsCustom(String str) {
        ContentType contentType = parse(str);
        return contentType == null ? new ContentType(str) : contentType;
    }

    public static List<ContentType> create(List<String> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<String> it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(create(it2.next()));
        }
        return arrayList;
    }

    public static List<ContentType> createAsCustom(List<String> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<String> it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(createAsCustom(it2.next()));
        }
        return arrayList;
    }

    public static ContentType parse(String str) {
        try {
            return create(str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public static void sortForQParameter(List<String> list) {
        Collections.sort(list, Q_PARAMETER_COMPARATOR);
    }

    private static ODataFormat mapToODataFormat(String str, String str2) {
        ODataFormat oDataFormat = ODataFormat.CUSTOM;
        if (str.contains("application")) {
            if (str2.contains(Edm.PREFIX_ATOM)) {
                return ODataFormat.ATOM;
            }
            if (str2.contains(Edm.PREFIX_XML)) {
                return ODataFormat.XML;
            }
            if (str2.contains(ODataDebugResponseWrapper.ODATA_DEBUG_JSON)) {
                return ODataFormat.JSON;
            }
        } else if (KNOWN_MIME_TYPES.contains(str)) {
            return ODataFormat.MIME;
        }
        return oDataFormat;
    }

    private static Map<String, String> parameterMap(String... strArr) {
        HashMap map = new HashMap();
        for (int i = 0; i < strArr.length - 1; i += 2) {
            map.put(strArr[i], strArr[i + 1]);
        }
        return map;
    }

    private static Map<String, String> parseParameters(String str) {
        HashMap map = new HashMap();
        if (str != null) {
            for (String str2 : str.split(PARAMETER_SEPARATOR)) {
                String[] strArrSplit = str2.split("=");
                String lowerCase = strArrSplit[0].trim().toLowerCase(Locale.ENGLISH);
                String str3 = strArrSplit.length > 1 ? strArrSplit[1] : null;
                if (str3 != null && isLws(str3.charAt(0))) {
                    throw new IllegalArgumentException("Value of parameter '" + lowerCase + "' starts with a LWS ('" + str + "').");
                }
                if (PARAMETER_Q.equals(lowerCase.toLowerCase(Locale.US))) {
                    if (!Q_PARAMETER_VALUE_PATTERN.matcher(str3).matches()) {
                        throw new IllegalArgumentException("Value of 'q' parameter is not valid (q='" + str3 + "').");
                    }
                } else {
                    map.put(lowerCase, str3);
                }
            }
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Float parseQParameterValue(String str) {
        if (str != null) {
            for (String str2 : str.split(PARAMETER_SEPARATOR)) {
                String[] strArrSplit = str2.split("=");
                if (PARAMETER_Q.equalsIgnoreCase(strArrSplit[0].trim().toLowerCase(Locale.ENGLISH))) {
                    String str3 = strArrSplit.length > 1 ? strArrSplit[1] : null;
                    if (Q_PARAMETER_VALUE_PATTERN.matcher(str3).matches()) {
                        return Float.valueOf(str3);
                    }
                    return Float.valueOf(-1.0f);
                }
            }
        }
        return Float.valueOf(1.0f);
    }

    private static boolean isParameterAllowed(String str) {
        return (str == null || PARAMETER_Q.equals(str.toLowerCase(Locale.US))) ? false : true;
    }

    public ContentType receiveWithCharsetParameter(String str) {
        return (!isContentTypeODataTextRelated() || this.parameters.containsKey("charset")) ? this : create(this, "charset", str);
    }

    public boolean isContentTypeODataTextRelated() {
        return TEXT_PLAIN.equals(this) || getODataFormat() == ODataFormat.XML || getODataFormat() == ODataFormat.ATOM || getODataFormat() == ODataFormat.JSON;
    }

    public String getType() {
        return this.type;
    }

    public String getSubtype() {
        return this.subtype;
    }

    public Map<String, String> getParameters() {
        return Collections.unmodifiableMap(this.parameters);
    }

    public boolean equals(Object obj) {
        Boolean boolIsEqualWithoutParameters = isEqualWithoutParameters(obj);
        if (boolIsEqualWithoutParameters == null) {
            ContentType contentType = (ContentType) obj;
            Map<String, String> map = this.parameters;
            if (map == null) {
                return contentType.parameters == null;
            }
            if (map.size() != contentType.parameters.size()) {
                return false;
            }
            Iterator<Map.Entry<String, String>> it2 = contentType.parameters.entrySet().iterator();
            for (Map.Entry<String, String> entry : this.parameters.entrySet()) {
                Map.Entry<String, String> next = it2.next();
                if (!areEqual(entry.getKey(), next.getKey()) || !areEqual(entry.getValue(), next.getValue())) {
                    return false;
                }
            }
            return true;
        }
        return boolIsEqualWithoutParameters.booleanValue();
    }

    public boolean isCompatible(ContentType contentType) {
        Boolean boolIsEqualWithoutParameters = isEqualWithoutParameters(contentType);
        if (boolIsEqualWithoutParameters == null) {
            return true;
        }
        return boolIsEqualWithoutParameters.booleanValue();
    }

    private Boolean isEqualWithoutParameters(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            ContentType contentType = (ContentType) obj;
            String str = this.subtype;
            if (str == null) {
                if (contentType.subtype != null) {
                    return false;
                }
            } else if (!str.equals(contentType.subtype)) {
                if (contentType.subtype == null) {
                    return false;
                }
                if (!this.subtype.equals("*") && !contentType.subtype.equals("*")) {
                    return false;
                }
            }
            String str2 = this.type;
            if (str2 == null) {
                if (contentType.type != null) {
                    return false;
                }
            } else if (!str2.equals(contentType.type) && !this.type.equals("*") && !contentType.type.equals("*")) {
                return false;
            }
            return (countWildcards() > 0 || contentType.countWildcards() > 0) ? true : null;
        }
        return false;
    }

    private static boolean areEqual(String str, String str2) {
        if (str == null) {
            return str2 == null;
        }
        return str.equalsIgnoreCase(str2);
    }

    public String toContentTypeString() {
        StringBuilder sb = new StringBuilder();
        if (this.odataFormat == ODataFormat.CUSTOM && this.subtype == null) {
            sb.append(this.type);
        } else {
            sb.append(this.type);
            sb.append("/");
            sb.append(this.subtype);
        }
        for (Map.Entry<String, String> entry : this.parameters.entrySet()) {
            if (isParameterAllowed(entry.getKey())) {
                String value = entry.getValue();
                sb.append(PARAMETER_SEPARATOR);
                sb.append(entry.getKey());
                sb.append("=");
                sb.append(value);
            }
        }
        return sb.toString();
    }

    public String toString() {
        return toContentTypeString();
    }

    public ODataFormat getODataFormat() {
        return this.odataFormat;
    }

    public ContentType match(List<ContentType> list) {
        for (ContentType contentType : list) {
            if (equals(contentType)) {
                return compareWildcardCounts(contentType) < 0 ? this : contentType;
            }
        }
        return null;
    }

    public ContentType matchCompatible(List<ContentType> list) {
        for (ContentType contentType : list) {
            if (isCompatible(contentType)) {
                return compareWildcardCounts(contentType) < 0 ? this : contentType;
            }
        }
        return null;
    }

    public boolean hasCompatible(List<ContentType> list) {
        return matchCompatible(list) != null;
    }

    public boolean hasMatch(List<ContentType> list) {
        return match(list) != null;
    }

    public int compareWildcardCounts(ContentType contentType) {
        return countWildcards() - contentType.countWildcards();
    }

    private int countWildcards() {
        int i = "*".equals(this.type) ? 2 : 0;
        return "*".equals(this.subtype) ? i + 1 : i;
    }

    public boolean hasWildcard() {
        return "*".equals(this.type) || "*".equals(this.subtype);
    }

    public boolean isWildcard() {
        return "*".equals(this.type) && "*".equals(this.subtype);
    }

    public static List<ContentType> convert(List<String> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<String> it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(create(it2.next()));
        }
        return arrayList;
    }

    public static boolean match(String str, ContentType... contentTypeArr) {
        return create(str).hasMatch(Arrays.asList(contentTypeArr));
    }
}
