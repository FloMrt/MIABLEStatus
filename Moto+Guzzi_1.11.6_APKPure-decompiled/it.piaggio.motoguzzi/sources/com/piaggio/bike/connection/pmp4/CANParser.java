package com.piaggio.bike.connection.pmp4;

import android.content.Context;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.onesignal.session.internal.influence.impl.InfluenceConstants;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;
import org.apache.olingo.odata2.api.edm.Edm;
import timber.log.Timber;

/* JADX INFO: compiled from: CanParser.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0006J\u0014\u0010\u000e\u001a\u00020\f2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u000fJ\u0006\u0010\u0010\u001a\u00020\fJ\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u0018\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u0006H\u0002J\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001b\u001a\u00020\u0014H\u0002J*\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\b2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u001d0 J\u0012\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010#\u001a\u00020!H\u0002J\"\u0010$\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00170%0\u000f2\u0006\u0010\u001e\u001a\u00020\u0014H\u0002J\u001a\u0010&\u001a\u0004\u0018\u00010!2\u0006\u0010\u001e\u001a\u00020\u00142\b\b\u0002\u0010'\u001a\u00020!J,\u0010(\u001a\u0004\u0018\u00010!2\u0018\u0010)\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00170%0\u000f2\u0006\u0010'\u001a\u00020!H\u0002J\u000e\u0010*\u001a\u00020\b2\u0006\u0010+\u001a\u00020\u0014J\u000e\u0010\u001f\u001a\u00020\u001d2\u0006\u0010,\u001a\u00020!J\u000e\u0010-\u001a\u00020\f2\u0006\u0010.\u001a\u00020/R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u00060"}, d2 = {"Lcom/piaggio/bike/connection/pmp4/CANParser;", "", "<init>", "()V", "messages", "", "Lcom/piaggio/bike/connection/pmp4/CANMessage;", "messagesTotalSize", "", "getMessagesTotalSize", "()I", "addMessage", "", "message", "registerMessages", "", "resetMessages", "parse", "Lcom/piaggio/bike/connection/pmp4/PMP4Data;", "data", "", "extractSignalValues", "extractSignalValue", "", "signal", "Lcom/piaggio/bike/connection/pmp4/CANSignal;", "extractDTDataFrom", "mf4Data", "convertMF4ToCSV", "", "fileContent", "saveCSV", "Lkotlin/Function1;", "", "findSignalUnit", "signalName", "readMF4File", "", "convertMF4ToVBO", "fileName", "generateVBOFile", "pmp4DataArray", "calculateTimestamp", "timestampBytes", "content", "readMF4", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CANParser {
    private final List<CANMessage> messages = new ArrayList();

    public final int getMessagesTotalSize() {
        Iterator<T> it2 = this.messages.iterator();
        int size = 0;
        while (it2.hasNext()) {
            size += ((CANMessage) it2.next()).getSize();
        }
        return size;
    }

    public final void addMessage(CANMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.messages.add(message);
    }

    public final void registerMessages(List<CANMessage> messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        this.messages.clear();
        this.messages.addAll(messages);
    }

    public final void resetMessages() {
        this.messages.clear();
    }

    public final PMP4Data parse(byte[] data) {
        List<Byte> listTake;
        Intrinsics.checkNotNullParameter(data, "data");
        PMP4Data pMP4Data = new PMP4Data();
        List<Byte> list = ArraysKt.toList(data);
        for (CANMessage cANMessage : this.messages) {
            int size = cANMessage.getSize();
            if (list.size() < size) {
                Timber.INSTANCE.w("Not enough data for message: " + cANMessage.getName() + ". Returning all-zero bytes.", new Object[0]);
                listTake = list;
            } else {
                listTake = CollectionsKt.take(list, size);
            }
            list = CollectionsKt.drop(list, size);
            for (Map.Entry<String, Double> entry : extractSignalValues(CollectionsKt.toByteArray(listTake), cANMessage).entrySet()) {
                String key = entry.getKey();
                double dDoubleValue = entry.getValue().doubleValue();
                if (pMP4Data.containsKey((Object) key)) {
                    Timber.INSTANCE.w("Duplicate key found during merge. Existing value: " + pMP4Data.get((Object) key) + ", New value: " + dDoubleValue, new Object[0]);
                }
                pMP4Data.put(key, Double.valueOf(dDoubleValue));
            }
        }
        return pMP4Data;
    }

    private final PMP4Data extractSignalValues(byte[] data, CANMessage message) {
        PMP4Data pMP4Data = new PMP4Data();
        int byteSize = 0;
        for (CANSignal cANSignal : message.getSignals()) {
            byte[] bArrCopyOfRange = ArraysKt.copyOfRange(data, byteSize, cANSignal.getByteSize() + byteSize);
            byteSize += cANSignal.getByteSize();
            pMP4Data.put(cANSignal.getName(), Double.valueOf(extractSignalValue(bArrCopyOfRange, cANSignal)));
        }
        return pMP4Data;
    }

    private final double extractSignalValue(byte[] data, CANSignal signal) {
        int length;
        if (data.length != signal.getByteSize()) {
            Timber.INSTANCE.e("Data size (" + data.length + ") does not match expected size (" + signal.getByteSize() + ") for signal: " + signal.getName(), new Object[0]);
            return 0.0d;
        }
        if (signal.getByteSize() == 1) {
            length = data[0] & 255;
        } else {
            List<Byte> listReversed = ArraysKt.reversed(data);
            int size = listReversed.size();
            int iByteValue = 0;
            for (int i = 0; i < size; i++) {
                iByteValue = (iByteValue << 8) | (listReversed.get(i).byteValue() & 255);
            }
            length = iByteValue;
        }
        if (signal.isSigned() && ((1 << (signal.getLength() - 1)) & length) != 0) {
            length -= 1 << signal.getLength();
        }
        return (((double) length) * signal.getFactor()) + signal.getOffset();
    }

    private final byte[] extractDTDataFrom(byte[] mf4Data) {
        int iIndexOf = PMP4Utils.INSTANCE.indexOf(mf4Data, new byte[]{35, 35, 68, 84});
        if (iIndexOf == -1) {
            Timber.INSTANCE.d("[PMP4] Tag ##DT not found in the file.", new Object[0]);
            return null;
        }
        int i = iIndexOf + 24;
        if (i >= mf4Data.length) {
            Timber.INSTANCE.d("[PMP4] No data available after skipping the first 20 bytes after the tag.", new Object[0]);
            return null;
        }
        return ArraysKt.copyOfRange(mf4Data, i, mf4Data.length);
    }

    public final boolean convertMF4ToCSV(byte[] fileContent, int messagesTotalSize, Function1<? super String, Boolean> saveCSV) {
        String strValueOf;
        Intrinsics.checkNotNullParameter(fileContent, "fileContent");
        Intrinsics.checkNotNullParameter(saveCSV, "saveCSV");
        byte[] bArrExtractDTDataFrom = extractDTDataFrom(fileContent);
        if (bArrExtractDTDataFrom == null) {
            Timber.INSTANCE.e("[PMP4] No DT data found in MF4 file.", new Object[0]);
            return false;
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(ArraysKt.take(bArrExtractDTDataFrom, 50), ", ", null, null, 0, null, new Function1() { // from class: com.piaggio.bike.connection.pmp4.CANParser$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CANParser.convertMF4ToCSV$lambda$1(((Byte) obj).byteValue());
            }
        }, 30, null);
        Timber.INSTANCE.d("[PMP4] Read DT data (first 50 bytes): [" + strJoinToString$default + "]", new Object[0]);
        Timber.INSTANCE.d("[PMP4] DT data total size: " + bArrExtractDTDataFrom.length + ". Messages total size is " + messagesTotalSize, new Object[0]);
        int i = messagesTotalSize + 4;
        List<Byte> list = ArraysKt.toList(bArrExtractDTDataFrom);
        List listMutableListOf = CollectionsKt.mutableListOf("timestamp");
        ArrayList arrayList = new ArrayList();
        while (list.size() >= i) {
            List<Byte> list2 = list;
            byte[] byteArray = CollectionsKt.toByteArray(CollectionsKt.take(list2, i));
            list = CollectionsKt.drop(list2, i);
            int iCalculateTimestamp = calculateTimestamp(CollectionsKt.toByteArray(ArraysKt.take(byteArray, 4)));
            PMP4Data pMP4Data = parse(CollectionsKt.toByteArray(ArraysKt.drop(byteArray, 4)));
            if (listMutableListOf.size() == 1) {
                listMutableListOf.addAll(CollectionsKt.sorted(pMP4Data.keySet()));
            }
            List listMutableListOf2 = CollectionsKt.mutableListOf(String.valueOf(iCalculateTimestamp));
            Iterator it2 = CollectionsKt.drop(listMutableListOf, 1).iterator();
            while (it2.hasNext()) {
                Double d = (Double) pMP4Data.get(it2.next());
                if (d == null || (strValueOf = String.valueOf(d.doubleValue())) == null) {
                    strValueOf = "";
                }
                listMutableListOf2.add(strValueOf);
            }
            arrayList.add(listMutableListOf2);
        }
        if (!list.isEmpty()) {
            Timber.INSTANCE.w("[PMP4] Incomplete data remains after processing. Remaining bytes: " + list.size(), new Object[0]);
        }
        return saveCSV.invoke(CollectionsKt.joinToString$default(listMutableListOf, ",", null, null, 0, null, null, 62, null) + "\n" + CollectionsKt.joinToString$default(arrayList, "\n", null, null, 0, null, new Function1() { // from class: com.piaggio.bike.connection.pmp4.CANParser$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CANParser.convertMF4ToCSV$lambda$3((List) obj);
            }
        }, 30, null)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence convertMF4ToCSV$lambda$1(byte b) {
        String str = String.format("0x%02X", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence convertMF4ToCSV$lambda$3(List it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return CollectionsKt.joinToString$default(it2, ",", null, null, 0, null, null, 62, null);
    }

    private final String findSignalUnit(String signalName) {
        CANSignal cANSignal;
        Iterator<CANMessage> it2 = this.messages.iterator();
        do {
            Object obj = null;
            if (!it2.hasNext()) {
                return null;
            }
            for (Object obj2 : it2.next().getSignals()) {
                if (Intrinsics.areEqual(((CANSignal) obj2).getName(), signalName)) {
                    obj = obj2;
                    break;
                }
            }
            cANSignal = (CANSignal) obj;
        } while (cANSignal == null);
        return cANSignal.getUnit();
    }

    private final List<Map<String, Double>> readMF4File(byte[] fileContent) {
        byte[] bArrExtractDTDataFrom = extractDTDataFrom(fileContent);
        if (bArrExtractDTDataFrom == null) {
            Timber.INSTANCE.e("[PMP4] No DT data found in MF4 file.", new Object[0]);
            return CollectionsKt.emptyList();
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(ArraysKt.take(bArrExtractDTDataFrom, 50), ", ", null, null, 0, null, new Function1() { // from class: com.piaggio.bike.connection.pmp4.CANParser$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CANParser.readMF4File$lambda$1(((Byte) obj).byteValue());
            }
        }, 30, null);
        Timber.INSTANCE.d("[PMP4] Read DT data (first 50 bytes): [" + strJoinToString$default + "]", new Object[0]);
        Timber.INSTANCE.d("[PMP4] DT data total size: " + bArrExtractDTDataFrom.length + ". Messages total size is " + getMessagesTotalSize(), new Object[0]);
        int messagesTotalSize = getMessagesTotalSize() + 4;
        List<Byte> list = ArraysKt.toList(bArrExtractDTDataFrom);
        ArrayList arrayList = new ArrayList();
        while (list.size() >= messagesTotalSize) {
            List<Byte> list2 = list;
            byte[] byteArray = CollectionsKt.toByteArray(CollectionsKt.take(list2, messagesTotalSize));
            list = CollectionsKt.drop(list2, messagesTotalSize);
            int iCalculateTimestamp = calculateTimestamp(CollectionsKt.toByteArray(ArraysKt.take(byteArray, 4)));
            Map mutableMap = MapsKt.toMutableMap(parse(CollectionsKt.toByteArray(ArraysKt.drop(byteArray, 4))));
            mutableMap.put("timestamp", Double.valueOf(iCalculateTimestamp));
            arrayList.add(mutableMap);
        }
        if (!list.isEmpty()) {
            Timber.INSTANCE.w("[PMP4] Incomplete data remains after processing. Remaining bytes: " + list.size(), new Object[0]);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence readMF4File$lambda$1(byte b) {
        String str = String.format("0x%02X", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static /* synthetic */ String convertMF4ToVBO$default(CANParser cANParser, byte[] bArr, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "test_mf4";
        }
        return cANParser.convertMF4ToVBO(bArr, str);
    }

    public final String convertMF4ToVBO(byte[] fileContent, String fileName) {
        Intrinsics.checkNotNullParameter(fileContent, "fileContent");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        List<Map<String, Double>> mF4File = readMF4File(fileContent);
        if (mF4File.isEmpty()) {
            Timber.INSTANCE.e("[PMP4] No data read from " + fileName + " MF4 file.", new Object[0]);
            return null;
        }
        return generateVBOFile(mF4File, fileName);
    }

    /* JADX WARN: Code duplicated, block: B:111:0x015b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x0158  */
    private final String generateVBOFile(List<? extends Map<String, Double>> pmp4DataArray, String fileName) {
        String str;
        String str2 = null;
        if (pmp4DataArray.isEmpty()) {
            Timber.INSTANCE.e("PMP4 Error: PMP4Data array is empty.", new Object[0]);
            return null;
        }
        Timber.INSTANCE.d("PMP4: generate vbo file from " + fileName, new Object[0]);
        Map map = (Map) CollectionsKt.first((List) pmp4DataArray);
        Map map2 = (Map) CollectionsKt.last((List) pmp4DataArray);
        List listListOf = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("satellites", "GPS_Fix"), TuplesKt.to(InfluenceConstants.TIME, "timestamp"), TuplesKt.to("latitude", "GPS_Latitude"), TuplesKt.to("longitude", "GPS_Longitude"), TuplesKt.to("velocity kmh", "ECU_VehicleSpeed"), TuplesKt.to("heading", "GPS_Heading"), TuplesKt.to(ViewHierarchyConstants.DIMENSION_HEIGHT_KEY, "GPS_Altitude")});
        Iterator it2 = listListOf.iterator();
        while (it2.hasNext()) {
            String str3 = (String) ((Pair) it2.next()).component2();
            if (!map.containsKey(str3)) {
                Timber.INSTANCE.e("PMP4 Error: Missing required field in PMP4Data: " + str3 + Edm.DELIMITER, new Object[0]);
                return null;
            }
        }
        try {
            String strExtractTimestamp = PMP4Utils.INSTANCE.extractTimestamp(fileName);
            if (strExtractTimestamp == null) {
                throw new Exception();
            }
            String fileTimestampToDisplay = PMP4Utils.INSTANCE.formatFileTimestampToDisplay(strExtractTimestamp);
            if (fileTimestampToDisplay == null) {
                fileTimestampToDisplay = "Unknown Date";
            }
            str = "File created on " + fileTimestampToDisplay + "\n\n";
            String str4 = str;
            Set setKeySet = map.keySet();
            ArrayList arrayList = new ArrayList();
            for (Object obj : setKeySet) {
                String str5 = str2;
                String str6 = (String) obj;
                List list = listListOf;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it3 = list.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            if (Intrinsics.areEqual(((Pair) it3.next()).getSecond(), str6)) {
                            }
                        } else if (!StringsKt.contains((CharSequence) str6, (CharSequence) "button", true)) {
                            arrayList.add(obj);
                        }
                    }
                } else if (!StringsKt.contains((CharSequence) str6, (CharSequence) "button", true)) {
                    arrayList.add(obj);
                }
                str2 = str5;
            }
            String str7 = str2;
            List listSorted = CollectionsKt.sorted(arrayList);
            List list2 = listListOf;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it4 = list2.iterator();
            while (it4.hasNext()) {
                arrayList2.add((String) ((Pair) it4.next()).getSecond());
            }
            List<String> list3 = listSorted;
            List listPlus = CollectionsKt.plus((Collection) arrayList2, (Iterable) list3);
            String strExtractTimestamp2 = PMP4Utils.INSTANCE.extractTimestamp(fileName);
            String strConvertTimestampToHHMMSSSSS = strExtractTimestamp2 != null ? PMP4Utils.INSTANCE.convertTimestampToHHMMSSSSS(strExtractTimestamp2) : str7;
            if (strConvertTimestampToHHMMSSSSS == null) {
                Timber.INSTANCE.e("PMP4 Error: Unable to extract or convert timestamp from file name.", new Object[0]);
                return str7;
            }
            Double d = (Double) map.get("timestamp");
            double dDoubleValue = d != null ? d.doubleValue() : 0.0d;
            Double d2 = (Double) map2.get("timestamp");
            double dDoubleValue2 = d2 != null ? d2.doubleValue() : dDoubleValue;
            String str8 = strConvertTimestampToHHMMSSSSS;
            double dCoerceAtLeast = (dDoubleValue2 - dDoubleValue) / ((double) RangesKt.coerceAtLeast(pmp4DataArray.size() - 1, 1));
            List mutableList = CollectionsKt.toMutableList((Collection) pmp4DataArray);
            Map mutableMap = MapsKt.toMutableMap(map);
            Double d3 = (Double) map2.get("GPS_Latitude");
            double dDoubleValue3 = d3 != null ? d3.doubleValue() : 0.0d;
            String str9 = str8;
            mutableMap.put("GPS_Latitude", Double.valueOf(dDoubleValue3));
            Double d4 = (Double) map2.get("GPS_Longitude");
            mutableMap.put("GPS_Longitude", Double.valueOf(d4 != null ? d4.doubleValue() : 0.0d));
            mutableMap.put("timestamp", Double.valueOf(dDoubleValue - dCoerceAtLeast));
            Map mutableMap2 = MapsKt.toMutableMap(map2);
            Double d5 = (Double) map.get("GPS_Latitude");
            mutableMap2.put("GPS_Latitude", Double.valueOf(d5 != null ? d5.doubleValue() : 0.0d));
            Double d6 = (Double) map.get("GPS_Longitude");
            mutableMap2.put("GPS_Longitude", Double.valueOf(d6 != null ? d6.doubleValue() : 0.0d));
            mutableMap2.put("timestamp", Double.valueOf(dDoubleValue2 + dCoerceAtLeast));
            mutableList.add(0, mutableMap);
            mutableList.add(mutableMap2);
            int size = mutableList.size();
            ArrayList arrayList3 = new ArrayList(size);
            for (int i = 0; i < size; i++) {
                arrayList3.add(Double.valueOf(((double) i) * dCoerceAtLeast * 0.001d));
            }
            final ArrayList arrayList4 = arrayList3;
            ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it5 = list2.iterator();
            while (it5.hasNext()) {
                arrayList5.add((String) ((Pair) it5.next()).getFirst());
            }
            ArrayList arrayList6 = arrayList5;
            ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            for (String str10 : list3) {
                String strFindSignalUnit = findSignalUnit(str10);
                if (strFindSignalUnit == null) {
                    strFindSignalUnit = "";
                }
                arrayList7.add(StringsKt.trim((CharSequence) (str10 + " " + StringsKt.replace$default(strFindSignalUnit, "°", "", false, 4, (Object) null))).toString());
            }
            String str11 = "[header]\n" + CollectionsKt.joinToString$default(CollectionsKt.plus((Collection) arrayList6, (Iterable) arrayList7), "\n", null, null, 0, null, null, 62, null) + "\n\n";
            String str12 = "[column names]\n" + CollectionsKt.joinToString$default(listPlus, " ", null, null, 0, null, null, 62, null) + "\n\n";
            List list4 = mutableList;
            ArrayList arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
            final int i2 = 0;
            for (Object obj2 : list4) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                final Map map3 = (Map) obj2;
                final String str13 = str9;
                List list5 = list2;
                arrayList8.add(CollectionsKt.joinToString$default(list5, " ", null, null, 0, null, new Function1() { // from class: com.piaggio.bike.connection.pmp4.CANParser$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return CANParser.generateVBOFile$lambda$6$0(map3, i2, str13, arrayList4, this, (Pair) obj3);
                    }
                }, 30, null) + " " + CollectionsKt.joinToString$default(list3, " ", null, null, 0, null, new Function1() { // from class: com.piaggio.bike.connection.pmp4.CANParser$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return CANParser.generateVBOFile$lambda$6$1(this.f$0, map3, (String) obj3);
                    }
                }, 30, null));
                list2 = list5;
                str9 = str13;
                i2 = i3;
            }
            String str14 = str4 + str11 + "[channel units]\n\n[comments]\nGenerated by APRC\n\n" + str12 + ("[data]\n" + CollectionsKt.joinToString$default(arrayList8, "\n", null, null, 0, null, null, 62, null) + "\n");
            File parentFile = File.createTempFile("temp", str7).getParentFile();
            if (parentFile == null) {
                return str7;
            }
            File file = new File(parentFile, fileName + ".vbo");
            try {
                FilesKt.writeText(file, str14, Charsets.UTF_8);
                Timber.INSTANCE.d("VBO file generated successfully at: " + file.getAbsolutePath(), new Object[0]);
                return file.getAbsolutePath();
            } catch (Exception e) {
                Timber.INSTANCE.e("Error: Failed to write VBO file. " + e.getLocalizedMessage(), new Object[0]);
                return str7;
            }
        } catch (Exception unused) {
            Timber.INSTANCE.w("PMP4 Warning: Unable to extract timestamp from file name.", new Object[0]);
            str = "File created on Unknown Date\n\n";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final CharSequence generateVBOFile$lambda$6$0(Map map, int i, String str, List list, CANParser cANParser, Pair pair) {
        String value;
        double dDoubleValue;
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        String str2 = (String) pair.component2();
        switch (str2.hashCode()) {
            case -1862817631:
                if (str2.equals("GPS_Latitude")) {
                    Double d = (Double) map.get(str2);
                    dDoubleValue = d != null ? d.doubleValue() : 0.0d;
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    String str3 = String.format(Locale.US, "%+013.6f", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue * 60.0d)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                    return str3;
                }
                break;
            case -742349011:
                if (str2.equals("GPS_Heading")) {
                    StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                    Locale locale = Locale.US;
                    Double d2 = (Double) map.get(str2);
                    String str4 = String.format(locale, "%06.2f", Arrays.copyOf(new Object[]{Double.valueOf(d2 != null ? d2.doubleValue() : 0.0d)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                    return str4;
                }
                break;
            case -85748710:
                if (str2.equals("GPS_Longitude")) {
                    Double d3 = (Double) map.get(str2);
                    dDoubleValue = d3 != null ? d3.doubleValue() : 0.0d;
                    StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
                    String str5 = String.format(Locale.US, "%+013.6f", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue * (-60.0d))}, 1));
                    Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
                    return str5;
                }
                break;
            case 55126294:
                if (str2.equals("timestamp")) {
                    if (i != 0) {
                        str = PMP4Utils.INSTANCE.addIntervalToTimestamp(str, ((Number) list.get(i)).doubleValue());
                    }
                    return str;
                }
                break;
            case 958137024:
                if (str2.equals("GPS_Fix")) {
                    StringCompanionObject stringCompanionObject4 = StringCompanionObject.INSTANCE;
                    Locale locale2 = Locale.US;
                    Double d4 = (Double) map.get(str2);
                    String str6 = String.format(locale2, "%03d", Arrays.copyOf(new Object[]{Integer.valueOf(RangesKt.coerceAtLeast((int) (d4 != null ? d4.doubleValue() : 0.0d), 6))}, 1));
                    Intrinsics.checkNotNullExpressionValue(str6, "format(...)");
                    return str6;
                }
                break;
            case 1613711063:
                if (str2.equals("GPS_Altitude")) {
                    StringCompanionObject stringCompanionObject5 = StringCompanionObject.INSTANCE;
                    Locale locale3 = Locale.US;
                    Double d5 = (Double) map.get(str2);
                    String str7 = String.format(locale3, "%+08.2f", Arrays.copyOf(new Object[]{Double.valueOf(d5 != null ? d5.doubleValue() : 0.0d)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str7, "format(...)");
                    return str7;
                }
                break;
        }
        String strFindSignalUnit = cANParser.findSignalUnit(str2);
        if (strFindSignalUnit != null) {
            try {
                SignalUnit signalUnitFromDisplayName = SignalUnit.INSTANCE.fromDisplayName(strFindSignalUnit);
                Double d6 = (Double) map.get(str2);
                value = signalUnitFromDisplayName.formatValue(d6 != null ? d6.doubleValue() : 0.0d);
            } catch (IllegalArgumentException unused) {
                Timber.INSTANCE.w("Invalid SignalUnit for DBC unit: " + strFindSignalUnit, new Object[0]);
                StringCompanionObject stringCompanionObject6 = StringCompanionObject.INSTANCE;
                Locale locale4 = Locale.US;
                Double d7 = (Double) map.get(str2);
                value = String.format(locale4, "%E", Arrays.copyOf(new Object[]{Double.valueOf(d7 != null ? d7.doubleValue() : 0.0d)}, 1));
                Intrinsics.checkNotNullExpressionValue(value, "format(...)");
            }
        } else {
            Double d8 = (Double) map.get(str2);
            dDoubleValue = d8 != null ? d8.doubleValue() : 0.0d;
            if (Intrinsics.areEqual(str2, "ECU_ATCLevel") || Intrinsics.areEqual(str2, "ECU_AWCLevel")) {
                dDoubleValue -= (double) 1;
            }
            StringCompanionObject stringCompanionObject7 = StringCompanionObject.INSTANCE;
            value = String.format(Locale.US, "%E", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue)}, 1));
            Intrinsics.checkNotNullExpressionValue(value, "format(...)");
        }
        return value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence generateVBOFile$lambda$6$1(CANParser cANParser, Map map, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String strFindSignalUnit = cANParser.findSignalUnit(key);
        if (strFindSignalUnit == null) {
            strFindSignalUnit = "";
        }
        Double d = (Double) map.get(key);
        return SignalUnit.INSTANCE.fromDisplayName(strFindSignalUnit).formatValue(d != null ? d.doubleValue() : 0.0d);
    }

    public final int calculateTimestamp(byte[] timestampBytes) {
        Intrinsics.checkNotNullParameter(timestampBytes, "timestampBytes");
        if (timestampBytes.length != 4) {
            Timber.INSTANCE.e("[PMP4] Invalid timestamp data. Expected 4 bytes, got " + timestampBytes.length + Edm.DELIMITER, new Object[0]);
            return 0;
        }
        return ByteBuffer.wrap(ArraysKt.reversedArray(timestampBytes)).getInt();
    }

    public final boolean saveCSV(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        File file = new File(Paths.get(System.getProperty("java.io.tmpdir"), "MF4ToCSV.csv").toString());
        try {
            FilesKt.writeText$default(file, content, null, 2, null);
            Timber.INSTANCE.d("CSV saved to " + file.getAbsolutePath(), new Object[0]);
            return true;
        } catch (Exception e) {
            Timber.INSTANCE.e("Failed to save CSV file: " + e.getMessage(), new Object[0]);
            return false;
        }
    }

    public final void readMF4(Context context) throws IOException {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            InputStream inputStreamOpen = context.getAssets().open("VALLELUNGA_TEST_20250328-11-52-54_FL_02'00''064I1_00'36''122I2_01'34''093I3___LAP.mf4");
            Intrinsics.checkNotNull(inputStreamOpen);
            try {
                if (convertMF4ToVBO(ByteStreamsKt.readBytes(inputStreamOpen), StringsKt.substringBeforeLast$default("VALLELUNGA_TEST_20250328-11-52-54_FL_02'00''064I1_00'36''122I2_01'34''093I3___LAP.mf4", Edm.DELIMITER, (String) null, 2, (Object) null)) == null) {
                    Timber.INSTANCE.e("Failed to convert MF4 file to VBO.", new Object[0]);
                }
            } catch (Exception e) {
                Timber.INSTANCE.e("Failed to read the file: " + e.getLocalizedMessage(), new Object[0]);
            } finally {
                inputStreamOpen.close();
            }
        } catch (Exception unused) {
            Timber.INSTANCE.e("File VALLELUNGA_TEST_20250328-11-52-54_FL_02'00''064I1_00'36''122I2_01'34''093I3___LAP.mf4 not found in assets.", new Object[0]);
        }
    }
}
