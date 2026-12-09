package it.dtales.aprilia.navigator.places.model;

import com.google.gson.annotations.SerializedName;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SearchResult.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b \n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u001d\u001a\u00020\u00062\b\b\u0002\u0010\u001e\u001a\u00020\bJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0006HÆ\u0003J\t\u0010\"\u001a\u00020\bHÆ\u0003J\t\u0010#\u001a\u00020\bHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0006HÆ\u0003JG\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0014\u0010&\u001a\u00020\b2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010(\u001a\u00020)HÖ\u0081\u0004J\n\u0010*\u001a\u00020\u0006HÖ\u0081\u0004R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\t\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u0017\"\u0004\b\u001a\u0010\u0019R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u0016¨\u0006+"}, d2 = {"Lit/dtales/aprilia/navigator/places/model/SearchResult;", "", "latitude", "", "longitude", "address", "", "isYourLocation", "", "isGasStation", "latnAddress", "<init>", "(DDLjava/lang/String;ZZLjava/lang/String;)V", "getLatitude", "()D", "setLatitude", "(D)V", "getLongitude", "setLongitude", "getAddress", "()Ljava/lang/String;", "setAddress", "(Ljava/lang/String;)V", "()Z", "setYourLocation", "(Z)V", "setGasStation", "getLatnAddress", "setLatnAddress", "getAddressForDashboard", "isUtf8EncodeSupport", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "navigator_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SearchResult {

    @SerializedName("address")
    private String address;
    private boolean isGasStation;
    private boolean isYourLocation;

    @SerializedName("latitude")
    private double latitude;
    private String latnAddress;

    @SerializedName("longitude")
    private double longitude;

    public static /* synthetic */ SearchResult copy$default(SearchResult searchResult, double d, double d2, String str, boolean z, boolean z2, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            d = searchResult.latitude;
        }
        double d3 = d;
        if ((i & 2) != 0) {
            d2 = searchResult.longitude;
        }
        double d4 = d2;
        if ((i & 4) != 0) {
            str = searchResult.address;
        }
        String str3 = str;
        if ((i & 8) != 0) {
            z = searchResult.isYourLocation;
        }
        return searchResult.copy(d3, d4, str3, z, (i & 16) != 0 ? searchResult.isGasStation : z2, (i & 32) != 0 ? searchResult.latnAddress : str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getLatitude() {
        return this.latitude;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getLongitude() {
        return this.longitude;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAddress() {
        return this.address;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsYourLocation() {
        return this.isYourLocation;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsGasStation() {
        return this.isGasStation;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getLatnAddress() {
        return this.latnAddress;
    }

    public final SearchResult copy(double latitude, double longitude, String address, boolean isYourLocation, boolean isGasStation, String latnAddress) {
        Intrinsics.checkNotNullParameter(address, "address");
        return new SearchResult(latitude, longitude, address, isYourLocation, isGasStation, latnAddress);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchResult)) {
            return false;
        }
        SearchResult searchResult = (SearchResult) other;
        return Double.compare(this.latitude, searchResult.latitude) == 0 && Double.compare(this.longitude, searchResult.longitude) == 0 && Intrinsics.areEqual(this.address, searchResult.address) && this.isYourLocation == searchResult.isYourLocation && this.isGasStation == searchResult.isGasStation && Intrinsics.areEqual(this.latnAddress, searchResult.latnAddress);
    }

    public int hashCode() {
        int iHashCode = ((((((((Double.hashCode(this.latitude) * 31) + Double.hashCode(this.longitude)) * 31) + this.address.hashCode()) * 31) + Boolean.hashCode(this.isYourLocation)) * 31) + Boolean.hashCode(this.isGasStation)) * 31;
        String str = this.latnAddress;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "SearchResult(latitude=" + this.latitude + ", longitude=" + this.longitude + ", address=" + this.address + ", isYourLocation=" + this.isYourLocation + ", isGasStation=" + this.isGasStation + ", latnAddress=" + this.latnAddress + Constants.CLOSER;
    }

    public SearchResult(double d, double d2, String address, boolean z, boolean z2, String str) {
        Intrinsics.checkNotNullParameter(address, "address");
        this.latitude = d;
        this.longitude = d2;
        this.address = address;
        this.isYourLocation = z;
        this.isGasStation = z2;
        this.latnAddress = str;
    }

    public /* synthetic */ SearchResult(double d, double d2, String str, boolean z, boolean z2, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(d, d2, str, (i & 8) != 0 ? false : z, (i & 16) != 0 ? false : z2, (i & 32) != 0 ? null : str2);
    }

    public final double getLatitude() {
        return this.latitude;
    }

    public final void setLatitude(double d) {
        this.latitude = d;
    }

    public final double getLongitude() {
        return this.longitude;
    }

    public final void setLongitude(double d) {
        this.longitude = d;
    }

    public final String getAddress() {
        return this.address;
    }

    public final void setAddress(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.address = str;
    }

    public final boolean isYourLocation() {
        return this.isYourLocation;
    }

    public final void setYourLocation(boolean z) {
        this.isYourLocation = z;
    }

    public final boolean isGasStation() {
        return this.isGasStation;
    }

    public final void setGasStation(boolean z) {
        this.isGasStation = z;
    }

    public final String getLatnAddress() {
        return this.latnAddress;
    }

    public final void setLatnAddress(String str) {
        this.latnAddress = str;
    }

    public static /* synthetic */ String getAddressForDashboard$default(SearchResult searchResult, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return searchResult.getAddressForDashboard(z);
    }

    public final String getAddressForDashboard(boolean isUtf8EncodeSupport) {
        if (isUtf8EncodeSupport) {
            return this.address;
        }
        String str = this.latnAddress;
        return str == null ? this.address : str;
    }
}
