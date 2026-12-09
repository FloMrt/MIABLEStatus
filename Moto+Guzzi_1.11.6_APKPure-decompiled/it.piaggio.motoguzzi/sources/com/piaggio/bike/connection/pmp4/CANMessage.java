package com.piaggio.bike.connection.pmp4;

import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CanMessage.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J7\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/piaggio/bike/connection/pmp4/CANMessage;", "", "name", "", "id", "", "size", "signals", "", "Lcom/piaggio/bike/connection/pmp4/CANSignal;", "<init>", "(Ljava/lang/String;IILjava/util/List;)V", "getName", "()Ljava/lang/String;", "getId", "()I", "getSize", "getSignals", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CANMessage {
    private final int id;
    private final String name;
    private final List<CANSignal> signals;
    private final int size;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CANMessage copy$default(CANMessage cANMessage, String str, int i, int i2, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = cANMessage.name;
        }
        if ((i3 & 2) != 0) {
            i = cANMessage.id;
        }
        if ((i3 & 4) != 0) {
            i2 = cANMessage.size;
        }
        if ((i3 & 8) != 0) {
            list = cANMessage.signals;
        }
        return cANMessage.copy(str, i, i2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getSize() {
        return this.size;
    }

    public final List<CANSignal> component4() {
        return this.signals;
    }

    public final CANMessage copy(String name, int id, int size, List<CANSignal> signals) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(signals, "signals");
        return new CANMessage(name, id, size, signals);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CANMessage)) {
            return false;
        }
        CANMessage cANMessage = (CANMessage) other;
        return Intrinsics.areEqual(this.name, cANMessage.name) && this.id == cANMessage.id && this.size == cANMessage.size && Intrinsics.areEqual(this.signals, cANMessage.signals);
    }

    public int hashCode() {
        return (((((this.name.hashCode() * 31) + Integer.hashCode(this.id)) * 31) + Integer.hashCode(this.size)) * 31) + this.signals.hashCode();
    }

    public String toString() {
        return "CANMessage(name=" + this.name + ", id=" + this.id + ", size=" + this.size + ", signals=" + this.signals + Constants.CLOSER;
    }

    public CANMessage(String name, int i, int i2, List<CANSignal> signals) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(signals, "signals");
        this.name = name;
        this.id = i;
        this.size = i2;
        this.signals = signals;
    }

    public final String getName() {
        return this.name;
    }

    public final int getId() {
        return this.id;
    }

    public final int getSize() {
        return this.size;
    }

    public final List<CANSignal> getSignals() {
        return this.signals;
    }
}
