package com.appdoit.utils.string;

import android.util.Patterns;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: StringExtensions.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\f\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u0002\u001a\f\u0010\u0003\u001a\u00020\u0001*\u0004\u0018\u00010\u0002\u001a\f\u0010\u0004\u001a\u00020\u0001*\u0004\u0018\u00010\u0002¨\u0006\u0005"}, d2 = {"isEmailValid", "", "", "isPhoneNumberValid", "isFullNameValid", "appdoitUtils_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class StringExtensionsKt {
    public static final boolean isEmailValid(String str) {
        String str2 = str;
        return str2 != null && str2.length() != 0 && Patterns.EMAIL_ADDRESS.matcher(str2).matches() && Intrinsics.areEqual(str, StringsKt.trim((CharSequence) str2).toString());
    }

    public static final boolean isPhoneNumberValid(String str) {
        int length;
        String str2 = str;
        return str2 != null && str2.length() != 0 && 3 <= (length = str.length()) && length < 24 && Intrinsics.areEqual(str, StringsKt.trim((CharSequence) str2).toString());
    }

    public static final boolean isFullNameValid(String str) {
        String str2 = str;
        return (str2 == null || str2.length() == 0 || !Intrinsics.areEqual(str, StringsKt.trim((CharSequence) str2).toString())) ? false : true;
    }
}
