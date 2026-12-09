package com.appdoit.utils.device;

import android.content.Context;
import com.appdoit.utils.resources.XRResourcesUtils;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: XRLocaleUtils.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0005¨\u0006\t"}, d2 = {"Lcom/appdoit/utils/device/XRLocaleUtils;", "", "<init>", "()V", "getCountryNameFromCountryCode", "", "mContext", "Landroid/content/Context;", "countryCode", "appdoitUtils_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class XRLocaleUtils {
    public static final XRLocaleUtils INSTANCE = new XRLocaleUtils();

    private XRLocaleUtils() {
    }

    public final String getCountryNameFromCountryCode(Context mContext, String countryCode) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        if (countryCode == null) {
            return "";
        }
        XRResourcesUtils xRResourcesUtils = XRResourcesUtils.INSTANCE;
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = countryCode.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String stringResourceByName = xRResourcesUtils.getStringResourceByName(mContext, "country_" + lowerCase, "");
        if (stringResourceByName.length() > 0) {
            return stringResourceByName;
        }
        String displayCountry = new Locale("", countryCode).getDisplayCountry();
        Intrinsics.checkNotNullExpressionValue(displayCountry, "getDisplayCountry(...)");
        return displayCountry;
    }
}
