package com.appdoit.utils.string;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: XRString.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\u001a\n\u0010\u0002\u001a\u00020\u0003*\u00020\u0001\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0004"}, d2 = {"HEX_CHARS", "", "hexStringToByteArray", "", "appdoitUtils_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class XRStringKt {
    public static final String HEX_CHARS = "0123456789abcdef";

    public static final byte[] hexStringToByteArray(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        byte[] bArr = new byte[str.length() / 2];
        IntProgression intProgressionStep = RangesKt.step(RangesKt.until(0, str.length()), 2);
        int first = intProgressionStep.getFirst();
        int last = intProgressionStep.getLast();
        int step = intProgressionStep.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (true) {
                bArr[first >> 1] = (byte) (StringsKt.indexOf$default((CharSequence) HEX_CHARS, Character.toLowerCase(str.charAt(first + 1)), 0, false, 6, (Object) null) | (StringsKt.indexOf$default((CharSequence) HEX_CHARS, Character.toLowerCase(str.charAt(first)), 0, false, 6, (Object) null) << 4));
                if (first == last) {
                    break;
                }
                first += step;
            }
        }
        return bArr;
    }
}
