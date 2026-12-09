package org.apache.commons.jexl2;

import androidx.collection.SieveCacheKt;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.lang.reflect.Array;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
public class JexlArithmetic {
    protected static final int BIGD_SCALE = -1;
    protected final MathContext mathContext;
    protected final int mathScale;
    private volatile boolean strict;
    protected static final BigDecimal BIGD_DOUBLE_MAX_VALUE = BigDecimal.valueOf(Double.MAX_VALUE);
    protected static final BigDecimal BIGD_DOUBLE_MIN_VALUE = BigDecimal.valueOf(Double.MIN_VALUE);
    protected static final BigInteger BIGI_LONG_MAX_VALUE = BigInteger.valueOf(Long.MAX_VALUE);
    protected static final BigInteger BIGI_LONG_MIN_VALUE = BigInteger.valueOf(Long.MIN_VALUE);

    public JexlArithmetic(boolean z) {
        this(z, MathContext.DECIMAL128, -1);
    }

    public JexlArithmetic(boolean z, MathContext mathContext, int i) {
        this.strict = !z;
        this.mathContext = mathContext;
        this.mathScale = i;
    }

    @Deprecated
    void setLenient(boolean z) {
        this.strict = !z;
    }

    public boolean isLenient() {
        return !this.strict;
    }

    public MathContext getMathContext() {
        return this.mathContext;
    }

    public int getMathScale() {
        return this.mathScale;
    }

    public BigDecimal roundBigDecimal(BigDecimal bigDecimal) {
        int mathScale = getMathScale();
        return mathScale >= 0 ? bigDecimal.setScale(mathScale, getMathContext().getRoundingMode()) : bigDecimal;
    }

    protected Object controlNullNullOperands() {
        if (!isLenient()) {
            throw new ArithmeticException(JexlException.NULL_OPERAND);
        }
        return 0;
    }

    protected void controlNullOperand() {
        if (!isLenient()) {
            throw new ArithmeticException(JexlException.NULL_OPERAND);
        }
    }

    protected boolean isFloatingPointType(Object obj, Object obj2) {
        return (obj instanceof Float) || (obj instanceof Double) || (obj2 instanceof Float) || (obj2 instanceof Double);
    }

    protected boolean isFloatingPointNumber(Object obj) {
        if ((obj instanceof Float) || (obj instanceof Double)) {
            return true;
        }
        if (!(obj instanceof String)) {
            return false;
        }
        String str = (String) obj;
        return (str.indexOf(46) == -1 && str.indexOf(101) == -1 && str.indexOf(69) == -1) ? false : true;
    }

    protected boolean isFloatingPoint(Object obj) {
        return (obj instanceof Float) || (obj instanceof Double);
    }

    protected boolean isNumberable(Object obj) {
        return (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Character);
    }

    protected Number narrowBigInteger(Object obj, Object obj2, BigInteger bigInteger) {
        if ((obj instanceof BigInteger) || (obj2 instanceof BigInteger) || bigInteger.compareTo(BIGI_LONG_MAX_VALUE) > 0 || bigInteger.compareTo(BIGI_LONG_MIN_VALUE) < 0) {
            return bigInteger;
        }
        long jLongValue = bigInteger.longValue();
        if (!(obj instanceof Long) && !(obj2 instanceof Long) && jLongValue <= 2147483647L && jLongValue >= SieveCacheKt.NodeMetaAndPreviousMask) {
            return Integer.valueOf((int) jLongValue);
        }
        return Long.valueOf(jLongValue);
    }

    protected Number narrowBigDecimal(Object obj, Object obj2, BigDecimal bigDecimal) {
        if (isNumberable(obj) || isNumberable(obj2)) {
            try {
                long jLongValueExact = bigDecimal.longValueExact();
                if (jLongValueExact <= 2147483647L && jLongValueExact >= SieveCacheKt.NodeMetaAndPreviousMask) {
                    return Integer.valueOf((int) jLongValueExact);
                }
                return Long.valueOf(jLongValueExact);
            } catch (ArithmeticException unused) {
            }
        }
        return bigDecimal;
    }

