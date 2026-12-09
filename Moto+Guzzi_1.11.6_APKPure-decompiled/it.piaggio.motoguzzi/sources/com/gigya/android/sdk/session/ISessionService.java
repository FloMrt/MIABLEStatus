package com.gigya.android.sdk.session;

import com.gigya.android.sdk.GigyaInterceptor;
import java.security.Key;

/* JADX INFO: loaded from: classes3.dex */
public interface ISessionService {
    void addInterceptor(GigyaInterceptor gigyaInterceptor);

    void cancelSessionCountdownTimer();

    void clear(boolean z);

    void clearCookiesOnLogout();

    String decryptSession(String str, Key key);

    String encryptSession(String str, Key key);

    SessionInfo getSession();

    boolean isValid();

    void load();

    void refreshSessionExpiration();

    void registerExpirationObserver(SessionStateObserver sessionStateObserver);

    void removeExpirationObserver(SessionStateObserver sessionStateObserver);

    void save(SessionInfo sessionInfo);

    void setClearCookies(boolean z);

    void setSession(SessionInfo sessionInfo);

    void startSessionCountdownTimerIfNeeded();
}
