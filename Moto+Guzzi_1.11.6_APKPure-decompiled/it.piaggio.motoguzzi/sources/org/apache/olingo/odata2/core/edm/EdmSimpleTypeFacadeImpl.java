package org.apache.olingo.odata2.core.edm;

import com.piaggio.bike.data.entities.ServiceProgram;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import org.apache.olingo.odata2.api.edm.Edm;
import org.apache.olingo.odata2.api.edm.EdmLiteral;
import org.apache.olingo.odata2.api.edm.EdmLiteralException;
import org.apache.olingo.odata2.api.edm.EdmLiteralKind;
import org.apache.olingo.odata2.api.edm.EdmSimpleType;
import org.apache.olingo.odata2.api.edm.EdmSimpleTypeException;
import org.apache.olingo.odata2.api.edm.EdmSimpleTypeFacade;
import org.apache.olingo.odata2.api.edm.EdmSimpleTypeKind;
import org.apache.olingo.odata2.core.exception.ODataRuntimeException;

/* JADX INFO: loaded from: classes5.dex */
public class EdmSimpleTypeFacadeImpl implements EdmSimpleTypeFacade {
    @Override // org.apache.olingo.odata2.api.edm.EdmSimpleTypeFacade
    public EdmLiteral parseUriLiteral(String str) throws EdmLiteralException {
        if (str == null || "null".equals(str)) {
            return new EdmLiteral(getEdmSimpleType(EdmSimpleTypeKind.Null), str);
        }
        if ("true".equals(str) || "false".equals(str)) {
            return new EdmLiteral(getEdmSimpleType(EdmSimpleTypeKind.Boolean), str);
        }
        if (str.length() >= 2 && str.startsWith(Constants.QUOTES) && str.endsWith(Constants.QUOTES)) {
            try {
                EdmSimpleType edmSimpleType = getEdmSimpleType(EdmSimpleTypeKind.String);
                return new EdmLiteral(edmSimpleType, (String) edmSimpleType.valueOfString(str, EdmLiteralKind.URI, null, String.class));
            } catch (EdmSimpleTypeException e) {
                throw new EdmLiteralException(EdmLiteralException.LITERALFORMAT.addContent(str), e);
            }
        }
        if (str.matches("-?\\p{Digit}+")) {
            try {
                int iIntValue = ((Integer) getEdmSimpleType(EdmSimpleTypeKind.Int32).valueOfString(str, EdmLiteralKind.URI, null, Integer.class)).intValue();
                if (iIntValue != 0 && iIntValue != 1) {
                    if (iIntValue >= 0 && iIntValue <= 127) {
                        return new EdmLiteral(getInternalEdmSimpleTypeByString("Uint7"), str);
                    }
                    if (iIntValue >= -128 && iIntValue < 0) {
                        return new EdmLiteral(getEdmSimpleType(EdmSimpleTypeKind.SByte), str);
                    }
                    if (iIntValue > 127 && iIntValue <= 255) {
                        return new EdmLiteral(getEdmSimpleType(EdmSimpleTypeKind.Byte), str);
                    }
                    if (iIntValue >= -32768 && iIntValue <= 32767) {
                        return new EdmLiteral(getEdmSimpleType(EdmSimpleTypeKind.Int16), str);
                    }
                    return new EdmLiteral(getEdmSimpleType(EdmSimpleTypeKind.Int32), str);
                }
                return new EdmLiteral(getInternalEdmSimpleTypeByString("Bit"), str);
            } catch (EdmSimpleTypeException e2) {
                throw new EdmLiteralException(EdmLiteralException.LITERALFORMAT.addContent(str), e2);
            }
        }
        if (str.endsWith(ServiceProgram.Intervention.LUBRICATION) || str.endsWith("l")) {
            return createEdmLiteral(EdmSimpleTypeKind.Int64, str, 0, 1);
        }
        if (str.endsWith("M") || str.endsWith(Edm.PREFIX_M)) {
            return createEdmLiteral(EdmSimpleTypeKind.Decimal, str, 0, 1);
        }
        if (str.endsWith("D") || str.endsWith("d")) {
            return createEdmLiteral(EdmSimpleTypeKind.Double, str, 0, 1);
        }
        if ("-INF".equals(str) || "INF".equals(str) || "NaN".equals(str)) {
            return new EdmLiteral(getEdmSimpleType(EdmSimpleTypeKind.Single), str);
        }
        if (str.endsWith("F") || str.endsWith("f")) {
            return createEdmLiteral(EdmSimpleTypeKind.Single, str, 0, 1);
        }
        if (str.startsWith("datetime'")) {
            return createEdmLiteral(EdmSimpleTypeKind.DateTime, str, 9, 1);
        }
        if (str.startsWith("datetimeoffset'")) {
            return createEdmLiteral(EdmSimpleTypeKind.DateTimeOffset, str, 15, 1);
        }
        if (str.startsWith("guid'")) {
            return createEdmLiteral(EdmSimpleTypeKind.Guid, str, 5, 1);
        }
        if (str.startsWith("time'")) {
            return createEdmLiteral(EdmSimpleTypeKind.Time, str, 5, 1);
        }
        if (str.startsWith("X'") || str.startsWith("binary'")) {
            try {
                EdmSimpleType edmSimpleType2 = getEdmSimpleType(EdmSimpleTypeKind.Binary);
                return new EdmLiteral(edmSimpleType2, edmSimpleType2.valueToString((byte[]) edmSimpleType2.valueOfString(str, EdmLiteralKind.URI, null, byte[].class), EdmLiteralKind.DEFAULT, null));
            } catch (EdmSimpleTypeException e3) {
                throw new EdmLiteralException(EdmLiteralException.LITERALFORMAT.addContent(str), e3);
            }
        }
        throw new EdmLiteralException(EdmLiteralException.UNKNOWNLITERAL.addContent(str));
    }