    protected Object narrowArrayType(Object[] objArr) {
        int length = objArr.length;
        if (length > 0) {
            boolean zIsAssignableFrom = true;
            Class<?> cls = null;
            for (int i = 0; i < length && !Object.class.equals(cls); i++) {
                Object obj = objArr[i];
                if (obj != null) {
                    Class<?> superclass = obj.getClass();
                    if (cls == null) {
                        zIsAssignableFrom &= Number.class.isAssignableFrom(superclass);
                        cls = superclass;
                    } else if (!cls.equals(superclass)) {
                        if (zIsAssignableFrom && Number.class.isAssignableFrom(superclass)) {
                            cls = Number.class;
                        } else {
                            do {
                                superclass = superclass.getSuperclass();
                                if (superclass == null) {
                                    cls = Object.class;
                                    break;
                                }
                            } while (!cls.isAssignableFrom(superclass));
                        }
                    }
                } else {
                    zIsAssignableFrom = false;
                }
            }
            if (cls != null && !Object.class.equals(cls)) {
                if (zIsAssignableFrom) {
                    try {
                        cls = (Class) cls.getField("TYPE").get(null);
                    } catch (Exception unused) {
                    }
                }
                Object objNewInstance = Array.newInstance(cls, length);
                for (int i2 = 0; i2 < length; i2++) {
                    Array.set(objNewInstance, i2, objArr[i2]);
                }
                return objNewInstance;
            }
        }
        return objArr;
    }

    protected boolean narrowArguments(Object[] objArr) {
        boolean z = false;
        for (int i = 0; i < objArr.length; i++) {
            Object obj = objArr[i];
            if (obj instanceof Number) {
                Number numberNarrow = narrow((Number) obj);
                if (numberNarrow != obj) {
                    z = true;
                }
                objArr[i] = numberNarrow;
            }
        }
        return z;
    }

    public Object add(Object obj, Object obj2) {
        if (obj == null && obj2 == null) {
            return controlNullNullOperands();
        }
        try {
            if (!isFloatingPointNumber(obj) && !isFloatingPointNumber(obj2)) {
                if (!(obj instanceof BigDecimal) && !(obj2 instanceof BigDecimal)) {
                    return narrowBigInteger(obj, obj2, toBigInteger(obj).add(toBigInteger(obj2)));
                }
                return narrowBigDecimal(obj, obj2, toBigDecimal(obj).add(toBigDecimal(obj2), getMathContext()));
            }
            return new Double(toDouble(obj) + toDouble(obj2));
        } catch (NumberFormatException unused) {
            return toString(obj).concat(toString(obj2));
        }
    }

    public Object divide(Object obj, Object obj2) {
        if (obj == null && obj2 == null) {
            return controlNullNullOperands();
        }
        if (isFloatingPointNumber(obj) || isFloatingPointNumber(obj2)) {
            double d = toDouble(obj);
            double d2 = toDouble(obj2);
            if (d2 == 0.0d) {
                throw new ArithmeticException("/");
            }
            return new Double(d / d2);
        }
        if ((obj instanceof BigDecimal) || (obj2 instanceof BigDecimal)) {
            BigDecimal bigDecimal = toBigDecimal(obj);
            BigDecimal bigDecimal2 = toBigDecimal(obj2);
            if (BigDecimal.ZERO.equals(bigDecimal2)) {
                throw new ArithmeticException("/");
            }
            return narrowBigDecimal(obj, obj2, bigDecimal.divide(bigDecimal2, getMathContext()));
        }
        BigInteger bigInteger = toBigInteger(obj);
        BigInteger bigInteger2 = toBigInteger(obj2);
        if (BigInteger.ZERO.equals(bigInteger2)) {
            throw new ArithmeticException("/");
        }
        return narrowBigInteger(obj, obj2, bigInteger.divide(bigInteger2));
    }

    public Object mod(Object obj, Object obj2) {
        if (obj == null && obj2 == null) {
            return controlNullNullOperands();
        }
        if (isFloatingPointNumber(obj) || isFloatingPointNumber(obj2)) {
            double d = toDouble(obj);
            double d2 = toDouble(obj2);
            if (d2 == 0.0d) {
                throw new ArithmeticException("%");
            }
            return new Double(d % d2);
        }
        if ((obj instanceof BigDecimal) || (obj2 instanceof BigDecimal)) {
            BigDecimal bigDecimal = toBigDecimal(obj);
            BigDecimal bigDecimal2 = toBigDecimal(obj2);
            if (BigDecimal.ZERO.equals(bigDecimal2)) {
                throw new ArithmeticException("%");
            }
            return narrowBigDecimal(obj, obj2, bigDecimal.remainder(bigDecimal2, getMathContext()));
        }
        BigInteger bigInteger = toBigInteger(obj);
        BigInteger bigInteger2 = toBigInteger(obj2);
        BigInteger bigIntegerMod = bigInteger.mod(bigInteger2);
        if (BigInteger.ZERO.equals(bigInteger2)) {
            throw new ArithmeticException("%");
        }
        return narrowBigInteger(obj, obj2, bigIntegerMod);
    }

