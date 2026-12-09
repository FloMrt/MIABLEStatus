package com.piaggio.bike.connection.pmp4;

import com.gigya.android.sdk.GigyaDefinitions;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import timber.log.Timber;

/* JADX INFO: compiled from: DBCParser.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005H\u0002J\u0016\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0006\u0010\u000e\u001a\u00020\bJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0010\u001a\u00020\bH\u0002¨\u0006\u0011"}, d2 = {"Lcom/piaggio/bike/connection/pmp4/DBCParser;", "", "<init>", "()V", "parseDBC", "", "Lcom/piaggio/bike/connection/pmp4/CANMessage;", "fileContent", "", "calculateMessageSize", "", "signals", "Lcom/piaggio/bike/connection/pmp4/CANSignal;", "parseDBCFile", "filePath", "parseSignal", GigyaDefinitions.Providers.LINE, "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DBCParser {
    public final List<CANMessage> parseDBC(String fileContent) {
        Intrinsics.checkNotNullParameter(fileContent, "fileContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<String> it2 = StringsKt.lines(fileContent).iterator();
        String str = null;
        Integer intOrNull = null;
        while (it2.hasNext()) {
            String string = StringsKt.trim((CharSequence) it2.next()).toString();
            String str2 = string;
            if (str2.length() != 0 && !StringsKt.startsWith$default(string, "//", false, 2, (Object) null) && !StringsKt.startsWith$default(string, "/*", false, 2, (Object) null)) {
                if (StringsKt.startsWith$default(string, "BO_", false, 2, (Object) null)) {
                    if (str != null && intOrNull != null) {
                        arrayList.add(new CANMessage(str, intOrNull.intValue(), calculateMessageSize(arrayList2), CollectionsKt.toList(arrayList2)));
                    }
                    List listSplit$default = StringsKt.split$default((CharSequence) str2, new String[]{" "}, false, 0, 6, (Object) null);
                    if (listSplit$default.size() >= 3) {
                        str = (String) listSplit$default.get(2);
                        intOrNull = StringsKt.toIntOrNull((String) listSplit$default.get(1));
                        arrayList2.clear();
                    } else {
                        Timber.INSTANCE.w("[DBCParser] Failed to parse message line: " + string, new Object[0]);
                    }
                } else if (StringsKt.startsWith$default(string, "SG_", false, 2, (Object) null) && str != null) {
                    CANSignal signal = parseSignal(string);
                    if (signal != null) {
                        arrayList2.add(signal);
                    } else {
                        Timber.INSTANCE.w("[DBCParser] Failed to parse signal: " + string + " in message " + str, new Object[0]);
                    }
                }
            }
        }
        if (str != null && intOrNull != null) {
            arrayList.add(new CANMessage(str, intOrNull.intValue(), calculateMessageSize(arrayList2), CollectionsKt.toList(arrayList2)));
        }
        return arrayList;
    }

    private final int calculateMessageSize(List<CANSignal> signals) {
        Iterator<T> it2 = signals.iterator();
        int iCeil = 0;
        while (it2.hasNext()) {
            iCeil += (int) Math.ceil(((double) ((CANSignal) it2.next()).getLength()) / 8.0d);
        }
        return iCeil;
    }

    public final List<CANMessage> parseDBCFile(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        try {
            return parseDBC(FilesKt.readText$default(new File(filePath), null, 1, null));
        } catch (Exception e) {
            Timber.INSTANCE.e("[DBCParser] Failed to read DBC file: " + e.getMessage(), new Object[0]);
            return null;
        }
    }

    private final CANSignal parseSignal(String line) {
        String strValueOf;
        String str = (String) CollectionsKt.firstOrNull(StringsKt.split$default((CharSequence) line, new String[]{"  "}, false, 0, 6, (Object) null));
        List<String> listSplit = new Regex("[ :|@(),\\[\\]\"]+").split(StringsKt.replace$default(str == null ? line : str, "SG_", "", false, 4, (Object) null), 0);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSplit) {
            if (!StringsKt.isBlank((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        Timber.INSTANCE.d("[PMP4] Number of components: " + arrayList2.size() + " in line: " + line, new Object[0]);
        Timber.Companion companion = Timber.INSTANCE;
        StringBuilder sb = new StringBuilder("[PMP4] components: ");
        sb.append(arrayList2);
        companion.d(sb.toString(), new Object[0]);
        String str2 = (String) arrayList2.get(0);
        String str3 = (String) CollectionsKt.getOrNull(arrayList2, 1);
        Integer intOrNull = str3 != null ? StringsKt.toIntOrNull(str3) : null;
        String str4 = (String) CollectionsKt.getOrNull(arrayList2, 2);
        Integer intOrNull2 = str4 != null ? StringsKt.toIntOrNull(str4) : null;
        if (intOrNull == null || intOrNull2 == null) {
            Timber.INSTANCE.e("[PMP4] Invalid mandatory numerical components in line: " + line, new Object[0]);
            return null;
        }
        String str5 = (String) CollectionsKt.getOrNull(arrayList2, 3);
        if (str5 == null) {
            str5 = "";
        }
        String str6 = str5;
        Character chFirstOrNull = StringsKt.firstOrNull(str6);
        Integer intOrNull3 = (chFirstOrNull == null || (strValueOf = String.valueOf(chFirstOrNull.charValue())) == null) ? null : StringsKt.toIntOrNull(strValueOf);
        Character chLastOrNull = StringsKt.lastOrNull(str6);
        boolean z = chLastOrNull != null && chLastOrNull.charValue() == '-';
        if (intOrNull3 == null || !CollectionsKt.contains(CollectionsKt.listOf((Object[]) new Character[]{'+', '-'}), StringsKt.lastOrNull(str6))) {
            Timber.INSTANCE.e("[PMP4] Invalid byte order or sign in line: " + line, new Object[0]);
            return null;
        }
        String str7 = (String) CollectionsKt.getOrNull(arrayList2, 4);
        Double doubleOrNull = str7 != null ? StringsKt.toDoubleOrNull(str7) : null;
        String str8 = (String) CollectionsKt.getOrNull(arrayList2, 5);
        Double doubleOrNull2 = str8 != null ? StringsKt.toDoubleOrNull(str8) : null;
        String str9 = (String) CollectionsKt.getOrNull(arrayList2, 6);
        Double doubleOrNull3 = str9 != null ? StringsKt.toDoubleOrNull(str9) : null;
        String str10 = (String) CollectionsKt.getOrNull(arrayList2, 7);
        Double doubleOrNull4 = str10 != null ? StringsKt.toDoubleOrNull(str10) : null;
        if (doubleOrNull == null || doubleOrNull2 == null || doubleOrNull3 == null || doubleOrNull4 == null) {
            Timber.INSTANCE.e("[PMP4] Invalid numerical values in line: " + line, new Object[0]);
            return null;
        }
        String str11 = (String) CollectionsKt.getOrNull(arrayList2, 8);
        return new CANSignal(str2, intOrNull.intValue(), intOrNull2.intValue(), intOrNull3.intValue() == 1, z, doubleOrNull.doubleValue(), doubleOrNull2.doubleValue(), doubleOrNull3.doubleValue(), doubleOrNull4.doubleValue(), str11 == null ? "" : str11);
    }
}
