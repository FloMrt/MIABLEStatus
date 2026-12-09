package com.piaggio.bike.data.authentication;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.appevents.UserDataStore;
import com.gigya.android.sdk.Gigya;
import com.gigya.android.sdk.GigyaCallback;
import com.gigya.android.sdk.GigyaDefinitions;
import com.gigya.android.sdk.GigyaLogger;
import com.gigya.android.sdk.GigyaLoginCallback;
import com.gigya.android.sdk.account.models.GigyaAccount;
import com.gigya.android.sdk.account.models.Phone;
import com.gigya.android.sdk.account.models.Profile;
import com.gigya.android.sdk.api.GigyaApiResponse;
import com.gigya.android.sdk.interruption.IPendingRegistrationResolver;
import com.gigya.android.sdk.interruption.link.ILinkAccountsResolver;
import com.gigya.android.sdk.interruption.tfa.TFAResolverFactory;
import com.gigya.android.sdk.interruption.tfa.models.TFAProviderModel;
import com.gigya.android.sdk.network.GigyaError;
import com.gigya.android.sdk.session.SessionInfo;
import com.gigya.android.sdk.ui.plugin.PluginAuthEventDef;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.Firebase;
import com.google.firebase.crashlytics.FirebaseCrashlyticsKt;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.piaggio.bike.PiaggioApplication;
import com.piaggio.bike.R;
import com.piaggio.bike.ui.sos.exception.AddMyselfException;
import com.piaggio.bike.utils.SignupServerErrorException;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;
import timber.log.Timber;

