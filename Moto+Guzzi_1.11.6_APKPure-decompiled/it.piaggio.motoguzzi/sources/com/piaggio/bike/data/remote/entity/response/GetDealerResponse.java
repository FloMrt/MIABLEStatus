package com.piaggio.bike.data.remote.entity.response;

import com.google.gson.annotations.SerializedName;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GetDealerResponse.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0013B\u001f\u0012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005HÆ\u0003J#\u0010\u000b\u001a\u00020\u00002\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R&\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/piaggio/bike/data/remote/entity/response/GetDealerResponse;", "", "features", "Ljava/util/ArrayList;", "Lcom/piaggio/bike/data/remote/entity/response/GetDealerResponse$Feature;", "Lkotlin/collections/ArrayList;", "<init>", "(Ljava/util/ArrayList;)V", "getFeatures", "()Ljava/util/ArrayList;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Feature", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GetDealerResponse {

    @SerializedName("features")
    private final ArrayList<Feature> features;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GetDealerResponse copy$default(GetDealerResponse getDealerResponse, ArrayList arrayList, int i, Object obj) {
        if ((i & 1) != 0) {
            arrayList = getDealerResponse.features;
        }
        return getDealerResponse.copy(arrayList);
    }

    public final ArrayList<Feature> component1() {
        return this.features;
    }

    public final GetDealerResponse copy(ArrayList<Feature> features) {
        Intrinsics.checkNotNullParameter(features, "features");
        return new GetDealerResponse(features);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GetDealerResponse) && Intrinsics.areEqual(this.features, ((GetDealerResponse) other).features);
    }

    public int hashCode() {
        return this.features.hashCode();
    }

    public String toString() {
        return "GetDealerResponse(features=" + this.features + Constants.CLOSER;
    }

    public GetDealerResponse(ArrayList<Feature> features) {
        Intrinsics.checkNotNullParameter(features, "features");
        this.features = features;
    }

    public final ArrayList<Feature> getFeatures() {
        return this.features;
    }

    /* JADX INFO: compiled from: GetDealerResponse.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/piaggio/bike/data/remote/entity/response/GetDealerResponse$Feature;", "", "properties", "Lcom/piaggio/bike/data/remote/entity/response/GetDealerResponse$Feature$Properties;", "<init>", "(Lcom/piaggio/bike/data/remote/entity/response/GetDealerResponse$Feature$Properties;)V", "getProperties", "()Lcom/piaggio/bike/data/remote/entity/response/GetDealerResponse$Feature$Properties;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Properties", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Feature {

        @SerializedName("properties")
        private final Properties properties;

        public static /* synthetic */ Feature copy$default(Feature feature, Properties properties, int i, Object obj) {
            if ((i & 1) != 0) {
                properties = feature.properties;
            }
            return feature.copy(properties);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Properties getProperties() {
            return this.properties;
        }

        public final Feature copy(Properties properties) {
            Intrinsics.checkNotNullParameter(properties, "properties");
            return new Feature(properties);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Feature) && Intrinsics.areEqual(this.properties, ((Feature) other).properties);
        }

        public int hashCode() {
            return this.properties.hashCode();
        }

        public String toString() {
            return "Feature(properties=" + this.properties + Constants.CLOSER;
        }

        public Feature(Properties properties) {
            Intrinsics.checkNotNullParameter(properties, "properties");
            this.properties = properties;
        }

        public final Properties getProperties() {
            return this.properties;
        }

        /* JADX INFO: compiled from: GetDealerResponse.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b&\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u007f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0016\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u00030\nj\b\u0012\u0004\u0012\u00020\u0003`\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\u0019\u0010+\u001a\u0012\u0012\u0004\u0012\u00020\u00030\nj\b\u0012\u0004\u0012\u00020\u0003`\u000bHÆ\u0003J\t\u0010,\u001a\u00020\rHÆ\u0003J\t\u0010-\u001a\u00020\rHÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\u009b\u0001\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\u0018\b\u0002\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u00030\nj\b\u0012\u0004\u0012\u00020\u0003`\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u0003HÆ\u0001J\u0014\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00106\u001a\u000207HÖ\u0081\u0004J\n\u00108\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R&\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u00030\nj\b\u0012\u0004\u0012\u00020\u0003`\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\f\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010\u000e\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0016\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0016R\u0016\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0016R\u0016\u0010\u0011\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0016R\u0016\u0010\u0012\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0016¨\u00069"}, d2 = {"Lcom/piaggio/bike/data/remote/entity/response/GetDealerResponse$Feature$Properties;", "", "companyName", "", "address", "cap", "city", "province", "email", "idoneitaTecnica", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "latitude", "", "longitude", "phone1", "phone2", "website", "type", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;DDLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCompanyName", "()Ljava/lang/String;", "getAddress", "getCap", "getCity", "getProvince", "getEmail", "getIdoneitaTecnica", "()Ljava/util/ArrayList;", "getLatitude", "()D", "getLongitude", "getPhone1", "getPhone2", "getWebsite", "getType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "", "other", "hashCode", "", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class Properties {

            @SerializedName("address")
            private final String address;

            @SerializedName("cap")
            private final String cap;

            @SerializedName("city")
            private final String city;

            @SerializedName("companyname")
            private final String companyName;

            @SerializedName("email")
            private final String email;

            @SerializedName("idoneita_tecnica")
            private final ArrayList<String> idoneitaTecnica;

            @SerializedName("lat")
            private final double latitude;

            @SerializedName("lng")
            private final double longitude;

            @SerializedName("phone1")
            private final String phone1;

            @SerializedName("phone2")
            private final String phone2;

            @SerializedName("prov")
            private final String province;

            @SerializedName("type")
            private final String type;

            @SerializedName("website")
            private final String website;

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getCompanyName() {
                return this.companyName;
            }

            /* JADX INFO: renamed from: component10, reason: from getter */
            public final String getPhone1() {
                return this.phone1;
            }

            /* JADX INFO: renamed from: component11, reason: from getter */
            public final String getPhone2() {
                return this.phone2;
            }

            /* JADX INFO: renamed from: component12, reason: from getter */
            public final String getWebsite() {
                return this.website;
            }

            /* JADX INFO: renamed from: component13, reason: from getter */
            public final String getType() {
                return this.type;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getAddress() {
                return this.address;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getCap() {
                return this.cap;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getCity() {
                return this.city;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final String getProvince() {
                return this.province;
            }

            /* JADX INFO: renamed from: component6, reason: from getter */
            public final String getEmail() {
                return this.email;
            }

            public final ArrayList<String> component7() {
                return this.idoneitaTecnica;
            }

            /* JADX INFO: renamed from: component8, reason: from getter */
            public final double getLatitude() {
                return this.latitude;
            }

            /* JADX INFO: renamed from: component9, reason: from getter */
            public final double getLongitude() {
                return this.longitude;
            }

            public final Properties copy(String companyName, String address, String cap, String city, String province, String email, ArrayList<String> idoneitaTecnica, double latitude, double longitude, String phone1, String phone2, String website, String type) {
                Intrinsics.checkNotNullParameter(companyName, "companyName");
                Intrinsics.checkNotNullParameter(address, "address");
                Intrinsics.checkNotNullParameter(cap, "cap");
                Intrinsics.checkNotNullParameter(city, "city");
                Intrinsics.checkNotNullParameter(province, "province");
                Intrinsics.checkNotNullParameter(email, "email");
                Intrinsics.checkNotNullParameter(idoneitaTecnica, "idoneitaTecnica");
                Intrinsics.checkNotNullParameter(phone1, "phone1");
                Intrinsics.checkNotNullParameter(phone2, "phone2");
                Intrinsics.checkNotNullParameter(website, "website");
                Intrinsics.checkNotNullParameter(type, "type");
                return new Properties(companyName, address, cap, city, province, email, idoneitaTecnica, latitude, longitude, phone1, phone2, website, type);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Properties)) {
                    return false;
                }
                Properties properties = (Properties) other;
                return Intrinsics.areEqual(this.companyName, properties.companyName) && Intrinsics.areEqual(this.address, properties.address) && Intrinsics.areEqual(this.cap, properties.cap) && Intrinsics.areEqual(this.city, properties.city) && Intrinsics.areEqual(this.province, properties.province) && Intrinsics.areEqual(this.email, properties.email) && Intrinsics.areEqual(this.idoneitaTecnica, properties.idoneitaTecnica) && Double.compare(this.latitude, properties.latitude) == 0 && Double.compare(this.longitude, properties.longitude) == 0 && Intrinsics.areEqual(this.phone1, properties.phone1) && Intrinsics.areEqual(this.phone2, properties.phone2) && Intrinsics.areEqual(this.website, properties.website) && Intrinsics.areEqual(this.type, properties.type);
            }

            public int hashCode() {
                return (((((((((((((((((((((((this.companyName.hashCode() * 31) + this.address.hashCode()) * 31) + this.cap.hashCode()) * 31) + this.city.hashCode()) * 31) + this.province.hashCode()) * 31) + this.email.hashCode()) * 31) + this.idoneitaTecnica.hashCode()) * 31) + Double.hashCode(this.latitude)) * 31) + Double.hashCode(this.longitude)) * 31) + this.phone1.hashCode()) * 31) + this.phone2.hashCode()) * 31) + this.website.hashCode()) * 31) + this.type.hashCode();
            }

            public String toString() {
                return "Properties(companyName=" + this.companyName + ", address=" + this.address + ", cap=" + this.cap + ", city=" + this.city + ", province=" + this.province + ", email=" + this.email + ", idoneitaTecnica=" + this.idoneitaTecnica + ", latitude=" + this.latitude + ", longitude=" + this.longitude + ", phone1=" + this.phone1 + ", phone2=" + this.phone2 + ", website=" + this.website + ", type=" + this.type + Constants.CLOSER;
            }

            public Properties(String companyName, String address, String cap, String city, String province, String email, ArrayList<String> idoneitaTecnica, double d, double d2, String phone1, String phone2, String website, String type) {
                Intrinsics.checkNotNullParameter(companyName, "companyName");
                Intrinsics.checkNotNullParameter(address, "address");
                Intrinsics.checkNotNullParameter(cap, "cap");
                Intrinsics.checkNotNullParameter(city, "city");
                Intrinsics.checkNotNullParameter(province, "province");
                Intrinsics.checkNotNullParameter(email, "email");
                Intrinsics.checkNotNullParameter(idoneitaTecnica, "idoneitaTecnica");
                Intrinsics.checkNotNullParameter(phone1, "phone1");
                Intrinsics.checkNotNullParameter(phone2, "phone2");
                Intrinsics.checkNotNullParameter(website, "website");
                Intrinsics.checkNotNullParameter(type, "type");
                this.companyName = companyName;
                this.address = address;
                this.cap = cap;
                this.city = city;
                this.province = province;
                this.email = email;
                this.idoneitaTecnica = idoneitaTecnica;
                this.latitude = d;
                this.longitude = d2;
                this.phone1 = phone1;
                this.phone2 = phone2;
                this.website = website;
                this.type = type;
            }

            public final String getCompanyName() {
                return this.companyName;
            }

            public final String getAddress() {
                return this.address;
            }

            public final String getCap() {
                return this.cap;
            }

            public final String getCity() {
                return this.city;
            }

            public final String getProvince() {
                return this.province;
            }

            public final String getEmail() {
                return this.email;
            }

            public final ArrayList<String> getIdoneitaTecnica() {
                return this.idoneitaTecnica;
            }

            public final double getLatitude() {
                return this.latitude;
            }

            public final double getLongitude() {
                return this.longitude;
            }

            public final String getPhone1() {
                return this.phone1;
            }

            public final String getPhone2() {
                return this.phone2;
            }

            public final String getWebsite() {
                return this.website;
            }

            public final String getType() {
                return this.type;
            }
        }
    }
}
