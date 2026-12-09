package com.piaggio.bike.connection.pmp4;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PMP4Error.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001e\b\u0086\u0081\u0002\u0018\u0000 \"2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\"B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!¨\u0006#"}, d2 = {"Lcom/piaggio/bike/connection/pmp4/PMP4Error;", "", "code", "", "description", "", "<init>", "(Ljava/lang/String;IILjava/lang/String;)V", "getCode", "()I", "getDescription", "()Ljava/lang/String;", "NO_ERROR", "BLUETOOTH_DISABLED", "MISSING_PERMISSION", "DEVICE_NOT_PAIRED", "SECURITY_EXCEPTION", "CONNECTION_FAILED", "SOCKET_CLOSED", "ALREADY_CONNECTED_TO_OTHER_DEVICE", "CONNECTION_TIMEOUT", "COMMAND_ERROR", "RESPONSE_TIMEOUT", "RESPONSE_ERROR", "INVALID_RESPONSE", "FILE_NOT_FOUND", "FILE_NOT_READABLE", "FILE_NOT_WRITABLE", "FILE_TRANSFER_ERROR", "UNEXPECTED_ERROR", "FTP_NOT_AVAILABLE", "STREAM_NOT_STOPPED", "INVALID_DBC_FILE", "VBO_CONVERSION_ERROR", "Companion", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum PMP4Error {
    NO_ERROR(0, "Operation successful"),
    BLUETOOTH_DISABLED(1, "Bluetooth is disabled"),
    MISSING_PERMISSION(2, "Missing necessary Bluetooth permissions"),
    DEVICE_NOT_PAIRED(3, "No paired device found with the specified name"),
    SECURITY_EXCEPTION(4, "Permission denied or security exception occurred"),
    CONNECTION_FAILED(5, "Failed to establish a connection with the device"),
    SOCKET_CLOSED(6, "Bluetooth socket closed or timed out"),
    ALREADY_CONNECTED_TO_OTHER_DEVICE(7, "Device is already connected to another device"),
    CONNECTION_TIMEOUT(8, "Connection attempt timed out"),
    COMMAND_ERROR(9, "Error occurred while sending the command"),
    RESPONSE_TIMEOUT(10, "Timeout while waiting for a response from the device"),
    RESPONSE_ERROR(11, "Error occurred while processing the response"),
    INVALID_RESPONSE(12, "Received response did not contain the expected success string"),
    FILE_NOT_FOUND(13, "The specified file was not found"),
    FILE_NOT_READABLE(14, "The specified file cannot be read"),
    FILE_NOT_WRITABLE(15, "The specified file cannot be written"),
    FILE_TRANSFER_ERROR(16, "Failed to retrieve a file"),
    UNEXPECTED_ERROR(17, "An unexpected error occurred during the operation"),
    FTP_NOT_AVAILABLE(18, "FTP service cannot be enabled"),
    STREAM_NOT_STOPPED(19, "Failed to stop live tracking"),
    INVALID_DBC_FILE(20, "Invalid DBC file"),
    VBO_CONVERSION_ERROR(21, "Failed to convert VBO file");

    private final int code;
    private final String description;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<PMP4Error> getEntries() {
        return $ENTRIES;
    }

    PMP4Error(int i, String str) {
        this.code = i;
        this.description = str;
    }

    public final int getCode() {
        return this.code;
    }

    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: compiled from: PMP4Error.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/connection/pmp4/PMP4Error$Companion;", "", "<init>", "()V", "fromCode", "Lcom/piaggio/bike/connection/pmp4/PMP4Error;", "code", "", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PMP4Error fromCode(int code) {
            for (PMP4Error pMP4Error : PMP4Error.values()) {
                if (pMP4Error.getCode() == code) {
                    return pMP4Error;
                }
            }
            return null;
        }
    }
}
