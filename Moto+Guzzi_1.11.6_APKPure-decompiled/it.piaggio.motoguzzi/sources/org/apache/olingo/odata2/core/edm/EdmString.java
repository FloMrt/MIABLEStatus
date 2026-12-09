package org.apache.olingo.odata2.core.edm;

import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.util.regex.Pattern;
import org.apache.olingo.odata2.api.edm.EdmFacets;
import org.apache.olingo.odata2.api.edm.EdmLiteralKind;
import org.apache.olingo.odata2.api.edm.EdmSimpleTypeException;

/* JADX INFO: loaded from: classes5.dex */
public class EdmString extends AbstractSimpleType {
    private static final Pattern PATTERN_ASCII = Pattern.compile("\\p{ASCII}*");
    private static final EdmString instance = new EdmString();

    public static EdmString getInstance() {
        return instance;
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmSimpleType
    public Class<?> getDefaultType() {
        return String.class;
    }

    @Override // org.apache.olingo.odata2.core.edm.AbstractSimpleType
    protected <T> T internalValueOfString(String str, EdmLiteralKind edmLiteralKind, EdmFacets edmFacets, Class<T> cls) throws EdmSimpleTypeException {
        String strReplace;
        if (edmLiteralKind != EdmLiteralKind.URI) {
            strReplace = str;
        } else if (str.length() >= 2 && str.startsWith(Constants.QUOTES) && str.endsWith(Constants.QUOTES)) {
            strReplace = str.substring(1, str.length() - 1).replace("''", Constants.QUOTES);
        } else {
            throw new EdmSimpleTypeException(EdmSimpleTypeException.LITERAL_ILLEGAL_CONTENT.addContent(str));
        }
        if (edmFacets != null && ((edmFacets.isUnicode() != null && !edmFacets.isUnicode().booleanValue() && !PATTERN_ASCII.matcher(strReplace).matches()) || (edmFacets.getMaxLength() != null && edmFacets.getMaxLength().intValue() < strReplace.length()))) {
            throw new EdmSimpleTypeException(EdmSimpleTypeException.LITERAL_FACETS_NOT_MATCHED.addContent(str, edmFacets));
        }
        if (cls.isAssignableFrom(String.class)) {
            return cls.cast(strReplace);
        }
        throw new EdmSimpleTypeException(EdmSimpleTypeException.VALUE_TYPE_NOT_SUPPORTED.addContent(cls));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.apache.olingo.odata2.core.edm.AbstractSimpleType
    protected <T> String internalValueToString(T t, EdmLiteralKind edmLiteralKind, EdmFacets edmFacets) throws EdmSimpleTypeException {
        String strValueOf = t instanceof String ? (String) t : String.valueOf(t);
        if (edmFacets == null || ((edmFacets.isUnicode() == null || edmFacets.isUnicode().booleanValue() || PATTERN_ASCII.matcher(strValueOf).matches()) && (edmFacets.getMaxLength() == null || edmFacets.getMaxLength().intValue() >= strValueOf.length()))) {
            return strValueOf;
        }
        throw new EdmSimpleTypeException(EdmSimpleTypeException.VALUE_FACETS_NOT_MATCHED.addContent(t, edmFacets));
    }

    @Override // org.apache.olingo.odata2.core.edm.AbstractSimpleType, org.apache.olingo.odata2.api.edm.EdmSimpleType
    public String toUriLiteral(String str) throws EdmSimpleTypeException {
        int length = str.length();
        StringBuilder sb = new StringBuilder(length + 2);
        sb.append('\'');
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\'') {
                sb.append(cCharAt);
            }
            sb.append(cCharAt);
        }
        sb.append('\'');
        return sb.toString();
    }
}
