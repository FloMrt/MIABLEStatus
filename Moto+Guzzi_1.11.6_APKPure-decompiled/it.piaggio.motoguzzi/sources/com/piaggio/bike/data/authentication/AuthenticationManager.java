package com.piaggio.bike.data.authentication;

import android.content.Context;
import android.net.Uri;
import com.gigya.android.sdk.GigyaDefinitions;
import com.gigya.android.sdk.account.models.Phone;
import com.gigya.android.sdk.account.models.Profile;
import com.gigya.android.sdk.interruption.IPendingRegistrationResolver;
import com.gigya.android.sdk.interruption.link.ILinkAccountsResolver;
import com.gigya.android.sdk.network.GigyaError;
import com.gigya.android.sdk.ui.plugin.PluginAuthEventDef;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.analytics.PiaggioAnalyticsKt;
import com.piaggio.bike.data.entities.Country;
import com.piaggio.bike.data.preferences.PersistentPreferences;
import com.piaggio.bike.database.AppDatabase;
import com.piaggio.bike.database.dao.UserDao;
import com.piaggio.bike.database.entities.User;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;
import timber.log.Timber;

/* JADX INFO: compiled from: AuthenticationManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eJ\u001e\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u0013J\u000e\u0010\u0014\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0015J(\u0010\u0016\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\r\u001a\u00020\u001aJ \u0010\u001b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010\r\u001a\u00020 J\u0016\u0010!\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020#J\u000e\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0011J\u0018\u0010'\u001a\u00020%2\u0006\u0010(\u001a\u00020%2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fJ\u0014\u0010)\u001a\u0004\u0018\u00010%2\b\u0010*\u001a\u0004\u0018\u00010+H\u0002J\u0018\u0010,\u001a\u00020%2\u0006\u0010-\u001a\u00020+2\u0006\u0010(\u001a\u00020%H\u0002J\u0010\u0010.\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0011H\u0002J\u000e\u0010/\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u00100\u001a\u00020\t2\u0006\u0010(\u001a\u00020\u001d2\u0006\u0010\r\u001a\u000201J\u0016\u00102\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\r\u001a\u000203R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000¨\u00064"}, d2 = {"Lcom/piaggio/bike/data/authentication/AuthenticationManager;", "", "<init>", "()V", "mUserDao", "Lcom/piaggio/bike/database/dao/UserDao;", "firebaseAnalytics", "Lcom/google/firebase/analytics/FirebaseAnalytics;", "init", "", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "checkUserSession", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/piaggio/bike/data/authentication/GigyaManager$OnUserAccountInfoResult;", "login", "email", "", GigyaDefinitions.AccountIncludes.PASSWORD, "Lcom/piaggio/bike/data/authentication/GigyaManager$OnLoginResult;", "socialLogin", "Lcom/piaggio/bike/data/authentication/GigyaManager$OnSocialLoginResult;", "linkSocialAccount", "existingLoginID", "resolver", "Lcom/gigya/android/sdk/interruption/link/ILinkAccountsResolver;", "Lcom/piaggio/bike/data/authentication/GigyaManager$OnLinkSocialAccountResult;", "updateUserProfile", "gigyaUser", "Lcom/piaggio/bike/data/authentication/GigyaManager$GigyaUser;", "photoUri", "Landroid/net/Uri;", "Lcom/piaggio/bike/data/authentication/GigyaManager$OnUserAccountUpdateResult;", "finalizeFacebookRegistration", "pendingRegistrationResolver", "Lcom/gigya/android/sdk/interruption/IPendingRegistrationResolver;", "insertChineseUser", "Lcom/piaggio/bike/database/entities/User;", "userId", "updateChineseUser", "user", "updateUserFromGigya", "response", "Lcom/piaggio/bike/data/authentication/GigyaManager$PiaggioGigyaAccount;", "setupUser", "accountData", "setupChineseUser", PluginAuthEventDef.LOGOUT, "register", "Lcom/piaggio/bike/data/authentication/GigyaManager$OnSignUpResult;", "recoverPassword", "Lcom/piaggio/bike/data/authentication/GigyaManager$OnResetPasswordResult;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AuthenticationManager {
    private static FirebaseAnalytics firebaseAnalytics;
    public static final AuthenticationManager INSTANCE = new AuthenticationManager();
    private static final UserDao mUserDao = AppDatabase.INSTANCE.getINSTANCE().users();

    private AuthenticationManager() {
    }

    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        FirebaseAnalytics firebaseAnalytics2 = FirebaseAnalytics.getInstance(context);
        Intrinsics.checkNotNullExpressionValue(firebaseAnalytics2, "getInstance(...)");
        firebaseAnalytics = firebaseAnalytics2;
    }

    public final void checkUserSession(final GigyaManager.OnUserAccountInfoResult listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        GigyaManager.INSTANCE.checkUserSession(new GigyaManager.OnUserAccountInfoResult() { // from class: com.piaggio.bike.data.authentication.AuthenticationManager.checkUserSession.1
            @Override // com.piaggio.bike.data.authentication.GigyaManager.OnUserAccountInfoResult
            public void onSuccess(GigyaManager.PiaggioGigyaAccount response) {
                AuthenticationManager.INSTANCE.updateUserFromGigya(response);
                listener.onSuccess(response);
            }

            @Override // com.piaggio.bike.data.authentication.GigyaManager.OnUserAccountInfoResult
            public void onError(GigyaError response) {
                listener.onError(response);
            }

            @Override // com.piaggio.bike.data.authentication.GigyaManager.OnUserAccountInfoResult
            public void onNoValidSessionFound() {
                listener.onNoValidSessionFound();
            }
        });
    }

    public final void login(String email, String password, final GigyaManager.OnLoginResult listener) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(listener, "listener");
        GigyaManager.INSTANCE.doLogin(email, password, new GigyaManager.OnLoginResult() { // from class: com.piaggio.bike.data.authentication.AuthenticationManager.login.1
            @Override // com.piaggio.bike.data.authentication.GigyaManager.OnLoginResult
            public void onSuccess(GigyaManager.PiaggioGigyaAccount response) {
                GigyaManager gigyaManager = GigyaManager.INSTANCE;
                final GigyaManager.OnLoginResult onLoginResult = listener;
                gigyaManager.getUserAccountDetails(new GigyaManager.OnUserAccountInfoResult() { // from class: com.piaggio.bike.data.authentication.AuthenticationManager$login$1$onSuccess$1
                    @Override // com.piaggio.bike.data.authentication.GigyaManager.OnUserAccountInfoResult
                    public void onSuccess(GigyaManager.PiaggioGigyaAccount response2) {
                        AuthenticationManager.INSTANCE.updateUserFromGigya(response2);
                        onLoginResult.onSuccess(response2);
                        FirebaseAnalytics firebaseAnalytics2 = AuthenticationManager.firebaseAnalytics;
                        if (firebaseAnalytics2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("firebaseAnalytics");
                            firebaseAnalytics2 = null;
                        }
                        PiaggioAnalyticsKt.logLoginSuccess(firebaseAnalytics2);
                    }

                    @Override // com.piaggio.bike.data.authentication.GigyaManager.OnUserAccountInfoResult
                    public void onError(GigyaError response2) {
                        onLoginResult.onError(response2);
                    }

                    @Override // com.piaggio.bike.data.authentication.GigyaManager.OnUserAccountInfoResult
                    public void onNoValidSessionFound() {
                        onLoginResult.onError(null);
                    }
                });
            }

            @Override // com.piaggio.bike.data.authentication.GigyaManager.OnLoginResult
            public void onError(GigyaError response) {
                listener.onError(response);
            }

            @Override // com.piaggio.bike.data.authentication.GigyaManager.OnLoginResult
            public void onPendingRegistration() {
                listener.onPendingRegistration();
            }

            @Override // com.piaggio.bike.data.authentication.GigyaManager.OnLoginResult
            public void onPendingVerification() {
                listener.onPendingVerification();
            }
        });
    }

    public final void socialLogin(final GigyaManager.OnSocialLoginResult listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        GigyaManager.INSTANCE.doSocialLogin(new GigyaManager.OnSocialLoginResult() { // from class: com.piaggio.bike.data.authentication.AuthenticationManager.socialLogin.1
            @Override // com.piaggio.bike.data.authentication.GigyaManager.OnSocialLoginResult
            public void onSuccess(GigyaManager.PiaggioGigyaAccount response) {
                GigyaManager gigyaManager = GigyaManager.INSTANCE;
                final GigyaManager.OnSocialLoginResult onSocialLoginResult = listener;
                gigyaManager.getUserAccountDetails(new GigyaManager.OnUserAccountInfoResult() { // from class: com.piaggio.bike.data.authentication.AuthenticationManager$socialLogin$1$onSuccess$1
                    @Override // com.piaggio.bike.data.authentication.GigyaManager.OnUserAccountInfoResult
                    public void onSuccess(GigyaManager.PiaggioGigyaAccount response2) {
                        AuthenticationManager.INSTANCE.updateUserFromGigya(response2);
                        onSocialLoginResult.onSuccess(response2);
                        FirebaseAnalytics firebaseAnalytics2 = AuthenticationManager.firebaseAnalytics;
                        if (firebaseAnalytics2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("firebaseAnalytics");
                            firebaseAnalytics2 = null;
                        }
                        PiaggioAnalyticsKt.logSocialLoginSuccess(firebaseAnalytics2);
                    }

                    @Override // com.piaggio.bike.data.authentication.GigyaManager.OnUserAccountInfoResult
                    public void onError(GigyaError response2) {
                        onSocialLoginResult.onError(response2);
                    }

                    @Override // com.piaggio.bike.data.authentication.GigyaManager.OnUserAccountInfoResult
                    public void onNoValidSessionFound() {
                        onSocialLoginResult.onError(null);
                    }
                });
            }

            @Override // com.piaggio.bike.data.authentication.GigyaManager.OnSocialLoginResult
            public void onError(GigyaError response) {
                listener.onError(response);
            }

            @Override // com.piaggio.bike.data.authentication.GigyaManager.OnSocialLoginResult
            public void onPendingVerification() {
                listener.onPendingVerification();
            }

            @Override // com.piaggio.bike.data.authentication.GigyaManager.OnSocialLoginResult
            public void onPendingRegistration(IPendingRegistrationResolver resolver, Profile profile) {
                Intrinsics.checkNotNullParameter(resolver, "resolver");
                Intrinsics.checkNotNullParameter(profile, "profile");
                listener.onPendingRegistration(resolver, profile);
            }

            @Override // com.piaggio.bike.data.authentication.GigyaManager.OnSocialLoginResult
            public void onConflictingAccounts(String existingLoginID, ILinkAccountsResolver resolver) {
                Intrinsics.checkNotNullParameter(resolver, "resolver");
                listener.onConflictingAccounts(existingLoginID, resolver);
            }

            @Override // com.piaggio.bike.data.authentication.GigyaManager.OnSocialLoginResult
            public void onCancel() {
                listener.onCancel();
            }
        });
    }

    public final void linkSocialAccount(String existingLoginID, String password, ILinkAccountsResolver resolver, final GigyaManager.OnLinkSocialAccountResult listener) {
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        Intrinsics.checkNotNullParameter(listener, "listener");
        GigyaManager.INSTANCE.linkSocialAccount(existingLoginID, password, resolver, new GigyaManager.OnLinkSocialAccountResult() { // from class: com.piaggio.bike.data.authentication.AuthenticationManager.linkSocialAccount.1
            @Override // com.piaggio.bike.data.authentication.GigyaManager.OnLinkSocialAccountResult
            public void onError(GigyaError response) {
                listener.onError(response);
            }
        });
    }

    public final void updateUserProfile(final GigyaManager.GigyaUser gigyaUser, final Uri photoUri, final GigyaManager.OnUserAccountUpdateResult listener) {
        Intrinsics.checkNotNullParameter(gigyaUser, "gigyaUser");
        Intrinsics.checkNotNullParameter(listener, "listener");
        GigyaManager.INSTANCE.updateProfileInfo(gigyaUser, new GigyaManager.OnUserAccountUpdateResult() { // from class: com.piaggio.bike.data.authentication.AuthenticationManager.updateUserProfile.1
            @Override // com.piaggio.bike.data.authentication.GigyaManager.OnUserAccountUpdateResult
            public void onSuccess() {
                AuthenticationManager authenticationManager = AuthenticationManager.INSTANCE;
                final GigyaManager.OnUserAccountUpdateResult onUserAccountUpdateResult = listener;
                final Uri uri = photoUri;
                final GigyaManager.GigyaUser gigyaUser2 = gigyaUser;
                authenticationManager.checkUserSession(new GigyaManager.OnUserAccountInfoResult() { // from class: com.piaggio.bike.data.authentication.AuthenticationManager$updateUserProfile$1$onSuccess$1
                    @Override // com.piaggio.bike.data.authentication.GigyaManager.OnUserAccountInfoResult
                    public void onSuccess(GigyaManager.PiaggioGigyaAccount response) {
                        AuthenticationManager.INSTANCE.updateUserFromGigya(response);
                        User currentUser = DataManager.INSTANCE.getCurrentUser();
                        if (currentUser != null) {
                            Uri uri2 = uri;
                            GigyaManager.GigyaUser gigyaUser3 = gigyaUser2;
                            DataManager.INSTANCE.saveUserProfilePhoto(currentUser, uri2);
                            currentUser.setDriverLicense(gigyaUser3.getDrivingLicense());
                            AuthenticationManager.mUserDao.update(currentUser);
                        }
                        onUserAccountUpdateResult.onSuccess();
                    }

                    @Override // com.piaggio.bike.data.authentication.GigyaManager.OnUserAccountInfoResult
                    public void onError(GigyaError response) {
                        onUserAccountUpdateResult.onError();
                    }

                    @Override // com.piaggio.bike.data.authentication.GigyaManager.OnUserAccountInfoResult
                    public void onNoValidSessionFound() {
                        onUserAccountUpdateResult.onError();
                    }
                });
            }

            @Override // com.piaggio.bike.data.authentication.GigyaManager.OnUserAccountUpdateResult
            public void onError() {
                listener.onError();
            }
        });
    }

    public final void finalizeFacebookRegistration(GigyaManager.GigyaUser gigyaUser, IPendingRegistrationResolver pendingRegistrationResolver) {
        Intrinsics.checkNotNullParameter(gigyaUser, "gigyaUser");
        Intrinsics.checkNotNullParameter(pendingRegistrationResolver, "pendingRegistrationResolver");
        GigyaManager.INSTANCE.finalizeSocialLogin(gigyaUser, pendingRegistrationResolver);
    }

    public final User insertChineseUser(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        User user = setupChineseUser(userId);
        mUserDao.insertOrUpdate(user);
        PersistentPreferences.INSTANCE.setUserUid(userId);
        PersistentPreferences.INSTANCE.setNotificationFindMyBikeEnabled(false);
        DataManager.INSTANCE.updateAppStatus();
        return user;
    }

    public final User updateChineseUser(User user, Uri photoUri) {
        Intrinsics.checkNotNullParameter(user, "user");
        if (photoUri != null) {
            DataManager.INSTANCE.saveUserProfilePhoto(user, photoUri);
        }
        mUserDao.update(user);
        return user;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final User updateUserFromGigya(GigyaManager.PiaggioGigyaAccount response) {
        String uid;
        if (response == null || (uid = response.getUID()) == null) {
            return null;
        }
        UserDao userDao = mUserDao;
        User user = userDao.getUser(uid);
        if (user == null) {
            user = new User(uid);
        }
        userDao.insertOrUpdate(setupUser(response, user));
        PersistentPreferences.INSTANCE.setUserUid(uid);
        DataManager.INSTANCE.updateAppStatus();
        return user;
    }

    private final User setupUser(GigyaManager.PiaggioGigyaAccount accountData, User user) {
        String number;
        List<Phone> phones;
        Profile profile = accountData.getProfile();
        Phone phone = null;
        String firstName = profile != null ? profile.getFirstName() : null;
        String lastName = profile != null ? profile.getLastName() : null;
        String email = profile != null ? profile.getEmail() : null;
        String country = profile != null ? profile.getCountry() : null;
        String zip = profile != null ? profile.getZip() : null;
        Long birthDate = GigyaManager.INSTANCE.getBirthDate(profile != null ? profile.getBirthDay() : null, profile != null ? profile.getBirthMonth() : null, profile != null ? profile.getBirthYear() : null);
        String nickname = profile != null ? profile.getNickname() : null;
        if (profile != null && (phones = profile.getPhones()) != null) {
            phone = (Phone) CollectionsKt.firstOrNull((List) phones);
        }
        GigyaManager.AccountExtraData data = accountData.getData();
        boolean privacyB = data != null ? data.getPrivacyB() : false;
        if (firstName != null) {
            user.setName(firstName);
        }
        if (lastName != null) {
            user.setLastName(lastName);
        }
        if (email != null) {
            user.setEmail(email);
        }
        if (birthDate != null) {
            user.setBirthday(Long.valueOf(birthDate.longValue()));
        }
        if (country != null) {
            user.setCountryCode(country);
        }
        if (zip != null) {
            user.setZipCode(zip);
        }
        if (nickname != null) {
            user.setNickname(nickname);
        }
        if (phone != null && (number = phone.getNumber()) != null) {
            user.setPhoneNumber(number);
        }
        user.setHasMarketingConsent(privacyB);
        return user;
    }

    private final User setupChineseUser(String userId) {
        User user = new User(userId);
        user.setName("");
        user.setLastName("");
        user.setEmail("");
        user.setCountryCode("zh");
        user.setZipCode("");
        user.setNickname("");
        user.setPhoneNumber("");
        user.setDriverLicense("");
        user.setBirthday(null);
        user.setPhotoFileName(null);
        user.setShowVehicleNotificationSetting(true);
        user.setShowTemperatureNotificationSetting(true);
        user.setShowFuelNotificationSetting(true);
        user.setShowBatteryEmptyNotificationSetting(true);
        user.setShowBatteryHintNotificationSetting(true);
        user.setShowFindMyVespaNotificationSetting(true);
        user.setHasMarketingConsent(false);
        return user;
    }

    public final void logout(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        GigyaManager.INSTANCE.logout();
        PersistentPreferences.INSTANCE.clearAllPreferences();
        DataManager.INSTANCE.updateAppStatus();
        FirebaseAnalytics firebaseAnalytics2 = firebaseAnalytics;
        if (firebaseAnalytics2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("firebaseAnalytics");
            firebaseAnalytics2 = null;
        }
        Country country = DataManager.INSTANCE.getCountry();
        PiaggioAnalyticsKt.setUserStatus(firebaseAnalytics2, "guest", country != null ? country.getCode() : null, null);
    }

    public final void register(GigyaManager.GigyaUser user, final GigyaManager.OnSignUpResult listener) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(listener, "listener");
        GigyaManager.INSTANCE.doSignup(user, new GigyaManager.OnSignUpResult() { // from class: com.piaggio.bike.data.authentication.AuthenticationManager.register.1
            @Override // com.piaggio.bike.data.authentication.GigyaManager.OnSignUpResult
            public void onSuccess(GigyaManager.PiaggioGigyaAccount response) {
                Timber.INSTANCE.d("onSuccess", new Object[0]);
                listener.onSuccess(response);
                FirebaseAnalytics firebaseAnalytics2 = AuthenticationManager.firebaseAnalytics;
                if (firebaseAnalytics2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("firebaseAnalytics");
                    firebaseAnalytics2 = null;
                }
                PiaggioAnalyticsKt.logRegistrationSuccess(firebaseAnalytics2);
            }

            @Override // com.piaggio.bike.data.authentication.GigyaManager.OnSignUpResult
            public void onPendingVerification() {
                Timber.INSTANCE.d("onPendingVerification", new Object[0]);
                listener.onPendingVerification();
            }

            @Override // com.piaggio.bike.data.authentication.GigyaManager.OnSignUpResult
            public void onPendingRegistration() {
                Timber.INSTANCE.d("onPendingRegistration", new Object[0]);
                listener.onPendingRegistration();
            }

            @Override // com.piaggio.bike.data.authentication.GigyaManager.OnSignUpResult
            public void onValidationError() {
                Timber.INSTANCE.d("onEmailAlreadyExists", new Object[0]);
                listener.onValidationError();
            }

            @Override // com.piaggio.bike.data.authentication.GigyaManager.OnSignUpResult
            public void onError() {
                Timber.INSTANCE.d("onError", new Object[0]);
                listener.onError();
            }
        });
    }

    public final void recoverPassword(String email, final GigyaManager.OnResetPasswordResult listener) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(listener, "listener");
        GigyaManager.INSTANCE.recoverPassword(email, new GigyaManager.OnResetPasswordResult() { // from class: com.piaggio.bike.data.authentication.AuthenticationManager.recoverPassword.1
            @Override // com.piaggio.bike.data.authentication.GigyaManager.OnResetPasswordResult
            public void onSuccess() {
                listener.onSuccess();
            }

            @Override // com.piaggio.bike.data.authentication.GigyaManager.OnResetPasswordResult
            public void onError() {
                listener.onError();
            }
        });
    }
}
