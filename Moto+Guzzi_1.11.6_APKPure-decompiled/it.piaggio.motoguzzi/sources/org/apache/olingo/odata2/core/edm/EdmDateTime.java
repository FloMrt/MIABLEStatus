package org.apache.olingo.odata2.core.edm;

import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.sql.Timestamp;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.time.DurationKt;
import org.apache.commons.lang3.time.TimeZones;
import org.apache.olingo.odata2.api.edm.EdmFacets;
import org.apache.olingo.odata2.api.edm.EdmLiteralKind;
import org.apache.olingo.odata2.api.edm.EdmSimpleTypeException;

/* JADX INFO: loaded from: classes5.dex */
public class EdmDateTime extends AbstractSimpleType {
    private static final Pattern PATTERN = Pattern.compile("(\\p{Digit}{1,4})-(\\p{Digit}{1,2})-(\\p{Digit}{1,2})T(\\p{Digit}{1,2}):(\\p{Digit}{1,2})(?::(\\p{Digit}{1,2})(\\.(\\p{Digit}{0,9}?)0*)?)?");
    private static final Pattern JSON_PATTERN = Pattern.compile("/Date\\((-?\\p{Digit}+)\\)/");
    private static final EdmDateTime instance = new EdmDateTime();

    public static EdmDateTime getInstance() {
        return instance;
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmSimpleType
    public Class<?> getDefaultType() {
        return Calendar.class;
    }

    @Override // org.apache.olingo.odata2.core.edm.AbstractSimpleType
    protected <T> T internalValueOfString(String str, EdmLiteralKind edmLiteralKind, EdmFacets edmFacets, Class<T> cls) throws EdmSimpleTypeException {
        String strSubstring;
        int i;
        if (edmLiteralKind == EdmLiteralKind.JSON) {
            Matcher matcher = JSON_PATTERN.matcher(str);
            if (matcher.matches()) {
                try {
                    long j = Long.parseLong(matcher.group(1));
                    if (cls.isAssignableFrom(Long.class)) {
                        return cls.cast(Long.valueOf(j));
                    }
                    if (cls.isAssignableFrom(Date.class)) {
                        return cls.cast(new Date(j));
                    }
                    if (cls.isAssignableFrom(Calendar.class)) {
                        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone(TimeZones.GMT_ID));
                        calendar.clear();
                        calendar.setTimeInMillis(j);
                        return cls.cast(calendar);
                    }
                    throw new EdmSimpleTypeException(EdmSimpleTypeException.VALUE_TYPE_NOT_SUPPORTED.addContent(cls));
                } catch (NumberFormatException e) {
                    throw new EdmSimpleTypeException(EdmSimpleTypeException.LITERAL_ILLEGAL_CONTENT.addContent(str), e);
                }
            }
        }
        Calendar calendar2 = Calendar.getInstance(TimeZone.getTimeZone(TimeZones.GMT_ID));
        calendar2.clear();
        if (edmLiteralKind != EdmLiteralKind.URI) {
            strSubstring = str;
        } else if (str.length() > 10 && str.toLowerCase().startsWith("datetime'") && str.endsWith(Constants.QUOTES)) {
            strSubstring = str.substring(9, str.length() - 1);
        } else {
            throw new EdmSimpleTypeException(EdmSimpleTypeException.LITERAL_ILLEGAL_CONTENT.addContent(str));
        }
        Matcher matcher2 = PATTERN.matcher(strSubstring);
        if (!matcher2.matches()) {
            throw new EdmSimpleTypeException(EdmSimpleTypeException.LITERAL_ILLEGAL_CONTENT.addContent(str));
        }
        calendar2.set(Short.parseShort(matcher2.group(1)), Byte.parseByte(matcher2.group(2)) - 1, Byte.parseByte(matcher2.group(3)), Byte.parseByte(matcher2.group(4)), Byte.parseByte(matcher2.group(5)), matcher2.group(6) == null ? (byte) 0 : Byte.parseByte(matcher2.group(6)));
        if (matcher2.group(7) == null) {
            i = 0;
        } else {
            if (matcher2.group(7).length() == 1 || matcher2.group(7).length() > 10) {
                throw new EdmSimpleTypeException(EdmSimpleTypeException.LITERAL_ILLEGAL_CONTENT.addContent(str));
            }
            String strGroup = matcher2.group(8);
            if (edmFacets != null && edmFacets.getPrecision() != null && edmFacets.getPrecision().intValue() < strGroup.length()) {
                throw new EdmSimpleTypeException(EdmSimpleTypeException.LITERAL_FACETS_NOT_MATCHED.addContent(str, edmFacets));
            }
            i = Integer.parseInt(strGroup + "000000000".substring(strGroup.length()));
            if (!cls.isAssignableFrom(Timestamp.class)) {
                if (i % DurationKt.NANOS_IN_MILLIS == 0) {
                    calendar2.set(14, i / DurationKt.NANOS_IN_MILLIS);
                } else {
                    throw new EdmSimpleTypeException(EdmSimpleTypeException.LITERAL_ILLEGAL_CONTENT.addContent(str));
                }
            }
        }
        calendar2.setLenient(false);
        try {
            calendar2.get(14);
            calendar2.setLenient(true);
            if (cls.isAssignableFrom(Calendar.class)) {
                return cls.cast(calendar2);
            }
            if (cls.isAssignableFrom(Long.class)) {
                return cls.cast(Long.valueOf(calendar2.getTimeInMillis()));
            }
            if (cls.isAssignableFrom(Date.class)) {
                return cls.cast(calendar2.getTime());
            }
            if (cls.isAssignableFrom(Timestamp.class)) {
                Timestamp timestamp = new Timestamp(calendar2.getTimeInMillis());
                timestamp.setNanos(i);
                return cls.cast(timestamp);
            }
            throw new EdmSimpleTypeException(EdmSimpleTypeException.VALUE_TYPE_NOT_SUPPORTED.addContent(cls));
        } catch (IllegalArgumentException e2) {
            throw new EdmSimpleTypeException(EdmSimpleTypeException.LITERAL_ILLEGAL_CONTENT.addContent(str), e2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.apache.olingo.odata2.core.edm.AbstractSimpleType
    protected <T> String internalValueToString(T t, EdmLiteralKind edmLiteralKind, EdmFacets edmFacets) throws EdmSimpleTypeException {
        long jLongValue;
        int nanos;
        if (t instanceof Date) {
            jLongValue = ((Date) t).getTime();
        } else if (t instanceof Calendar) {
            jLongValue = ((Calendar) t).getTimeInMillis();
        } else if (t instanceof Long) {
            jLongValue = ((Long) t).longValue();
        } else {
            throw new EdmSimpleTypeException(EdmSimpleTypeException.VALUE_TYPE_NOT_SUPPORTED.addContent(t.getClass()));
        }
        if (edmLiteralKind == EdmLiteralKind.JSON) {
            if ((t instanceof Timestamp) && ((Timestamp) t).getNanos() % DurationKt.NANOS_IN_MILLIS != 0) {
                throw new EdmSimpleTypeException(EdmSimpleTypeException.VALUE_ILLEGAL_CONTENT.addContent(t));
            }
            return "/Date(" + jLongValue + ")/";
        }
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone(TimeZones.GMT_ID));
        calendar.setTimeInMillis(jLongValue);
        StringBuilder sb = new StringBuilder(29);
        int i = calendar.get(1);
        appendTwoDigits(sb, i / 100);
        appendTwoDigits(sb, i % 100);
        sb.append('-');
        appendTwoDigits(sb, calendar.get(2) + 1);
        sb.append('-');
        appendTwoDigits(sb, calendar.get(5));
        sb.append('T');
        appendTwoDigits(sb, calendar.get(11));
        sb.append(':');
        appendTwoDigits(sb, calendar.get(12));
        sb.append(':');
        appendTwoDigits(sb, calendar.get(13));
        if (t instanceof Timestamp) {
            nanos = ((Timestamp) t).getNanos();
        } else {
            nanos = calendar.get(14);
        }
        try {
            appendFractionalSeconds(sb, nanos, t instanceof Timestamp, edmFacets);
            return sb.toString();
        } catch (IllegalArgumentException e) {
            throw new EdmSimpleTypeException(EdmSimpleTypeException.VALUE_FACETS_NOT_MATCHED.addContent(t, edmFacets), e);
        }
    }

    private static void appendTwoDigits(StringBuilder sb, int i) {
        sb.append((char) ((i / 10) + 48));
        sb.append((char) ((i % 10) + 48));
    }

    protected static void appendFractionalSeconds(StringBuilder sb, int i, boolean z, EdmFacets edmFacets) throws IllegalArgumentException {
        int i2;
        if (i > 0) {
            i2 = z ? 9 : 3;
            int i3 = i;
            while (i3 % 10 == 0) {
                i3 /= 10;
                i2--;
            }
            sb.append('.');
            for (int i4 = (z ? DurationKt.NANOS_IN_MILLIS : 1) * 100; i4 > 0; i4 /= 10) {
                byte b = (byte) ((i % (i4 * 10)) / i4);
                if (b > 0 || i % i4 > 0) {
                    sb.append((char) (b + 48));
                }
            }
        } else {
            i2 = 0;
        }
        Integer precision = (edmFacets == null || edmFacets.getPrecision() == null) ? null : edmFacets.getPrecision();
        if (precision != null) {
            if (precision.intValue() < i2) {
                throw new IllegalArgumentException();
            }
            if (i2 == 0 && precision.intValue() > 0) {
                sb.append('.');
            }
            while (i2 < precision.intValue()) {
                sb.append('0');
                i2++;
            }
        }
    }

    @Override // org.apache.olingo.odata2.core.edm.AbstractSimpleType, org.apache.olingo.odata2.api.edm.EdmSimpleType
    public String toUriLiteral(String str) throws EdmSimpleTypeException {
        return "datetime'" + str + Constants.QUOTES;
    }
}
