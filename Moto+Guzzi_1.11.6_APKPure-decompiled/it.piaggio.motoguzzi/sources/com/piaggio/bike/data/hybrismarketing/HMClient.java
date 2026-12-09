package com.piaggio.bike.data.hybrismarketing;

import android.content.Context;
import com.piaggio.bike.R;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.notification.FirebaseNotificationService;
import com.piaggio.bike.data.preferences.PersistentPreferences;
import com.piaggio.bike.database.entities.User;
import com.sap.cec.marketing.ymkt.mobile.callback.InteractionCallback;
import com.sap.cec.marketing.ymkt.mobile.interactions.InteractionOrchestrator;
import com.sap.cec.marketing.ymkt.mobile.onboarding.CustomerOnboardingOrchestrator;
import com.sap.cec.marketing.ymkt.mobile.responsehandler.ResponseHandler;
import com.sap.cec.marketing.ymkt.mobile.tracker.model.NotificationViewed;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;
import timber.log.Timber;

/* JADX INFO: compiled from: HMClient.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u000e\u0010\r\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u000e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0005J\b\u0010\u0010\u001a\u00020\u0011H\u0002J\u0014\u0010\u0012\u001a\u00020\b*\u00020\u00132\u0006\u0010\t\u001a\u00020\nH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/piaggio/bike/data/hybrismarketing/HMClient;", "", "<init>", "()V", "COMMUNICATION_MEDIUM_WEB", "", "INTERACTION_TYPE_LOGOUT", "createContact", "", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "createEmptyContact", "createContactWithPersonalData", "sendSignOutInteraction", "createNotificationViewedInteraction", FirebaseNotificationService.EXTRA_TRACKING_URL, "checkAndSetFirstInstallation", "", "compareAndSetInteraction", "Lcom/sap/cec/marketing/ymkt/mobile/onboarding/CustomerOnboardingOrchestrator;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HMClient {
    private static final String COMMUNICATION_MEDIUM_WEB = "WEB";
    public static final HMClient INSTANCE = new HMClient();
    private static final String INTERACTION_TYPE_LOGOUT = "ZLOGOUT_APP";

    /* JADX INFO: compiled from: HMClient.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DataManager.AppStatus.values().length];
            try {
                iArr[DataManager.AppStatus.GUEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private HMClient() {
    }

    public final void createContact(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (WhenMappings.$EnumSwitchMapping$0[DataManager.INSTANCE.getAppStatus().ordinal()] == 1) {
            createEmptyContact(context);
        } else {
            createContactWithPersonalData(context);
        }
    }

    private final void createEmptyContact(Context context) {
        Timber.INSTANCE.d("createEmptyContact: firebaseToken " + PersistentPreferences.INSTANCE.getFirebaseDeviceToken(), new Object[0]);
        CustomerOnboardingOrchestrator customerOnboardingOrchestrator = new CustomerOnboardingOrchestrator();
        customerOnboardingOrchestrator.initialize(PersistentPreferences.INSTANCE.getFirebaseDeviceToken(), context.getString(R.string.hm_id_origin));
        INSTANCE.compareAndSetInteraction(customerOnboardingOrchestrator, context);
        ResponseHandler responseHandlerExecute = customerOnboardingOrchestrator.execute();
        Timber.INSTANCE.d("Create empty contact response: " + responseHandlerExecute.getResponseStatus(), new Object[0]);
    }

    private final void createContactWithPersonalData(Context context) {
        Timber.INSTANCE.d("createContactWithPersonalData: firebaseToken " + PersistentPreferences.INSTANCE.getFirebaseDeviceToken() + ", LanguageCode: " + DataManager.INSTANCE.getCurrentLocale().getLanguage(), new Object[0]);
        User currentUser = DataManager.INSTANCE.getCurrentUser();
        if (currentUser == null) {
            Timber.INSTANCE.e("createContactWithPersonalData with error: Current user is null", new Object[0]);
            return;
        }
        Timber.INSTANCE.d("createContactWithPersonalData: " + currentUser.getName() + " - " + currentUser.getLastName() + " - " + currentUser.getEmail() + " - " + currentUser.getPhoneNumber() + " - " + currentUser.getCountryCode(), new Object[0]);
        CustomerOnboardingOrchestrator customerOnboardingOrchestrator = new CustomerOnboardingOrchestrator();
        customerOnboardingOrchestrator.initialize(PersistentPreferences.INSTANCE.getFirebaseDeviceToken(), context.getString(R.string.hm_id_origin));
        String name = currentUser.getName();
        String lastName = currentUser.getLastName();
        String email = currentUser.getEmail();
        String phoneNumber = currentUser.getPhoneNumber();
        String language = DataManager.INSTANCE.getCurrentLocale().getLanguage();
        Intrinsics.checkNotNullExpressionValue(language, "getLanguage(...)");
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String upperCase = language.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        customerOnboardingOrchestrator.withPersonalDetails(name, lastName, email, phoneNumber, upperCase, currentUser.getCountryCode());
        INSTANCE.compareAndSetInteraction(customerOnboardingOrchestrator, context);
        ResponseHandler responseHandlerExecute = customerOnboardingOrchestrator.execute();
        Timber.INSTANCE.d("Create contact with personal data response: " + responseHandlerExecute.getResponseStatus(), new Object[0]);
    }

    public final void sendSignOutInteraction(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Timber.INSTANCE.d("Send App sign out interaction with firebase token " + PersistentPreferences.INSTANCE.getFirebaseDeviceToken(), new Object[0]);
        String firebaseDeviceToken = PersistentPreferences.INSTANCE.getFirebaseDeviceToken();
        if (firebaseDeviceToken == null || firebaseDeviceToken.length() == 0) {
            return;
        }
        ResponseHandler responseHandlerExecute = new InteractionOrchestrator().addInteraction("WEB", PersistentPreferences.INSTANCE.getFirebaseDeviceToken(), context.getString(R.string.hm_id_origin), INTERACTION_TYPE_LOGOUT).execute();
        Timber.INSTANCE.d("Send App sign out interaction response: " + responseHandlerExecute.getResponseStatus(), new Object[0]);
    }

    public final void createNotificationViewedInteraction(Context context, String trackingUrl) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(trackingUrl, "trackingUrl");
        Timber.INSTANCE.d("createNotificationViewedInteraction with url " + trackingUrl, new Object[0]);
        NotificationViewed notificationViewed = new NotificationViewed(context);
        notificationViewed.setTrackingURL(trackingUrl);
        notificationViewed.execute(new InteractionCallback() { // from class: com.piaggio.bike.data.hybrismarketing.HMClient$$ExternalSyntheticLambda0
            @Override // com.sap.cec.marketing.ymkt.mobile.callback.InteractionCallback
            public final void onResponse(ResponseHandler responseHandler) {
                HMClient.createNotificationViewedInteraction$lambda$1(responseHandler);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createNotificationViewedInteraction$lambda$1(ResponseHandler responseHandler) {
        Timber.INSTANCE.d("createNotificationViewedInteraction response: " + (responseHandler != null ? Integer.valueOf(responseHandler.getResponseStatus()) : null), new Object[0]);
    }

    private final boolean checkAndSetFirstInstallation() {
        boolean hybrisFirstInstallation = PersistentPreferences.INSTANCE.getHybrisFirstInstallation();
        if (hybrisFirstInstallation) {
            PersistentPreferences.INSTANCE.setHybrisFirstInstallation(false);
        }
        return hybrisFirstInstallation;
    }

    private final void compareAndSetInteraction(CustomerOnboardingOrchestrator customerOnboardingOrchestrator, Context context) {
        if (checkAndSetFirstInstallation()) {
            customerOnboardingOrchestrator.setAppInstalledInteraction(PersistentPreferences.INSTANCE.getFirebaseDeviceToken(), context.getString(R.string.hm_id_origin));
        }
    }
}
