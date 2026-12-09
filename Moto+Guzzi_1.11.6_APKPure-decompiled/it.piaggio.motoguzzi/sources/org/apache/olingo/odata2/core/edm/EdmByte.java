package org.apache.olingo.odata2.core.edm;

import org.apache.olingo.odata2.api.edm.EdmFacets;
import org.apache.olingo.odata2.api.edm.EdmLiteralKind;
import org.apache.olingo.odata2.api.edm.EdmSimpleType;
import org.apache.olingo.odata2.api.edm.EdmSimpleTypeException;

/* JADX INFO: loaded from: classes5.dex */
public class EdmByte extends AbstractSimpleType {
    private static final EdmByte instance = new EdmByte();

    public static EdmByte getInstance() {
        return instance;
    }

    @Override // org.apache.olingo.odata2.core.edm.AbstractSimpleType, org.apache.olingo.odata2.api.edm.EdmSimpleType
    public boolean isCompatible(EdmSimpleType edmSimpleType) {
        return (edmSimpleType instanceof Bit) || (edmSimpleType instanceof Uint7) || (edmSimpleType instanceof EdmByte);
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmSimpleType
    public Class<?> getDefaultType() {
        return Short.class;
    }

    @Override // org.apache.olingo.odata2.core.edm.AbstractSimpleType
    protected <T> T internalValueOfString(String str, EdmLiteralKind edmLiteralKind, EdmFacets edmFacets, Class<T> cls) throws EdmSimpleTypeException {
        try {
            short s = Short.parseShort(str);
            Short shValueOf = Short.valueOf(s);
            shValueOf.getClass();
            if (s >= 0) {
                shValueOf.getClass();
                if (s <= 255) {
                    if (cls.isAssignableFrom(Short.class)) {
                        return cls.cast(shValueOf);
                    }
                    if (cls.isAssignableFrom(Byte.class)) {
                        shValueOf.getClass();
                        if (s <= 127) {
                            return cls.cast(Byte.valueOf(shValueOf.byteValue()));
                        }
                        throw new EdmSimpleTypeException(EdmSimpleTypeException.LITERAL_UNCONVERTIBLE_TO_VALUE_TYPE.addContent(str, cls));
                    }
                    if (cls.isAssignableFrom(Integer.class)) {
                        return cls.cast(Integer.valueOf(shValueOf.intValue()));
                    }
                    if (cls.isAssignableFrom(Long.class)) {
                        return cls.cast(Long.valueOf(shValueOf.longValue()));
                    }
                    throw new EdmSimpleTypeException(EdmSimpleTypeException.VALUE_TYPE_NOT_SUPPORTED.addContent(cls));
                }
            }
            throw new EdmSimpleTypeException(EdmSimpleTypeException.LITERAL_ILLEGAL_CONTENT.addContent(str));
        } catch (NumberFormatException e) {
            throw new EdmSimpleTypeException(EdmSimpleTypeException.LITERAL_ILLEGAL_CONTENT.addContent(str), e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.apache.olingo.odata2.core.edm.AbstractSimpleType
    protected <T> String internalValueToString(T t, EdmLiteralKind edmLiteralKind, EdmFacets edmFacets) throws EdmSimpleTypeException {
        if ((t instanceof Byte) || (t instanceof Short) || (t instanceof Integer) || (t instanceof Long)) {
            Number number = (Number) t;
            if (number.longValue() >= 0 && number.longValue() <= 255) {
                return t.toString();
            }
            throw new EdmSimpleTypeException(EdmSimpleTypeException.VALUE_ILLEGAL_CONTENT.addContent(t));
        }
        throw new EdmSimpleTypeException(EdmSimpleTypeException.VALUE_TYPE_NOT_SUPPORTED.addContent(t.getClass()));
    }
}
