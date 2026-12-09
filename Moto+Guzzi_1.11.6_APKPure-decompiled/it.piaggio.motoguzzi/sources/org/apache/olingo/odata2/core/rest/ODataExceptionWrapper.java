package org.apache.olingo.odata2.core.rest;

import java.net.URI;
import java.text.ParseException;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.ws.rs.WebApplicationException;
import javax.ws.rs.core.HttpHeaders;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.MultivaluedMap;
import javax.ws.rs.core.UriInfo;
import org.apache.olingo.odata2.api.batch.BatchException;
import org.apache.olingo.odata2.api.commons.HttpStatusCodes;
import org.apache.olingo.odata2.api.ep.EntityProvider;
import org.apache.olingo.odata2.api.ep.EntityProviderException;
import org.apache.olingo.odata2.api.exception.MessageReference;
import org.apache.olingo.odata2.api.exception.ODataApplicationException;
import org.apache.olingo.odata2.api.exception.ODataException;
import org.apache.olingo.odata2.api.exception.ODataHttpException;
import org.apache.olingo.odata2.api.exception.ODataMessageException;
import org.apache.olingo.odata2.api.exception.ODataRuntimeApplicationException;
import org.apache.olingo.odata2.api.processor.ODataContext;
import org.apache.olingo.odata2.api.processor.ODataErrorCallback;
import org.apache.olingo.odata2.api.processor.ODataErrorContext;
import org.apache.olingo.odata2.api.processor.ODataResponse;
import org.apache.olingo.odata2.core.commons.ContentType;
import org.apache.olingo.odata2.core.ep.EntityProviderProducerException;
import org.apache.olingo.odata2.core.ep.ProviderFacadeImpl;
import org.apache.olingo.odata2.core.exception.MessageService;
import org.apache.olingo.odata2.core.exception.ODataRuntimeException;

/* JADX INFO: loaded from: classes5.dex */
public class ODataExceptionWrapper {
    private static final Locale DEFAULT_RESPONSE_LOCALE = Locale.ENGLISH;
    private static final String DOLLAR_FORMAT = "$format";
    private static final String DOLLAR_FORMAT_JSON = "json";
    private final ODataErrorCallback callback;
    private String contentType;
    private final ODataErrorContext errorContext;
    private final Map<String, List<String>> httpRequestHeaders;
    private final Locale messageLocale;
    private URI requestUri;

    public ODataExceptionWrapper(ODataContext oDataContext, Map<String, String> map, List<String> list) {
        ODataErrorContext oDataErrorContext = new ODataErrorContext();
        this.errorContext = oDataErrorContext;
        this.contentType = getContentType(map, list).toContentTypeString();
        this.messageLocale = MessageService.getSupportedLocale(getLanguages(oDataContext), DEFAULT_RESPONSE_LOCALE);
        this.httpRequestHeaders = oDataContext.getRequestHeaders();
        try {
            this.requestUri = oDataContext.getPathInfo().getRequestUri();
            oDataErrorContext.setPathInfo(oDataContext.getPathInfo());
            this.callback = getErrorHandlerCallbackFromContext(oDataContext);
        } catch (Exception e) {
            throw new ODataRuntimeException("Exception occurred", e);
        }
    }

    public ODataExceptionWrapper(UriInfo uriInfo, HttpHeaders httpHeaders, ODataErrorCallback oDataErrorCallback) {
        this.errorContext = new ODataErrorContext();
        try {
            this.contentType = getContentType(uriInfo, httpHeaders).toContentTypeString();
            this.requestUri = uriInfo != null ? uriInfo.getRequestUri() : null;
        } catch (IllegalArgumentException unused) {
            this.contentType = null;
            this.requestUri = null;
        }
        this.messageLocale = MessageService.getSupportedLocale(getLanguages(httpHeaders), DEFAULT_RESPONSE_LOCALE);
        this.httpRequestHeaders = httpHeaders.getRequestHeaders();
        this.callback = oDataErrorCallback;
    }

    public ODataResponse wrapInExceptionResponse(Exception exc) {
        ODataResponse oDataResponseWriteErrorDocument;
        try {
            Exception excExtractException = extractException(exc);
            fillErrorContext(excExtractException);
            if (excExtractException instanceof ODataApplicationException) {
                enhanceContextWithApplicationException((ODataApplicationException) excExtractException);
            } else if (excExtractException instanceof ODataRuntimeApplicationException) {
                enhanceContextWithRuntimeApplicationException((ODataRuntimeApplicationException) excExtractException);
            } else if (excExtractException instanceof ODataMessageException) {
                enhanceContextWithMessageException((ODataMessageException) excExtractException);
            }
            ODataErrorCallback oDataErrorCallback = this.callback;
            if (oDataErrorCallback != null) {
                oDataResponseWriteErrorDocument = handleErrorCallback(oDataErrorCallback);
            } else {
                oDataResponseWriteErrorDocument = EntityProvider.writeErrorDocument(this.errorContext);
            }
            return !oDataResponseWriteErrorDocument.containsHeader("Content-Type") ? ODataResponse.fromResponse(oDataResponseWriteErrorDocument).contentHeader(this.contentType).build() : oDataResponseWriteErrorDocument;
        } catch (Exception unused) {
            return ODataResponse.entity("Exception during error handling occured!").contentHeader(ContentType.TEXT_PLAIN.toContentTypeString()).status(HttpStatusCodes.INTERNAL_SERVER_ERROR).build();
        }
    }

