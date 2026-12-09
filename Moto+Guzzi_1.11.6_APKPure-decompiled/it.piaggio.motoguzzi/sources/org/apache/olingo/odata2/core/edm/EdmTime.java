package org.apache.olingo.odata2.core.edm;

import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.sql.Time;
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
public class EdmTime extends AbstractSimpleType {
    private static final Pattern PATTERN = Pattern.compile("PT(?:(\\p{Digit}{1,2})H)?(?:(\\p{Digit}{1,4})M)?(?:(\\p{Digit}{1,5})(?:\\.(\\p{Digit}+?)0*)?S)?");
    private static final EdmTime instance = new EdmTime();

    public static EdmTime getInstance() {
        return instance;
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmSimpleType
    public Class<?> getDefaultType() {
        return Calendar.class;
    }

    @Override // org.apache.olingo.odata2.core.edm.AbstractSimpleType
    protected <T> T internalValueOfString(String str, EdmLiteralKind edmLiteralKind, EdmFacets edmFacets, Class<T> cls) throws EdmSimpleTypeException {
        if (edmLiteralKind == EdmLiteralKind.URI && (str.length() <= 6 || !str.toLowerCase().startsWith("time'") || !str.endsWith(Constants.QUOTES))) {
            throw new EdmSimpleTypeException(EdmSimpleTypeException.LITERAL_ILLEGAL_CONTENT.addContent(str));
        }
        Matcher matcher = PATTERN.matcher(edmLiteralKind == EdmLiteralKind.URI ? str.substring(5, str.length() - 1) : str);
        if (!matcher.matches() || (matcher.group(1) == null && matcher.group(2) == null && matcher.group(3) == null)) {
            throw new EdmSimpleTypeException(EdmSimpleTypeException.LITERAL_ILLEGAL_CONTENT.addContent(str));
        }
        Calendar calendar = Calendar.getInstance();
        calendar.clear();
        int i = 0;
        calendar.set(11, matcher.group(1) == null ? 0 : Integer.parseInt(matcher.group(1)));
        calendar.set(12, matcher.group(2) == null ? 0 : Integer.parseInt(matcher.group(2)));
        calendar.set(13, matcher.group(3) == null ? 0 : Integer.parseInt(matcher.group(3)));
        if (matcher.group(4) != null) {
            String strGroup = matcher.group(4);
            if (edmFacets == null || edmFacets.getPrecision() == null || edmFacets.getPrecision().intValue() >= strGroup.length()) {
                i = Integer.parseInt(strGroup + "000000000".substring(strGroup.length()));
                if (!cls.isAssignableFrom(Timestamp.class)) {
                    if (i % DurationKt.NANOS_IN_MILLIS == 0) {
                        calendar.set(14, i / DurationKt.NANOS_IN_MILLIS);
                    } else {
                        throw new EdmSimpleTypeException(EdmSimpleTypeException.LITERAL_ILLEGAL_CONTENT.addContent(str));
                    }
                }
            } else {
                throw new EdmSimpleTypeException(EdmSimpleTypeException.LITERAL_FACETS_NOT_MATCHED.addContent(str, edmFacets));
            }
        }
        if (calendar.get(6) != 1) {
            throw new EdmSimpleTypeException(EdmSimpleTypeException.LITERAL_ILLEGAL_CONTENT.addContent(str));
        }
        if (cls.isAssignableFrom(Calendar.class)) {
            return cls.cast(calendar);
        }
        if (cls.isAssignableFrom(Long.class)) {
            return cls.cast(Long.valueOf(calendar.getTimeInMillis()));
        }
        if (cls.isAssignableFrom(Date.class)) {
            return cls.cast(calendar.getTime());
        }
        if (cls.isAssignableFrom(Time.class)) {
            return cls.cast(new Time(calendar.getTimeInMillis()));
        }
        if (cls.isAssignableFrom(Timestamp.class)) {
            Timestamp timestamp = new Timestamp(calendar.getTimeInMillis());
            timestamp.setNanos(i);
            return cls.cast(timestamp);
        }
        throw new EdmSimpleTypeException(EdmSimpleTypeException.VALUE_TYPE_NOT_SUPPORTED.addContent(cls));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.apache.olingo.odata2.core.edm.AbstractSimpleType
    protected <T> String internalValueToString(T t, EdmLiteralKind edmLiteralKind, EdmFacets edmFacets) throws EdmSimpleTypeException {
        Calendar calendar;
        int nanos;
        if (t instanceof Date) {
            calendar = Calendar.getInstance();
            calendar.clear();
            calendar.setTime((Date) t);
        } else if (t instanceof Calendar) {
            calendar = (Calendar) ((Calendar) t).clone();
        } else if (t instanceof Long) {
            calendar = Calendar.getInstance(TimeZone.getTimeZone(TimeZones.GMT_ID));
            calendar.clear();
            calendar.setTimeInMillis(((Long) t).longValue());
        } else {
            throw new EdmSimpleTypeException(EdmSimpleTypeException.VALUE_TYPE_NOT_SUPPORTED.addContent(t.getClass()));
        }
        StringBuilder sb = new StringBuilder(21);
        sb.append("PT");
        sb.append(calendar.get(11));
        sb.append('H');
        sb.append(calendar.get(12));
        sb.append('M');
        sb.append(calendar.get(13));
        if (t instanceof Timestamp) {
            nanos = ((Timestamp) t).getNanos();
        } else {
            nanos = calendar.get(14);
        }
        try {
            EdmDateTime.appendFractionalSeconds(sb, nanos, t instanceof Timestamp, edmFacets);
            sb.append('S');
            return sb.toString();
        } catch (IllegalArgumentException e) {
            throw new EdmSimpleTypeException(EdmSimpleTypeException.VALUE_FACETS_NOT_MATCHED.addContent(t, edmFacets), e);
        }
    }

    @Override // org.apache.olingo.odata2.core.edm.AbstractSimpleType, org.apache.olingo.odata2.api.edm.EdmSimpleType
    public String toUriLiteral(String str) {
        return "time'" + str + Constants.QUOTES;
    }
}
