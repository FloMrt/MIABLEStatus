package com.piaggio.bike.connection.pmp4;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.hella.pmp3lib.BLE;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: FTPResponseCode.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b0\b\u0086\u0081\u0002\u0018\u0000 42\b\u0012\u0004\u0012\u00020\u00000\u0001:\u00014B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3¨\u00065"}, d2 = {"Lcom/piaggio/bike/connection/pmp4/FTPResponseCode;", "", "code", "", "description", "", "<init>", "(Ljava/lang/String;IILjava/lang/String;)V", "getCode", "()I", "getDescription", "()Ljava/lang/String;", "RESTART_MARKER", "SERVICE_READY_IN_MINUTES", "DATA_CONNECTION_ALREADY_OPEN", "FILE_STATUS_OKAY", "COMMAND_OKAY", "COMMAND_NOT_IMPLEMENTED", "SYSTEM_STATUS", "DIRECTORY_STATUS", "FILE_STATUS", "HELP_MESSAGE", "NAME_SYSTEM_TYPE", "SERVICE_READY", "SERVICE_CLOSING_CONTROL_CONNECTION", "DATA_CONNECTION_OPEN", "CLOSING_DATA_CONNECTION", "ENTERING_PASSIVE_MODE", "USER_LOGGED_IN", "FILE_ACTION_OKAY", "PATHNAME_CREATED", "USER_NAME_OKAY_NEED_PASSWORD", "NEED_ACCOUNT_FOR_LOGIN", "FILE_ACTION_PENDING", "SERVICE_NOT_AVAILABLE", "CANNOT_OPEN_DATA_CONNECTION", "CONNECTION_CLOSED", "FILE_ACTION_NOT_TAKEN", "ACTION_ABORTED", "INSUFFICIENT_STORAGE", "COMMAND_UNRECOGNIZED", "SYNTAX_ERROR_IN_PARAMETERS", "COMMAND_NOT_IMPLEMENTED_FOR_PARAMETER", "BAD_SEQUENCE_OF_COMMANDS", "COMMAND_NOT_IMPLEMENTED_FOR_PARAMETER_2", "NOT_LOGGED_IN", "NEED_ACCOUNT_FOR_STORING_FILES", "FILE_NOT_FOUND", "PAGE_TYPE_UNKNOWN", "EXCEEDED_STORAGE_ALLOCATION", "FILE_NAME_NOT_ALLOWED", "UNKNOWN", "Companion", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum FTPResponseCode {
    RESTART_MARKER(110, "Restart marker reply."),
    SERVICE_READY_IN_MINUTES(120, "Service ready in nnn minutes."),
    DATA_CONNECTION_ALREADY_OPEN(125, "Data connection already open; transfer starting."),
    FILE_STATUS_OKAY(150, "File status okay; about to open data connection."),
    COMMAND_OKAY(200, "Command okay."),
    COMMAND_NOT_IMPLEMENTED(BLE.Interfaces.BLEOperationCallback.EVENT_ID_RUNTIME_DATA, "Command not implemented, superfluous at this site."),
    SYSTEM_STATUS(211, "System status, or system help reply."),
    DIRECTORY_STATUS(212, "Directory status."),
    FILE_STATUS(213, "File status."),
    HELP_MESSAGE(214, "Help message."),
    NAME_SYSTEM_TYPE(215, "NAME system type."),
    SERVICE_READY(220, "Service ready for new user."),
    SERVICE_CLOSING_CONTROL_CONNECTION(221, "Service closing control connection."),
    DATA_CONNECTION_OPEN(225, "Data connection open; no transfer in progress."),
    CLOSING_DATA_CONNECTION(226, "Closing data connection. Requested file action successful."),
    ENTERING_PASSIVE_MODE(227, "Entering Passive Mode."),
    USER_LOGGED_IN(230, "User logged in, proceed."),
    FILE_ACTION_OKAY(ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, "Requested file action okay, completed."),
    PATHNAME_CREATED(257, "PATHNAME created."),
    USER_NAME_OKAY_NEED_PASSWORD(331, "User name okay, need password."),
    NEED_ACCOUNT_FOR_LOGIN(332, "Need account for login."),
    FILE_ACTION_PENDING(350, "Requested file action pending further information."),
    SERVICE_NOT_AVAILABLE(421, "Service not available."),
    CANNOT_OPEN_DATA_CONNECTION(TypedValues.CycleType.TYPE_WAVE_PHASE, "Can't open data connection."),
    CONNECTION_CLOSED(426, "Connection closed; transfer aborted."),
    FILE_ACTION_NOT_TAKEN(450, "Requested file action not taken."),
    ACTION_ABORTED(451, "Requested action aborted: local error in processing."),
    INSUFFICIENT_STORAGE(452, "Requested action not taken. Insufficient storage space in system."),
    COMMAND_UNRECOGNIZED(500, "Syntax error, command unrecognized."),
    SYNTAX_ERROR_IN_PARAMETERS(TypedValues.PositionType.TYPE_TRANSITION_EASING, "Syntax error in parameters or arguments."),
    COMMAND_NOT_IMPLEMENTED_FOR_PARAMETER(TypedValues.PositionType.TYPE_DRAWPATH, "Command not implemented."),
    BAD_SEQUENCE_OF_COMMANDS(TypedValues.PositionType.TYPE_PERCENT_WIDTH, "Bad sequence of commands."),
    COMMAND_NOT_IMPLEMENTED_FOR_PARAMETER_2(TypedValues.PositionType.TYPE_PERCENT_HEIGHT, "Command not implemented for that parameter."),
    NOT_LOGGED_IN(530, "Not logged in."),
    NEED_ACCOUNT_FOR_STORING_FILES(532, "Need account for storing files."),
    FILE_NOT_FOUND(550, "Requested action not taken. File unavailable."),
    PAGE_TYPE_UNKNOWN(551, "Requested action aborted: page type unknown."),
    EXCEEDED_STORAGE_ALLOCATION(552, "Requested file action aborted: exceeded storage allocation."),
    FILE_NAME_NOT_ALLOWED(553, "Requested action not taken. File name not allowed."),
    UNKNOWN(-1, "Unknown response code.");

    private final int code;
    private final String description;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<FTPResponseCode> getEntries() {
        return $ENTRIES;
    }

    FTPResponseCode(int i, String str) {
        this.code = i;
        this.description = str;
    }

    public final int getCode() {
        return this.code;
    }

    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: compiled from: FTPResponseCode.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/connection/pmp4/FTPResponseCode$Companion;", "", "<init>", "()V", "fromCode", "Lcom/piaggio/bike/connection/pmp4/FTPResponseCode;", "code", "", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0017  */
        /* JADX WARN: Code duplicated, block: B:12:0x001a A[RETURN] */
        public final FTPResponseCode fromCode(int code) {
            for (FTPResponseCode fTPResponseCode : FTPResponseCode.values()) {
                if (fTPResponseCode.getCode() == code) {
                    if (fTPResponseCode == null) {
                        return FTPResponseCode.UNKNOWN;
                    }
                    return fTPResponseCode;
                }
            }
            fTPResponseCode = null;
            if (fTPResponseCode == null) {
                return FTPResponseCode.UNKNOWN;
            }
            return fTPResponseCode;
        }
    }
}
