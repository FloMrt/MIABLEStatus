package com.piaggio.bike.database.entities;

import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: User.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\u0013\u0010C\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010D\u001a\u00020,2\b\u0010E\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010F\u001a\u00020GHÖ\u0081\u0004J\n\u0010H\u001a\u00020\u0003HÖ\u0081\u0004R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\u0005R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0007\"\u0004\b\u000e\u0010\u0005R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0007\"\u0004\b\u0011\u0010\u0005R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0007\"\u0004\b\u0014\u0010\u0005R\u001e\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\u0005R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\u0005R\u001c\u0010\"\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0007\"\u0004\b$\u0010\u0005R\u001c\u0010%\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0007\"\u0004\b'\u0010\u0005R\u001c\u0010(\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0007\"\u0004\b*\u0010\u0005R\u001a\u0010+\u001a\u00020,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010-\"\u0004\b.\u0010/R\u001a\u00100\u001a\u00020,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010-\"\u0004\b1\u0010/R\u001a\u00102\u001a\u00020,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010-\"\u0004\b3\u0010/R\u001a\u00104\u001a\u00020,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010-\"\u0004\b5\u0010/R\u001a\u00106\u001a\u00020,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010-\"\u0004\b7\u0010/R\u001a\u00108\u001a\u00020,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010-\"\u0004\b9\u0010/R\u001a\u0010:\u001a\u00020,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010-\"\u0004\b<\u0010/R\u001a\u0010=\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010A¨\u0006I"}, d2 = {"Lcom/piaggio/bike/database/entities/User;", "", "id", "", "<init>", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "setId", "name", "getName", "setName", "lastName", "getLastName", "setLastName", "nickname", "getNickname", "setNickname", "email", "getEmail", "setEmail", "birthday", "", "getBirthday", "()Ljava/lang/Long;", "setBirthday", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "driverLicense", "getDriverLicense", "setDriverLicense", "countryCode", "getCountryCode", "setCountryCode", "zipCode", "getZipCode", "setZipCode", "photoFileName", "getPhotoFileName", "setPhotoFileName", "phoneNumber", "getPhoneNumber", "setPhoneNumber", "isShowVehicleNotificationSetting", "", "()Z", "setShowVehicleNotificationSetting", "(Z)V", "isShowTemperatureNotificationSetting", "setShowTemperatureNotificationSetting", "isShowFuelNotificationSetting", "setShowFuelNotificationSetting", "isShowBatteryEmptyNotificationSetting", "setShowBatteryEmptyNotificationSetting", "isShowBatteryHintNotificationSetting", "setShowBatteryHintNotificationSetting", "isShowFindMyVespaNotificationSetting", "setShowFindMyVespaNotificationSetting", "hasMarketingConsent", "getHasMarketingConsent", "setHasMarketingConsent", "updateTimestamp", "getUpdateTimestamp", "()J", "setUpdateTimestamp", "(J)V", "component1", "copy", "equals", "other", "hashCode", "", "toString", "database_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class User {
    private Long birthday;
    private String countryCode;
    private String driverLicense;
    private String email;
    private boolean hasMarketingConsent;
    private String id;
    private boolean isShowBatteryEmptyNotificationSetting;
    private boolean isShowBatteryHintNotificationSetting;
    private boolean isShowFindMyVespaNotificationSetting;
    private boolean isShowFuelNotificationSetting;
    private boolean isShowTemperatureNotificationSetting;
    private boolean isShowVehicleNotificationSetting;
    private String lastName;
    private String name;
    private String nickname;
    private String phoneNumber;
    private String photoFileName;
    private long updateTimestamp;
    private String zipCode;

    public static /* synthetic */ User copy$default(User user, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = user.id;
        }
        return user.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    public final User copy(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return new User(id);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof User) && Intrinsics.areEqual(this.id, ((User) other).id);
    }

    public int hashCode() {
        return this.id.hashCode();
    }

    public String toString() {
        return "User(id=" + this.id + Constants.CLOSER;
    }

    public User(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.id = id;
        this.isShowVehicleNotificationSetting = true;
        this.isShowTemperatureNotificationSetting = true;
        this.isShowFuelNotificationSetting = true;
        this.isShowBatteryEmptyNotificationSetting = true;
        this.isShowBatteryHintNotificationSetting = true;
        this.isShowFindMyVespaNotificationSetting = true;
        this.updateTimestamp = System.currentTimeMillis();
    }

    public final String getId() {
        return this.id;
    }

    public final void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public final String getName() {
        return this.name;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final String getLastName() {
        return this.lastName;
    }

    public final void setLastName(String str) {
        this.lastName = str;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final void setNickname(String str) {
        this.nickname = str;
    }

    public final String getEmail() {
        return this.email;
    }

    public final void setEmail(String str) {
        this.email = str;
    }

    public final Long getBirthday() {
        return this.birthday;
    }

    public final void setBirthday(Long l) {
        this.birthday = l;
    }

    public final String getDriverLicense() {
        return this.driverLicense;
    }

    public final void setDriverLicense(String str) {
        this.driverLicense = str;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final void setCountryCode(String str) {
        this.countryCode = str;
    }

    public final String getZipCode() {
        return this.zipCode;
    }

    public final void setZipCode(String str) {
        this.zipCode = str;
    }

    public final String getPhotoFileName() {
        return this.photoFileName;
    }

    public final void setPhotoFileName(String str) {
        this.photoFileName = str;
    }

    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    public final void setPhoneNumber(String str) {
        this.phoneNumber = str;
    }

    /* JADX INFO: renamed from: isShowVehicleNotificationSetting, reason: from getter */
    public final boolean getIsShowVehicleNotificationSetting() {
        return this.isShowVehicleNotificationSetting;
    }

    public final void setShowVehicleNotificationSetting(boolean z) {
        this.isShowVehicleNotificationSetting = z;
    }

    /* JADX INFO: renamed from: isShowTemperatureNotificationSetting, reason: from getter */
    public final boolean getIsShowTemperatureNotificationSetting() {
        return this.isShowTemperatureNotificationSetting;
    }

    public final void setShowTemperatureNotificationSetting(boolean z) {
        this.isShowTemperatureNotificationSetting = z;
    }

    /* JADX INFO: renamed from: isShowFuelNotificationSetting, reason: from getter */
    public final boolean getIsShowFuelNotificationSetting() {
        return this.isShowFuelNotificationSetting;
    }

    public final void setShowFuelNotificationSetting(boolean z) {
        this.isShowFuelNotificationSetting = z;
    }

    /* JADX INFO: renamed from: isShowBatteryEmptyNotificationSetting, reason: from getter */
    public final boolean getIsShowBatteryEmptyNotificationSetting() {
        return this.isShowBatteryEmptyNotificationSetting;
    }

    public final void setShowBatteryEmptyNotificationSetting(boolean z) {
        this.isShowBatteryEmptyNotificationSetting = z;
    }

    /* JADX INFO: renamed from: isShowBatteryHintNotificationSetting, reason: from getter */
    public final boolean getIsShowBatteryHintNotificationSetting() {
        return this.isShowBatteryHintNotificationSetting;
    }

    public final void setShowBatteryHintNotificationSetting(boolean z) {
        this.isShowBatteryHintNotificationSetting = z;
    }

    /* JADX INFO: renamed from: isShowFindMyVespaNotificationSetting, reason: from getter */
    public final boolean getIsShowFindMyVespaNotificationSetting() {
        return this.isShowFindMyVespaNotificationSetting;
    }

    public final void setShowFindMyVespaNotificationSetting(boolean z) {
        this.isShowFindMyVespaNotificationSetting = z;
    }

    public final boolean getHasMarketingConsent() {
        return this.hasMarketingConsent;
    }

    public final void setHasMarketingConsent(boolean z) {
        this.hasMarketingConsent = z;
    }

    public final long getUpdateTimestamp() {
        return this.updateTimestamp;
    }

    public final void setUpdateTimestamp(long j) {
        this.updateTimestamp = j;
    }
}