    private static EdmLiteral createEdmLiteral(EdmSimpleTypeKind edmSimpleTypeKind, String str, int i, int i2) throws EdmLiteralException {
        EdmSimpleType edmSimpleType = getEdmSimpleType(edmSimpleTypeKind);
        if (edmSimpleType.validate(str, EdmLiteralKind.URI, null)) {
            return new EdmLiteral(edmSimpleType, str.substring(i, str.length() - i2));
        }
        throw new EdmLiteralException(EdmLiteralException.LITERALFORMAT.addContent(str));
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmSimpleTypeFacade
    public EdmSimpleType getEdmSimpleTypeInstance(EdmSimpleTypeKind edmSimpleTypeKind) {
        return getEdmSimpleType(edmSimpleTypeKind);
    }

    /* JADX INFO: renamed from: org.apache.olingo.odata2.core.edm.EdmSimpleTypeFacadeImpl$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$apache$olingo$odata2$api$edm$EdmSimpleTypeKind;

        static {
            int[] iArr = new int[EdmSimpleTypeKind.values().length];
            $SwitchMap$org$apache$olingo$odata2$api$edm$EdmSimpleTypeKind = iArr;
            try {
                iArr[EdmSimpleTypeKind.Binary.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$api$edm$EdmSimpleTypeKind[EdmSimpleTypeKind.Boolean.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$api$edm$EdmSimpleTypeKind[EdmSimpleTypeKind.Byte.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$api$edm$EdmSimpleTypeKind[EdmSimpleTypeKind.DateTime.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$api$edm$EdmSimpleTypeKind[EdmSimpleTypeKind.DateTimeOffset.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$api$edm$EdmSimpleTypeKind[EdmSimpleTypeKind.Decimal.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$api$edm$EdmSimpleTypeKind[EdmSimpleTypeKind.Double.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$api$edm$EdmSimpleTypeKind[EdmSimpleTypeKind.Guid.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$api$edm$EdmSimpleTypeKind[EdmSimpleTypeKind.Int16.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$api$edm$EdmSimpleTypeKind[EdmSimpleTypeKind.Int32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$api$edm$EdmSimpleTypeKind[EdmSimpleTypeKind.Int64.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$api$edm$EdmSimpleTypeKind[EdmSimpleTypeKind.SByte.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$api$edm$EdmSimpleTypeKind[EdmSimpleTypeKind.Single.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$api$edm$EdmSimpleTypeKind[EdmSimpleTypeKind.String.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$api$edm$EdmSimpleTypeKind[EdmSimpleTypeKind.Time.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$api$edm$EdmSimpleTypeKind[EdmSimpleTypeKind.Null.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
        }
    }

    public static EdmSimpleType getEdmSimpleType(EdmSimpleTypeKind edmSimpleTypeKind) {
        switch (AnonymousClass1.$SwitchMap$org$apache$olingo$odata2$api$edm$EdmSimpleTypeKind[edmSimpleTypeKind.ordinal()]) {
            case 1:
                return EdmBinary.getInstance();
            case 2:
                return EdmBoolean.getInstance();
            case 3:
                return EdmByte.getInstance();
            case 4:
                return EdmDateTime.getInstance();
            case 5:
                return EdmDateTimeOffset.getInstance();
            case 6:
                return EdmDecimal.getInstance();
            case 7:
                return EdmDouble.getInstance();
            case 8:
                return EdmGuid.getInstance();
            case 9:
                return EdmInt16.getInstance();
            case 10:
                return EdmInt32.getInstance();
            case 11:
                return EdmInt64.getInstance();
            case 12:
                return EdmSByte.getInstance();
            case 13:
                return EdmSingle.getInstance();
            case 14:
                return EdmString.getInstance();
            case 15:
                return EdmTime.getInstance();
            case 16:
                return EdmNull.getInstance();
            default:
                throw new ODataRuntimeException("Invalid Type " + edmSimpleTypeKind);
        }
    }

    public static EdmSimpleType getInternalEdmSimpleTypeByString(String str) {
        if ("Bit".equals(str)) {
            return Bit.getInstance();
        }
        if ("Uint7".equals(str)) {
            return Uint7.getInstance();
        }
        throw new ODataRuntimeException("Invalid internal Type " + str);
    }
}
