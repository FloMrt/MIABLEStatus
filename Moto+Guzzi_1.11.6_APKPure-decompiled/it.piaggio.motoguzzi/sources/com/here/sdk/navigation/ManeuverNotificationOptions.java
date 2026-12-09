package com.here.sdk.navigation;

import com.here.sdk.core.LanguageCode;
import com.here.sdk.core.UnitSystem;
import com.here.sdk.routing.TextUsageOptions;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class ManeuverNotificationOptions {
    public DirectionInformationUsageOption directionInformationUsageForActionNotificationOption;
    public boolean enableDestinationReachedNotification;
    public boolean enableDoubleNotification;
    public boolean enableHighwayExit;
    public boolean enableLaneRecommendation;
    public boolean enablePhoneme;
    public boolean enableRoundaboutNotification;
    public List<NaturalGuidanceType> includedNaturalGuidanceTypes;
    public List<ManeuverNotificationType> includedNotificationTypes;
    public LanguageCode language;
    public NotificationFormatOption notificationFormatOption;
    public TextUsageOptions textUsageOptions;
    public UnitSystem unitSystem;

    public ManeuverNotificationOptions() {
        this.language = LanguageCode.EN_US;
        this.unitSystem = UnitSystem.METRIC;
        this.includedNotificationTypes = new ArrayList(Arrays.asList(ManeuverNotificationType.RANGE, ManeuverNotificationType.REMINDER, ManeuverNotificationType.DISTANCE, ManeuverNotificationType.ACTION));
        this.enableRoundaboutNotification = true;
        this.enableDestinationReachedNotification = true;
        this.enableDoubleNotification = true;
        this.enablePhoneme = false;
        this.notificationFormatOption = NotificationFormatOption.PLAIN;
        this.textUsageOptions = new TextUsageOptions();
        this.enableHighwayExit = true;
        this.enableLaneRecommendation = false;
        this.includedNaturalGuidanceTypes = new ArrayList();
        this.directionInformationUsageForActionNotificationOption = DirectionInformationUsageOption.NONE;
    }

    @Deprecated
    public ManeuverNotificationOptions(LanguageCode languageCode, UnitSystem unitSystem) {
        this.language = languageCode;
        this.unitSystem = unitSystem;
        this.includedNotificationTypes = new ArrayList(Arrays.asList(ManeuverNotificationType.RANGE, ManeuverNotificationType.REMINDER, ManeuverNotificationType.DISTANCE, ManeuverNotificationType.ACTION));
        this.enableRoundaboutNotification = true;
        this.enableDestinationReachedNotification = true;
        this.enableDoubleNotification = true;
        this.enablePhoneme = false;
        this.notificationFormatOption = NotificationFormatOption.PLAIN;
        this.textUsageOptions = new TextUsageOptions();
        this.enableHighwayExit = true;
        this.enableLaneRecommendation = false;
        this.includedNaturalGuidanceTypes = new ArrayList();
        this.directionInformationUsageForActionNotificationOption = DirectionInformationUsageOption.NONE;
    }

    @Deprecated
    public ManeuverNotificationOptions(LanguageCode languageCode, UnitSystem unitSystem, List<ManeuverNotificationType> list, boolean z, boolean z2, boolean z3, boolean z4, TextUsageOptions textUsageOptions, boolean z5) {
        this.language = languageCode;
        this.unitSystem = unitSystem;
        this.includedNotificationTypes = list;
        this.enableRoundaboutNotification = z;
        this.enableDestinationReachedNotification = z2;
        this.enableDoubleNotification = z3;
        this.enablePhoneme = z4;
        this.textUsageOptions = textUsageOptions;
        this.enableHighwayExit = z5;
        this.notificationFormatOption = NotificationFormatOption.PLAIN;
        this.enableLaneRecommendation = false;
        this.includedNaturalGuidanceTypes = new ArrayList();
        this.directionInformationUsageForActionNotificationOption = DirectionInformationUsageOption.NONE;
    }

    @Deprecated
    public ManeuverNotificationOptions(LanguageCode languageCode, UnitSystem unitSystem, List<ManeuverNotificationType> list, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.language = languageCode;
        this.unitSystem = unitSystem;
        this.includedNotificationTypes = list;
        this.enableRoundaboutNotification = z;
        this.enableDestinationReachedNotification = z2;
        this.enableDoubleNotification = z3;
        this.enablePhoneme = z4;
        this.enableHighwayExit = z5;
        this.notificationFormatOption = NotificationFormatOption.PLAIN;
        this.textUsageOptions = new TextUsageOptions();
        this.enableLaneRecommendation = false;
        this.includedNaturalGuidanceTypes = new ArrayList();
        this.directionInformationUsageForActionNotificationOption = DirectionInformationUsageOption.NONE;
    }

    @Deprecated
    public ManeuverNotificationOptions(LanguageCode languageCode, UnitSystem unitSystem, List<ManeuverNotificationType> list, boolean z, boolean z2, boolean z3, boolean z4, NotificationFormatOption notificationFormatOption, boolean z5) {
        this.language = languageCode;
        this.unitSystem = unitSystem;
        this.includedNotificationTypes = list;
        this.enableRoundaboutNotification = z;
        this.enableDestinationReachedNotification = z2;
        this.enableDoubleNotification = z3;
        this.enablePhoneme = z4;
        this.notificationFormatOption = notificationFormatOption;
        this.enableHighwayExit = z5;
        this.textUsageOptions = new TextUsageOptions();
        this.enableLaneRecommendation = false;
        this.includedNaturalGuidanceTypes = new ArrayList();
        this.directionInformationUsageForActionNotificationOption = DirectionInformationUsageOption.NONE;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ManeuverNotificationOptions)) {
            return false;
        }
        ManeuverNotificationOptions maneuverNotificationOptions = (ManeuverNotificationOptions) obj;
        return Objects.equals(this.language, maneuverNotificationOptions.language) && Objects.equals(this.unitSystem, maneuverNotificationOptions.unitSystem) && Objects.equals(this.includedNotificationTypes, maneuverNotificationOptions.includedNotificationTypes) && this.enableRoundaboutNotification == maneuverNotificationOptions.enableRoundaboutNotification && this.enableDestinationReachedNotification == maneuverNotificationOptions.enableDestinationReachedNotification && this.enableDoubleNotification == maneuverNotificationOptions.enableDoubleNotification && this.enablePhoneme == maneuverNotificationOptions.enablePhoneme && Objects.equals(this.notificationFormatOption, maneuverNotificationOptions.notificationFormatOption) && Objects.equals(this.textUsageOptions, maneuverNotificationOptions.textUsageOptions) && this.enableHighwayExit == maneuverNotificationOptions.enableHighwayExit && this.enableLaneRecommendation == maneuverNotificationOptions.enableLaneRecommendation && Objects.equals(this.includedNaturalGuidanceTypes, maneuverNotificationOptions.includedNaturalGuidanceTypes) && Objects.equals(this.directionInformationUsageForActionNotificationOption, maneuverNotificationOptions.directionInformationUsageForActionNotificationOption);
    }

    public int hashCode() {
        LanguageCode languageCode = this.language;
        int iHashCode = (217 + (languageCode != null ? languageCode.hashCode() : 0)) * 31;
        UnitSystem unitSystem = this.unitSystem;
        int iHashCode2 = (iHashCode + (unitSystem != null ? unitSystem.hashCode() : 0)) * 31;
        List<ManeuverNotificationType> list = this.includedNotificationTypes;
        int iHashCode3 = (((((((((iHashCode2 + (list != null ? list.hashCode() : 0)) * 31) + (this.enableRoundaboutNotification ? 79 : 97)) * 31) + (this.enableDestinationReachedNotification ? 79 : 97)) * 31) + (this.enableDoubleNotification ? 79 : 97)) * 31) + (this.enablePhoneme ? 79 : 97)) * 31;
        NotificationFormatOption notificationFormatOption = this.notificationFormatOption;
        int iHashCode4 = (iHashCode3 + (notificationFormatOption != null ? notificationFormatOption.hashCode() : 0)) * 31;
        TextUsageOptions textUsageOptions = this.textUsageOptions;
        int iHashCode5 = (((((iHashCode4 + (textUsageOptions != null ? textUsageOptions.hashCode() : 0)) * 31) + (this.enableHighwayExit ? 79 : 97)) * 31) + (this.enableLaneRecommendation ? 79 : 97)) * 31;
        List<NaturalGuidanceType> list2 = this.includedNaturalGuidanceTypes;
        int iHashCode6 = (iHashCode5 + (list2 != null ? list2.hashCode() : 0)) * 31;
        DirectionInformationUsageOption directionInformationUsageOption = this.directionInformationUsageForActionNotificationOption;
        return iHashCode6 + (directionInformationUsageOption != null ? directionInformationUsageOption.hashCode() : 0);
    }
}
