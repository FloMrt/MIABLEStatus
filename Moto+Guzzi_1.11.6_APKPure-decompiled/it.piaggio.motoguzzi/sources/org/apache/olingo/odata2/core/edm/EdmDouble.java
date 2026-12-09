package org.apache.olingo.odata2.core.edm;

import java.math.BigDecimal;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.olingo.odata2.api.edm.EdmFacets;
import org.apache.olingo.odata2.api.edm.EdmLiteralKind;
import org.apache.olingo.odata2.api.edm.EdmSimpleType;
import org.apache.olingo.odata2.api.edm.EdmSimpleTypeException;

/* JADX INFO: loaded from: classes5.dex */
public class EdmDouble extends AbstractSimpleType {
    private static final int MAX_PRECISION = 15;
    private static final int MAX_SCALE = 308;
    private static final Pattern PATTERN = Pattern.compile("(?:\\+|-)?\\p{Digit}+(?:\\.\\p{Digit}+)?(?:(?:E|e)(?:\\+|-)?\\p{Digit}{1,3})?(D|d)?");
    private static final EdmDouble instance = new EdmDouble();

    public static EdmDouble getInstance() {
        return instance;
    }

    @Override // org.apache.olingo.odata2.core.edm.AbstractSimpleType, org.apache.olingo.odata2.api.edm.EdmSimpleType
    public boolean isCompatible(EdmSimpleType edmSimpleType) {
        return (edmSimpleType instanceof Bit) || (edmSimpleType instanceof Uint7) || (edmSimpleType instanceof EdmByte) || (edmSimpleType instanceof EdmSByte) || (edmSimpleType instanceof EdmInt16) || (edmSimpleType instanceof EdmInt32) || (edmSimpleType instanceof EdmInt64) || (edmSimpleType instanceof EdmSingle) || (edmSimpleType instanceof EdmDouble);
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmSimpleType
    public Class<?> getDefaultType() {
        return Double.class;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0072  */
    /* JADX WARN: Code duplicated, block: B:34:0x0077  */
    /* JADX WARN: Code duplicated, block: B:36:0x007f  */
    /* JADX WARN: Code duplicated, block: B:38:0x008c  */
    /* JADX WARN: Code duplicated, block: B:40:0x0099  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a9  */
    @Override // org.apache.olingo.odata2.core.edm.AbstractSimpleType
    protected <T> T internalValueOfString(String str, EdmLiteralKind edmLiteralKind, EdmFacets edmFacets, Class<T> cls) throws EdmSimpleTypeException {
        String str2;
        Double dValueOf;
        if ("-INF".equals(str)) {
            dValueOf = Double.valueOf(Double.NEGATIVE_INFINITY);
        } else if ("INF".equals(str)) {
            dValueOf = Double.valueOf(Double.POSITIVE_INFINITY);
        } else {
            if ("NaN".equals(str)) {
                dValueOf = Double.valueOf(Double.NaN);
            } else {
                Matcher matcher = PATTERN.matcher(str);
                if (matcher.matches()) {
                    if ((edmLiteralKind == EdmLiteralKind.URI) != (matcher.group(1) == null)) {
                        String strSubstring = edmLiteralKind == EdmLiteralKind.URI ? str.substring(0, str.length() - 1) : str;
                        Double dValueOf2 = Double.valueOf(strSubstring);
                        if (dValueOf2.isInfinite()) {
                            throw new EdmSimpleTypeException(EdmSimpleTypeException.LITERAL_ILLEGAL_CONTENT.addContent(str));
                        }
                        str2 = strSubstring;
                        dValueOf = dValueOf2;
                    }
                }
                throw new EdmSimpleTypeException(EdmSimpleTypeException.LITERAL_ILLEGAL_CONTENT.addContent(str));
            }
            if (cls.isAssignableFrom(Double.class)) {
                return cls.cast(dValueOf);
            }
            if (!cls.isAssignableFrom(Float.class)) {
                if (dValueOf.floatValue() == dValueOf.doubleValue()) {
                    return cls.cast(Float.valueOf(dValueOf.floatValue()));
                }
                throw new EdmSimpleTypeException(EdmSimpleTypeException.LITERAL_UNCONVERTIBLE_TO_VALUE_TYPE.addContent(str, cls));
            }
            if (!dValueOf.isInfinite() || dValueOf.isNaN()) {
                throw new EdmSimpleTypeException(EdmSimpleTypeException.LITERAL_UNCONVERTIBLE_TO_VALUE_TYPE.addContent(str, cls));
            }
            try {
                BigDecimal bigDecimal = new BigDecimal(str2);
                if (cls.isAssignableFrom(BigDecimal.class)) {
                    return cls.cast(bigDecimal);
                }
                if (cls.isAssignableFrom(Long.class)) {
                    return cls.cast(Long.valueOf(bigDecimal.longValueExact()));
                }
                if (cls.isAssignableFrom(Integer.class)) {
                    return cls.cast(Integer.valueOf(bigDecimal.intValueExact()));
                }
                if (cls.isAssignableFrom(Short.class)) {
                    return cls.cast(Short.valueOf(bigDecimal.shortValueExact()));
                }
                if (cls.isAssignableFrom(Byte.class)) {
                    return cls.cast(Byte.valueOf(bigDecimal.byteValueExact()));
                }
                throw new EdmSimpleTypeException(EdmSimpleTypeException.VALUE_TYPE_NOT_SUPPORTED.addContent(cls));
            } catch (ArithmeticException e) {
                throw new EdmSimpleTypeException(EdmSimpleTypeException.LITERAL_UNCONVERTIBLE_TO_VALUE_TYPE.addContent(str, cls), e);
            }
        }
        str2 = str;
        if (cls.isAssignableFrom(Double.class)) {
            return cls.cast(dValueOf);
        }
        if (!cls.isAssignableFrom(Float.class)) {
            if (!dValueOf.isInfinite()) {
            }
            throw new EdmSimpleTypeException(EdmSimpleTypeException.LITERAL_UNCONVERTIBLE_TO_VALUE_TYPE.addContent(str, cls));
        }
        if (dValueOf.floatValue() == dValueOf.doubleValue()) {
            return cls.cast(Float.valueOf(dValueOf.floatValue()));
        }
        throw new EdmSimpleTypeException(EdmSimpleTypeException.LITERAL_UNCONVERTIBLE_TO_VALUE_TYPE.addContent(str, cls));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.apache.olingo.odata2.core.edm.AbstractSimpleType
    protected <T> String internalValueToString(T t, EdmLiteralKind edmLiteralKind, EdmFacets edmFacets) throws EdmSimpleTypeException {
        if (t instanceof Long) {
            if (Math.abs(((Long) t).longValue()) < Math.pow(10.0d, 15.0d)) {
                return t.toString();
            }
            throw new EdmSimpleTypeException(EdmSimpleTypeException.VALUE_ILLEGAL_CONTENT.addContent(t));
        }
        if ((t instanceof Integer) || (t instanceof Short) || (t instanceof Byte)) {
            return t.toString();
        }
        if (t instanceof Double) {
            String string = t.toString();
            return ((Double) t).isInfinite() ? string.toUpperCase(Locale.ROOT).substring(0, t.toString().length() - 5) : string;
        }
        if (t instanceof Float) {
            String string2 = t.toString();
            return ((Float) t).isInfinite() ? string2.toUpperCase(Locale.ROOT).substring(0, t.toString().length() - 5) : string2;
        }
        if (t instanceof BigDecimal) {
            BigDecimal bigDecimal = (BigDecimal) t;
            if (bigDecimal.precision() <= 15 && Math.abs(bigDecimal.scale()) <= 308) {
                return bigDecimal.toString();
            }
            throw new EdmSimpleTypeException(EdmSimpleTypeException.VALUE_ILLEGAL_CONTENT.addContent(t));
        }
        throw new EdmSimpleTypeException(EdmSimpleTypeException.VALUE_TYPE_NOT_SUPPORTED.addContent(t.getClass()));
    }

    @Override // org.apache.olingo.odata2.core.edm.AbstractSimpleType, org.apache.olingo.odata2.api.edm.EdmSimpleType
    public String toUriLiteral(String str) {
        if ("-INF".equals(str) || "INF".equals(str) || "NaN".equals(str)) {
            return str;
        }
        return str + "D";
    }
}