    private void enhanceContextWithRuntimeApplicationException(ODataRuntimeApplicationException oDataRuntimeApplicationException) {
        this.errorContext.setHttpStatus(oDataRuntimeApplicationException.getHttpStatus());
        this.errorContext.setErrorCode(oDataRuntimeApplicationException.getCode());
    }

    private ODataResponse handleErrorCallback(ODataErrorCallback oDataErrorCallback) throws EntityProviderException {
        try {
            return oDataErrorCallback.handleError(this.errorContext);
        } catch (ODataApplicationException e) {
            fillErrorContext(e);
            enhanceContextWithApplicationException(e);
            return new ProviderFacadeImpl().writeErrorDocument(this.errorContext);
        }
    }

    private void enhanceContextWithApplicationException(ODataApplicationException oDataApplicationException) {
        this.errorContext.setHttpStatus(oDataApplicationException.getHttpStatus());
        this.errorContext.setErrorCode(oDataApplicationException.getCode());
        this.errorContext.setLocale(this.messageLocale);
    }

    private void enhanceContextWithMessageException(ODataMessageException oDataMessageException) {
        this.errorContext.setErrorCode(oDataMessageException.getErrorCode());
        MessageReference messageReference = oDataMessageException.getMessageReference();
        MessageService.Message messageExtractEntity = messageReference == null ? null : extractEntity(messageReference);
        if (messageExtractEntity != null) {
            this.errorContext.setMessage(messageExtractEntity.getText());
            this.errorContext.setLocale(messageExtractEntity.getLocale());
        }
        if (oDataMessageException instanceof ODataHttpException) {
            this.errorContext.setHttpStatus(((ODataHttpException) oDataMessageException).getHttpStatus());
            return;
        }
        if (oDataMessageException instanceof EntityProviderException) {
            if (oDataMessageException instanceof EntityProviderProducerException) {
                this.errorContext.setHttpStatus(HttpStatusCodes.INTERNAL_SERVER_ERROR);
                return;
            } else {
                this.errorContext.setHttpStatus(HttpStatusCodes.BAD_REQUEST);
                return;
            }
        }
        if (oDataMessageException instanceof BatchException) {
            this.errorContext.setHttpStatus(HttpStatusCodes.BAD_REQUEST);
        }
    }