    public Object multiply(Object obj, Object obj2) {
        if (obj == null && obj2 == null) {
            return controlNullNullOperands();
        }
        if (isFloatingPointNumber(obj) || isFloatingPointNumber(obj2)) {
            return new Double(toDouble(obj) * toDouble(obj2));
        }
        if ((obj instanceof BigDecimal) || (obj2 instanceof BigDecimal)) {
            return narrowBigDecimal(obj, obj2, toBigDecimal(obj).multiply(toBigDecimal(obj2), getMathContext()));
        }
        return narrowBigInteger(obj, obj2, toBigInteger(obj).multiply(toBigInteger(obj2)));
    }

    public Object subtract(Object obj, Object obj2) {
        if (obj == null && obj2 == null) {
            return controlNullNullOperands();
        }
        if (isFloatingPointNumber(obj) || isFloatingPointNumber(obj2)) {
            return new Double(toDouble(obj) - toDouble(obj2));
        }
        if ((obj instanceof BigDecimal) || (obj2 instanceof BigDecimal)) {
            return narrowBigDecimal(obj, obj2, toBigDecimal(obj).subtract(toBigDecimal(obj2), getMathContext()));
        }
        return narrowBigInteger(obj, obj2, toBigInteger(obj).subtract(toBigInteger(obj2)));
    }

    public Object negate(Object obj) {
        if (obj instanceof Integer) {
            return Integer.valueOf(-((Integer) obj).intValue());
        }
        if (obj instanceof Double) {
            return new Double(-((Double) obj).doubleValue());
        }
        if (obj instanceof Long) {
            return Long.valueOf(-((Long) obj).longValue());
        }
        if (obj instanceof BigDecimal) {
            return ((BigDecimal) obj).negate();
        }
        if (obj instanceof BigInteger) {
            return ((BigInteger) obj).negate();
        }
        if (obj instanceof Float) {
            return new Float(-((Float) obj).floatValue());
        }
        if (obj instanceof Short) {
            return Short.valueOf((short) (-((Short) obj).shortValue()));
        }
        if (obj instanceof Byte) {
            return Byte.valueOf((byte) (-((Byte) obj).byteValue()));
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue() ? Boolean.FALSE : Boolean.TRUE;
        }
        throw new ArithmeticException("Object negation:(" + obj + Constants.CLOSER);
    }

    public boolean matches(Object obj, Object obj2) {
        if (obj == null && obj2 == null) {
            return true;
        }
        if (obj == null || obj2 == null) {
            return false;
        }
        String string = obj.toString();
        if (obj2 instanceof Pattern) {
            return ((Pattern) obj2).matcher(string).matches();
        }
        return string.matches(obj2.toString());
    }

    public Object bitwiseAnd(Object obj, Object obj2) {
        return Long.valueOf(toLong(obj2) & toLong(obj));
    }

    public Object bitwiseOr(Object obj, Object obj2) {
        return Long.valueOf(toLong(obj2) | toLong(obj));
    }

    public Object bitwiseXor(Object obj, Object obj2) {
        return Long.valueOf(toLong(obj2) ^ toLong(obj));
    }

    public Object bitwiseComplement(Object obj) {
        return Long.valueOf(~toLong(obj));
    }

    protected int compare(Object obj, Object obj2, String str) {
        if (obj != null && obj2 != null) {
            if ((obj instanceof BigDecimal) || (obj2 instanceof BigDecimal)) {
                return toBigDecimal(obj).compareTo(toBigDecimal(obj2));
            }
            if ((obj instanceof BigInteger) || (obj2 instanceof BigInteger)) {
                return toBigInteger(obj).compareTo(toBigInteger(obj2));
            }
            if (isFloatingPoint(obj) || isFloatingPoint(obj2)) {
                double d = toDouble(obj);
                double d2 = toDouble(obj2);
                if (Double.isNaN(d)) {
                    return Double.isNaN(d2) ? 0 : -1;
                }
                if (Double.isNaN(d2)) {
                    return 1;
                }
                if (d < d2) {
                    return -1;
                }
                return d > d2 ? 1 : 0;
            }
            if (isNumberable(obj) || isNumberable(obj2)) {
                long j = toLong(obj);
                long j2 = toLong(obj2);
                if (j < j2) {
                    return -1;
                }
                return j > j2 ? 1 : 0;
            }
            if ((obj instanceof String) || (obj2 instanceof String)) {
                return toString(obj).compareTo(toString(obj2));
            }
            if ("==".equals(str)) {
                return obj.equals(obj2) ? 0 : -1;
            }
            if (obj instanceof Comparable) {
                return ((Comparable) obj).compareTo(obj2);
            }
            if (obj2 instanceof Comparable) {
                return ((Comparable) obj2).compareTo(obj);
            }
        }
        throw new ArithmeticException("Object comparison:(" + obj + " " + str + " " + obj2 + Constants.CLOSER);
    }

