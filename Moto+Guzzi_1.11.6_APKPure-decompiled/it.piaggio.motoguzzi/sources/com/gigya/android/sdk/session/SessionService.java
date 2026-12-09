package com.gigya.android.sdk.session;

import android.content.Context;
import android.content.Intent;
import android.os.CountDownTimer;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.CookieManager;
import androidx.collection.ArrayMap;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.gigya.android.sdk.Config;
import com.gigya.android.sdk.GigyaDefinitions;
import com.gigya.android.sdk.GigyaInterceptor;
import com.gigya.android.sdk.GigyaLogger;
import com.gigya.android.sdk.encryption.EncryptionException;
import com.gigya.android.sdk.encryption.SessionKeyV2;
import com.gigya.android.sdk.persistence.IPersistenceService;
import com.gigya.android.sdk.persistence.PersistenceService;
import com.gigya.android.sdk.utils.CipherUtils;
import com.gigya.android.sdk.utils.ObjectUtils;
import com.google.gson.Gson;
import java.security.Key;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class SessionService implements ISessionService {
    private static final String LOG_TAG = "SessionService";
    private final Config _config;
    private final Context _context;
    private final SessionStateHandler _observable;
    private final IPersistenceService _psService;
    private SessionInfo _sessionInfo;
    private CountDownTimer _sessionLifeCountdownTimer;
    private boolean clearCookies = true;
    private final ArrayMap<String, GigyaInterceptor> _sessionInterceptors = new ArrayMap<>();

    @Override // com.gigya.android.sdk.session.ISessionService
    public void setClearCookies(boolean z) {
        this.clearCookies = z;
    }

    public SessionService(Context context, Config config, IPersistenceService iPersistenceService, SessionStateHandler sessionStateHandler) {
        this._context = context;
        this._psService = iPersistenceService;
        this._config = config;
        this._observable = sessionStateHandler;
    }

    private SecretKey getKey() {
        return new SessionKeyV2().getKey();
    }

    @Override // com.gigya.android.sdk.session.ISessionService
    public String encryptSession(String str, Key key) throws EncryptionException {
        try {
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(1, key);
            this._psService.add(PersistenceService.PREFS_KEY_IV_SPEC_SESSION, Base64.encodeToString(cipher.getIV(), 0));
            return CipherUtils.bytesToString(cipher.doFinal(str.getBytes()));
        } catch (Exception e) {
            e.printStackTrace();
            throw new EncryptionException("encryptSession: exception" + e.getMessage(), e.getCause());
        }
    }

    @Override // com.gigya.android.sdk.session.ISessionService
    public String decryptSession(String str, Key key) throws EncryptionException {
        try {
            String string = this._psService.getString(PersistenceService.PREFS_KEY_IV_SPEC_SESSION, null);
            if (string == null) {
                GigyaLogger.error(LOG_TAG, "Session not migrated. Cannot be restored");
                return null;
            }
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(2, key, new GCMParameterSpec(128, Base64.decode(string, 0)));
            return new String(cipher.doFinal(CipherUtils.stringToBytes(str)));
        } catch (Exception e) {
            e.printStackTrace();
            throw new EncryptionException("decryptSession: exception" + e.getMessage(), e.getCause());
        }
    }

    @Override // com.gigya.android.sdk.session.ISessionService
    public void save(SessionInfo sessionInfo) {
        if (this._psService.getSessionEncryptionType().equals(GigyaDefinitions.SessionEncryption.DEFAULT)) {
            try {
                Long lValueOf = null;
                JSONObject jSONObjectPut = new JSONObject().put("sessionToken", sessionInfo == null ? null : sessionInfo.getSessionToken()).put("sessionSecret", sessionInfo == null ? null : sessionInfo.getSessionSecret());
                if (sessionInfo != null) {
                    lValueOf = Long.valueOf(sessionInfo.getExpirationTime());
                }
                this._psService.setSession(encryptSession(jSONObjectPut.put(SDKConstants.PARAM_EXPIRATION_TIME, lValueOf).toString(), getKey()));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.gigya.android.sdk.session.ISessionService
    public void load() {
        if (this._psService.isSessionAvailable()) {
            String session = this._psService.getSession();
            if (TextUtils.isEmpty(session)) {
                return;
            }
            if (ObjectUtils.safeEquals(this._psService.getSessionEncryptionType(), GigyaDefinitions.SessionEncryption.FINGERPRINT)) {
                GigyaLogger.debug(LOG_TAG, "Fingerprint session available. Load stops until unlocked");
            }
            try {
                String strDecryptSession = decryptSession(session, getKey());
                SessionInfo sessionInfo = (SessionInfo) new Gson().fromJson(strDecryptSession, SessionInfo.class);
                migrateEncryptedDynamicConfig(strDecryptSession, sessionInfo);
                save(sessionInfo);
                this._sessionInfo = sessionInfo;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private void migrateEncryptedDynamicConfig(String str, SessionInfo sessionInfo) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("gmid") && jSONObject.has("ucid")) {
                String strOptString = jSONObject.optString("gmid");
                if (!TextUtils.isEmpty(strOptString)) {
                    this._psService.setGmid(strOptString);
                    this._config.setGmid(strOptString);
                }
                String strOptString2 = jSONObject.optString("ucid");
                if (!TextUtils.isEmpty(strOptString2)) {
                    this._psService.setUcid(strOptString2);
                    this._config.setUcid(strOptString2);
                }
                save(sessionInfo);
            }
        } catch (JSONException e) {
            e.printStackTrace();
            GigyaLogger.error(LOG_TAG, "migrateEncryptedDynamicConfig failed");
        }
    }

    @Override // com.gigya.android.sdk.session.ISessionService
    public SessionInfo getSession() {
        return this._sessionInfo;
    }

    @Override // com.gigya.android.sdk.session.ISessionService
    public void setSession(SessionInfo sessionInfo) {
        GigyaLogger.debug(LOG_TAG, "setSession: ");
        this._sessionInfo = sessionInfo;
        save(sessionInfo);
        applyInterceptions();
        if (this._sessionInfo.getExpirationTime() > 0) {
            this._psService.setSessionExpiration(System.currentTimeMillis() + TimeUnit.SECONDS.toMillis(this._sessionInfo.getExpirationTime()));
            startSessionCountdownTimerIfNeeded();
        }
    }

    @Override // com.gigya.android.sdk.session.ISessionService
    public boolean isValid() {
        SessionInfo sessionInfo = this._sessionInfo;
        boolean z = sessionInfo != null && sessionInfo.isValid();
        long sessionExpiration = this._psService.getSessionExpiration();
        if (!z || sessionExpiration <= 0) {
            return z;
        }
        return System.currentTimeMillis() < sessionExpiration;
    }

    @Override // com.gigya.android.sdk.session.ISessionService
    public void clear(boolean z) {
        GigyaLogger.debug(LOG_TAG, "clear: ");
        this._sessionInfo = null;
        if (z) {
            this._psService.removeSession();
            this._psService.setSessionEncryptionType(GigyaDefinitions.SessionEncryption.DEFAULT);
        }
    }

    @Override // com.gigya.android.sdk.session.ISessionService
    public void clearCookiesOnLogout() {
        if (this.clearCookies) {
            CookieManager cookieManager = CookieManager.getInstance();
            cookieManager.removeAllCookies(null);
            cookieManager.flush();
        }
    }

    @Override // com.gigya.android.sdk.session.ISessionService
    public void registerExpirationObserver(SessionStateObserver sessionStateObserver) {
        this._observable.registerExpirationObserver(sessionStateObserver);
    }

    @Override // com.gigya.android.sdk.session.ISessionService
    public void removeExpirationObserver(SessionStateObserver sessionStateObserver) {
        this._observable.removeExpirationObserver(sessionStateObserver);
    }

    private void applyInterceptions() {
        if (this._sessionInterceptors.isEmpty()) {
            return;
        }
        Iterator<Map.Entry<String, GigyaInterceptor>> it2 = this._sessionInterceptors.entrySet().iterator();
        while (it2.hasNext()) {
            GigyaInterceptor value = it2.next().getValue();
            GigyaLogger.debug(LOG_TAG, "Apply interception for: " + value.getName());
            value.intercept();
        }
    }

    @Override // com.gigya.android.sdk.session.ISessionService
    public void cancelSessionCountdownTimer() {
        CountDownTimer countDownTimer = this._sessionLifeCountdownTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this._sessionLifeCountdownTimer = null;
        }
    }

    @Override // com.gigya.android.sdk.session.ISessionService
    public void addInterceptor(GigyaInterceptor gigyaInterceptor) {
        this._sessionInterceptors.put(gigyaInterceptor.getName(), gigyaInterceptor);
    }

    @Override // com.gigya.android.sdk.session.ISessionService
    public void refreshSessionExpiration() {
        GigyaLogger.debug(LOG_TAG, "refreshSessionExpiration: ");
        long sessionExpiration = this._psService.getSessionExpiration();
        if (sessionExpiration <= 0 || sessionExpiration >= System.currentTimeMillis()) {
            if (sessionExpiration > 0) {
                startSessionCountdownTimerIfNeeded();
            }
        } else {
            this._psService.setSessionExpiration(0L);
            GigyaLogger.debug(LOG_TAG, "refreshSessionExpiration: Session expired. Clearing session");
            clear(true);
        }
    }

    @Override // com.gigya.android.sdk.session.ISessionService
    public void startSessionCountdownTimerIfNeeded() {
        GigyaLogger.debug(LOG_TAG, "startSessionCountdownTimerIfNeeded: ");
        long jCurrentTimeMillis = System.currentTimeMillis();
        long sessionExpiration = this._psService.getSessionExpiration();
        long j = sessionExpiration - jCurrentTimeMillis;
        SessionInfo sessionInfo = this._sessionInfo;
        if (sessionInfo != null && sessionInfo.isValid() && sessionExpiration > 0) {
            startSessionCountdown(j);
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [com.gigya.android.sdk.session.SessionService$1] */
    private void startSessionCountdown(long j) {
        GigyaLogger.debug(LOG_TAG, "startSessionCountdown: Session is set to expire in: " + TimeUnit.MILLISECONDS.toSeconds(j) + " seconds");
        cancelSessionCountdownTimer();
        this._sessionLifeCountdownTimer = new CountDownTimer(j, TimeUnit.SECONDS.toMillis(1L)) { // from class: com.gigya.android.sdk.session.SessionService.1
            @Override // android.os.CountDownTimer
            public void onTick(long j2) {
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                SessionService.this._psService.setSessionExpiration(0L);
                if (SessionService.this._sessionInfo == null || SessionService.this._sessionInfo.isValid()) {
                    GigyaLogger.debug(SessionService.LOG_TAG, "startSessionCountdown: Session expiration countdown done! Session is invalid");
                    SessionService.this.clear(true);
                    LocalBroadcastManager.getInstance(SessionService.this._context).sendBroadcast(new Intent(GigyaDefinitions.Broadcasts.INTENT_ACTION_SESSION_EXPIRED));
                    SessionService.this._observable.notifySessionExpired();
                }
            }
        }.start();
    }
}
