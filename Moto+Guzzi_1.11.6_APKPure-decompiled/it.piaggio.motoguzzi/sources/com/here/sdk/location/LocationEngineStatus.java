package com.here.sdk.location;

/* JADX INFO: loaded from: classes4.dex */
public enum LocationEngineStatus {
    ENGINE_STARTED(0),
    ALREADY_STARTED(1),
    ENGINE_STOPPED(2),
    START_FAILED(3),
    USER_CONSENT_NOT_HANDLED(4),
    MISSING_PERMISSIONS(5),
    AUTHENTICATION_FAILED(6),
    NOT_SUPPORTED(7),
    NOT_ALLOWED(8),
    NOT_READY(9),
    LOCATION_SERVICES_DISABLED(10),
    PRIVACY_NOTICE_UNCONFIRMED(11),
    OK(12);

    public final int value;

    LocationEngineStatus(int i) {
        this.value = i;
    }
}
