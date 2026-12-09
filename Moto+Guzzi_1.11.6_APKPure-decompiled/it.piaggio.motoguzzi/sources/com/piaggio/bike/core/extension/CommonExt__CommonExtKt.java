package com.piaggio.bike.core.extension;

import android.content.res.Resources;
import java.text.Normalizer;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CommonExt.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\b\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0001\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0004*\u00020\u0004¨\u0006\u0005"}, d2 = {"toDp", "", "", "deAccent", "", "app_motoguzziRelease"}, k = 5, mv = {2, 3, 0}, xi = 48, xs = "com/piaggio/bike/core/extension/CommonExt")
final /* synthetic */ class CommonExt__CommonExtKt {
    public static final int toDp(int i) {
        return MathKt.roundToInt(i * Resources.getSystem().getDisplayMetrics().density);
    }

    public static final int toDp(float f) {
        return MathKt.roundToInt(f * Resources.getSystem().getDisplayMetrics().density);
    }

    public static final String deAccent(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            String strNormalize = Normalizer.normalize(str, Normalizer.Form.NFD);
            Intrinsics.checkNotNullExpressionValue(strNormalize, "normalize(...)");
            String strReplaceAll = Pattern.compile("\\p{InCombiningDiacriticalMarks}+").matcher(strNormalize).replaceAll("");
            Intrinsics.checkNotNullExpressionValue(strReplaceAll, "replaceAll(...)");
            return StringsKt.replace$default(StringsKt.replace$default(strReplaceAll, "đ", "d", false, 4, (Object) null), "Đ", "D", false, 4, (Object) null);
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }
}
