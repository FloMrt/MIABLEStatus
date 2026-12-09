package com.piaggio.bike.connection.pmp4;

import com.facebook.internal.security.CertificateUtil;
import com.google.firebase.crashlytics.ktx.FirebaseCrashlyticsKt;
import com.google.firebase.ktx.Firebase;
import com.hella.pmp3lib.BLE;
import com.piaggio.bike.connection.event.ConnectionEvent;
import com.piaggio.bike.data.entities.ServiceProgram;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.io.InputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.HexExtensionsKt;
import kotlin.text.HexFormat;
import kotlin.text.StringsKt;
import org.greenrobot.eventbus.EventBus;
import org.joda.time.DateTimeConstants;
import timber.log.Timber;

/* JADX INFO: compiled from: Pmp4Utils.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010J \u0010\u0011\u001a\u00020\u0012*\u00060\u0013j\u0002`\u00142\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\fH\u0002Jf\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\f0\u00182\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u0019\u001a\u0004\u0018\u00010\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u00122\b\b\u0002\u0010\u001d\u001a\u00020\u00052\b\b\u0002\u0010\u001e\u001a\u00020\u00122\b\b\u0002\u0010\u001f\u001a\u00020\u00052\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\f0!Jl\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\f0\u00182\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u0019\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u00122\b\b\u0002\u0010\u001d\u001a\u00020\u00052\b\b\u0002\u0010\u001e\u001a\u00020\u00122\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u001f\u001a\u00020\u0005J\u001e\u0010#\u001a\u00020\u00102\u0006\u0010$\u001a\u00020\f2\u0006\u0010%\u001a\u00020\u00102\u0006\u0010&\u001a\u00020\u0005J\u0012\u0010'\u001a\u00020\u0005*\u00020\u00102\u0006\u0010(\u001a\u00020\u0010J\u000e\u0010)\u001a\u00020\u00102\u0006\u0010*\u001a\u00020\fJ\u0010\u0010+\u001a\u00020\f2\b\u0010,\u001a\u0004\u0018\u00010\u0010J\u0010\u0010-\u001a\u0004\u0018\u00010\f2\u0006\u0010.\u001a\u00020\fJ\u0010\u0010/\u001a\u0004\u0018\u00010\f2\u0006\u00100\u001a\u00020\fJ\u0010\u00101\u001a\u0004\u0018\u00010\f2\u0006\u00102\u001a\u00020\fJ\u0010\u00103\u001a\u0004\u0018\u0001042\u0006\u00102\u001a\u00020\fJ\u0006\u00105\u001a\u00020\fJ\u0016\u00106\u001a\u00020\f2\u0006\u00102\u001a\u00020\f2\u0006\u00107\u001a\u000208J\u000e\u00109\u001a\u0002082\u0006\u0010:\u001a\u000208J\u000e\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020\fJ\u000e\u0010>\u001a\u00020\f2\u0006\u0010?\u001a\u00020<R\u000e\u0010\u0004\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000¨\u0006@"}, d2 = {"Lcom/piaggio/bike/connection/pmp4/PMP4Utils;", "", "<init>", "()V", "DEFAULT_TIMEOUT_LIMIT", "", "REAL_OFF_TIMEOUT_LIMIT", "FILE_COMMAND_TIMEOUT_LIMIT", "STOR_TIMEOUT_LIMIT", "sendCommand", "Lcom/piaggio/bike/connection/pmp4/PMP4Error;", BLE.MusicManagement.NAME, "", "outStream", "Ljava/io/OutputStream;", "payload", "", "matchedInTail", "", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "chunkLength", "needle", "receiveResponseSync", "Lkotlin/Pair;", "expectedMessage", "inStream", "Ljava/io/InputStream;", "continuousReading", "bufferSize", "expectsBinaryResponse", "timeoutLimit", "failureMessages", "", "sendCommandSync", "extractVehicleData", "tag", "receivedData", "bytesToSkip", "indexOf", "subArray", "decodeBase64ToByteArray", "base64Content", "encodeBytesToBase64String", "bytes", "extractTimestamp", "fileName", "formatFileTimestampToDisplay", "fileTimestamp", "convertTimestampToHHMMSSSSS", "timestamp", "convertToUTC", "Ljava/util/Date;", "getSystemTimeZone", "addIntervalToTimestamp", "interval", "", "convertToTotalMinutes", "decimalDegrees", "parseLapTime", "", "filename", "formatLapTime", "milliseconds", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PMP4Utils {
    public static final int DEFAULT_TIMEOUT_LIMIT = 1500;
    private static final int FILE_COMMAND_TIMEOUT_LIMIT = 2000;
    public static final PMP4Utils INSTANCE = new PMP4Utils();
    private static final int REAL_OFF_TIMEOUT_LIMIT = 2200;
    public static final int STOR_TIMEOUT_LIMIT = 300;

    public final double convertToTotalMinutes(double decimalDegrees) {
        int i = (int) decimalDegrees;
        return ((double) (i * 60)) + ((decimalDegrees - ((double) i)) * ((double) 60));
    }

    private PMP4Utils() {
    }

    public static /* synthetic */ PMP4Error sendCommand$default(PMP4Utils pMP4Utils, String str, OutputStream outputStream, byte[] bArr, int i, Object obj) {
        if ((i & 4) != 0) {
            bArr = null;
        }
        return pMP4Utils.sendCommand(str, outputStream, bArr);
    }

    public final PMP4Error sendCommand(String command, OutputStream outStream, byte[] payload) {
        byte[] bArrPlus;
        Intrinsics.checkNotNullParameter(command, "command");
        byte[] bytes = command.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        if (payload != null) {
            bArrPlus = ArraysKt.plus(ArraysKt.plus(bytes, payload), (byte) 0);
        } else {
            bArrPlus = ArraysKt.plus(bytes, (byte) 0);
        }
        if (outStream == null) {
            Timber.INSTANCE.w("PMP4: Cannot send `" + command + "` - output stream is null, lost bike connection", new Object[0]);
            return PMP4Error.SOCKET_CLOSED;
        }
        try {
            outStream.write(bArrPlus);
            outStream.flush();
            Timber.INSTANCE.d("PMP4: `" + command + "` command has been sent.", new Object[0]);
            return PMP4Error.NO_ERROR;
        } catch (Exception e) {
            Timber.INSTANCE.e("PMP4: Error occurred when sending command " + bArrPlus + ". " + e.getMessage(), new Object[0]);
            return PMP4Error.COMMAND_ERROR;
        }
    }

    private final boolean matchedInTail(StringBuilder sb, int i, String str) {
        return str.length() != 0 && sb.indexOf(str, RangesKt.coerceAtLeast((sb.length() - i) - str.length(), 0)) >= 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Pair receiveResponseSync$default(PMP4Utils pMP4Utils, String str, String str2, InputStream inputStream, boolean z, int i, boolean z2, int i2, List list, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            z = false;
        }
        if ((i3 & 16) != 0) {
            i = 1024;
        }
        if ((i3 & 32) != 0) {
            z2 = false;
        }
        if ((i3 & 64) != 0) {
            i2 = 1500;
        }
        if ((i3 & 128) != 0) {
            list = CollectionsKt.emptyList();
        }
        return pMP4Utils.receiveResponseSync(str, str2, inputStream, z, i, z2, i2, list);
    }

    public final Pair<PMP4Error, String> receiveResponseSync(String command, String expectedMessage, InputStream inStream, boolean continuousReading, int bufferSize, boolean expectsBinaryResponse, int timeoutLimit, List<String> failureMessages) {
        int i;
        String str;
        boolean z;
        Intrinsics.checkNotNullParameter(command, "command");
        Intrinsics.checkNotNullParameter(failureMessages, "failureMessages");
        StringBuilder sb = new StringBuilder();
        PMP4Error pMP4Error = PMP4Error.NO_ERROR;
        if (Intrinsics.areEqual(command, PMP4Command.REAL_OFF.getCommand())) {
            i = REAL_OFF_TIMEOUT_LIMIT;
        } else {
            i = (Intrinsics.areEqual(command, PMP4Command.LIST.getCommand()) || Intrinsics.areEqual(command, PMP4Command.RETRIEVE.getCommand())) ? 2000 : timeoutLimit;
        }
        try {
            if (expectedMessage == null) {
                return new Pair<>(PMP4Error.NO_ERROR, "Ignore response");
            }
            int i2 = 0;
            while (true) {
                if ((inStream != 0 ? inStream.available() : 0) > 0) {
                    byte[] bArr = new byte[bufferSize];
                    int i3 = inStream != 0 ? inStream.read(bArr) : 0;
                    String str2 = "PMP4 IO: Raw bytes [";
                    for (int i4 = 0; i4 < bufferSize; i4++) {
                        str2 = str2 + HexExtensionsKt.toHexString$default(bArr[i4], (HexFormat) null, 1, (Object) null) + ", ";
                    }
                    Timber.INSTANCE.d(str2 + "]", new Object[0]);
                    str = new String(bArr, 0, i3, Charsets.UTF_8);
                    sb.append(str);
                    if (StringsKt.contains$default((CharSequence) str, (CharSequence) "421 Service not available, closing control connection.", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str, (CharSequence) "Requested action aborted: local error in processing.", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str, (CharSequence) "Connection closed; transfer aborted.", false, 2, (Object) null)) {
                        break;
                    }
                    if (expectsBinaryResponse) {
                        if (i3 != 0 && !StringsKt.contains$default((CharSequence) str, (CharSequence) "ko", false, 2, (Object) null)) {
                            byte[] bArrCopyOf = Arrays.copyOf(bArr, i3);
                            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                            String strEncodeToString = Base64.getEncoder().encodeToString(bArrCopyOf);
                            Timber.INSTANCE.d("PMP4 IO: Received whole response for command '" + command + "': " + strEncodeToString, new Object[0]);
                            return new Pair<>(PMP4Error.NO_ERROR, strEncodeToString);
                        }
                        Timber.INSTANCE.e("PMP4 IO: Invalid response for command '" + command + "': " + str, new Object[0]);
                        return new Pair<>(PMP4Error.INVALID_RESPONSE, str);
                    }
                    Timber.INSTANCE.d("PMP4 IO: Received chunk for command '" + command + "': " + str, new Object[0]);
                    if (Intrinsics.areEqual(command, PMP4Command.QUIT_FTP.getCommand()) && (matchedInTail(sb, str.length(), "Command ok.") || matchedInTail(sb, str.length(), "Service not available.") || matchedInTail(sb, str.length(), "Service ready for new user."))) {
                        return new Pair<>(PMP4Error.NO_ERROR, sb.toString());
                    }
                    if (!StringsKt.isBlank(expectedMessage) && !matchedInTail(sb, str.length(), expectedMessage)) {
                        List<String> list = failureMessages;
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            Iterator<T> it2 = list.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    z = false;
                                    break;
                                }
                                if (INSTANCE.matchedInTail(sb, str.length(), (String) it2.next())) {
                                    z = true;
                                    break;
                                }
                            }
                        } else {
                            z = false;
                            break;
                        }
                        if (z) {
                            Timber.INSTANCE.e("PMP4 IO: Device rejected command '" + command + "': " + ((Object) sb), new Object[0]);
                            return new Pair<>(PMP4Error.INVALID_RESPONSE, sb.toString());
                        }
                    }
                    Timber.INSTANCE.d("PMP4 IO: Received whole response for command '" + command + "': " + ((Object) sb), new Object[0]);
                    return new Pair<>(PMP4Error.NO_ERROR, sb.toString());
                }
                if (inStream == null) {
                    return new Pair<>(PMP4Error.SOCKET_CLOSED, "Input stream is null, lost bike connection");
                }
                Thread.sleep(10L);
                i2++;
                if (i2 >= i) {
                    return new Pair<>(PMP4Error.RESPONSE_TIMEOUT, "Timed out");
                }
            }
            EventBus.getDefault().post(new ConnectionEvent.Pmp4.ForceDisconnect());
            return new Pair<>(PMP4Error.SOCKET_CLOSED, str);
        } catch (Exception e) {
            Timber.INSTANCE.e("PMP4 IO: Error occurred when receiving response for command '" + command + "'. " + e.getMessage(), e);
            return new Pair<>(PMP4Error.RESPONSE_ERROR, "");
        }
    }

    public static /* synthetic */ Pair sendCommandSync$default(PMP4Utils pMP4Utils, String str, String str2, OutputStream outputStream, InputStream inputStream, boolean z, int i, boolean z2, byte[] bArr, int i2, int i3, Object obj) {
        if ((i3 & 16) != 0) {
            z = false;
        }
        if ((i3 & 32) != 0) {
            i = 1024;
        }
        if ((i3 & 64) != 0) {
            z2 = false;
        }
        if ((i3 & 128) != 0) {
            bArr = null;
        }
        if ((i3 & 256) != 0) {
            i2 = 1500;
        }
        return pMP4Utils.sendCommandSync(str, str2, outputStream, inputStream, z, i, z2, bArr, i2);
    }

    public final Pair<PMP4Error, String> sendCommandSync(String command, String expectedMessage, OutputStream outStream, InputStream inStream, boolean continuousReading, int bufferSize, boolean expectsBinaryResponse, byte[] payload, int timeoutLimit) {
        int iAvailable;
        Intrinsics.checkNotNullParameter(command, "command");
        int i = 0;
        while (true) {
            if (inStream != null) {
                try {
                    try {
                        iAvailable = inStream.available();
                    } catch (Exception e) {
                        Timber.INSTANCE.w("PMP4 IO: Failed to drain stale input before sending '" + command + "': " + e.getMessage(), new Object[0]);
                    }
                } catch (Exception e2) {
                    Timber.INSTANCE.e("[DEBUG FU] PMP4: Error occurred during command execution: " + e2.getMessage(), e2);
                    return new Pair<>(PMP4Error.UNEXPECTED_ERROR, "Error: " + e2.getMessage());
                }
            } else {
                iAvailable = 0;
            }
            if (iAvailable > 0) {
                int i2 = inStream != null ? inStream.read(new byte[inStream != null ? inStream.available() : 0]) : -1;
                if (i2 <= 0) {
                    break;
                }
                i += i2;
            } else {
                break;
            }
        }
        if (i > 0) {
            Timber.INSTANCE.w("PMP4 IO: Drained " + i + " stale byte(s) from input stream before sending '" + command + Constants.QUOTES, new Object[0]);
        }
        PMP4Error pMP4ErrorSendCommand = sendCommand(command, outStream, payload);
        if (pMP4ErrorSendCommand != PMP4Error.NO_ERROR) {
            return new Pair<>(pMP4ErrorSendCommand, "");
        }
        Pair pairReceiveResponseSync$default = receiveResponseSync$default(this, command, expectedMessage, inStream, continuousReading, bufferSize, expectsBinaryResponse, timeoutLimit, null, 128, null);
        return new Pair<>((PMP4Error) pairReceiveResponseSync$default.component1(), (String) pairReceiveResponseSync$default.component2());
    }

    public final byte[] extractVehicleData(String tag, byte[] receivedData, int bytesToSkip) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(receivedData, "receivedData");
        byte[] bytes = tag.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        String strJoinToString$default = ArraysKt.joinToString$default(receivedData, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null);
        Timber.INSTANCE.d("PMP4 Received live data size: " + receivedData.length, new Object[0]);
        Timber.INSTANCE.d("PMP4 Received live data : " + strJoinToString$default, new Object[0]);
        String str = new String(receivedData, Charsets.UTF_8);
        Timber.INSTANCE.d("PMP4 Received data as string: ".concat(str), new Object[0]);
        int iIndexOf = indexOf(receivedData, bytes);
        if (iIndexOf == -1) {
            Timber.INSTANCE.w("PMP4 \"##DT\" wasn't found in: ".concat(str), new Object[0]);
            return new byte[0];
        }
        Timber.INSTANCE.d("PMP4 \"##DT\" was found in: ".concat(str), new Object[0]);
        int length = iIndexOf + bytes.length + bytesToSkip;
        if (length < receivedData.length) {
            return ArraysKt.copyOfRange(receivedData, length, receivedData.length);
        }
        return new byte[0];
    }

    public final int indexOf(byte[] bArr, byte[] subArray) {
        int length;
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        Intrinsics.checkNotNullParameter(subArray, "subArray");
        if (subArray.length != 0 && subArray.length <= bArr.length && (length = bArr.length - subArray.length) >= 0) {
            int i = 0;
            while (!Arrays.equals(ArraysKt.copyOfRange(bArr, i, subArray.length + i), subArray)) {
                if (i != length) {
                    i++;
                }
            }
            return i;
        }
        return -1;
    }

    public final byte[] decodeBase64ToByteArray(String base64Content) {
        Intrinsics.checkNotNullParameter(base64Content, "base64Content");
        try {
            byte[] bArrDecode = Base64.getDecoder().decode(base64Content);
            Intrinsics.checkNotNull(bArrDecode);
            return bArrDecode;
        } catch (IllegalArgumentException e) {
            Timber.INSTANCE.e(e, "[PMP4] Invalid Base64 content: " + base64Content, new Object[0]);
            return new byte[0];
        }
    }

    public final String encodeBytesToBase64String(byte[] bytes) {
        try {
            String strEncodeToString = Base64.getEncoder().encodeToString(bytes);
            Intrinsics.checkNotNull(strEncodeToString);
            return strEncodeToString;
        } catch (IllegalArgumentException e) {
            Timber.INSTANCE.e(e, "[PMP4] Invalid Base64 bytes: " + bytes, new Object[0]);
            return "";
        }
    }

    public final String extractTimestamp(String fileName) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        List listSplit$default = StringsKt.split$default((CharSequence) fileName, new String[]{"_"}, false, 0, 6, (Object) null);
        if (listSplit$default.size() <= 2 || ((String) listSplit$default.get(2)).length() != 17) {
            return null;
        }
        return (String) listSplit$default.get(2);
    }

    public final String formatFileTimestampToDisplay(String fileTimestamp) {
        Intrinsics.checkNotNullParameter(fileTimestamp, "fileTimestamp");
        if (fileTimestamp.length() != 17) {
            return null;
        }
        String strSubstring = fileTimestamp.substring(0, 4);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strSubstring2 = fileTimestamp.substring(4, 6);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        String strSubstring3 = fileTimestamp.substring(6, 8);
        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
        String strSubstring4 = fileTimestamp.substring(9, 11);
        Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
        String strSubstring5 = fileTimestamp.substring(12, 14);
        Intrinsics.checkNotNullExpressionValue(strSubstring5, "substring(...)");
        return strSubstring2 + "/" + strSubstring3 + "/" + strSubstring + " @ " + strSubstring4 + CertificateUtil.DELIMITER + strSubstring5;
    }

    public final String convertTimestampToHHMMSSSSS(String timestamp) {
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        if (timestamp.length() != 17) {
            return null;
        }
        String strSubstring = timestamp.substring(9, 11);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strSubstring2 = timestamp.substring(12, 14);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        String strSubstring3 = timestamp.substring(15, 17);
        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
        return strSubstring + strSubstring2 + strSubstring3 + ".000";
    }

    public final Date convertToUTC(String timestamp) {
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HHmmss.SSS", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            return simpleDateFormat.parse(timestamp);
        } catch (Exception unused) {
            return null;
        }
    }

    public final String getSystemTimeZone() {
        String id = TimeZone.getDefault().getID();
        Intrinsics.checkNotNullExpressionValue(id, "getID(...)");
        return id;
    }

    public final String addIntervalToTimestamp(String timestamp, double interval) {
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        if (timestamp.length() >= 9) {
            try {
                String strSubstring = timestamp.substring(0, 2);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                int i = Integer.parseInt(strSubstring);
                String strSubstring2 = timestamp.substring(2, 4);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                int i2 = Integer.parseInt(strSubstring2);
                String strSubstring3 = timestamp.substring(4);
                Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                double d = ((double) ((i * DateTimeConstants.SECONDS_PER_HOUR) + (i2 * 60))) + Double.parseDouble(strSubstring3) + interval;
                double d2 = DateTimeConstants.SECONDS_PER_HOUR;
                double d3 = 60;
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format(Locale.US, "%02d%02d%06.3f", Arrays.copyOf(new Object[]{Integer.valueOf((int) (d / d2)), Integer.valueOf((int) ((d % d2) / d3)), Double.valueOf(d % d3)}, 3));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                return str;
            } catch (Exception unused) {
            }
        }
        return timestamp;
    }

    public final long parseLapTime(String filename) {
        Object next;
        Intrinsics.checkNotNullParameter(filename, "filename");
        try {
            List listSplit$default = StringsKt.split$default((CharSequence) filename, new String[]{"_"}, false, 0, 6, (Object) null);
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd-HH-mm-ss");
            Iterator it2 = listSplit$default.iterator();
            int i = 0;
            while (true) {
                if (!it2.hasNext()) {
                    i = -1;
                    break;
                }
                try {
                    if (simpleDateFormat.parse((String) it2.next()) != null) {
                        break;
                    }
                    i++;
                } catch (Exception unused) {
                }
            }
            if (i == -1) {
                return 0L;
            }
            Iterator it3 = CollectionsKt.drop(listSplit$default, i + 1).iterator();
            do {
                if (!it3.hasNext()) {
                    next = null;
                    break;
                }
                next = it3.next();
            } while (!StringsKt.contains$default((CharSequence) next, (CharSequence) Constants.QUOTES, false, 2, (Object) null));
            String str = (String) next;
            if (str == null) {
                return 0L;
            }
            if (StringsKt.contains$default((CharSequence) str, (CharSequence) ServiceProgram.Intervention.INSPECTION, false, 2, (Object) null)) {
                str = (String) CollectionsKt.first(StringsKt.split$default((CharSequence) str, new String[]{ServiceProgram.Intervention.INSPECTION}, false, 0, 6, (Object) null));
            }
            List listSplit$default2 = StringsKt.split$default((CharSequence) StringsKt.replace$default(StringsKt.replace$default(str, "''", CertificateUtil.DELIMITER, false, 4, (Object) null), Constants.QUOTES, CertificateUtil.DELIMITER, false, 4, (Object) null), new String[]{CertificateUtil.DELIMITER}, false, 0, 6, (Object) null);
            long j = 1000;
            return (Long.parseLong((String) listSplit$default2.get(0)) * ((long) 60) * j) + (Long.parseLong((String) listSplit$default2.get(1)) * j) + Long.parseLong((String) listSplit$default2.get(2));
        } catch (Exception e) {
            FirebaseCrashlyticsKt.getCrashlytics(Firebase.INSTANCE).setCustomKey("lapTimeFileNameFromCrash", filename);
            FirebaseCrashlyticsKt.getCrashlytics(Firebase.INSTANCE).recordException(e);
            return 0L;
        }
    }

    public final String formatLapTime(long milliseconds) {
        long j = 1000;
        long j2 = milliseconds / j;
        long j3 = 60;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%02d:%02d.%03d", Arrays.copyOf(new Object[]{Long.valueOf(j2 / j3), Long.valueOf(j2 % j3), Long.valueOf(milliseconds % j)}, 3));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
