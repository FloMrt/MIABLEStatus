package com.piaggio.bike.utils.extension;

import androidx.exifinterface.media.ExifInterface;
import java.math.BigDecimal;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: NumberExtension.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0001\u001a\u0012\u0010\u0002\u001a\u00020\u0003*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005\u001a\n\u0010\u0006\u001a\u00020\u0007*\u00020\u0001\u001a\n\u0010\u0000\u001a\u00020\b*\u00020\b\u001a\u0012\u0010\u0002\u001a\u00020\u0003*\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0005\u001a\n\u0010\u0006\u001a\u00020\u0007*\u00020\b¨\u0006\t"}, d2 = {"convertCloseZeroNumber", "", "format", "", "digits", "", "isNegativeNumberTooLong", "", "Ljava/math/BigDecimal;", "app_motoguzziRelease"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class NumberExtensionKt {
    public static final double convertCloseZeroNumber(double d) {
        if ((d <= -0.1d || d >= 0.0d) && !isNegativeNumberTooLong(d)) {
            return d;
        }
        return 0.0d;
    }

    public static final String format(double d, int i) {
        String str = String.format("%." + i + "f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static final boolean isNegativeNumberTooLong(double d) {
        return d < 0.0d && StringsKt.contains$default((CharSequence) String.valueOf(d), (CharSequence) ExifInterface.LONGITUDE_EAST, false, 2, (Object) null);
    }

    public static final BigDecimal convertCloseZeroNumber(BigDecimal bigDecimal) {
        Intrinsics.checkNotNullParameter(bigDecimal, "<this>");
        if (bigDecimal.compareTo(new BigDecimal(String.valueOf(-0.1d))) > 0 && bigDecimal.compareTo(BigDecimal.ZERO) < 0) {
            BigDecimal ZERO = BigDecimal.ZERO;
            Intrinsics.checkNotNullExpressionValue(ZERO, "ZERO");
            return ZERO;
        }
        if (!isNegativeNumberTooLong(bigDecimal)) {
            return bigDecimal;
        }
        BigDecimal ZERO2 = BigDecimal.ZERO;
        Intrinsics.checkNotNullExpressionValue(ZERO2, "ZERO");
        return ZERO2;
    }

    public static final String format(BigDecimal bigDecimal, int i) {
        Intrinsics.checkNotNullParameter(bigDecimal, "<this>");
        String str = String.format("%." + i + "f", Arrays.copyOf(new Object[]{bigDecimal}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static final boolean isNegativeNumberTooLong(BigDecimal bigDecimal) {
        Intrinsics.checkNotNullParameter(bigDecimal, "<this>");
        if (bigDecimal.compareTo(BigDecimal.ZERO) < 0) {
            String string = bigDecimal.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            if (StringsKt.contains$default((CharSequence) string, (CharSequence) ExifInterface.LONGITUDE_EAST, false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }
}
