package com.piaggio.bike.connection.pmp4;

import com.hella.pmp3lib.BLE;
import javax.ws.rs.HttpMethod;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'REAL_ON' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: PMP4Command.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b-\b\u0086\u0081\u0002\u0018\u0000 32\b\u0012\u0004\u0012\u00020\u00000\u0001:\u00013BU\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\u0014\"\u0004\b\u0017\u0010\u0016R\u001a\u0010\t\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u0014\"\u0004\b\u0018\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0014R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u001a\u0010\r\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u0016j\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2¨\u00064"}, d2 = {"Lcom/piaggio/bike/connection/pmp4/PMP4Command;", "", BLE.MusicManagement.NAME, "", "bufferSize", "", "isPrimaryCommand", "", "isFtpCommand", "isIapCommand", "successMessage", "isMultiResponseCommand", "description", "expectsBinaryResponse", "<init>", "(Ljava/lang/String;ILjava/lang/String;IZZZLjava/lang/String;ZLjava/lang/String;Z)V", "getCommand", "()Ljava/lang/String;", "getBufferSize", "()I", "()Z", "setPrimaryCommand", "(Z)V", "setFtpCommand", "setIapCommand", "getSuccessMessage", "getDescription", "getExpectsBinaryResponse", "setExpectsBinaryResponse", "REAL_ON", "REAL_OFF", "TIMESET", "NAV", "FTP", "HELP", "QUIT_FTP", "QUIT_IAP", "STAT", "STORE", "STORE_CONTENT", "LIST", HttpMethod.DELETE, "RETRIEVE", "RETRIEVE_TEXT", "VEHICLE", "IAP", "VIN", "DBS", "SEED", "KEY", "SETDBS", "Companion", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PMP4Command {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PMP4Command[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final PMP4Command FTP;
    public static final PMP4Command HELP;
    public static final PMP4Command IAP;
    public static final PMP4Command KEY;
    public static final PMP4Command NAV;
    public static final PMP4Command QUIT_FTP;
    public static final PMP4Command QUIT_IAP;
    public static final PMP4Command REAL_OFF;
    public static final PMP4Command REAL_ON;
    public static final PMP4Command SETDBS;
    public static final PMP4Command STAT;
    public static final PMP4Command STORE;
    public static final PMP4Command TIMESET;
    public static final PMP4Command VIN;
    private final int bufferSize;
    private final String command;
    private final String description;
    private boolean expectsBinaryResponse;
    private boolean isFtpCommand;
    private boolean isIapCommand;
    private final boolean isMultiResponseCommand;
    private boolean isPrimaryCommand;
    private final String successMessage;
    public static final PMP4Command STORE_CONTENT = new PMP4Command("STORE_CONTENT", 10, "STOR", 1024, false, true, false, String.valueOf(FTPResponseCode.FILE_ACTION_OKAY.getCode()), false, "Uploads a file to the PMP4 device for storage", false, 256, null);
    public static final PMP4Command LIST = new PMP4Command("LIST", 11, "LIST", 1024, false, true, false, FTPResponseCode.FILE_ACTION_OKAY.getDescription(), true, "Get a list of files stored on the PMP4 device", false, 256, null);
    public static final PMP4Command DELETE = new PMP4Command(HttpMethod.DELETE, 12, "DELE", 1024, false, true, false, FTPResponseCode.COMMAND_OKAY.getDescription(), false, "Delete a file on the PMP4 device", false, 256, null);
    public static final PMP4Command RETRIEVE = new PMP4Command("RETRIEVE", 13, "RETR", 2000, false, true, false, FTPResponseCode.FILE_ACTION_OKAY.getDescription(), false, "Retrieve a file on the PMP4 device", true);
    public static final PMP4Command RETRIEVE_TEXT = new PMP4Command("RETRIEVE_TEXT", 14, "RETR", 2000, false, true, false, FTPResponseCode.FILE_ACTION_OKAY.getDescription(), false, "Retrieve a file on the PMP4 device", false);
    public static final PMP4Command VEHICLE = new PMP4Command("VEHICLE", 15, "VEHICLE", 512, true, false, false, "", false, "Get the vehicle Information", true);
    public static final PMP4Command DBS = new PMP4Command("DBS", 18, "PPUCFG GET", 512, false, false, true, "", false, "Get the bike PPUCFG state", true);
    public static final PMP4Command SEED = new PMP4Command("SEED", 19, "SEED", 512, false, false, true, "", false, "Get a seed for feature unlock", true);

    private static final /* synthetic */ PMP4Command[] $values() {
        return new PMP4Command[]{REAL_ON, REAL_OFF, TIMESET, NAV, FTP, HELP, QUIT_FTP, QUIT_IAP, STAT, STORE, STORE_CONTENT, LIST, DELETE, RETRIEVE, RETRIEVE_TEXT, VEHICLE, IAP, VIN, DBS, SEED, KEY, SETDBS};
    }

    public static EnumEntries<PMP4Command> getEntries() {
        return $ENTRIES;
    }

    public static PMP4Command valueOf(String str) {
        return (PMP4Command) Enum.valueOf(PMP4Command.class, str);
    }

    public static PMP4Command[] values() {
        return (PMP4Command[]) $VALUES.clone();
    }

    private PMP4Command(String str, int i, String str2, int i2, boolean z, boolean z2, boolean z3, String str3, boolean z4, String str4, boolean z5) {
        super(str, i);
        this.command = str2;
        this.bufferSize = i2;
        this.isPrimaryCommand = z;
        this.isFtpCommand = z2;
        this.isIapCommand = z3;
        this.successMessage = str3;
        this.isMultiResponseCommand = z4;
        this.description = str4;
        this.expectsBinaryResponse = z5;
    }

    /* synthetic */ PMP4Command(String str, int i, String str2, int i2, boolean z, boolean z2, boolean z3, String str3, boolean z4, String str4, boolean z5, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, str2, i2, z, z2, z3, str3, z4, str4, (i3 & 256) != 0 ? false : z5);
    }

    public final String getCommand() {
        return this.command;
    }

    public final int getBufferSize() {
        return this.bufferSize;
    }

    /* JADX INFO: renamed from: isPrimaryCommand, reason: from getter */
    public final boolean getIsPrimaryCommand() {
        return this.isPrimaryCommand;
    }

    public final void setPrimaryCommand(boolean z) {
        this.isPrimaryCommand = z;
    }

    /* JADX INFO: renamed from: isFtpCommand, reason: from getter */
    public final boolean getIsFtpCommand() {
        return this.isFtpCommand;
    }

    public final void setFtpCommand(boolean z) {
        this.isFtpCommand = z;
    }

    /* JADX INFO: renamed from: isIapCommand, reason: from getter */
    public final boolean getIsIapCommand() {
        return this.isIapCommand;
    }

    public final void setIapCommand(boolean z) {
        this.isIapCommand = z;
    }

    public final String getSuccessMessage() {
        return this.successMessage;
    }

    /* JADX INFO: renamed from: isMultiResponseCommand, reason: from getter */
    public final boolean getIsMultiResponseCommand() {
        return this.isMultiResponseCommand;
    }

    public final String getDescription() {
        return this.description;
    }

    public final boolean getExpectsBinaryResponse() {
        return this.expectsBinaryResponse;
    }

    public final void setExpectsBinaryResponse(boolean z) {
        this.expectsBinaryResponse = z;
    }

    static {
        boolean z = false;
        REAL_ON = new PMP4Command("REAL_ON", 0, "REAL ON", 1024, true, false, z, PMP4Response.COMMAND_SUCCESS.getMessage(), false, "Starts live data streaming from PMP4 to smartphone", false, 256, null);
        boolean z2 = false;
        REAL_OFF = new PMP4Command("REAL_OFF", 1, "REAL OFF", 512, true, z, z2, PMP4Response.COMMAND_SUCCESS.getMessage(), false, "Stops live data streaming from PMP4 to smartphone", false, 256, null);
        boolean z3 = false;
        TIMESET = new PMP4Command("TIMESET", 2, "TIMESET ", 512, true, z2, z3, PMP4Response.COMMAND_SUCCESS.getMessage(), false, "Sets the time for the bike, formatted <YEARMONTHDAY-HOUR-MIN-SEC>", false, 256, null);
        boolean z4 = false;
        NAV = new PMP4Command("NAV", 3, "NAVI", 512, true, z3, z4, null, false, "Send navigation data from smartphone to PMP4", false, 256, null);
        boolean z5 = false;
        FTP = new PMP4Command("FTP", 4, "FTP", 512, true, z4, z5, PMP4Response.COMMAND_SUCCESS.getMessage(), false, "Enters FTP mode for file transfer", false, 256, null);
        boolean z6 = false;
        HELP = new PMP4Command("HELP", 5, "HELP", 2048, true, z5, z6, PMP4Response.COMMAND_SUCCESS.getMessage(), false, "Requests the list of available FTP commands (only in FTP mode)", false, 256, null);
        boolean z7 = false;
        QUIT_FTP = new PMP4Command("QUIT_FTP", 6, "QUIT", 512, true, z6, z7, FTPResponseCode.SERVICE_READY.getDescription(), false, "Exits FTP/IAP mode and returns to normal mode", false, 256, null);
        boolean z8 = false;
        QUIT_IAP = new PMP4Command("QUIT_IAP", 7, "QUIT", 512, true, z7, z8, PMP4Response.COMMAND_SUCCESS.getMessage(), false, "Exits FTP/IAP mode and returns to normal mode", false, 256, null);
        STAT = new PMP4Command("STAT", 8, "STAT", 512, true, z8, false, PMP4Response.COMMAND_SUCCESS.getMessage(), false, "Exits FTP/IAP mode and returns to normal mode", false, 256, null);
        STORE = new PMP4Command("STORE", 9, "STOR", 1024, z8, true, false, String.valueOf(FTPResponseCode.FILE_STATUS_OKAY.getCode()), false, "Uploads a file to the PMP4 device for storage", false, 256, null);
        boolean z9 = false;
        boolean z10 = false;
        IAP = new PMP4Command("IAP", 16, "IAP", 512, true, z9, z10, PMP4Response.COMMAND_SUCCESS.getMessage(), false, "Enters the IAP manager for feature unlock", false, 256, null);
        VIN = new PMP4Command("VIN", 17, "VIN GET", 512, z9, z10, true, "", false, "Get the bike vin number", false, 256, null);
        boolean z11 = false;
        KEY = new PMP4Command("KEY", 20, "KEY ", 512, false, z11, true, PMP4Response.COMMAND_SUCCESS.getMessage(), false, "Send a key for feature unlock", false, 256, null);
        SETDBS = new PMP4Command("SETDBS", 21, "PPUCFG ", 512, z11, false, true, PMP4Response.COMMAND_SUCCESS.getMessage(), false, "Set the bike PPUCFG state value", false, 256, null);
        PMP4Command[] pMP4CommandArr$values = $values();
        $VALUES = pMP4CommandArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(pMP4CommandArr$values);
        INSTANCE = new Companion(null);
    }

    /* JADX INFO: compiled from: PMP4Command.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/connection/pmp4/PMP4Command$Companion;", "", "<init>", "()V", "fromCommand", "Lcom/piaggio/bike/connection/pmp4/PMP4Command;", BLE.MusicManagement.NAME, "", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PMP4Command fromCommand(String command) {
            Intrinsics.checkNotNullParameter(command, "command");
            for (PMP4Command pMP4Command : PMP4Command.values()) {
                if (StringsKt.equals(pMP4Command.getCommand(), command, true)) {
                    return pMP4Command;
                }
            }
            return null;
        }
    }
}