    public boolean equals(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj != null && obj2 != null) {
            if (!(obj instanceof Boolean) && !(obj2 instanceof Boolean)) {
                return compare(obj, obj2, "==") == 0;
            }
            if (toBoolean(obj) == toBoolean(obj2)) {
                return true;
            }
        }
        return false;
    }

    public boolean lessThan(Object obj, Object obj2) {
        return (obj == obj2 || obj == null || obj2 == null || compare(obj, obj2, "<") >= 0) ? false : true;
    }

    public boolean greaterThan(Object obj, Object obj2) {
        return (obj == obj2 || obj == null || obj2 == null || compare(obj, obj2, ">") <= 0) ? false : true;
    }

    public boolean lessThanOrEqual(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        return (obj == null || obj2 == null || compare(obj, obj2, "<=") > 0) ? false : true;
    }

    public boolean greaterThanOrEqual(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        return (obj == null || obj2 == null || compare(obj, obj2, ">=") < 0) ? false : true;
    }

    public boolean toBoolean(Object obj) {
        if (obj == null) {
            controlNullOperand();
            return false;
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        if (obj instanceof Number) {
            double d = toDouble(obj);
            return (Double.isNaN(d) || d == 0.0d) ? false : true;
        }
        if (obj instanceof String) {
            String string = obj.toString();
            if (string.length() > 0 && !"false".equals(string)) {
                return true;
            }
        }
        return false;
    }

    public int toInteger(Object obj) {
        if (obj == null) {
            controlNullOperand();
            return 0;
        }
        if (obj instanceof Double) {
            Double d = (Double) obj;
            if (Double.isNaN(d.doubleValue())) {
                return d.intValue();
            }
            return 0;
        }
        if (obj instanceof Number) {
            return ((Number) obj).intValue();
        }
        if (obj instanceof String) {
            if ("".equals(obj)) {
                return 0;
            }
            return Integer.parseInt((String) obj);
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue() ? 1 : 0;
        }
        if (obj instanceof Character) {
            return ((Character) obj).charValue();
        }
        throw new ArithmeticException("Integer coercion: " + obj.getClass().getName() + ":(" + obj + Constants.CLOSER);
    }

    public long toLong(Object obj) {
        if (obj == null) {
            controlNullOperand();
            return 0L;
        }
        if (obj instanceof Double) {
            Double d = (Double) obj;
            if (Double.isNaN(d.doubleValue())) {
                return d.longValue();
            }
            return 0L;
        }
        if (obj instanceof Number) {
            return ((Number) obj).longValue();
        }
        if (obj instanceof String) {
            if ("".equals(obj)) {
                return 0L;
            }
            return Long.parseLong((String) obj);
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue() ? 1L : 0L;
        }
        if (obj instanceof Character) {
            return ((Character) obj).charValue();
        }
        throw new ArithmeticException("Long coercion: " + obj.getClass().getName() + ":(" + obj + Constants.CLOSER);
    }

    public BigInteger toBigInteger(Object obj) {
        if (obj == null) {
            controlNullOperand();
            return BigInteger.ZERO;
        }
        if (obj instanceof BigInteger) {
            return (BigInteger) obj;
        }
        if (obj instanceof Double) {
            if (!Double.isNaN(((Double) obj).doubleValue())) {
                return new BigInteger(obj.toString());
            }
            return BigInteger.ZERO;
        }
        if (obj instanceof Number) {
            return new BigInteger(obj.toString());
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if ("".equals(str.trim())) {
                return BigInteger.ZERO;
            }
            return new BigInteger(str);
        }
        if (obj instanceof Character) {
            return BigInteger.valueOf(((Character) obj).charValue());
        }
        throw new ArithmeticException("BigInteger coercion: " + obj.getClass().getName() + ":(" + obj + Constants.CLOSER);
    }

    public BigDecimal toBigDecimal(Object obj) {
        if (obj instanceof BigDecimal) {
            return roundBigDecimal((BigDecimal) obj);
        }
        if (obj == null) {
            controlNullOperand();
            return BigDecimal.ZERO;
        }
        if (obj instanceof String) {
            String strTrim = ((String) obj).trim();
            if ("".equals(strTrim)) {
                return BigDecimal.ZERO;
            }
            return roundBigDecimal(new BigDecimal(strTrim, getMathContext()));
        }
        if (obj instanceof Double) {
            if (!Double.isNaN(((Double) obj).doubleValue())) {
                return roundBigDecimal(new BigDecimal(obj.toString(), getMathContext()));
            }
            return BigDecimal.ZERO;
        }
        if (obj instanceof Number) {
            return roundBigDecimal(new BigDecimal(obj.toString(), getMathContext()));
        }
        if (obj instanceof Character) {
            return new BigDecimal((int) ((Character) obj).charValue());
        }
        throw new ArithmeticException("BigDecimal coercion: " + obj.getClass().getName() + ":(" + obj + Constants.CLOSER);
    }

    public double toDouble(Object obj) {
        if (obj == null) {
            controlNullOperand();
            return 0.0d;
        }
        if (obj instanceof Double) {
            return ((Double) obj).doubleValue();
        }
        if (obj instanceof Number) {
            return Double.parseDouble(String.valueOf(obj));
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue() ? 1.0d : 0.0d;
        }
        if (obj instanceof String) {
            String strTrim = ((String) obj).trim();
            if ("".equals(strTrim)) {
                return Double.NaN;
            }
            return Double.parseDouble(strTrim);
        }
        if (obj instanceof Character) {
            return ((Character) obj).charValue();
        }
        throw new ArithmeticException("Double coercion: " + obj.getClass().getName() + ":(" + obj + Constants.CLOSER);
    }

    public String toString(Object obj) {
        if (obj == null) {
            controlNullOperand();
            return "";
        }
        if (obj instanceof Double) {
            Double d = (Double) obj;
            if (Double.isNaN(d.doubleValue())) {
                return "";
            }
            return d.toString();
        }
        return obj.toString();
    }

    public Number narrow(Number number) {
        return narrowNumber(number, null);
    }

    protected boolean narrowAccept(Class<?> cls, Class<?> cls2) {
        return cls == null || cls.equals(cls2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0060, code lost:
    
        if (r0.compareTo(org.apache.commons.jexl2.JexlArithmetic.BIGI_LONG_MIN_VALUE) >= 0) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected Number narrowNumber(Number number, Class<?> cls) {
        if (number != null) {
            boolean z = number instanceof BigDecimal;
            if (z) {
                BigDecimal bigDecimal = (BigDecimal) number;
                if (bigDecimal.compareTo(BIGD_DOUBLE_MAX_VALUE) <= 0) {
                    try {
                        long jLongValueExact = bigDecimal.longValueExact();
                        if (narrowAccept(cls, Integer.class) && jLongValueExact <= 2147483647L && jLongValueExact >= SieveCacheKt.NodeMetaAndPreviousMask) {
                            return Integer.valueOf((int) jLongValueExact);
                        }
                        if (narrowAccept(cls, Long.class)) {
                            return Long.valueOf(jLongValueExact);
                        }
                        if (!(number instanceof Double) || (number instanceof Float) || z) {
                            double dDoubleValue = number.doubleValue();
                            return narrowAccept(cls, Float.class) ? number : number;
                        }
                        if (number instanceof BigInteger) {
                            BigInteger bigInteger = (BigInteger) number;
                            if (bigInteger.compareTo(BIGI_LONG_MAX_VALUE) <= 0) {
                            }
                        }
                        long jLongValue = number.longValue();
                        if (narrowAccept(cls, Byte.class) && jLongValue <= 127 && jLongValue >= -128) {
                            return Byte.valueOf((byte) jLongValue);
                        }
                        if (!narrowAccept(cls, Short.class) || jLongValue > 32767 || jLongValue < -32768) {
                            return (!narrowAccept(cls, Integer.class) || jLongValue > 2147483647L || jLongValue < SieveCacheKt.NodeMetaAndPreviousMask) ? number : Integer.valueOf((int) jLongValue);
                        }
                        return Short.valueOf((short) jLongValue);
                    } catch (ArithmeticException unused) {
                    }
                }
            } else {
                if (!(number instanceof Double)) {
                }
                double dDoubleValue2 = number.doubleValue();
                return narrowAccept(cls, Float.class) ? number : number;
            }
        }
        return number;
    }
}
