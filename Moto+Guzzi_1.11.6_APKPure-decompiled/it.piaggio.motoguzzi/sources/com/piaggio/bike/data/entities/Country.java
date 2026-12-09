package com.piaggio.bike.data.entities;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Pojo.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000b\u0010\fJ\n\u0010\u0016\u001a\u00020\u0005H\u0096\u0080\u0004J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003JW\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0083\u0004J\n\u0010#\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010¨\u0006$"}, d2 = {"Lcom/piaggio/bike/data/entities/Country;", "Ljava/io/Serializable;", "id", "", "code", "", "name", "legalUrl", "manualUrl", "privacyUrl", "dealerLocatorUrl", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()I", "getCode", "()Ljava/lang/String;", "getName", "getLegalUrl", "getManualUrl", "getPrivacyUrl", "getDealerLocatorUrl", "toString", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Country implements Serializable {

    @SerializedName("code")
    private final String code;

    @SerializedName("dealer_locator_website")
    private final String dealerLocatorUrl;

    @SerializedName("id")
    private final int id;

    @SerializedName("legal_url")
    private final String legalUrl;

    @SerializedName("manual_url")
    private final String manualUrl;

    @SerializedName("name")
    private final String name;

    @SerializedName("privacy_url")
    private final String privacyUrl;

    public static /* synthetic */ Country copy$default(Country country, int i, String str, String str2, String str3, String str4, String str5, String str6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = country.id;
        }
        if ((i2 & 2) != 0) {
            str = country.code;
        }
        if ((i2 & 4) != 0) {
            str2 = country.name;
        }
        if ((i2 & 8) != 0) {
            str3 = country.legalUrl;
        }
        if ((i2 & 16) != 0) {
            str4 = country.manualUrl;
        }
        if ((i2 & 32) != 0) {
            str5 = country.privacyUrl;
        }
        if ((i2 & 64) != 0) {
            str6 = country.dealerLocatorUrl;
        }
        String str7 = str5;
        String str8 = str6;
        String str9 = str4;
        String str10 = str2;
        return country.copy(i, str, str10, str3, str9, str7, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLegalUrl() {
        return this.legalUrl;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getManualUrl() {
        return this.manualUrl;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPrivacyUrl() {
        return this.privacyUrl;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDealerLocatorUrl() {
        return this.dealerLocatorUrl;
    }

    public final Country copy(int id, String code, String name, String legalUrl, String manualUrl, String privacyUrl, String dealerLocatorUrl) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(name, "name");
        return new Country(id, code, name, legalUrl, manualUrl, privacyUrl, dealerLocatorUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Country)) {
            return false;
        }
        Country country = (Country) other;
        return this.id == country.id && Intrinsics.areEqual(this.code, country.code) && Intrinsics.areEqual(this.name, country.name) && Intrinsics.areEqual(this.legalUrl, country.legalUrl) && Intrinsics.areEqual(this.manualUrl, country.manualUrl) && Intrinsics.areEqual(this.privacyUrl, country.privacyUrl) && Intrinsics.areEqual(this.dealerLocatorUrl, country.dealerLocatorUrl);
    }

    public int hashCode() {
        int iHashCode = ((((Integer.hashCode(this.id) * 31) + this.code.hashCode()) * 31) + this.name.hashCode()) * 31;
        String str = this.legalUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.manualUrl;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.privacyUrl;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.dealerLocatorUrl;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public Country(int i, String code, String name, String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(name, "name");
        this.id = i;
        this.code = code;
        this.name = name;
        this.legalUrl = str;
        this.manualUrl = str2;
        this.privacyUrl = str3;
        this.dealerLocatorUrl = str4;
    }

    public final int getId() {
        return this.id;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getName() {
        return this.name;
    }

    public final String getLegalUrl() {
        return this.legalUrl;
    }

    public final String getManualUrl() {
        return this.manualUrl;
    }

    public final String getPrivacyUrl() {
        return this.privacyUrl;
    }

    public final String getDealerLocatorUrl() {
        return this.dealerLocatorUrl;
    }

    public String toString() {
        return this.name;
    }
}
