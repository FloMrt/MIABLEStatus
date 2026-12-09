package com.piaggio.bike.data.analytics;

import com.google.android.gms.stats.CodePackage;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;

/* JADX INFO: compiled from: PiaggioAnalytics.kt */
/* JADX INFO: loaded from: classes4.dex */
@Retention(RetentionPolicy.SOURCE)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0002\b\u0087\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002B\u0000¨\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/data/analytics/AnalyticsScreen;", "", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@kotlin.annotation.Retention(AnnotationRetention.SOURCE)
public @interface AnalyticsScreen {
    public static final String AUTHENTICATION = "authentication";
    public static final String CONTACTS = "contacts";
    public static final String COUNTRY_SELECT = "country_selection";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final String DEVICES = "devices";
    public static final String FUN = "fun";
    public static final String HOME = "home";
    public static final String INFORMATIVE = "informative";
    public static final String LIVE_TRACKING = "live_tracking";
    public static final String MENU = "menu";
    public static final String NAVIGATOR = "navigator";
    public static final String PAIRING = "pairing";
    public static final String PROFILE = "profile";
    public static final String REMINDERS = "reminders";
    public static final String SERVICES = "services";
    public static final String SETTINGS = "settings";
    public static final String SOS_CONTACT = "sos_contact";
    public static final String SOS_EVENT = "sos_event";
    public static final String STATISTICS = "statistics";
    public static final String TUTORIAL = "tutorial";
    public static final String VEHICLES = "vehicles";

    /* JADX INFO: compiled from: PiaggioAnalytics.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/piaggio/bike/data/analytics/AnalyticsScreen$Companion;", "", "<init>", "()V", "TUTORIAL", "", "COUNTRY_SELECT", "HOME", "VEHICLES", "STATISTICS", "PROFILE", "MENU", CodePackage.REMINDERS, "SERVICES", "INFORMATIVE", "CONTACTS", "SETTINGS", "FUN", "LIVE_TRACKING", "NAVIGATOR", "DEVICES", "AUTHENTICATION", "PAIRING", "SOS_CONTACT", "SOS_EVENT", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String AUTHENTICATION = "authentication";
        public static final String CONTACTS = "contacts";
        public static final String COUNTRY_SELECT = "country_selection";
        public static final String DEVICES = "devices";
        public static final String FUN = "fun";
        public static final String HOME = "home";
        public static final String INFORMATIVE = "informative";
        public static final String LIVE_TRACKING = "live_tracking";
        public static final String MENU = "menu";
        public static final String NAVIGATOR = "navigator";
        public static final String PAIRING = "pairing";
        public static final String PROFILE = "profile";
        public static final String REMINDERS = "reminders";
        public static final String SERVICES = "services";
        public static final String SETTINGS = "settings";
        public static final String SOS_CONTACT = "sos_contact";
        public static final String SOS_EVENT = "sos_event";
        public static final String STATISTICS = "statistics";
        public static final String TUTORIAL = "tutorial";
        public static final String VEHICLES = "vehicles";

        private Companion() {
        }
    }
}
