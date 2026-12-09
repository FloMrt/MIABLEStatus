package org.apache.olingo.odata2.core.batch.v2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
public class Header implements Cloneable {
    private final Map<String, HeaderField> headers = new HashMap();
    private int lineNumber;

    public Header(int i) {
        this.lineNumber = i;
    }

    public void addHeader(String str, String str2, int i) {
        List<String> values = getHeaderFieldOrDefault(str, i).getValues();
        if (values.contains(str2)) {
            return;
        }
        values.add(str2);
    }

    public void addHeader(String str, List<String> list, int i) {
        List<String> values = getHeaderFieldOrDefault(str, i).getValues();
        for (String str2 : list) {
            if (!values.contains(str2)) {
                values.add(str2);
            }
        }
    }

    public boolean isHeaderMatching(String str, Pattern pattern) {
        if (getHeaders(str).size() != 1) {
            return false;
        }
        return pattern.matcher(getHeaders(str).get(0)).matches();
    }

    public void removeHeader(String str) {
        this.headers.remove(str.toLowerCase(Locale.ENGLISH));
    }

    public String getHeader(String str) {
        HeaderField headerField = getHeaderField(str);
        if (headerField == null) {
            return null;
        }
        return headerField.getValue();
    }

    public String getHeaderNotNull(String str) {
        HeaderField headerField = getHeaderField(str);
        return headerField == null ? "" : headerField.getValueNotNull();
    }

    public List<String> getHeaders(String str) {
        HeaderField headerField = getHeaderField(str);
        return headerField == null ? new ArrayList() : headerField.getValues();
    }

    public HeaderField getHeaderField(String str) {
        return this.headers.get(str.toLowerCase(Locale.ENGLISH));
    }

    public int getLineNumber() {
        return this.lineNumber;
    }

    public Map<String, String> toSingleMap() {
        HashMap map = new HashMap();
        for (Map.Entry<String, HeaderField> entry : this.headers.entrySet()) {
            map.put(entry.getValue().getFieldName(), getHeader(entry.getKey()));
        }
        return map;
    }

    public Map<String, List<String>> toMultiMap() {
        HashMap map = new HashMap();
        Iterator<Map.Entry<String, HeaderField>> it2 = this.headers.entrySet().iterator();
        while (it2.hasNext()) {
            HeaderField value = it2.next().getValue();
            map.put(value.getFieldName(), value.getValues());
        }
        return map;
    }

    private HeaderField getHeaderFieldOrDefault(String str, int i) {
        HeaderField headerField = this.headers.get(str.toLowerCase(Locale.ENGLISH));
        if (headerField != null) {
            return headerField;
        }
        HeaderField headerField2 = new HeaderField(str, i);
        this.headers.put(str.toLowerCase(Locale.ENGLISH), headerField2);
        return headerField2;
    }

    public Header clone() {
        Header header = new Header(this.lineNumber);
        for (Map.Entry<String, HeaderField> entry : this.headers.entrySet()) {
            header.headers.put(entry.getKey(), entry.getValue().clone());
        }
        return header;
    }

    public static List<String> splitValuesByComma(String str) {
        ArrayList arrayList = new ArrayList();
        for (String str2 : str.split(",")) {
            arrayList.add(str2.trim());
        }
        return arrayList;
    }

    public static class HeaderField implements Cloneable {
        private final String fieldName;
        private final int lineNumber;
        private final List<String> values;

        public HeaderField(String str, int i) {
            this(str, new ArrayList(), i);
        }

        public HeaderField(String str, List<String> list, int i) {
            this.fieldName = str;
            this.values = list;
            this.lineNumber = i;
        }

        public String getFieldName() {
            return this.fieldName;
        }

        public List<String> getValues() {
            return this.values;
        }

        public String getValue() {
            StringBuilder sb = new StringBuilder();
            Iterator<String> it2 = this.values.iterator();
            while (it2.hasNext()) {
                sb.append(it2.next());
                sb.append(", ");
            }
            if (sb.length() > 0) {
                sb.delete(sb.length() - 2, sb.length());
            }
            return sb.toString();
        }

        public String getValueNotNull() {
            String value = getValue();
            return value == null ? "" : value;
        }

        public HeaderField clone() {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.values);
            return new HeaderField(this.fieldName, arrayList, this.lineNumber);
        }

        public int getLineNumber() {
            return this.lineNumber;
        }

        public int hashCode() {
            String str = this.fieldName;
            int iHashCode = ((((str == null ? 0 : str.hashCode()) + 31) * 31) + this.lineNumber) * 31;
            List<String> list = this.values;
            return iHashCode + (list != null ? list.hashCode() : 0);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            HeaderField headerField = (HeaderField) obj;
            String str = this.fieldName;
            if (str == null) {
                if (headerField.fieldName != null) {
                    return false;
                }
            } else if (!str.equals(headerField.fieldName)) {
                return false;
            }
            if (this.lineNumber != headerField.lineNumber) {
                return false;
            }
            List<String> list = this.values;
            if (list == null) {
                if (headerField.values != null) {
                    return false;
                }
            } else if (!list.equals(headerField.values)) {
                return false;
            }
            return true;
        }
    }
}
