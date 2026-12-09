package org.apache.olingo.odata2.api.exception;

import java.util.Locale;
import org.apache.olingo.odata2.api.commons.HttpStatusCodes;

/* JADX INFO: loaded from: classes5.dex */
public class ODataRuntimeApplicationException extends RuntimeException {
    private static final long serialVersionUID = -7869148184447528782L;
    private String errorCode;
    private HttpStatusCodes httpStatus;
    private final Locale locale;

    public ODataRuntimeApplicationException(String str, Locale locale) {
        super(str);
        this.httpStatus = HttpStatusCodes.INTERNAL_SERVER_ERROR;
        this.locale = locale;
    }

    public ODataRuntimeApplicationException(String str, Locale locale, HttpStatusCodes httpStatusCodes) {
        this(str, locale);
        this.httpStatus = httpStatusCodes;
    }

    public ODataRuntimeApplicationException(String str, Locale locale, HttpStatusCodes httpStatusCodes, String str2) {
        this(str, locale, httpStatusCodes);
        this.errorCode = str2;
    }

    public ODataRuntimeApplicationException(String str, Locale locale, HttpStatusCodes httpStatusCodes, String str2, Throwable th) {
        super(str, th);
        HttpStatusCodes httpStatusCodes2 = HttpStatusCodes.INTERNAL_SERVER_ERROR;
        this.errorCode = str2;
        this.httpStatus = httpStatusCodes;
        this.locale = locale;
    }

    public ODataRuntimeApplicationException(String str, Locale locale, Throwable th) {
        super(str, th);
        this.httpStatus = HttpStatusCodes.INTERNAL_SERVER_ERROR;
        this.locale = locale;
    }

    public ODataRuntimeApplicationException(String str, Locale locale, HttpStatusCodes httpStatusCodes, Throwable th) {
        this(str, locale, th);
        this.httpStatus = httpStatusCodes;
    }

    public ODataRuntimeApplicationException(String str, Locale locale, String str2, Throwable th) {
        this(str, locale, th);
        this.errorCode = str2;
    }

    public Locale getLocale() {
        return this.locale;
    }

    public HttpStatusCodes getHttpStatus() {
        return this.httpStatus;
    }

    public String getCode() {
        return this.errorCode;
    }
}
