package com.piaggio.bike.utils.extension;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.gigya.android.sdk.GigyaDefinitions;
import java.text.NumberFormat;
import java.util.Currency;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.CharsKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;
import org.apache.olingo.odata2.api.edm.Edm;

/* JADX INFO: compiled from: StringExtension.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a,\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005\u001a,\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005\u001aD\u0010\n\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\r\u0018\u00010\u000f\u001a\u0014\u0010\u0011\u001a\u00020\u0012*\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0015\u001a\u0014\u0010\u0011\u001a\u00020\u0012*\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0012\u001a\u0012\u0010\u0017\u001a\u00020\u0005*\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0012\u001a\u0012\u0010\u0019\u001a\u00020\u0005*\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0012\u001a\n\u0010\u001a\u001a\u00020\u001b*\u00020\u0012\u001a\n\u0010\u001c\u001a\u00020\u0012*\u00020\u0012¨\u0006\u001d"}, d2 = {"setFontSizeSpan", "Landroid/text/SpannableStringBuilder;", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "fontSize", "", "start", "end", "setColorSpan", TypedValues.Custom.S_COLOR, "setClickableSpan", "onClickListener", "Lkotlin/Function0;", "", "updateDrawStateBlock", "Lkotlin/Function1;", "Landroid/text/TextPaint;", "toCurrency", "", "", GigyaDefinitions.AccountProfileExtraFields.LOCALE, "Ljava/util/Locale;", "currencyCode", "compareVersions", "other", "compareMajorVersions", "isValidVersion", "", "apiSafeString", "app_motoguzziRelease"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class StringExtensionKt {
    public static final SpannableStringBuilder setFontSizeSpan(SpannableStringBuilder spannableStringBuilder, Context context, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(spannableStringBuilder, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(MathKt.roundToInt(context.getResources().getDimension(i))), i2, i3, 33);
        return spannableStringBuilder;
    }

    public static final SpannableStringBuilder setColorSpan(SpannableStringBuilder spannableStringBuilder, Context context, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(spannableStringBuilder, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        spannableStringBuilder.setSpan(new ForegroundColorSpan(context.getColor(i)), i2, i3, 33);
        return spannableStringBuilder;
    }

    public static /* synthetic */ SpannableStringBuilder setClickableSpan$default(SpannableStringBuilder spannableStringBuilder, int i, int i2, Function0 function0, Function1 function1, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            function0 = null;
        }
        if ((i3 & 8) != 0) {
            function1 = null;
        }
        return setClickableSpan(spannableStringBuilder, i, i2, function0, function1);
    }

    public static final SpannableStringBuilder setClickableSpan(SpannableStringBuilder spannableStringBuilder, int i, int i2, final Function0<Unit> function0, final Function1<? super TextPaint, Unit> function1) {
        Intrinsics.checkNotNullParameter(spannableStringBuilder, "<this>");
        spannableStringBuilder.setSpan(new ClickableSpan() { // from class: com.piaggio.bike.utils.extension.StringExtensionKt.setClickableSpan.1
            @Override // android.text.style.ClickableSpan
            public void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                Function0<Unit> function2 = function0;
                if (function2 != null) {
                    function2.invoke();
                }
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                super.updateDrawState(ds);
                Function1<TextPaint, Unit> function2 = function1;
                if (function2 != null) {
                    function2.invoke(ds);
                }
            }
        }, i, i2, 33);
        return spannableStringBuilder;
    }

    public static /* synthetic */ String toCurrency$default(double d, Locale locale, int i, Object obj) {
        if ((i & 1) != 0) {
            locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        }
        return toCurrency(d, locale);
    }

    public static final String toCurrency(double d, Locale locale) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        String str = NumberFormat.getCurrencyInstance(locale).format(d);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static final String toCurrency(double d, String str) {
        String str2 = str;
        if (str2 == null || str2.length() == 0) {
            return toCurrency$default(d, null, 1, null);
        }
        NumberFormat currencyInstance = NumberFormat.getCurrencyInstance(Locale.getDefault());
        currencyInstance.setCurrency(Currency.getInstance(str));
        String str3 = currencyInstance.format(d);
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        return str3;
    }

    public static final int compareVersions(String str, String other) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        if (!isValidVersion(str) || !isValidVersion(other)) {
            throw new IllegalArgumentException("Invalid version format");
        }
        List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{Edm.DELIMITER}, false, 0, 6, (Object) null);
        List listSplit$default2 = StringsKt.split$default((CharSequence) other, new String[]{Edm.DELIMITER}, false, 0, 6, (Object) null);
        int iMax = Math.max(listSplit$default.size(), listSplit$default2.size());
        for (int i = 0; i < iMax; i++) {
            int i2 = Integer.parseInt((String) listSplit$default.get(i));
            int i3 = Integer.parseInt((String) listSplit$default2.get(i));
            if (i2 < i3) {
                return -1;
            }
            if (i2 > i3) {
                return 1;
            }
        }
        return 0;
    }

    public static final int compareMajorVersions(String str, String other) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        if (!isValidVersion(str) || !isValidVersion(other)) {
            throw new IllegalArgumentException("Invalid version format");
        }
        return Intrinsics.compare(Integer.parseInt((String) CollectionsKt.first(StringsKt.split$default((CharSequence) str, new String[]{Edm.DELIMITER}, false, 0, 6, (Object) null))), Integer.parseInt((String) CollectionsKt.first(StringsKt.split$default((CharSequence) other, new String[]{Edm.DELIMITER}, false, 0, 6, (Object) null))));
    }

    public static final boolean isValidVersion(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return new Regex("^\\d+\\.\\d+\\.\\d+$").matches(str);
    }

    public static final String apiSafeString(String str) {
        String strValueOf;
        Intrinsics.checkNotNullParameter(str, "<this>");
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (lowerCase.length() <= 0) {
            return lowerCase;
        }
        StringBuilder sb = new StringBuilder();
        char cCharAt = lowerCase.charAt(0);
        if (Character.isLowerCase(cCharAt)) {
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            strValueOf = CharsKt.titlecase(cCharAt, locale);
        } else {
            strValueOf = String.valueOf(cCharAt);
        }
        sb.append((Object) strValueOf);
        String strSubstring = lowerCase.substring(1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        sb.append(strSubstring);
        return sb.toString();
    }
}
