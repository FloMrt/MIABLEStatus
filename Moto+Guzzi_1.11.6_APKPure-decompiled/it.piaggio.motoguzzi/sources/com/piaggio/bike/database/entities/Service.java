package com.piaggio.bike.database.entities;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Service.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 :2\u00020\u00012\u00020\u0002:\u0001:BU\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\n\u0010,\u001a\u00020\u0004H\u0096\u0080\u0004R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\t\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u001bR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0011\"\u0004\b\u001f\u0010\u0013R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0011\"\u0004\b!\u0010\u0013R\u001a\u0010\f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0011\"\u0004\b#\u0010\u0013R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0011\"\u0004\b%\u0010\u0013R\u001a\u0010&\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0019\"\u0004\b(\u0010\u001bR\u001a\u0010)\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0019\"\u0004\b+\u0010\u001bR\u0014\u0010-\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010\u0011R\u0014\u0010/\u001a\u0002008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u00102R\u0014\u00103\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u0010\u0019R!\u00105\u001a\u0012\u0012\u0004\u0012\u00020\u000406j\b\u0012\u0004\u0012\u00020\u0004`78F¢\u0006\u0006\u001a\u0004\b8\u00109¨\u0006;"}, d2 = {"Lcom/piaggio/bike/database/entities/Service;", "Ljava/io/Serializable;", "Lcom/piaggio/bike/database/entities/Synchronizable;", "vehicleId", "", "planId", "userId", "km", "", "date", "dealerId", "dealerName", "operations", "notes", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getVehicleId", "()Ljava/lang/String;", "setVehicleId", "(Ljava/lang/String;)V", "getPlanId", "setPlanId", "getUserId", "setUserId", "getKm", "()J", "setKm", "(J)V", "getDate", "setDate", "getDealerId", "setDealerId", "getDealerName", "setDealerName", "getOperations", "setOperations", "getNotes", "setNotes", "timestamp", "getTimestamp", "setTimestamp", "updateTimestamp", "getUpdateTimestamp", "setUpdateTimestamp", "toString", "syncId", "getSyncId", "syncType", "Lcom/piaggio/bike/database/entities/Synchronizable$Type;", "getSyncType", "()Lcom/piaggio/bike/database/entities/Synchronizable$Type;", "syncTimestampSec", "getSyncTimestampSec", "operationsAsSet", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "getOperationsAsSet", "()Ljava/util/HashSet;", "Companion", "database_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Service implements Serializable, Synchronizable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private long date;
    private String dealerId;
    private String dealerName;
    private long km;
    private String notes;
    private String operations;
    private String planId;
    private long timestamp;
    private long updateTimestamp;
    private String userId;
    private String vehicleId;

    public Service(String vehicleId, String planId, String userId, long j, long j2, String str, String str2, String operations, String str3) {
        Intrinsics.checkNotNullParameter(vehicleId, "vehicleId");
        Intrinsics.checkNotNullParameter(planId, "planId");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(operations, "operations");
        this.vehicleId = vehicleId;
        this.planId = planId;
        this.userId = userId;
        this.km = j;
        this.date = j2;
        this.dealerId = str;
        this.dealerName = str2;
        this.operations = operations;
        this.notes = str3;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.timestamp = jCurrentTimeMillis;
        this.updateTimestamp = jCurrentTimeMillis;
    }

    public final String getVehicleId() {
        return this.vehicleId;
    }

    public final void setVehicleId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.vehicleId = str;
    }

    public final String getPlanId() {
        return this.planId;
    }

    public final void setPlanId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.planId = str;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final void setUserId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.userId = str;
    }

    public final long getKm() {
        return this.km;
    }

    public final void setKm(long j) {
        this.km = j;
    }

    public final long getDate() {
        return this.date;
    }

    public final void setDate(long j) {
        this.date = j;
    }

    public final String getDealerId() {
        return this.dealerId;
    }

    public final void setDealerId(String str) {
        this.dealerId = str;
    }

    public final String getDealerName() {
        return this.dealerName;
    }

    public final void setDealerName(String str) {
        this.dealerName = str;
    }

    public final String getOperations() {
        return this.operations;
    }

    public final void setOperations(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.operations = str;
    }

    public final String getNotes() {
        return this.notes;
    }

    public final void setNotes(String str) {
        this.notes = str;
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

    public String toString() {
        return "vehicleId: " + this.vehicleId + ", planId: " + this.planId + ", km: " + this.km + ", date: " + this.date + ", dealerId: " + this.dealerId + ", dealerName: " + this.dealerName + ", operations: " + this.operations;
    }

    /* JADX INFO: compiled from: Service.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007J\u001e\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u00050\tj\b\u0012\u0004\u0012\u00020\u0005`\n2\u0006\u0010\u000b\u001a\u00020\u0005¨\u0006\f"}, d2 = {"Lcom/piaggio/bike/database/entities/Service$Companion;", "", "<init>", "()V", "operationListAsString", "", "operationList", "", "operationStringAsSet", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "data", "database_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String operationListAsString(List<String> operationList) {
            Intrinsics.checkNotNullParameter(operationList, "operationList");
            return CollectionsKt.joinToString$default(operationList, ",", null, null, 0, null, null, 62, null);
        }

        public final HashSet<String> operationStringAsSet(String data) {
            Intrinsics.checkNotNullParameter(data, "data");
            HashSet<String> hashSet = new HashSet<>();
            Iterator it2 = StringsKt.split$default((CharSequence) data, new String[]{","}, false, 0, 6, (Object) null).iterator();
            while (it2.hasNext()) {
                hashSet.add((String) it2.next());
            }
            return hashSet;
        }
    }

    @Override // com.piaggio.bike.database.entities.Synchronizable
    public String getSyncId() {
        return this.userId + "_" + this.vehicleId + "_" + this.planId;
    }

    @Override // com.piaggio.bike.database.entities.Synchronizable
    public Synchronizable.Type getSyncType() {
        return Synchronizable.Type.SERVICE;
    }

    @Override // com.piaggio.bike.database.entities.Synchronizable
    public long getSyncTimestampSec() {
        return this.updateTimestamp / ((long) 1000);
    }

    public final HashSet<String> getOperationsAsSet() {
        return INSTANCE.operationStringAsSet(this.operations);
    }
}
