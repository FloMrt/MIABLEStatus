package com.piaggio.bike.utils.extension;

import java.text.DateFormat;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TimeExtension.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0001\u001a%\u0010\u0002\u001a\u0004\u0018\u00010\u0003*\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"startDay", "Ljava/util/Calendar;", "getDateText", "", "", "dateFormatStyle", "", "timeFormatStyle", "(Ljava/lang/Long;II)Ljava/lang/String;", "app_motoguzziRelease"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TimeExtensionKt {
    public static final Calendar startDay(Calendar calendar) {
        Intrinsics.checkNotNullParameter(calendar, "<this>");
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar;
    }

    public static /* synthetic */ String getDateText$default(Long l, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = -1;
        }
        return getDateText(l, i, i2);
    }

    public static final String getDateText(Long l, int i, int i2) {
        DateFormat dateTimeInstance;
        if (l == null) {
            return null;
        }
        if (i2 == -1) {
            dateTimeInstance = DateFormat.getDateInstance(i);
        } else {
            dateTimeInstance = DateFormat.getDateTimeInstance(i, i2);
        }
        return dateTimeInstance.format(l);
    }
}
