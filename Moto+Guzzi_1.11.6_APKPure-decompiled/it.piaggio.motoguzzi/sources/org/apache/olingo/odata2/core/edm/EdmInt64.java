package org.apache.olingo.odata2.core.edm;

import androidx.collection.SieveCacheKt;
import com.piaggio.bike.data.entities.ServiceProgram;
import java.math.BigInteger;
import org.apache.olingo.odata2.api.edm.EdmFacets;
import org.apache.olingo.odata2.api.edm.EdmLiteralKind;
import org.apache.olingo.odata2.api.edm.EdmSimpleType;
import org.apache.olingo.odata2.api.edm.EdmSimpleTypeException;

/* JADX INFO: loaded from: classes5.dex */
public class EdmInt64 extends AbstractSimpleType {
    private static final EdmInt64 instance = new EdmInt64();

    public static EdmInt64 getInstance() {
        return instance;
    }

    @Override // org.apache.olingo.odata2.core.edm.AbstractSimpleType, org.apache.olingo.odata2.api.edm.EdmSimpleType
    public boolean isCompatible(EdmSimpleType edmSimpleType) {
        return (edmSimpleType instanceof Bit) || (edmSimpleType instanceof Uint7) || (edmSimpleType instanceof EdmByte) || (edmSimpleType instanceof EdmSByte) || (edmSimpleType instanceof EdmInt16) || (edmSimpleType instanceof EdmInt32) || (edmSimpleType instanceof EdmInt64);
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmSimpleType
    public Class<?> getDefaultType() {
        return Long.class;
    }

    @Override // org.apache.olingo.odata2.core.edm.AbstractSimpleType
    protected <T> T internalValueOfString(String str, EdmLiteralKind edmLiteralKind, EdmFacets edmFacets, Class<T> cls) throws EdmSimpleTypeException {
        Long lValueOf;
        try {
            if (edmLiteralKind == EdmLiteralKind.URI) {
                if (!str.endsWith(ServiceProgram.Intervention.LUBRICATION) && !str.endsWith("l")) {
                    throw new EdmSimpleTypeException(EdmSimpleTypeException.LITERAL_ILLEGAL_CONTENT.addContent(str));
                }
                lValueOf = Long.valueOf(Long.parseLong(str.substring(0, str.length() - 1)));
            } else {
                lValueOf = Long.valueOf(Long.parseLong(str));
            }
            if (cls.isAssignableFrom(Long.class)) {
                return cls.cast(lValueOf);
            }
            if (cls.isAssignableFrom(Byte.class)) {
                if (lValueOf.longValue() >= -128 && lValueOf.longValue() <= 127) {
                    return cls.cast(Byte.valueOf(lValueOf.byteValue()));
                }
                throw new EdmSimpleTypeException(EdmSimpleTypeException.LITERAL_UNCONVERTIBLE_TO_VALUE_TYPE.addContent(str, cls));
            }
            if (cls.isAssignableFrom(Short.class)) {
                if (lValueOf.longValue() >= -32768 && lValueOf.longValue() <= 32767) {
                    return cls.cast(Short.valueOf(lValueOf.shortValue()));
                }
                throw new EdmSimpleTypeException(EdmSimpleTypeException.LITERAL_UNCONVERTIBLE_TO_VALUE_TYPE.addContent(str, cls));
            }
            if (!cls.isAssignableFrom(Integer.class)) {
                if (cls.isAssignableFrom(BigInteger.class)) {
                    return cls.cast(BigInteger.valueOf(lValueOf.longValue()));
                }
                throw new EdmSimpleTypeException(EdmSimpleTypeException.VALUE_TYPE_NOT_SUPPORTED.addContent(cls));
            }
            if (lValueOf.longValue() >= SieveCacheKt.NodeMetaAndPreviousMask && lValueOf.longValue() <= 2147483647L) {
                return cls.cast(Integer.valueOf(lValueOf.intValue()));
            }
            throw new EdmSimpleTypeException(EdmSimpleTypeException.LITERAL_UNCONVERTIBLE_TO_VALUE_TYPE.addContent(str, cls));
        } catch (NumberFormatException e) {
            throw new EdmSimpleTypeException(EdmSimpleTypeException.LITERAL_ILLEGAL_CONTENT.addContent(str), e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.apache.olingo.odata2.core.edm.AbstractSimpleType
    protected <T> String internalValueToString(T t, EdmLiteralKind edmLiteralKind, EdmFacets edmFacets) throws EdmSimpleTypeException {
        if ((t instanceof Byte) || (t instanceof Short) || (t instanceof Integer) || (t instanceof Long)) {
            return t.toString();
        }
        if (t instanceof BigInteger) {
            if (((BigInteger) t).bitLength() < 64) {
                return t.toString();
            }
            throw new EdmSimpleTypeException(EdmSimpleTypeException.VALUE_ILLEGAL_CONTENT.addContent(t));
        }
        throw new EdmSimpleTypeException(EdmSimpleTypeException.VALUE_TYPE_NOT_SUPPORTED.addContent(t.getClass()));
    }

    @Override // org.apache.olingo.odata2.core.edm.AbstractSimpleType, org.apache.olingo.odata2.api.edm.EdmSimpleType
    public String toUriLiteral(String str) {
        return str + ServiceProgram.Intervention.LUBRICATION;
    }
}
