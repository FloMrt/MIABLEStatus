package com.piaggio.bike.data.analytics;

import android.app.Activity;
import android.os.Bundle;
import android.util.Log;
import com.facebook.appevents.UserDataStore;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.piaggio.bike.data.DataManager;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PiaggioAnalytics.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\u001a\u001a\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u001a&\u0010\u0007\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\b\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u001a\n\u0010\u000b\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\f\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\r\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u000e\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u000f\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0010\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0011\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0012\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0013"}, d2 = {"setScreen", "", "Lcom/google/firebase/analytics/FirebaseAnalytics;", "activity", "Landroid/app/Activity;", "screen", "", "setUserStatus", "userStatus", "countryCode", "userId", "logLoginSuccess", "logSocialLoginSuccess", "logRegistrationSuccess", "logSocialRegistrationSuccess", "logHomeActionButtonClick", "logHomeLiveTrackingButtonClick", "logHomeNavigatorButtonClick", "logHomeDevicesButtonClick", "app_motoguzziRelease"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class PiaggioAnalyticsKt {
    public static final void setScreen(FirebaseAnalytics firebaseAnalytics, Activity activity, String screen) {
        Intrinsics.checkNotNullParameter(firebaseAnalytics, "<this>");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(screen, "screen");
        if (DataManager.INSTANCE.isChineseUser()) {
            return;
        }
        firebaseAnalytics.setCurrentScreen(activity, screen, null);
    }

    public static final void setUserStatus(FirebaseAnalytics firebaseAnalytics, String userStatus, String str, String str2) {
        Intrinsics.checkNotNullParameter(firebaseAnalytics, "<this>");
        Intrinsics.checkNotNullParameter(userStatus, "userStatus");
        if (DataManager.INSTANCE.isChineseUser()) {
            return;
        }
        Log.d("PiaggioAnalytics", "userStatus: " + userStatus + ", userId: " + str2);
        firebaseAnalytics.setUserProperty("user_status", userStatus);
        firebaseAnalytics.setUserProperty(UserDataStore.COUNTRY, str);
        firebaseAnalytics.setUserProperty(SDKConstants.PARAM_USER_ID, str2 == null ? "null" : str2);
        firebaseAnalytics.setUserProperty("environment", "production");
        if (str2 == null) {
            str2 = "null";
        }
        firebaseAnalytics.setUserId(str2);
    }

    public static final void logLoginSuccess(FirebaseAnalytics firebaseAnalytics) {
        Intrinsics.checkNotNullParameter(firebaseAnalytics, "<this>");
        if (DataManager.INSTANCE.isChineseUser()) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("eventCategory", "user_access");
        bundle.putString("eventAction", "login_ok");
        bundle.putString("eventLabel", "standard");
        Unit unit = Unit.INSTANCE;
        firebaseAnalytics.logEvent("firebaseEvent", bundle);
    }

    public static final void logSocialLoginSuccess(FirebaseAnalytics firebaseAnalytics) {
        Intrinsics.checkNotNullParameter(firebaseAnalytics, "<this>");
        if (DataManager.INSTANCE.isChineseUser()) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("eventCategory", "user_access");
        bundle.putString("eventAction", "login_ok");
        bundle.putString("eventLabel", "facebook");
        Unit unit = Unit.INSTANCE;
        firebaseAnalytics.logEvent("firebaseEvent", bundle);
    }

    public static final void logRegistrationSuccess(FirebaseAnalytics firebaseAnalytics) {
        Intrinsics.checkNotNullParameter(firebaseAnalytics, "<this>");
        if (DataManager.INSTANCE.isChineseUser()) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("eventCategory", "user_access");
        bundle.putString("eventAction", "registration_ok");
        bundle.putString("eventLabel", "standard");
        Unit unit = Unit.INSTANCE;
        firebaseAnalytics.logEvent("firebaseEvent", bundle);
    }

    public static final void logSocialRegistrationSuccess(FirebaseAnalytics firebaseAnalytics) {
        Intrinsics.checkNotNullParameter(firebaseAnalytics, "<this>");
        if (DataManager.INSTANCE.isChineseUser()) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("eventCategory", "user_access");
        bundle.putString("eventAction", "registration_ok");
        bundle.putString("eventLabel", "facebook");
        Unit unit = Unit.INSTANCE;
        firebaseAnalytics.logEvent("firebaseEvent", bundle);
    }

    public static final void logHomeActionButtonClick(FirebaseAnalytics firebaseAnalytics) {
        Intrinsics.checkNotNullParameter(firebaseAnalytics, "<this>");
        if (DataManager.INSTANCE.isChineseUser()) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("eventCategory", "action_button");
        bundle.putString("eventAction", "click_button");
        Unit unit = Unit.INSTANCE;
        firebaseAnalytics.logEvent("firebaseEvent", bundle);
    }

    public static final void logHomeLiveTrackingButtonClick(FirebaseAnalytics firebaseAnalytics) {
        Intrinsics.checkNotNullParameter(firebaseAnalytics, "<this>");
        if (DataManager.INSTANCE.isChineseUser()) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("eventCategory", "action_button");
        bundle.putString("eventAction", "click_live_tracking");
        Unit unit = Unit.INSTANCE;
        firebaseAnalytics.logEvent("firebaseEvent", bundle);
    }

    public static final void logHomeNavigatorButtonClick(FirebaseAnalytics firebaseAnalytics) {
        Intrinsics.checkNotNullParameter(firebaseAnalytics, "<this>");
        if (DataManager.INSTANCE.isChineseUser()) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("eventCategory", "action_button");
        bundle.putString("eventAction", "click_navigator");
        Unit unit = Unit.INSTANCE;
        firebaseAnalytics.logEvent("firebaseEvent", bundle);
    }

    public static final void logHomeDevicesButtonClick(FirebaseAnalytics firebaseAnalytics) {
        Intrinsics.checkNotNullParameter(firebaseAnalytics, "<this>");
        if (DataManager.INSTANCE.isChineseUser()) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("eventCategory", "action_button");
        bundle.putString("eventAction", "click_devices");
        Unit unit = Unit.INSTANCE;
        firebaseAnalytics.logEvent("firebaseEvent", bundle);
    }
}
