package org.apache.olingo.odata2.core.edm;

import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import org.apache.commons.codec.DecoderException;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.codec.binary.Hex;
import org.apache.olingo.odata2.api.edm.EdmFacets;
import org.apache.olingo.odata2.api.edm.EdmLiteralKind;
import org.apache.olingo.odata2.api.edm.EdmSimpleTypeException;

/* JADX INFO: loaded from: classes5.dex */
public class EdmBinary extends AbstractSimpleType {
    private static final EdmBinary instance = new EdmBinary();

    public static EdmBinary getInstance() {
        return instance;
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmSimpleType
    public Class<?> getDefaultType() {
        return byte[].class;
    }

    @Override // org.apache.olingo.odata2.core.edm.AbstractSimpleType, org.apache.olingo.odata2.api.edm.EdmSimpleType
    public boolean validate(String str, EdmLiteralKind edmLiteralKind, EdmFacets edmFacets) {
        if (str == null) {
            return edmFacets == null || edmFacets.isNullable() == null || edmFacets.isNullable().booleanValue();
        }
        return edmLiteralKind != null && validateLiteral(str, edmLiteralKind) && validateMaxLength(str, edmLiteralKind, edmFacets);
    }

    private static boolean validateLiteral(String str, EdmLiteralKind edmLiteralKind) {
        return edmLiteralKind == EdmLiteralKind.URI ? str.matches("(?:X|binary)'(?:\\p{XDigit}{2})*'") : Base64.isBase64(str);
    }

    private static boolean validateMaxLength(String str, EdmLiteralKind edmLiteralKind, EdmFacets edmFacets) {
        if (edmFacets == null || edmFacets.getMaxLength() == null) {
            return true;
        }
        int i = 2;
        if (edmLiteralKind == EdmLiteralKind.URI) {
            return edmFacets.getMaxLength().intValue() >= (str.length() - (str.startsWith("X") ? 3 : 8)) / 2;
        }
        long jIntValue = ((long) edmFacets.getMaxLength().intValue()) * 4;
        long length = ((long) (str.length() - crlfLength(str))) * 3;
        if (!str.contains("==")) {
            i = str.contains(Constants.compare) ? 1 : 0;
        }
        return jIntValue >= length - (((long) i) * 4);
    }

    private static int crlfLength(String str) {
        int i = 0;
        int i2 = 0;
        while (true) {
            int iIndexOf = str.indexOf(10, i);
            if (iIndexOf < 0) {
                return i2;
            }
            i2 += (iIndexOf <= 0 || str.charAt(iIndexOf + (-1)) != '\r') ? 1 : 2;
            i = iIndexOf + 1;
        }
    }

    @Override // org.apache.olingo.odata2.core.edm.AbstractSimpleType
    protected <T> T internalValueOfString(String str, EdmLiteralKind edmLiteralKind, EdmFacets edmFacets, Class<T> cls) throws EdmSimpleTypeException {
        byte[] bArrDecodeHex;
        if (!validateLiteral(str, edmLiteralKind)) {
            throw new EdmSimpleTypeException(EdmSimpleTypeException.LITERAL_ILLEGAL_CONTENT.addContent(str));
        }
        if (!validateMaxLength(str, edmLiteralKind, edmFacets)) {
            throw new EdmSimpleTypeException(EdmSimpleTypeException.LITERAL_FACETS_NOT_MATCHED.addContent(str, edmFacets));
        }
        if (edmLiteralKind == EdmLiteralKind.URI) {
            try {
                bArrDecodeHex = Hex.decodeHex(str.substring(str.startsWith("X") ? 2 : 7, str.length() - 1).toCharArray());
            } catch (DecoderException e) {
                throw new EdmSimpleTypeException(EdmSimpleTypeException.LITERAL_ILLEGAL_CONTENT.addContent(str), e);
            }
        } else {
            bArrDecodeHex = Base64.decodeBase64(str);
        }
        if (cls.isAssignableFrom(byte[].class)) {
            return cls.cast(bArrDecodeHex);
        }
        if (cls.isAssignableFrom(Byte[].class)) {
            Byte[] bArr = new Byte[bArrDecodeHex.length];
            for (int i = 0; i < bArrDecodeHex.length; i++) {
                bArr[i] = Byte.valueOf(bArrDecodeHex[i]);
            }
            return cls.cast(bArr);
        }
        throw new EdmSimpleTypeException(EdmSimpleTypeException.VALUE_TYPE_NOT_SUPPORTED.addContent(cls));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.apache.olingo.odata2.core.edm.AbstractSimpleType
    protected <T> String internalValueToString(T t, EdmLiteralKind edmLiteralKind, EdmFacets edmFacets) throws EdmSimpleTypeException {
        byte[] bArr;
        if (t instanceof byte[]) {
            bArr = (byte[]) t;
        } else if (t instanceof Byte[]) {
            Byte[] bArr2 = (Byte[]) t;
            int length = bArr2.length;
            byte[] bArr3 = new byte[length];
            for (int i = 0; i < length; i++) {
                bArr3[i] = bArr2[i].byteValue();
            }
            bArr = bArr3;
        } else {
            throw new EdmSimpleTypeException(EdmSimpleTypeException.VALUE_TYPE_NOT_SUPPORTED.addContent(t.getClass()));
        }
        if (edmFacets != null && edmFacets.getMaxLength() != null && bArr.length > edmFacets.getMaxLength().intValue()) {
            throw new EdmSimpleTypeException(EdmSimpleTypeException.VALUE_FACETS_NOT_MATCHED.addContent(t, edmFacets));
        }
        return Base64.encodeBase64String(bArr);
    }

    @Override // org.apache.olingo.odata2.core.edm.AbstractSimpleType, org.apache.olingo.odata2.api.edm.EdmSimpleType
    public String toUriLiteral(String str) throws EdmSimpleTypeException {
        return "binary'" + String.valueOf(Hex.encodeHex(Base64.decodeBase64(str), false)) + Constants.QUOTES;
    }
}
