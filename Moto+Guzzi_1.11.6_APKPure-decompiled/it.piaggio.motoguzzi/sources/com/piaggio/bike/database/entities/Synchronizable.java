package com.piaggio.bike.database.entities;

import com.google.android.gms.stats.CodePackage;
import com.piaggio.bike.data.backupdata.backuper.ActivityBackuper;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.olingo.odata2.core.ep.util.XmlMetadataConstants;

/* JADX INFO: compiled from: Synchronizable.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\u000eR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/database/entities/Synchronizable;", "", "syncId", "", "getSyncId", "()Ljava/lang/String;", "syncType", "Lcom/piaggio/bike/database/entities/Synchronizable$Type;", "getSyncType", "()Lcom/piaggio/bike/database/entities/Synchronizable$Type;", "syncTimestampSec", "", "getSyncTimestampSec", "()J", XmlMetadataConstants.EDM_TYPE, "database_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface Synchronizable {
    String getSyncId();

    long getSyncTimestampSec();

    Type getSyncType();

    /* JADX INFO: compiled from: Synchronizable.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, d2 = {"Lcom/piaggio/bike/database/entities/Synchronizable$Type;", "", "type", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getType", "()Ljava/lang/String;", "VEHICLES", "ACTIVITIES", CodePackage.REMINDERS, "SERVICE", "Companion", "database_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Type {
        VEHICLES("vehicles"),
        ACTIVITIES(ActivityBackuper.KEY_ACTIVITY),
        REMINDERS("scheduledEvents"),
        SERVICE("services");

        private final String type;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        Type(String str) {
            this.type = str;
        }

        public final String getType() {
            return this.type;
        }

        /* JADX INFO: compiled from: Synchronizable.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/database/entities/Synchronizable$Type$Companion;", "", "<init>", "()V", "toType", "Lcom/piaggio/bike/database/entities/Synchronizable$Type;", "type", "", "database_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final Type toType(String type) {
                Intrinsics.checkNotNullParameter(type, "type");
                for (Type type2 : Type.values()) {
                    if (Intrinsics.areEqual(type2.getType(), type)) {
                        return type2;
                    }
                }
                return null;
            }
        }
    }
}
