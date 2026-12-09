package com.piaggio.bike.data.entities;

import android.os.Parcel;
import android.os.Parcelable;
import com.gigya.android.sdk.ui.plugin.PluginAuthEventDef;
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

/* JADX INFO: compiled from: Pojo.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u00011B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\n¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dJ\u000e\u0010\u001e\u001a\u00020\u00172\u0006\u0010\t\u001a\u00020\u0006J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0006HÆ\u0003J\t\u0010\"\u001a\u00020\u0006HÆ\u0003J\t\u0010#\u001a\u00020\u0006HÆ\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00060\nHÆ\u0003JK\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\nHÆ\u0001J\u0006\u0010&\u001a\u00020\u0003J\u0014\u0010'\u001a\u00020\u00172\b\u0010(\u001a\u0004\u0018\u00010)HÖ\u0083\u0004J\n\u0010*\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010+\u001a\u00020\u0006HÖ\u0081\u0004J\u0016\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u0003R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0016\u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001a\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0019¨\u00062"}, d2 = {"Lcom/piaggio/bike/data/entities/HomeMenuItem;", "Landroid/os/Parcelable;", "id", "", "menuOrder", "sectionName", "", "localizedStringKey", "iconName", "appState", "", "<init>", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getId", "()I", "getMenuOrder", "getSectionName", "()Ljava/lang/String;", "getLocalizedStringKey", "getIconName", "getAppState", "()Ljava/util/List;", "showBadge", "", "getShowBadge", "()Z", "showRightArrow", "getShowRightArrow", "getAppSection", "Lcom/piaggio/bike/data/entities/HomeMenuItem$AppSection;", "hasPermission", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "AppSection", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class HomeMenuItem implements Parcelable {
    public static final Parcelable.Creator<HomeMenuItem> CREATOR = new Creator();

    @SerializedName("app_state")
    private final List<String> appState;

    @SerializedName("asset_key")
    private final String iconName;

    @SerializedName("id")
    private final int id;

    @SerializedName("localized_string_key")
    private final String localizedStringKey;

    @SerializedName("menu_order")
    private final int menuOrder;

    @SerializedName("section_id")
    private final String sectionName;

    /* JADX INFO: compiled from: Pojo.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<HomeMenuItem> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final HomeMenuItem createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new HomeMenuItem(parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.createStringArrayList());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final HomeMenuItem[] newArray(int i) {
            return new HomeMenuItem[i];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HomeMenuItem copy$default(HomeMenuItem homeMenuItem, int i, int i2, String str, String str2, String str3, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = homeMenuItem.id;
        }
        if ((i3 & 2) != 0) {
            i2 = homeMenuItem.menuOrder;
        }
        if ((i3 & 4) != 0) {
            str = homeMenuItem.sectionName;
        }
        if ((i3 & 8) != 0) {
            str2 = homeMenuItem.localizedStringKey;
        }
        if ((i3 & 16) != 0) {
            str3 = homeMenuItem.iconName;
        }
        if ((i3 & 32) != 0) {
            list = homeMenuItem.appState;
        }
        String str4 = str3;
        List list2 = list;
        return homeMenuItem.copy(i, i2, str, str2, str4, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getMenuOrder() {
        return this.menuOrder;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSectionName() {
        return this.sectionName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLocalizedStringKey() {
        return this.localizedStringKey;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getIconName() {
        return this.iconName;
    }

    public final List<String> component6() {
        return this.appState;
    }

    public final HomeMenuItem copy(int id, int menuOrder, String sectionName, String localizedStringKey, String iconName, List<String> appState) {
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        Intrinsics.checkNotNullParameter(localizedStringKey, "localizedStringKey");
        Intrinsics.checkNotNullParameter(iconName, "iconName");
        Intrinsics.checkNotNullParameter(appState, "appState");
        return new HomeMenuItem(id, menuOrder, sectionName, localizedStringKey, iconName, appState);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HomeMenuItem)) {
            return false;
        }
        HomeMenuItem homeMenuItem = (HomeMenuItem) other;
        return this.id == homeMenuItem.id && this.menuOrder == homeMenuItem.menuOrder && Intrinsics.areEqual(this.sectionName, homeMenuItem.sectionName) && Intrinsics.areEqual(this.localizedStringKey, homeMenuItem.localizedStringKey) && Intrinsics.areEqual(this.iconName, homeMenuItem.iconName) && Intrinsics.areEqual(this.appState, homeMenuItem.appState);
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.id) * 31) + Integer.hashCode(this.menuOrder)) * 31) + this.sectionName.hashCode()) * 31) + this.localizedStringKey.hashCode()) * 31) + this.iconName.hashCode()) * 31) + this.appState.hashCode();
    }

    public String toString() {
        return "HomeMenuItem(id=" + this.id + ", menuOrder=" + this.menuOrder + ", sectionName=" + this.sectionName + ", localizedStringKey=" + this.localizedStringKey + ", iconName=" + this.iconName + ", appState=" + this.appState + Constants.CLOSER;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.id);
        dest.writeInt(this.menuOrder);
        dest.writeString(this.sectionName);
        dest.writeString(this.localizedStringKey);
        dest.writeString(this.iconName);
        dest.writeStringList(this.appState);
    }

    public HomeMenuItem(int i, int i2, String sectionName, String localizedStringKey, String iconName, List<String> appState) {
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        Intrinsics.checkNotNullParameter(localizedStringKey, "localizedStringKey");
        Intrinsics.checkNotNullParameter(iconName, "iconName");
        Intrinsics.checkNotNullParameter(appState, "appState");
        this.id = i;
        this.menuOrder = i2;
        this.sectionName = sectionName;
        this.localizedStringKey = localizedStringKey;
        this.iconName = iconName;
        this.appState = appState;
    }

    public final int getId() {
        return this.id;
    }

    public final int getMenuOrder() {
        return this.menuOrder;
    }

    public final String getSectionName() {
        return this.sectionName;
    }

    public final String getLocalizedStringKey() {
        return this.localizedStringKey;
    }

    public final String getIconName() {
        return this.iconName;
    }

    public final List<String> getAppState() {
        return this.appState;
    }

    public final boolean getShowBadge() {
        return getAppSection() == AppSection.NAVIGATOR_SUBSCRIPTION;
    }

    public final boolean getShowRightArrow() {
        return getAppSection() != AppSection.LOGOUT;
    }

    public final AppSection getAppSection() {
        return AppSection.INSTANCE.findAppSection(this.sectionName);
    }

    public final boolean hasPermission(String appState) {
        Intrinsics.checkNotNullParameter(appState, "appState");
        return this.appState.contains(appState);
    }

    /* JADX INFO: compiled from: Pojo.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\b\u0086\u0081\u0002\u0018\u0000 \u00182\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0018B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u0019"}, d2 = {"Lcom/piaggio/bike/data/entities/HomeMenuItem$AppSection;", "", "sectionId", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getSectionId", "()Ljava/lang/String;", "HOME", "FUN", "STATISTICS", "USER_PROFILE", "VEHICLE_MANAGEMENT", "DEVICE_MANAGEMENT", "DEALER_LOCATOR", "INFORMATIVE", "NOTIFICATIONS", CodePackage.REMINDERS, "SETTINGS", "CONTACTS", "SYNC", "NAVIGATOR_SUBSCRIPTION", "VEHICLE_FEATURES", "LOGOUT", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum AppSection {
        HOME("homepage"),
        FUN("fun"),
        STATISTICS("statistics"),
        USER_PROFILE("profile"),
        VEHICLE_MANAGEMENT("vehicles"),
        DEVICE_MANAGEMENT("devices"),
        DEALER_LOCATOR("dealerLocator"),
        INFORMATIVE("terms_privacy"),
        NOTIFICATIONS("notifications"),
        REMINDERS("reminders"),
        SETTINGS("settings"),
        CONTACTS("contacts"),
        SYNC("sync"),
        NAVIGATOR_SUBSCRIPTION("navigator_subscription"),
        VEHICLE_FEATURES("vehicle_features"),
        LOGOUT(PluginAuthEventDef.LOGOUT);

        private final String sectionId;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        @JvmStatic
        public static final AppSection findAppSection(String str) {
            return INSTANCE.findAppSection(str);
        }

        public static EnumEntries<AppSection> getEntries() {
            return $ENTRIES;
        }

        AppSection(String str) {
            this.sectionId = str;
        }

        public final String getSectionId() {
            return this.sectionId;
        }

        /* JADX INFO: compiled from: Pojo.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/data/entities/HomeMenuItem$AppSection$Companion;", "", "<init>", "()V", "findAppSection", "Lcom/piaggio/bike/data/entities/HomeMenuItem$AppSection;", "sectionId", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            @JvmStatic
            public final AppSection findAppSection(String sectionId) {
                Intrinsics.checkNotNullParameter(sectionId, "sectionId");
                for (AppSection appSection : AppSection.values()) {
                    if (appSection.getSectionId().equals(sectionId)) {
                        return appSection;
                    }
                }
                return null;
            }
        }
    }
}
