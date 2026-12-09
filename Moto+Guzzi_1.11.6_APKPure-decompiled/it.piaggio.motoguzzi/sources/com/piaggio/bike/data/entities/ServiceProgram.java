package com.piaggio.bike.data.entities;

import android.content.Context;
import com.appdoit.utils.resources.XRResourcesUtils;
import com.google.gson.annotations.SerializedName;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: Pojo.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001aB%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/piaggio/bike/data/entities/ServiceProgram;", "Ljava/io/Serializable;", "id", "", "title", "interventionList", "", "Lcom/piaggio/bike/data/entities/ServiceProgram$Intervention;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getTitle", "getInterventionList", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Intervention", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ServiceProgram implements Serializable {

    @SerializedName("id")
    private final String id;

    @SerializedName("operations")
    private final List<Intervention> interventionList;

    @SerializedName("title")
    private final String title;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ServiceProgram copy$default(ServiceProgram serviceProgram, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = serviceProgram.id;
        }
        if ((i & 2) != 0) {
            str2 = serviceProgram.title;
        }
        if ((i & 4) != 0) {
            list = serviceProgram.interventionList;
        }
        return serviceProgram.copy(str, str2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final List<Intervention> component3() {
        return this.interventionList;
    }

    public final ServiceProgram copy(String id, String title, List<Intervention> interventionList) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(interventionList, "interventionList");
        return new ServiceProgram(id, title, interventionList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ServiceProgram)) {
            return false;
        }
        ServiceProgram serviceProgram = (ServiceProgram) other;
        return Intrinsics.areEqual(this.id, serviceProgram.id) && Intrinsics.areEqual(this.title, serviceProgram.title) && Intrinsics.areEqual(this.interventionList, serviceProgram.interventionList);
    }

    public int hashCode() {
        return (((this.id.hashCode() * 31) + this.title.hashCode()) * 31) + this.interventionList.hashCode();
    }

    public String toString() {
        return "ServiceProgram(id=" + this.id + ", title=" + this.title + ", interventionList=" + this.interventionList + Constants.CLOSER;
    }

    public ServiceProgram(String id, String title, List<Intervention> interventionList) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(interventionList, "interventionList");
        this.id = id;
        this.title = title;
        this.interventionList = interventionList;
    }

    public final String getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final List<Intervention> getInterventionList() {
        return this.interventionList;
    }

    /* JADX INFO: compiled from: Pojo.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000eJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u001b"}, d2 = {"Lcom/piaggio/bike/data/entities/ServiceProgram$Intervention;", "Ljava/io/Serializable;", "id", "", "type", "noteId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getType", "getNoteId", "getTitle", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Intervention implements Serializable {
        public static final String ADJUSTMENT = "A";
        public static final String CLEANING = "C";
        public static final String INSPECTION = "I";
        public static final String LUBRICATION = "L";
        public static final String REPLACING = "R";

        @SerializedName("id")
        private final String id;

        @SerializedName("notes_id")
        private final String noteId;

        @SerializedName("type")
        private final String type;

        public static /* synthetic */ Intervention copy$default(Intervention intervention, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = intervention.id;
            }
            if ((i & 2) != 0) {
                str2 = intervention.type;
            }
            if ((i & 4) != 0) {
                str3 = intervention.noteId;
            }
            return intervention.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getNoteId() {
            return this.noteId;
        }

        public final Intervention copy(String id, String type, String noteId) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(noteId, "noteId");
            return new Intervention(id, type, noteId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Intervention)) {
                return false;
            }
            Intervention intervention = (Intervention) other;
            return Intrinsics.areEqual(this.id, intervention.id) && Intrinsics.areEqual(this.type, intervention.type) && Intrinsics.areEqual(this.noteId, intervention.noteId);
        }

        public int hashCode() {
            return (((this.id.hashCode() * 31) + this.type.hashCode()) * 31) + this.noteId.hashCode();
        }

        public String toString() {
            return "Intervention(id=" + this.id + ", type=" + this.type + ", noteId=" + this.noteId + Constants.CLOSER;
        }

        public Intervention(String id, String type, String noteId) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(noteId, "noteId");
            this.id = id;
            this.type = type;
            this.noteId = noteId;
        }

        public final String getId() {
            return this.id;
        }

        public final String getType() {
            return this.type;
        }

        public final String getNoteId() {
            return this.noteId;
        }

        public final String getTitle(Context context) {
            String str;
            Intrinsics.checkNotNullParameter(context, "context");
            MatchResult matchResultFind$default = Regex.find$default(new Regex("(.*)(_[IRALC])"), this.id, 0, 2, null);
            if (matchResultFind$default != null) {
                MatchResult.Destructured destructured = matchResultFind$default.getDestructured();
                str = destructured.getMatch().getGroupValues().get(1);
                destructured.getMatch().getGroupValues().get(2);
            } else {
                str = this.id;
            }
            return XRResourcesUtils.INSTANCE.getStringResourceByName(context, str, this.id);
        }
    }
}
