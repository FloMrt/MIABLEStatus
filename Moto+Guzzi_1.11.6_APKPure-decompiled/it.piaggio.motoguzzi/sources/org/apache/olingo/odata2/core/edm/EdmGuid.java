package org.apache.olingo.odata2.core.edm;

import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.util.UUID;
import org.apache.olingo.odata2.api.edm.EdmFacets;
import org.apache.olingo.odata2.api.edm.EdmLiteralKind;
import org.apache.olingo.odata2.api.edm.EdmSimpleTypeException;

/* JADX INFO: loaded from: classes5.dex */
public class EdmGuid extends AbstractSimpleType {
    private static final String PATTERN = "\\p{XDigit}{8}-\\p{XDigit}{4}-\\p{XDigit}{4}-\\p{XDigit}{4}-\\p{XDigit}{12}";
    private static final EdmGuid instance = new EdmGuid();

    public static EdmGuid getInstance() {
        return instance;
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmSimpleType
    public Class<?> getDefaultType() {
        return UUID.class;
    }

    @Override // org.apache.olingo.odata2.core.edm.AbstractSimpleType, org.apache.olingo.odata2.api.edm.EdmSimpleType
    public boolean validate(String str, EdmLiteralKind edmLiteralKind, EdmFacets edmFacets) {
        if (str == null) {
            return edmFacets == null || edmFacets.isNullable() == null || edmFacets.isNullable().booleanValue();
        }
        return validateLiteralInternal(str, edmLiteralKind);
    }

    private boolean validateLiteralInternal(String str, EdmLiteralKind edmLiteralKind) {
        if (edmLiteralKind == EdmLiteralKind.URI && str.toLowerCase().startsWith("guid'") && str.endsWith(Constants.QUOTES)) {
            str = str.substring(5, str.length() - 1);
        }
        return validateLiteral(str);
    }

    private boolean validateLiteral(String str) {
        return str.matches(PATTERN);
    }

    @Override // org.apache.olingo.odata2.core.edm.AbstractSimpleType
    protected <T> T internalValueOfString(String str, EdmLiteralKind edmLiteralKind, EdmFacets edmFacets, Class<T> cls) throws EdmSimpleTypeException {
        String strSubstring = (edmLiteralKind == EdmLiteralKind.URI && str.toLowerCase().startsWith("guid'") && str.endsWith(Constants.QUOTES)) ? str.substring(5, str.length() - 1) : str;
        if (validateLiteral(strSubstring)) {
            UUID uuidFromString = UUID.fromString(strSubstring);
            if (cls.isAssignableFrom(UUID.class)) {
                return cls.cast(uuidFromString);
            }
            throw new EdmSimpleTypeException(EdmSimpleTypeException.VALUE_TYPE_NOT_SUPPORTED.addContent(cls));
        }
        throw new EdmSimpleTypeException(EdmSimpleTypeException.LITERAL_ILLEGAL_CONTENT.addContent(str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.apache.olingo.odata2.core.edm.AbstractSimpleType
    protected <T> String internalValueToString(T t, EdmLiteralKind edmLiteralKind, EdmFacets edmFacets) throws EdmSimpleTypeException {
        if (t instanceof UUID) {
            return ((UUID) t).toString();
        }
        throw new EdmSimpleTypeException(EdmSimpleTypeException.VALUE_TYPE_NOT_SUPPORTED.addContent(t.getClass()));
    }

    @Override // org.apache.olingo.odata2.core.edm.AbstractSimpleType, org.apache.olingo.odata2.api.edm.EdmSimpleType
    public String toUriLiteral(String str) {
        return "guid'" + str + Constants.QUOTES;
    }
}
