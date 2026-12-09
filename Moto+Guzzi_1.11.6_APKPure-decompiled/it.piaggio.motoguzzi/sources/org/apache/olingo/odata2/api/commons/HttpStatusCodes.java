package org.apache.olingo.odata2.api.commons;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.facebook.internal.FacebookRequestErrorClassification;
import com.hella.pmp3lib.BLE;

/* JADX INFO: loaded from: classes5.dex */
public enum HttpStatusCodes {
    OK(200, "OK"),
    CREATED(201, "Created"),
    ACCEPTED(BLE.Interfaces.BLEOperationCallback.EVENT_ID_RUNTIME_DATA, "Accepted"),
    NO_CONTENT(204, "No Content"),
    RESET_CONTENT(BLE.Interfaces.BLEOperationCallback.EVENT_ID_VARIANT_ID, "Reset Content"),
    PARTIAL_CONTENT(BLE.Interfaces.BLEOperationCallback.EVENT_ID_SEAT_OPEN, "Partial Content"),
    MOVED_PERMANENTLY(301, "Moved Permanently"),
    FOUND(302, "Found"),
    SEE_OTHER(303, "See Other"),
    NOT_MODIFIED(304, "Not Modified"),
    USE_PROXY(305, "Use Proxy"),
    TEMPORARY_REDIRECT(307, "Temporary Redirect"),
    BAD_REQUEST(400, "Bad Request"),
    UNAUTHORIZED(TypedValues.CycleType.TYPE_CURVE_FIT, "Unauthorized"),
    PAYMENT_REQUIRED(TypedValues.CycleType.TYPE_VISIBILITY, "Payment Required"),
    FORBIDDEN(TypedValues.CycleType.TYPE_ALPHA, "Forbidden"),
    NOT_FOUND(404, "Not Found"),
    METHOD_NOT_ALLOWED(405, "Method Not Allowed"),
    NOT_ACCEPTABLE(406, "Not Acceptable"),
    PROXY_AUTHENTICATION_REQUIRED(407, "Proxy Authentication Required"),
    REQUEST_TIMEOUT(408, "Request Timeout"),
    CONFLICT(409, "Conflict"),
    GONE(410, "Gone"),
    LENGTH_REQUIRED(411, "Length Required"),
    PRECONDITION_FAILED(FacebookRequestErrorClassification.EC_APP_NOT_INSTALLED, "Precondition Failed"),
    REQUEST_ENTITY_TOO_LARGE(413, "Request Entity Too Large"),
    REQUEST_URI_TOO_LONG(414, "Request-URI Too Long"),
    UNSUPPORTED_MEDIA_TYPE(415, "Unsupported Media Type"),
    REQUESTED_RANGE_NOT_SATISFIABLE(TypedValues.CycleType.TYPE_PATH_ROTATE, "Requested Range Not Satisfiable"),
    EXPECTATION_FAILED(417, "Expectation Failed"),
    PRECONDITION_REQUIRED(428, "Precondition Required"),
    INTERNAL_SERVER_ERROR(500, "Internal Server Error"),
    NOT_IMPLEMENTED(TypedValues.PositionType.TYPE_TRANSITION_EASING, "Not Implemented"),
    BAD_GATEWAY(TypedValues.PositionType.TYPE_DRAWPATH, "Bad Gateway"),
    SERVICE_UNAVAILABLE(TypedValues.PositionType.TYPE_PERCENT_WIDTH, "Service Unavailable"),
    GATEWAY_TIMEOUT(TypedValues.PositionType.TYPE_PERCENT_HEIGHT, "Gateway Timeout"),
    HTTP_VERSION_NOT_SUPPORTED(TypedValues.PositionType.TYPE_SIZE_PERCENT, "HTTP Version Not Supported");

    private final int code;
    private final String info;

    HttpStatusCodes(int i, String str) {
        this.code = i;
        this.info = str;
    }

    public static HttpStatusCodes fromStatusCode(int i) {
        for (HttpStatusCodes httpStatusCodes : values()) {
            if (httpStatusCodes.code == i) {
                return httpStatusCodes;
            }
        }
        return null;
    }

    public int getStatusCode() {
        return this.code;
    }

    public String getInfo() {
        return toString();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.info;
    }
}
