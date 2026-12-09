package org.apache.olingo.odata2.core.servlet;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import org.apache.olingo.odata2.api.ODataServiceFactory;
import org.apache.olingo.odata2.api.batch.BatchException;
import org.apache.olingo.odata2.api.commons.HttpStatusCodes;
import org.apache.olingo.odata2.api.ep.EntityProvider;
import org.apache.olingo.odata2.api.ep.EntityProviderException;
import org.apache.olingo.odata2.api.exception.MessageReference;
import org.apache.olingo.odata2.api.exception.ODataApplicationException;
import org.apache.olingo.odata2.api.exception.ODataException;
import org.apache.olingo.odata2.api.exception.ODataHttpException;
import org.apache.olingo.odata2.api.exception.ODataMessageException;
import org.apache.olingo.odata2.api.processor.ODataErrorCallback;
import org.apache.olingo.odata2.api.processor.ODataErrorContext;
import org.apache.olingo.odata2.api.processor.ODataResponse;
import org.apache.olingo.odata2.core.commons.ContentType;
import org.apache.olingo.odata2.core.ep.EntityProviderProducerException;
import org.apache.olingo.odata2.core.ep.ProviderFacadeImpl;
import org.apache.olingo.odata2.core.exception.MessageService;

/* JADX INFO: loaded from: classes5.dex */
public class ODataExceptionWrapper {
    private static final Locale DEFAULT_RESPONSE_LOCALE = Locale.ENGLISH;
    private static final String DOLLAR_FORMAT = "$format";
    private static final String DOLLAR_FORMAT_JSON = "json";
    private final ODataErrorCallback callback;
    private final String contentType;
    private final ODataErrorContext errorContext = new ODataErrorContext();
    private final Map<String, List<String>> httpRequestHeaders;
    private final Locale messageLocale;
    private URI requestUri;

    public ODataExceptionWrapper(HttpServletRequest httpServletRequest, ODataServiceFactory oDataServiceFactory) {
        Map<String, String> map;
        try {
            this.requestUri = new URI(httpServletRequest.getRequestURI());
        } catch (URISyntaxException unused) {
            this.requestUri = null;
        }
        this.httpRequestHeaders = RestUtil.extractHeaders(httpServletRequest);
        try {
            map = RestUtil.extractQueryParameters(httpServletRequest.getQueryString());
        } catch (Exception unused2) {
            map = new HashMap<>();
        }
        List<Locale> listExtractAcceptableLanguage = RestUtil.extractAcceptableLanguage(httpServletRequest.getHeader("Accept-Language"));
        this.contentType = getContentType(map, RestUtil.extractAcceptHeaders(httpServletRequest.getHeader("Accept"))).toContentTypeString();
        this.messageLocale = MessageService.getSupportedLocale(getLanguages(listExtractAcceptableLanguage), DEFAULT_RESPONSE_LOCALE);
        this.callback = (ODataErrorCallback) oDataServiceFactory.getCallback(ODataErrorCallback.class);
    }

    public ODataResponse wrapInExceptionResponse(Exception exc) {
        ODataResponse oDataResponseWriteErrorDocument;
        try {
            Exception excExtractException = extractException(exc);
            fillErrorContext(excExtractException);
            if (excExtractException instanceof ODataApplicationException) {
                enhanceContextWithApplicationException((ODataApplicationException) excExtractException);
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

    private ODataResponse handleErrorCallback(ODataErrorCallback oDataErrorCallback) throws EntityProviderException {
        try {
            return oDataErrorCallback.handleError(this.errorContext);
        } catch (ODataApplicationException e) {
            fillErrorContext(e);
            enhanceContextWithApplicationException(e);
            return new ProviderFacadeImpl().writeErrorDocument(this.errorContext);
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

    private void enhanceContextWithApplicationException(ODataApplicationException oDataApplicationException) {
        this.errorContext.setHttpStatus(oDataApplicationException.getHttpStatus());
        this.errorContext.setErrorCode(oDataApplicationException.getCode());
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

    private MessageService.Message extractEntity(MessageReference messageReference) {
        return MessageService.getMessage(this.messageLocale, messageReference);
    }

    private List<Locale> getLanguages(List<Locale> list) {
        return list.isEmpty() ? Arrays.asList(DEFAULT_RESPONSE_LOCALE) : list;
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
                if (ContentType.APPLICATION_JSON.equals(contentTypeCreate) || ContentType.APPLICATION_JSON_CS_UTF_8.equals(contentTypeCreate)) {
                    return ContentType.APPLICATION_JSON;
                }
            }
        }
        return ContentType.APPLICATION_XML;
    }

    private void fillErrorContext(Exception exc) {
        this.errorContext.setContentType(this.contentType);
        this.errorContext.setException(exc);
        this.errorContext.setHttpStatus(HttpStatusCodes.INTERNAL_SERVER_ERROR);
        this.errorContext.setErrorCode(null);
        this.errorContext.setMessage(exc.getMessage());
        this.errorContext.setLocale(DEFAULT_RESPONSE_LOCALE);
        this.errorContext.setRequestUri(this.requestUri);
        Map<String, List<String>> map = this.httpRequestHeaders;
        if (map != null) {
            for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                this.errorContext.putRequestHeader(entry.getKey(), entry.getValue());
            }
        }
    }
}
