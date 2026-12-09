package org.apache.olingo.odata2.core.edm;

import com.facebook.appevents.AppEventsConstants;
import org.apache.olingo.odata2.api.edm.EdmFacets;
import org.apache.olingo.odata2.api.edm.EdmLiteralKind;
import org.apache.olingo.odata2.api.edm.EdmSimpleType;
import org.apache.olingo.odata2.api.edm.EdmSimpleTypeException;

/* JADX INFO: loaded from: classes5.dex */
public class EdmBoolean extends AbstractSimpleType {
    private static final EdmBoolean instance = new EdmBoolean();

    public static EdmBoolean getInstance() {
        return instance;
    }

    @Override // org.apache.olingo.odata2.core.edm.AbstractSimpleType, org.apache.olingo.odata2.api.edm.EdmSimpleType
    public boolean isCompatible(EdmSimpleType edmSimpleType) {
        return (edmSimpleType instanceof Bit) || (edmSimpleType instanceof EdmBoolean);
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmSimpleType
    public Class<?> getDefaultType() {
        return Boolean.class;
    }

    @Override // org.apache.olingo.odata2.core.edm.AbstractSimpleType, org.apache.olingo.odata2.api.edm.EdmSimpleType
    public boolean validate(String str, EdmLiteralKind edmLiteralKind, EdmFacets edmFacets) {
        if (str == null) {
            return edmFacets == null || edmFacets.isNullable() == null || edmFacets.isNullable().booleanValue();
        }
        return validateLiteral(str);
    }

    private static boolean validateLiteral(String str) {
        return "true".equals(str) || AppEventsConstants.EVENT_PARAM_VALUE_YES.equals(str) || "false".equals(str) || AppEventsConstants.EVENT_PARAM_VALUE_NO.equals(str);
    }

    @Override // org.apache.olingo.odata2.core.edm.AbstractSimpleType
    protected <T> T internalValueOfString(String str, EdmLiteralKind edmLiteralKind, EdmFacets edmFacets, Class<T> cls) throws EdmSimpleTypeException {
        if (validateLiteral(str)) {
            if (cls.isAssignableFrom(Boolean.class)) {
                return cls.cast(Boolean.valueOf("true".equals(str) || AppEventsConstants.EVENT_PARAM_VALUE_YES.equals(str)));
            }
            throw new EdmSimpleTypeException(EdmSimpleTypeException.VALUE_TYPE_NOT_SUPPORTED.addContent(cls));
        }
        throw new EdmSimpleTypeException(EdmSimpleTypeException.LITERAL_ILLEGAL_CONTENT.addContent(str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.apache.olingo.odata2.core.edm.AbstractSimpleType
    protected <T> String internalValueToString(T t, EdmLiteralKind edmLiteralKind, EdmFacets edmFacets) throws EdmSimpleTypeException {
        if (t instanceof Boolean) {
            return Boolean.toString(((Boolean) t).booleanValue());
        }
        throw new EdmSimpleTypeException(EdmSimpleTypeException.VALUE_TYPE_NOT_SUPPORTED.addContent(t.getClass()));
    }
}
