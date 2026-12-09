package com.gigya.android.sdk.account.models;

import com.gigya.android.sdk.network.GigyaResponseModel;
import com.gigya.android.sdk.session.SessionInfo;

/* JADX INFO: loaded from: classes3.dex */
public class GigyaAccount extends GigyaResponseModel {
    private String UID;
    private String UIDSignature;
    private Integer apiVersion;
    private String created;
    private Long createdTimestamp;
    private Emails emails;
    private boolean isActive;
    private boolean isRegistered;
    private boolean isVerified;
    private String lastLogin;
    private Long lastLoginTimestamp;
    private String lastUpdated;
    private Long lastUpdatedTimestamp;
    private String loginProvider;
    private String oldestDataUpdated;
    private Long oldestDataUpdatedTimestamp;
    private Profile profile;
    private String registered;
    private Long registeredTimestamp;
    private SessionInfo sessionInfo;
    private Long signatureTimestamp;
    private String socialProviders;
    private String verified;
    private Long verifiedTimestamp;

    public String getUID() {
        return this.UID;
    }

    public void setUID(String str) {
        this.UID = str;
    }

    public String getUIDSignature() {
        return this.UIDSignature;
    }

    public void setUIDSignature(String str) {
        this.UIDSignature = str;
    }

    public Integer getApiVersion() {
        return this.apiVersion;
    }

    public void setApiVersion(Integer num) {
        this.apiVersion = num;
    }

    public String getCreated() {
        return this.created;
    }

    public void setCreated(String str) {
        this.created = str;
    }

    public Long getCreatedTimestamp() {
        return this.createdTimestamp;
    }

    public void setCreatedTimestamp(Long l) {
        this.createdTimestamp = l;
    }

    public Emails getEmails() {
        return this.emails;
    }

    public void setEmails(Emails emails) {
        this.emails = emails;
    }

    public boolean isActive() {
        return this.isActive;
    }

    public void setActive(boolean z) {
        this.isActive = z;
    }

    public boolean isRegistered() {
        return this.isRegistered;
    }

    public void setRegistered(boolean z) {
        this.isRegistered = z;
    }

    public boolean isVerified() {
        return this.isVerified;
    }

    public void setVerified(boolean z) {
        this.isVerified = z;
    }

    public String getLastLogin() {
        return this.lastLogin;
    }

    public void setLastLogin(String str) {
        this.lastLogin = str;
    }

    public Long getLastLoginTimestamp() {
        return this.lastLoginTimestamp;
    }

    public void setLastLoginTimestamp(Long l) {
        this.lastLoginTimestamp = l;
    }

    public String getLastUpdated() {
        return this.lastUpdated;
    }

    public void setLastUpdated(String str) {
        this.lastUpdated = str;
    }

    public Long getLastUpdatedTimestamp() {
        return this.lastUpdatedTimestamp;
    }

    public void setLastUpdatedTimestamp(Long l) {
        this.lastUpdatedTimestamp = l;
    }

    public String getLoginProvider() {
        return this.loginProvider;
    }

    public void setLoginProvider(String str) {
        this.loginProvider = str;
    }

    public String getOldestDataUpdated() {
        return this.oldestDataUpdated;
    }

    public void setOldestDataUpdated(String str) {
        this.oldestDataUpdated = str;
    }

    public Long getOldestDataUpdatedTimestamp() {
        return this.oldestDataUpdatedTimestamp;
    }

    public void setOldestDataUpdatedTimestamp(Long l) {
        this.oldestDataUpdatedTimestamp = l;
    }

    public Profile getProfile() {
        return this.profile;
    }

    public void setProfile(Profile profile) {
        this.profile = profile;
    }

    public String getRegistered() {
        return this.registered;
    }

    public void setRegistered(String str) {
        this.registered = str;
    }

    public Long getRegisteredTimestamp() {
        return this.registeredTimestamp;
    }

    public void setRegisteredTimestamp(Long l) {
        this.registeredTimestamp = l;
    }

    public SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    public void setSessionInfo(SessionInfo sessionInfo) {
        this.sessionInfo = sessionInfo;
    }

    public Long getSignatureTimestamp() {
        return this.signatureTimestamp;
    }

    public void setSignatureTimestamp(Long l) {
        this.signatureTimestamp = l;
    }

    public String getSocialProviders() {
        return this.socialProviders;
    }

    public void setSocialProviders(String str) {
        this.socialProviders = str;
    }

    public String getVerified() {
        return this.verified;
    }

    public void setVerified(String str) {
        this.verified = str;
    }

    public Long getVerifiedTimestamp() {
        return this.verifiedTimestamp;
    }

    public void setVerifiedTimestamp(Long l) {
        this.verifiedTimestamp = l;
    }
}
