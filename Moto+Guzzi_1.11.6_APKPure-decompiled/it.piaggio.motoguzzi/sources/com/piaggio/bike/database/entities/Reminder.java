package com.piaggio.bike.database.entities;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.apache.olingo.odata2.core.ep.util.XmlMetadataConstants;

/* JADX INFO: compiled from: Reminder.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0002<=B'\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0006\u00102\u001a\u00020%J\n\u00103\u001a\u00020\u0004H\u0096\u0080\u0004R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\f\"\u0004\b\u0019\u0010\u000eR\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\f\"\u0004\b\u001c\u0010\u000eR\u001e\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0086\u000e¢\u0006\u0010\n\u0002\u0010#\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010$\u001a\u00020%X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001a\u0010*\u001a\u00020\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001a\u0010/\u001a\u00020\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010,\"\u0004\b1\u0010.R\u0014\u00104\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u0010\fR\u0014\u00106\u001a\u0002078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u00109R\u0014\u0010:\u001a\u00020\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b;\u0010,¨\u0006>"}, d2 = {"Lcom/piaggio/bike/database/entities/Reminder;", "Ljava/io/Serializable;", "Lcom/piaggio/bike/database/entities/Synchronizable;", "id", "", "vehicleId", "userId", "type", "Lcom/piaggio/bike/database/entities/Reminder$Type;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/piaggio/bike/database/entities/Reminder$Type;)V", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getVehicleId", "setVehicleId", "getUserId", "setUserId", "getType", "()Lcom/piaggio/bike/database/entities/Reminder$Type;", "setType", "(Lcom/piaggio/bike/database/entities/Reminder$Type;)V", "name", "getName", "setName", "notes", "getNotes", "setNotes", "dueDate", "", "getDueDate", "()Ljava/lang/Long;", "setDueDate", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "done", "", "getDone", "()Z", "setDone", "(Z)V", "timestamp", "getTimestamp", "()J", "setTimestamp", "(J)V", "updateTimestamp", "getUpdateTimestamp", "setUpdateTimestamp", "isExpired", "toString", "syncId", "getSyncId", "syncType", "Lcom/piaggio/bike/database/entities/Synchronizable$Type;", "getSyncType", "()Lcom/piaggio/bike/database/entities/Synchronizable$Type;", "syncTimestampSec", "getSyncTimestampSec", XmlMetadataConstants.EDM_TYPE, "TypeConv", "database_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Reminder implements Serializable, Synchronizable {
    private boolean done;
    private Long dueDate;
    private String id;
    private String name;
    private String notes;
    private long timestamp;
    private Type type;
    private long updateTimestamp;
    private String userId;
    private String vehicleId;

    public Reminder(String id, String vehicleId, String userId, Type type) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(vehicleId, "vehicleId");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(type, "type");
        this.id = id;
        this.vehicleId = vehicleId;
        this.userId = userId;
        this.type = type;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.timestamp = jCurrentTimeMillis;
        this.updateTimestamp = jCurrentTimeMillis;
    }

    public final String getId() {
        return this.id;
    }

    public final void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public final String getVehicleId() {
        return this.vehicleId;
    }

    public final void setVehicleId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.vehicleId = str;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final void setUserId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.userId = str;
    }

    public final Type getType() {
        return this.type;
    }

    public final void setType(Type type) {
        Intrinsics.checkNotNullParameter(type, "<set-?>");
        this.type = type;
    }

    public final String getName() {
        return this.name;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final String getNotes() {
        return this.notes;
    }

    public final void setNotes(String str) {
        this.notes = str;
    }

    public final Long getDueDate() {
        return this.dueDate;
    }

    public final void setDueDate(Long l) {
        this.dueDate = l;
    }

    public final boolean getDone() {
        return this.done;
    }

    public final void setDone(boolean z) {
        this.done = z;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final void setTimestamp(long j) {
        this.timestamp = j;
    }

    public final long getUpdateTimestamp() {
        return this.updateTimestamp;
    }

    public final void setUpdateTimestamp(long j) {
        this.updateTimestamp = j;
    }

    public final boolean isExpired() {
        Long l = this.dueDate;
        return (l != null ? l.longValue() : Long.MAX_VALUE) < System.currentTimeMillis();
    }

    public String toString() {
        return "id: " + this.id + ", name: " + this.name + ", userId: " + this.userId + ", vehicleId: " + this.vehicleId + ", dueDate: " + this.dueDate + ", type: " + this.type + ", done: " + this.done;
    }

    /* JADX INFO: compiled from: Reminder.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/piaggio/bike/database/entities/Reminder$Type;", "", "code", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getCode", "()Ljava/lang/String;", "INSURANCE", "MAINTENANCE", "TAX", "NAVIGATOR_LICENSE", "OTHER", "database_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Type {
        INSURANCE("insurance"),
        MAINTENANCE("maintenance"),
        TAX(FirebaseAnalytics.Param.TAX),
        NAVIGATOR_LICENSE("naviLicense"),
        OTHER("other");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String code;

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        Type(String str) {
            this.code = str;
        }

        public final String getCode() {
            return this.code;
        }
    }

    /* JADX INFO: compiled from: Reminder.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0007¨\u0006\n"}, d2 = {"Lcom/piaggio/bike/database/entities/Reminder$TypeConv;", "", "<init>", "()V", "toType", "Lcom/piaggio/bike/database/entities/Reminder$Type;", "code", "", "toString", "status", "database_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class TypeConv {
        public final Type toType(String code) {
            Intrinsics.checkNotNullParameter(code, "code");
            for (Type type : Type.values()) {
                if (Intrinsics.areEqual(type.getCode(), code)) {
                    return type;
                }
            }
            return null;
        }

        public final String toString(Type status) {
            Intrinsics.checkNotNullParameter(status, "status");
            return status.getCode();
        }
    }

    @Override // com.piaggio.bike.database.entities.Synchronizable
    public String getSyncId() {
        return this.id;
    }

    @Override // com.piaggio.bike.database.entities.Synchronizable
    public Synchronizable.Type getSyncType() {
        return Synchronizable.Type.REMINDERS;
    }

    @Override // com.piaggio.bike.database.entities.Synchronizable
    public long getSyncTimestampSec() {
        return this.updateTimestamp / ((long) 1000);
    }
}
