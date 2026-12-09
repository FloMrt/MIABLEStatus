package org.apache.olingo.odata2.core.edm;

import com.facebook.appevents.AppEventsConstants;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.olingo.odata2.api.edm.EdmFacets;
import org.apache.olingo.odata2.api.edm.EdmLiteralKind;
import org.apache.olingo.odata2.api.edm.EdmSimpleType;
import org.apache.olingo.odata2.api.edm.EdmSimpleTypeException;

/* JADX INFO: loaded from: classes5.dex */
public class EdmDecimal extends AbstractSimpleType {
    private static final Pattern PATTERN = Pattern.compile("(?:\\+|-)?(?:0*(\\p{Digit}+?))(?:\\.(\\p{Digit}+?)0*)?(M|m)?");
    private static final EdmDecimal instance = new EdmDecimal();

    public static EdmDecimal getInstance() {
        return instance;
    }

    @Override // org.apache.olingo.odata2.core.edm.AbstractSimpleType, org.apache.olingo.odata2.api.edm.EdmSimpleType
    public boolean isCompatible(EdmSimpleType edmSimpleType) {
        return (edmSimpleType instanceof Bit) || (edmSimpleType instanceof Uint7) || (edmSimpleType instanceof EdmByte) || (edmSimpleType instanceof EdmSByte) || (edmSimpleType instanceof EdmInt16) || (edmSimpleType instanceof EdmInt32) || (edmSimpleType instanceof EdmInt64) || (edmSimpleType instanceof EdmSingle) || (edmSimpleType instanceof EdmDouble) || (edmSimpleType instanceof EdmDecimal);
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmSimpleType
    public Class<?> getDefaultType() {
        return BigDecimal.class;
    }

    @Override // org.apache.olingo.odata2.core.edm.AbstractSimpleType, org.apache.olingo.odata2.api.edm.EdmSimpleType
    public boolean validate(String str, EdmLiteralKind edmLiteralKind, EdmFacets edmFacets) {
        if (str == null) {
            return edmFacets == null || edmFacets.isNullable() == null || edmFacets.isNullable().booleanValue();
        }
        return edmLiteralKind != null && validateLiteral(str, edmLiteralKind) && validatePrecisionAndScale(str, edmFacets);
    }

    private static boolean validateLiteral(String str, EdmLiteralKind edmLiteralKind) {
        Matcher matcher = PATTERN.matcher(str);
        if (matcher.matches()) {
            if ((edmLiteralKind == EdmLiteralKind.URI) != (matcher.group(3) == null)) {
                return true;
            }
        }
        return false;
    }

    private static boolean validatePrecisionAndScale(String str, EdmFacets edmFacets) {
        if (edmFacets != null && (edmFacets.getPrecision() != null || edmFacets.getScale() != null)) {
            Matcher matcher = PATTERN.matcher(str);
            matcher.matches();
            int length = AppEventsConstants.EVENT_PARAM_VALUE_NO.equals(matcher.group(1)) ? 0 : matcher.group(1).length();
            int length2 = matcher.group(2) == null ? 0 : matcher.group(2).length();
            if ((edmFacets.getPrecision() != null && edmFacets.getPrecision().intValue() < length + length2) || (edmFacets.getScale() != null && edmFacets.getScale().intValue() < length2)) {
                return false;
            }
        }
        return true;
    }

    @Override // org.apache.olingo.odata2.core.edm.AbstractSimpleType
    protected <T> T internalValueOfString(String str, EdmLiteralKind edmLiteralKind, EdmFacets edmFacets, Class<T> cls) throws EdmSimpleTypeException {
        if (!validateLiteral(str, edmLiteralKind)) {
            throw new EdmSimpleTypeException(EdmSimpleTypeException.LITERAL_ILLEGAL_CONTENT.addContent(str));
        }
        if (!validatePrecisionAndScale(str, edmFacets)) {
            throw new EdmSimpleTypeException(EdmSimpleTypeException.LITERAL_FACETS_NOT_MATCHED.addContent(str, edmFacets));
        }
        BigDecimal bigDecimal = new BigDecimal(edmLiteralKind == EdmLiteralKind.URI ? str.substring(0, str.length() - 1) : str);
        if (cls.isAssignableFrom(BigDecimal.class)) {
            return cls.cast(bigDecimal);
        }
        if (cls.isAssignableFrom(Double.class)) {
            if (BigDecimal.valueOf(bigDecimal.doubleValue()).compareTo(bigDecimal) == 0) {
                return cls.cast(Double.valueOf(bigDecimal.doubleValue()));
            }
            throw new EdmSimpleTypeException(EdmSimpleTypeException.LITERAL_UNCONVERTIBLE_TO_VALUE_TYPE.addContent(str, cls));
        }
        if (cls.isAssignableFrom(Float.class)) {
            if (BigDecimal.valueOf(bigDecimal.floatValue()).compareTo(bigDecimal) == 0) {
                return cls.cast(Float.valueOf(bigDecimal.floatValue()));
            }
            throw new EdmSimpleTypeException(EdmSimpleTypeException.LITERAL_UNCONVERTIBLE_TO_VALUE_TYPE.addContent(str, cls));
        }
        try {
            if (cls.isAssignableFrom(BigInteger.class)) {
                return cls.cast(bigDecimal.toBigIntegerExact());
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.apache.olingo.odata2.core.edm.AbstractSimpleType
    protected <T> String internalValueToString(T t, EdmLiteralKind edmLiteralKind, EdmFacets edmFacets) throws EdmSimpleTypeException {
        BigDecimal bigDecimalValueOf;
        int iPrecision;
        if ((t instanceof Long) || (t instanceof Integer) || (t instanceof Short) || (t instanceof Byte) || (t instanceof BigInteger)) {
            String string = t.toString();
            int length = string.startsWith("-") ? string.length() - 1 : string.length();
            if (edmFacets == null || edmFacets.getPrecision() == null || edmFacets.getPrecision().intValue() >= length) {
                return string;
            }
            throw new EdmSimpleTypeException(EdmSimpleTypeException.VALUE_FACETS_NOT_MATCHED.addContent(t, edmFacets));
        }
        if ((t instanceof Double) || (t instanceof Float) || (t instanceof BigDecimal)) {
            try {
                if (t instanceof Double) {
                    bigDecimalValueOf = BigDecimal.valueOf(((Double) t).doubleValue());
                } else if (t instanceof Float) {
                    bigDecimalValueOf = BigDecimal.valueOf(((Float) t).floatValue());
                } else {
                    bigDecimalValueOf = (BigDecimal) t;
                }
                if (bigDecimalValueOf.scale() >= 0) {
                    iPrecision = Math.max(bigDecimalValueOf.precision(), bigDecimalValueOf.scale());
                } else {
                    iPrecision = bigDecimalValueOf.precision() - bigDecimalValueOf.scale();
                }
                if (edmFacets == null || ((edmFacets.getPrecision() == null || edmFacets.getPrecision().intValue() >= iPrecision) && (edmFacets.getScale() == null || edmFacets.getScale().intValue() >= bigDecimalValueOf.scale()))) {
                    return bigDecimalValueOf.toPlainString();
                }
                throw new EdmSimpleTypeException(EdmSimpleTypeException.VALUE_FACETS_NOT_MATCHED.addContent(t, edmFacets));
            } catch (NumberFormatException e) {
                throw new EdmSimpleTypeException(EdmSimpleTypeException.VALUE_ILLEGAL_CONTENT.addContent(t), e);
            }
        }
        throw new EdmSimpleTypeException(EdmSimpleTypeException.VALUE_TYPE_NOT_SUPPORTED.addContent(t.getClass()));
    }

    @Override // org.apache.olingo.odata2.core.edm.AbstractSimpleType, org.apache.olingo.odata2.api.edm.EdmSimpleType
    public String toUriLiteral(String str) throws EdmSimpleTypeException {
        return str + "M";
    }
}
