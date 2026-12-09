package com.piaggio.bike.data.entities;

import androidx.core.app.NotificationCompat;
import com.google.android.gms.stats.CodePackage;
import com.google.gson.annotations.SerializedName;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.olingo.odata2.core.ep.util.XmlMetadataConstants;

/* JADX INFO: compiled from: Pojo.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001eB-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u0005J\b\u0010\r\u001a\u0004\u0018\u00010\u0014J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\bHÆ\u0003J7\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\bHÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u00132\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0005HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001f"}, d2 = {"Lcom/piaggio/bike/data/entities/HomeWidget;", "", "id", "", "type", "", "weight", "appState", "", "<init>", "(ILjava/lang/String;ILjava/util/List;)V", "getId", "()I", "getType", "()Ljava/lang/String;", "getWeight", "getAppState", "()Ljava/util/List;", "hasPermission", "", "Lcom/piaggio/bike/data/entities/HomeWidget$Type;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", XmlMetadataConstants.EDM_TYPE, "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class HomeWidget {

    @SerializedName("app_state")
    private final List<String> appState;

    @SerializedName("id")
    private final int id;

    @SerializedName("widget_type")
    private final String type;

    @SerializedName("weight")
    private final int weight;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HomeWidget copy$default(HomeWidget homeWidget, int i, String str, int i2, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = homeWidget.id;
        }
        if ((i3 & 2) != 0) {
            str = homeWidget.type;
        }
        if ((i3 & 4) != 0) {
            i2 = homeWidget.weight;
        }
        if ((i3 & 8) != 0) {
            list = homeWidget.appState;
        }
        return homeWidget.copy(i, str, i2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getWeight() {
        return this.weight;
    }

    public final List<String> component4() {
        return this.appState;
    }

    public final HomeWidget copy(int id, String type, int weight, List<String> appState) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(appState, "appState");
        return new HomeWidget(id, type, weight, appState);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HomeWidget)) {
            return false;
        }
        HomeWidget homeWidget = (HomeWidget) other;
        return this.id == homeWidget.id && Intrinsics.areEqual(this.type, homeWidget.type) && this.weight == homeWidget.weight && Intrinsics.areEqual(this.appState, homeWidget.appState);
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.id) * 31) + this.type.hashCode()) * 31) + Integer.hashCode(this.weight)) * 31) + this.appState.hashCode();
    }

    public String toString() {
        return "HomeWidget(id=" + this.id + ", type=" + this.type + ", weight=" + this.weight + ", appState=" + this.appState + Constants.CLOSER;
    }

    public HomeWidget(int i, String type, int i2, List<String> appState) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(appState, "appState");
        this.id = i;
        this.type = type;
        this.weight = i2;
        this.appState = appState;
    }

    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: getType, reason: collision with other method in class */
    public final String m964getType() {
        return this.type;
    }

    public final int getWeight() {
        return this.weight;
    }

    public final List<String> getAppState() {
        return this.appState;
    }

    public final boolean hasPermission(String appState) {
        Intrinsics.checkNotNullParameter(appState, "appState");
        return this.appState.contains(appState);
    }

    public final Type getType() {
        return Type.INSTANCE.findWidgetType(this.type);
    }

    /* JADX INFO: compiled from: Pojo.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0086\u0081\u0002\u0018\u0000 \u00172\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0017B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0018"}, d2 = {"Lcom/piaggio/bike/data/entities/HomeWidget$Type;", "", "type", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getType", "()Ljava/lang/String;", "WELCOME", "CONNECT", "LINK_1", "LINK_2", "LINK_3", "DEALER_LOCATOR", "NAVIGATOR", "LOCK_UNLOCK", "NEWS", "PROMO", "TIPS", CodePackage.REMINDERS, "FIND_MY_BIKE", "SERVICE_MESSAGES", "SOS_WIDGET", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Type {
        WELCOME("welcome"),
        CONNECT("connect"),
        LINK_1("link1"),
        LINK_2("link2"),
        LINK_3("link3"),
        DEALER_LOCATOR("dealerLocator"),
        NAVIGATOR("navigator"),
        LOCK_UNLOCK("lockUnlock"),
        NEWS("news"),
        PROMO(NotificationCompat.CATEGORY_PROMO),
        TIPS("tips"),
        REMINDERS("reminders"),
        FIND_MY_BIKE("findMyBike"),
        SERVICE_MESSAGES("serviceMessages"),
        SOS_WIDGET("sos");

        private final String type;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        @JvmStatic
        public static final Type findWidgetType(String str) {
            return INSTANCE.findWidgetType(str);
        }

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        Type(String str) {
            this.type = str;
        }

        public final String getType() {
            return this.type;
        }

        /* JADX INFO: compiled from: Pojo.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/data/entities/HomeWidget$Type$Companion;", "", "<init>", "()V", "findWidgetType", "Lcom/piaggio/bike/data/entities/HomeWidget$Type;", "type", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            @JvmStatic
            public final Type findWidgetType(String type) {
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