/* JADX INFO: compiled from: GigyaManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001:\nUVWXYZ[\\]^B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.J\u000e\u0010/\u001a\u00020,2\u0006\u00100\u001a\u000201J\u000e\u00102\u001a\u00020,2\u0006\u00100\u001a\u000201J\u001e\u00103\u001a\b\u0012\u0004\u0012\u000205042\u0006\u00106\u001a\u00020\u00052\b\b\u0002\u00107\u001a\u000205J\u001e\u00108\u001a\u00020,2\u0006\u00106\u001a\u00020\u00052\u0006\u00109\u001a\u00020\u00052\u0006\u00100\u001a\u00020:J\u0016\u0010;\u001a\u00020,2\u0006\u0010<\u001a\u00020=2\u0006\u00100\u001a\u00020>J\u0016\u0010?\u001a\u00020,2\u0006\u0010<\u001a\u00020=2\u0006\u00100\u001a\u00020@J\u0006\u0010A\u001a\u00020,J\u000e\u0010B\u001a\u00020,2\u0006\u00100\u001a\u00020CJ\u0016\u0010D\u001a\u00020,2\u0006\u0010<\u001a\u00020=2\u0006\u0010)\u001a\u00020*J(\u0010E\u001a\u00020,2\b\u0010F\u001a\u0004\u0018\u00010\u00052\u0006\u00109\u001a\u00020\u00052\u0006\u0010G\u001a\u00020H2\u0006\u00100\u001a\u00020IJ\u0016\u0010J\u001a\u00020,2\u0006\u00106\u001a\u00020\u00052\u0006\u00100\u001a\u00020KJ+\u0010L\u001a\u0004\u0018\u00010M2\b\u0010N\u001a\u0004\u0018\u00010\u001c2\b\u0010O\u001a\u0004\u0018\u00010\u001c2\b\u0010P\u001a\u0004\u0018\u00010\u001c¢\u0006\u0002\u0010QJ)\u0010L\u001a\u0016\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c\u0018\u00010R2\b\u0010S\u001a\u0004\u0018\u00010M¢\u0006\u0002\u0010TR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u00020\u00058\u0006X\u0087D¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u00020\u00058\u0006X\u0087D¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u00020\u00058\u0006X\u0087D¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u00020\u00058\u0006X\u0087D¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u00020\u00058\u0006X\u0087D¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u00020\u00058\u0006X\u0087D¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u00020\u00058\u0006X\u0087D¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u00020\u00058\u0006X\u0087D¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u00020\u00058\u0006X\u0087D¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u00020\u00058\u0006X\u0087D¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u00020\u00058\u0006X\u0087D¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u00020\u00058\u0006X\u0087D¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u00020\u00058\u0006X\u0087D¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u00020\u00058\u0006X\u0087D¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u00020\u00058\u0006X\u0087D¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u00020\u00058\u0006X\u0087D¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u00020\u001c8\u0006X\u0087D¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u00020\u001c8\u0006X\u0087D¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u00020\u001c8\u0006X\u0087D¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u00020\u001c8\u0006X\u0087D¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u00020\u001c8\u0006X\u0087D¢\u0006\u0002\n\u0000R\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\"\u0010&\u001a\u0004\u0018\u00010#2\b\u0010%\u001a\u0004\u0018\u00010#@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0010\u0010)\u001a\u0004\u0018\u00010*X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006_"}, d2 = {"Lcom/piaggio/bike/data/authentication/GigyaManager;", "", "<init>", "()V", "KEY_OBJECT_PROFILE", "", "KEY_OBJECT_DATA", "KEY_LOGIN_ID", "KEY_FIRST_NAME", "KEY_LAST_NAME", "KEY_PASSWORD", "KEY_EMAIL", "KEY_COUNTRY", "KEY_BIRTHDAY_DAY", "KEY_BIRTHDAY_MONTH", "KEY_BIRTHDAY_YEAR", "KEY_ZIP_CODE", "KEY_NICKNAME", "KEY_REG_TOKEN", "KEY_ARRAY_PHONES", "KEY_FINALIZE_REGISTRATION", "KEY_LANGUAGE", "KEY_LOCALE", "KEY_PRIVACY_A", "KEY_PRIVACY_B", "KEY_PRIVACY_PROFILING", "KEY_BRAND", "ERROR_LOGIN", "", "ERROR_USER_ALREADY_PRESENT", "ERROR_PENDING_VERIFICATION", "ERROR_PENDING_REGISTRATION", "ERROR_USER_EMAIL_ALREADY_PRESENT", "mGigya", "Lcom/gigya/android/sdk/Gigya;", "Lcom/piaggio/bike/data/authentication/GigyaManager$PiaggioGigyaAccount;", GigyaManager.KEY_BRAND, "value", "accountData", "getAccountData", "()Lcom/piaggio/bike/data/authentication/GigyaManager$PiaggioGigyaAccount;", "pendingRegistrationResolver", "Lcom/gigya/android/sdk/interruption/IPendingRegistrationResolver;", "init", "", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "checkUserSession", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/piaggio/bike/data/authentication/GigyaManager$OnUserAccountInfoResult;", "getUserAccountDetails", "isUserExist", "Lkotlinx/coroutines/flow/Flow;", "", "email", "ignoreUserAccount", "doLogin", GigyaDefinitions.AccountIncludes.PASSWORD, "Lcom/piaggio/bike/data/authentication/GigyaManager$OnLoginResult;", "doSignup", "gigyaUser", "Lcom/piaggio/bike/data/authentication/GigyaManager$GigyaUser;", "Lcom/piaggio/bike/data/authentication/GigyaManager$OnSignUpResult;", "updateProfileInfo", "Lcom/piaggio/bike/data/authentication/GigyaManager$OnUserAccountUpdateResult;", PluginAuthEventDef.LOGOUT, "doSocialLogin", "Lcom/piaggio/bike/data/authentication/GigyaManager$OnSocialLoginResult;", "finalizeSocialLogin", "linkSocialAccount", "existingLoginID", "resolver", "Lcom/gigya/android/sdk/interruption/link/ILinkAccountsResolver;", "Lcom/piaggio/bike/data/authentication/GigyaManager$OnLinkSocialAccountResult;", "recoverPassword", "Lcom/piaggio/bike/data/authentication/GigyaManager$OnResetPasswordResult;", "getBirthDate", "", "day", "month", "year", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Ljava/lang/Long;", "Lkotlin/Triple;", "birthDataMillis", "(Ljava/lang/Long;)Lkotlin/Triple;", "OnLoginResult", "OnSocialLoginResult", "OnLinkSocialAccountResult", "OnResetPasswordResult", "OnUserAccountInfoResult", "OnSignUpResult", "OnUserAccountUpdateResult", "PiaggioGigyaAccount", "GigyaUser", "AccountExtraData", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GigyaManager {
    private static final String KEY_BRAND = "brand";
    public static final String KEY_OBJECT_DATA = "data";
    public static final String KEY_OBJECT_PROFILE = "profile";
    private static final String KEY_PRIVACY_A = "privacyA";
    private static final String KEY_PRIVACY_B = "privacyB";
    private static final String KEY_PRIVACY_PROFILING = "privacyProfiling";
    private static PiaggioGigyaAccount accountData;
    private static String brand;
    private static Gigya<PiaggioGigyaAccount> mGigya;
    private static IPendingRegistrationResolver pendingRegistrationResolver;
    public static final GigyaManager INSTANCE = new GigyaManager();
    public static final String KEY_LOGIN_ID = "loginID";
    public static final String KEY_FIRST_NAME = "firstName";
    public static final String KEY_LAST_NAME = "lastName";
    public static final String KEY_PASSWORD = GigyaDefinitions.AccountIncludes.PASSWORD;
    public static final String KEY_EMAIL = "email";
    public static final String KEY_COUNTRY = UserDataStore.COUNTRY;
    public static final String KEY_BIRTHDAY_DAY = "birthDay";
    public static final String KEY_BIRTHDAY_MONTH = "birthMonth";
    public static final String KEY_BIRTHDAY_YEAR = "birthYear";
    public static final String KEY_ZIP_CODE = "zip";
    public static final String KEY_NICKNAME = "nickname";
    public static final String KEY_REG_TOKEN = "regToken";
    public static final String KEY_ARRAY_PHONES = GigyaDefinitions.AccountProfileExtraFields.PHONES;
    public static final String KEY_FINALIZE_REGISTRATION = "finalizeRegistration";
    public static final String KEY_LANGUAGE = "lang";
    public static final String KEY_LOCALE = GigyaDefinitions.AccountProfileExtraFields.LOCALE;
    public static final int ERROR_LOGIN = 403042;
    public static final int ERROR_USER_ALREADY_PRESENT = GigyaError.Codes.ERROR_LOGIN_IDENTIFIER_EXISTS;
    public static final int ERROR_PENDING_VERIFICATION = GigyaError.Codes.ERROR_ACCOUNT_PENDING_VERIFICATION;
    public static final int ERROR_PENDING_REGISTRATION = GigyaError.Codes.ERROR_ACCOUNT_PENDING_REGISTRATION;
    public static final int ERROR_USER_EMAIL_ALREADY_PRESENT = 400003;

    /* JADX INFO: compiled from: GigyaManager.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/data/authentication/GigyaManager$OnLinkSocialAccountResult;", "", "onError", "", "response", "Lcom/gigya/android/sdk/network/GigyaError;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface OnLinkSocialAccountResult {
        void onError(GigyaError response);
    }

    /* JADX INFO: compiled from: GigyaManager.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0007H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/data/authentication/GigyaManager$OnLoginResult;", "", "onSuccess", "", "response", "Lcom/piaggio/bike/data/authentication/GigyaManager$PiaggioGigyaAccount;", "onError", "Lcom/gigya/android/sdk/network/GigyaError;", "onPendingVerification", "onPendingRegistration", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface OnLoginResult {
        void onError(GigyaError response);

        void onPendingRegistration();

        void onPendingVerification();

        void onSuccess(PiaggioGigyaAccount response);
    }

    /* JADX INFO: compiled from: GigyaManager.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/data/authentication/GigyaManager$OnResetPasswordResult;", "", "onSuccess", "", "onError", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface OnResetPasswordResult {
        void onError();

        void onSuccess();
    }

    /* JADX INFO: compiled from: GigyaManager.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/data/authentication/GigyaManager$OnSignUpResult;", "", "onSuccess", "", "response", "Lcom/piaggio/bike/data/authentication/GigyaManager$PiaggioGigyaAccount;", "onError", "onPendingRegistration", "onPendingVerification", "onValidationError", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface OnSignUpResult {
        void onError();

        void onPendingRegistration();

        void onPendingVerification();

        void onSuccess(PiaggioGigyaAccount response);

        void onValidationError();
    }

    /* JADX INFO: compiled from: GigyaManager.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\u0003H&J\u001a\u0010\f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0007\u001a\u00020\u000fH&J\u0012\u0010\u0010\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0011H&J\b\u0010\u0012\u001a\u00020\u0003H&¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/data/authentication/GigyaManager$OnSocialLoginResult;", "", "onSuccess", "", "response", "Lcom/piaggio/bike/data/authentication/GigyaManager$PiaggioGigyaAccount;", "onPendingRegistration", "resolver", "Lcom/gigya/android/sdk/interruption/IPendingRegistrationResolver;", "profile", "Lcom/gigya/android/sdk/account/models/Profile;", "onPendingVerification", "onConflictingAccounts", "existingLoginID", "", "Lcom/gigya/android/sdk/interruption/link/ILinkAccountsResolver;", "onError", "Lcom/gigya/android/sdk/network/GigyaError;", "onCancel", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface OnSocialLoginResult {
        void onCancel();

        void onConflictingAccounts(String existingLoginID, ILinkAccountsResolver resolver);

        void onError(GigyaError response);

        void onPendingRegistration(IPendingRegistrationResolver resolver, Profile profile);

        void onPendingVerification();

        void onSuccess(PiaggioGigyaAccount response);
    }

    /* JADX INFO: compiled from: GigyaManager.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0007H&J\b\u0010\b\u001a\u00020\u0003H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/data/authentication/GigyaManager$OnUserAccountInfoResult;", "", "onSuccess", "", "response", "Lcom/piaggio/bike/data/authentication/GigyaManager$PiaggioGigyaAccount;", "onError", "Lcom/gigya/android/sdk/network/GigyaError;", "onNoValidSessionFound", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface OnUserAccountInfoResult {
        void onError(GigyaError response);

        void onNoValidSessionFound();

        void onSuccess(PiaggioGigyaAccount response);
    }

    /* JADX INFO: compiled from: GigyaManager.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/data/authentication/GigyaManager$OnUserAccountUpdateResult;", "", "onSuccess", "", "onError", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface OnUserAccountUpdateResult {
        void onError();

        void onSuccess();
    }

    private GigyaManager() {
    }

    /* JADX INFO: compiled from: GigyaManager.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/data/authentication/GigyaManager$PiaggioGigyaAccount;", "Lcom/gigya/android/sdk/account/models/GigyaAccount;", "<init>", "()V", "data", "Lcom/piaggio/bike/data/authentication/GigyaManager$AccountExtraData;", "getData", "()Lcom/piaggio/bike/data/authentication/GigyaManager$AccountExtraData;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PiaggioGigyaAccount extends GigyaAccount {
        private final AccountExtraData data;

        public final AccountExtraData getData() {
            return this.data;
        }
    }

    /* JADX INFO: compiled from: GigyaManager.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u00105\u001a\u000206J\u0016\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u000206R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001e\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001d\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0007\"\u0004\b\u001f\u0010\tR\u001a\u0010 \u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0007\"\u0004\b\"\u0010\tR\u001a\u0010#\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0007\"\u0004\b%\u0010\tR\u001c\u0010&\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0007\"\u0004\b(\u0010\tR\u001a\u0010)\u001a\u00020*X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001a\u0010/\u001a\u00020*X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010,\"\u0004\b1\u0010.R\u001a\u00102\u001a\u00020*X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010,\"\u0004\b4\u0010.¨\u0006<"}, d2 = {"Lcom/piaggio/bike/data/authentication/GigyaManager$GigyaUser;", "Landroid/os/Parcelable;", "<init>", "()V", "email", "", "getEmail", "()Ljava/lang/String;", "setEmail", "(Ljava/lang/String;)V", GigyaDefinitions.AccountIncludes.PASSWORD, "getPassword", "setPassword", "firstname", "getFirstname", "setFirstname", "lastname", "getLastname", "setLastname", "nickName", "getNickName", "setNickName", "birthDay", "", "getBirthDay", "()Ljava/lang/Long;", "setBirthDay", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "countryCode", "getCountryCode", "setCountryCode", "zipCode", "getZipCode", "setZipCode", "phoneNumber", "getPhoneNumber", "setPhoneNumber", "drivingLicense", "getDrivingLicense", "setDrivingLicense", "privacyPolicyChecked", "", "getPrivacyPolicyChecked", "()Z", "setPrivacyPolicyChecked", "(Z)V", "marketingConsentsChecked", "getMarketingConsentsChecked", "setMarketingConsentsChecked", "profilingConsentsChecked", "getProfilingConsentsChecked", "setProfilingConsentsChecked", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class GigyaUser implements Parcelable {
        public static final Parcelable.Creator<GigyaUser> CREATOR = new Creator();
        private Long birthDay;
        private String drivingLicense;
        private boolean marketingConsentsChecked;
        private String nickName;
        private boolean privacyPolicyChecked;
        private boolean profilingConsentsChecked;
        private String email = "";
        private String password = "";
        private String firstname = "";
        private String lastname = "";
        private String countryCode = "";
        private String zipCode = "";
        private String phoneNumber = "";

        /* JADX INFO: compiled from: GigyaManager.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<GigyaUser> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final GigyaUser createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return new GigyaUser();
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final GigyaUser[] newArray(int i) {
                return new GigyaUser[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }

        public final String getEmail() {
            return this.email;
        }

        public final void setEmail(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.email = str;
        }

        public final String getPassword() {
            return this.password;
        }

        public final void setPassword(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.password = str;
        }

        public final String getFirstname() {
            return this.firstname;
        }

        public final void setFirstname(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.firstname = str;
        }

        public final String getLastname() {
            return this.lastname;
        }

        public final void setLastname(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.lastname = str;
        }

        public final String getNickName() {
            return this.nickName;
        }

        public final void setNickName(String str) {
            this.nickName = str;
        }

        public final Long getBirthDay() {
            return this.birthDay;
        }

        public final void setBirthDay(Long l) {
            this.birthDay = l;
        }

        public final String getCountryCode() {
            return this.countryCode;
        }

        public final void setCountryCode(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.countryCode = str;
        }

        public final String getZipCode() {
            return this.zipCode;
        }

        public final void setZipCode(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.zipCode = str;
        }

        public final String getPhoneNumber() {
            return this.phoneNumber;
        }

        public final void setPhoneNumber(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.phoneNumber = str;
        }

        public final String getDrivingLicense() {
            return this.drivingLicense;
        }

        public final void setDrivingLicense(String str) {
            this.drivingLicense = str;
        }

        public final boolean getPrivacyPolicyChecked() {
            return this.privacyPolicyChecked;
        }

        public final void setPrivacyPolicyChecked(boolean z) {
            this.privacyPolicyChecked = z;
        }

        public final boolean getMarketingConsentsChecked() {
            return this.marketingConsentsChecked;
        }

        public final void setMarketingConsentsChecked(boolean z) {
            this.marketingConsentsChecked = z;
        }

        public final boolean getProfilingConsentsChecked() {
            return this.profilingConsentsChecked;
        }

        public final void setProfilingConsentsChecked(boolean z) {
            this.profilingConsentsChecked = z;
        }
    }

    /* JADX INFO: compiled from: GigyaManager.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003J3\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0007HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006 "}, d2 = {"Lcom/piaggio/bike/data/authentication/GigyaManager$AccountExtraData;", "", GigyaManager.KEY_PRIVACY_A, "", GigyaManager.KEY_PRIVACY_B, GigyaManager.KEY_PRIVACY_PROFILING, GigyaManager.KEY_BRAND, "", "<init>", "(ZZZLjava/lang/String;)V", "getPrivacyA", "()Z", "setPrivacyA", "(Z)V", "getPrivacyB", "setPrivacyB", "getPrivacyProfiling", "setPrivacyProfiling", "getBrand", "()Ljava/lang/String;", "setBrand", "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class AccountExtraData {
        private String brand;
        private boolean privacyA;
        private boolean privacyB;
        private boolean privacyProfiling;

        public static /* synthetic */ AccountExtraData copy$default(AccountExtraData accountExtraData, boolean z, boolean z2, boolean z3, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                z = accountExtraData.privacyA;
            }
            if ((i & 2) != 0) {
                z2 = accountExtraData.privacyB;
            }
            if ((i & 4) != 0) {
                z3 = accountExtraData.privacyProfiling;
            }
            if ((i & 8) != 0) {
                str = accountExtraData.brand;
            }
            return accountExtraData.copy(z, z2, z3, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getPrivacyA() {
            return this.privacyA;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getPrivacyB() {
            return this.privacyB;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getPrivacyProfiling() {
            return this.privacyProfiling;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getBrand() {
            return this.brand;
        }

        public final AccountExtraData copy(boolean privacyA, boolean privacyB, boolean privacyProfiling, String brand) {
            return new AccountExtraData(privacyA, privacyB, privacyProfiling, brand);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AccountExtraData)) {
                return false;
            }
            AccountExtraData accountExtraData = (AccountExtraData) other;
            return this.privacyA == accountExtraData.privacyA && this.privacyB == accountExtraData.privacyB && this.privacyProfiling == accountExtraData.privacyProfiling && Intrinsics.areEqual(this.brand, accountExtraData.brand);
        }

        public int hashCode() {
            int iHashCode = ((((Boolean.hashCode(this.privacyA) * 31) + Boolean.hashCode(this.privacyB)) * 31) + Boolean.hashCode(this.privacyProfiling)) * 31;
            String str = this.brand;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "AccountExtraData(privacyA=" + this.privacyA + ", privacyB=" + this.privacyB + ", privacyProfiling=" + this.privacyProfiling + ", brand=" + this.brand + Constants.CLOSER;
        }

        public AccountExtraData(boolean z, boolean z2, boolean z3, String str) {
            this.privacyA = z;
            this.privacyB = z2;
            this.privacyProfiling = z3;
            this.brand = str;
        }

        public /* synthetic */ AccountExtraData(boolean z, boolean z2, boolean z3, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? false : z3, str);
        }

        public final boolean getPrivacyA() {
            return this.privacyA;
        }

        public final void setPrivacyA(boolean z) {
            this.privacyA = z;
        }

        public final boolean getPrivacyB() {
            return this.privacyB;
        }

        public final void setPrivacyB(boolean z) {
            this.privacyB = z;
        }

        public final boolean getPrivacyProfiling() {
            return this.privacyProfiling;
        }

        public final void setPrivacyProfiling(boolean z) {
            this.privacyProfiling = z;
        }

        public final String getBrand() {
            return this.brand;
        }

        public final void setBrand(String str) {
            this.brand = str;
        }
    }

    public final PiaggioGigyaAccount getAccountData() {
        return accountData;
    }

    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Gigya.setApplication(PiaggioApplication.INSTANCE.getInstance());
        GigyaLogger.setDebugMode(false);
        GigyaLogger.enableSmartLog(context);
        Gigya<PiaggioGigyaAccount> gigya = Gigya.getInstance(PiaggioGigyaAccount.class);
        gigya.init(context.getString(R.string.gigya_api_key), context.getString(R.string.gigya_domain));
        Intrinsics.checkNotNullExpressionValue(gigya, "apply(...)");
        mGigya = gigya;
        String string = context.getString(R.string.brand);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        brand = string;
    }

    public final void checkUserSession(OnUserAccountInfoResult listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Timber.INSTANCE.d("checkUserSession", new Object[0]);
        Gigya<PiaggioGigyaAccount> gigya = mGigya;
        if (gigya == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mGigya");
            gigya = null;
        }
        SessionInfo session = gigya.getSession();
        if (session != null && session.isValid()) {
            Timber.INSTANCE.d("There is a valid session", new Object[0]);
            getUserAccountDetails(listener);
        } else {
            Timber.INSTANCE.w("There is not a valid session", new Object[0]);
            listener.onNoValidSessionFound();
        }
    }

    public final void getUserAccountDetails(final OnUserAccountInfoResult listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Timber.INSTANCE.d("getUserAccountDetails...", new Object[0]);
        Map<String, Object> mapMapOf = MapsKt.mapOf(TuplesKt.to("extraProfileFields", KEY_ARRAY_PHONES));
        Gigya<PiaggioGigyaAccount> gigya = mGigya;
        if (gigya == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mGigya");
            gigya = null;
        }
        gigya.getAccount(true, mapMapOf, (GigyaCallback) new GigyaCallback<PiaggioGigyaAccount>() { // from class: com.piaggio.bike.data.authentication.GigyaManager.getUserAccountDetails.1
            @Override // com.gigya.android.sdk.GigyaCallback
            public void onSuccess(PiaggioGigyaAccount obj) {
                GigyaManager gigyaManager = GigyaManager.INSTANCE;
                GigyaManager.accountData = obj;
                listener.onSuccess(obj);
            }

            @Override // com.gigya.android.sdk.GigyaCallback
            public void onError(GigyaError error) {
                listener.onError(error);
            }
        });
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.authentication.GigyaManager$isUserExist$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: GigyaManager.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.authentication.GigyaManager$isUserExist$1", f = "GigyaManager.kt", i = {0}, l = {225}, m = "invokeSuspend", n = {"$this$callbackFlow"}, nl = {228}, s = {"L$0"}, v = 2)
    static final class C03791 extends SuspendLambda implements Function2<ProducerScope<? super Boolean>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $email;
        final /* synthetic */ boolean $ignoreUserAccount;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03791(boolean z, String str, Continuation<? super C03791> continuation) {
            super(2, continuation);
            this.$ignoreUserAccount = z;
            this.$email = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C03791 c03791 = new C03791(this.$ignoreUserAccount, this.$email, continuation);
            c03791.L$0 = obj;
            return c03791;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ProducerScope<? super Boolean> producerScope, Continuation<? super Unit> continuation) {
            return ((C03791) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Profile profile;
            final ProducerScope producerScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Gigya gigya = null;
                if (this.$ignoreUserAccount) {
                    String str = this.$email;
                    PiaggioGigyaAccount accountData = GigyaManager.INSTANCE.getAccountData();
                    if (Intrinsics.areEqual(str, (accountData == null || (profile = accountData.getProfile()) == null) ? null : profile.getEmail())) {
                        producerScope.close(new AddMyselfException());
                        return Unit.INSTANCE;
                    }
                }
                Gigya gigya2 = GigyaManager.mGigya;
                if (gigya2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mGigya");
                } else {
                    gigya = gigya2;
                }
                gigya.isAvailableLoginId(this.$email, new GigyaCallback<Boolean>() { // from class: com.piaggio.bike.data.authentication.GigyaManager.isUserExist.1.1
                    @Override // com.gigya.android.sdk.GigyaCallback
                    public /* bridge */ /* synthetic */ void onSuccess(Boolean bool) {
                        onSuccess(bool.booleanValue());
                    }

                    public void onSuccess(boolean p0) {
                        producerScope.mo2891trySendJP2dKIU(Boolean.valueOf(!p0));
                        SendChannel.DefaultImpls.close$default(producerScope, null, 1, null);
                    }

                    @Override // com.gigya.android.sdk.GigyaCallback
                    public void onError(GigyaError p0) {
                        producerScope.close(new Exception(p0 != null ? p0.getLocalizedMessage() : null));
                    }
                });
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, new Function0() { // from class: com.piaggio.bike.data.authentication.GigyaManager$isUserExist$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public static /* synthetic */ Flow isUserExist$default(GigyaManager gigyaManager, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return gigyaManager.isUserExist(str, z);
    }

    public final Flow<Boolean> isUserExist(String email, boolean ignoreUserAccount) {
        Intrinsics.checkNotNullParameter(email, "email");
        return FlowKt.callbackFlow(new C03791(ignoreUserAccount, email, null));
    }

    public final void doLogin(String email, String password, final OnLoginResult listener) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Timber.INSTANCE.d("doLogin", new Object[0]);
        Map<String, Object> mapMapOf = MapsKt.mapOf(TuplesKt.to(KEY_LOGIN_ID, email), TuplesKt.to(KEY_PASSWORD, password));
        Gigya<PiaggioGigyaAccount> gigya = mGigya;
        if (gigya == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mGigya");
            gigya = null;
        }
        gigya.login(mapMapOf, new GigyaLoginCallback<PiaggioGigyaAccount>() { // from class: com.piaggio.bike.data.authentication.GigyaManager.doLogin.1
            @Override // com.gigya.android.sdk.GigyaCallback
            public void onSuccess(PiaggioGigyaAccount obj) {
                Timber.INSTANCE.d("... login success! object " + (obj != null ? obj.getData() : null), new Object[0]);
                GigyaManager gigyaManager = GigyaManager.INSTANCE;
                GigyaManager.accountData = obj;
                listener.onSuccess(obj);
            }

            @Override // com.gigya.android.sdk.GigyaCallback
            public void onError(GigyaError error) {
                Timber.INSTANCE.w("login error -> " + (error != null ? Integer.valueOf(error.getErrorCode()) : null) + " - " + (error != null ? error.getLocalizedMessage() : null), new Object[0]);
                listener.onError(error);
            }

            @Override // com.gigya.android.sdk.GigyaLoginCallback
            public void onPendingRegistration(GigyaApiResponse response, IPendingRegistrationResolver resolver) {
                Intrinsics.checkNotNullParameter(response, "response");
                Intrinsics.checkNotNullParameter(resolver, "resolver");
                Timber.INSTANCE.w("... login onPendingRegistration!", new Object[0]);
                listener.onPendingRegistration();
            }

            @Override // com.gigya.android.sdk.GigyaLoginCallback
            public void onPendingVerification(GigyaApiResponse response, String regToken) {
                Intrinsics.checkNotNullParameter(response, "response");
                Timber.INSTANCE.w("... login onPendingVerification!", new Object[0]);
                listener.onPendingVerification();
            }

            @Override // com.gigya.android.sdk.GigyaLoginCallback
            public void onPendingTwoFactorRegistration(GigyaApiResponse response, List<TFAProviderModel> inactiveProviders, TFAResolverFactory resolverFactory) {
                Intrinsics.checkNotNullParameter(response, "response");
                Intrinsics.checkNotNullParameter(inactiveProviders, "inactiveProviders");
                Intrinsics.checkNotNullParameter(resolverFactory, "resolverFactory");
                Timber.INSTANCE.w("... login onPendingTwoFactorRegistration!", new Object[0]);
                listener.onPendingRegistration();
            }

            @Override // com.gigya.android.sdk.GigyaLoginCallback
            public void onPendingTwoFactorVerification(GigyaApiResponse response, List<TFAProviderModel> activeProviders, TFAResolverFactory resolverFactory) {
                Intrinsics.checkNotNullParameter(response, "response");
                Intrinsics.checkNotNullParameter(activeProviders, "activeProviders");
                Intrinsics.checkNotNullParameter(resolverFactory, "resolverFactory");
                Timber.INSTANCE.w("... login onPendingTwoFactorVerification!", new Object[0]);
                listener.onPendingVerification();
            }
        });
    }

    public final void doSignup(GigyaUser gigyaUser, final OnSignUpResult listener) {
        Intrinsics.checkNotNullParameter(gigyaUser, "gigyaUser");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("profile", new Gson().toJson(MapsKt.mapOf(TuplesKt.to(KEY_FIRST_NAME, gigyaUser.getFirstname()), TuplesKt.to(KEY_LAST_NAME, gigyaUser.getLastname()), TuplesKt.to(KEY_COUNTRY, gigyaUser.getCountryCode()), TuplesKt.to(KEY_NICKNAME, ""), TuplesKt.to(KEY_ZIP_CODE, gigyaUser.getZipCode()), TuplesKt.to(KEY_ARRAY_PHONES, MapsKt.mapOf(TuplesKt.to("type", "mobile"), TuplesKt.to("number", gigyaUser.getPhoneNumber()))), TuplesKt.to(KEY_LOCALE, Locale.getDefault().getCountry()))));
        Gson gson = new Gson();
        Pair[] pairArr2 = new Pair[4];
        String str = brand;
        Gigya<PiaggioGigyaAccount> gigya = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException(KEY_BRAND);
            str = null;
        }
        pairArr2[0] = TuplesKt.to(KEY_BRAND, str);
        pairArr2[1] = TuplesKt.to(KEY_PRIVACY_A, Boolean.valueOf(gigyaUser.getPrivacyPolicyChecked()));
        pairArr2[2] = TuplesKt.to(KEY_PRIVACY_B, Boolean.valueOf(gigyaUser.getMarketingConsentsChecked()));
        pairArr2[3] = TuplesKt.to(KEY_PRIVACY_PROFILING, Boolean.valueOf(gigyaUser.getProfilingConsentsChecked()));
        pairArr[1] = TuplesKt.to("data", gson.toJson(MapsKt.mapOf(pairArr2)));
        pairArr[2] = TuplesKt.to(KEY_FINALIZE_REGISTRATION, "true");
        String str2 = KEY_LANGUAGE;
        String language = Locale.getDefault().getLanguage();
        Intrinsics.checkNotNullExpressionValue(language, "getLanguage(...)");
        String upperCase = language.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        pairArr[3] = TuplesKt.to(str2, upperCase);
        Map<String, Object> mapMutableMapOf = MapsKt.mutableMapOf(pairArr);
        Timber.INSTANCE.d("doSignUp with params: " + mapMutableMapOf, new Object[0]);
        Gigya<PiaggioGigyaAccount> gigya2 = mGigya;
        if (gigya2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mGigya");
        } else {
            gigya = gigya2;
        }
        gigya.register(gigyaUser.getEmail(), gigyaUser.getPassword(), mapMutableMapOf, new GigyaLoginCallback<PiaggioGigyaAccount>() { // from class: com.piaggio.bike.data.authentication.GigyaManager.doSignup.1
            @Override // com.gigya.android.sdk.GigyaCallback
            public void onSuccess(PiaggioGigyaAccount account) {
                Timber.INSTANCE.d("doSignUp success!", new Object[0]);
                listener.onSuccess(account);
            }

            @Override // com.gigya.android.sdk.GigyaCallback
            public void onError(GigyaError error) {
                String str3 = "Error code: " + (error != null ? Integer.valueOf(error.getErrorCode()) : null) + ", Error Message: " + (error != null ? error.getLocalizedMessage() : null) + ", Status code " + (error != null ? Integer.valueOf(error.getStatusCode()) : null) + "\nData: " + (error != null ? error.getData() : null);
                Timber.INSTANCE.w("doSignUp error -> " + str3, new Object[0]);
                FirebaseCrashlyticsKt.getCrashlytics(Firebase.INSTANCE).recordException(new SignupServerErrorException(str3));
                Integer numValueOf = error != null ? Integer.valueOf(error.getErrorCode()) : null;
                if (numValueOf != null && numValueOf.intValue() == 400009) {
                    listener.onValidationError();
                    return;
                }
                if (numValueOf != null && numValueOf.intValue() == 206002) {
                    listener.onPendingVerification();
                } else if (numValueOf != null && numValueOf.intValue() == 206001) {
                    listener.onPendingRegistration();
                } else {
                    listener.onError();
                }
            }
        });
    }

    public final void updateProfileInfo(final GigyaUser gigyaUser, final OnUserAccountUpdateResult listener) {
        Intrinsics.checkNotNullParameter(gigyaUser, "gigyaUser");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Gigya<PiaggioGigyaAccount> gigya = mGigya;
        if (gigya == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mGigya");
            gigya = null;
        }
        gigya.getAccount(true, (GigyaCallback) new GigyaCallback<PiaggioGigyaAccount>() { // from class: com.piaggio.bike.data.authentication.GigyaManager.updateProfileInfo.1
            @Override // com.gigya.android.sdk.GigyaCallback
            public void onSuccess(PiaggioGigyaAccount account) {
                GigyaManager gigyaManager = GigyaManager.INSTANCE;
                GigyaManager.accountData = account;
                if (account != null) {
                    GigyaUser gigyaUser2 = gigyaUser;
                    Profile profile = account.getProfile();
                    if (profile != null) {
                        profile.setFirstName(gigyaUser2.getFirstname());
                    }
                    Profile profile2 = account.getProfile();
                    if (profile2 != null) {
                        profile2.setLastName(gigyaUser2.getLastname());
                    }
                    Profile profile3 = account.getProfile();
                    if (profile3 != null) {
                        profile3.setNickname(gigyaUser2.getNickName());
                    }
                    Triple<Integer, Integer, Integer> birthDate = GigyaManager.INSTANCE.getBirthDate(gigyaUser2.getBirthDay());
                    if (birthDate != null) {
                        Profile profile4 = account.getProfile();
                        if (profile4 != null) {
                            profile4.setBirthDay(birthDate.getFirst());
                        }
                        Profile profile5 = account.getProfile();
                        if (profile5 != null) {
                            profile5.setBirthMonth(birthDate.getSecond());
                        }
                        Profile profile6 = account.getProfile();
                        if (profile6 != null) {
                            profile6.setBirthYear(birthDate.getThird());
                        }
                    }
                    Profile profile7 = account.getProfile();
                    if (profile7 != null) {
                        profile7.setCountry(gigyaUser2.getCountryCode());
                    }
                    Profile profile8 = account.getProfile();
                    if (profile8 != null) {
                        profile8.setZip(gigyaUser2.getZipCode());
                    }
                    Profile profile9 = account.getProfile();
                    if (profile9 != null) {
                        Phone phone = new Phone();
                        phone.setNumber(gigyaUser2.getPhoneNumber());
                        phone.setType("mobile");
                        profile9.setPhones(CollectionsKt.listOf(phone));
                    }
                    AccountExtraData data = account.getData();
                    if (data != null) {
                        data.setPrivacyA(gigyaUser2.getPrivacyPolicyChecked());
                    }
                }
                Gigya gigya2 = GigyaManager.mGigya;
                if (gigya2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mGigya");
                    gigya2 = null;
                }
                final OnUserAccountUpdateResult onUserAccountUpdateResult = listener;
                gigya2.setAccount(account, new GigyaCallback<PiaggioGigyaAccount>() { // from class: com.piaggio.bike.data.authentication.GigyaManager$updateProfileInfo$1$onSuccess$2
                    @Override // com.gigya.android.sdk.GigyaCallback
                    public void onSuccess(GigyaManager.PiaggioGigyaAccount account2) {
                        GigyaManager gigyaManager2 = GigyaManager.INSTANCE;
                        GigyaManager.accountData = account2;
                        onUserAccountUpdateResult.onSuccess();
                    }

                    @Override // com.gigya.android.sdk.GigyaCallback
                    public void onError(GigyaError error) {
                        onUserAccountUpdateResult.onError();
                    }
                });
            }

            @Override // com.gigya.android.sdk.GigyaCallback
            public void onError(GigyaError error) {
                listener.onError();
            }
        });
    }

    public final void logout() {
        Timber.INSTANCE.d(PluginAuthEventDef.LOGOUT, new Object[0]);
        Gigya<PiaggioGigyaAccount> gigya = mGigya;
        if (gigya == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mGigya");
            gigya = null;
        }
        gigya.logout(new GigyaCallback<GigyaApiResponse>() { // from class: com.piaggio.bike.data.authentication.GigyaManager.logout.1
            @Override // com.gigya.android.sdk.GigyaCallback
            public void onSuccess(GigyaApiResponse p0) {
                Timber.INSTANCE.d("... logout success!", new Object[0]);
            }

            @Override // com.gigya.android.sdk.GigyaCallback
            public void onError(GigyaError error) {
                Timber.INSTANCE.w("... logout error -> " + (error != null ? Integer.valueOf(error.getErrorCode()) : null) + " - " + (error != null ? error.getLocalizedMessage() : null), new Object[0]);
            }
        });
    }

    public final void doSocialLogin(final OnSocialLoginResult listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Timber.INSTANCE.d("doSocialLogin", new Object[0]);
        Gigya<PiaggioGigyaAccount> gigya = mGigya;
        if (gigya == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mGigya");
            gigya = null;
        }
        gigya.login("facebook", new LinkedHashMap(), new GigyaLoginCallback<PiaggioGigyaAccount>() { // from class: com.piaggio.bike.data.authentication.GigyaManager.doSocialLogin.1
            @Override // com.gigya.android.sdk.GigyaCallback
            public void onSuccess(PiaggioGigyaAccount account) {
                Timber.INSTANCE.d("... doSocialLogin success!", new Object[0]);
                listener.onSuccess(account);
            }

            @Override // com.gigya.android.sdk.GigyaCallback
            public void onError(GigyaError error) {
                Timber.INSTANCE.w("... doSocialLogin error -> " + (error != null ? Integer.valueOf(error.getErrorCode()) : null) + " - " + (error != null ? error.getLocalizedMessage() : null), new Object[0]);
                listener.onError(error);
            }

            @Override // com.gigya.android.sdk.GigyaCallback
            public void onOperationCanceled() {
                Timber.INSTANCE.w("... doSocialLogin onOperationCanceled!", new Object[0]);
                listener.onCancel();
            }

            @Override // com.gigya.android.sdk.GigyaLoginCallback
            public void onPendingRegistration(GigyaApiResponse response, IPendingRegistrationResolver resolver) {
                Intrinsics.checkNotNullParameter(response, "response");
                Intrinsics.checkNotNullParameter(resolver, "resolver");
                Timber.INSTANCE.w("... doSocialLogin onPendingRegistration!", new Object[0]);
                GigyaManager gigyaManager = GigyaManager.INSTANCE;
                GigyaManager.pendingRegistrationResolver = resolver;
                Object objFromJson = response.getGson().fromJson(String.valueOf(response.asMap().get("accountInfo")), new TypeToken<Profile>() { // from class: com.piaggio.bike.data.authentication.GigyaManager$doSocialLogin$1$onPendingRegistration$profile$1
                }.getType());
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                listener.onPendingRegistration(resolver, (Profile) objFromJson);
            }

            @Override // com.gigya.android.sdk.GigyaLoginCallback
            public void onPendingVerification(GigyaApiResponse response, String regToken) {
                Intrinsics.checkNotNullParameter(response, "response");
                Timber.INSTANCE.w("... doSocialLogin onPendingVerification!", new Object[0]);
                listener.onPendingVerification();
            }

            @Override // com.gigya.android.sdk.GigyaLoginCallback
            public void onConflictingAccounts(GigyaApiResponse response, ILinkAccountsResolver resolver) {
                Intrinsics.checkNotNullParameter(response, "response");
                Intrinsics.checkNotNullParameter(resolver, "resolver");
                Timber.INSTANCE.w("... doSocialLogin onConflictingAccounts!", new Object[0]);
                listener.onConflictingAccounts(resolver.getConflictingAccounts().getLoginID(), resolver);
            }

            @Override // com.gigya.android.sdk.GigyaLoginCallback
            public void onPendingTwoFactorRegistration(GigyaApiResponse response, List<TFAProviderModel> inactiveProviders, TFAResolverFactory resolverFactory) {
                Intrinsics.checkNotNullParameter(response, "response");
                Intrinsics.checkNotNullParameter(inactiveProviders, "inactiveProviders");
                Intrinsics.checkNotNullParameter(resolverFactory, "resolverFactory");
                Timber.INSTANCE.w("... doSocialLogin onPendingTwoFactorRegistration!", new Object[0]);
                listener.onError(null);
            }

            @Override // com.gigya.android.sdk.GigyaLoginCallback
            public void onPendingTwoFactorVerification(GigyaApiResponse response, List<TFAProviderModel> activeProviders, TFAResolverFactory resolverFactory) {
                Intrinsics.checkNotNullParameter(response, "response");
                Intrinsics.checkNotNullParameter(activeProviders, "activeProviders");
                Intrinsics.checkNotNullParameter(resolverFactory, "resolverFactory");
                Timber.INSTANCE.w("... doSocialLogin onPendingTwoFactorVerification!", new Object[0]);
                listener.onError(null);
            }
        });
    }

    public final void finalizeSocialLogin(GigyaUser gigyaUser, IPendingRegistrationResolver pendingRegistrationResolver2) {
        Intrinsics.checkNotNullParameter(gigyaUser, "gigyaUser");
        Intrinsics.checkNotNullParameter(pendingRegistrationResolver2, "pendingRegistrationResolver");
        Timber.INSTANCE.d("finalizeSocialLogin", new Object[0]);
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("profile", new Gson().toJson(MapsKt.mapOf(TuplesKt.to(KEY_EMAIL, gigyaUser.getEmail()), TuplesKt.to(KEY_COUNTRY, gigyaUser.getCountryCode()), TuplesKt.to(KEY_NICKNAME, ""), TuplesKt.to(KEY_ZIP_CODE, gigyaUser.getZipCode()), TuplesKt.to(KEY_ARRAY_PHONES, MapsKt.mapOf(TuplesKt.to("type", "mobile"), TuplesKt.to("number", gigyaUser.getPhoneNumber()))), TuplesKt.to(KEY_LOCALE, Locale.getDefault().getCountry()))));
        Gson gson = new Gson();
        Pair[] pairArr2 = new Pair[4];
        String str = brand;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException(KEY_BRAND);
            str = null;
        }
        pairArr2[0] = TuplesKt.to(KEY_BRAND, str);
        pairArr2[1] = TuplesKt.to(KEY_PRIVACY_A, Boolean.valueOf(gigyaUser.getPrivacyPolicyChecked()));
        pairArr2[2] = TuplesKt.to(KEY_PRIVACY_B, Boolean.valueOf(gigyaUser.getMarketingConsentsChecked()));
        pairArr2[3] = TuplesKt.to(KEY_PRIVACY_PROFILING, Boolean.valueOf(gigyaUser.getProfilingConsentsChecked()));
        pairArr[1] = TuplesKt.to("data", gson.toJson(MapsKt.mapOf(pairArr2)));
        pairArr[2] = TuplesKt.to(KEY_FINALIZE_REGISTRATION, "true");
        String str2 = KEY_LANGUAGE;
        String language = Locale.getDefault().getLanguage();
        Intrinsics.checkNotNullExpressionValue(language, "getLanguage(...)");
        String upperCase = language.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        pairArr[3] = TuplesKt.to(str2, upperCase);
        pendingRegistrationResolver2.setAccount(MapsKt.mutableMapOf(pairArr));
    }

    public final void linkSocialAccount(String existingLoginID, String password, ILinkAccountsResolver resolver, OnLinkSocialAccountResult listener) {
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Timber.INSTANCE.d("linkSocialAccount", new Object[0]);
        String str = existingLoginID;
        if (str == null || str.length() == 0) {
            Timber.INSTANCE.d("... linkSocialAccount: ExistingLoginId not found", new Object[0]);
            listener.onError(null);
        } else {
            resolver.linkToSite(existingLoginID, password);
        }
    }

    public final void recoverPassword(String email, final OnResetPasswordResult listener) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Gigya<PiaggioGigyaAccount> gigya = mGigya;
        if (gigya == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mGigya");
            gigya = null;
        }
        gigya.forgotPassword(email, new GigyaCallback<GigyaApiResponse>() { // from class: com.piaggio.bike.data.authentication.GigyaManager.recoverPassword.1
            @Override // com.gigya.android.sdk.GigyaCallback
            public void onSuccess(GigyaApiResponse p0) {
                listener.onSuccess();
            }

            @Override // com.gigya.android.sdk.GigyaCallback
            public void onError(GigyaError p0) {
                listener.onError();
            }
        });
    }

    public final Long getBirthDate(Integer day, Integer month, Integer year) {
        if (day == null || month == null || year == null) {
            return null;
        }
        return Long.valueOf(new SimpleDateFormat("dd-MM-yyyy").parse(day + "-" + month + "-" + year).getTime());
    }

    public final Triple<Integer, Integer, Integer> getBirthDate(Long birthDataMillis) {
        if (birthDataMillis == null) {
            return null;
        }
        birthDataMillis.longValue();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(birthDataMillis.longValue());
        return new Triple<>(Integer.valueOf(calendar.get(5)), Integer.valueOf(calendar.get(2) + 1), Integer.valueOf(calendar.get(1)));
    }
}
