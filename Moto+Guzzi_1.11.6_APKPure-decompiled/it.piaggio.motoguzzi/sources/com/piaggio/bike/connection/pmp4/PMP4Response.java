package com.piaggio.bike.connection.pmp4;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: PMP4Response.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/piaggio/bike/connection/pmp4/PMP4Response;", "", "message", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "COMMAND_SUCCESS", "SERVICE_UNAVAILABLE", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum PMP4Response {
    COMMAND_SUCCESS("Command ok"),
    SERVICE_UNAVAILABLE("Service not available");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String message;

    public static EnumEntries<PMP4Response> getEntries() {
        return $ENTRIES;
    }

    PMP4Response(String str) {
        this.message = str;
    }

    public final String getMessage() {
        return this.message;
    }
}
