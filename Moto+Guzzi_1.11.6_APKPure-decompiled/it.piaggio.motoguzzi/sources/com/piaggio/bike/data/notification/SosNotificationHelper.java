package com.piaggio.bike.data.notification;

import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.piaggio.bike.data.sos.model.SosNotification;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;
import timber.log.Timber;

/* JADX INFO: compiled from: SosNotificationHelper.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005J\u001e\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u0005H\u0002J\u0017\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u0005H\u0002¢\u0006\u0002\u0010\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/piaggio/bike/data/notification/SosNotificationHelper;", "", "<init>", "()V", "OPENING_TAG", "", "CLOSING_TAG", "DELIMITER", "ASSIGNMENT", "RIDER_PARAM", "LAT_PARAM", "LNG_PARAM", "TIMESTAMP_PARAM", "getSosNotification", "Lcom/piaggio/bike/data/sos/model/SosNotification;", SDKConstants.PARAM_A2U_BODY, "createTagsMap", "", "notificationLabel", "getTimeStamp", "", "timestampLabel", "(Ljava/lang/String;)Ljava/lang/Long;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SosNotificationHelper {
    private static final String ASSIGNMENT = "=";
    private static final String CLOSING_TAG = "%";
    private static final String DELIMITER = ",";
    public static final SosNotificationHelper INSTANCE = new SosNotificationHelper();
    private static final String LAT_PARAM = "LAT";
    private static final String LNG_PARAM = "LNG";
    private static final String OPENING_TAG = "%";
    private static final String RIDER_PARAM = "N";
    private static final String TIMESTAMP_PARAM = "T";

    private SosNotificationHelper() {
    }

    public final SosNotification getSosNotification(String body) {
        Double dValueOf;
        Double dValueOf2;
        String str;
        if (body != null) {
            try {
                if (body.length() > 0 && StringsKt.contains$default((CharSequence) body, (CharSequence) "%", false, 2, (Object) null) && StringsKt.contains$default((CharSequence) body, (CharSequence) "%", false, 2, (Object) null)) {
                    SosNotification.Type typeConvertFromValue = SosNotification.Type.INSTANCE.convertFromValue(body);
                    if (!Intrinsics.areEqual(typeConvertFromValue, SosNotification.Type.Fall.INSTANCE)) {
                        return new SosNotification(typeConvertFromValue, null, null, 0.0d, 0.0d, null, 62, null);
                    }
                    String strSubstringBetween = StringUtils.substringBetween(body, "%", "%");
                    Intrinsics.checkNotNullExpressionValue(strSubstringBetween, "substringBetween(...)");
                    Map<String, String> mapCreateTagsMap = createTagsMap(strSubstringBetween);
                    if (mapCreateTagsMap == null) {
                        return null;
                    }
                    String str2 = mapCreateTagsMap.get("N");
                    String str3 = mapCreateTagsMap.get(LAT_PARAM);
                    String str4 = mapCreateTagsMap.get(LNG_PARAM);
                    String str5 = mapCreateTagsMap.get("T");
                    String str6 = str2;
                    String str7 = (str6 == null || str6.length() == 0) ? null : str2;
                    String str8 = str3;
                    if (str8 == null || str8.length() == 0 || (str = str4) == null || str.length() == 0) {
                        dValueOf = null;
                        dValueOf2 = null;
                    } else {
                        dValueOf = Double.valueOf(Double.parseDouble(str3));
                        dValueOf2 = Double.valueOf(Double.parseDouble(str4));
                    }
                    String str9 = str5;
                    Long timeStamp = (str9 == null || str9.length() == 0) ? null : getTimeStamp(str5);
                    if (dValueOf != null && dValueOf2 != null) {
                        return new SosNotification(typeConvertFromValue, str7, null, dValueOf.doubleValue(), dValueOf2.doubleValue(), timeStamp != null ? new Date(timeStamp.longValue()) : null, 4, null);
                    }
                    return null;
                }
            } catch (Exception e) {
                Timber.INSTANCE.e(e);
            }
        }
        return null;
    }

    private final Map<String, String> createTagsMap(String notificationLabel) {
        List listSplit$default = StringsKt.split$default((CharSequence) notificationLabel, new String[]{DELIMITER}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it2 = listSplit$default.iterator();
        while (it2.hasNext()) {
            arrayList.add(StringsKt.trimStart((CharSequence) it2.next()).toString());
        }
        ArrayList arrayList2 = arrayList;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList2, 10)), 16));
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            List listSplit$default2 = StringsKt.split$default((CharSequence) it3.next(), new String[]{"="}, false, 0, 6, (Object) null);
            Pair pair = TuplesKt.to((String) listSplit$default2.get(0), (String) listSplit$default2.get(1));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        if (linkedHashMap.isEmpty()) {
            return null;
        }
        return linkedHashMap;
    }

    private final Long getTimeStamp(String timestampLabel) {
        try {
            Date date = new SimpleDateFormat("yyyyMMddHHmmss.ssssss", Locale.getDefault()).parse(timestampLabel);
            if (date != null) {
                return Long.valueOf(date.getTime());
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }
}
