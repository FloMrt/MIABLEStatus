package org.apache.olingo.odata2.core.rest;

import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.servlet.ServletConfig;
import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.WebApplicationException;
import javax.ws.rs.core.Application;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.HttpHeaders;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.MultivaluedMap;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.UriInfo;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;
import org.apache.olingo.odata2.api.commons.HttpStatusCodes;
import org.apache.olingo.odata2.api.ep.EntityProviderException;
import org.apache.olingo.odata2.api.exception.ODataApplicationException;
import org.apache.olingo.odata2.api.processor.ODataErrorCallback;
import org.apache.olingo.odata2.api.processor.ODataErrorContext;
import org.apache.olingo.odata2.api.processor.ODataResponse;
import org.apache.olingo.odata2.core.commons.ContentType;
import org.apache.olingo.odata2.core.ep.ProviderFacadeImpl;

/* JADX INFO: loaded from: classes5.dex */
@Provider
public class ODataExceptionMapperImpl implements ExceptionMapper<Exception> {
    private static final Locale DEFAULT_RESPONSE_LOCALE = Locale.ENGLISH;
    private static final String DOLLAR_FORMAT = "$format";
    private static final String DOLLAR_FORMAT_JSON = "json";

    @Context
    Application app;

    @Context
    HttpHeaders httpHeaders;

    @Context
    ServletConfig servletConfig;

    @Context
    HttpServletRequest servletRequest;

    @Context
    UriInfo uriInfo;

    @Override // javax.ws.rs.ext.ExceptionMapper
    public Response toResponse(Exception exc) {
        ODataResponse oDataResponseBuild;
        try {
            if (exc instanceof WebApplicationException) {
                oDataResponseBuild = handleWebApplicationException(exc);
            } else {
                oDataResponseBuild = handleException(exc);
            }
        } catch (Exception unused) {
            oDataResponseBuild = ODataResponse.entity("Exception during error handling occured!").contentHeader(ContentType.TEXT_PLAIN.toContentTypeString()).status(HttpStatusCodes.INTERNAL_SERVER_ERROR).build();
        }
        return RestUtil.convertResponse(oDataResponseBuild);
    }

    private ODataResponse handleException(Exception exc) {
        return new ODataExceptionWrapper(this.uriInfo, this.httpHeaders, getErrorHandlerCallback()).wrapInExceptionResponse(exc);
    }

    private ODataResponse handleWebApplicationException(Exception exc) throws IllegalAccessException, InstantiationException, ClassNotFoundException, EntityProviderException {
        ODataErrorContext oDataErrorContextCreateErrorContext = createErrorContext((WebApplicationException) exc);
        ODataErrorCallback errorHandlerCallback = getErrorHandlerCallback();
        return errorHandlerCallback == null ? new ProviderFacadeImpl().writeErrorDocument(oDataErrorContextCreateErrorContext) : executeErrorCallback(oDataErrorContextCreateErrorContext, errorHandlerCallback);
    }

    private ODataResponse executeErrorCallback(ODataErrorContext oDataErrorContext, ODataErrorCallback oDataErrorCallback) {
        try {
            return oDataErrorCallback.handleError(oDataErrorContext);
        } catch (ODataApplicationException e) {
            return handleException(e);
        }
    }

    private ODataErrorContext createErrorContext(WebApplicationException webApplicationException) {
        ODataErrorContext oDataErrorContext = new ODataErrorContext();
        UriInfo uriInfo = this.uriInfo;
        if (uriInfo != null) {
            oDataErrorContext.setRequestUri(uriInfo.getRequestUri());
        }
        HttpHeaders httpHeaders = this.httpHeaders;
        if (httpHeaders != null && httpHeaders.getRequestHeaders() != null) {
            for (Map.Entry<String, String> entry : this.httpHeaders.getRequestHeaders().entrySet()) {
                oDataErrorContext.putRequestHeader(entry.getKey(), (List) entry.getValue());
            }
        }
        oDataErrorContext.setContentType(getContentType().toContentTypeString());
        oDataErrorContext.setException(webApplicationException);
        oDataErrorContext.setErrorCode(null);
        oDataErrorContext.setMessage(webApplicationException.getMessage());
        oDataErrorContext.setLocale(DEFAULT_RESPONSE_LOCALE);
        HttpStatusCodes httpStatusCodesFromStatusCode = HttpStatusCodes.fromStatusCode(webApplicationException.getResponse().getStatus());
        oDataErrorContext.setHttpStatus(httpStatusCodesFromStatusCode);
        if (httpStatusCodesFromStatusCode == HttpStatusCodes.METHOD_NOT_ALLOWED) {
            oDataErrorContext.setHttpStatus(HttpStatusCodes.NOT_IMPLEMENTED);
            oDataErrorContext.setMessage("The request dispatcher does not allow the HTTP method used for the request.");
            oDataErrorContext.setLocale(Locale.ENGLISH);
        }
        return oDataErrorContext;
    }

    private ContentType getContentType() {
        ContentType contentTypeByUriInfo = getContentTypeByUriInfo();
        return contentTypeByUriInfo == null ? getContentTypeByAcceptHeader() : contentTypeByUriInfo;
    }

    private ContentType getContentTypeByUriInfo() {
        UriInfo uriInfo = this.uriInfo;
        if (uriInfo == null || uriInfo.getQueryParameters() == null) {
            return null;
        }
        MultivaluedMap<String, String> queryParameters = this.uriInfo.getQueryParameters();
        if (!queryParameters.containsKey(DOLLAR_FORMAT)) {
            return null;
        }
        if ("json".equals(queryParameters.getFirst(DOLLAR_FORMAT))) {
            return ContentType.APPLICATION_JSON;
        }
        return ContentType.APPLICATION_XML;
    }

    private ContentType getContentTypeByAcceptHeader() {
        for (MediaType mediaType : this.httpHeaders.getAcceptableMediaTypes()) {
            if (ContentType.isParseable(mediaType.toString())) {
                ContentType contentTypeCreate = ContentType.create(mediaType.toString());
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

    private ODataErrorCallback getErrorHandlerCallback() {
        return (ODataErrorCallback) ODataRootLocator.createServiceFactoryFromContext(this.app, this.servletRequest, this.servletConfig).getCallback(ODataErrorCallback.class);
    }
}