    private void fillErrorContext(Exception exc) {
        String str = this.contentType;
        if (str != null || this.requestUri != null) {
            this.errorContext.setContentType(str);
            this.errorContext.setRequestUri(this.requestUri);
            this.errorContext.setHttpStatus(HttpStatusCodes.INTERNAL_SERVER_ERROR);
        } else {
            this.errorContext.setContentType(ContentType.APPLICATION_ATOM_XML.toContentTypeString());
            this.errorContext.setRequestUri(null);
            this.errorContext.setHttpStatus(HttpStatusCodes.BAD_REQUEST);
        }
        this.errorContext.setException(exc);
        this.errorContext.setErrorCode(null);
        this.errorContext.setMessage(exc.getMessage());
        this.errorContext.setLocale(DEFAULT_RESPONSE_LOCALE);
        Map<String, List<String>> map = this.httpRequestHeaders;
        if (map != null) {
            for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                this.errorContext.putRequestHeader(entry.getKey(), entry.getValue());
            }
        }
    }

    private Exception extractException(Exception exc) {
        if (exc instanceof ODataException) {
            ODataException oDataException = (ODataException) exc;
            if (oDataException.isCausedByApplicationException()) {
                return oDataException.getApplicationExceptionCause();
            }
            if (oDataException.isCausedByHttpException()) {
                return oDataException.getHttpExceptionCause();
            }
            if (oDataException.isCausedByMessageException()) {
                return oDataException.getMessageExceptionCause();
            }
        }
        return exc;
    }

    private MessageService.Message extractEntity(MessageReference messageReference) {
        return MessageService.getMessage(this.messageLocale, messageReference);
    }

    private List<Locale> getLanguages(ODataContext oDataContext) {
        try {
            if (oDataContext.getAcceptableLanguages().isEmpty()) {
                return Arrays.asList(DEFAULT_RESPONSE_LOCALE);
            }
            return oDataContext.getAcceptableLanguages();
        } catch (WebApplicationException e) {
            if (e.getCause() != null && e.getCause().getClass() == ParseException.class) {
                return Arrays.asList(DEFAULT_RESPONSE_LOCALE);
            }
            throw e;
        }
    }

    private List<Locale> getLanguages(HttpHeaders httpHeaders) {
        try {
            if (httpHeaders.getAcceptableLanguages().isEmpty()) {
                return Arrays.asList(DEFAULT_RESPONSE_LOCALE);
            }
            return httpHeaders.getAcceptableLanguages();
        } catch (WebApplicationException e) {
            if (e.getCause() != null && e.getCause().getClass() == ParseException.class) {
                return Arrays.asList(DEFAULT_RESPONSE_LOCALE);
            }
            throw e;
        }
    }

    private ContentType getContentType(Map<String, String> map, List<String> list) {
        ContentType contentTypeByUriInfo = getContentTypeByUriInfo(map);
        return contentTypeByUriInfo == null ? getContentTypeByAcceptHeader(list) : contentTypeByUriInfo;
    }

    private ContentType getContentTypeByUriInfo(Map<String, String> map) {
        if (map == null || !map.containsKey(DOLLAR_FORMAT)) {
            return null;
        }
        if ("json".equals(map.get(DOLLAR_FORMAT))) {
            return ContentType.APPLICATION_JSON;
        }
        return ContentType.APPLICATION_XML;
    }

    private ContentType getContentTypeByAcceptHeader(List<String> list) {
        for (String str : list) {
            if (ContentType.isParseable(str)) {
                ContentType contentTypeCreate = ContentType.create(str);
                if (contentTypeCreate.isWildcard() || ContentType.APPLICATION_XML.equals(contentTypeCreate) || ContentType.APPLICATION_XML_CS_UTF_8.equals(contentTypeCreate) || ContentType.APPLICATION_ATOM_XML.equals(contentTypeCreate) || ContentType.APPLICATION_ATOM_XML_CS_UTF_8.equals(contentTypeCreate)) {
                    return ContentType.APPLICATION_XML;
                }
                if (ContentType.APPLICATION_JSON.equals(contentTypeCreate) || ContentType.APPLICATION_JSON_CS_UTF_8.equals(contentTypeCreate) || ContentType.APPLICATION_JSON_ODATA_VERBOSE.equals(contentTypeCreate)) {
                    return ContentType.APPLICATION_JSON;
                }
            }
        }
        return ContentType.APPLICATION_XML;
    }

    private ContentType getContentType(UriInfo uriInfo, HttpHeaders httpHeaders) {
        ContentType contentTypeByUriInfo = getContentTypeByUriInfo(uriInfo);
        return contentTypeByUriInfo == null ? getContentTypeByAcceptHeader(httpHeaders) : contentTypeByUriInfo;
    }

    private ContentType getContentTypeByUriInfo(UriInfo uriInfo) {
        if (uriInfo == null || uriInfo.getQueryParameters() == null) {
            return null;
        }
        MultivaluedMap<String, String> queryParameters = uriInfo.getQueryParameters();
        if (!queryParameters.containsKey(DOLLAR_FORMAT)) {
            return null;
        }
        if ("json".equals(queryParameters.getFirst(DOLLAR_FORMAT))) {
            return ContentType.APPLICATION_JSON;
        }
        return ContentType.APPLICATION_XML;
    }

    private ContentType getContentTypeByAcceptHeader(HttpHeaders httpHeaders) {
        for (MediaType mediaType : httpHeaders.getAcceptableMediaTypes()) {
            if (ContentType.isParseable(mediaType.toString())) {
                ContentType contentTypeCreate = ContentType.create(mediaType.toString());
                if (contentTypeCreate.isWildcard() || ContentType.APPLICATION_XML.equals(contentTypeCreate) || ContentType.APPLICATION_XML_CS_UTF_8.equals(contentTypeCreate) || ContentType.APPLICATION_ATOM_XML.equals(contentTypeCreate) || ContentType.APPLICATION_ATOM_XML_CS_UTF_8.equals(contentTypeCreate)) {
                    return ContentType.APPLICATION_XML;
                }
                if (ContentType.APPLICATION_JSON.equals(contentTypeCreate) || ContentType.APPLICATION_JSON_CS_UTF_8.equals(contentTypeCreate) || ContentType.APPLICATION_JSON_ODATA_VERBOSE.equals(contentTypeCreate)) {
                    return ContentType.APPLICATION_JSON;
                }
            }
        }
        return ContentType.APPLICATION_XML;
    }

    private ODataErrorCallback getErrorHandlerCallbackFromContext(ODataContext oDataContext) throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        return (ODataErrorCallback) oDataContext.getServiceFactory().getCallback(ODataErrorCallback.class);
    }
}
