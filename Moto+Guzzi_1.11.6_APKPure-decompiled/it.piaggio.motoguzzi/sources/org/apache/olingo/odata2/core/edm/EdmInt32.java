package org.apache.olingo.odata2.core.edm;

import androidx.collection.SieveCacheKt;
import org.apache.olingo.odata2.api.edm.EdmFacets;
import org.apache.olingo.odata2.api.edm.EdmLiteralKind;
import org.apache.olingo.odata2.api.edm.EdmSimpleType;
import org.apache.olingo.odata2.api.edm.EdmSimpleTypeException;

/* JADX INFO: loaded from: classes5.dex */
public class EdmInt32 extends AbstractSimpleType {
    private static final EdmInt32 instance = new EdmInt32();

    public static EdmInt32 getInstance() {
        return instance;
    }

    @Override // org.apache.olingo.odata2.core.edm.AbstractSimpleType, org.apache.olingo.odata2.api.edm.EdmSimpleType
    public boolean isCompatible(EdmSimpleType edmSimpleType) {
        return (edmSimpleType instanceof Bit) || (edmSimpleType instanceof Uint7) || (edmSimpleType instanceof EdmByte) || (edmSimpleType instanceof EdmSByte) || (edmSimpleType instanceof EdmInt16) || (edmSimpleType instanceof EdmInt32);
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmSimpleType
    public Class<?> getDefaultType() {
        return Integer.class;
    }

    @Override // org.apache.olingo.odata2.core.edm.AbstractSimpleType
    protected <T> T internalValueOfString(String str, EdmLiteralKind edmLiteralKind, EdmFacets edmFacets, Class<T> cls) throws EdmSimpleTypeException {
        try {
            int i = Integer.parseInt(str);
            Integer numValueOf = Integer.valueOf(i);
            if (cls.isAssignableFrom(Integer.class)) {
                return cls.cast(numValueOf);
            }
            if (cls.isAssignableFrom(Byte.class)) {
                numValueOf.getClass();
                if (i >= -128) {
                    numValueOf.getClass();
                    if (i <= 127) {
                        return cls.cast(Byte.valueOf(numValueOf.byteValue()));
                    }
                }
                throw new EdmSimpleTypeException(EdmSimpleTypeException.LITERAL_UNCONVERTIBLE_TO_VALUE_TYPE.addContent(str, cls));
            }
            if (cls.isAssignableFrom(Short.class)) {
                numValueOf.getClass();
                if (i >= -32768) {
                    numValueOf.getClass();
                    if (i <= 32767) {
                        return cls.cast(Short.valueOf(numValueOf.shortValue()));
                    }
                }
                throw new EdmSimpleTypeException(EdmSimpleTypeException.LITERAL_UNCONVERTIBLE_TO_VALUE_TYPE.addContent(str, cls));
            }
            if (cls.isAssignableFrom(Long.class)) {
                return cls.cast(Long.valueOf(numValueOf.longValue()));
            }
            throw new EdmSimpleTypeException(EdmSimpleTypeException.VALUE_TYPE_NOT_SUPPORTED.addContent(cls));
        } catch (NumberFormatException e) {
            throw new EdmSimpleTypeException(EdmSimpleTypeException.LITERAL_ILLEGAL_CONTENT.addContent(str), e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.apache.olingo.odata2.core.edm.AbstractSimpleType
    protected <T> String internalValueToString(T t, EdmLiteralKind edmLiteralKind, EdmFacets edmFacets) throws EdmSimpleTypeException {
        if ((t instanceof Byte) || (t instanceof Short) || (t instanceof Integer)) {
            return t.toString();
        }
        if (t instanceof Long) {
            Long l = (Long) t;
            if (l.longValue() >= SieveCacheKt.NodeMetaAndPreviousMask && l.longValue() <= 2147483647L) {
                return t.toString();
            }
            throw new EdmSimpleTypeException(EdmSimpleTypeException.VALUE_ILLEGAL_CONTENT.addContent(t));
        }
        throw new EdmSimpleTypeException(EdmSimpleTypeException.VALUE_TYPE_NOT_SUPPORTED.addContent(t.getClass()));
    }
}
