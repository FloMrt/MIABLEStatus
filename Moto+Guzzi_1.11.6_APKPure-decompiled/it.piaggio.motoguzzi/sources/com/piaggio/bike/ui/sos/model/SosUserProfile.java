package com.piaggio.bike.ui.sos.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SosUserProfile.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\fHÆ\u0003J{\u00101\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0006\u00102\u001a\u000203J\u0014\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u000107HÖ\u0083\u0004J\n\u00108\u001a\u000203HÖ\u0081\u0004J\n\u00109\u001a\u00020\u0003HÖ\u0081\u0004J\u0016\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u000203R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013R \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R \u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0011\"\u0004\b\u001b\u0010\u0013R&\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR \u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0011\"\u0004\b!\u0010\u0013R \u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R \u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010#\"\u0004\b'\u0010%¨\u0006?"}, d2 = {"Lcom/piaggio/bike/ui/sos/model/SosUserProfile;", "Landroid/os/Parcelable;", "id", "", "brand", "userId", "email", "fullName", "playerIds", "", "preferredLanguage", "createdAt", "Ljava/util/Date;", "updatedAt", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;)V", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getBrand", "setBrand", "getUserId", "setUserId", "getEmail", "setEmail", "getFullName", "setFullName", "getPlayerIds", "()Ljava/util/List;", "setPlayerIds", "(Ljava/util/List;)V", "getPreferredLanguage", "setPreferredLanguage", "getCreatedAt", "()Ljava/util/Date;", "setCreatedAt", "(Ljava/util/Date;)V", "getUpdatedAt", "setUpdatedAt", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SosUserProfile implements Parcelable {
    public static final Parcelable.Creator<SosUserProfile> CREATOR = new Creator();

    @SerializedName("brand")
    private String brand;

    @SerializedName("createdAt")
    private Date createdAt;

    @SerializedName("email")
    private String email;

    @SerializedName("fullName")
    private String fullName;

    @SerializedName("id")
    private String id;

    @SerializedName("playerIds")
    private List<String> playerIds;

    @SerializedName("preferredLanguage")
    private String preferredLanguage;

    @SerializedName("updatedAt")
    private Date updatedAt;

    @SerializedName("userId")
    private String userId;

    /* JADX INFO: compiled from: SosUserProfile.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<SosUserProfile> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SosUserProfile createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new SosUserProfile(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.createStringArrayList(), parcel.readString(), (Date) parcel.readSerializable(), (Date) parcel.readSerializable());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SosUserProfile[] newArray(int i) {
            return new SosUserProfile[i];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SosUserProfile copy$default(SosUserProfile sosUserProfile, String str, String str2, String str3, String str4, String str5, List list, String str6, Date date, Date date2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sosUserProfile.id;
        }
        if ((i & 2) != 0) {
            str2 = sosUserProfile.brand;
        }
        if ((i & 4) != 0) {
            str3 = sosUserProfile.userId;
        }
        if ((i & 8) != 0) {
            str4 = sosUserProfile.email;
        }
        if ((i & 16) != 0) {
            str5 = sosUserProfile.fullName;
        }
        if ((i & 32) != 0) {
            list = sosUserProfile.playerIds;
        }
        if ((i & 64) != 0) {
            str6 = sosUserProfile.preferredLanguage;
        }
        if ((i & 128) != 0) {
            date = sosUserProfile.createdAt;
        }
        if ((i & 256) != 0) {
            date2 = sosUserProfile.updatedAt;
        }
        Date date3 = date;
        Date date4 = date2;
        List list2 = list;
        String str7 = str6;
        String str8 = str5;
        String str9 = str3;
        return sosUserProfile.copy(str, str2, str9, str4, str8, list2, str7, date3, date4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBrand() {
        return this.brand;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFullName() {
        return this.fullName;
    }

    public final List<String> component6() {
        return this.playerIds;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPreferredLanguage() {
        return this.preferredLanguage;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Date getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Date getUpdatedAt() {
        return this.updatedAt;
    }

    public final SosUserProfile copy(String id, String brand, String userId, String email, String fullName, List<String> playerIds, String preferredLanguage, Date createdAt, Date updatedAt) {
        return new SosUserProfile(id, brand, userId, email, fullName, playerIds, preferredLanguage, createdAt, updatedAt);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SosUserProfile)) {
            return false;
        }
        SosUserProfile sosUserProfile = (SosUserProfile) other;
        return Intrinsics.areEqual(this.id, sosUserProfile.id) && Intrinsics.areEqual(this.brand, sosUserProfile.brand) && Intrinsics.areEqual(this.userId, sosUserProfile.userId) && Intrinsics.areEqual(this.email, sosUserProfile.email) && Intrinsics.areEqual(this.fullName, sosUserProfile.fullName) && Intrinsics.areEqual(this.playerIds, sosUserProfile.playerIds) && Intrinsics.areEqual(this.preferredLanguage, sosUserProfile.preferredLanguage) && Intrinsics.areEqual(this.createdAt, sosUserProfile.createdAt) && Intrinsics.areEqual(this.updatedAt, sosUserProfile.updatedAt);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.brand;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.userId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.email;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.fullName;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<String> list = this.playerIds;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        String str6 = this.preferredLanguage;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Date date = this.createdAt;
        int iHashCode8 = (iHashCode7 + (date == null ? 0 : date.hashCode())) * 31;
        Date date2 = this.updatedAt;
        return iHashCode8 + (date2 != null ? date2.hashCode() : 0);
    }

    public String toString() {
        return "SosUserProfile(id=" + this.id + ", brand=" + this.brand + ", userId=" + this.userId + ", email=" + this.email + ", fullName=" + this.fullName + ", playerIds=" + this.playerIds + ", preferredLanguage=" + this.preferredLanguage + ", createdAt=" + this.createdAt + ", updatedAt=" + this.updatedAt + Constants.CLOSER;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.id);
        dest.writeString(this.brand);
        dest.writeString(this.userId);
        dest.writeString(this.email);
        dest.writeString(this.fullName);
        dest.writeStringList(this.playerIds);
        dest.writeString(this.preferredLanguage);
        dest.writeSerializable(this.createdAt);
        dest.writeSerializable(this.updatedAt);
    }

    public SosUserProfile(String str, String str2, String str3, String str4, String str5, List<String> list, String str6, Date date, Date date2) {
        this.id = str;
        this.brand = str2;
        this.userId = str3;
        this.email = str4;
        this.fullName = str5;
        this.playerIds = list;
        this.preferredLanguage = str6;
        this.createdAt = date;
        this.updatedAt = date2;
    }

    public final String getId() {
        return this.id;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final String getBrand() {
        return this.brand;
    }

    public final void setBrand(String str) {
        this.brand = str;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final void setUserId(String str) {
        this.userId = str;
    }

    public final String getEmail() {
        return this.email;
    }

    public final void setEmail(String str) {
        this.email = str;
    }

    public final String getFullName() {
        return this.fullName;
    }

    public final void setFullName(String str) {
        this.fullName = str;
    }

    public final List<String> getPlayerIds() {
        return this.playerIds;
    }

    public final void setPlayerIds(List<String> list) {
        this.playerIds = list;
    }

    public final String getPreferredLanguage() {
        return this.preferredLanguage;
    }

    public final void setPreferredLanguage(String str) {
        this.preferredLanguage = str;
    }

    public final Date getCreatedAt() {
        return this.createdAt;
    }

    public final void setCreatedAt(Date date) {
        this.createdAt = date;
    }

    public final Date getUpdatedAt() {
        return this.updatedAt;
    }

    public final void setUpdatedAt(Date date) {
        this.updatedAt = date;
    }
}
