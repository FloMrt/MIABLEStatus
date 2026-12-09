package com.piaggio.bike.connection.pmp4;

import com.hella.pmp3lib.BLE;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PMP4CommandEntry.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012B\b\u0002\u0010\b\u001a<\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0015\u0012\u0013\u0018\u00010\u0005¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\tj\u0004\u0018\u0001`\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003JC\u0010\u001e\u001a<\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0015\u0012\u0013\u0018\u00010\u0005¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\tj\u0004\u0018\u0001`\u0010HÆ\u0003Jo\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072B\b\u0002\u0010\b\u001a<\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0015\u0012\u0013\u0018\u00010\u0005¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\tj\u0004\u0018\u0001`\u0010HÆ\u0001J\u0014\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010#\u001a\u00020$HÖ\u0081\u0004J\n\u0010%\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018RK\u0010\b\u001a<\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0015\u0012\u0013\u0018\u00010\u0005¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\tj\u0004\u0018\u0001`\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006&"}, d2 = {"Lcom/piaggio/bike/connection/pmp4/PMP4CommandEntry;", "", BLE.MusicManagement.NAME, "Lcom/piaggio/bike/connection/pmp4/PMP4Command;", "extraString", "", "data", "", "callback", "Lkotlin/Function2;", "Lcom/piaggio/bike/connection/pmp4/PMP4Error;", "Lkotlin/ParameterName;", "name", "error", "response", "", "Lcom/piaggio/bike/connection/pmp4/PMP4Callback;", "<init>", "(Lcom/piaggio/bike/connection/pmp4/PMP4Command;Ljava/lang/String;[BLkotlin/jvm/functions/Function2;)V", "getCommand", "()Lcom/piaggio/bike/connection/pmp4/PMP4Command;", "getExtraString", "()Ljava/lang/String;", "getData", "()[B", "getCallback", "()Lkotlin/jvm/functions/Function2;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PMP4CommandEntry {
    private final Function2<PMP4Error, String, Unit> callback;
    private final PMP4Command command;
    private final byte[] data;
    private final String extraString;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PMP4CommandEntry copy$default(PMP4CommandEntry pMP4CommandEntry, PMP4Command pMP4Command, String str, byte[] bArr, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            pMP4Command = pMP4CommandEntry.command;
        }
        if ((i & 2) != 0) {
            str = pMP4CommandEntry.extraString;
        }
        if ((i & 4) != 0) {
            bArr = pMP4CommandEntry.data;
        }
        if ((i & 8) != 0) {
            function2 = pMP4CommandEntry.callback;
        }
        return pMP4CommandEntry.copy(pMP4Command, str, bArr, function2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PMP4Command getCommand() {
        return this.command;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getExtraString() {
        return this.extraString;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final byte[] getData() {
        return this.data;
    }

    public final Function2<PMP4Error, String, Unit> component4() {
        return this.callback;
    }

    public final PMP4CommandEntry copy(PMP4Command command, String extraString, byte[] data, Function2<? super PMP4Error, ? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(command, "command");
        return new PMP4CommandEntry(command, extraString, data, callback);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PMP4CommandEntry)) {
            return false;
        }
        PMP4CommandEntry pMP4CommandEntry = (PMP4CommandEntry) other;
        return this.command == pMP4CommandEntry.command && Intrinsics.areEqual(this.extraString, pMP4CommandEntry.extraString) && Intrinsics.areEqual(this.data, pMP4CommandEntry.data) && Intrinsics.areEqual(this.callback, pMP4CommandEntry.callback);
    }

    public int hashCode() {
        int iHashCode = this.command.hashCode() * 31;
        String str = this.extraString;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        byte[] bArr = this.data;
        int iHashCode3 = (iHashCode2 + (bArr == null ? 0 : Arrays.hashCode(bArr))) * 31;
        Function2<PMP4Error, String, Unit> function2 = this.callback;
        return iHashCode3 + (function2 != null ? function2.hashCode() : 0);
    }

    public String toString() {
        return "PMP4CommandEntry(command=" + this.command + ", extraString=" + this.extraString + ", data=" + Arrays.toString(this.data) + ", callback=" + this.callback + Constants.CLOSER;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PMP4CommandEntry(PMP4Command command, String str, byte[] bArr, Function2<? super PMP4Error, ? super String, Unit> function2) {
        Intrinsics.checkNotNullParameter(command, "command");
        this.command = command;
        this.extraString = str;
        this.data = bArr;
        this.callback = function2;
    }

    public /* synthetic */ PMP4CommandEntry(PMP4Command pMP4Command, String str, byte[] bArr, Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(pMP4Command, str, bArr, (i & 8) != 0 ? null : function2);
    }

    public final PMP4Command getCommand() {
        return this.command;
    }

    public final String getExtraString() {
        return this.extraString;
    }

    public final byte[] getData() {
        return this.data;
    }

    public final Function2<PMP4Error, String, Unit> getCallback() {
        return this.callback;
    }
}
