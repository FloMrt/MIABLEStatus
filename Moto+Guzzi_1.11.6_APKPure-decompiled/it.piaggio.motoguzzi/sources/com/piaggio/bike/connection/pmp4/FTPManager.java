package com.piaggio.bike.connection.pmp4;

import com.google.firebase.crashlytics.ktx.FirebaseCrashlyticsKt;
import com.google.firebase.ktx.Firebase;
import com.hella.pmp3lib.BLE;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import timber.log.Timber;

/* JADX INFO: compiled from: FTPManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ2\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012J\"\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0012J.\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\r2\b\b\u0002\u0010\u0017\u001a\u00020\u0018H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/piaggio/bike/connection/pmp4/FTPManager;", "", "outStream", "Ljava/io/OutputStream;", "inStream", "Ljava/io/InputStream;", "simulated", "", "<init>", "(Ljava/io/OutputStream;Ljava/io/InputStream;Z)V", "executeCommand", "Lkotlin/Pair;", "Lcom/piaggio/bike/connection/pmp4/PMP4Error;", "", BLE.MusicManagement.NAME, "Lcom/piaggio/bike/connection/pmp4/PMP4Command;", "extra", "content", "", "sendFileContent", "fileContent", "retrieveFileContent", "fileName", "timeoutLimit", "", "Companion", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FTPManager {
    private static final int BUFFER_SIZE = 1024;
    private static final long EOF_DELAY = 300;
    private static final List<String> FTP_UPLOAD_FAILURE_REPLIES;
    private static final int MTU_SIZE = 512;
    private static final int READ_BUFFER_SIZE = 10000;
    private static final long SPP_TRANSMISSION_INTERVAL = 1500;
    private final InputStream inStream;
    private final OutputStream outStream;
    private final boolean simulated;

    /* JADX INFO: compiled from: FTPManager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PMP4Command.values().length];
            try {
                iArr[PMP4Command.RETRIEVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public FTPManager(OutputStream outStream, InputStream inStream, boolean z) {
        Intrinsics.checkNotNullParameter(outStream, "outStream");
        Intrinsics.checkNotNullParameter(inStream, "inStream");
        this.outStream = outStream;
        this.inStream = inStream;
        this.simulated = z;
    }

    public /* synthetic */ FTPManager(OutputStream outputStream, InputStream inputStream, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(outputStream, inputStream, (i & 4) != 0 ? false : z);
    }

    static {
        FTPResponseCode[] fTPResponseCodeArrValues = FTPResponseCode.values();
        ArrayList arrayList = new ArrayList();
        for (FTPResponseCode fTPResponseCode : fTPResponseCodeArrValues) {
            int code = fTPResponseCode.getCode();
            if (400 <= code && code < 600) {
                arrayList.add(fTPResponseCode);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((FTPResponseCode) it2.next()).getCode() + " ");
        }
        FTP_UPLOAD_FAILURE_REPLIES = arrayList3;
    }

    public static /* synthetic */ Pair executeCommand$default(FTPManager fTPManager, PMP4Command pMP4Command, String str, byte[] bArr, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            bArr = null;
        }
        return fTPManager.executeCommand(pMP4Command, str, bArr);
    }

    public final Pair<PMP4Error, String> executeCommand(PMP4Command command, String extra, byte[] content) {
        String command2;
        Intrinsics.checkNotNullParameter(command, "command");
        try {
            Timber.INSTANCE.d("EXECUTE COMMAND " + command.getCommand(), new Object[0]);
            if (WhenMappings.$EnumSwitchMapping$0[command.ordinal()] == 1) {
                if (extra != null) {
                    Pair pairRetrieveFileContent$default = retrieveFileContent$default(this, command, extra, 0, 4, null);
                    return new Pair<>((PMP4Error) pairRetrieveFileContent$default.component1(), (String) pairRetrieveFileContent$default.component2());
                }
                return new Pair<>(PMP4Error.FILE_TRANSFER_ERROR, "File name is not specified.");
            }
            if (extra == null) {
                command2 = command.getCommand();
            } else {
                command2 = command.getCommand() + " " + extra;
            }
            String str = command2;
            Pair pairSendCommandSync$default = PMP4Utils.sendCommandSync$default(PMP4Utils.INSTANCE, str, command.getSuccessMessage(), this.outStream, this.inStream, command.getIsMultiResponseCommand(), command.getBufferSize(), false, null, 0, 448, null);
            PMP4Error pMP4Error = (PMP4Error) pairSendCommandSync$default.component1();
            String str2 = (String) pairSendCommandSync$default.component2();
            if (pMP4Error != PMP4Error.NO_ERROR) {
                Timber.INSTANCE.e("[PMP4] Failed to execute command: '%s'. Error: '%s'", str, pMP4Error.name());
                return new Pair<>(pMP4Error, str2);
            }
            if (content != null) {
                Pair<PMP4Error, String> pairSendFileContent = sendFileContent(str, content);
                return new Pair<>(pairSendFileContent.component1(), pairSendFileContent.component2());
            }
            Timber.INSTANCE.d("[PMP4] Successfully executed command: " + str + ". Response received: " + str2, new Object[0]);
            return new Pair<>(PMP4Error.NO_ERROR, str2);
        } catch (Exception e) {
            Timber.INSTANCE.e("[PMP4] Unexpected error occurred running command: " + command.getCommand() + ". Details: " + e.getMessage(), new Object[0]);
            PMP4Error pMP4Error2 = PMP4Error.UNEXPECTED_ERROR;
            String message = e.getMessage();
            if (message == null) {
                message = "Unknown error.";
            }
            return new Pair<>(pMP4Error2, message);
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0175  */
    public final Pair<PMP4Error, String> sendFileContent(String command, byte[] fileContent) {
        String str;
        IOException iOException;
        String message;
        Intrinsics.checkNotNullParameter(command, "command");
        Intrinsics.checkNotNullParameter(fileContent, "fileContent");
        try {
            try {
                Timber.INSTANCE.d("[PMP4] STOR file content size: " + fileContent.length + " bytes", new Object[0]);
                int i = 0;
                while (i < fileContent.length) {
                    try {
                        int iCoerceAtMost = RangesKt.coerceAtMost(i + 512, fileContent.length);
                        this.outStream.write(ArraysKt.copyOfRange(fileContent, i, iCoerceAtMost));
                        this.outStream.flush();
                        Timber.INSTANCE.d("[PMP4] Sent chunk: " + iCoerceAtMost + "/" + fileContent.length, new Object[0]);
                        if (iCoerceAtMost < fileContent.length) {
                            Thread.sleep(SPP_TRANSMISSION_INTERVAL);
                        }
                        i = iCoerceAtMost;
                    } catch (IOException e) {
                        iOException = e;
                        str = command;
                        IOException iOException2 = iOException;
                        Timber.INSTANCE.w(iOException2, "[PMP4] Connection closed while sending file content.", new Object[0]);
                        FirebaseCrashlyticsKt.getCrashlytics(Firebase.INSTANCE).log("[PMP4] Socket closed while uploading file content for command '" + str + Constants.QUOTES);
                        FirebaseCrashlyticsKt.getCrashlytics(Firebase.INSTANCE).recordException(iOException2);
                        PMP4Error pMP4Error = PMP4Error.SOCKET_CLOSED;
                        message = iOException.getMessage();
                        if (message == null) {
                            message = "Socket closed";
                        }
                        return new Pair<>(pMP4Error, message);
                    }
                }
                Thread.sleep(300L);
                this.outStream.write(new byte[]{69, 79, 70});
                this.outStream.flush();
                Timber.INSTANCE.d("[PMP4] Sending EOF marker.", new Object[0]);
                int i2 = 0;
                while (i2 < 5) {
                    str = command;
                    try {
                        Pair<PMP4Error, String> pairReceiveResponseSync = PMP4Utils.INSTANCE.receiveResponseSync(str, String.valueOf(FTPResponseCode.FILE_ACTION_OKAY.getCode()), this.inStream, false, 1024, false, 300, FTP_UPLOAD_FAILURE_REPLIES);
                        PMP4Error pMP4ErrorComponent1 = pairReceiveResponseSync.component1();
                        String strComponent2 = pairReceiveResponseSync.component2();
                        Timber.INSTANCE.d("[PMP4] EOF response " + pMP4ErrorComponent1 + " " + strComponent2, new Object[0]);
                        if (pMP4ErrorComponent1 != PMP4Error.RESPONSE_TIMEOUT) {
                            Timber.INSTANCE.d("[PMP4] Response received for command '" + str + "': " + pMP4ErrorComponent1 + " " + strComponent2, new Object[0]);
                            return new Pair<>(pMP4ErrorComponent1, strComponent2);
                        }
                        i2++;
                        command = str;
                    } catch (IOException e2) {
                        e = e2;
                        iOException = e;
                        IOException iOException3 = iOException;
                        Timber.INSTANCE.w(iOException3, "[PMP4] Connection closed while sending file content.", new Object[0]);
                        FirebaseCrashlyticsKt.getCrashlytics(Firebase.INSTANCE).log("[PMP4] Socket closed while uploading file content for command '" + str + Constants.QUOTES);
                        FirebaseCrashlyticsKt.getCrashlytics(Firebase.INSTANCE).recordException(iOException3);
                        PMP4Error pMP4Error2 = PMP4Error.SOCKET_CLOSED;
                        message = iOException.getMessage();
                        if (message == null) {
                            message = "Socket closed";
                        }
                        return new Pair<>(pMP4Error2, message);
                    }
                }
                return new Pair<>(PMP4Error.RESPONSE_TIMEOUT, "Timed out waiting for 250 after EOF");
            } catch (IOException e3) {
                e = e3;
                str = command;
            }
        } catch (Exception e4) {
            Timber.INSTANCE.e(e4, "[PMP4] Error sending file content.", new Object[0]);
            PMP4Error pMP4Error3 = PMP4Error.FILE_NOT_WRITABLE;
            String message2 = e4.getMessage();
            if (message2 == null) {
                message2 = "Unknown error.";
            }
            return new Pair<>(pMP4Error3, message2);
        }
    }

    static /* synthetic */ Pair retrieveFileContent$default(FTPManager fTPManager, PMP4Command pMP4Command, String str, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 500;
        }
        return fTPManager.retrieveFileContent(pMP4Command, str, i);
    }

    private final Pair<PMP4Error, String> retrieveFileContent(PMP4Command command, String fileName, int timeoutLimit) {
        boolean z;
        FTPManager fTPManager = this;
        try {
            String str = command.getCommand() + " " + fileName;
            PMP4Error pMP4ErrorSendCommand$default = PMP4Utils.sendCommand$default(PMP4Utils.INSTANCE, str, fTPManager.outStream, null, 4, null);
            if (pMP4ErrorSendCommand$default != PMP4Error.NO_ERROR) {
                return new Pair<>(pMP4ErrorSendCommand$default, "Failed to send command: " + str + " to retrieve the file content.");
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            String str2 = "";
            int i = 0;
            boolean z2 = true;
            int i2 = 0;
            while (true) {
                if (i >= timeoutLimit) {
                    z = false;
                    break;
                }
                Timber.INSTANCE.d("DOWNLOAD FILE av " + fTPManager.inStream.available(), new Object[0]);
                if (fTPManager.inStream.available() <= 0) {
                    i++;
                    Thread.sleep(10L);
                } else if (!z2 || fTPManager.inStream.available() >= 53) {
                    byte[] bArr = new byte[command.getBufferSize()];
                    int i3 = fTPManager.inStream.read(bArr);
                    i2 += i3;
                    String str3 = new String(bArr, 0, i3, Charsets.UTF_8);
                    Timber.INSTANCE.d("DOWNLOAD FILE[PMP4] retrieved file chuck size " + i3 + ". Message: " + str3, new Object[0]);
                    if (StringsKt.contains$default((CharSequence) (str2 + str3), (CharSequence) "250 Requested file action okay, completed.", false, 2, (Object) null)) {
                        Timber.INSTANCE.d("DOWNLOAD FILE[PMP4] File retrieval completed for file: '" + fileName + Constants.QUOTES, new Object[0]);
                        byteArrayOutputStream.write(bArr, 0, i3);
                        z = true;
                        break;
                    }
                    if (byteArrayOutputStream.size() == 0 && StringsKt.contains$default((CharSequence) str3, (CharSequence) "150 File status okay; about to open data connection.", false, 2, (Object) null)) {
                        Timber.INSTANCE.d("DOWNLOAD FILE " + i3 + " 53", new Object[0]);
                        byteArrayOutputStream.write(bArr, 53, i3 + (-53));
                    } else {
                        byteArrayOutputStream.write(bArr, 0, i3);
                    }
                    str2 = str3;
                    i = 0;
                    z2 = false;
                } else {
                    Thread.sleep(10L);
                }
                fTPManager = this;
            }
            if (!z) {
                Timber.INSTANCE.e("DOWNLOAD FILE[PMP4] Timeout while retrieving file: '" + fileName + Constants.QUOTES, new Object[0]);
                return new Pair<>(PMP4Error.RESPONSE_TIMEOUT, "DOWNLOAD FILETimeout while retrieving file '" + fileName + Constants.QUOTES);
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            Timber.INSTANCE.d("DOWNLOAD FILE Recieved bytes size: " + byteArray.length, new Object[0]);
            if (byteArray.length >= 44) {
                Intrinsics.checkNotNull(byteArray);
                byteArray = ArraysKt.copyOfRange(byteArray, 0, byteArray.length - 44);
            }
            Timber.INSTANCE.d("DOWNLOAD FILE[PMP4] File successfully retrieved. Filename: '" + fileName + "', Size: " + byteArray.length + ", Mysize: " + i2, new Object[0]);
            String strEncodeToString = Base64.getEncoder().encodeToString(byteArray);
            Timber.INSTANCE.d("DOWNLOAD FILE[PMP4] File successfully encoded with Base64.", new Object[0]);
            return new Pair<>(PMP4Error.NO_ERROR, strEncodeToString);
        } catch (Exception e) {
            Timber.INSTANCE.e(e, "DOWNLOAD FILE[PMP4] Error retrieving file content. Filename: '" + fileName + Constants.QUOTES, new Object[0]);
            PMP4Error pMP4Error = PMP4Error.FILE_TRANSFER_ERROR;
            String message = e.getMessage();
            if (message == null) {
                message = "Error retrieving file '" + fileName + Constants.QUOTES;
            }
            return new Pair<>(pMP4Error, message);
        }
    }
}
