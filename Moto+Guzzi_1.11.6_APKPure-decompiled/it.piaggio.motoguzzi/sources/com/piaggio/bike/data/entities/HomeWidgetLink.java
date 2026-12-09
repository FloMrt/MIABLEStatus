package com.piaggio.bike.data.entities;

import com.facebook.appevents.UserDataStore;
import com.google.gson.annotations.SerializedName;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.logging.LogFactory;

/* JADX INFO: compiled from: Pojo.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003Je\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0014\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010'\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010(\u001a\u00020\u0005HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0016\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0016\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0016\u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0016\u0010\u000b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0016\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006)"}, d2 = {"Lcom/piaggio/bike/data/entities/HomeWidgetLink;", "", "id", "", "titleKey", "", "descriptionKey", "backgroundAssetKey", "assetKey", "linkType", UserDataStore.COUNTRY, "url", LogFactory.PRIORITY_KEY, "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getId", "()I", "getTitleKey", "()Ljava/lang/String;", "getDescriptionKey", "getBackgroundAssetKey", "getAssetKey", "getLinkType", "getCountry", "getUrl", "getPriority", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class HomeWidgetLink {

    @SerializedName("asset_key")
    private final String assetKey;

    @SerializedName("bg_asset_key")
    private final String backgroundAssetKey;

    @SerializedName(UserDataStore.COUNTRY)
    private final String country;

    @SerializedName("descr_key")
    private final String descriptionKey;

    @SerializedName("id")
    private final int id;

    @SerializedName("link_type")
    private final String linkType;

    @SerializedName(LogFactory.PRIORITY_KEY)
    private final int priority;

    @SerializedName("title_key")
    private final String titleKey;

    @SerializedName("url")
    private final String url;

    public static /* synthetic */ HomeWidgetLink copy$default(HomeWidgetLink homeWidgetLink, int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = homeWidgetLink.id;
        }
        if ((i3 & 2) != 0) {
            str = homeWidgetLink.titleKey;
        }
        if ((i3 & 4) != 0) {
            str2 = homeWidgetLink.descriptionKey;
        }
        if ((i3 & 8) != 0) {
            str3 = homeWidgetLink.backgroundAssetKey;
        }
        if ((i3 & 16) != 0) {
            str4 = homeWidgetLink.assetKey;
        }
        if ((i3 & 32) != 0) {
            str5 = homeWidgetLink.linkType;
        }
        if ((i3 & 64) != 0) {
            str6 = homeWidgetLink.country;
        }
        if ((i3 & 128) != 0) {
            str7 = homeWidgetLink.url;
        }
        if ((i3 & 256) != 0) {
            i2 = homeWidgetLink.priority;
        }
        String str8 = str7;
        int i4 = i2;
        String str9 = str5;
        String str10 = str6;
        String str11 = str4;
        String str12 = str2;
        return homeWidgetLink.copy(i, str, str12, str3, str11, str9, str10, str8, i4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitleKey() {
        return this.titleKey;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDescriptionKey() {
        return this.descriptionKey;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBackgroundAssetKey() {
        return this.backgroundAssetKey;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAssetKey() {
        return this.assetKey;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getLinkType() {
        return this.linkType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCountry() {
        return this.country;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getPriority() {
        return this.priority;
    }

    public final HomeWidgetLink copy(int id, String titleKey, String descriptionKey, String backgroundAssetKey, String assetKey, String linkType, String country, String url, int priority) {
        Intrinsics.checkNotNullParameter(titleKey, "titleKey");
        Intrinsics.checkNotNullParameter(descriptionKey, "descriptionKey");
        Intrinsics.checkNotNullParameter(backgroundAssetKey, "backgroundAssetKey");
        Intrinsics.checkNotNullParameter(linkType, "linkType");
        Intrinsics.checkNotNullParameter(country, "country");
        Intrinsics.checkNotNullParameter(url, "url");
        return new HomeWidgetLink(id, titleKey, descriptionKey, backgroundAssetKey, assetKey, linkType, country, url, priority);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HomeWidgetLink)) {
            return false;
        }
        HomeWidgetLink homeWidgetLink = (HomeWidgetLink) other;
        return this.id == homeWidgetLink.id && Intrinsics.areEqual(this.titleKey, homeWidgetLink.titleKey) && Intrinsics.areEqual(this.descriptionKey, homeWidgetLink.descriptionKey) && Intrinsics.areEqual(this.backgroundAssetKey, homeWidgetLink.backgroundAssetKey) && Intrinsics.areEqual(this.assetKey, homeWidgetLink.assetKey) && Intrinsics.areEqual(this.linkType, homeWidgetLink.linkType) && Intrinsics.areEqual(this.country, homeWidgetLink.country) && Intrinsics.areEqual(this.url, homeWidgetLink.url) && this.priority == homeWidgetLink.priority;
    }

    public int hashCode() {
        int iHashCode = ((((((Integer.hashCode(this.id) * 31) + this.titleKey.hashCode()) * 31) + this.descriptionKey.hashCode()) * 31) + this.backgroundAssetKey.hashCode()) * 31;
        String str = this.assetKey;
        return ((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.linkType.hashCode()) * 31) + this.country.hashCode()) * 31) + this.url.hashCode()) * 31) + Integer.hashCode(this.priority);
    }

    public String toString() {
        return "HomeWidgetLink(id=" + this.id + ", titleKey=" + this.titleKey + ", descriptionKey=" + this.descriptionKey + ", backgroundAssetKey=" + this.backgroundAssetKey + ", assetKey=" + this.assetKey + ", linkType=" + this.linkType + ", country=" + this.country + ", url=" + this.url + ", priority=" + this.priority + Constants.CLOSER;
    }

    public HomeWidgetLink(int i, String titleKey, String descriptionKey, String backgroundAssetKey, String str, String linkType, String country, String url, int i2) {
        Intrinsics.checkNotNullParameter(titleKey, "titleKey");
        Intrinsics.checkNotNullParameter(descriptionKey, "descriptionKey");
        Intrinsics.checkNotNullParameter(backgroundAssetKey, "backgroundAssetKey");
        Intrinsics.checkNotNullParameter(linkType, "linkType");
        Intrinsics.checkNotNullParameter(country, "country");
        Intrinsics.checkNotNullParameter(url, "url");
        this.id = i;
        this.titleKey = titleKey;
        this.descriptionKey = descriptionKey;
        this.backgroundAssetKey = backgroundAssetKey;
        this.assetKey = str;
        this.linkType = linkType;
        this.country = country;
        this.url = url;
        this.priority = i2;
    }

    public final int getId() {
        return this.id;
    }

    public final String getTitleKey() {
        return this.titleKey;
    }

    public final String getDescriptionKey() {
        return this.descriptionKey;
    }

    public final String getBackgroundAssetKey() {
        return this.backgroundAssetKey;
    }

    public final String getAssetKey() {
        return this.assetKey;
    }

    public final String getLinkType() {
        return this.linkType;
    }

    public final String getCountry() {
        return this.country;
    }

    public final String getUrl() {
        return this.url;
    }

    public final int getPriority() {
        return this.priority;
    }
}
