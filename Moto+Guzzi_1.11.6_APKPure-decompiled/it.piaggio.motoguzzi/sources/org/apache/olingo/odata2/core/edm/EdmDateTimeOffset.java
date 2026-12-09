package org.apache.olingo.odata2.core.edm;

import com.facebook.internal.security.CertificateUtil;
import com.google.android.material.timepicker.TimeModel;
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
import org.joda.time.DateTimeConstants;

/* JADX INFO: loaded from: classes5.dex */
public class EdmDateTimeOffset extends AbstractSimpleType {
    private static final Pattern PATTERN = Pattern.compile("\\p{Digit}{1,4}-\\p{Digit}{1,2}-\\p{Digit}{1,2}T\\p{Digit}{1,2}:\\p{Digit}{1,2}(?::\\p{Digit}{1,2}(?:\\.\\p{Digit}{1,7})?)?(Z|([-+]\\p{Digit}{1,2}:\\p{Digit}{2}))?");
    private static final Pattern JSON_PATTERN = Pattern.compile("/Date\\((-?\\p{Digit}+)(?:(\\+|-)(\\p{Digit}{1,4}))?\\)/");
    private static final EdmDateTimeOffset instance = new EdmDateTimeOffset();

    public static EdmDateTimeOffset getInstance() {
        return instance;
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmSimpleType
    public Class<?> getDefaultType() {
        return Calendar.class;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e7  */
    @Override // org.apache.olingo.odata2.core.edm.AbstractSimpleType
    protected <T> T internalValueOfString(String str, EdmLiteralKind edmLiteralKind, EdmFacets edmFacets, Class<T> cls) throws EdmSimpleTypeException {
        long time;
        Calendar calendar;
        String str2;
        if (edmLiteralKind == EdmLiteralKind.URI) {
            if (str.length() > 16 && str.toLowerCase().startsWith("datetimeoffset'") && str.endsWith(Constants.QUOTES)) {
                return (T) internalValueOfString(str.substring(15, str.length() - 1), EdmLiteralKind.DEFAULT, edmFacets, cls);
            }
            throw new EdmSimpleTypeException(EdmSimpleTypeException.LITERAL_ILLEGAL_CONTENT.addContent(str));
        }
        String strGroup = null;
        if (edmLiteralKind == EdmLiteralKind.JSON) {
            Matcher matcher = JSON_PATTERN.matcher(str);
            if (matcher.matches()) {
                try {
                    time = Long.parseLong(matcher.group(1));
                    if (matcher.group(2) == null) {
                        str2 = TimeZones.GMT_ID;
                    } else {
                        int i = Integer.parseInt(matcher.group(3));
                        if (i >= 1440) {
                            throw new EdmSimpleTypeException(EdmSimpleTypeException.LITERAL_ILLEGAL_CONTENT.addContent(str));
                        }
                        if (i != 0) {
                            str2 = TimeZones.GMT_ID + matcher.group(2) + String.valueOf(i / 60) + CertificateUtil.DELIMITER + String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(i % 60));
                            time -= (long) ((("+".equals(matcher.group(2)) ? 1 : -1) * i) * DateTimeConstants.MILLIS_PER_MINUTE);
                        } else {
                            str2 = TimeZones.GMT_ID;
                        }
                    }
                    calendar = Calendar.getInstance(TimeZone.getTimeZone(str2));
                } catch (NumberFormatException e) {
                    throw new EdmSimpleTypeException(EdmSimpleTypeException.LITERAL_ILLEGAL_CONTENT.addContent(str), e);
                }
            } else {
                time = 0;
                calendar = null;
            }
        } else {
            time = 0;
            calendar = null;
        }
        int nanos = 0;
        if (calendar == null) {
            Matcher matcher2 = PATTERN.matcher(str);
            if (!matcher2.matches()) {
                throw new EdmSimpleTypeException(EdmSimpleTypeException.LITERAL_ILLEGAL_CONTENT.addContent(str));
            }
            if (matcher2.group(1) != null && matcher2.group(2) != null && !matcher2.group(2).matches("[-+]0+:0+")) {
                strGroup = matcher2.group(2);
            }
            Calendar calendar2 = Calendar.getInstance(TimeZone.getTimeZone(TimeZones.GMT_ID + strGroup));
            if (calendar2.get(15) == 0 && strGroup != null) {
                throw new EdmSimpleTypeException(EdmSimpleTypeException.LITERAL_ILLEGAL_CONTENT.addContent(str));
            }
            calendar2.clear();
            Timestamp timestamp = (Timestamp) EdmDateTime.getInstance().internalValueOfString(str.substring(0, matcher2.group(1) == null ? str.length() : matcher2.start(1)), EdmLiteralKind.DEFAULT, edmFacets, Timestamp.class);
            time = timestamp.getTime() - ((long) calendar2.get(15));
            nanos = timestamp.getNanos();
            if (nanos % DurationKt.NANOS_IN_MILLIS != 0 && !cls.isAssignableFrom(Timestamp.class)) {
                throw new EdmSimpleTypeException(EdmSimpleTypeException.LITERAL_ILLEGAL_CONTENT.addContent(str));
            }
            calendar = calendar2;
        }
        if (cls.isAssignableFrom(Calendar.class)) {
            calendar.clear();
            calendar.setTimeInMillis(time);
            return cls.cast(calendar);
        }
        if (cls.isAssignableFrom(Long.class)) {
            return cls.cast(Long.valueOf(time));
        }
        if (cls.isAssignableFrom(Date.class)) {
            return cls.cast(new Date(time));
        }
        if (cls.isAssignableFrom(Timestamp.class)) {
            Timestamp timestamp2 = new Timestamp(time);
            timestamp2.setNanos(nanos);
            return cls.cast(timestamp2);
        }
        throw new EdmSimpleTypeException(EdmSimpleTypeException.VALUE_TYPE_NOT_SUPPORTED.addContent(cls));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.apache.olingo.odata2.core.edm.AbstractSimpleType
    protected <T> String internalValueToString(T t, EdmLiteralKind edmLiteralKind, EdmFacets edmFacets) throws EdmSimpleTypeException {
        Long lValueOf;
        int i;
        Object obj;
        if (t instanceof Date) {
            Date date = (Date) t;
            lValueOf = Long.valueOf(date.getTime());
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            i = calendar.get(15) + calendar.get(16);
        } else if (t instanceof Calendar) {
            Calendar calendar2 = (Calendar) ((Calendar) t).clone();
            lValueOf = Long.valueOf(calendar2.getTimeInMillis());
            i = calendar2.get(16) + calendar2.get(15);
        } else if (t instanceof Long) {
            lValueOf = (Long) t;
            i = 0;
        } else {
            throw new EdmSimpleTypeException(EdmSimpleTypeException.VALUE_TYPE_NOT_SUPPORTED.addContent(t.getClass()));
        }
        Long lValueOf2 = Long.valueOf(lValueOf.longValue() + ((long) i));
        int i2 = (i / 60) / 1000;
        if (edmLiteralKind == EdmLiteralKind.JSON) {
            if ((t instanceof Timestamp) && ((Timestamp) t).getNanos() % DurationKt.NANOS_IN_MILLIS != 0) {
                throw new EdmSimpleTypeException(EdmSimpleTypeException.VALUE_ILLEGAL_CONTENT.addContent(t));
            }
            StringBuilder sb = new StringBuilder("/Date(");
            sb.append(lValueOf2);
            sb.append(i == 0 ? "" : String.format("%+05d", Integer.valueOf(i2)));
            sb.append(")/");
            return sb.toString();
        }
        EdmDateTime edmDateTime = EdmDateTime.getInstance();
        if (!(t instanceof Timestamp)) {
            obj = t;
            obj = (T) lValueOf2;
        }
        obj = t;
        return edmDateTime.valueToString(obj, EdmLiteralKind.DEFAULT, edmFacets) + (i == 0 ? "Z" : String.format("%+03d:%02d", Integer.valueOf(i2 / 60), Integer.valueOf(Math.abs(i2 % 60))));
    }

    @Override // org.apache.olingo.odata2.core.edm.AbstractSimpleType, org.apache.olingo.odata2.api.edm.EdmSimpleType
    public String toUriLiteral(String str) throws EdmSimpleTypeException {
        return "datetimeoffset'" + str + Constants.QUOTES;
    }
}
